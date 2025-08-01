package kappela.com.photos.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kappela.com.photos.data.entity.User
import kappela.com.photos.ui.components.AddUserDialog

@Composable
fun SuperAdminScreen(
    users: List<User>,
    successMessage: String? = null,
    onAddUser: (String, String) -> Unit,
    onDeleteUser: (User) -> Unit,
    onDismissSuccess: () -> Unit = {},
    onLogout: () -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf<User?>(null) }
    
    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF667EEA), Color(0xFF764BA2))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {
        
        // Header avec titre et bouton déconnexion
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Photos Gallery",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C)
                    )
                    Text(
                        text = "Administration",
                        fontSize = 16.sp,
                        color = Color(0xFF718096)
                    )
                }
                
                IconButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFFFC8181).copy(alpha = 0.1f))
                ) {
                    Icon(
                        Icons.Default.ExitToApp, 
                        null, 
                        tint = Color(0xFFE53E3E),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        Button(
            onClick = { showAddDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF48BB78)
            )
        ) {
            Icon(Icons.Default.Add, null)
            Spacer(Modifier.width(8.dp))
            Text("Ajouter utilisateur")
        }

        // Liste des utilisateurs
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f))
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Utilisateurs (${users.size})",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A202C),
                    modifier = Modifier.padding(bottom = 20.dp)
                )

                if (users.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.Person,
                                null,
                                modifier = Modifier.size(48.dp),
                                tint = Color(0xFFA0AEC0)
                            )
                            Text(
                                "Aucun utilisateur",
                                color = Color(0xFF718096),
                                fontSize = 16.sp,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(users) { user ->
                            UserCard(
                                user = user,
                                onDelete = { showDeleteDialog = user }
                            )
                        }
                    }
                }
            }
        }
    }

    // Dialog ajouter utilisateur
    if (showAddDialog) {
        AddUserDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { username, password ->
                onAddUser(username, password)
                showAddDialog = false
            }
        )
    }

    // Dialog confirmation suppression
    showDeleteDialog?.let { user ->
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Supprimer l'utilisateur") },
            text = { Text("Voulez-vous vraiment supprimer l'utilisateur \"${user.loginId}\" ?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteUser(user)
                        showDeleteDialog = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFE53E3E))
                ) {
                    Text("Supprimer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Annuler")
                }
            }
        )
    }

    // Alerte de succès
    successMessage?.let {
        AlertDialog(
            onDismissRequest = onDismissSuccess,
            title = { Text("Succès") },
            text = { Text(it) },
            confirmButton = {
                TextButton(onClick = onDismissSuccess) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun UserCard(
    user: User,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7FAFC)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(
                            if (user.role == "superadmin") 
                                Color(0xFFE53E3E).copy(alpha = 0.1f)
                            else 
                                Color(0xFF4299E1).copy(alpha = 0.1f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        null,
                        tint = if (user.role == "superadmin") Color(0xFFE53E3E) else Color(0xFF4299E1),
                        modifier = Modifier.size(20.dp)
                    )
                }
                
                Spacer(Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = user.loginId,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C)
                    )
                    Text(
                        text = user.role.uppercase(),
                        fontSize = 12.sp,
                        color = if (user.role == "superadmin") Color(0xFFE53E3E) else Color(0xFF4299E1),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            if (user.role != "superadmin") {
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFFFC8181).copy(alpha = 0.1f))
                ) {
                    Icon(
                        Icons.Default.Delete,
                        null,
                        tint = Color(0xFFE53E3E),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}