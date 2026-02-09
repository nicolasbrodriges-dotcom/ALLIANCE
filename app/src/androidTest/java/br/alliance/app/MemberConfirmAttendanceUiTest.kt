package br.alliance.app

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import br.alliance.app.ui.event.EventListActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MemberConfirmAttendanceUiTest {
    @get:Rule val rule = ActivityScenarioRule(EventListActivity::class.java)

    @Test
    fun confirmarPresencaComoMembro() {
        onView(withId(R.id.etEventId)).perform(typeText("abc123"))
        onView(withId(R.id.btnConfirmar)).perform(click())
    }
}
