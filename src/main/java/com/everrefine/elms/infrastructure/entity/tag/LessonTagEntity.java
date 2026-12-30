package com.everrefine.elms.infrastructure.entity.tag;

import com.everrefine.elms.domain.model.tag.LessonTag;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/** レッスンとタグの紐づけのエンティティ。 */
@Table("lesson_tags")
public record LessonTagEntity(
    @Id UUID id,
    UUID lessonId,
    UUID tagId,
    int tagOrder,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {

  /**
   * ドメインモデルからエンティティを生成する。
   *
   * @param lessonTag レッスンとタグの紐づけのドメインモデル
   * @return エンティティ
   */
  public static LessonTagEntity from(LessonTag lessonTag) {
    return new LessonTagEntity(
        lessonTag.id(),
        lessonTag.lessonId(),
        lessonTag.tagId(),
        lessonTag.tagOrder(),
        lessonTag.createdAt(),
        lessonTag.updatedAt());
  }
}
