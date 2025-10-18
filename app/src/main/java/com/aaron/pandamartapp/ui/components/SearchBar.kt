package com.aaron.pandamartapp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.pandamartapp.theme.PandaMartAppTheme
import com.aaron.pandamartapp.theme.Pink3
import com.aaron.pandamartapp.theme.Transparent
import com.aaron.pandamartapp.theme.White
import com.aaron.pandamartapp.util.CustomIcon
import com.aaron.pandamartapp.util.getIcon

@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    text: String,
    placeholderText: String = "Search",
    onTextChange: (String) -> Unit,

) {
    // Search Bar Text Field
    TextField(
        // Modifier
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),

        // Text Field Behaviors
        value = text,
        onValueChange = onTextChange,
        singleLine = true,

        // Decorative
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Pink3,
            focusedContainerColor = Pink3,
            unfocusedIndicatorColor = Transparent,
            focusedIndicatorColor = Transparent,
        ),
        shape = RoundedCornerShape(32.dp),
        placeholder = {
            Text(
                text = placeholderText,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = White
            )
        },
        trailingIcon = {
            Icon(
                painter = getIcon(CustomIcon.Filter),
                contentDescription = "Filter",
                tint = White
            )
        }
    )
}







@Preview(showBackground = true, showSystemUi = false)
@Composable
fun SearchBarPreview() {
    PandaMartAppTheme {
        SearchBar(
            text = "",
            placeholderText = "Search",
            onTextChange = {})
    }
}