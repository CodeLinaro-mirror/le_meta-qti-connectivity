DESCRIPTION = "Hamilton (kiwi) INI — WCNSS_qcom_cfg.ini shipped in-recipe under files/."
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://WCNSS_qcom_cfg.ini;beginline=1;endline=2;md5=371d8937b7cf4df7a8617c465f1d955c"

SRC_URI = " \
    file://WCNSS_qcom_cfg.ini \
    file://10-hamilton-wlan.link \
    file://ram-dump-umh.sh \
"

S = "${UNPACKDIR}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${nonarch_base_libdir}/firmware/wlan/qca_cld/kiwi
    install -m 0644 ${S}/WCNSS_qcom_cfg.ini \
        ${D}${nonarch_base_libdir}/firmware/wlan/qca_cld/kiwi/WCNSS_qcom_cfg.ini
    install -d ${D}${nonarch_libdir}/systemd/network
    install -m 0644 ${S}/10-hamilton-wlan.link ${D}${nonarch_libdir}/systemd/network/10-hamilton-wlan.link
    install -d ${D}${sbindir}
    install -m 0755 ${S}/ram-dump-umh.sh ${D}${sbindir}/ram-dump
}

FILES:${PN} = " \
    ${nonarch_base_libdir}/firmware/wlan/qca_cld/kiwi/WCNSS_qcom_cfg.ini \
    ${nonarch_libdir}/systemd/network/10-hamilton-wlan.link \
    ${sbindir}/ram-dump \
"

RDEPENDS:${PN} += "bash findutils coreutils"

INSANE_SKIP:${PN} += "already-stripped ldflags arch buildpaths file-rdeps libdir staticdev"
INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:iq-9075-evk = "(.*)"
