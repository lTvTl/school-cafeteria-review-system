package org.zerock.service;

import static org.junit.Assert.*;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.zerock.domain.ReplyVO;
import org.zerock.mapper.BoardMapper;
import org.zerock.mapper.ReplyMapper;

/** 없는 댓글을 삭제해도 NPE 없이 0을 반환하고 게시글 댓글 수를 건드리지 않는지 검증한다. */
public class ReplyServiceImplTest {
	private final List<String> calls = new ArrayList<>();
	private ReplyVO stored;
	private ReplyServiceImpl service;

	@Before
	public void setUp() {
		ReplyMapper replyMapper = (ReplyMapper) Proxy.newProxyInstance(ReplyMapper.class.getClassLoader(),
				new Class<?>[] { ReplyMapper.class }, (p, m, a) -> {
					calls.add("reply." + m.getName());
					if (m.getName().equals("read")) return stored;
					if (m.getName().equals("delete")) return 1;
					throw new UnsupportedOperationException(m.getName());
				});
		BoardMapper boardMapper = (BoardMapper) Proxy.newProxyInstance(BoardMapper.class.getClassLoader(),
				new Class<?>[] { BoardMapper.class }, (p, m, a) -> {
					calls.add("board." + m.getName());
					return null;
				});
		service = new ReplyServiceImpl();
		service.setMapper(replyMapper);
		service.setBoardMapper(boardMapper);
	}

	@Test
	public void removingMissingReplyReturnsZeroWithoutTouchingReplyCount() {
		stored = null;
		assertEquals(0, service.remove(999L));
		assertFalse(calls.contains("board.updateReplyCnt"));
		assertFalse(calls.contains("reply.delete"));
	}

	@Test
	public void removingExistingReplyDecrementsCountAndDeletes() {
		stored = new ReplyVO();
		stored.setBno(7L);
		assertEquals(1, service.remove(1L));
		assertTrue(calls.contains("board.updateReplyCnt"));
		assertTrue(calls.contains("reply.delete"));
	}
}
