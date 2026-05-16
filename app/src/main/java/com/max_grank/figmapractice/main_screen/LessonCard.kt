package com.max_grank.figmapractice.main_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.max_grank.figmapractice.ui.theme.Pink40
import com.max_grank.figmapractice.ui.theme.Pink80
import com.max_grank.figmapractice.ui.theme.Purple40
import com.max_grank.figmapractice.ui.theme.Purple80
import com.max_grank.figmapractice.ui.theme.PurpleGrey40
import com.max_grank.figmapractice.ui.theme.PurpleGrey80
import com.max_grank.figmapractice.ui.theme.md_theme_dark_errorContainer
import com.max_grank.figmapractice.ui.theme.md_theme_dark_inversePrimary
import com.max_grank.figmapractice.ui.theme.md_theme_dark_onTertiary
import com.max_grank.figmapractice.ui.theme.md_theme_dark_primaryContainer
import com.max_grank.figmapractice.ui.theme.md_theme_dark_secondaryContainer
import com.max_grank.figmapractice.ui.theme.md_theme_dark_surfaceTint
import com.max_grank.figmapractice.ui.theme.md_theme_light_tertiary

@Composable
fun LessonCard(
    lessonName: String,
    lessonTheme: String,
    locationAddress: String,
    teacherName: String,
    locationIcon: Int,
    menuIcon: String,
    teacherAvatar: Int
) {

    val colors = listOf(
        Purple80,
        PurpleGrey80,
        Pink80,
        Purple40,
        PurpleGrey40,
        Pink40,
        md_theme_dark_primaryContainer,
        md_theme_dark_secondaryContainer,
        md_theme_dark_onTertiary,
        md_theme_dark_errorContainer,
        md_theme_dark_inversePrimary,
        md_theme_dark_surfaceTint,
        md_theme_light_tertiary
    )

    val bgColor = colors.random()

    ConstraintLayout(
        modifier = Modifier
            .size(width = 325.dp, height = 185.dp)
            .clip(RoundedCornerShape(25.dp))
            .background(bgColor)
    ) {
        val (
            lessonNameText,
            lessonThemeText,
            locationText,
            teacherNameText,
            locationIconElement,
            menuIconElement,
            teacherFace
        ) = createRefs()

        Box(
            modifier = Modifier
                .constrainAs(lessonNameText) {
                    start.linkTo(parent.start, margin = 25.dp)
                    top.linkTo(parent.top, margin = 25.dp)
                }
        ) {
            Text(
                lessonName,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier,
                color = Color.White
            )
        }
        Box(
            modifier = Modifier
                .constrainAs(lessonThemeText) {
                    start.linkTo(parent.start, margin = 25.dp)
                    top.linkTo(lessonNameText.bottom, margin = 21.dp)
                }
        ) {
            Text(
                lessonTheme,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier,
                color = Color.White
            )
        }
        Icon(
            painter = painterResource(id = locationIcon),
            contentDescription = "location icon",
            modifier = Modifier
                .constrainAs(locationIconElement) {
                    top.linkTo(lessonThemeText.bottom, margin = 21.dp)
                    start.linkTo(parent.start, margin = 25.dp)
                }
        )
        Box(
            modifier = Modifier
                .constrainAs(locationText) {
                    start.linkTo(locationIconElement.end, margin = 11.dp)
                    top.linkTo(lessonThemeText.bottom, margin = 21.dp)
                }
        ) {
            Text(
                locationAddress,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier,
                color = Color.White
            )
        }
        Image(
            painter = painterResource(id = teacherAvatar),
            contentDescription = "picture",
            modifier = Modifier
                .constrainAs(teacherFace) {
                    start.linkTo(parent.start, margin = 25.dp)
                    top.linkTo(locationIconElement.bottom, margin = 15.dp)
                }
                .size(24.dp)
                .clip(CircleShape)
        )
        Box(
            modifier = Modifier
                .constrainAs(teacherNameText) {
                    start.linkTo(teacherFace.end, margin = 11.dp)
                    top.linkTo(locationIconElement.bottom, margin = 15.dp)
                }
        ) {
            Text(
                teacherName,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier,
                color = Color.White
            )
        }
        Box(
            modifier = Modifier
                .constrainAs(menuIconElement) {
                    top.linkTo(parent.top, margin = 21.dp)
                    end.linkTo(parent.end, margin = 25.dp)
                }
        ) {
            Text(
                menuIcon,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

    }
}

