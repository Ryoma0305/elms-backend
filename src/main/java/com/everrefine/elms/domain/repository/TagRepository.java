package com.everrefine.elms.domain.repository;

import com.everrefine.elms.domain.model.tag.Tag;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** タグのリポジトリインターフェース。 */
public interface TagRepository {

  /**
   * レッスンごとに設定順のタグを取得する。タグが未設定のレッスンはマップに含まれない。
   *
   * @param lessonIds レッスンIDの集合
   * @return レッスンIDごとのタグ一覧
   */
  Map<UUID, List<Tag>> findTagsByLessonIds(Set<UUID> lessonIds);

  /**
   * 指定レッスンのタグを設定順に取得する。
   *
   * @param lessonId レッスンID
   * @return タグ一覧（未設定の場合は空リスト）
   */
  default List<Tag> findTagsByLessonId(UUID lessonId) {
    return findTagsByLessonIds(Set.of(lessonId)).getOrDefault(lessonId, List.of());
  }

  /**
   * タグ名に一致するタグを取得する。並び順は保証しない。
   *
   * @param names タグ名のリスト
   * @return タグのリスト
   */
  List<Tag> findTagsByNames(List<String> names);

  /**
   * 同じ名前のタグが存在しない場合のみ、タグを登録する。
   *
   * @param tags 登録するタグのリスト
   */
  void createTagsIfNotExists(List<Tag> tags);
}
