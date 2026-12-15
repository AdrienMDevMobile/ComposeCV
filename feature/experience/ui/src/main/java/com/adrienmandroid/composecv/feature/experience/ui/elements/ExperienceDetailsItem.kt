package com.adrienmandroid.composecv.feature.experience.ui.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.adrienmandroid.composecv.core.ui.PreviewFontScale200
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.adrienmandroid.composecv.core.ui.theme.ComposeCVTheme
import com.adrienmandroid.composecv.core.ui.toAnnotatedString

@Composable
fun ExperienceDetailsItem(informations: List<String>) {
    Column {
        informations.forEach { information ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colors.background)
                    .padding(expHorizontalSpacing, 0.dp)
            ) {
                Text(
                    information.toAnnotatedString(),
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.body1
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
@PreviewFontScale200
fun PreviewExperienceDetailsItem() {
    ComposeCVTheme {
        Column {
            ExperienceDetailsItem(
                listOf(
                    "Lorem <b>ipsum</b>",
                    "Lorem ipsum",
                )
            )
        }
    }
}