package com.nexgen.app.app.components

import android.app.Activity
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

object AdManager {
    private var mInterstitialAd: InterstitialAd? = null
    private const val TAG = "AdManager"

    fun loadAd(activity: Activity) {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(activity, "ca-app-pub-4002411918865138/3885034337", adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    mInterstitialAd = interstitialAd
                    Log.i(TAG, "onAdLoaded")
                    setFullScreenContentCallback()
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.d(TAG, loadAdError.toString())
                    mInterstitialAd = null
                }
            })
    }

    private fun setFullScreenContentCallback() {
        mInterstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdClicked() {
                Log.d(TAG, "Ad was clicked.")
            }

            override fun onAdDismissedFullScreenContent() {
                Log.d(TAG, "Ad dismissed fullscreen content.")
                mInterstitialAd = null
                // Optionally load a new ad

                CoroutineScope(Dispatchers.Main).launch {
                    ActivityEventManager.sendEvent(ActivityEvent.ResumeMedia)

                }
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                Log.e(TAG, "Ad failed to show fullscreen content.")
                mInterstitialAd = null
            }

            override fun onAdImpression() {
                Log.d(TAG, "Ad recorded an impression.")
            }

            override fun onAdShowedFullScreenContent() {
                Log.d(TAG, "Ad showed fullscreen content.")

                CoroutineScope(Dispatchers.Main).launch {
                    ActivityEventManager.sendEvent(ActivityEvent.PauseMedia)
                }
            }
        }
    }

    fun showAd(activity: Activity) {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(activity)
        } else {
            Log.d(TAG, "The interstitial ad wasn't ready yet.")
            // Optionally, you can load a new ad here
        }
    }
}


object ActivityEventManager{
    private val _event = MutableSharedFlow<ActivityEvent>()
    val events=_event.asSharedFlow()

    suspend fun sendEvent(event:ActivityEvent){
        _event.emit(event)
    }


}


sealed class  ActivityEvent{
    object PauseMedia:ActivityEvent()
object ResumeMedia:ActivityEvent()
    object StopMedia:ActivityEvent()



}
