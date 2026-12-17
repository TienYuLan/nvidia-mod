SUMMARY = "This is the source release of the NVIDIA Linux open GPU kernel modules"
DESCRIPTION = "${SUMMARY}"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=1d5fa2a493e937d5a4b96e5e03b90f7c"

# nvidia.ko install_dir -> /lib/modules/5.15.150-yocto-standard/kernel/drivers/video

inherit module kernel-module-split

SRCREV = "ea4c27fad63a607e663732842221ef619156ec24"

SRC_URI = "git://github.com/NVIDIA/open-gpu-kernel-modules.git;protocol=https;branch=main \
           file://0001-Add-5-EXTRA_CFLAGS-that-can-pass-nvidia-conftest.patch \
          "
SRC_URI[sha256sum] = "95fd1670b35d03eaaf05f20ab16eed546522ff0e27152650a2dd14cbc0b19191"

S = "${WORKDIR}/git"

# nvidia driver failure at do_package task while KERNEL_SPLIT_MODULES = 1. 
KERNEL_SPLIT_MODULES = "0"

# EXTRA_OEMAKE is for oe_runmake. KERNEL_SOURCES change to point yocto's kernel source because nvidia Makefile
EXTRA_OEMAKE = " KERNEL_SOURCES='${STAGING_KERNEL_BUILDDIR}' "

do_compile(){
    oe_runmake modules -j$(nproc)
    mv ${S}/kernel-open/Module.symvers ${S}
}

FILES:${PN} += "/etc/modules-load.d"

RPROVIDES:${PN} += "kernel-module-nvidia"
