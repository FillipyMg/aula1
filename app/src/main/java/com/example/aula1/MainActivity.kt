package com.example.aula1

import android.nfc.Tag
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "INFOTESTE"

    /* Activity é criada */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.i(TAG, "OnCreate")

    }

    /* Activity está visível ao usuário */
    override fun onStart() {
        super.onStart()
        Log.i(TAG, "OnStart")
    }

    /* Activity pronta para uso */
    override fun onResume() {
        super.onResume()
        Log.i(TAG, "OnResume")
    }

    /* Saindo da Activity */
    override fun onPause() {
        super.onPause()
        Log.i(TAG, "OnPause")
    }

    /* Activity invisível */
    override fun onStop() {
        super.onStop()
        Log.i(TAG, "OnStop")
    }

    /* Fechando Activity */
    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "OnDestroy")
    }
}