package com.yharim.pochota.core.navigation

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.yharim.pochota.core.session.SesionViewModel
import com.yharim.pochota.core.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.navigation.AuthNavigation
import com.yharim.pochota.ui.Screen.bitacora.BitacoraScreen
import com.yharim.pochota.ui.Screen.bitacora.BitacoraViewModel
import com.yharim.pochota.ui.Screen.detalleplanta.DetallePlantaScreen
import com.yharim.pochota.ui.Screen.detalleplanta.DetallePlantaViewModel
import com.yharim.pochota.ui.Screen.enciclopedia.EnciclopediaScreen
import com.yharim.pochota.ui.Screen.enciclopedia.EnciclopediaViewModel
import com.yharim.pochota.features.comunidad.ui.enredadera.EnredaderaViewModel
import com.yharim.pochota.ui.Screen.enredadera.EnredaderaScreen
import com.yharim.pochota.ui.Screen.favoritos.FavoritosScreen
import com.yharim.pochota.ui.Screen.favoritos.FavoritosViewModel
import com.yharim.pochota.ui.Screen.inicio.InicioScreen
import com.yharim.pochota.ui.Screen.inicio.InicioViewModel
import com.yharim.pochota.features.notificaciones.ui.NotificacionesRoute
import com.yharim.pochota.features.notificaciones.ui.NotificacionesViewModel
import com.yharim.pochota.ui.Screen.notifiaciones.NotificacionesScreen
import com.yharim.pochota.ui.Screen.perfil.PerfilRoute
import com.yharim.pochota.features.perfil.ui.PerfilViewModel
import com.yharim.pochota.ui.Screen.publicacion.CrearPublicacionRoute
import com.yharim.pochota.ui.Screen.publicacion.CrearPublicacionViewModel
import com.yharim.pochota.ui.Screen.publicaciones.DetallePublicacionRoute
import com.yharim.pochota.ui.Screen.publicaciones.DetallePublicacionViewModel



@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val sesionViewModel: SesionViewModel = hiltViewModel()
    val haySesion = sesionViewModel.haySesionAlArrancar.collectAsStateWithLifecycle().value

    // Mientras se lee el token del disco no se dibuja ninguna pantalla.
    if (haySesion == null) {
        Box(Modifier.fillMaxSize())
        return
    }

    val destinoInicial = if (haySesion) Rutas.INICIO else Rutas.AUTH

    val irInicio: () -> Unit = { navController.irADestinoPrincipal(Rutas.INICIO) }
    val irBitacora: () -> Unit = { navController.irADestinoPrincipal(Rutas.BITACORA) }
    val irEnciclopedia: () -> Unit = { navController.irADestinoPrincipal(Rutas.ENCICLOPEDIA) }
    val irFavoritos: () -> Unit = { navController.irADestinoPrincipal(Rutas.FAVORITOS) }
    val irComunidad: () -> Unit = { navController.irADestinoPrincipal(Rutas.COMUNIDAD) }
    val irNotificaciones: () -> Unit = {
        navController.navigate(Rutas.NOTIFICACIONES) { launchSingleTop = true }
    }
    val irPerfil: () -> Unit = {
        navController.navigate(Rutas.PERFIL) { launchSingleTop = true }
    }
    val volver: () -> Unit = { navController.popBackStack() }
    val cerrarSesion: () -> Unit = {
        sesionViewModel.cerrarSesion {
            // Borra el estado guardado de las pestañas, para que nadie vea datos del usuario anterior.
            listOf(
                Rutas.INICIO, Rutas.BITACORA, Rutas.ENCICLOPEDIA,
                Rutas.FAVORITOS, Rutas.COMUNIDAD
            ).forEach { navController.clearBackStack(it) }

            navController.navigate(Rutas.AUTH) {
                popUpTo(navController.graph.id) { inclusive = true }
            }
        }
    }

    NavHost(navController = navController, startDestination = destinoInicial) {

        composable(Rutas.AUTH) {
            AuthNavigation(
                loginViewModel = hiltViewModel(),
                registroViewModel = hiltViewModel(),
                onSesionIniciada = {
                    navController.navigate(Rutas.INICIO) {
                        popUpTo(Rutas.AUTH) { inclusive = true }
                    }
                }
            )
        }

        composable(Rutas.INICIO) {
            val viewModel: InicioViewModel = viewModel()
            InicioScreen(
                uiState = viewModel.uiState,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos,
                onComunidadClick = irComunidad,
                onPlantaClick = irEnciclopedia
            )
        }

        composable(Rutas.BITACORA) {
            val viewModel: BitacoraViewModel = viewModel()
            val context = LocalContext.current
            val photoPickerLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.PickVisualMedia()
            ) { uri ->
                if (uri != null) {
                    viewModel.seleccionarImagen(context.contentResolver, uri)
                }
            }

            BitacoraScreen(
                uiState = viewModel.uiState,
                onAnotacionChange = viewModel::actualizarAnotacion,
                onAgregarImagenesClick = {
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(
                            ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                },
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos,
                onComunidadClick = irComunidad
            )
        }

        composable(Rutas.ENCICLOPEDIA) {
            val viewModel: EnciclopediaViewModel = hiltViewModel()
            EnciclopediaScreen(
                uiState = viewModel.uiState,
                onBusquedaChange = viewModel::actualizarBusqueda,
                onCategoriaChange = viewModel::seleccionarCategoria,
                onPlantaClick = { id -> navController.navigate(Rutas.detallePlanta(id)) },
                onFavoritoClick = viewModel::alternarFavorito,
                onCargarMas = viewModel::cargarMas,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onFavoritosClick = irFavoritos,
                onComunidadClick = irComunidad
            )
        }

        composable(Rutas.FAVORITOS) {
            val viewModel: FavoritosViewModel = hiltViewModel()
            FavoritosScreen(
                uiState = viewModel.uiState,
                onPlantaClick = { id -> navController.navigate(Rutas.detallePlanta(id)) },
                onReintentarClick = viewModel::reintentar,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onComunidadClick = irComunidad
            )
        }

        composable(Rutas.COMUNIDAD) {
            val viewModel: EnredaderaViewModel = hiltViewModel()
            EnredaderaScreen(
                uiState = viewModel.uiState,
                onPublicacionClick = { id -> navController.navigate(Rutas.detallePublicacion(id)) },
                onCrearPublicacionClick = { navController.navigate(Rutas.CREAR_PUBLICACION) },
                onReintentarClick = viewModel::reintentar,
                onCargarMasClick = viewModel::cargarMas,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos
            )
        }

        composable(
            route = Rutas.DETALLE_PUBLICACION,
            arguments = listOf(navArgument(Rutas.ARG_PUBLICACION_ID) { type = NavType.IntType })
        ) { entrada ->
            val publicacionId = entrada.arguments?.getInt(Rutas.ARG_PUBLICACION_ID) ?: 0
            val viewModel: DetallePublicacionViewModel = hiltViewModel()
            LaunchedEffect(publicacionId) { viewModel.abrirPublicacion(publicacionId) }

            DetallePublicacionRoute(
                viewModel = viewModel,
                onComentarioValidado = { _, _ -> viewModel.enviarComentario() },
                onReintentarComentariosClick = viewModel::reintentarComentarios,
                onVolverClick = volver,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos
            )
        }

        composable(Rutas.CREAR_PUBLICACION) {
            val viewModel: CrearPublicacionViewModel = hiltViewModel()
            LaunchedEffect(viewModel.uiState.publicada) {
                if (viewModel.uiState.publicada) navController.popBackStack()
            }

            CrearPublicacionRoute(
                viewModel = viewModel,
                onPublicarValidado = { },
                onVolverClick = volver,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos
            )
        }

        composable(
            route = Rutas.DETALLE_PLANTA,
            arguments = listOf(navArgument(Rutas.ARG_PLANTA_ID) { type = NavType.IntType })
        ) { entrada ->
            val plantaId = entrada.arguments?.getInt(Rutas.ARG_PLANTA_ID) ?: 0
            val viewModel: DetallePlantaViewModel = hiltViewModel()
            LaunchedEffect(plantaId) { viewModel.seleccionarPlanta(plantaId) }

            DetallePlantaScreen(
                uiState = viewModel.uiState,
                destinoOrigen = DestinoPrincipal.ENCICLOPEDIA,
                onVolverClick = volver,
                onFavoritoClick = viewModel::alternarFavorito,
                onReintentarClick = viewModel::reintentar,
                onNotificacionesClick = irNotificaciones,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos,
                onComunidadClick = irComunidad
            )
        }

        composable(Rutas.NOTIFICACIONES) {
            val viewModel: NotificacionesViewModel = hiltViewModel()
            NotificacionesScreen(
                uiState = viewModel.uiState,
                destinoOrigen = DestinoPrincipal.INICIO,
                onVolverClick = volver,
                onReintentarClick = viewModel::reintentar,
                onPerfilClick = irPerfil,
                onInicioClick = irInicio,
                onBitacoraClick = irBitacora,
                onEnciclopediaClick = irEnciclopedia,
                onFavoritosClick = irFavoritos,
                onComunidadClick = irComunidad
            )
        }

        composable(Rutas.PERFIL) {
            val viewModel: PerfilViewModel = hiltViewModel()
            PerfilRoute(
                viewModel = viewModel,
                onReintentarClick = viewModel::cargarPerfil,
                onCerrarSesionClick = cerrarSesion,
                onVolverClick = volver
            )
        }
    }
}

/** Navegación entre las 5 pestañas de la barra inferior: no apila pantallas repetidas. */
private fun NavHostController.irADestinoPrincipal(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.INICIO) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
