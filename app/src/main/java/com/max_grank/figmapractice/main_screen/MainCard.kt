package com.max_grank.figmapractice.main_screen

import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.figmapractice.R
import com.max_grank.figmapractice.ui.theme.md_theme_lightGray_secondary

@Composable
@Preview(showBackground = true)
fun MainCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(25.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 25.dp)
                .verticalScroll(
                    state = rememberScrollState(),
                    enabled = true,
                    flingBehavior = ScrollableDefaults.flingBehavior()
                )
        ) {
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                "Subjects",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(11.dp))
            Text(
                "Recommendations for you",
                fontSize = 17.sp,
                color = md_theme_lightGray_secondary
            )
            Spacer(modifier = Modifier.height(21.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(
                        state = rememberScrollState(),
                        enabled = true,
                        flingBehavior = ScrollableDefaults.flingBehavior()
                    )
            ) {
                SubjectCardItem(
                    icon = R.drawable.ic_square_root,
                    menuIcon = ":",
                    subjectName = "Mathematics"
                )
                Spacer(modifier = Modifier.width(15.dp))
                SubjectCardItem(
                    icon = R.drawable.ic_history,
                    menuIcon = ":",
                    subjectName = "Physics"
                )
            }
            Spacer(modifier = Modifier.height(31.dp))
            Text(
                "Your schedule",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(11.dp))
            Text(
                "Next lessons",
                fontSize = 17.sp,
                color = md_theme_lightGray_secondary
            )
            Spacer(modifier = Modifier.height(21.dp))
            LessonCard(
                lessonName = "Biology",
                lessonTheme = "Chapter 3: Animal kingdom",
                locationAddress = "Room 3-157",
                teacherName = "Светлана Иванова",
                locationIcon = R.drawable.ic_location,
                menuIcon = ":",
                teacherAvatar = R.drawable.svetlana_ivanovna
            )
        }
    }
}
