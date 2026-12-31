package com.everrefine.elms.domain.repository;

import com.everrefine.elms.domain.model.tag.LessonTag;
import java.util.List;
import java.util.UUID;

/** レッスンとタグの紐づけのリポジトリインターフェース。 */
public interface LessonTagRepository {

  /**
   * レッスンとタグの紐づけを登録する。
   *
   * @param lessonTags 登録する紐づけのリスト
   */
  void createLessonTags(List<LessonTag> lessonTags);

  /**
   * レッスンに設定されているタグの紐づけをすべて削除する。
   *
   * @param lessonId レッスンID
   */
  void deleteLessonTagsByLessonId(UUID lessonId);
}
