package com.adrienmandroid.composecv.feature.other.ui.elements.study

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
import androidx.compose.ui.unit.dp
import com.adrienmandroid.composecv.core.ui.carousel.CarouselArrows
import com.adrienmandroid.composecv.core.ui.theme.ComposeCVTheme
import com.adrienmandroid.composecv.feature.other.ui.preview.data.StudyPreviewParameterData
import com.adrienmandroid.composecv.feature.other.ui.state.StudyUiState

val studyVerticalSpacing = 10.dp

@Composable
fun StudyList(
    studies: List<StudyUiState>,
    initialPage: Int = 0,
) {
    val pagerState = rememberPagerState(initialPage = initialPage) {
        studies.size
    }
    Box(modifier = Modifier.semantics { isTraversalGroup = true }) {
        StudyCarousel(
            studies,
            pagerState
        )
        CarouselArrows(pagerState, stringResource(R.string.title_diplomas))
    }
}

@Composable
@PreviewLightDark
@PreviewFontScale200
fun PreviewStudyList() {
    val studies = StudyPreviewParameterData().studies
    ComposeCVTheme {
        StudyList(studies = studies.studies)
    }
}

@Composable
@PreviewLightDark
@PreviewFontScale200
fun PreviewStudyListMiddleElement() {
    val studies = StudyPreviewParameterData().studies
    ComposeCVTheme {
        StudyList(studies = studies.studies, initialPage = 1)
    }
}
