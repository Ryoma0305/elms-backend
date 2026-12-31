package com.everrefine.elms.infrastructure.dao;

import com.everrefine.elms.infrastructure.entity.tag.TagEntity;
import com.everrefine.elms.infrastructure.row.LessonTagRow;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/** タグのDAOインターフェース。 */
@Repository
public interface TagDao extends CrudRepository<TagEntity, UUID> {

  List<TagEntity> findByNameIn(List<String> names);

  @Query(
      """
          SELECT lt.lesson_id, t.id AS tag_id, t.name, t.created_at, t.updated_at
          FROM lesson_tags lt
          INNER JOIN tags t ON t.id = lt.tag_id
          WHERE lt.lesson_id IN (:lessonIds)
          ORDER BY lt.lesson_id, lt.tag_order
          """)
  List<LessonTagRow> findTagsByLessonIds(@Param("lessonIds") Set<UUID> lessonIds);

  @Modifying
  @Query(
      """
          INSERT INTO tags(name, created_at, updated_at)
          VALUES(:name, :createdAt, :updatedAt)
          ON CONFLICT (name) DO NOTHING
          """)
  void createIfNotExists(
      @Param("name") String name,
      @Param("createdAt") LocalDateTime createdAt,
      @Param("updatedAt") LocalDateTime updatedAt);
}
