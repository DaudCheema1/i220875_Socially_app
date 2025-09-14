package com.daudCheema.i220875

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ActivityTestRule
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @Rule
    @JvmField
    val activityRule = ActivityTestRule(MainActivity_page5::class.java)

    @Test
    fun testNavigationToNextScreen() {
        // Perform click on the navigation button
        onView(withId(R.id.heart_button)).perform(click())
        // Check that the next screen view is displayed
        onView(withId(R.id.profile)).check(matches(isDisplayed()))
    }
}
