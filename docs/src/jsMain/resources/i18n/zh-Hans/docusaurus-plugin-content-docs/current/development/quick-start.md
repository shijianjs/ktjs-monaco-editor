---
sidebar_position: 1
title: 构建与测试
---

# 构建与测试

这一页面向修改 `ktjs-monaco-editor` 仓库本身的人。只使用这个包的读者不需要了解这里的构建流程。

## 环境要求

- JDK 21 或更新；Gradle wrapper 已提交（9.4.1）。
- Node 与 npm 由 Kotlin Gradle 插件自动下载，`kotlin.js.yarn=false` 保持 npm 为包管理器。
- 第一次跑 demo 的端到端测试时，由 `./gradlew :demo:installPlaywrightBrowsers` 下载 Chromium。

## 构建与测试

```bash
./gradlew build                       # 编译、Detekt、生成声明一致性检查
./gradlew :demo:installPlaywrightBrowsers
./gradlew :demo:e2eTest               # 演示页的 Playwright 端到端套件
./gradlew :docs:docusaurusBuild       # 本文档站
./gradlew pagesSite                   # 文档在 /，demo 在 /demo/，Dokka 在 /api/
```

封装模块自己的 `jsBrowserTest` 目前被禁用：Kotlin 的测试 bundle 加载不了 monaco 的 CSS 规则（见
`docs/development/technical-decisions.md` §8）。demo 的 Playwright 套件对着生产 bundle 端到端覆盖封装，
同时检查 CSS、worker 这类打包问题。

## 重新生成声明

`scripts/generate-api.py` 读取 `package.json` 锁定的 `monaco-editor` 版本，生成声明与覆盖率报告：

```bash
./gradlew :ktjs-monaco-editor:kotlinNpmInstall
python scripts/generate-api.py
python scripts/generate-api.py --coverage
./gradlew :ktjs-monaco-editor:compileKotlinJs
```

不要手改生成文件；要改就改生成器。CI 会重跑生成器并在有 diff 时失败。发布由 `.github/workflows/release.yml`
签名、打包并注册到共享的 Maven Central hub。

## 更多开发文档

仓库内的 `docs/development/coverage.md` 与 `technical-decisions.md` 记录覆盖清单与建模决策。
