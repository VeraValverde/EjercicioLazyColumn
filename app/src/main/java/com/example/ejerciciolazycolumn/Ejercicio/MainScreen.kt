package com.example.ejerciciolazycolumn.Ejercicio

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejerciciolazycolumn.R
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale



fun getPlaylists(): List<Playlist> {
    return listOf(

        Playlist(
            "Reggaetón",
            "Lo más escuchado ahora",
            listOf(
                Musica("Titi Me Preguntó", "Bad Bunny", R.drawable.reggaeton1),
                Musica("Sauce Boyz 2", "Eladio Carrion", R.drawable.reggaeton2),
                Musica("Gasolina", "Daddy Yankee", R.drawable.reggaeton3)
            )
        ),

        Playlist(
            "Pop",
            "Éxitos internacionales",
            listOf(
                Musica("Trhiller", "Michael Jackson", R.drawable.pop1),
                Musica("Bad", "Michael Jackson", R.drawable.pop2),
                Musica("24K magic", "Bruno Mars", R.drawable.pop3)
            )
        ),

        Playlist(
            "Trap",
            "Trap actual",
            listOf(
                Musica("Goosebumps", "Travis Scott", R.drawable.trap1),
                Musica("SICKO MODE", "Travis Scott", R.drawable.trap2),
                Musica("HIGHEST IN THE ROOM", "Travis Scott", R.drawable.trap3)
            )
        )
    )
}

@Composable
fun MainScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 25.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(getPlaylists()) { playlist ->
            PlaylistItem(playlist)
        }
    }
}

@Composable
fun PlaylistItem(playlist: Playlist) {

    val context = LocalContext.current

    Column(modifier = Modifier.padding(8.dp)) {

        Text(
            text = playlist.nombre,
            fontSize = 20.sp
        )

        Text(
            text = playlist.descripcion,
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow {
            items(playlist.canciones) { song ->
                SongItem(song) {
                    Toast.makeText(
                        context,
                        "${song.titulo} - ${song.artista}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}

@Composable
fun SongItem(musica: Musica, onClick: (Musica) -> Unit) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .width(160.dp)
            .clickable { onClick(musica) }
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = musica.imagen),
                contentDescription = musica.titulo,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = musica.titulo, fontSize = 14.sp)
            Text(text = musica.artista, fontSize = 12.sp)
        }
    }
}
