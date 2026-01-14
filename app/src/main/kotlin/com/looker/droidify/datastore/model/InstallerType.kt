package com.looker.droidify.datastore.model


enum class InstallerType {
    LEGACY,
    SESSION,
    SHIZUKU,
    ROOT;

    companion object {
        val Default: InstallerType = SESSION
    }
}
