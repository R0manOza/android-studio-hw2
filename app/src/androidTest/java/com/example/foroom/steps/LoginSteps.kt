package com.example.foroom.steps
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pages.LoginPage

class LoginSteps {

    private val page = LoginPage()

    fun enterUsername(username: String): LoginSteps {
        page.userNameInput.perform(clearText(), typeText(username), closeSoftKeyboard())
        return this
    }

    fun enterPassword(password: String): LoginSteps {
        page.passwordInput.perform(clearText(), typeText(password), closeSoftKeyboard())
        return this
    }

    fun tapLogin(): LoginSteps {
        page.loginButton.perform(click())
        try { Thread.sleep(1000) } catch (e: Exception) { }
        return this
    }

    fun tapSignUp(): LoginSteps {
        try { Thread.sleep(1000) } catch (e: Exception) { }
        page.signUpButton.perform(click())
        return this
    }

    fun verifyInvalidUsernameMessage(expected: String): LoginSteps {
        onView(withText(expected)).check(matches(isDisplayed()))
        //page.usernameErrorText(expected).check(printText())
        return this
    }

    fun verifyInvalidPasswordMessage(expected: String): LoginSteps {
        onView(withText(expected)).check(matches(isDisplayed()))
        return this
    }
}
