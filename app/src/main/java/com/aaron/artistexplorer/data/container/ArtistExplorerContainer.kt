package com.aaron.artistexplorer.data.container

import com.aaron.artistexplorer.data.repository.ArtistExplorerRepository
import com.aaron.artistexplorer.data.service.ArtistExplorerService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ArtistExplorerContainer {

    companion object {
        val BASE_URL = "https://api.openweathermap.org/data/2.5/"
    }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(BASE_URL)
        .build()

    private val retrofitService: ArtistExplorerService by lazy {
        retrofit.create(ArtistExplorerService::class.java)
    }

    val artistExplorerServerRepository: ArtistExplorerRepository by lazy {
        ArtistExplorerRepository(retrofitService)
    }

}