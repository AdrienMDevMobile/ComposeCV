package com.adrienmandroid.composecv.feature.skills.ui.element

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults.buttonColors
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.adrienmandroid.composecv.core.ui.PreviewFontScale200
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.adrienmandroid.composecv.core.ui.theme.ComposeCVTheme
import com.adrienmandroid.composecv.core.ui.toAnnotatedString
import com.adrienmandroid.composecv.feature.skills.ui.R
import com.adrienmandroid.composecv.feature.skills.ui.preview.SkillsPreviewParameterDataProvider
import com.adrienmandroid.composecv.feature.skills.ui.state.SkillUiState

@Composable
fun SkillCard(skill: SkillUiState) {

    val isTextVisible = remember { MutableLiveData(false) }
    val textVisible by isTextVisible.observeAsState(false)
    val buttonState = stringResource(
        if (textVisible) R.string.button_state_expanded else R.string.button_state_collapsed
    )
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(25.dp)
            )
            .padding(10.dp, 10.dp), backgroundColor = MaterialTheme.colors.background,
        elevation = 5.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {

            Text(text = skill.name, style = MaterialTheme.typography.h6)
            Spacer(modifier = Modifier.height(10.dp))

            when (skill) {
                is SkillUiState.PercentageSkillUiState -> {
                    SkillBar(
                        skillName = skill.name,
                        percentageString = skill.percentString,
                        targetValue = skill.targetValue,
                        targetValueColor = skill.targetValueColor
                    )
                }

                is SkillUiState.SubskillsUiState -> {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Text(
                            text = skill.subSkills.first,
                            style = MaterialTheme.typography.body1
                        )
                        Text(
                            text = skill.subSkills.second,
                            style = MaterialTheme.typography.body1
                        )
                    }
                }
            }

            SkillText(isTextVisible, skill.explanation)
            Spacer(modifier = Modifier.height(10.dp))

            Button(
                modifier = Modifier
                    .size(40.dp, 20.dp)
                    .align(CenterHorizontally)
                    .semantics { stateDescription = buttonState },
                contentPadding = PaddingValues(0.dp),
                colors = buttonColors(backgroundColor = MaterialTheme.colors.primaryVariant),
                onClick = {
                    isTextVisible.value = when (isTextVisible.value) {
                        true -> false
                        else -> true
                    }
                }) {
                ShowMore(isVisible = isTextVisible, skillName = skill.name)
            }

        }
    }
}

@Composable
fun ShowMore(isVisible: LiveData<Boolean>, skillName: String) {
    val visible by isVisible.observeAsState(false)

    if (!visible) {
        Image(
            painter = painterResource(id = R.drawable.ic_skill_arrow_down),
            contentDescription = stringResource(R.string.button_show_more_description, skillName),
            modifier = Modifier
                .size(20.dp)
                .testTag(showMoreTestTag)
        )
    } else {
        Image(
            painter = painterResource(id = R.drawable.ic_skill_arrow_up),
            contentDescription = stringResource(R.string.button_show_less_description, skillName),
            modifier = Modifier
                .size(20.dp)
                .testTag(showMoreTestTag)
        )
    }
}

const val showMoreTestTag = "showMoreTestTag"

@Composable
fun SkillText(isVisible: LiveData<Boolean>, text: String) {
    val textAnnotated = text.toAnnotatedString()

    val visible by isVisible.observeAsState(false)
    //https://stackoverflow.com/questions/66560404/jetpack-compose-unresolved-reference-observeasstate
    if (visible) {
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = textAnnotated)
    }
}

@PreviewLightDark
@Composable
@PreviewFontScale200
fun SkillCardPreview(
    @PreviewParameter(SkillsPreviewParameterDataProvider::class) skill: SkillUiState
) {
    ComposeCVTheme {
        SkillCard(skill)
    }
}
