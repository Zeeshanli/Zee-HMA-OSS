package com.zee.hma.zygote.hook

import android.os.Binder
import android.os.Build
import androidx.annotation.RequiresApi
import com.zee.hma.zygote.util.ServiceUtils.getPackageNameFromPackageSettings
import com.zee.hma.zygote.util.ServiceUtils.getPackagesForUidLocal
import com.zee.hma.zygote.util.ZLUtils.getArgument
import com.zee.hma.zygote.util.ZygoteConstants.APPS_FILTER_CLASS
import com.zee.hma.zygote.util.ZygoteConstants.PACKAGE_MANAGER_SERVICE_CLASS

@RequiresApi(Build.VERSION_CODES.R)
class PmsHookTarget30 : PmsHookTarget29N30() {
    override val TAG = "PmsHookTarget30"

    override fun load() {
        super.load()

        hooker.apply {
            hookBefore(
                PACKAGE_MANAGER_SERVICE_CLASS,
                "getPackageSetting",
            ) { methodName, frame, returnValue ->
                applyPackageHiding(
                    methodName,
                    returnValue,
                    { Binder.getCallingUid() },
                    { frame.getArgument(1) as? String },
                    ::getPackagesForUidLocal,
                    null,
                )
            }

            hookBefore(
                APPS_FILTER_CLASS,
                "shouldFilterApplication",
            ) { methodName, frame, returnValue ->
                applyPackageHiding(
                    methodName,
                    returnValue,
                    { frame.getArgument(1) as Int },
                    { getPackageNameFromPackageSettings(frame.getArgument(3)) },
                    ::getPackagesForUidLocal,
                    true,
                )
            }
        }
    }
}
