package com.example.demo

import io.mockk.mockk

import android.app.Application
import com.example.core.network.BaseResponse
import com.example.demo.repository.di.AuthLib
import com.example.demo.repository.model.Company
import com.example.demo.repository.model.User
import com.example.demo.repository.repo.AuthRepo
import com.example.demo.userui.viewmodels.UserViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import io.mockk.every
import io.mockk.mockkObject
import io.mockk.coEvery
import io.mockk.unmockkAll
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description

@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()
    @After
    fun tearDown() {
        unmockkAll()
    }
    @Test
    fun getUser_success() = runTest {

        val application = mockk<Application>(relaxed = true)

        val authRepo = mockk<AuthRepo>()

        val users = listOf(
            User(
                id = 1, name = "John",
                email = "",
                phone = "",
                company = Company("")
            )
        )
        val usersError = listOf(
            User(
                id = 1, name = "John",
                email = "rrr@gmail.com",
                phone = "",
                company = Company("")
            )
        )

        // mock repo response
        coEvery { authRepo.getUsers() } returns
                BaseResponse.Success(users)

        // mock singleton AuthLib
        mockkObject(AuthLib)

        every { AuthLib.getAuthRepo() } returns authRepo

        val viewModel = UserViewModel(
            application
        )

        viewModel.getUser()

        advanceUntilIdle()

        val result = viewModel.userList.value

        assert(result is BaseResponse.Success)

        assertEquals(
            users,
            (result as BaseResponse.Success).data
        )
    }
    @Test
    fun getUser_exception() = runTest {

        val application = mockk<Application>(relaxed = true)
        val authRepo = mockk<AuthRepo>()

        mockkObject(AuthLib)
        every { AuthLib.getAuthRepo() } returns authRepo

        coEvery { authRepo.getUsers() } throws RuntimeException("Network Failed")

        val viewModel = UserViewModel(application)

        viewModel.getUser()

        advanceUntilIdle()

        val result = viewModel.userList.value

        assert(result is BaseResponse.Error)

        assertEquals(
            "Network Failed",
            (result as BaseResponse.Error).message
        )
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val dispatcher: TestDispatcher = UnconfinedTestDispatcher()
) : TestWatcher() {

    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}