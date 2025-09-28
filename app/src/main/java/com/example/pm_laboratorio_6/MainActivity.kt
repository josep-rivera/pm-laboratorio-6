package com.example.pm_laboratorio_6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// 🚀 Punto de entrada de la aplicación
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // 📌 Aquí empieza todo: lanzamos el sistema de navegación
            AppNavigation()
        }
    }
}

/*
🔹 AppNavigation:
- Crea y recuerda un NavController → el "cerebro" de la navegación.
- Define las rutas (pantallas) disponibles en la app.
- startDestination = "home" → la pantalla inicial al abrir la app.
*/
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Pantalla principal → usa Scaffold con TopBar, BottomBar, FAB
        composable("home") { CustomScaffold(navController) }

        // Pantalla de perfil de usuario
        composable("profile") { UserProfileScreen() }

        // Pantalla Favoritos (contiene cursos favoritos)
        composable("favorites") { FavoritesScreen() }

        // Pantalla Notificaciones
        composable("notifications") { NotificacionsScreen() }

        // Pantalla Configuración
        composable("settings") { SettingsScreen() }
    }
}

/*
📌 CustomScaffold → Es la "plantilla" base de la pantalla principal.
- TopBar (barra superior)
- BottomBar (barra inferior)
- FloatingActionButton (botón flotante)
Además maneja un estado interno `contador` que se incrementa al apretar el FAB.
*/
@Composable
fun CustomScaffold(navController: NavController) {
    // 🔹 Estado del contador que se recuerda mientras la app esté viva
    var contador by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = { CustomTopBar(navController) }, // ← Aquí mandamos el navController
        bottomBar = { CustomBottomBar(navController) }, // ← Lo mismo para navegación inferior
        floatingActionButton = { CustomFAB { contador++ } } // ← Cada click aumenta contador
    ) { innerPadding ->
        // innerPadding = espacio calculado por Scaffold para TopBar/BottomBar/FAB
        CustomContent(innerPadding, contador) // ← Mostramos el contador en pantalla
    }
}

/*
📌 CustomTopBar:
- Barra superior con ícono de menú (izquierda), título (centro) y acciones (derecha).
- Usa navController para navegar a la pantalla de perfil al apretar el ícono de usuario.
*/
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavController) {
    CenterAlignedTopAppBar(
        navigationIcon = {
            IconButton(onClick = { /* TODO: menú lateral */ }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = "Menú")
            }
        },
        title = { Text(text = "Tecsup") },
        actions = {
            IconButton(onClick = { /* TODO: acción buscar */ }) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = "Buscar")
            }
            // 🔹 Botón para ir al perfil
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = "Perfil")
            }
        }
    )
}

/*
📌 CustomContent:
- Muestra el contenido principal de la pantalla "home".
- Incluye un mensaje de bienvenida y cuántas veces se apretó el FAB.
*/
@Composable
fun CustomContent(innerPadding: PaddingValues, contador: Int) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),     // Respeta márgenes del Scaffold
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Esta es la página principal",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Bienvenido 👋",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(20.dp))
            // 🔹 Aquí mostramos el estado del contador
            Text(
                text = "Has apretado el botón $contador veces",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

/*
📌 CustomFAB:
- Botón flotante que recibe una acción por parámetro (onClick).
*/
@Composable
fun CustomFAB(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar")
    }
}

/*
📌 CustomBottomBar:
- Barra de navegación inferior.
- Cada NavigationBarItem usa navController para navegar a diferentes pantallas.
- Se marca dinámicamente cuál está seleccionado según la ruta actual.
*/
@Composable
fun CustomBottomBar(navController: NavController) {
    val currentRoute = navController.currentBackStackEntry?.destination?.route

    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Rounded.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )
        NavigationBarItem(
            selected = currentRoute == "favorites",
            onClick = { navController.navigate("favorites") },
            icon = { Icon(Icons.Rounded.Favorite, contentDescription = "Favoritos") },
            label = { Text("Favoritos") }
        )
        NavigationBarItem(
            selected = currentRoute == "notifications",
            onClick = { navController.navigate("notifications") },
            icon = { Icon(Icons.Rounded.Notifications, contentDescription = "Notificaciones") },
            label = { Text("Notificaciones") }
        )
        NavigationBarItem(
            selected = currentRoute == "settings",
            onClick = { navController.navigate("settings") },
            icon = { Icon(Icons.Rounded.Settings, contentDescription = "Configuración") },
            label = { Text("Configuración") }
        )
    }
}

/*
📌 Pantalla de Perfil de Usuario
*/
@Composable
fun UserProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Rounded.AccountCircle,
            contentDescription = "Foto de perfil",
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Usuario: Josep Rivera",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Gmail: josep.rivera.m@tecsup.edu.pe",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Curso: Programación en Móviles",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/*
📌 Pantalla de Favoritos
- Muestra cursos en tarjetas con un placeholder de color como imagen.
*/
@Composable
fun FavoritesScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Cursos Favoritos",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(12.dp))

        // 🔹 Cada curso en su propia tarjeta
        CourseCard("Programación en móviles", Color(0xFF90CAF9))
        Spacer(modifier = Modifier.height(12.dp))
        CourseCard("Desarrollo de aplicaciones web", Color(0xFFA5D6A7))
        Spacer(modifier = Modifier.height(12.dp))
        CourseCard("Desarrollo de aplicaciones empresariales", Color(0xFFFFCC80))
    }
}

@Composable
fun CourseCard(courseName: String, imageColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 🔹 Cuadrado para la imagen del curso (placeholder)
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(imageColor, RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = courseName,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

/*
📌 Pantalla de Notificaciones
*/
@Composable
fun NotificacionsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Rounded.Notifications,
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.primary,
            contentDescription = "Icono de notificaciones"
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            "Aquí encontrarás todas tus notificaciones",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
        )
    }
}

/*
📌 Pantalla de Configuración
- Ejemplo con botones redondeados.
*/
@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Configuración",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Button(
            onClick = { /* TODO: Cambiar tema */ },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text("Cambiar tema")
        }
        OutlinedButton(
            onClick = { /* TODO: Notificaciones */ },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text("Notificaciones")
        }
        Button(
            onClick = { /* TODO: Cerrar sesión */ },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text("Cerrar sesión")
        }
    }
}

/*
📌 Preview para ver la navegación en Android Studio
*/
@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    AppNavigation()
}
