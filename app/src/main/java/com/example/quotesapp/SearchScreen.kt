package com.example.quotesapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchScreen() {
    val tabs = listOf("Authors", "Quotes", "Tags")

    Column(modifier = Modifier.padding(10.dp)) {


        Text("Search", Modifier.padding(bottom = 8.dp)
        , fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
    Card(modifier = Modifier.padding(10.dp), shape = RoundedCornerShape(8.dp)) {
        val search = remember { mutableStateOf(TextFieldValue("")) }

        TextField(
            value = search.value.text,
            onValueChange = {
            },
            placeholder = { Text("Search") },
            modifier = Modifier.fillMaxSize(),
            leadingIcon = { Text("🔍") }
        )

    }
    ScrolableTabLayout(modifier= Modifier,tabs)


}

@Composable
fun ScrolableTabLayout(modifier: Modifier.Companion, tabs: List<String>) {
    var selectedTabIndex = remember { mutableIntStateOf(0) }
    Column {
        ScrollableTabRow(selectedTabIndex = selectedTabIndex.value, edgePadding = 16.dp) {

            tabs.forEachIndexed { index, title ->
                Text(
                    text = title,
                    modifier = Modifier.padding(16.dp)
                        .clickable {
                            selectedTabIndex.value = index
                        }
                )
            }

        }
    }
    Column {
        when (selectedTabIndex.value) {

            0 -> AuthorScreen()
            1 -> QuotesScreen()
            2 -> TagsScreen()
            else -> AuthorScreen()
        }
    }
}

@Composable
fun TagsScreen() {
    Text("Tags")
}

@Composable
fun QuotesScreen() {
    Text("Tags")
}

@Composable
fun AuthorScreen() {
    Text("Tags")
}

