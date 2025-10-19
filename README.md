<!-- omit in toc -->
# 数当てゲーム

<!-- omit in toc -->
### 目次

- [概要](#概要)
- [実行方法](#実行方法)
- [ディレクトリ構成](#ディレクトリ構成)

## 概要

4つのレベルで遊べる数当てゲームです

## 実行方法

1. このリポジトリをクローン
   ```bash
   git clone https://github.com/kotonekanno/number-guessing-game
   ```
2. **JDK 11以上**をインストール
   - macOS/Linux: `sudo apt install openjdk-17-jdk`など
   - Windows: [Adoptium](https://adoptium.net/)からインストール
3. **Maven**をインストール（依存管理用）
   - macOS/Linux: `sudo apt install maven`
   - Windows: [Maven公式](https://maven.apache.org/download.cgi)からインストール
4. `number-guessing-game`に移動
   ```bash
   cd path/to/number-guessing-game
   ```
5. 実行
   ```bash
   mvn spring-boot:run
   ```
6. `http://localhost:8080/`にアクセス

## ディレクトリ構成

```
NumberGuessingWeb/
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/example/numberguessing/
│  │  │      ├─ NumberGuessingWebApplication.java
│  │  │      ├─ controller/
│  │  │      │    └─ GameController.java
│  │  │      └─ model/
│  │  │           └─ Game.java
│  │  └─ resources/
│  │       ├─ templates/
│  │       │    └─ index.html
│  │       └─ application.properties
├─ pom.xml
```