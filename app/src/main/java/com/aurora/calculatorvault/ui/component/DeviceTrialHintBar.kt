package com.aurora.calculatorvault.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.aurora.calculatorvault.R
import com.aurora.calculatorvault.core.designsystem.icon.VaultIcons
import com.aurora.calculatorvault.core.designsystem.typography.AppTextStyles
import com.aurora.calculatorvault.feature.entitlement.domain.EntitlementSource
import com.aurora.calculatorvault.feature.entitlement.domain.EntitlementState
import java.time.Duration

/**
 * Compact trial hint under page headers. Visible only while the effective entitlement
 * source is [EntitlementSource.DeviceTrial]; otherwise takes no space.
 */
@Composable
fun DeviceTrialHintBar(
    entitlement: EntitlementState,
    modifier: Modifier = Modifier,
) {
    val trial = entitlement.source as? EntitlementSource.DeviceTrial ?: return
    val remaining = Duration.ofMillis(trial.remainingMillis.coerceAtLeast(0L))
    val dark = useVaultDarkVisuals()
    val background = if (dark) {
        Color(0xFFAA8BFF).copy(alpha = 0.14f)
    } else {
        Color(0xFFEEE8FF)
    }
    val content = if (dark) {
        VaultMainColors.TextSecondary
    } else {
        Color(0xFF6B5B95)
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .testTag("device_trial_hint_bar")
            .background(background, RoundedCornerShape(8.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = VaultIcons.Timer,
            contentDescription = null,
            tint = content,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = stringResource(
                R.string.device_trial_hint_bar,
                remaining.toDays(),
                remaining.toHours() % 24,
            ),
            style = AppTextStyles.Caption,
            color = content,
        )
    }
}
