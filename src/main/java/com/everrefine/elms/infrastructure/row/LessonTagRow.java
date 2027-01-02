package com.everrefine.elms.infrastructure.row;

import com.everrefine.elms.domain.model.tag.Tag;
import com.everrefine.elms.domain.model.tag.TagName;
import java.time.LocalDateTime;
import java.util.UUID;

/** レッスンに紐づくタグの取得結果。 */
public record LessonTagRow(
    UUID lessonId, UUID tagId, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {

  public Tag toTag() {
    return new Tag(tagId, new TagName(name), createdAt, updatedAt);
  }
}
