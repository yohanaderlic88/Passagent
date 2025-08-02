package com.secure.passagent.data.database

import androidx.room.*
import com.secure.passagent.data.model.PasswordItem
import kotlinx.coroutines.flow.Flow

@Dao
interface PasswordDao {
    @Query("SELECT * FROM passworditem ORDER BY updatedAt DESC")
    fun getAllPasswords(): Flow<List<PasswordItem>>
    
    @Query("SELECT * FROM passworditem WHERE id = :id")
    suspend fun getPasswordById(id: Long): PasswordItem?
    
    @Query("SELECT * FROM passworditem WHERE title LIKE :query OR username LIKE :query OR tag LIKE :query")
    fun searchPasswords(query: String): Flow<List<PasswordItem>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPassword(password: PasswordItem): Long
    
    @Update
    suspend fun updatePassword(password: PasswordItem)
    
    @Delete
    suspend fun deletePassword(password: PasswordItem)
    
    @Query("DELETE FROM passworditem WHERE id = :id")
    suspend fun deletePasswordById(id: Long)
}