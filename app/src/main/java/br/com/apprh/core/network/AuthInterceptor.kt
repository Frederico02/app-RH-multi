package br.com.apprh.core.network

import br.com.apprh.core.security.SecureStorage
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthInterceptor @Inject constructor(
    private val secureStorage: SecureStorage
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = secureStorage.getAccessToken()
        val request = if (token != null) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .addHeader("X-App-Version", "1.0.0")
                .addHeader("X-Platform", "Android")
                .build()
        } else {
            chain.request()
        }
        return chain.proceed(request)
    }
}
