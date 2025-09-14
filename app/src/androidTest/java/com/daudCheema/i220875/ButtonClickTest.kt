package com.daudCheema.i220875

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ActivityTestRule
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ButtonClickTest {

    @Rule
    @JvmField
    val activityRule = ActivityTestRule(MainActivity_page13::class.java)

    @Test
    fun testButtonClick_showsText() {
        // Click the button
        onView(withId(R.id.btn1)).perform(click())
        // Check if TextView displays the correct text
        onView(withId(R.id.Name_sign)).check(matches(withText("Name")))
    }
}
