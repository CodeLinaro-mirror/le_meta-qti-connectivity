#Standalone Automotive image BBFILE for iMX8 platform
#The project specific tasks needs to be added in specific
#project related include file, ${PROJECTID}-image.inc file.

IMAGE_INSTALL = "packagegroup-core-boot ${CORE_IMAGE_EXTRA_INSTALL}"

IMAGE_LINGUAS = " "

inherit core-image
require recipes-products/images/standalone-imx8auto-image-prop.bb

IMAGE_ROOTFS_SIZE ?= "557056"
IMAGE_ROOTFS_EXTRA_SPACE:append = "${@bb.utils.contains("DISTRO_FEATURES", "systemd", " + 4096", "" ,d)}"

#Common required tools
IMAGE_INSTALL += "iw"
IMAGE_INSTALL += "tcpdump"
IMAGE_INSTALL += "wireless-tools"
IMAGE_INSTALL += "iperf2"
IMAGE_INSTALL += "iperf3"
IMAGE_INSTALL += "pciutils"
IMAGE_INSTALL += "iputils"
IMAGE_INSTALL += "bridge-utils"
IMAGE_INSTALL += "openssh"
IMAGE_INSTALL += "packagegroup-core-ssh-openssh"
IMAGE_INSTALL += "openssh-sftp-server"
IMAGE_INSTALL += "iptables"
IMAGE_INSTALL += "firmware-imx-vpu-amphion"
IMAGE_INSTALL += "perf"
IMAGE_INSTALL += "sysstat"
IMAGE_INSTALL += "ethtool"

# Bluetooth / Wlan packages: see qca-wlan-bt-image.inc
require recipes-products/images/qca-wlan-bt-image.inc