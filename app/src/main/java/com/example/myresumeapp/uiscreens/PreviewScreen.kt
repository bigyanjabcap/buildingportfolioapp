package com.example.myresumeapp.uiscreens

import android.R
import android.net.Uri
import android.widget.Button
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.unit.dp
import com.example.myresumeapp.components.ResumeCard
import com.example.myresumeapp.data.Experience
import com.example.myresumeapp.data.PersonalDetails
import com.example.myresumeapp.data.QualificationSkills
import com.example.myresumeapp.data.ResumeData
import com.example.myresumeapp.data.UiState
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.myresumeapp.components.ResumeStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun  PreviewScreen(uiState: UiState, onEdit:()-> Unit, onDelete:()-> Unit, onSaveDataBase:()-> Unit,onDownloadPdf:(Uri?)-> Unit,navController: NavController) {

    //this variable lets the user to save the pdf onto the device
val createPdf = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/pdf")){ uri->
    onDownloadPdf(uri)
}

    Scaffold(topBar = {
        CenterAlignedTopAppBar(title = { Text("MyResume", color = White) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Blue)
            , navigationIcon = { TextButton(onClick = onEdit){Text("Edit", color = White)} },
            actions = {TextButton(onClick = onDelete) {
                Text("Delete", color = White)
            }
                })
    }) { paddingValues ->

        Column(
            Modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
Text("Resume Preview", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(6.dp))
            //Resume Card
            var style by rememberSaveable { mutableStateOf(ResumeStyle.MINIMAL) }
            ResumeCard(resume = uiState.resume, onClick = {}, style = style, modifier = Modifier.weight(1f))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                androidx.compose.material3.Button(onClick = onSaveDataBase, enabled = !uiState.isSaving,
                    colors = ButtonDefaults.buttonColors(Color.Blue)){
                    Text(if (uiState.isSaving) "Saving..." else "Save to database", color = Color.White)
                }
                androidx.compose.material3.Button(onClick = {createPdf.launch("Resume_${uiState.resume.personal.name.ifBlank {  "My"}}.pdf")},
                    colors = ButtonDefaults.buttonColors(Color.Blue)){
Text("Downoad PDF", color = Color.White)
                }
            }
            uiState.message?.let {
                Text(it, color = Color.Red)
            }
        }

        }
    }



private fun sampleResume() = ResumeData(
    personal = PersonalDetails(
        name = "John Doe",
        email = "john.doe@example.com",
        phone = "+977 9800000000",
        phone2 = "+977 9811111111",
        location = "Kathmandu, Nepal",
        photoUrl = ""
    ),
    qualificationSkills = QualificationSkills(
        degree = "BSc Computer Science",
        institution = "Tribhuvan University",
        startYear = "2018",
        endYear = "2022",
        skills = "Kotlin, Jetpack Compose, Android, Git"
    ),
    experience = Experience(
        company = "Tech Solutions Pvt. Ltd.",
        experienceYears = "2 years",
        role = "Android Developer",
        responsibilities = "Built and maintained Android apps using Jetpack Compose and MVVM."
    )
)
/*
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewScreenPreview() {
    MaterialTheme {
        val navController: NavController
        PreviewScreen(
            uiState = UiState(resume = sampleResume()),
            onEdit = {},
            navController = ,
            onDelete = {},
            onSaveDataBase = {},
            onDownloadPdf = {}
        )
    }
}

// Shows the "Saving..." button state and an error message
@Preview(showBackground = true, showSystemUi = true, name = "Saving + message")
@Composable
fun PreviewScreenSavingPreview() {
    MaterialTheme {
        PreviewScreen(
            uiState = UiState(
                resume = sampleResume(),
                isSaving = true,
                message = "Failed to save resume"
            ),
            onEdit = {},
            onDelete = {},
            onSaveDataBase = {},
            onDownloadPdf = {}
        )
    }
}

 */
////dsvsdv