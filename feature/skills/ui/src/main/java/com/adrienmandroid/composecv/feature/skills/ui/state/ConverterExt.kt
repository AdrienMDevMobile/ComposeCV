package com.adrienmandroid.composecv.feature.skills.ui.state

import com.adrienmandroid.composecv.core.ui.theme.colorSkillHigh
import com.adrienmandroid.composecv.core.ui.theme.colorSkillLow
import com.adrienmandroid.composecv.core.ui.theme.colorSkillMedium
import com.adrienmandroid.composecv.feature.skills.domain.model.Skill
import java.text.NumberFormat

fun Skill.toUiState() = when(this){
    is Skill.PercentageSkill -> SkillUiState.PercentageSkillUiState(
        name = name,
        percentString = targetValue.toPercentString(),
        targetValue = targetValue,
        targetValueColor = targetValue.getSkillColor(),
        explanation = explanation
    )
    is Skill.Subskills -> SkillUiState.SubskillsUiState(
        name = name,
        subSkills = subSkills,
        explanation = explanation
    )
}

// Locale-aware: "70 %" in French, "70%" in English
private fun Float.toPercentString(): String = NumberFormat.getPercentInstance().format(this)

fun Float.getSkillColor() = when {
    this >= 0.8f -> colorSkillHigh
    this >= 0.6f -> colorSkillMedium
    else -> colorSkillLow
}