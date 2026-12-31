package com.everrefine.elms.infrastructure.repository;

import com.everrefine.elms.domain.model.tag.Tag;
import com.everrefine.elms.domain.repository.TagRepository;
import com.everrefine.elms.infrastructure.dao.TagDao;
import com.everrefine.elms.infrastructure.entity.tag.TagEntity;
import com.everrefine.elms.infrastructure.row.LessonTagRow;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

/** {@link TagRepository} の実装。 */
@Repository
@AllArgsConstructor
public class TagRepositoryImpl implements TagRepository {

  private final TagDao tagDao;

  @Override
  public Map<UUID, List<Tag>> findTagsByLessonIds(Set<UUID> lessonIds) {
    if (lessonIds.isEmpty()) {
      return Map.of();
    }
    return tagDao.findTagsByLessonIds(lessonIds).stream()
        .collect(
            Collectors.groupingBy(
                LessonTagRow::lessonId,
                Collectors.mapping(LessonTagRow::toTag, Collectors.toList())));
  }

  @Override
  public List<Tag> findTagsByNames(List<String> names) {
    if (names.isEmpty()) {
      return List.of();
    }
    return tagDao.findByNameIn(names).stream().map(TagEntity::toDomain).toList();
  }

  /**
   * 同じ名前のタグが存在しない場合のみ、タグを登録する。
   *
   * <p>複数の更新が同じタグを同時に登録しても互いに待ち合ってデッドロックしないよう、名前順に登録する。
   *
   * @param tags 登録するタグのリスト
   */
  @Override
  public void createTagsIfNotExists(List<Tag> tags) {
    tags.stream()
        .sorted(Comparator.comparing(tag -> tag.name().value()))
        .forEach(
            tag -> tagDao.createIfNotExists(tag.name().value(), tag.createdAt(), tag.updatedAt()));
  }
}
