package com.adrienmandroid.composecv.feature.other.ui.elements.quote

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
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

    Box {
        QuoteCarousel(quotes, pagerState)
        CarouselArrows(pagerState)
    }
}

@Composable
@PreviewLightDark
fun PreviewQuoteList() {
    val quotes = QuotePreviewParameterData.quotes
    ComposeCVTheme {
        QuoteList(quotes.quotes)
    }
}

@Composable
@PreviewLightDark
fun PreviewQuoteListMiddleElement() {
    val quotes = QuotePreviewParameterData.quotes
    ComposeCVTheme {
        QuoteList(quotes = quotes.quotes, initialPage = 1)
    }
}
