package kappela.com.photos.data.dao

import androidx.room.*
import kappela.com.photos.data.entity.User

/**
 * DAO pour les opérations sur les utilisateurs
 * Interface qui définit les méthodes d'accès aux données User
 */
@Dao
interface UserDao {
    
    // Obtenir tous les utilisateurs (pour le superadmin)
    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>
    
    // Trouver un utilisateur par son loginId et password (pour la connexion)
    @Query("SELECT * FROM users WHERE loginId = :loginId AND password = :password")
    suspend fun getUserByCredentials(loginId: String, password: String): User?
    
    // Trouver un utilisateur par son ID
    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): User?
    
    // Vérifier si un loginId existe déjà
    @Query("SELECT COUNT(*) FROM users WHERE loginId = :loginId")
    suspend fun isLoginIdExists(loginId: String): Int
    
    // Insérer un nouvel utilisateur
    @Insert
    suspend fun insertUser(user: User): Long
    
    // Mettre à jour un utilisateur
    @Update
    suspend fun updateUser(user: User)
    
    // Supprimer un utilisateur
    @Delete
    suspend fun deleteUser(user: User)
}