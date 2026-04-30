package com.walmart.labs.firebasepractice.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.walmart.labs.firebasepractice.UiState
import com.walmart.labs.firebasepractice.domain.User
import com.walmart.labs.firebasepractice.ui.theme.FirebasePracticeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirebasePracticeTheme {
                UserScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen() {

    val viewModel: ViewModel = hiltViewModel()
    val showDialog = remember { mutableStateOf(false) }
    val showEditDialog = remember { mutableStateOf(false) }
    val selectedUser = remember { mutableStateOf<User?>(null) }
    val userState = viewModel.userState.collectAsState().value

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Users",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0D47A1)
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                containerColor = Color(0xFF0D47A1),
                contentColor = Color.White,
                onClick = { showDialog.value = true }
            ) {
                Text("+", fontSize = 26.sp)
            }
        },
        containerColor = Color(0xFFF5F7FA)
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when (userState) {

                is UiState.Error -> {
                    Text(
                        text = userState.message,
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                UiState.Loading -> {
                    CircularProgressIndicator(
                        color = Color(0xFF0D47A1),
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is UiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(userState.user) { user ->

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(6.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {

                                        Text(
                                            text = user.name,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Black
                                        )

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Text("Age: ${user.age}", color = Color.DarkGray)
                                        Text("Address: ${user.address}", color = Color.DarkGray)
                                        Text("Profession: ${user.profession}", color = Color.DarkGray)
                                        Text("Email: ${user.email}", color = Color.DarkGray)
                                    }

                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        IconButton(
                                            onClick = {
                                                selectedUser.value = user
                                                showEditDialog.value = true
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Edit,
                                                contentDescription = "Edit User",
                                                tint = Color(0xFF0D47A1)
                                            )
                                        }

                                        IconButton(
                                            onClick = {
                                                viewModel.deleteUser(user.id)
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Delete User",
                                                tint = Color.Black
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (showDialog.value) {
                AddUserDialog(
                    onDismiss = { showDialog.value = false },
                    onConfirm = {
                        viewModel.addUser(it)
                        showDialog.value = false
                    }
                )
            }

            if (showEditDialog.value && selectedUser.value != null) {
                EditUserDialog(
                    user = selectedUser.value!!,
                    onDismiss = {
                        showEditDialog.value = false
                        selectedUser.value = null
                    },
                    onConfirm = {
                        viewModel.updateUser(it)
                        showEditDialog.value = false
                        selectedUser.value = null
                    }
                )
            }
        }
    }
}

@Composable
fun AddUserDialog(
    onDismiss: () -> Unit,
    onConfirm: (User) -> Unit
) {
    val name = remember { mutableStateOf("") }
    val age = remember { mutableStateOf("") }
    val address = remember { mutableStateOf("") }
    val profession = remember { mutableStateOf("") }
    val email = remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = {
            onDismiss()
        },
        title = {
            Text("Add User")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = name.value,
                    onValueChange = { name.value = it },
                    label = { Text("Name") }
                )

                OutlinedTextField(
                    value = age.value,
                    onValueChange = { age.value = it },
                    label = { Text("Age") }
                )

                OutlinedTextField(
                    value = address.value,
                    onValueChange = { address.value = it },
                    label = { Text("Address") }
                )

                OutlinedTextField(
                    value = profession.value,
                    onValueChange = { profession.value = it },
                    label = { Text("Profession") }
                )

                OutlinedTextField(
                    value = email.value,
                    onValueChange = { email.value = it },
                    label = { Text("Email") }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(
                        User(
                            name = name.value,
                            age = age.value,
                            address = address.value,
                            profession = profession.value,
                            email = email.value
                        )
                    )
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            Button(
                onClick = {
                    onDismiss()
                }
            ) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun EditUserDialog(
    user: User,
    onDismiss: () -> Unit,
    onConfirm: (User) -> Unit
) {
    val name = remember { mutableStateOf(user.name) }
    val age = remember { mutableStateOf(user.age) }
    val address = remember { mutableStateOf(user.address) }
    val profession = remember { mutableStateOf(user.profession) }
    val email = remember { mutableStateOf(user.email) }

    AlertDialog(
        onDismissRequest = {
            onDismiss()
        },
        title = {
            Text("Edit User")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = name.value,
                    onValueChange = { name.value = it },
                    label = { Text("Name") }
                )

                OutlinedTextField(
                    value = age.value,
                    onValueChange = { age.value = it },
                    label = { Text("Age") }
                )

                OutlinedTextField(
                    value = address.value,
                    onValueChange = { address.value = it },
                    label = { Text("Address") }
                )

                OutlinedTextField(
                    value = profession.value,
                    onValueChange = { profession.value = it },
                    label = { Text("Profession") }
                )

                OutlinedTextField(
                    value = email.value,
                    onValueChange = { email.value = it },
                    label = { Text("Email") }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(
                        User(
                            id = user.id,
                            name = name.value,
                            age = age.value,
                            address = address.value,
                            profession = profession.value,
                            email = email.value
                        )
                    )
                }
            ) {
                Text("Update")
            }
        },
        dismissButton = {
            Button(
                onClick = {
                    onDismiss()
                }
            ) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirebasePracticeTheme {
        UserScreen()
    }
}