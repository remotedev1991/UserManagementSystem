package com.laddu.usermanagementsystem

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.laddu.usermanagementsystem.ui.theme.UserManagementSystemTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsersListScreen(modifier: Modifier = Modifier) {

    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Dynamic Users List")
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    titleContentColor = Color.White,
                    containerColor = Color.Blue
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                showAddDialog = true
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add new item")
            }
        }
    ) { paddingValues ->

        //Content
        LazyColumn(modifier = Modifier.padding(paddingValues)) {

        }
    }

    if (showAddDialog) {
        AddUserDialog(
            onDismiss = {
               showAddDialog = false
            },
            onSaveClick = { name, age, email, phone ->

            })
    }

}

@Preview
@Composable
fun PreviewUsersListScreen() {
    UserManagementSystemTheme {
        UsersListScreen()
    }
}