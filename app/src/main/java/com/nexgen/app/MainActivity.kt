package com.nexgen.app

import Z_Screen
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.Kids.ABC.Training.Alphabet.app.R
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.nexgen.app.app.components.NativeAdManager
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.A_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.B_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.C_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.D_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.E_Screen
import com.nexgen.app.app.screens.english.English_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.F_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.G_Screen
import com.nexgen.app.app.screens.general.GeneralKnowledgeScreen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.H_Screen
import com.nexgen.app.app.screens.home.HomeScreen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.I_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.J_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.K_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.L_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.LowerCaseLetterScreen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_A_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_B_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_C_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_D_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_E_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_F_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_G_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_H_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_I_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_J_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_K_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_L_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_M_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_N_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_O_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_P_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_Q_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_R_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_S_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_T_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_U_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_V_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_W_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_X_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_Y_Screen
import com.nexgen.app.app.screens.english.lowerAlphabets.seeall.small_Z_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.M_Screen
import com.nexgen.app.app.screens.math.Math_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.N_Screen
import com.nexgen.app.app.screens.math.counting.NumberScreen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.O_Screen
import com.nexgen.app.app.screens.onboarding.OnboardingScreen1
import com.nexgen.app.app.screens.onboarding.OnboardingScreen2
import com.nexgen.app.app.screens.onboarding.OnboardingScreen3
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.P_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.Q_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.R_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.S_Screen
import com.nexgen.app.app.screens.splash.SplashScreen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.T_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.U_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.UpperCaseLetterScreen
import com.nexgen.app.app.screens.urdu.urduAlphabets.UrduAlphabetScreen
import com.nexgen.app.app.screens.urdu.Urdu_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.V_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.W_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.X_Screen
import com.nexgen.app.app.screens.english.upperAlphabets.seeall.Y_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.ain_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.alif_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.be_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.che_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.daaal_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.daal_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.duaad_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.fa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.gaaf_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.ghen_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.ha_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.haa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.haaa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.jeem_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.kaaf_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.kha_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.laam_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.meem_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no10_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no1_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no2_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no3_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no4_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no5_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no6_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no7_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no8_Screen
import com.nexgen.app.app.screens.math.counting.seeall.no9_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.noon_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.pe_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.qaaf_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.raa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.raaa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.saad_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.se_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.seen_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.sheen_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.taa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.te_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.toa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.wow_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.ya_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.yaa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.zaa_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.zaal_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.zhe_Screen
import com.nexgen.app.app.screens.urdu.urduAlphabets.seealll.zoa_Screen
import com.nexgen.app.app.theme.CuriousCornerTheme
import com.nexgen.app.app.utils.PreferencesUtil
import com.nexgen.app.app.utils.PreferencesUtil.Companion.IS_STARTER_SCREEN_SHOWN

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
       // AdManager.loadAd(this)
        // Add delay before loading native ad
//        Handler(Looper.getMainLooper()).postDelayed({
//           // NativeAdManager.loadAd(this)
//        }, 3000) // 3 seconds delay (3000 milliseconds)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            CuriousCornerTheme {
                AppNavigation(navController)
            }
        }
    }
//    override fun onResume() {
//        super.onResume()
//        AdManager.loadAd(this)
//    }
//    override fun onDestroy() {
//        super.onDestroy()
//       // NativeAdManager.destroyNativeAd() // Make sure to clean up
//    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
//    // Handle back press
//    BackHandler(enabled = navController.currentDestination?.route != "home") {
//        navController.navigate("home") {
//            // Clear the back stack and prevent going back to the previous screen
//            popUpTo(navController.graph.startDestinationId) { inclusive = true }
//        }
//    }

    NavHost(navController = navController, startDestination = "splash_screen") {
        composable("splash_screen") { SplashScreen(onSplashComplete = {

            if (PreferencesUtil.getBooleanValue(IS_STARTER_SCREEN_SHOWN, false)){
                navController.navigate("home") {
                    popUpTo("splash_screen") { inclusive = true }
                    launchSingleTop = true
                }

            }else{
                navController.navigate("onboard1") {
                    popUpTo("splash_screen") { inclusive = true }
                    launchSingleTop = true
                }

            }


        }) }
        composable("onboard1") { OnboardingScreen1(navController) }
        composable("onboard2") { OnboardingScreen2(navController) }
        composable("onboard3") { OnboardingScreen3(navController) }
        composable("home") { HomeScreen(navController) }
        composable("english"){ English_Screen(navController
        , onMoveToUpperCaseLetterScreen = {
            navController.navigate("upper_case_letter_screen")

            },onMoveToLowerCaseLetterScreen = {navController.navigate("lower_case_letter_screen")}) }
        composable("urdu"){ Urdu_Screen(navController) }
        composable("math"){ Math_Screen(navController) }
        composable("general_knowledge"){ GeneralKnowledgeScreen(navController) }
        composable("upper_case_letter_screen") { UpperCaseLetterScreen(navController) }
        // 1️⃣ — List of letters (a-z)
        composable("lower_case_letter_screen") { LowerCaseLetterScreen(navController) }
        composable("number_screen") { NumberScreen(navController) }
        composable("urdu_letter_screen") { UrduAlphabetScreen(navController) }
        composable("a_screen"){ A_Screen(navController) }
        composable("b_screen"){ B_Screen(navController) }
        composable("c_screen"){ C_Screen(navController) }
        composable("d_screen"){ D_Screen(navController) }
        composable("e_screen"){ E_Screen(navController) }
        composable("f_screen"){ F_Screen(navController) }
        composable("g_screen"){ G_Screen(navController) }
        composable("h_screen"){ H_Screen(navController) }
        composable("i_screen"){ I_Screen(navController) }
        composable("j_screen"){ J_Screen(navController) }
        composable("k_screen"){ K_Screen(navController) }
        composable("l_screen"){ L_Screen(navController) }
        composable("m_screen"){ M_Screen(navController) }
        composable("n_screen"){ N_Screen(navController) }
        composable("o_screen"){ O_Screen(navController) }
        composable("p_screen"){ P_Screen(navController) }
        composable("q_screen"){ Q_Screen(navController) }
        composable("r_screen"){ R_Screen(navController) }
        composable("s_screen"){ S_Screen(navController) }
        composable("t_screen"){ T_Screen(navController) }
        composable("u_screen"){ U_Screen(navController) }
        composable("v_screen"){ V_Screen(navController) }
        composable("w_screen"){ W_Screen(navController) }
        composable("x_screen"){ X_Screen(navController) }
        composable("y_screen"){ Y_Screen(navController) }
        composable("z_screen"){ Z_Screen(navController) }
        composable("no1_screen"){ no1_Screen(navController) }
        composable("no2_screen"){ no2_Screen(navController) }
        composable("no3_screen"){ no3_Screen(navController) }
        composable("no4_screen"){ no4_Screen(navController) }
        composable("no5_screen"){ no5_Screen(navController) }
        composable("no6_screen"){ no6_Screen(navController) }
        composable("no7_screen"){ no7_Screen(navController) }
        composable("no8_screen"){ no8_Screen(navController) }
        composable("no9_screen"){ no9_Screen(navController) }
        composable("no10_screen"){ no10_Screen(navController) }
        composable("small_a_screen"){ small_A_Screen(navController) }
        composable("small_b_screen"){ small_B_Screen(navController) }
        composable("small_c_screen"){ small_C_Screen(navController) }
        composable("small_d_screen"){ small_D_Screen(navController) }
        composable("small_e_screen"){ small_E_Screen(navController) }
        composable("small_f_screen"){ small_F_Screen(navController) }
        composable("small_g_screen"){ small_G_Screen(navController) }
        composable("small_h_screen"){ small_H_Screen(navController) }
        composable("small_i_screen"){ small_I_Screen(navController) }
        composable("small_j_screen"){ small_J_Screen(navController) }
        composable("small_k_screen"){ small_K_Screen(navController) }
        composable("small_l_screen"){ small_L_Screen(navController) }
        composable("small_m_screen"){ small_M_Screen(navController) }
        composable("small_n_screen"){ small_N_Screen(navController) }
        composable("small_o_screen"){ small_O_Screen(navController) }
        composable("small_p_screen"){ small_P_Screen(navController) }
        composable("small_q_screen"){ small_Q_Screen(navController) }
        composable("small_r_screen"){ small_R_Screen(navController) }
        composable("small_s_screen"){ small_S_Screen(navController) }
        composable("small_t_screen"){ small_T_Screen(navController) }
        composable("small_u_screen"){ small_U_Screen(navController) }
        composable("small_v_screen"){ small_V_Screen(navController) }
        composable("small_w_screen"){ small_W_Screen(navController) }
        composable("small_x_screen"){ small_X_Screen(navController) }
        composable("small_y_screen"){ small_Y_Screen(navController) }
        composable("small_z_screen"){ small_Z_Screen(navController) }
        composable("alif_screen"){ alif_Screen(navController) }
        composable("baa_screen"){ be_Screen(navController) }
        composable("paa_screen"){ pe_Screen(navController) }
        composable("ta_screen"){ te_Screen(navController) }
        composable("taa_screen"){ taa_Screen(navController) }
        composable("saa_screen"){ se_Screen(navController) }
        composable("jeem_screen"){ jeem_Screen(navController) }
        composable("che_screen"){ che_Screen(navController) }
        composable("ha_screen"){ ha_Screen(navController) }
        composable("kha_screen"){ kha_Screen(navController) }
        composable("daal_screen"){ daal_Screen(navController) }
        composable("daaal_screen"){ daaal_Screen(navController) }
        composable("zaal_screen"){ zaal_Screen(navController) }
        composable("raa_screen"){ raa_Screen(navController) }
        composable("zaa_screen"){ zaa_Screen(navController) }
        composable("seen_screen"){ seen_Screen(navController) }
        composable("sheen_screen"){ sheen_Screen(navController) }
        composable("saad_screen"){ saad_Screen(navController) }
        composable("duaad_screen"){ duaad_Screen(navController) }
        composable("toa_screen"){ toa_Screen(navController) }
        composable("zoa_screen"){ zoa_Screen(navController) }
        composable("ain_screen"){ ain_Screen(navController) }
        composable("ghen_screen"){ ghen_Screen(navController) }
        composable("fa_screen"){ fa_Screen(navController) }
        composable("qaaf_screen"){ qaaf_Screen(navController) }
        composable("kaaf_screen"){ kaaf_Screen(navController) }
        composable("gaaf_screen"){ gaaf_Screen(navController) }
        composable("laam_screen"){ laam_Screen(navController) }
        composable("meem_screen"){ meem_Screen(navController) }
        composable("noon_screen"){ noon_Screen(navController) }
        composable("wow_screen"){ wow_Screen(navController) }
        composable("haaa_screen"){ haaa_Screen(navController) }
        composable("haa_screen"){ haa_Screen(navController) }
        composable("ya_screen"){ ya_Screen(navController) }
        composable("yaa_screen"){ yaa_Screen(navController) }
        composable("zhe_screen"){ zhe_Screen(navController) }
        composable("raaa_screen"){ raaa_Screen(navController) }
    }

}

@Composable
fun NativeAdView(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val nativeAd = NativeAdManager.getNativeAd()

    if (nativeAd != null) {
        AndroidView(
            modifier = modifier,
            factory = { ctx ->
                val adView = LayoutInflater.from(ctx).inflate(R.layout.native_ad_layout, null) as NativeAdView
                populateNativeAdView(nativeAd, adView)
                adView
            }
        )
    } else {
        Text("Ad loading...")
    }
}

fun populateNativeAdView(nativeAd: NativeAd, adView: NativeAdView) {
    // Set the headline
    val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
    headlineView.text = nativeAd.headline
    adView.headlineView = headlineView

    // Set the body
    val bodyView = adView.findViewById<TextView>(R.id.ad_body)
    if (nativeAd.body != null) {
        bodyView.text = nativeAd.body
        bodyView.visibility = View.VISIBLE
    } else {
        bodyView.visibility = View.GONE
    }
    adView.bodyView = bodyView

    // Set the image
    val imageView = adView.findViewById<ImageView>(R.id.ad_image)
    val images = nativeAd.images
    if (images != null && images.isNotEmpty()) {
        imageView.setImageDrawable(images[0].drawable)
        imageView.visibility = View.VISIBLE
    } else {
        imageView.visibility = View.GONE
    }
    adView.imageView = imageView

    // Set the call to action button
    val callToActionView = adView.findViewById<Button>(R.id.ad_call_to_action)
    if (nativeAd.callToAction != null) {
        callToActionView.text = nativeAd.callToAction
        callToActionView.visibility = View.VISIBLE
    } else {
        callToActionView.visibility = View.GONE
    }
    adView.callToActionView = callToActionView
}

