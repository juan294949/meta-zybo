FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

#setenv bootargs 'console=ttyPS0,115200 console=tty1 root=/dev/mmcblk0p2 rw rootwait'

# Unpack kernel in this address on RAM" 
#fatload mmc 0:1 0x01000000 uImage

# Unpack the device tree at this address on RAM"
#fatload mmc 0:1 0x02000000 zynq-zybo-z7.dtb

# bootm [Kernel_Address] [Ramdisk_Address] [Device_Tree_Address]
#bootz 0x01000040 - 0x02000000

SRC_URI:append = "file://boot.cmd.generic.root"


