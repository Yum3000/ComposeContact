package com.example.composecontact

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactDetails(contactEx1())
        }
    }

    @Composable
    private fun contactEx1(): Contact {
        return Contact(
            name = stringResource(R.string.name_ex1),
            surname = stringResource(R.string.surname_ex1),
            familyName = stringResource(R.string.family_name_ex1),
            phone = stringResource(R.string.phone_ex1),
            address = stringResource(R.string.address_ex1),
            isFavourite = true,
            email = stringResource(R.string.email_ex1),
            imageRes = null
        )
    }

    @Composable
    private fun contactEx2(): Contact {
        return Contact(
            name = stringResource(R.string.name_ex2),
            surname = null,
            familyName = stringResource(R.string.family_name_ex2),
            phone = stringResource(R.string.phone_ex2),
            address = stringResource(R.string.address_ex2),
            isFavourite = false,
            email = null,
            imageRes = R.drawable.contact_icon
        )
    }

    @Preview(name = "Example1", showSystemUi = true)
    @Composable
    fun ContactEx1Preview() {
        ContactDetails(contactEx1())
    }

    @Preview(name = "Example2", showSystemUi = true)
    @Composable
    fun ContactEx2Preview() {
        ContactDetails(contactEx2())
    }

}