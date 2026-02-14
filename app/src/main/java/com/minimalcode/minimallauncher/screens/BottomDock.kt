package com.minimalcode.minimallauncher.screens

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.minimalcode.minimallauncher.utils.AppUtils
import com.minimalcode.minimallauncher.utils.AppUtils.getDefaultDialer
import com.minimalcode.minimallauncher.utils.AppUtils.getDefaultSms
import com.minimalcode.minimallauncher.utils.AppUtils.launchApp

@Composable
fun BottomDock(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    val dialerPackage = remember { getDefaultDialer(context) }
    val smsPackage = remember { getDefaultSms(context) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "Call",
            color = Color.White,
            modifier = Modifier.clickable {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }


        )

        Text(
            text = "Messages",
            color = Color.White,
            modifier = Modifier.clickable {
                val intent = Intent(Intent.ACTION_MAIN)
                intent.addCategory(Intent.CATEGORY_APP_MESSAGING)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }
        )
    }
}
