# Cuisine Delight & Twilight Forest Compat — 状態

Twilight Forest の肉とベリーを Cuisine Delight のフライパン（スキレット）の食材として
使えるようにするデータのみの互換 MOD（2026-12-06 作成、v0.1.0）。
生肉はフライパンで焼くと焼き肉に変わる（transform）。

## 収録食材（14品）

置き場所は自分の名前空間:
`data/cuisine_twilight_compat/cuisinedelight_config/ingredient/twilightforest.json`
（Twilight Forest の名前空間には置かない。他のデータパックと同名ファイルで衝突しないため）。

| アイテム ID | type | min_time | max_time | stir_time | nutrition | size | raw_penalty | overcook_penalty | effects |
|---|---|---:|---:|---:|---:|---:|---:|---:|---|
| `twilightforest:raw_venison` | MEAT | 180 | 240 | 80 | 10 | 3 | 0.5 | 0.5 | なし |
| `twilightforest:raw_meef` | MEAT | 180 | 240 | 80 | 10 | 3 | 0.5 | 0.5 | なし |
| `twilightforest:cooked_venison` | MEAT | 20 | 80 | 40 | 8 | 2 | 0.0 | 0.3 | なし |
| `twilightforest:cooked_meef` | MEAT | 20 | 80 | 40 | 6 | 2 | 0.0 | 0.3 | なし |
| `twilightforest:hydra_chop` | MEAT | 60 | 150 | 40 | 18 | 3 | 0.0 | 0.3 | regeneration（level 1・100 tick） |
| `twilightforest:torchberries` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:raspberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:blackberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:blueberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:maloberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:duskberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:skyberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:blightberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |
| `twilightforest:stingberry` | VEG | 0 | 80 | 60 | 4 | 1 | 0.0 | 0.3 | なし |

ジャーキー類（`venison_jerky` / `meef_jerky`）は完成品のため入れていない。

## transform（2件）

`data/cuisine_twilight_compat/cuisinedelight_config/transform/twilightforest.json`

| 入力 | 出力 | stage |
|---|---|---|
| `twilightforest:raw_venison` | `twilightforest:cooked_venison` | COOKED |
| `twilightforest:raw_meef` | `twilightforest:cooked_meef` | COOKED |

## 数値の出所（同梱相場との突き合わせ）

Cuisine Delight 1.2.10 JAR 同梱の `cuisinedelight_config` を読み、似た食材に揃えた。
PLAN の数値と同梱相場が食い違う箇所は同梱相場を優先した。

- 生肉（`raw_venison` / `raw_meef`）: バニラ肉グループ
  （`data/cuisinedelight/.../ingredient/meat.json` の beef/porkchop/mutton:
  min 180, max 240, stir 80, nutrition 10, size 3, raw 0.5, over 0.5）に一致させた。
  PLAN の min 60 / max 120 / stir 40 / nutrition 6 は同梱の SEAFOOD 帯に近く、生肉の相場と違うため採っていない。
- ベリー9種: 果物グループ
  （同ファイル `ingredient/vege.json` の apple/melon_slice/sweet_berries/glow_berries/chorus_fruit:
  min 0, max 80, stir 60, nutrition 4, size 1, raw 0.0, over 0.3、type VEG）に一致させた。
  PLAN の min 30 / max 120 / stir 40 / nutrition 2〜3 は採っていない。
- 焼き肉（`cooked_venison` / `cooked_meef`）: 同梱 JAR に「焼き済み肉を食材として登録した entry」は
  無かった（cooked/steak/smoked/jerky を名に持つ食材 entry は 0 件）ため、相場に当てはめるものが無い。
  PLAN の min 20 / max 80 / nutrition 8・6 / size 2 を残し、欠けている stir_time 40 と
  raw_penalty 0.0（焼き済みなので生ペナルティ無し）・overcook_penalty 0.3 を補った。
- `hydra_chop`: PLAN の min 60 / max 150 / nutrition 18 / size 3 を残し、stir_time 40 と
  raw_penalty 0.0 / overcook_penalty 0.3 を補った。effects の regeneration は同梱の
  golden_apple entry と同じ書式（level 1・100 tick）で書いた。
- `torchberries` の glowing 効果は付けていない（同梱に果物の短時間効果の例が無く、持続時間の根拠が無いため空配列）。
- 書式は `data/alexsmobs/cuisinedelight_config/ingredient/all.json` および
  `.../transform/cook.json` に揃えた（`ingredient` は単一アイテムのオブジェクト形）。

## ID の実在確認

Twilight Forest 1.21.1-4.8.3345 JAR の `assets/twilightforest/lang/en_us.json` に
`item.twilightforest.<name>` が在ることを14品すべてで確認した（モデルファイルも各品にある）。
存在しない ID は無い。

## 実装

- `src/main/resources/data/cuisine_twilight_compat/cuisinedelight_config/ingredient/twilightforest.json`
  … 食材 entry 14件。
- `src/main/resources/data/cuisine_twilight_compat/cuisinedelight_config/transform/twilightforest.json`
  … transform 2件。
- `src/main/templates/META-INF/neoforge.mods.toml` … `farmersdelight` / `cuisinedelight` /
  `twilightforest` を必須依存（すべて `[0,)`、`ordering="AFTER"`）に追加。
- `src/main/java/com/kuronami/cuisinetwilightcompat/CuisineTwilightCompat.java` … `@Mod` の入口。
  データのみなので処理は無く、起動時に1行ログを出すだけ。
- `build.gradle` … ビルド時のみ3つのホスト MOD（CurseMaven）を解決。同梱しない。
- `logo.png` は置いていない（アイコンは後付け。`neoforge.mods.toml` の `logoFile` 行は残してある）。

## ビルド

```
_tools/gw mod-149-cuisine-twilight-compat build
```

- 結果: BUILD SUCCESSFUL（exit 0）
- JAR: `build/libs/cuisine_twilight_compat-0.1.0.jar`
- SHA256: `14d29467835dcdb74ad86ae94454e5eb10f2cb122f4d9dc153b279a3ca880593`
- JAR 内のデータ JSON は2本（`unzip -l` の `cuisinedelight_config` のヒットは
  ディレクトリ entry 3件を含むため5行）。JAR 内 JSON とソース JSON の一致（diff 無し）を確認済み。
- JSON 3本（データ2本＋`run/kprobe_cuisine.json`）は構文確認済み（エラー0）。

## 実機確認

この段ではクライアントを起動していない（実機検証は後段で親が1本ずつ回す）。

- kprobe シナリオ案: `run/kprobe_cuisine.json`
  - Cuisine Delight の JEI カテゴリは `cuisinedelight:cuisine`
    （`CuisineRecipeCategory` のコンストラクタが `loc("cuisine")` を渡すことを JAR の javap で確認）。
    ただし JEI カテゴリが数えるのは plate cuisine レシピであり、食材 entry 自体はレシピ ID を持たない。
    そのため JEI 側は「カテゴリが存在してレシピが載る」ことの確認に留め、
    食材登録そのものは「起動ログに `cuisinedelight_config` / `cuisine_twilight_compat` を名指しする
    ERROR・WARN 行が無い」こと（assert 2件、どちら向きの行も拾う形）で見る。
  - 親が実機で流す時はこのシナリオの JEI ステップ通過と assert 通過に加え、
    フライパンに `raw_venison` を入れて焼き上がりが `cooked_venison` に変わる目視確認が要る。

## 未解決

- 実機（Mac 開発クライアント／Windows 実プレイ環境）での確認はまだ。
- 独立レビューはまだ。
- アイコン（`logo.png`）は未配置。`logoFile` 行は残してあるだけなので、アイコンを入れるまでは
  ロゴ表示が無い（または欠落警告が出る可能性がある）。
- CurseForge への公開、GitHub repo の作成・push は未実施（ローカル commit のみ）。
