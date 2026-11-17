package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch

data class Artwork(
    val imageRes: Int,
    val title: String,
    val artist: String,
    val year: String,
    val description: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFFAF8FC)
                ) { innerPadding ->
                    ArtSpaceApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {

    val artworks = listOf(

        Artwork(
            R.drawable.gunung_gede_pangrango,
            "Keindahan Gunung Gede Pangrango",
            "Gunung Gede Pangrango",
            "3.019 mdpl",
            "Gunung Gede Pangrango terletak di Jawa Barat dan merupakan salah satu destinasi gunung terfavorit bagi para pendaki."
        ),

        Artwork(
            R.drawable.gunung_merbabu,
            "Keindahan Sabana Gunung Merbabu",
            "Gunung Merbabu",
            "3.145 mdpl",
            "Gunung Merbabu di Jawa Tengah terkenal dengan pemandangan sabana hijau indah yang membentang luas."
        ),

        Artwork(
            R.drawable.gunung_kerinci,
            "Atap Tertinggi Pulau Sumatra",
            "Gunung Kerinci",
            "3.805 mdpl",
            "Gunung Kerinci merupakan gunung berapi tertinggi di Indonesia dan puncak tertinggi di Pulau Sumatra."
        ),

        Artwork(
            R.drawable.gunung_rinjani,
            "Keindahan Danau Segara Anak",
            "Gunung Rinjani",
            "3.726 mdpl",
            "Gunung Rinjani di Lombok menyuguhkan pemandangan spektakuler Danau Segara Anak di kawahnya."
        ),

        Artwork(
            R.drawable.gunung_bromo,
            "Keindahan Sunrise Gunung Bromo",
            "Gunung Bromo",
            "2.329 mdpl",
            "Gunung Bromo di Jawa Timur terkenal dengan lautan pasirnya yang luas dan pemandangan sunrise ikonik."
        )
    )

    val pagerState = rememberPagerState(
        pageCount = { artworks.size }
    )

    val coroutineScope = rememberCoroutineScope()
    val isPreview = LocalInspectionMode.current
    val currentArtwork = artworks[pagerState.currentPage]

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {

        // FOTO GUNUNG
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            color = Color.White,
            shadowElevation = 8.dp,
            shape = RoundedCornerShape(3.dp)
        ) {

            // Ubah menjadi beyondViewportPageCount = 4 agar seluruh 5 gambar ter-load sempurna
            HorizontalPager(
                state = pagerState,
                beyondViewportPageCount = 4,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) { page ->

                Image(
                    painter = painterResource(
                        id = artworks[page].imageRes
                    ),
                    contentDescription = artworks[page].title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        // DESKRIPSI GUNUNG
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            color = Color(0xFFECEBF3),
            shape = RoundedCornerShape(2.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = currentArtwork.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF40404A),
                    lineHeight = 23.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Row {
                    Text(
                        text = currentArtwork.artist,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Text(
                        text = " (${currentArtwork.year})",
                        fontSize = 12.sp,
                        color = Color.DarkGray
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = currentArtwork.description,
                    fontSize = 12.sp,
                    color = Color(0xFF555555),
                    lineHeight = 16.sp
                )
            }
        }

        // TOMBOL PREVIOUS DAN NEXT
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = {
                    coroutineScope.launch {
                        val previousPage =
                            if (pagerState.currentPage > 0) {
                                pagerState.currentPage - 1
                            } else {
                                artworks.size - 1
                            }

                        if (isPreview) {
                            pagerState.scrollToPage(previousPage)
                        } else {
                            pagerState.animateScrollToPage(previousPage)
                        }
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF50669F)
                )
            ) {
                Text(
                    text = "Previous",
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.width(24.dp))

            Button(
                onClick = {
                    coroutineScope.launch {
                        val nextPage =
                            if (pagerState.currentPage < artworks.size - 1) {
                                pagerState.currentPage + 1
                            } else {
                                0
                            }

                        if (isPreview) {
                            pagerState.scrollToPage(nextPage)
                        } else {
                            pagerState.animateScrollToPage(nextPage)
                        }
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF50669F)
                )
            ) {
                Text(
                    text = "Next",
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceAppPreview() {
    MyApplicationTheme {
        ArtSpaceApp()
    }
}