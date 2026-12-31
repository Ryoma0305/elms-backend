package com.everrefine.elms.infrastructure.repository;

import com.everrefine.elms.domain.model.tag.LessonTag;
import com.everrefine.elms.domain.repository.LessonTagRepository;
import com.everrefine.elms.infrastructure.dao.LessonTagDao;
import com.everrefine.elms.infrastructure.entity.tag.LessonTagEntity;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.stereotype.Repository;

/** {@link LessonTagRepository} の実装。 */
@Repository
@AllArgsConstructor
public class LessonTagRepositoryImpl implements LessonTagRepository {

  private final LessonTagDao lessonTagDao;
  private final JdbcAggregateTemplate jdbcAggregateTemplate;

  @Override
  public void createLessonTags(List<LessonTag> lessonTags) {
    if (lessonTags.isEmpty()) {
      return;
    }

    jdbcAggregateTemplate.insertAll(lessonTags.stream().map(LessonTagEntity::from).toList());
  }

  @Override
  public void deleteLessonTagsByLessonId(UUID lessonId) {
    lessonTagDao.deleteByLessonId(lessonId);
  }
}
