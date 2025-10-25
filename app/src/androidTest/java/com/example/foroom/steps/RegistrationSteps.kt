package com.example.foroom.steps

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pages.RegistrationPage

class RegistrationSteps {

    private val page = RegistrationPage()

    fun enterUsername(username: String): RegistrationSteps {
        try { Thread.sleep(3000) } catch (e: Exception) { }
        page.userNameInput.perform(clearText(), typeText(username), closeSoftKeyboard())
        return this
    }

    fun enterPassword(password: String): RegistrationSteps {
        page.passwordInput.perform(clearText(), typeText(password), closeSoftKeyboard())
        return this
    }

    fun repeatPassword(password: String): RegistrationSteps {
        page.repeatPasswordInput.perform(clearText(), typeText(password), closeSoftKeyboard())
        return this
    }

    fun tapSignUp(): RegistrationSteps {
        page.signUpButton.perform(click())
        return this
    }

    fun tapLoginText(): RegistrationSteps {
        page.loginTextView.perform(click())
        return this
    }

    fun verifyRegistrationSuccessful(message: String): RegistrationSteps {

        onView(withText(message)).check(matches(isDisplayed()))
        return this
    }
}
