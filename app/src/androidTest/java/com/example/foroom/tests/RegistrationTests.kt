package com.example.foroom.tests

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.foroom.steps.LoginSteps
import com.example.foroom.steps.RegistrationSteps
import com.example.foroom.presentation.ui.activity.ForoomActivity
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RegistrationTests {

    private val loginSteps = LoginSteps()
    private val registrationSteps = RegistrationSteps()

    @Before
    fun setup() {
        // Launch the main activity (login screen)
        ActivityScenario.launch(ForoomActivity::class.java)
    }

    @Test
    fun validRegistrationShowsSuccessMessage() {
        loginSteps.tapSignUp()

        registrationSteps
            .enterUsername("new_user123")
            .enterPassword("Password123!")
            .repeatPassword("Password123!")
            .tapSignUp()
    }

    @Test
    fun mismatchedPasswordsShowError() {
        loginSteps.tapSignUp()

        registrationSteps
            .enterUsername("new_user")
            .enterPassword("password123")
            .repeatPassword("wrong_password")
            .tapSignUp()
            .verifyRegistrationSuccessful("პაროლი არ ემთხვევა")
    }

    @Test
    fun tapLoginNavigatesBackToLoginScreen() {
        loginSteps.tapSignUp()

        registrationSteps.tapLoginText()
    }
}
