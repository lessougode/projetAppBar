package com.example.mylearning1

//import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mylearning1.ui.theme.MyLearning1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLearning1Theme {
                ScaffoldComopsable()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(){
    TopAppBar(
        title ={
            Text(
                text = "Développeur d'Applications Android",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.headlineLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontSize = 20.sp
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.tertiary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary // Corrigé pour meilleur contraste
        )
    )
}
// Ajout de la barre d'application en haut
@Composable
fun ScaffoldComopsable(){
    Scaffold(
        topBar = { AppBar() },
        modifier = Modifier.fillMaxSize() // Supprimez .height(100.dp)
    ){ innerPadding ->
        Body(
            modifier = Modifier.padding(innerPadding)
        )
    }
}
@Composable
fun Body(modifier: Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp) // Padding horizontal
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp), // Espacement du haut
            horizontalArrangement = Arrangement.Start, // Changé de SpaceBetween
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.image3),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Je suis votre dev Lessou",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f) // Pour prendre l'espace restant
            )
        }
        Divider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            thickness = 1.dp,
            color = Color.Red
        )
        Image(
            painter = painterResource(id = R.drawable.cover),
            contentDescription = null,
            modifier = Modifier
                // Avoir l'image juste après le diverder
                .fillMaxWidth()
                .height(200.dp)
        )
        var index by remember { mutableStateOf(5) }

        fun getLessou(): Pair<String, Int>{
            return when(index){

                0->"DEVELOPPEUR D'APPLICATIONS ANDROID" to R.drawable.image3
                1->"DEVELOPPEUR WEB BACKEND PHP" to R.drawable.image1
                2->"FIREBASS" to R.drawable.image2
                3->"GITHUB" to R.drawable.lessou
                4->"API REST" to R.drawable.lessou
                else -> "... Encore" to R.drawable.lessou
            }
        }
//Destructurer pour obtenir le nom de l'id de l'mage
        val(lessouName, lessouImage)= getLessou()
// Organiser les elements verticalement
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 16.dp), // Espacement du haut
            horizontalAlignment = Alignment.CenterHorizontally, // Changé de SpaceBetween
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            //Image Lessous
            Image(
                painter = painterResource(id = lessouImage),
                contentDescription = lessouName,
                contentScale = ContentScale.Fit,// Image avec dimensions fixes
                modifier = Modifier
                    //
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Text(
                text = "$lessouName",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(8.dp)
                    .weight(1f), // Pour prendre l'espace restant
                color = Color.Red
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp), // Espacement du haut
                horizontalArrangement = Arrangement.SpaceEvenly, // Changé de SpaceBetween
                verticalAlignment = Alignment.CenterVertically
            ){
                // Boutton c'est parti
                TextButton(
                    onClick = {index=(0..4).random()},
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Text(text = "C'est parti")
                }
                // Boutton pour revenir
                IconButton(
                    onClick = {index=5},
                    modifier = Modifier
                        .padding(start = 8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Réinitialiser",
                    )
                }
            }
        }
    }


}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyLearning1Theme {
        ScaffoldComopsable()
    }
}
