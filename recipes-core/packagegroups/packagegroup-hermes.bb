SUMMARY = "Hermes Agent native runtime stack"
LICENSE = "MIT"

PACKAGE_ARCH = "${TUNE_PKGARCH}"
COMPATIBLE_HOST = "aarch64.*-linux"

inherit packagegroup

RDEPENDS:${PN} = "\
    hermes-python \
    hermes-agent \
    lubancat-nodejs \
    ripgrep \
    mihomo \
"
