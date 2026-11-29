package com.example.myresumeapp.components

import android.R
import android.widget.Space
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myresumeapp.data.Experience
import com.example.myresumeapp.data.PersonalDetails
import com.example.myresumeapp.data.QualificationSkills
import com.example.myresumeapp.data.ResumeData
import com.example.myresumeapp.uiscreens.PersonalScreen


@Composable
fun  ResumeCard(resume: ResumeData,onNext:()->Unit,onPrev:()->Unit,modifier: Modifier = Modifier){
    Card(modifier = modifier, shape = MaterialTheme.shapes.large, elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)) {

        Column(Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)){
                AsyncImage(model = resume.personal.photoUrl.ifEmpty { null },
                    contentDescription = "profile photo", modifier = Modifier.size(96.dp), contentScale = ContentScale.Crop
                )
                Column(Modifier.weight(1f)) {
                    Text(resume.personal.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(resume.personal.email,style = MaterialTheme.typography.bodyMedium)
                    Text(resume.personal.phone,style = MaterialTheme.typography.bodyMedium)
                    Text(resume.personal.location,style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
            Text(text = "Qualification", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(text = "${resume.qualificationSkills.degree} . ${resume.qualificationSkills.institution}")
            Text("${resume.qualificationSkills.startYear} - ${resume.qualificationSkills.endYear}")
            if (resume.qualificationSkills.skills.isNotBlank()){
                Spacer(Modifier.height(12.dp))
                HorizontalDivider()
                Spacer(Modifier.height(12.dp))
                Text(text = "Skills", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(text = resume.qualificationSkills.skills)
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
            Spacer(Modifier.height(12.dp))
            Text(text = "Experience", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(text = "${resume.experience.company} . ${resume.experience.experienceYears}")
            Text(resume.experience.role)
            Text(resume.experience.responsibilities.ifEmpty { "-" })

        }

    }
}



@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2)
@Composable
fun ResumeCardPreview() {
    MaterialTheme {
        ResumeCard(
            resume = ResumeData(
                personal = PersonalDetails(
                    name = "Jane Doe",
                    email = "jane.doe@example.com",
                    phone = "+977 9800000000",
                    location = "Patan, Nepal",
                    photoUrl = "" // empty -> AsyncImage gets null model
                ),
                qualificationSkills = QualificationSkills(
                    degree = "B.Sc. Computer Science",
                    institution = "Tribhuvan University",
                    startYear = "2019",
                    endYear = "2023",
                    skills = "Kotlin, Jetpack Compose, Git, REST APIs"
                ),

                experience = Experience(
                    company = "Tech Solutions Pvt. Ltd.",
                    experienceYears = "2 years",
                    role = "Android Developer",
                    responsibilities = "Built and maintained Compose UI screens, integrated REST APIs."
                )
            ), onNext = {}, onPrev = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
