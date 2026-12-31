package com.everrefine.elms.presentation.request;

import com.everrefine.elms.application.util.WhitespaceUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** レッスンに設定するタグのリクエスト。 */
public record TagRequest(
    @Schema(description = "タグ名（必須・255文字以内・前後の空白は除去される）", example = "Java")
        @NotBlank(message = "タグ名は必須です")
        @Size(max = 255, message = "タグ名は255文字以内で入力してください")
        String name) {

  /**
   * タグのリクエストを作成する。
   *
   * <p>前後の空白を除いた値で入力チェックするため、生成時に除去する。
   *
   * @param name タグ名
   */
  public TagRequest {
    name = WhitespaceUtils.strip(name);
  }
}
