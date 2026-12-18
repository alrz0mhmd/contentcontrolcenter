package com.contentcontrolcenter.app.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.contentcontrolcenter.core.domain.model.AppCalendar
import com.contentcontrolcenter.core.domain.model.AppCurrency
import com.contentcontrolcenter.core.domain.model.AppLanguage
import com.contentcontrolcenter.core.ui.components.LiquidGlassButton
import com.contentcontrolcenter.core.ui.components.LiquidGlassCard
import com.contentcontrolcenter.core.ui.components.LiquidGlassChip

@Composable
fun OnboardingScreen(
    onSavePreferences: (AppLanguage, AppCalendar, AppCurrency) -> Unit
) {
    var selectedLanguage by remember { mutableStateOf(AppLanguage.PERSIAN) }
    var selectedCalendar by remember { mutableStateOf(AppCalendar.SOLAR_HIJRI) }
    var selectedCurrency by remember { mutableStateOf(AppCurrency.TOMAN) }

    val isPersian = selectedLanguage == AppLanguage.PERSIAN

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isPersian) "خوش آمدید به مرکز کنترل محتوا" else "Welcome to Content Control Center",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isPersian) "تنظیمات اولیه خود را انتخاب کنید" else "Select your initial preferences",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Language Selection
            LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(
                        text = if (isPersian) "زبان برنامه" else "Language",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppLanguage.entries.forEach { lang ->
                            LiquidGlassChip(
                                selected = selectedLanguage == lang,
                                onClick = { selectedLanguage = lang },
                                label = lang.displayName,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Calendar Selection
            LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(
                        text = if (isPersian) "تقویم" else "Calendar",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppCalendar.entries.forEach { cal ->
                            LiquidGlassChip(
                                selected = selectedCalendar == cal,
                                onClick = { selectedCalendar = cal },
                                label = cal.displayName,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Currency Selection
            LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(
                        text = if (isPersian) "واحد پول" else "Currency",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppCurrency.entries.forEach { curr ->
                            LiquidGlassChip(
                                selected = selectedCurrency == curr,
                                onClick = { selectedCurrency = curr },
                                label = curr.displayName,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            LiquidGlassButton(
                text = if (isPersian) "تایید و شروع کار" else "Confirm & Get Started",
                onClick = { onSavePreferences(selectedLanguage, selectedCalendar, selectedCurrency) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            )
        }
    }
}
