SCMVERSION = "n"

FILESEXTRAPATHS:prepend := "${BSPDIR}/sources:${THISDIR}/files:"

MAINLINE_PRESENT = "${@os.path.exists('${BSPDIR}/sources/kernel')}"

python __anonymous () {
    d.setVar("PATCH_FOLDER", "lk-${KERNELVERSION}")
    d.setVar("ADDON_FOLDER", "lk-addon-${KERNELVERSION}")

    if (d.getVar("MAINLINE_PRESENT", True) == 'True'):
        d.setVar("SRC_URI", "file://kernel/ ")
        d.appendVar("SRC_URI", " file://config/defconfig_${KERNELVERSION}")
        d.setVar("S", "${WORKDIR}/kernel")
}

DEFCONFIG = "defconfig_${KERNELVERSION}"
DEFCONFIG:imx95-19x19-lpddr5-evk = "defconfig_${KERNELVERSION}_imx95"

SRC_URI += "file://config/${DEFCONFIG}"

SRC_URI += " \
	file://${PATCH_FOLDER}/0001-update-dts-to-support-Hamilton-Chip.patch \
	file://${PATCH_FOLDER}/0003-cfg80211-Add-MLO-backport-flag.patch \
	file://${PATCH_FOLDER}/0005-kernel-fix-the-issue-ttyLP1-is-missed-if-QC-BT-is-us.patch \
	file://${PATCH_FOLDER}/0011-msi-revert-code-genirq-msi-cache-the-latest-msi-msg.patch \
	file://${PATCH_FOLDER}/0013-Bluetooth-hci_qca-Support-QCA-Auto-chips.patch \
"

SRC_URI:append:imx95-19x19-lpddr5-evk = " \
	file://${PATCH_FOLDER}/0014-dts-support-HMT-chip-at-i.mx95-board.patch \
	file://${PATCH_FOLDER}/0015-iommu-domain-for-QCA-HMT-and-ENETC-10G.patch \
	file://${PATCH_FOLDER}/0017-ethenet-use-only-4-cpu-core-to-transmit-data-at-ethe.patch \
	file://${PATCH_FOLDER}/0018-dts-imx95-19x19-evk-uart5-as-tty-device.patch \
"

do_copy_defconfig:append() {
    cat ${UNPACKDIR}/config/${DEFCONFIG} >> ${B}/.config
}
