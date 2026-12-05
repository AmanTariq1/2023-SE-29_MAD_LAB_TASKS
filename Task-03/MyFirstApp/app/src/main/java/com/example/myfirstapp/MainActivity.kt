package com.example.myfirstapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import android.content.res.Configuration
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myfirstapp.ui.theme.MyFirstAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CampusEventCard(
                        title = "Software Development Workshop",
                        date = "December 10, 2026",
                        venue = "Computer Science Seminar Hall, UAJK",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyFirstAppTheme {
        Greeting("Android")
    }
}
@Composable
fun EventSummary(
    title: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.layout.Column(
        modifier = modifier
    ) {
        Text(text = title)
        Text(text = venue)
    }
}

@Preview(showBackground = true)
@Composable
fun EventSummaryPreview1() {
    MyFirstAppTheme {
        EventSummary(
            title = "Software Development Workshop",
            venue = "Computer Science Seminar Hall, UAJK"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EventSummaryPreview2() {
    MyFirstAppTheme {
        EventSummary(
            title = "AI and Machine Learning Seminar",
            venue = "University Main Auditorium, UAJK"
        )
    }
}

@Composable
fun CampusEventCard(
    title: String,
    date: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.campus_workshop),
                contentDescription = "Students attending a campus workshop",
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = date,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = venue,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
@Preview(
    name = "Normal Width - 360dp",
    widthDp = 360,
    showBackground = true
)
@Composable
fun CampusEventCardNormalPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "Software Development Workshop",
            date = "December 10, 2026",
            venue = "Computer Science Seminar Hall, UAJK",
            modifier = Modifier.fillMaxWidth()
        )
    }
}
@Preview(
    name = "Narrow Width - 280dp",
    widthDp = 280,
    showBackground = true
)
@Composable
fun CampusEventCardNarrowPreview() {
    MyFirstAppTheme {
        CampusEventCard(
            title = "Annual Software Engineering and Artificial Intelligence Workshop",
            date = "December 10, 2026",
            venue = "Computer Science Department Main Seminar Hall, University of Azad Jammu and Kashmir",
            modifier = Modifier.fillMaxWidth()
        )
    }
}
@Preview(
    name = "Dark Theme Preview",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun CampusEventCardDarkPreview() {
    MyFirstAppTheme(darkTheme = true) {
        CampusEventCard(
            title = "Software Development Workshop",
            date = "December 10, 2026",
            venue = "Computer Science Seminar Hall, UAJK",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ModifierOrderPreview() {
    Column {
        Text(
            text = "Background before Padding",
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Padding before Background",
            modifier = Modifier
                .padding(16.dp)
                .background(Color.LightGray)
        )
    }
}