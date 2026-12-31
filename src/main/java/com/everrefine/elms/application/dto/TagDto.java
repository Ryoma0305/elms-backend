package com.everrefine.elms.application.dto;

import com.everrefine.elms.domain.model.tag.Tag;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/** タグのDTO。 */
public record TagDto(
    @Schema(description = "タグID", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6") UUID id,
    @Schema(description = "タグ名", example = "Java") String name) {

  /**
   * TagエンティティからTagDtoを生成する。
   *
   * @param tag タグエンティティ
   * @return タグDTO
   */
  public static TagDto from(Tag tag) {
    return new TagDto(tag.id(), tag.name().value());
  }
}
