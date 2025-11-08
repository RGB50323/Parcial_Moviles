package com.pdmcourse.spotlyfe.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.pdmcourse.spotlyfe.data.AppProvider
import com.pdmcourse.spotlyfe.data.Repository.placeRepositoryImpl
import com.pdmcourse.spotlyfe.data.database.AppDatabase
import com.pdmcourse.spotlyfe.ui.screens.AddPlaces.AddPlacesScreen
import com.pdmcourse.spotlyfe.ui.screens.AddPlaces.AddPlacesViewModel
import com.pdmcourse.spotlyfe.ui.screens.SavedPlaces.SavedPlacesScreen
import com.pdmcourse.spotlyfe.ui.screens.SavedPlaces.SavedPlacesViewModel

@Composable
fun MainNavigation(navController: NavHostController) {
  NavHost(navController = navController, startDestination = SavedPlacesScreenNavigation) {
    composable<SavedPlacesScreenNavigation> {
      SavedPlacesScreen(navController = navController)
    }
    composable<AddPlaceScreenNavigation> {
      val context = LocalContext.current
      val repository = AppProvider(context).providePlaceRepository()
      val viewModel: AddPlacesViewModel = viewModel(
        factory = AddPlacesViewModel.AddPlacesViewModelFactory(repository)
      )
      AddPlacesScreen(viewModel = viewModel, navController = navController)
    }
  }
}