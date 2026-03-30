package com.example.appa1

import androidx.appcompat.app.AppCompActivity
import android.os.Bundle

class MorningActivity: AppComponentActivty(){
    override fun onCreate(savedInstanceState:Bundle?){
        super.oncreate(savedInstanceState)
        setContentView(R.layout.activity_morning)
    }
}