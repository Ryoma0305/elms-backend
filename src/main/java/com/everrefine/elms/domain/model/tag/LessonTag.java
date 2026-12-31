package com.everrefine.elms.domain.model.tag;

import java.time.LocalDateTime;
import java.util.UUID;

/** レッスンとタグの紐づけのドメインモデル。 */
public record LessonTag(
    UUID id,
    UUID lessonId,
    UUID tagId,
    int tagOrder,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {

  /**
   * 新規作成用の紐づけを作成する。
   *
   * @param lessonId レッスンID
   * @param tagId タグID
   * @param tagOrder レッスン内でのタグの並び順（1始まり）
   * @return 新規作成用の紐づけ
   */
  public static LessonTag create(UUID lessonId, UUID tagId, int tagOrder) {
    LocalDateTime now = LocalDateTime.now();
    return new LessonTag(UUID.randomUUID(), lessonId, tagId, tagOrder, now, now);
  }
}
