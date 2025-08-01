package com.example.learnainmals

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import java.io.File


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //to delete Audio files from cache
        deleteCache(this.cacheDir)
    }

    private fun deleteCache(cacheDir: File) {

        cacheDir.listFiles()?.forEach { file ->
            file.delete()
        }

    }

}