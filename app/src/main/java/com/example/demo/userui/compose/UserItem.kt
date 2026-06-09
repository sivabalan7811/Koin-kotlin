package com.example.demo.userui.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demo.repository.model.Company
import com.example.demo.repository.model.User

@Composable
fun UserItem(
    user: User,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(text = user.email)

            Text(text = user.phone)

            Text(
                text = user.company.name,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
@Composable
fun UserListScreen(
    users: List<User> = mutableListOf(),
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ){
    items(
            items = users
        ) { user ->
            UserItem(user,modifier)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun UserItemPreview() {

    val user = User(
        id = 1,
        name = "Leanne Graham",
        email = "Sincere@april.biz",
        phone = "1-770-736-8031 x56442",
        company = Company(
            name = "Romaguera-Crona"
        )
    )

    MaterialTheme {
        UserItem(user = user)
    }
}