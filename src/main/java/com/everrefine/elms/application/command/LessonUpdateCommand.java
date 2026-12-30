package com.everrefine.elms.application.command;

import com.everrefine.elms.domain.model.lesson.Lesson;
import com.everrefine.elms.domain.model.tag.Tag;
import java.util.List;
import java.util.UUID;

/** レッスン更新用のコマンド。 */
public record LessonUpdateCommand(
    UUID id, String title, String content, String videoUrl, List<String> tagNames) {

  /**
   * レッスン更新用のコマンドを作成する。同じタグ名が複数ある場合は、最初の1つだけを残す。
   *
   * @param id レッスンID
   * @param title レッスンタイトル
   * @param content レッスンの本文
   * @param videoUrl レッスンの動画URL
   * @param tagNames レッスンに設定するタグ名のリスト（前後の空白は除去済み）
   */
  public LessonUpdateCommand {
    tagNames = tagNames.stream().distinct().toList();
  }

  /**
   * Lessonエンティティに変換する。
   *
   * @param lesson 更新対象のレッスン
   * @return 更新後のレッスンエンティティ
   */
  public Lesson toLesson(Lesson lesson) {
    return lesson.update(title, content, videoUrl);
  }

  /**
   * 指定されたタグ名をTagエンティティに変換する。
   *
   * @return 新規作成用のタグのリスト
   */
  public List<Tag> toTags() {
    return tagNames.stream().map(Tag::create).toList();
  }
}
