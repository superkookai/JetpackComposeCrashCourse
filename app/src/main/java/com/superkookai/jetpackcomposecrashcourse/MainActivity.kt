package com.superkookai.jetpackcomposecrashcourse

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.superkookai.jetpackcomposecrashcourse.ui.theme.JetpackComposeCrashCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeCrashCourseTheme {
                var myText by remember {
                    mutableStateOf("")
                }

                var textList by remember {
                    mutableStateOf(listOf<String>())
                }

                Column(
                    modifier = Modifier.fillMaxSize()
                        .padding(top = 60.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = myText,
                            onValueChange = { myText = it },
                            label = {Text("Enter your text")},
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        )

                        IconButton({
                            if (myText.isNotEmpty()) {
                                textList = textList + myText.capitalize(locale = Locale.current)
                                myText = ""
                            } else {
                                Toast.makeText(this@MainActivity,
                                    "Please enter some text",
                                    Toast.LENGTH_SHORT).show()
                            }
                        }) {
                            Icon(Icons.Filled.AddCircle,
                                contentDescription = "add",
                                modifier = Modifier.size(50.dp),
                                tint = Color.Blue
                                )
                        }

                    }

                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    ) {
                        items(textList) {
                            Text(it, fontSize = 30.sp, color = Color.Blue,
                                modifier = Modifier.padding(vertical = 10.dp))
                            Divider()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.BottomCenter,
        ) {
            Image(painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier.size(300.dp)
                    .background(Color.Blue,
                        shape = RoundedCornerShape(corner = CornerSize(16.dp))
                    )
            )
            if (name.length > 10) {
                Image(
                    imageVector = Icons.Default.Add,
                    contentDescription = "add",
                    colorFilter = ColorFilter.tint(Color.White),
                    modifier = Modifier.size(50.dp)
                )
            }
        }

        Text(name, fontSize = 30.sp, color = Color.Blue)
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    JetpackComposeCrashCourseTheme {
        TryComposes2()
    }
}

@Composable
fun TryComposes() {
    Column() {
        for (i in 1..10) {
            Icon(Icons.Filled.Person, contentDescription = null)
        }
    }
}

@Composable
fun TryComposes2() {
    //Build in scroll view like list
    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        items(50) {
            Icon(Icons.Filled.Person, contentDescription = null,
                modifier = Modifier.size(30.dp))
        }
    }
}