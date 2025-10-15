package com.tech.domain.repository

import com.tech.core.remote.NetworkResult
import com.tech.domain.model.User
import com.tech.domain.model.UserListed
import kotlinx.coroutines.flow.Flow

// Repository interface for authentication and user-related operations
interface AuthRepository {

     // Performs a login operation with the provided email and password
     // Returns a Flow emitting NetworkResult<User> (Success, Loading, or Error)
     fun login(email: String, password: String): Flow<NetworkResult<User>>

     // Performs a registration operation with the provided email and password
     // Returns a Flow emitting NetworkResult<User> (Success, Loading, or Error)
     fun register(email: String, password: String): Flow<NetworkResult<User>>

     // Retrieves a list of users from the data source
     // Returns a Flow emitting NetworkResult<List<UserListed>> (Success, Loading, or Error)
     fun getUsers(): Flow<NetworkResult<List<UserListed>>>
}
