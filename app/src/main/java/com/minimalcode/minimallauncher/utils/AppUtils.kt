package com.minimalcode.minimallauncher.utils

import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telecom.TelecomManager

object AppUtils {
    fun getDefaultDialer(context: Context): String? {
        val telecomManager =
            context.getSystemService(Context.TELECOM_SERVICE) as TelecomManager
        return telecomManager.defaultDialerPackage
    }

    fun getDefaultSms(context: Context): String? {
        return Telephony.Sms.getDefaultSmsPackage(context)
    }

    fun launchApp(context: Context, packageName: String) {
        val intent = context.packageManager
            .getLaunchIntentForPackage(packageName)

        intent?.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        intent?.let { context.startActivity(it) }
    }

}