SUMMARY = "Prebuilt BOOT.BIN for Zybo Z7-10"
LICENSE = "CLOSED"

SRC_URI = " \
    file://BOOT.BIN \
    file://zynq-zybo-z7.dtb \
"

S = "${WORKDIR}"

do_install() {
    install -d ${D}/boot
    install -m 0644 ${WORKDIR}/BOOT.BIN ${D}/boot/BOOT.BIN
    install -m 0644 ${WORKDIR}/zynq-zybo-z7.dtb ${D}/boot/zynq-zybo-z7.dtb
}

FILES:${PN} += " \
    /boot/BOOT.BIN \
    /boot/zynq-zybo-z7.dtb \
"