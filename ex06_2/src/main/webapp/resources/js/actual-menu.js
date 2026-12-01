(function () {
    'use strict';
    const dialog = document.getElementById('actual-menu-editor');
    const input = dialog.querySelector('input');
    const list = dialog.querySelector('[role=listbox]');
    const notice = dialog.querySelector('[role=status]');
    const form = dialog.querySelector('form');
    const labels = {MAIN:'메인메뉴', SIDE:'반찬', DESSERT:'디저트', DRINK:'음료', ETC:'기타'};
    let opener, timer, generation = 0, matches = [], active = -1, saving = false;

    function clearList() {
        clearTimeout(timer);
        generation++;
        matches = [];
        active = -1;
        list.textContent = '';
        input.removeAttribute('aria-activedescendant');
        input.setAttribute('aria-expanded', 'false');
    }

    document.querySelectorAll('.edit-actual-menu').forEach(button => {
        button.addEventListener('click', () => {
            opener = button;
            clearList();
            input.value = '';
            notice.textContent = '';
            dialog.querySelector('h2').textContent = button.dataset.name + ' 변경';
            dialog.showModal();
            input.focus();
        });
    });

    input.addEventListener('input', () => {
        clearList();
        notice.textContent = '';
        const query = input.value.trim();
        if (!query) return;
        const version = generation;
        timer = setTimeout(async () => {
            try {
                const response = await fetch(dialog.dataset.url + '/search?q=' + encodeURIComponent(query));
                if (!response.ok) throw new Error();
                const rows = await response.json();
                if (version !== generation) return;
                matches = rows;
                rows.forEach((row, index) => {
                    const option = document.createElement('li');
                    option.id = 'actual-option-' + index;
                    option.setAttribute('role', 'option');
                    option.setAttribute('aria-selected', 'false');
                    option.textContent = row.NAME + ' · ' + labels[row.CATEGORY];
                    option.addEventListener('click', () => save(row));
                    list.appendChild(option);
                });
                input.setAttribute('aria-expanded', String(rows.length > 0));
                if (!rows.length) notice.textContent = '검색 결과가 없습니다. Enter로 새 메뉴를 저장하세요.';
            } catch (error) {
                if (version === generation) notice.textContent = '검색 결과를 불러오지 못했습니다.';
            }
        }, 160);
    });

    input.addEventListener('keydown', event => {
        if (event.isComposing || event.keyCode === 229) return;
        if (event.key === 'Enter') {
            event.preventDefault();
            save(matches[active]);
        } else if (matches.length && ['ArrowDown','ArrowUp'].includes(event.key)) {
            event.preventDefault();
            if (active >= 0) list.children[active].setAttribute('aria-selected', 'false');
            active = event.key === 'ArrowDown' ? Math.min(active + 1, matches.length - 1)
                : active < 0 ? matches.length - 1 : Math.max(0, active - 1);
            const option = list.children[active];
            option.setAttribute('aria-selected', 'true');
            input.setAttribute('aria-activedescendant', option.id);
            option.scrollIntoView({block:'nearest'});
        }
    });

    async function save(row) {
        const name = row ? row.NAME : input.value.trim();
        if (saving || !name) return;
        saving = true;
        input.readOnly = true;
        generation++;
        notice.textContent = '저장 중…';
        const body = new URLSearchParams({name:name, expected:opener.dataset.current});
        if (row) body.set('selected', row.ID);
        try {
            const response = await fetch(dialog.dataset.url + '/' + opener.dataset.diet, {
                method:'POST', headers:{[dialog.dataset.header]:dialog.dataset.token}, body:body
            });
            if (response.status === 204) { location.reload(); return; }
            notice.textContent = response.status === 409 ? '이미 같은 식사에 있는 메뉴이거나 식단이 변경되었습니다. 새로고침 후 확인하세요.'
                : '저장하지 못했습니다. 메뉴 이름과 오늘 식단을 확인하세요.';
        } catch (error) {
            notice.textContent = '저장 결과를 확인할 수 없습니다. 새로고침해 주세요.';
        } finally {
            saving = false;
            input.readOnly = false;
        }
    }
    form.addEventListener('submit', event => { event.preventDefault(); save(matches[active]); });
    dialog.querySelector('[data-close]').addEventListener('click', () => { if (!saving) dialog.close(); });
    dialog.addEventListener('cancel', event => { if (saving) event.preventDefault(); });
    dialog.addEventListener('close', clearList);
})();
