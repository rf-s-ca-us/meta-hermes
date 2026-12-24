# meta-hermes

独立的 Yocto **scarthgap**（5.0 LTS）layer，面向 `aarch64` 平台提供原生 Hermes Agent 运行时栈与代理供给，从 `yocto-rk3566` 中拆分出来以支持跨板复用与独立发版。

## 依赖

`LAYERDEPENDS_hermes = "core openembedded-layer"`，依赖以下 collection：

- `core`（`poky/meta`）
- `openembedded-layer`（`meta-openembedded/meta-oe`）

由于 `hermes-agent` 依赖 `oe-core` 中带 `LICENSE_FLAGS = "commercial"` 的 `ffmpeg`，启用本层镜像时需在 `local.conf` 或 `kas` Feature YAML 中按需追加：

```bitbake
LICENSE_FLAGS_ACCEPTED:append = " commercial"
CORE_IMAGE_EXTRA_INSTALL += "packagegroup-hermes"
```

## 内容

| 路径 | 责任 |
|---|---|
| `recipes-core/packagegroups/packagegroup-hermes.bb` | 汇总 Hermes 原生运行时五件套 |
| `recipes-devtools/hermes-agent/` | Hermes Agent 0.21.2（git pin + `uv` 交叉 venv） |
| `recipes-devtools/hermes-python/` | 专用 CPython 3.11.16（aarch64 官方预编译） |
| `recipes-devtools/lubancat-nodejs/` | Node.js 22.23.2 LTS（aarch64 官方预编译） |
| `recipes-extended/ripgrep/` | ripgrep 15.2.0（aarch64 musl 静态） |
| `recipes-connectivity/mihomo/` | mihomo 1.19.30 + `mihomo.service` |

## 与 `yocto-rk3566` 的联动（两步升级）

`yocto-rk3566` 仅在启用 `kas/features/hermes.yml` 时按固定 commit SHA 拉取本仓：

1. 在本仓修改配方并推送到 `main`；
2. 回到 `yocto-rk3566` 更新 `kas/features/hermes.yml` 中的 `repos.meta-hermes.commit` 为新 40 位 SHA，触发 CI 构建与验证。

本仓为**公开仓**，严禁提交密钥、`.env`、订阅配置或第三方资料。

## Maintainer & Patches

- Maintainer: rf-s-ca <300875045+rf-s-ca@users.noreply.github.com>
- Patches: Submit pull requests or patches via https://github.com/rf-s-ca-us/meta-hermes
