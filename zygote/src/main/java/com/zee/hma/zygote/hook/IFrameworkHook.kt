package com.zee.hma.zygote.hook

import com.zee.hma.zygote.service.UserService

interface IFrameworkHook {
    @Suppress("PropertyName")
    val TAG: String

    val service get() = UserService.service!!
    val hooker get() = service.hooker
    val dataHolder get() = service.dataHolder
    val pms get() = service.pms
    val config get() = service.getConfig()
    val systemApps get() = service.systemApps

    fun getEnabledSettingsPresets(caller: String) =
        config.scope[caller]?.applySettingsPresets.orEmpty()

    fun load()
}
