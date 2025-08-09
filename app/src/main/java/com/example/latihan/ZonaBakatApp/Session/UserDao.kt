package com.example.latihan.ZonaBakatApp.Session

import androidx.room.*

@Dao
interface UserDao {
    // Basic CRUD operations
    @Insert
    suspend fun insert(user: User)

    @Query("SELECT * FROM user WHERE email = :email AND password = :password")
    suspend fun login(email: String, password: String): User?

    @Query("SELECT * FROM user WHERE id = :userId")
    suspend fun getUserById(userId: Int): User?

    @Query("SELECT * FROM user")
    suspend fun getAll(): List<User>

    @Update
    suspend fun update(user: User)

    @Delete
    suspend fun delete(user: User)

    // Profile-specific operations
    @Query("UPDATE user SET name = :name WHERE id = :userId")
    suspend fun updateName(userId: Int, name: String)

    @Query("UPDATE user SET interests = :interests WHERE id = :userId")
    suspend fun updateInterests(userId: Int, interests: String)

    @Query("UPDATE user SET hobbies = :hobbies WHERE id = :userId")
    suspend fun updateHobbies(userId: Int, hobbies: String)

    // Combined profile update
    @Query("UPDATE user SET name = :name, interests = :interests, hobbies = :hobbies WHERE id = :userId")
    suspend fun updateProfile(userId: Int, name: String, interests: String, hobbies: String)

    // Individual add operations
    @Query("UPDATE user SET interests = interests || :newInterest WHERE id = :userId")
    suspend fun addInterest(userId: Int, newInterest: String)

    @Query("UPDATE user SET hobbies = hobbies || :newHobby WHERE id = :userId")
    suspend fun addHobby(userId: Int, newHobby: String)

    // Individual remove operations
    @Query("UPDATE user SET interests = REPLACE(interests, :interestToRemove, '') WHERE id = :userId")
    suspend fun removeInterest(userId: Int, interestToRemove: String)

    @Query("UPDATE user SET hobbies = REPLACE(hobbies, :hobbyToRemove, '') WHERE id = :userId")
    suspend fun removeHobby(userId: Int, hobbyToRemove: String)
}