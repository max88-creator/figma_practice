package com.max_grank.figmapractice.main_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun SubjectCardItem(
    icon: Int,
    menuIcon: String,
    subjectName: String
) {
    val colors = listOf(
        Purple80,
        PurpleGrey80,
        Pink80,
        Purple40,
        PurpleGrey40,
        Pink40
    )
    val cardColor = colors.random()

    val menuColor = listOf(
        md_theme_dark_primaryContainer,
        md_theme_dark_secondaryContainer,
        md_theme_dark_onTertiary,
        md_theme_dark_errorContainer,
        md_theme_dark_inversePrimary,
        md_theme_dark_surfaceTint,
        md_theme_light_tertiary
    )


    ConstraintLayout(
        modifier = Modifier
            .size(width = 155.dp, height = 115.dp)
            .clip(RoundedCornerShape(25.dp))
            .background(cardColor)
    ) {
        val (subject,
            subjectIcon,
            menu) = createRefs()
        Image(
            painter = painterResource(id = icon),
            contentDescription = "subject icon",
            modifier = Modifier
                .constrainAs(subjectIcon) {
                    top.linkTo(parent.top, margin = 15.dp)
                    start.linkTo(parent.start, margin = 15.dp)
                }
                .size(24.dp)
        )
        Box(
            modifier = Modifier
                .constrainAs(menu) {
                    top.linkTo(parent.top, margin = 15.dp)
                    end.linkTo(parent.end, margin = 15.dp)
                }
                .size(24.dp)
        ) {
            Text(
                text = menuIcon,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(subject) {
                    bottom.linkTo(parent.bottom, margin = 15.dp)
                    start.linkTo(parent.start, margin = 15.dp)
                }
        ) {
            Text(
                subjectName,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier,
                color = Color.White
            )
        }
    }
}