package com.example.foroom.tests

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4

import com.example.foroom.steps.LoginSteps
import org.junit.Test
import org.junit.runner.RunWith
import com.example.foroom.presentation.ui.activity.ForoomActivity
import org.junit.Before

@RunWith(AndroidJUnit4::class)
class LoginTests {
    @Before
    fun setup() {
        ActivityScenario.launch(ForoomActivity::class.java)
    }

    private val steps = LoginSteps()

    @Test
    fun invalidUsernameShowsError() {
        steps
            .enterUsername("wrong_user")
            .enterPassword("password123")
            .tapLogin()
            .verifyInvalidUsernameMessage("მომხმარებელი ვერ მოიძებნა")
    }

    @Test
    fun invalidPasswordShowsError() {
        steps
            .enterUsername("romanoza")
            .enterPassword("Coolword1234!") //Coolword123!
            .tapLogin()
            .verifyInvalidPasswordMessage("პაროლი არასწორია")
    }
}
