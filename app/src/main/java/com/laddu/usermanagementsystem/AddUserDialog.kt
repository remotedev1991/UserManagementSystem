package com.laddu.usermanagementsystem

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun AddUserDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    onSaveClick: (name: String, age: Int, email: String, phone: String) -> Unit
) {

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf(-1) }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = {
            onDismiss()
        },
        confirmButton = {
            TextButton(onClick = {}) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDismiss()
            }) {
                Text("Cancel")
            }
        },
        title = {
            Text("Add User")
        },
        text = {
            OutlinedTextField(value = "", onValueChange = {})
        }
    )


}

//name;
//age;
//email;
//phone
//role -> admin, normal