package br.alliance.app

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import br.alliance.app.ui.auth.LoginActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginUiTest {
    @get:Rule val rule = ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun loginTelaDeveExibirCampos() {
        onView(withId(R.id.etEmail)).perform(typeText("membro@alliance.com"))
        onView(withId(R.id.btnLogin)).perform(click())
        onView(withId(R.id.etSenha)).check(matches(isDisplayed()))
    }
}
