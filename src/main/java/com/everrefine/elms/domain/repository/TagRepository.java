package com.everrefine.elms.domain.repository;

import com.everrefine.elms.domain.model.tag.Tag;
import java.util.List;

/** タグのリポジトリインターフェース。 */
public interface TagRepository {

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
