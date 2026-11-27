package com.campus.lostfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.campus.lostfound.data.work.ItemSyncWorker
import com.campus.lostfound.ui.theme.LostFoundTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        runCatching { ItemSyncWorker.schedulePeriodicSync(applicationContext) }
        setContent { LostFoundTheme { LostFoundApp() } }
    }
}
