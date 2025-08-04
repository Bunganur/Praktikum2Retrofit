package edu.project.latihanparsingapipublic.network

import edu.project.latihanparsingapipublic.model.ResponseUser
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("api/users")
    fun getListUsers(@Header("x-api-key") apiKey: String, @Query("page") page: String): Call<ResponseUser>

}