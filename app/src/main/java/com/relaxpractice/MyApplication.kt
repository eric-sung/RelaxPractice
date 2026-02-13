package com.relaxpractice

import android.app.Application
import com.relaxpractice.data.database.AppDatabase

class MyApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
}
