package com.example.composecontact

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun ContactDetails(contact: Contact) {
    Column(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.25F),
            horizontalAlignment = Alignment.CenterHorizontally,

        ) {
            Box(
                modifier = Modifier
                    .weight(0.5F),
                contentAlignment = Alignment.Center
            ) {
                GetIconOrInitials(contact)
            }

            Column(
                modifier = Modifier
                    .weight(0.5F),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "${contact.name} ${contact.surname.orEmpty()}",
                    style = MaterialTheme.typography.h6
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = contact.familyName,
                        style = MaterialTheme.typography.h5
                    )

                    if (contact.isFavourite) Image(
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .align(Alignment.CenterVertically),

                        painter = painterResource(android.R.drawable.star_big_on),
                        contentDescription = null
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(0.75F)
                .padding(top = 10.dp)
        ) {
            InfoRow(stringResource(R.string.phone), contact.phone)
            InfoRow(stringResource(R.string.address), contact.address)
            InfoRow(stringResource(R.string.email), contact.email)
        }
    }
}

@Composable
fun GetIconOrInitials(contact: Contact) {
    if (contact.imageRes != null) {
        Image(
            painter = painterResource(contact.imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp),
            contentScale = ContentScale.Fit
        )
    } else {
        Box(
            modifier = Modifier
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center){

            Icon(
                modifier = Modifier
                    .fillMaxSize(),
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                tint = Color.LightGray

            )
            Text("${contact.name.take(1)}${contact.familyName.take(1)}")
        }
    }
}

@Composable
fun InfoRow(title: String, info: String?) {
    if (info != null) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp, top = 16.dp, start = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$title:",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.5F)
                    .align(Alignment.CenterVertically),
                textAlign = TextAlign.End,
                fontStyle = FontStyle.Italic,
                style = MaterialTheme.typography.body1
            )

            Text(
                text = info,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.5F)
                    .padding(start = 10.dp),
                style = MaterialTheme.typography.body2
            )
        }
    }
}