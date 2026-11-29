package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class EnciclopediaViewModel : ViewModel() {
    var uiState by mutableStateOf(EnciclopediaUiState())
        private set

    fun actualizarBusqueda(texto: String) {
        if (texto == uiState.busqueda) return
        uiState = uiState.copy(busqueda = texto, paginaActual = 1)
        // TODO(API): consultar el catálogo con buscar y conservar el filtro categoria.
        // Cancelar solicitudes anteriores para que una respuesta vieja no reemplace
        // resultados de una búsqueda más reciente. No se realizan solicitudes todavía.
    }

    fun seleccionarCategoria(categoriaId: Int?) {
        if (categoriaId == uiState.categoriaSeleccionadaId) return
        uiState = uiState.copy(categoriaSeleccionadaId = categoriaId, paginaActual = 1)
        // TODO(API): null significa todas las categorías; omitir el query param categoria.
        // Consultar la primera página conservando buscar.
    }

    // TODO(API): recibir el Repository por constructor cuando se implemente la capa de datos.
    // HU-04 / HU-05, contrato §3.1:
    // GET /api/v1/plantas con buscar, categoria, page y limit (10 por defecto, máximo 50).
    // Mapear data y pagination.page/limit/total al estado. No iniciar con datos ficticios.
    //
    // TODO(API): cargar GET /api/v1/categorias (§3.6) y publicar sus IDs y nombres.
    // Las etiquetas de las tarjetas vienen de cada planta; el selector usa el catálogo
    // completo de categorías, no solo las que aparecen en la página de plantas actual.
    //
    // TODO(API): añadir paginación al cargar más resultados. Reiniciar la lista al cambiar
    // búsqueda/categoría, y acumular páginas siguientes sin repetir IDs.
    // Publicar estaCargando y mensajeError a partir de la operación real.
    // Manejar 401 con el flujo de sesión; no guardar el JWT dentro de este UiState.
    //
    // TODO(API): HU-06, contrato §4.1–4.3. Obtener favoritos con
    // GET /api/v1/usuarios/:id/favoritos usando la identidad de la sesión.
    // El corazón solicitará POST /api/v1/favoritos { planta_id } o
    // DELETE /api/v1/favoritos/:planta_id. Actualizar esFavorita al confirmar
    // el resultado, impedir envíos duplicados y conservar el estado ante errores.
    // No se simulan altas/bajas de favoritos en este ViewModel.
    //
    // El clic en la tarjeta comunica planta.id a navegación.
    // TODO(API): pasar ese ID a DetallePlantaViewModel.seleccionarPlanta.
    // DetallePlantaScreen se comparte con Favoritos; la ficha usa /plantas/:id (§3.2).
}
