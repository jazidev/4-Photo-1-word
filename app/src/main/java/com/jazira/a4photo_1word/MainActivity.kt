package com.jazira.a4photo_1word


import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Cyan
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jazira.a4photo_1word.data.Question
import java.nio.file.WatchEvent

// https://github.com/jazidev/4-Photo-1-word.git
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            //GameScreen()

            MainDesign()

        }
    }
}






@Composable
fun CharacterUI(ch: List<Char>){
    LazyVerticalGrid(
        columns = GridCells.Fixed(6)
    ) {
        items(ch) { c ->
            Card(
                modifier = Modifier
                    .size(64.dp)
                    .padding(3.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Gray),
                onClick = {

                }
            ) {
                Text("$c", fontSize = 12.sp)
            }
        }

    }

}





@Composable
fun MainDesign(){
    var questionInd by remember { mutableStateOf(0) }
    val questions = questionGenerator(3)
    val question = questions[questionInd]
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ){
        var pos = 0
        repeat(2){ c ->
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                repeat(2){ r ->
                    Image(painterResource(question.images[c+r+pos]), null,
                        modifier = Modifier
                            .size(180.dp)
                            .padding(4.dp),
                        contentScale = ContentScale.Crop )
                }
                pos++
            }
        }
        Spacer(modifier = Modifier.height(300.dp))
        CharacterUI(question.options)
    }

}



@Composable
fun questionGenerator(k: Int): List<Question>{

    val questions = mutableListOf<Question>()

    val answers = listOf(
        "APPLE",
        "ANOTHERAPPLE"
    )

    val images = listOf(
        listOf(
            R.drawable.img,
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3
        ).shuffled(),
        listOf(
            R.drawable.img_1,
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3
        ).shuffled()
    )

    val characters = listOf(
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H',
        'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P',
        'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X',
        'Y', 'Z')

    while (questions.size<k) {
        val index = answers.indices.random()
        val answers = answers[index]
        val imageList = images[index]

        val options = answers.toCharArray().toMutableList()

        while (options.size < 16){
            val c = characters.random()
            options.add(c)
        }

        val question = Question(imageList, answers, options)
            questions.add(question)

    }

    return  questions

}
















