# Wi-Fi / Bluetooth packages shared by the standalone images; the Wi-Fi driver is selected by PROJECT_CHIP.
# Maintained by baseline-build (unify_wlan_bt_bbfile.py).

#Bluetooth software
IMAGE_INSTALL += "rfkill"
IMAGE_INSTALL += "bluez5"
IMAGE_INSTALL += "kernel-module-hci-uart"

#Wlan tools common
IMAGE_INSTALL += "wpa-supplicant"
IMAGE_INSTALL += "wlan-sigmadut"
IMAGE_INSTALL += "wlan-config"
IMAGE_INSTALL += "rng-tools"

# First 7 characters of PROJECTID, e.g. QCA6698AULE21 -> QCA6698
PROJECT_CHIP = "${@(d.getVar('PROJECTID') or '')[:7].upper()}"

#Wlan driver
IMAGE_INSTALL += "wlan-cnss-core"
IMAGE_INSTALL += "${@'qcacld32-ll-rome' if d.getVar('PROJECT_CHIP') == 'QCA6574' else ''}"
IMAGE_INSTALL += "${@'qcacld-ll-genoa' if d.getVar('PROJECT_CHIP') == 'QCA6595' else ''}"
IMAGE_INSTALL += "${@'qcacld32-ll-hasting' if d.getVar('PROJECT_CHIP') == 'QCA6696' else ''}"
IMAGE_INSTALL += "${@'qcacld32-ll-hsp' if d.getVar('PROJECT_CHIP') == 'QCA6698' else ''}"
IMAGE_INSTALL += "${@'qcacld32-ll-hamilton' if d.getVar('PROJECT_CHIP') == 'QCA67X7' else ''}"
