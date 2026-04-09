package com.example.swala_wellnessapp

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
    //create a private variable to hold the interstitial
    private var mInterstitialad : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //initialize Admob Add
        MobileAds.initialize(this)
        val adview = findViewById<AdView>(R.id.Adview)
        val adRequest = AdRequest.Builder().build()
        //load banner ad
        adview.loadAd(adRequest)
        //load the interstital ad

        loadInterstitialAd()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find views by id
        val healthy_tips = findViewById<Button>(R.id.healthy_tips)
        val nutrition_Advice = findViewById<Button>(R.id.nutrition_advice)
        val meditation = findViewById<Button>(R.id.meditation)
        val check_progress = findViewById<Button>(R.id.check_progress)
        val dailyMotivation = findViewById<Button>(R.id.daily_motivation)
        val startExercise = findViewById<Button>(R.id.start_exercise)
        val weekly_goals = findViewById<Button>(R.id.weekly_goals)

        healthy_tips.setOnClickListener {
            val intent = Intent(applicationContext, Healthy_tips::class.java)
            startActivity(intent)
        }
        //second intent
        nutrition_Advice.setOnClickListener {
            val intent = Intent(applicationContext, Nutrition_Advice::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
        //third intent
        meditation.setOnClickListener {
            val intent = Intent(applicationContext, Meditation::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
        //fourth intent
        check_progress.setOnClickListener {
            val intent = Intent(applicationContext, Check_progress::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
        //fifth intent
        dailyMotivation.setOnClickListener {
            val intent = Intent(applicationContext, check_progress::class.java)
            startActivity(intent)
        }
        //sixth intent
        startExercise.setOnClickListener {
            val intent = Intent(applicationContext, Start_exercise::class.java)
            startActivity(intent)
            showInterstitialAd()

            //seventh intent
            weekly_goals.setOnClickListener {
                val intent = Intent(applicationContext, weekly_goals::class.java)
                startActivity(intent)
                showInterstitialAd()
            }

        }
    }
    //load the interstitial ad
    fun loadInterstitialAd(){
        //requesing ad from admob
        val adRequest = AdRequest.Builder().build()
        //loading
        InterstitialAd.load(
           this,
            "ca-app-pub-3940256099942544/1033173712",//test id
            adRequest,
            object : InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                   mInterstitialad  = ad//load the ad and store it in our member variable
                }//end
                //set the ad to null if it fails eg network gfailure
                override fun onAdFailedToLoad(ad: LoadAdError) {
                    mInterstitialad = null
                }
            }


        )
    }
    //display the ad in this activity
    fun showInterstitialAd(){
        if (mInterstitialad != null){
            mInterstitialad?.show(this)
        }
    }
}