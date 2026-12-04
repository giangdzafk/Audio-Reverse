package com.wavez.base.storage.onboarding

import android.os.Bundle
import com.wavez.base.App
import com.wavez.base.BuildConfig
import com.wavez.base.R
import com.google.firebase.analytics.FirebaseAnalytics

object OnboardingProvider {

    val ONBOARD_02 = BoardingData(
        index = 2,
        imageID = R.drawable.img_onb_record_reverse,
        labelID = R.string.title_onb_1,
        desID = R.string.content_onb_1,
    )

    val ONBOARD_03 = BoardingData(
        index = 3,
        imageID = R.drawable.img_onb_mic,
        labelID = R.string.title_onb_2,
        desID = R.string.content_onb_2,
    )

    private val habits = listOf<Habits>(
        Habits(1, R.string.habit_1, R.drawable.img_use_word_guess, "Word guess"),
        Habits(2, R.string.habit_2, R.drawable.img_use_prank_friends, "Prank friend"),
        Habits(3, R.string.habit_3, R.drawable.img_use_reverse_song, "Reverse song"),
        Habits(4, R.string.habit_4, R.drawable.img_use_funny_clip, "Funny clip")

    )

    fun getHabits(): List<Habits> = habits

    fun pushEvent(data: List<Habits>) {
        if (data.isNotEmpty()) {
            data.forEach {
                logEventHabit(it.event)
            }
        }
    }

    private fun logEventHabit(name: String) {
        if (BuildConfig.DEBUG) {
            return
        }
        val bundle = Bundle().apply {
            putString("hobby_name", name)
        }
        FirebaseAnalytics.getInstance(App.appContext()).logEvent("onb1_hobby", bundle)
    }
}
