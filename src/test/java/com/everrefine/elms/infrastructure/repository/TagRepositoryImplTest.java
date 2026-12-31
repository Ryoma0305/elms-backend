package com.everrefine.elms.infrastructure.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;

import com.everrefine.elms.infrastructure.dao.TagDao;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TagRepositoryImplTest {

  @Mock private TagDao tagDao;
  @InjectMocks private TagRepositoryImpl tagRepository;

  @Test
  void レッスンIDが空の場合はタグの取得を行わない() {
    assertEquals(Map.of(), tagRepository.findTagsByLessonIds(Set.of()));
    verifyNoInteractions(tagDao);
  }
}
