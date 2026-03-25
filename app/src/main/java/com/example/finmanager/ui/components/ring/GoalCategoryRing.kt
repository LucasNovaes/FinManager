package com.example.finmanager.ui.components.ring

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.finmanager.domain.entities.InvestmentEntity
import com.example.finmanager.domain.enum.CategoryEnum
import com.example.finmanager.ui.model.GoalRingCalculator
import com.example.finmanager.utils.format.MoneyFormat
import java.math.BigDecimal
import java.math.RoundingMode
import java.util.Locale

@Composable
fun GoalCategoryRing(
    items: List<InvestmentEntity>,
    goalAmount: BigDecimal,
    modifier: Modifier = Modifier,
    selectedCategory: CategoryEnum? = null,
    onCategoryClick: (CategoryEnum) -> Unit = {},
) {
    val ringData = remember(items, goalAmount) {
        GoalRingCalculator.calculate(items, goalAmount)
    }
    val filteredSlices = remember(ringData.slices, selectedCategory) {
        if (selectedCategory == null) ringData.slices
        else ringData.slices.filter { it.category == selectedCategory }
    }
    val filteredAmount = remember(filteredSlices, selectedCategory, ringData.totalAmount) {
        if (selectedCategory == null) {
            ringData.totalAmount
        } else {
            filteredSlices.fold(BigDecimal.ZERO) { acc, slice -> acc.add(slice.amount) }
        }
    }

    val trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f)
    val animatedProgress = remember { Animatable(0f) }
    val animatedCenterValue = remember { Animatable(0f) }

    LaunchedEffect(filteredSlices, selectedCategory, ringData.goalAmount) {
        animatedProgress.snapTo(0f)
        animatedProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1100, easing = LinearOutSlowInEasing),
        )
    }

    LaunchedEffect(filteredAmount, selectedCategory) {
        animatedCenterValue.snapTo(0f)
        animatedCenterValue.animateTo(
            targetValue = filteredAmount.toFloat(),
            animationSpec = tween(durationMillis = 900, easing = LinearOutSlowInEasing),
        )
    }

    val animatedTotalAmount = remember(animatedCenterValue.value) {
        BigDecimal(animatedCenterValue.value.toDouble()).setScale(2, RoundingMode.HALF_UP)
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(270.dp)
                .shadow(elevation = 20.dp, shape = CircleShape)
                .clip(CircleShape)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceVariant,
                        ),
                    ),
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Canvas(modifier = Modifier.size(220.dp)) {
                val strokeWidth = 24.dp.toPx()
                val glowStrokeWidth = 32.dp.toPx()
                val start = -90f

                drawArc(
                    color = trackColor,
                    startAngle = start,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                )

                var currentAngle = start

                filteredSlices.forEach { slice ->
                    val sliceSweep = 360f * slice.fraction * animatedProgress.value
                    if (sliceSweep <= 0f) return@forEach

                    val colors = gradientColorsForCategory(slice.category)

                    // Soft glow behind each segment for a more modern look.
                    drawArc(
                        color = colors.first.copy(alpha = 0.20f),
                        startAngle = currentAngle,
                        sweepAngle = sliceSweep,
                        useCenter = false,
                        style = Stroke(width = glowStrokeWidth, cap = StrokeCap.Round),
                    )

                    drawArc(
                        brush = Brush.linearGradient(
                            colors = listOf(colors.first, colors.second),
                            start = Offset.Zero,
                            end = Offset(size.width, size.height),
                        ),
                        startAngle = currentAngle,
                        sweepAngle = sliceSweep,
                        useCenter = false,
                        style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                    )

                    currentAngle += sliceSweep
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = MoneyFormat.formatAsCurrency(animatedTotalAmount),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                if (selectedCategory != null) {
                    Text(
                        text = "Categoria: ${selectedCategory.name}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Text(
                    text = "Meta: ${MoneyFormat.formatAsCurrency(ringData.goalAmount)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "Falta: ${MoneyFormat.formatAsCurrency(ringData.remainingAmount)}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ringData.slices.forEach { slice ->
                val colors = gradientColorsForCategory(slice.category)
                LegendChip(
                    label = slice.category.name,
                    value = percentLabel(slice.fraction),
                    startColor = colors.first,
                    endColor = colors.second,
                    selected = selectedCategory == slice.category,
                    onClick = { onCategoryClick(slice.category) },
                )
            }

            if (ringData.remainingFraction > 0f) {
                LegendChip(
                    label = "FALTA",
                    value = percentLabel(ringData.remainingFraction),
                    startColor = trackColor,
                    endColor = trackColor,
                    selected = selectedCategory == null,
                )
            }
        }
    }
}

@Composable
private fun LegendChip(
    label: String,
    value: String,
    startColor: Color,
    endColor: Color,
    selected: Boolean,
    onClick: (() -> Unit)? = null,
) {
    val containerColor = if (selected) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
    } else {
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
    }

    Surface(
        shape = CircleShape,
        color = containerColor,
        shadowElevation = 4.dp,
    ) {
        Row(
            modifier = Modifier
                .clip(CircleShape)
                .border(
                    width = if (selected) 1.dp else 0.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                    shape = CircleShape,
                )
                .clickable(enabled = onClick != null) { onClick?.invoke() }
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(startColor, endColor),
                        ),
                    ),
            )
            Text(
                text = "$label $value",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            )
        }
    }
}

private fun percentLabel(fraction: Float): String {
    return String.format(Locale.getDefault(), "%.1f%%", fraction * 100f)
}

private fun gradientColorsForCategory(category: CategoryEnum): Pair<Color, Color> {
    return when (category) {
        CategoryEnum.CDI -> Color(0xFF5B8CFF) to Color(0xFF4CD8A0)
        CategoryEnum.CRIPTO -> Color(0xFF9B5CFF) to Color(0xFFFF7CA8)
        CategoryEnum.CDB -> Color(0xFFFFA726) to Color(0xFFFF7043)
        CategoryEnum.LCA -> Color(0xFF26A69A) to Color(0xFF66BB6A)
        CategoryEnum.LCI -> Color(0xFFFFD54F) to Color(0xFFFFB300)
        CategoryEnum.OTHER -> Color(0xFF90A4AE) to Color(0xFF607D8B)
    }
}


