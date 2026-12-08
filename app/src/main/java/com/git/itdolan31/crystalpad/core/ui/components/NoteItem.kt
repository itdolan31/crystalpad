/*
 * Crystalpad
 * Copyright (C) 2026 itdolan31
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.git.itdolan31.crystalpad.core.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.git.itdolan31.crystalpad.R
import com.git.itdolan31.crystalpad.core.data.local.room.entity.NoteEntity
import com.git.itdolan31.crystalpad.core.utils.formatDateTime
import com.git.itdolan31.crystalpad.domain.model.DatePatternType
import com.git.itdolan31.crystalpad.domain.model.TimePatternType

@Composable
fun NoteItem(
    onClick: () -> Unit,
    note: NoteEntity,
    trashRetention: Long? = null,
    datePattern: DatePatternType,
    timePattern: TimePatternType,
    onRestoreClick: () -> Unit = {},
    onDeleteClick: () -> Unit,
    onInfoClick: () -> Unit
) {
    var showMenu by rememberSaveable { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .border(
                width = 0.8.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Column(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                if (note.title.isNotBlank()) {
                    Text(
                        note.title,
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleMedium,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

                Text(
                    note.content,
                    style = MaterialTheme.typography.bodyMedium,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 3
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_date_range),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.primary,
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        formatDateTime(
                            if (note.isTrashed && note.trashedAt != null && trashRetention != null) {
                                note.trashedAt + trashRetention
                            } else {
                                note.updatedAt
                            }, datePattern.pattern
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(Modifier.width(8.dp))

                    Icon(
                        painter = painterResource(R.drawable.ic_schedule),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.primary,
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        formatDateTime(
                            if (note.isTrashed && note.trashedAt != null && trashRetention != null) {
                                note.trashedAt + trashRetention
                            } else {
                                note.updatedAt
                            }, timePattern.pattern
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Box {
                IconButton(
                    onClick = { showMenu = true },
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_more_vert),
                        contentDescription = stringResource(R.string.more_options),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                DropdownMenu(
                    expanded = showMenu, onDismissRequest = { showMenu = false }) {
                    if (note.isTrashed) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.restore)) },
                            onClick = {
                                showMenu = false
                                onRestoreClick()
                            },
                            leadingIcon = {
                                Icon(
                                    painter = painterResource(R.drawable.ic_restore_from_trash),
                                    contentDescription = null
                                )
                            })
                    }

                    DropdownMenuItem(text = {
                        Text(stringResource(R.string.delete))
                    }, onClick = {
                        showMenu = false
                        onDeleteClick()
                    }, leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_delete),
                            contentDescription = null
                        )
                    })

                    DropdownMenuItem(text = { Text(stringResource(R.string.info)) }, onClick = {
                        showMenu = false
                        onInfoClick()
                    }, leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_info), contentDescription = null
                        )
                    })
                }
            }
        }
    }
}