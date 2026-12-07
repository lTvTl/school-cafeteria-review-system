/* 생성된 문서의 링크, 인코딩, 필터, 검색 및 브라우저 표시를 검사한다. */
'use strict';
const fs=require('node:fs'),path=require('node:path'),vm=require('node:vm'),cp=require('node:child_process');
const root=path.resolve(__dirname,'../..');process.chdir(root);
const htmlRoot=path.resolve('docs/doxygen/html');
function walk(dir){return fs.readdirSync(dir,{withFileTypes:true}).flatMap(x=>x.isDirectory()?walk(path.join(dir,x.name)):[path.join(dir,x.name)]);}
const files=walk(htmlRoot),htmlFiles=files.filter(x=>x.endsWith('.html'));
const invalidUtf8=[],missing=[],badFragments=[],externalAssets=[],replacementChars=[],ids=new Map();
for(const file of files.filter(x=>/\.(html|js|css|svg)$/.test(x))){try{const text=new TextDecoder('utf-8',{fatal:true}).decode(fs.readFileSync(file));if(text.includes('\ufffd'))replacementChars.push(path.relative(htmlRoot,file));if(file.endsWith('.html'))ids.set(file,new Set([...text.matchAll(/\b(?:id|name)=["']([^"']+)["']/g)].map(m=>m[1])));}catch{invalidUtf8.push(path.relative(htmlRoot,file));}}
for(const file of htmlFiles){const html=fs.readFileSync(file,'utf8');for(const m of html.matchAll(/\b(href|src)=["']([^"']*)["']/g)){
 const attr=m[1],href=m[2].replace(/&amp;/g,'&');if(!href)continue;
 if(/^(?:https?:|mailto:|javascript:|data:)/.test(href)){if(attr==='src'&&/^https?:/.test(href))externalAssets.push({file:path.relative(htmlRoot,file),href});continue;}
 if(href.startsWith('url('))continue;
 const [beforeHash,fragment]=href.split('#'),dest=decodeURIComponent(beforeHash.split('?')[0]);
 const target=dest?path.resolve(path.dirname(file),dest):file;
 if(!fs.existsSync(target))missing.push({file:path.relative(htmlRoot,file),href});
 else if(fragment&&ids.has(target)&&!ids.get(target).has(decodeURIComponent(fragment)))badFragments.push({file:path.relative(htmlRoot,file),href});
}}
// 생성기 소스 자체가 아니라 브라우저에서 실행되는 검색 스크립트의 이벤트를 검증한다.
const elements=[];let listener;
const input={value:'',addEventListener:(name,fn)=>{if(name==='input')listener=fn;}};
const box={replaceChildren(){elements.length=0;},appendChild(a){elements.push(a);}};
const context={window:{},document:{getElementById:id=>id==='search'?input:box,createElement:()=>({})}};
vm.createContext(context);vm.runInContext(fs.readFileSync(htmlRoot+'/analysis/search-index.js','utf8'),context);vm.runInContext(fs.readFileSync(htmlRoot+'/analysis/search.js','utf8'),context);
const searches={};for(const query of ['MenuReviewServiceImpl','getPage','menuId','org.zerock.mapper','main.jsp','존재하지않는검색어']){input.value=query;listener();searches[query]=elements.length;}
const searchPass=Object.entries(searches).every(([q,n])=>q==='존재하지않는검색어'?n===0:n>0);
const main=fs.readFileSync(htmlRoot+'/index.html','utf8');
const warnings=fs.existsSync('docs/doxygen/warnings.log')?fs.readFileSync('docs/doxygen/warnings.log','utf8').split(/\r?\n/).filter(Boolean):[];
const report={htmlPages:htmlFiles.length,svgFiles:files.filter(x=>x.endsWith('.svg')).length,invalidUtf8,replacementChars,missingLinks:missing,missingFragments:badFragments,externalAssets,searches,searchPass,koreanTitle:main.includes('학교식당 리뷰 시스템'),doxygenWarnings:warnings.length,browser:{status:'검사 전'}};
report.nativeDoxygenGraphFiles=files.filter(x=>x.endsWith('.svg')&&!x.includes(path.sep+'analysis'+path.sep)&&/_(?:cgraph|icgraph|inherit_graph|coll_graph|dep)\.svg$/.test(x)).length;
// 테스트 문자열이 Doxygen 기본값/구현 코드까지 필터링되었는지 마커로 검사한다.
const filter=cp.spawnSync('node',['tools/documentation/filter.cjs','src/test/java/org/zerock/security/MemberTests.java'],{encoding:'utf8',windowsHide:true});
report.filterTest=filter.status===0&&filter.stdout.includes('[비공개 테스트 값]')&&!/"(?:user00|pw00)"/.test(filter.stdout);
const suspicious=[];
for(const file of files.filter(x=>/\.(html|js|xml|svg)$/.test(x))){const s=fs.readFileSync(file,'utf8');if(/jdbc:(?:oracle|mysql|postgresql):|-----BEGIN (?:RSA |EC |OPENSSH )?PRIVATE KEY-----|\bAKIA[A-Z0-9]{16}\b/.test(s))suspicious.push(path.relative(htmlRoot,file));}
report.sensitivePatterns=suspicious;
async function browserCheck(){
 const modulePath=path.resolve('target/server-tools/browser/node_modules/playwright');
 if(!fs.existsSync(modulePath)){report.browser={status:'Playwright 로컬 모듈 없음; DOM 모의 실행으로 검색 검증'};return;}
 const {chromium}=require(modulePath);let browser;
 try{
  browser=await chromium.launch({headless:true,channel:'chrome'});const page=await browser.newPage({viewport:{width:1440,height:1000}}),errors=[];
  page.on('pageerror',e=>errors.push(e.message));await page.goto(require('node:url').pathToFileURL(htmlRoot+'/index.html').href);await page.waitForTimeout(500);
  const nativeTitle=await page.title();await page.screenshot({path:'docs/doxygen/home-preview.png',fullPage:false});
  await page.goto(require('node:url').pathToFileURL(htmlRoot+'/analysis/index.html').href);
  await page.locator('#search').fill('MenuReviewServiceImpl');const count=await page.locator('#results a').count();await page.locator('#results a[href^="class-"]').first().click();
  const methodExists=await page.locator('article').count();const graphCount=await page.locator('svg').count();await page.screenshot({path:'docs/doxygen/class-preview.png',fullPage:false});
  const source=page.locator('a[href^="source-"]').first();await source.click();const sourceLines=await page.locator('.source-line').count();
  report.browser={status:'완료',nativeTitle,searchResults:count,classMethods:methodExists,inlineGraphs:graphCount,sourceLines,errors};
 }catch(e){report.browser={status:'실행 불가',reason:e.message.split('\n')[0]};}finally{if(browser)await browser.close();}
}
browserCheck().then(()=>{
 fs.writeFileSync('docs/doxygen/validation.json',JSON.stringify(report,null,2));
 const section='\n\n## 최종 산출물 검증\n\n'+[
  `HTML ${report.htmlPages}개 검사: 깨진 파일 링크 ${missing.length}개, 없는 앵커 ${badFragments.length}개.`,
  `UTF-8 해석 오류 ${invalidUtf8.length}개, 대체문자 포함 파일 ${replacementChars.length}개, 외부 자산 ${externalAssets.length}개.`,
  `검색 검증: ${searchPass?'통과':'실패'} (클래스·메서드·변수·패키지·파일 및 검색 결과 없음).`,
  `민감정보 패턴 검사: ${suspicious.length}개, 테스트 문자열 필터 ${report.filterTest?'통과':'실패'}.`,
  `Doxygen 경고: ${warnings.length}줄. Doxygen이 추가 생성한 호출·피호출·상속·협력·의존 SVG ${report.nativeDoxygenGraphFiles}개.`,
  `헤드리스 Chrome: ${JSON.stringify(report.browser)}.`,
  '실행 코드·이름·시그니처·SQL·설정 변경 없음. Java 주석과 문서·문서 생성 도구만 변경했다.'
 ].map(x=>'- '+x).join('\n')+'\n';
 const md=fs.readFileSync('docs/documentation-report.md','utf8').split('\n\n## 최종 산출물 검증')[0]+section;fs.writeFileSync('docs/documentation-report.md',md);
 const htmlPath='docs/doxygen/html/analysis/report.html';let html=fs.readFileSync(htmlPath,'utf8');const safe=section.replace(/[&<>]/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;'}[c]));html=html.replace(/<article id="verification-final">[\s\S]*?<\/article>/,'').replace('</main>',`<article id="verification-final"><pre>${safe}</pre></article></main>`);fs.writeFileSync(htmlPath,html);
 console.log(JSON.stringify(report,null,2));
 if(invalidUtf8.length||missing.length||badFragments.length||!searchPass||suspicious.length||!report.koreanTitle||report.browser.status==='실행 불가'||report.browser.errors?.length)process.exitCode=1;
});
