package kappela.com.photos.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entité User pour la base de données Room
 * Représente un utilisateur de l'application
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    
    // ID de connexion saisi par l'utilisateur
    val loginId: String,
    
    // Mot de passe
    val password: String,
    
    // Rôle : "superadmin" ou "user"
    val role: String = "user"
)