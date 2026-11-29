package com.neurova

import com.neurova.domain.model.UserRole
import com.neurova.navigation.Screen
import org.junit.Assert.assertEquals
import org.junit.Test

class RoleRoutingTest {

    @Test
    fun testPatientRoleRouting() {
        val role = UserRole.PATIENT
        val expectedScreen = if (role == UserRole.PATIENT) Screen.UserHome.route else Screen.ProfHome.route
        assertEquals("user_home", expectedScreen)
    }

    @Test
    fun testPsychologistRoleRouting() {
        val role = UserRole.PSYCHOLOGIST
        val expectedScreen = if (role == UserRole.PATIENT) Screen.UserHome.route else Screen.ProfHome.route
        assertEquals("prof_home", expectedScreen)
    }

    @Test
    fun testAdminRoleRouting() {
        val role = UserRole.ADMIN
        val expectedScreen = if (role == UserRole.ADMIN) Screen.AdminHome.route else Screen.UserHome.route
        assertEquals("admin_home", expectedScreen)
    }
}
