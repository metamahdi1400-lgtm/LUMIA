package com.lumia.gallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090B16)
private val SurfaceDark = Color(0xFF171B2C)
private val AccentBlue = Color(0xFF648CFF)
private val AccentPurple = Color(0xFF9B75FF)
private val TextWhite = Color(0xFFF4F5FF)
private val TextMuted = Color(0xFF9299B3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LumiaTheme {
                LumiaGalleryApp()
            }
        }
    }
}

@Composable
fun LumiaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = AccentBlue,
            secondary = AccentPurple,
            background = Background,
            surface = SurfaceDark,
            onPrimary = Color.White,
            onBackground = TextWhite,
            onSurface = TextWhite
        ),
        content = content
    )
}

@Composable
fun LumiaGalleryApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchText by remember { mutableStateOf("") }

    val tabs = listOf(
        "گالری" to "▦",
        "افراد" to "♙",
        "آلبوم‌ها" to "▣",
        "سطل زباله" to "♲"
    )

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF111525),
                    contentColor = TextWhite
                ) {
                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(
                                    text = tab.second,
                                    fontSize = 23.sp
                                )
                            },
                            label = {
                                Text(
                                    text = tab.first,
                                    fontSize = 11.sp
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = AccentBlue,
                                selectedTextColor = AccentBlue,
                                indicatorColor = Color(0xFF252E4B),
                                unselectedIconColor = TextMuted,
                                unselectedTextColor = TextMuted
                            )
                        )
                    }
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 18.dp)
            ) {
                Spacer(modifier = Modifier.height(22.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "LUMIA",
                            color = TextWhite,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = tabs[selectedTab].first,
                            color = AccentBlue,
                            fontSize = 13.sp
                        )
                    }

                    Text(
                        text = "✦",
                        color = AccentPurple,
                        fontSize = 34.sp
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            "جستجو در گالری...",
                            color = TextMuted
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AccentBlue,
                        unfocusedBorderColor = Color(0xFF343A52),
                        focusedTextColor = TextWhite,
                        unfocusedTextColor = TextWhite,
                        cursorColor = AccentBlue
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                when (selectedTab) {
                    0 -> GalleryScreen()
                    1 -> EmptySection(
                        title = "افراد",
                        description = "پروفایل افراد و تصاویر مرتبط با آن‌ها"
                    )
                    2 -> EmptySection(
                        title = "آلبوم‌ها",
                        description = "آلبوم‌های تصاویر شما اینجا نمایش داده می‌شوند"
                    )
                    3 -> EmptySection(
                        title = "سطل زباله",
                        description = "تصاویر حذف‌شده موقتاً اینجا نگهداری می‌شوند"
                    )
                }
            }
        }
    }
}

@Composable
fun GalleryScreen() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "مجموعه تصاویر",
            color = TextWhite,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "تمام لحظات شما در یک مکان",
            color = TextMuted,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(4) { index ->
                GalleryPlaceholder(index)
            }
        }
    }
}

@Composable
fun GalleryPlaceholder(index: Int) {
    val colors = listOf(
        Color(0xFF263B67),
        Color(0xFF392B61),
        Color(0xFF214C57),
        Color(0xFF49304F)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.9f)
            .background(
                color = colors[index],
                shape = RoundedCornerShape(22.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "✦",
            color = Color.White.copy(alpha = 0.65f),
            fontSize = 38.sp
        )
    }
}

@Composable
fun EmptySection(
    title: String,
    description: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "✧",
            color = AccentPurple,
            fontSize = 58.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            color = TextWhite,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            color = TextMuted,
            fontSize = 13.sp
        )
    }
}
