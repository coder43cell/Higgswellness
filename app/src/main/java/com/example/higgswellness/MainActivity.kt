package com.example.higgswellness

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
    private var mInterstitialAd: InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        initialize the mobile Ads
        MobileAds.initialize(applicationContext)
//        fetch the Adview by its id
        val adView=findViewById<AdView>(R.id.adview)
//        load the add view
        adView.loadAd(AdRequest.Builder().build())

        loadInterstitialAd()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the 8 buttons
        val healthbutton=findViewById<Button>(R.id.recipe)
        val nutritionbutton=findViewById<Button>(R.id.advice)
        val meditationbutton=findViewById<Button>(R.id.meditation)
        val hydrationbutton=findViewById<Button>(R.id.hydration)
        val exercisebutton=findViewById<Button>(R.id.exercise)
        val dailymotivationbutton=findViewById<Button>(R.id.motivation)
        val weeklygoalsbutton=findViewById<Button>(R.id.goals)
        val checkprogressbutton=findViewById<Button>(R.id.progress)
//        set onclick listener to the buttons and do explicit intent
        healthbutton.setOnClickListener {
            val intent= Intent(applicationContext, Healthactivity::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
//        ==================================
        nutritionbutton.setOnClickListener {
            val intent=Intent(applicationContext, NutritionActivity::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
//        ==================================

        meditationbutton.setOnClickListener {
            val intent=Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
//        ==================================

        hydrationbutton.setOnClickListener {
            val intent=Intent(applicationContext, HydrationActivity::class.java)
            startActivity(intent)
        }
//        ==================================

        exercisebutton.setOnClickListener {
            val intent=Intent(applicationContext, StartActivity::class.java)
            startActivity(intent)
        }
//        ==================================

        dailymotivationbutton.setOnClickListener {
            val intent=Intent(applicationContext, DailymotivationActivity::class.java)
            startActivity(intent)
        }
//        ==================================

        weeklygoalsbutton.setOnClickListener {
            val intent=Intent(applicationContext, WeeklyActivity::class.java)
            startActivity(intent)
        }
//        ==================================

        checkprogressbutton.setOnClickListener {
            val intent=Intent(applicationContext, Checkactivity::class.java)
            startActivity(intent)
        }



    }
    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()
        //Requests interstitial ads
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // Test ID
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }
    //Function checks if ad already running not to run another one and overlap - which is wrong
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }


}