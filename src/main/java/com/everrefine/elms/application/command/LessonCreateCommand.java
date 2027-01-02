package com.everrefine.elms.application.command;

import com.everrefine.elms.domain.model.lesson.Lesson;
import com.everrefine.elms.domain.model.tag.Tag;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/** レッスン作成用のコマンド。 */
public record LessonCreateCommand(
    UUID courseId,
    UUID lessonGroupId,
    String title,
    String content,
    String videoUrl,
    List<String> tagNames) {

  /**
   * レッスン作成用のコマンドを作成する。同じタグ名が複数ある場合は、最初の1つだけを残す。
   *
   * @param courseId コースID
   * @param lessonGroupId レッスングループID
   * @param title レッスンタイトル
   * @param content レッスンの本文
   * @param videoUrl レッスンの動画URL
   * @param tagNames レッスンに設定するタグ名のリスト（前後の空白は除去済み）
   */
  public LessonCreateCommand {
    tagNames = tagNames.stream().distinct().toList();
  }

  /**
   * Lessonエンティティに変換する。
   *
   * @param lessonOrder レッスン順序
   * @return レッスンエンティティ
   */
  public Lesson toLesson(BigDecimal lessonOrder) {
    return Lesson.create(lessonGroupId, courseId, lessonOrder, title, content, videoUrl);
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
