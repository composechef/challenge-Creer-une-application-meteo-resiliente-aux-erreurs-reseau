package com.composechef.alize

import android.app.Application
import com.composechef.alize.di.AppContainer

class AlizeApplication : Application() {
    val container: AppContainer by lazy { AppContainer() }
}
