
package com.example.myfirstapp

import androidx.compose.material3.Button
import androidx.compose.material3.Slider
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Alignment
import androidx.compose.material3.RadioButton
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme

@Composable
fun StudentRegistrationScreen(
    modifier: Modifier = Modifier
) {

    // State variables for text fields
    var fullName by remember { mutableStateOf("") }
    var rollNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var selectedProgramme by remember { mutableStateOf("Select programme") }

    var expanded by remember { mutableStateOf(false) }

    var selectedStudyMode by remember { mutableStateOf("") }

    var mobileDevelopment by remember { mutableStateOf(false) }
    var webDevelopment by remember { mutableStateOf(false) }
    var softwareTesting by remember { mutableStateOf(false) }
    var receiveUpdates by remember { mutableStateOf(false) }
    var studyHours by remember { mutableStateOf(0f) }
    // Validation State Variables
    var isSubmitted by remember { mutableStateOf(false) }

    var showSuccess by remember { mutableStateOf(false) }

    var nameError by remember { mutableStateOf(false) }
    var rollNumberError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var programmeError by remember { mutableStateOf(false) }
    var studyModeError by remember { mutableStateOf(false) }


    // Register Button Validation Logic
    fun validateForm() {

        isSubmitted = true

        nameError = fullName.isBlank()
        rollNumberError = rollNumber.isBlank()
        emailError = email.isBlank()

        programmeError = selectedProgramme == "Select programme"
        studyModeError = selectedStudyMode.isBlank()

        showSuccess = !nameError &&
                !rollNumberError &&
                !emailError &&
                !programmeError &&
                !studyModeError
    }
    // Hide success message when form changes
    fun clearSuccessMessage() {
        showSuccess = false
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Student Registration Form",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Please enter your details below."
            )

            // Full Name Field
            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    clearSuccessMessage()
                },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            if (isSubmitted && nameError) {
                Text(
                    text = "Please enter your full name",
                    color = MaterialTheme.colorScheme.error
                )
            }

            // Roll Number Field
            OutlinedTextField(
                value = rollNumber,
                onValueChange = {
                    rollNumber = it
                    clearSuccessMessage()
                },
                label = { Text("Roll Number") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            if (isSubmitted && rollNumberError) {
                Text(
                    text = "Please enter your roll number",
                    color = MaterialTheme.colorScheme.error
                )
            }

            
            // Email Field
            OutlinedTextField(

                value = email,
                onValueChange = {
                    email = it
                    clearSuccessMessage()
                },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                )
            )
            if (isSubmitted && emailError) {
                Text(
                    text = "Please enter your email",
                    color = MaterialTheme.colorScheme.error
                )
            }


            // Programme Dropdown
            Text(
                text = "Programme",
                fontWeight = FontWeight.Medium
            )

            Column {
                OutlinedButton(
                    onClick = { expanded = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = selectedProgramme,
                        modifier = Modifier.weight(1f)
                    )

                    Text("▼")
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Software Engineering Technology") },
                        onClick = {
                            selectedProgramme = "Software Engineering Technology"
                            expanded = false
                            clearSuccessMessage()
                        }
                    )

                    DropdownMenuItem(
                        text = { Text("Computer Science") },
                        onClick = {
                            selectedProgramme = "Computer Science"
                            expanded = false
                            clearSuccessMessage()
                        }
                    )

                    DropdownMenuItem(
                        text = { Text("Information Technology") },
                        onClick = {
                            selectedProgramme = "Information Technology"
                            expanded = false
                            clearSuccessMessage()
                        }
                    )
                }
            }
            if (isSubmitted && programmeError) {
                Text(
                    text = "Please select a programme",
                    color = MaterialTheme.colorScheme.error
                )
            }


            // Study Mode Section
            Text(
                text = "Study Mode",
                fontWeight = FontWeight.Medium
            )

// On Campus Option
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        selectedStudyMode = "On campus"
                        clearSuccessMessage()
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedStudyMode == "On campus",
                    onClick = {
                        selectedStudyMode = "On campus"
                        clearSuccessMessage()
                    }
                )

                Text(text = "On campus")
            }

// Online Option
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        selectedStudyMode = "Online"
                        clearSuccessMessage()
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedStudyMode == "Online",
                    onClick = {
                        selectedStudyMode = "Online"
                        clearSuccessMessage()
                    }
                )

                Text(text = "Online")
            }
            if (isSubmitted && studyModeError) {
                Text(
                    text = "Please select a study mode",
                    color = MaterialTheme.colorScheme.error
                )
            }
            

            // Interests Section
            Text(
                text = "Interests",
                fontWeight = FontWeight.Medium
            )

// Mobile Development
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        mobileDevelopment = !mobileDevelopment
                        clearSuccessMessage()
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = mobileDevelopment,
                    onCheckedChange = {
                        mobileDevelopment = it
                        clearSuccessMessage()
                    }
                )

                Text(text = "Mobile Development")
            }

// Web Development
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        webDevelopment = !webDevelopment
                        clearSuccessMessage()
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = webDevelopment,
                    onCheckedChange = {
                        webDevelopment = it
                        clearSuccessMessage()
                    }
                )

                Text(text = "Web Development")
            }

// Software Testing
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        softwareTesting = !softwareTesting
                        clearSuccessMessage()
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = softwareTesting,
                    onCheckedChange = {
                        softwareTesting = it
                        clearSuccessMessage()
                    }
                )

                Text(text = "Software Testing")
            }

            // Course Updates Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Receive course updates",
                    fontWeight = FontWeight.Medium
                )

                Switch(
                    checked = receiveUpdates,
                    onCheckedChange = {
                        receiveUpdates = it
                        clearSuccessMessage()
                    }
                )
            }

            // Weekly Study Hours Section
            Text(
                text = "Weekly Study Hours",
                fontWeight = FontWeight.Medium
            )

            Text(
                text = "Selected hours: ${studyHours.toInt()}"
            )

            Slider(
                value = studyHours,
                onValueChange = {
                    studyHours = it
                    clearSuccessMessage()
                },
                valueRange = 0f..20f,
                steps = 19
            )


            // Register Button
            Button(
                onClick = {
                    validateForm()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Register")
            }
            // Reset Button
            OutlinedButton(
                onClick = {

                    // Reset text fields
                    fullName = ""
                    rollNumber = ""
                    email = ""

                    // Reset programme
                    selectedProgramme = "Select programme"
                    expanded = false

                    // Reset study mode
                    selectedStudyMode = ""

                    // Reset interests
                    mobileDevelopment = false
                    webDevelopment = false
                    softwareTesting = false

                    // Reset course updates
                    receiveUpdates = false

                    // Reset study hours
                    studyHours = 0f

                    // Hide validation and success messages
                    isSubmitted = false
                    showSuccess = false

                    nameError = false
                    rollNumberError = false
                    emailError = false
                    programmeError = false
                    studyModeError = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reset")
            }

            // Success Message
            if (showSuccess) {
                Text(
                    text = "Registration form completed successfully.",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentRegistrationScreenPreview() {
    MyFirstAppTheme {
        StudentRegistrationScreen()
    }
}
