package com.example.foroom.pages

import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.Matchers.allOf
import androidx.test.espresso.Espresso.onView
import com.alternator.foroom.R

import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
class LoginPage {
    val userNameInput: ViewInteraction = onView(allOf(withId(R.id.userNameInput), isDisplayed()))
    val passwordInput: ViewInteraction = onView(allOf(withId(R.id.passwordInput), isDisplayed()))
    val loginButton: ViewInteraction = onView(allOf(withId(R.id.logInButton), isDisplayed()))
    val signUpButton: ViewInteraction = onView(allOf(withId(R.id.signUpButton), isDisplayed()))
}
