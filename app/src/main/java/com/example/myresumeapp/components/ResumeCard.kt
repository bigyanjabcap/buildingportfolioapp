package com.example.myresumeapp.components
/*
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
 */



import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.myresumeapp.data.*
import com.example.myresumeapp.navigation.Routes

enum class ResumeStyle {
    CLASSIC, MODERN, MINIMAL, BOLD;

    fun next() = values()[(ordinal + 1) % values().size]
}

@Composable
fun ResumeCard(
    resume: ResumeData,
    style: ResumeStyle,
    onClick: () -> Unit,

    modifier: Modifier = Modifier
) {

    when (style) {
        ResumeStyle.CLASSIC -> ClassicCard(resume, onClick, modifier)
        ResumeStyle.MODERN -> ModernCard(resume, onClick, modifier)
        ResumeStyle.MINIMAL -> MinimalCard(resume, onClick, modifier)
        ResumeStyle.BOLD -> BoldCard(resume, onClick, modifier)
    }


}

@Composable
fun StylePicker(
    selected: ResumeStyle,
    onSelect: (ResumeStyle) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ResumeStyle.values().forEach { s ->
            FilterChip(
                selected = s == selected,
                onClick = { onSelect(s) },
                label = { Text(s.name.lowercase().replaceFirstChar { it.uppercase() }) }
            )
        }
    }
}


/* ---------- shared pieces ---------- */

@Composable
private fun ProfilePhoto(url: String, size: Int, modifier: Modifier = Modifier) {
    AsyncImage(
        model = url.ifEmpty { null },
        contentDescription = "profile photo",
        modifier = modifier.size(size.dp),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun Sections(
    resume: ResumeData,
    headingColor: Color,
    textColor: Color,
    dividerColor: Color,
    align: TextAlign = TextAlign.Start
) {
    @Composable
    fun Heading(t: String) = Text(
        t, style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold, color = headingColor, textAlign = align,
        modifier = Modifier.fillMaxWidth()
    )

    @Composable
    fun Body(t: String) = Text(
        t, color = textColor, textAlign = align, modifier = Modifier.fillMaxWidth()
    )

    val q = resume.qualificationSkills
    val e = resume.experience

    HorizontalDivider(color = dividerColor)
    Spacer(Modifier.height(12.dp))
    Heading("Qualification")
    Body("${q.degree} · ${q.institution}")
    Body("${q.startYear} - ${q.endYear}")

    if (q.skills.isNotBlank()) {
        Spacer(Modifier.height(12.dp))
        HorizontalDivider(color = dividerColor)
        Spacer(Modifier.height(12.dp))
        Heading("Skills")
        Body(q.skills)
    }

    Spacer(Modifier.height(12.dp))
    HorizontalDivider(color = dividerColor)
    Spacer(Modifier.height(12.dp))
    Heading("Experience")
    Body("${e.company} · ${e.experienceYears}")
    Body(e.role)
    Body(e.responsibilities.ifEmpty { "-" })
}

/* ---------- 1. Classic (your original) ---------- */

@Composable
private fun ClassicCard(resume: ResumeData, onClick: () -> Unit, modifier: Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ProfilePhoto(resume.personal.photoUrl, 96)
                Column(Modifier.weight(1f)) {
                    Text(resume.personal.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(resume.personal.email, style = MaterialTheme.typography.bodyMedium)
                    Text(resume.personal.phone, style = MaterialTheme.typography.bodyMedium)
                    Text(resume.personal.location, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(Modifier.height(12.dp))
            Sections(resume, Color.Black, Color.DarkGray, Color.LightGray)
        }
    }
}

/* ---------- 2. Modern: colored header band, round photo ---------- */

@Composable
private fun ModernCard(resume: ResumeData, onClick: () -> Unit, modifier: Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProfilePhoto(resume.personal.photoUrl, 80, Modifier.clip(CircleShape))
                Column(Modifier.weight(1f)) {
                    Text(resume.personal.name, style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold, color = Color.White)
                    Text(resume.personal.email, color = Color.White.copy(alpha = 0.9f))
                    Text(resume.personal.phone, color = Color.White.copy(alpha = 0.9f))
                    Text(resume.personal.location, color = Color.White.copy(alpha = 0.9f))
                }
            }
            Column(Modifier.padding(16.dp)) {
                Sections(
                    resume,
                    headingColor = MaterialTheme.colorScheme.primary,
                    textColor = Color.DarkGray,
                    dividerColor = Color.LightGray
                )
            }
        }
    }
}

/* ---------- 3. Minimal: flat, outlined, small photo ---------- */

@Composable
private fun MinimalCard(resume: ResumeData, onClick: () -> Unit, modifier: Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        elevation = CardDefaults.cardElevation(0.dp),
        border = BorderStroke(1.dp, Color.LightGray),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ProfilePhoto(resume.personal.photoUrl, 48, Modifier.clip(MaterialTheme.shapes.small))
                Column {
                    Text(resume.personal.name, style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium)
                    Text("${resume.personal.email} · ${resume.personal.phone}",
                        style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    Text(resume.personal.location,
                        style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                }
            }
            Spacer(Modifier.height(16.dp))
            Sections(resume, Color.Black, Color.Gray, Color(0xFFEEEEEE))
        }
    }
}

/* ---------- 4. Bold: dark, centered, accent color ---------- */

@Composable
private fun BoldCard(resume: ResumeData, onClick: () -> Unit, modifier: Modifier) {
    val accent = Color(0xFFFFC107)
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E2C))
    ) {
        Column(
            Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfilePhoto(
                resume.personal.photoUrl, 110,
                Modifier.clip(CircleShape).border(3.dp, accent, CircleShape)
            )
            Spacer(Modifier.height(12.dp))
            Text(resume.personal.name, style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text(resume.personal.email, color = Color.LightGray)
            Text(resume.personal.phone, color = Color.LightGray)
            Text(resume.personal.location, color = Color.LightGray)
            Spacer(Modifier.height(16.dp))
            Sections(resume, accent, Color.White, Color(0xFF3A3A4D), TextAlign.Center)
        }
    }
}

/* ---------- preview ---------- */
/*
@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2)
@Composable
fun ResumeCardPreview(){
    MaterialTheme {
        var navController: NavController
        ResumeCard(
            resume = ResumeData(
                personal = PersonalDetails("Jane Doe", "jane.doe@example.com", "+977 9800000000", "Patan, Nepal", ""),
                qualificationSkills = QualificationSkills("B.Sc. Computer Science", "Tribhuvan University", "2019", "2023", "Kotlin, Jetpack Compose, Git, REST APIs"),
                experience = Experience("Tech Solutions Pvt. Ltd.", "2 years", "Android Developer", "Built and maintained Compose UI screens.")
            ), onNext = {}, onPrev = {}, navController = navController,
            style = ResumeStyle.MODERN,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

 */