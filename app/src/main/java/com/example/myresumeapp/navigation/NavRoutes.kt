package com.example.myresumeapp.navigation

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myresumeapp.components.ResumeCard
import com.example.myresumeapp.components.ResumeStyle
import com.example.myresumeapp.components.StylePicker
import com.example.myresumeapp.uiscreens.ExperienceScreen
import com.example.myresumeapp.uiscreens.PersonalScreen
import com.example.myresumeapp.uiscreens.PreviewScreen
import com.example.myresumeapp.uiscreens.QualificationScreen
import com.example.myresumeapp.viewmodel.ResumeViewModel


object Routes {
    const val  PESRONAL = "personal"
    const val QUALIFICATION = "qualification"
    const val EXPERIENCE = "experience"

    const val RESUMECARD = "resumecard"
    const val PREVIEW = "preview"

}

@Composable
fun AppNavigation(navController: NavHostController= rememberNavController()) {
    val resumeViewModel: ResumeViewModel = viewModel()
    NavHost(navController, startDestination = Routes.PESRONAL) {
        composable(Routes.PESRONAL) {
            PersonalScreen(
                uiState = resumeViewModel.uiState,
                onNext = { navController.navigate(Routes.QUALIFICATION) },
                onPhotoPicked = resumeViewModel::setPghoto,
                onFieldChanged = resumeViewModel::updatePersonal
            )
        }
        composable(Routes.QUALIFICATION) {
            QualificationScreen(
                uiState = resumeViewModel.uiState,
                onNext = { navController.navigate(Routes.EXPERIENCE) },
                onPrev = { navController.popBackStack() },
                onFieldChange = resumeViewModel::updateQualification
            )

        }
        composable(Routes.EXPERIENCE) {
            ExperienceScreen(
                uiState = resumeViewModel.uiState,
                onPrev = { navController.popBackStack() },
                onNext = { navController.navigate(Routes.RESUMECARD) },
                onFieldChange = resumeViewModel::updateExperience
            )

        }
        /*
        composable(Routes.RESUMECARD) {
            ResumeCard(
                resume = resumeViewModel.uiState.resume,   // adjust to your state shape
                onNext = { navController.navigate(Routes.PREVIEW) },
                onPrev = { navController.popBackStack() },

                modifier = Modifier.padding(16.dp)
            )
        }

         */
        composable(Routes.RESUMECARD) {
            var style by rememberSaveable { mutableStateOf(ResumeStyle.CLASSIC) }
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                StylePicker(
                    selected = style,
                    onSelect = { style = it }      // one click = design applied
                )

                Spacer(Modifier.height(12.dp))

                ResumeCard(
                    resume = resumeViewModel.uiState.resume,
                    style = style,onClick = { style = style.next() },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    OutlinedButton(onClick = { navController.popBackStack() }) { Text("Back") }
                    Button(onClick = { navController.navigate(Routes.PREVIEW) }) { Text("Next") }
                }
            }
        }

            composable(Routes.PREVIEW) {
                PreviewScreen(
                    uiState = resumeViewModel.uiState,
                    onEdit = { navController.popBackStack(Routes.PESRONAL, inclusive = false) },
                    onDelete = {
                        resumeViewModel.delete {
                            navController.popBackStack(Routes.PESRONAL, inclusive = false)
                            navController.navigate(Routes.PESRONAL)
                        }
                    },
                    navController = navController,
                    onSaveDataBase = resumeViewModel::saveToFirebase,
                    onDownloadPdf = resumeViewModel::downloadPDF
                )

            }


        }


    }
