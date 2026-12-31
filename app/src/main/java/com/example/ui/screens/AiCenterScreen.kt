package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.aiAssistantModes
import com.example.data.db.AiChatMessageEntity
import com.example.ui.components.HeroBannerImage
import com.example.ui.components.StatusBadge
import com.example.ui.theme.BabylonGold

@Composable
fun AiCenterScreen(
    selectedModeId: String,
    messages: List<AiChatMessageEntity>,
    isSending: Boolean,
    onSelectMode: (String) -> Unit,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
) {
    val activeMode = remember(selectedModeId) {
        aiAssistantModes.find { it.id == selectedModeId } ?: aiAssistantModes.first()
    }
    var prompt by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Honest Firebase Notice Banner (mandatory per policy when Firebase declined)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, BabylonGold.copy(alpha = 0.6f), RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(Icons.Rounded.Info, contentDescription = null, tint = BabylonGold, modifier = Modifier.size(20.dp))
                Text(
                    text = stringResource(R.string.ai_firebase_notice),
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        // Compact AI Hero
        HeroBannerImage(
            resId = R.drawable.img_ai_center_1798729071040,
            contentDescription = "AI Center Banner",
            height = 104.dp,
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    StatusBadge("وضع المعاينة التجريبية", BabylonGold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        activeMode.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color.White,
                    )
                    Text(activeMode.englishTitle, style = MaterialTheme.typography.labelSmall, color = Color(0xFF94A3B8))
                }
                IconButton(onClick = onClearChat) {
                    Icon(Icons.Rounded.DeleteSweep, contentDescription = "مسح المحادثة", tint = Color.White)
                }
            }
        }

        // 12 Specialized Assistant Modes
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(aiAssistantModes, key = { it.id }) { mode ->
                FilterChip(
                    selected = mode.id == activeMode.id,
                    onClick = { onSelectMode(mode.id) },
                    label = { Text(mode.title) },
                )
            }
        }

        // Messages list
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 4.dp),
        ) {
            if (messages.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Color(activeMode.accentHex), modifier = Modifier.size(28.dp))
                            Text(activeMode.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text(activeMode.descriptionIraqi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            AssistChip(
                                onClick = { prompt = activeMode.samplePrompt },
                                label = { Text("جرّب: ${activeMode.samplePrompt}") },
                            )
                        }
                    }
                }
            } else {
                items(messages, key = { it.id }) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.Start else Arrangement.End,
                    ) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(0.9f),
                            shape = RoundedCornerShape(18.dp),
                            color = if (msg.isUser) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceContainer
                            },
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                if (!msg.isUser && msg.isPlaceholder) {
                                    StatusBadge("نموذج تجريبي — يتطلب Firebase", BabylonGold)
                                }
                                Text(msg.content, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }

        // Input Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = prompt,
                onValueChange = { prompt = it },
                placeholder = { Text("اسأل باللهجة العراقية...") },
                modifier = Modifier.weight(1f).testTag("ai_prompt_input"),
                shape = RoundedCornerShape(16.dp),
                maxLines = 3,
            )
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primary,
            ) {
                IconButton(
                    onClick = {
                        if (prompt.isNotBlank()) {
                            onSendMessage(prompt)
                            prompt = ""
                        }
                    },
                    enabled = !isSending && prompt.isNotBlank(),
                    modifier = Modifier.size(52.dp).testTag("ai_send_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = "إرسال",
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }
        }
    }
}
