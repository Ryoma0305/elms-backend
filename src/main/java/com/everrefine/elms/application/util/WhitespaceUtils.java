package com.everrefine.elms.application.util;

/** 空白文字を扱うユーティリティ。 */
public final class WhitespaceUtils {

  private static final int BYTE_ORDER_MARK = 0xFEFF;

  private WhitespaceUtils() {}

  /**
   * 前後の空白文字を除去する。
   *
   * <p>{@link String#strip()} はノーブレークスペース（U+00A0）などを除去しないため、画面側の {@code trim()} が除去する文字をすべて対象に含める。
   *
   * @param value 対象の文字列
   * @return 前後の空白文字を除去した文字列（nullの場合はnull）
   */
  public static String strip(String value) {
    if (value == null) {
      return null;
    }
    int start = 0;
    int end = value.length();
    while (start < end && isWhitespace(value.charAt(start))) {
      start++;
    }
    while (start < end && isWhitespace(value.charAt(end - 1))) {
      end--;
    }
    return value.substring(start, end);
  }

  private static boolean isWhitespace(char character) {
    return Character.isWhitespace(character)
        || Character.isSpaceChar(character)
        || character == BYTE_ORDER_MARK;
  }
}
