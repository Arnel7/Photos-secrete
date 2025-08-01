package kappela.com.photos.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Entité Photo pour la base de données Room
 * Représente une photo appartenant à un utilisateur
 */
@Entity(
    tableName = "photos",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE // Si un user est supprimé, ses photos le sont aussi
        )
    ]
)
data class Photo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    
    // ID de l'utilisateur propriétaire de la photo
    val userId: Int,
    
    // Chemin vers le fichier image
    val imagePath: String,
    
    // Nom de la photo (optionnel)
    val name: String? = null,
    
    // Date d'ajout (timestamp)
    val dateAdded: Long = System.currentTimeMillis()
)