package com.laddu.usermanagementsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.laddu.usermanagementsystem.ui.theme.UserManagementSystemTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UserManagementSystemTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    val dataFromFirebase = remember { mutableStateOf("") }


    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column {

            Text("Data coming from firebase: ${dataFromFirebase.value}")
            Spacer(Modifier.height(10.dp))
            Button(onClick = {
                FirebaseDatabase.getInstance().getReference("users")
                    .addListenerForSingleValueEvent(object :
                        ValueEventListener {
                        override fun onDataChange(data: DataSnapshot) {
                            dataFromFirebase.value = data.value.toString() ?: "No data found"
                        }

                        override fun onCancelled(p0: DatabaseError) {
                            dataFromFirebase.value = p0.message
                        }
                    })
            }) {
                Text(text = "Get Data from Firebase", style = MaterialTheme.typography.titleLarge)
            }

            Spacer(Modifier.height(10.dp))
            Button(onClick = {
                val data = "This data is for firebase!"
                FirebaseDatabase.getInstance().getReference("users").setValue(data)
            }) {
                Text(text = "Send Data to Firebase", style = MaterialTheme.typography.titleLarge)
            }

        }
    }


}