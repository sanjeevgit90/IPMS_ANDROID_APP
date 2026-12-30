package com.aurionpro.gsg_ipms.ui.ticket_pending_task.network

import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.retrofit.ServicesAPI
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class RetrofitInstanceTrip {
    companion object {
        const val AUTHORIZATION = "authorization"

        private val retrofit by lazy {

          //  val sharedPreferenceManager = SharedPreferenceManager.instance!!
          //  val strToken = sharedPreferenceManager.getStringValue(Constant.USERTOKEN, "").toString()

            val logging = HttpLoggingInterceptor()
            logging.setLevel(HttpLoggingInterceptor.Level.BODY)

            val client = OkHttpClient.Builder()
          
                .addInterceptor(logging)
                    .addInterceptor { chain ->
                        val request: Request = chain.request().newBuilder()
                                .addHeader("Content-Type", "application/json")
                                //.addHeader(AUTHORIZATION, strToken)
                                .build()

                        return@addInterceptor chain.proceed(request)
                    }
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .callTimeout(30, TimeUnit.SECONDS)
                .build()


            Retrofit.Builder()
                .baseUrl(ApiConstant.trip_url)
                .addConverterFactory(GsonConverterFactory.create())
                    //.addCallAdapterFactory(CoroutineCallAdapterFactory())
                .client(client)
                .build()
        }

        val api by lazy {
            retrofit.create(ServicesAPITrip::class.java)
        }
    }
}