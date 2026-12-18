package com.example.myfirstapp

import androidx.compose.ui.tooling.preview.Preview
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val category: String,
    val year: Int
)
val books = listOf(
    Book(1, "Kotlin Basics", "Sara Malik", "Programming", 2021),
    Book(2, "Database Design", "Omar Farooq", "Databases", 2019),
    Book(3, "Network Fundamentals", "Hina Aslam", "Networks", 2020),
    Book(4, "Android with Compose", "Danish Ali", "Programming", 2024),
    Book(5, "SQL in Practice", "Sana Javed", "Databases", 2022),
    Book(6, "Clean Code Habits", "Kamran Shah", "Programming", 2018),
    Book(7, "Routing and Switching", "Ayesha Khan", "Networks", 2017),
    Book(8, "Data Structures", "Imran Haider", "Programming", 2020),
    Book(9, "NoSQL Databases", "Rabia Noor", "Databases", 2023),
    Book(10, "Wireless Networks", "Faisal Iqbal", "Networks", 2021),
    Book(11, "Algorithms Explained", "Nadia Rehman", "Programming", 2022),
    Book(12, "Query Optimisation", "Tariq Mehmood", "Databases", 2024)
)
@Composable
fun BookCard(
    book: Book,
    isExpanded: Boolean,
    isInReadingList: Boolean,
    onCardClick: () -> Unit,
    onToggleReadingList: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = onCardClick
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = book.title,
                style = MaterialTheme.typography.titleMedium
            )

            Text(text = "Author: ${book.author}")

            Text(text = "Category: ${book.category}")

            if (isExpanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "ID: ${book.id}")
                Text(text = "Year: ${book.year}")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onToggleReadingList,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isInReadingList) "Remove" else "Add")
            }
        }
    }
}

@Composable
fun BookCatalogueScreen() {
    var expandedBookId by rememberSaveable { mutableStateOf<Int?>(null) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf("All") }
    var sortOption by rememberSaveable { mutableStateOf("Title A to Z") }
    var sortDropdownExpanded by remember { mutableStateOf(false) }
    val readingListSaver: Saver<MutableState<Set<Int>>, Any> = listSaver(
        save = { it.value.toList() },
        restore = { mutableStateOf(it.toSet()) }
    )
    var readingListIds by rememberSaveable(saver = readingListSaver) {
        mutableStateOf(setOf())
    }

    val trimmedQuery = searchQuery.trim().lowercase()
    val filteredBooks = books.filter { book ->
        val matchesCategory = selectedCategory == "All" || book.category.equals(selectedCategory, ignoreCase = true)
        val matchesSearch = trimmedQuery.isEmpty() ||
            book.title.lowercase().contains(trimmedQuery) ||
            book.author.lowercase().contains(trimmedQuery)
        matchesCategory && matchesSearch
    }

    val sortedBooks = when (sortOption) {
        "Newest first" -> filteredBooks.sortedWith(compareByDescending<Book> { it.year }.thenBy { it.title })
        else -> filteredBooks.sortedBy { it.title }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Book Catalogue",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search by title or author") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val categories = listOf("All", "Programming", "Databases", "Networks")
            categories.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { sortDropdownExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Sort: $sortOption",
                    modifier = Modifier.weight(1f)
                )
                Text("▼")
            }

            DropdownMenu(
                expanded = sortDropdownExpanded,
                onDismissRequest = { sortDropdownExpanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Title A to Z") },
                    onClick = {
                        sortOption = "Title A to Z"
                        sortDropdownExpanded = false
                    }
                )
                DropdownMenuItem(
                    text = { Text("Newest first") },
                    onClick = {
                        sortOption = "Newest first"
                        sortDropdownExpanded = false
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Showing ${sortedBooks.size} of ${books.size} · Reading list: ${readingListIds.size}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (sortedBooks.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "No books found.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(
                    onClick = {
                        searchQuery = ""
                        selectedCategory = "All"
                    }
                ) {
                    Text("Clear filters")
                }
            }
        } else {
            LazyColumn {

                items(
                    items = sortedBooks,
                    key = { book -> book.id }
                ) { book ->

                    BookCard(
                        book = book,
                        isExpanded = expandedBookId == book.id,
                        isInReadingList = readingListIds.contains(book.id),
                        onCardClick = {
                            expandedBookId = if (expandedBookId == book.id) null else book.id
                        },
                        onToggleReadingList = {
                            readingListIds = if (readingListIds.contains(book.id)) {
                                readingListIds - book.id
                            } else {
                                readingListIds + book.id
                            }
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookCatalogueScreenPreview() {
    MyFirstAppTheme {
        BookCatalogueScreen()
    }
}
