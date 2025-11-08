package com.pdmcourse.spotlyfe.ui.screens.AddPlaces

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.google.android.gms.maps.model.LatLng
import com.pdmcourse.spotlyfe.data.Repository.placeRepository
import com.pdmcourse.spotlyfe.data.Repository.placeRepositoryImpl
import com.pdmcourse.spotlyfe.ui.components.SelectionLocationMap

@Composable
fun AddPlacesScreen(viewModel: AddPlacesViewModel, navController: NavHostController) {
    var name by remember { mutableStateOf("") }
    var remark by remember { mutableStateOf("") }
    var selectedLocation by remember { mutableStateOf<LatLng?>(null) }
    var nameError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                nameError = false
            },
            label = { Text("Nombre del lugar") },
            isError = nameError
        )
        if (nameError) {
            Text(
                text = "El nombre es obligatorio",
                color = Color.Red,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = remark,
            onValueChange = { remark = it },
            label = { Text("Descripción del lugar") },
        )


        Spacer(modifier = Modifier.height(16.dp))

        SelectionLocationMap(
            initialPosition = selectedLocation ?: LatLng(13.679024407659101, -89.23578718993471),
            onLocationChange = { selectedLocation = it }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (name.isBlank()) {
                    nameError = true
                } else if (selectedLocation != null) {
                    viewModel.addPlace(
                        name,
                        remark,
                        selectedLocation!!.latitude,
                        selectedLocation!!.longitude
                    )
                    name = ""
                    remark = ""
                    selectedLocation = null
                    navController.popBackStack()
                }
            },
            modifier = Modifier.padding(40.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray, contentColor = Color.White),
            shape = RoundedCornerShape(8.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 5.dp)
        ) {
            Text(text = "Agregar lugar")
        }
    }
}
