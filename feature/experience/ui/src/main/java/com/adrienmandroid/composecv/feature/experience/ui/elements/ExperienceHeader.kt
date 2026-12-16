package com.adrienmandroid.composecv.feature.experience.ui.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.adrienmandroid.composecv.core.ui.PreviewFontScale200
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.adrienmandroid.composecv.core.ui.SelfLoadingPicture
import com.adrienmandroid.composecv.core.ui.theme.ComposeCVTheme
import com.adrienmandroid.composecv.core.ui.theme.colorDarkerGreen
import com.adrienmandroid.composecv.core.ui.theme.colorLighterGreen
import com.adrienmandroid.composecv.core.ui.theme.onSurfaceTitle

@Composable
fun ExperienceHeader(logoUrl: String, name: String, headerColor: Color, headerContentColor: Color) {
    val contentColor = headerContentColor.takeOrElse { MaterialTheme.colors.onSurfaceTitle }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(headerColor),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row {
            SelfLoadingPicture(
                pictureUrl = logoUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .padding(expHorizontalSpacing, 0.dp),
                colorFilter = ColorFilter.tint(contentColor),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(expHorizontalSpacing))
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = name,
                style = MaterialTheme.typography.h5,
                fontWeight = FontWeight.Bold,
                color = contentColor,
                textAlign = TextAlign.Center
            )
        }

    }

}

@PreviewLightDark
@Composable
@PreviewFontScale200
fun PreviewExperienceHeader() {
    ComposeCVTheme {
        Column {
            ExperienceHeader(
                logoUrl = "",
                name = "Name experience header 1",
                colorDarkerGreen,
                Color.Unspecified
            )
            ExperienceHeader(
                logoUrl = "",
                name = "Name experience header 2",
                colorLighterGreen,
                Color.Black
            )
        }

    }
}