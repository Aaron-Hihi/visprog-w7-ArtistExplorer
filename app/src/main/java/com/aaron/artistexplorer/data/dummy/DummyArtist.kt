package com.aaron.artistexplorer.data.dummy

import com.aaron.artistexplorer.model.Album
import com.aaron.artistexplorer.model.Artist
import com.aaron.artistexplorer.model.Track

object DummyData {

    val johnMayer = Artist(
        artistName = "John Mayer",
        primaryGenre = "Pop Rock",
        artistThumbUrl = "https://www.theaudiodb.com/images/media/artist/thumb/john_mayer.jpg",
        albums = listOf(
            Album(
                albumTitle = "Continuum",
                albumCoverUrl = "https://www.theaudiodb.com/images/media/album/thumb/continuum.jpg",
                yearReleased = 2006,
                category = "Studio Album",
                description = "Continuum adalah album studio ketiga John Mayer yang dirilis pada tahun 2006. Album ini memenangkan Grammy Awards dan berisi lagu-lagu hits seperti 'Gravity' dan 'Slow Dancing in a Burning Room'.",
                tracks = listOf(
                    Track(1, "Waiting on the World to Change", "3:51"),
                    Track(2, "I Don't Trust Myself (With Loving You)", "4:52"),
                    Track(3, "Belief", "4:02"),
                    Track(4, "Gravity", "4:06"),
                    Track(5, "The Heart of Life", "3:18"),
                    Track(6, "Vultures", "4:10"),
                    Track(7, "Stop This Train", "5:25"),
                    Track(8, "Slow Dancing in a Burning Room", "4:02"),
                    Track(9, "Bold as Love", "4:18"),
                    Track(10, "Dreaming with a Broken Heart", "4:04"),
                    Track(11, "In Repair", "6:09"),
                    Track(12, "I'm Gonna Find Another You", "2:43")
                )
            ),
            Album(
                albumTitle = "Room for Squares",
                albumCoverUrl = "https://www.theaudiodb.com/images/media/album/thumb/room_for_squares.jpg",
                yearReleased = 2001,
                category = "Studio Album",
                description = "Album debut John Mayer yang membawa namanya ke dunia musik, berisi lagu-lagu populer seperti 'No Such Thing' dan 'Your Body Is a Wonderland'.",
                tracks = listOf(
                    Track(1, "No Such Thing", "3:51"),
                    Track(2, "Why Georgia", "4:29"),
                    Track(3, "My Stupid Mouth", "3:44"),
                    Track(4, "Your Body Is a Wonderland", "4:09"),
                    Track(5, "Neon", "4:22"),
                    Track(6, "City Love", "4:00"),
                    Track(7, "83", "4:50"),
                    Track(8, "3x5", "4:50"),
                    Track(9, "Love Song for No One", "3:22"),
                    Track(10, "Back to You", "4:03"),
                    Track(11, "Great Indoors", "3:36"),
                    Track(12, "Not Myself", "3:40"),
                    Track(13, "St. Patrick’s Day", "5:20")
                )
            ),
            Album(
                albumTitle = "Battle Studies",
                albumCoverUrl = "https://www.theaudiodb.com/images/media/album/thumb/battle_studies.jpg",
                yearReleased = 2009,
                category = "Studio Album",
                description = "Battle Studies menampilkan nuansa cinta, kehilangan, dan introspeksi diri. Lagu-lagu seperti 'Heartbreak Warfare' dan 'Half of My Heart' menjadi sorotan.",
                tracks = listOf(
                    Track(1, "Heartbreak Warfare", "4:29"),
                    Track(2, "All We Ever Do Is Say Goodbye", "4:35"),
                    Track(3, "Half of My Heart", "4:10"),
                    Track(4, "Who Says", "2:56"),
                    Track(5, "Perfectly Lonely", "4:29"),
                    Track(6, "Assassin", "5:14"),
                    Track(7, "Crossroads", "2:30"),
                    Track(8, "War of My Life", "4:15"),
                    Track(9, "Edge of Desire", "5:32"),
                    Track(10, "Do You Know Me", "2:30"),
                    Track(11, "Friends, Lovers or Nothing", "5:59")
                )
            )
        )
    )
}
