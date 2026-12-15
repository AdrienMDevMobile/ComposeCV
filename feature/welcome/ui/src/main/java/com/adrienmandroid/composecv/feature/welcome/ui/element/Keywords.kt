package com.adrienmandroid.composecv.feature.welcome.ui.element

//import com.adrienmandroid.composecv.core.test.R as TestingR
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.adrienmandroid.composecv.core.ui.PreviewFontScale200
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.adrienmandroid.composecv.core.ui.theme.ComposeCVTheme
import com.adrienmandroid.composecv.core.ui.theme.border
import com.google.accompanist.flowlayout.FlowRow
import com.adrienmandroid.composecv.feature.welcome.domain.model.Keyword as KeywordData

@Composable
private fun Keyword(keyword: String) {
    val shape = CircleShape
    Text(
        text = "#$keyword",
        style = MaterialTheme.typography.body1.copy(
            color = MaterialTheme.colors.onSurface,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        ),
        modifier = Modifier
            .padding(5.dp)
            .border(2.dp, MaterialTheme.colors.border, shape)
            .background(MaterialTheme.colors.surface, shape)
            .padding(12.dp, 5.dp)
    )
}

@ExperimentalFoundationApi
@Composable
fun Keywords(vararg keywords: KeywordData) {
    FlowRow {
        for (keyword in keywords) {
            Keyword(keyword.value)
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
@PreviewLightDark
@PreviewFontScale200
fun PreviewKeywords() {
    ComposeCVTheme {
        Keywords(
            KeywordData("Keyword1"),
            KeywordData("Keyword2"),
            KeywordData("Keyword3"),
            KeywordData("Keyword4"),
            KeywordData("Keyword5"),
        )
    }
}