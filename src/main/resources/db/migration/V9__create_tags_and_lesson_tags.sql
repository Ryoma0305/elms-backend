-- タグ情報
CREATE TABLE tags (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),   -- タグID
    name VARCHAR(255) NOT NULL UNIQUE,               -- タグ名（ユニーク）
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, -- 作成日時
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP  -- 更新日時
);

-- 中間テーブル：レッスンに設定されたタグ
CREATE TABLE lesson_tags (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),   -- レッスンタグID
    lesson_id UUID NOT NULL REFERENCES lessons(id) ON DELETE CASCADE, -- レッスンID
    tag_id UUID NOT NULL REFERENCES tags(id) ON DELETE CASCADE,       -- タグID
    tag_order INTEGER NOT NULL,                      -- レッスン内でのタグの並び順（1始まり）
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, -- 作成日時
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, -- 更新日時
    CONSTRAINT unique_lesson_tag UNIQUE (lesson_id, tag_id),
    CONSTRAINT lesson_id_and_tag_order_constraint UNIQUE (lesson_id, tag_order)
);
