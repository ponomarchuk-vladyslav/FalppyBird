package com.example.emptyactivity.screens

import android.system.Os.close
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.emptyactivity.LocalNavController
import com.example.emptyactivity.R
import com.example.emptyactivity.helpers.DisplayGivenList
import com.example.emptyactivity.helpers.rememberMutableStateListOf
import com.example.emptyactivity.screens.EPIC
import com.example.emptyactivity.screens.LEGENDARY
import com.example.emptyactivity.sprites.SpriteFactory
import com.example.emptyactivity.sprites.SpriteFactory.renderBackgroundHorizontalFill

@Composable
fun LibraryScreen() {
    val nav = LocalNavController.current
    val spriteSheet = ImageBitmap.imageResource(R.drawable.flappybird)

    val skinsList: List<Pair<Painter, SkinStatus>> = listOf(
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.LOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.LOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.LOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.LOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.UNLOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.UNLOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.UNLOCKED),
        Pair(SpriteFactory.getPainterForSprite(spriteSheet, SpriteFactory.FLAPPYBIRD), SkinStatus.SELECTED),
    )

    Box (modifier = Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize()){
            renderBackgroundHorizontalFill(spriteSheet = spriteSheet, sprite = SpriteFactory.BG_NIGHT)
        }

        Column (Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Library",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            LazyVerticalGrid(GridCells.Fixed(4),
                modifier = Modifier.fillMaxSize()) {
                items(skinsList) { item ->
                    LibraryGridCell(item.first, item.second)
                }
            }
        }
    }
}

@Composable
fun LibraryGridCell(image: Painter, status: SkinStatus = SkinStatus.LOCKED) {
    var color: Color = Color.Transparent;

    if (status == SkinStatus.LOCKED) {
        color = Color.Black
    } else if (status == SkinStatus.SELECTED) {
        color = Color.White
    }
    
    Card(
        Modifier
            .aspectRatio(1f)
            .fillMaxSize()
            .padding(5.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.3f)
        )
    ) {
        Box (contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Image(
                painter = image,
                contentDescription = "",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(2.dp)
            )

            Card(
                Modifier
                    .aspectRatio(1f)
                    .fillMaxSize()
                    .alpha(0.5f),
                colors = CardDefaults.cardColors(
                    containerColor = color
                )) {}
            package com.composables

            import androidx.compose.ui.graphics.Color
                    import androidx.compose.ui.graphics.SolidColor
                    import androidx.compose.ui.graphics.vector.ImageVector
                    import androidx.compose.ui.graphics.vector.path
                    import androidx.compose.ui.unit.dp

            val Icon10k: ImageVector
            get() {
                if (_Icon10k != null) return _Icon10k!!

                _Icon10k = ImageVector.Builder(
                    name = "Icon10k",
                    defaultWidth = 24.dp,
                    defaultHeight = 24.dp,
                    viewportWidth = 960f,
                    viewportHeight = 960f
                ).apply {
                    path(
                        fill = SolidColor(Color(0xFF000000))
                    ) {
                        moveTo(240f, 600f)
                        horizontalLineToRelative(60f)
                        verticalLineToRelative(-240f)
                        horizontalLineTo(200f)
                        verticalLineToRelative(60f)
                        horizontalLineToRelative(40f)
                        close()
                        moveToRelative(140f, 0f)
                        horizontalLineToRelative(100f)
                        quadToRelative(17f, 0f, 28.5f, -11.5f)
                        reflectiveQuadTo(520f, 560f)
                        verticalLineToRelative(-160f)
                        quadToRelative(0f, -17f, -11.5f, -28.5f)
                        reflectiveQuadTo(480f, 360f)
                        horizontalLineTo(380f)
                        quadToRelative(-17f, 0f, -28.5f, 11.5f)
                        reflectiveQuadTo(340f, 400f)
                        verticalLineToRelative(160f)
                        quadToRelative(0f, 17f, 11.5f, 28.5f)
                        reflectiveQuadTo(380f, 600f)
                        moveToRelative(20f, -60f)
                        verticalLineToRelative(-120f)
                        horizontalLineToRelative(60f)
                        verticalLineToRelative(120f)
                        close()
                        moveToRelative(157f, 60f)
                        horizontalLineToRelative(60f)
                        verticalLineToRelative(-90f)
                        lineToRelative(70f, 90f)
                        horizontalLineToRelative(73f)
                        lineToRelative(-93f, -120f)
                        lineToRelative(93f, -120f)
                        horizontalLineToRelative(-73f)
                        lineToRelative(-70f, 90f)
                        verticalLineToRelative(-90f)
                        horizontalLineToRelative(-60f)
                        close()
                        moveTo(200f, 840f)
                        quadToRelative(-33f, 0f, -56.5f, -23.5f)
                        reflectiveQuadTo(120f, 760f)
                        verticalLineToRelative(-560f)
                        quadToRelative(0f, -33f, 23.5f, -56.5f)
                        reflectiveQuadTo(200f, 120f)
                        horizontalLineToRelative(560f)
                        quadToRelative(33f, 0f, 56.5f, 23.5f)
                        reflectiveQuadTo(840f, 200f)
                        verticalLineToRelative(560f)
                        quadToRelative(0f, 33f, -23.5f, 56.5f)
                        reflectiveQuadTo(760f, 840f)
                        close()
                        moveToRelative(0f, -80f)
                        horizontalLineToRelative(560f)
                        verticalLineToRelative(-560f)
                        horizontalLineTo(200f)
                        close()
                        moveToRelative(0f, -560f)
                        verticalLineToRelative(560f)
                        close()
                    }
                }.build()

                return _Icon10k!!
            }

            private var _Icon10k: ImageVector? = null


            Image(painterResource(R))
        }
    }
    
}

enum class SkinStatus(val displayName: String, val status: Int) {
    LOCKED("Locked", 0),
    UNLOCKED("Unlocked", 1),
    SELECTED("Selected", 1)
}