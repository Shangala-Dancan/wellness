package com.example.paawellness

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    var mInterstitialAd: InterstitialAd?=null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        MobileAds.initialize(this)
        val adview=findViewById<AdView>(R.id.adview)

        val adrequest= AdRequest.Builder().build()
        adview.loadAd(adrequest)

        loadInterstitalad()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nutrition=findViewById<Button>(R.id.nutrition)

        nutrition.setOnClickListener {
            val intent= Intent(this, Nutrition::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
    }

    private fun showInterstitialAd() {
        if (mInterstitialAd!=null){
            mInterstitialAd?.show(this)
        }
    }

    private fun loadInterstitalad() {
        val adRequest= AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd=ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd=null
                }
            }
        )
    }
}