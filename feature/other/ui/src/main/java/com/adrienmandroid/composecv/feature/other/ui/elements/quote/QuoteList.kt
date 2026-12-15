package com.adrienmandroid.composecv.feature.other.ui.elements.quote

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import com.adrienmandroid.composecv.core.ui.PreviewFontScale200
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.adrienmandroid.composecv.feature.other.ui.R
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.adrienmandroid.composecv.core.ui.carousel.CarouselArrows
import com.adrienmandroid.composecv.core.ui.theme.ComposeCVTheme
import com.adrienmandroid.composecv.feature.other.ui.preview.data.QuotePreviewParameterData
import com.adrienmandroid.composecv.feature.other.ui.state.QuoteUiState

@Composable
fun QuoteList(
    quotes: List<QuoteUiState>,
    initialPage: Int = 0,
) {
    val pagerState = rememberPagerState(initialPage = initialPage) {
        quotes.size
    }

    Box(modifier = Modifier.semantics { isTraversalGroup = true }) {
        QuoteCarousel(quotes, pagerState)
        CarouselArrows(pagerState, stringResource(R.string.title_quotes))
    }
}

@Composable
@PreviewLightDark
@PreviewFontScale200
fun PreviewQuoteList() {
    val quotes = QuotePreviewParameterData.quotes
    ComposeCVTheme {
        QuoteList(quotes.quotes)
    }
}

@Composable
@PreviewLightDark
@PreviewFontScale200
fun PreviewQuoteListMiddleElement() {
    val quotes = QuotePreviewParameterData.quotes
    ComposeCVTheme {
        QuoteList(quotes = quotes.quotes, initialPage = 1)
    }
}
