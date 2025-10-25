package com.example.foroom.pages
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction;
import androidx.test.espresso.matcher.ViewMatchers.hasSibling
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.alternator.foroom.R;
import org.hamcrest.CoreMatchers.allOf
import android.widget.EditText
class RegistrationPage {
         val userNameInput: ViewInteraction = onView(
            allOf(
                isAssignableFrom(EditText::class.java),
                isDescendantOfA( allOf(
                    withId(R.id.userNameInput),
                    hasSibling(withId(R.id.repeatPasswordInput))
                ))
            )
        )

        val passwordInput: ViewInteraction = onView(
            allOf(
                isAssignableFrom(EditText::class.java),
                isDescendantOfA( allOf(
                    withId(R.id.passwordInput),
                    hasSibling(withId(R.id.repeatPasswordInput))
                ))
            )
        )

        val repeatPasswordInput: ViewInteraction = onView(
            allOf(
                isAssignableFrom(EditText::class.java),
                isDescendantOfA(withId(R.id.repeatPasswordInput))
            )
        )

    val signUpButton: ViewInteraction = onView(
        allOf(
            withId(R.id.signUpButton),
            hasSibling(withId(R.id.repeatPasswordInput))
        )
    )

    // Find the logInTextView that is a sibling of our unique anchor.
    val loginTextView: ViewInteraction = onView(
        allOf(
            withId(R.id.logInTextView),
            hasSibling(withId(R.id.repeatPasswordInput))
        )
    )




          }

