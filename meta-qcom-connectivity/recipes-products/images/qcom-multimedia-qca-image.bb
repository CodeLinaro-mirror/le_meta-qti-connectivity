require recipes-products/images/qcom-multimedia-image.bb

SUMMARY = "Multimedia image with the downstream Hamilton (qcacld) WLAN driver instead of ath11k"

CORE_IMAGE_BASE_INSTALL += " qcacld32-ll-hamilton net-tools sysstat "
