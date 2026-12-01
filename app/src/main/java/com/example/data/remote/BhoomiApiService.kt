package com.example.data.remote

import com.example.data.remote.dto.AuthResponse
import com.example.data.remote.dto.BharatVistaarQueryRequest
import com.example.data.remote.dto.BlueprintResponse
import com.example.data.remote.dto.CropsResponse
import com.example.data.remote.dto.DiagnoseSymptomsRequest
import com.example.data.remote.dto.GenerateBlueprintRequest
import com.example.data.remote.dto.HealthResponse
import com.example.data.remote.dto.LoginRequest
import com.example.data.remote.dto.MarketAnalysisResponse
import com.example.data.remote.dto.NotificationsResponse
import com.example.data.remote.dto.NutrientScheduleResponse
import com.example.data.remote.dto.PathologyCatalogResponse
import com.example.data.remote.dto.PathologyDiagnosisResponse
import com.example.data.remote.dto.PlotsResponse
import com.example.data.remote.dto.RegisterRequest
import com.example.data.remote.dto.SuitabilityRequest
import com.example.data.remote.dto.SuitabilityResponse
import com.example.data.remote.dto.UpdateTaskStatusRequest
import com.example.data.remote.dto.UpdateTaskStatusResponse
import com.example.data.remote.dto.VarietiesResponse
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface BhoomiApiService {

    @GET("api/health")
    suspend fun checkHealth(): Response<HealthResponse>

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @GET("api/farms/plots")
    suspend fun getPlots(): Response<PlotsResponse>

    @POST("api/farms/plots")
    suspend fun createPlot(@Body request: Map<String, String>): Response<ResponseBody>

    @PUT("api/farms/plots/{plotId}")
    suspend fun updatePlot(
        @Path("plotId") plotId: String,
        @Body request: Map<String, String>
    ): Response<ResponseBody>

    @DELETE("api/farms/plots/{plotId}")
    suspend fun deletePlot(@Path("plotId") plotId: String): Response<ResponseBody>

    @GET("api/crops")
    suspend fun getCrops(): Response<CropsResponse>

    @GET("api/crops/varieties")
    suspend fun getVarieties(@Query("cropId") cropId: String? = null): Response<VarietiesResponse>

    @GET("api/market/analysis")
    suspend fun getMarketAnalysis(
        @Query("cropId") cropId: String? = null,
        @Query("seasonalCycle") seasonalCycle: String? = null
    ): Response<MarketAnalysisResponse>

    @POST("api/suitability/evaluate")
    suspend fun evaluateSuitability(@Body request: SuitabilityRequest): Response<SuitabilityResponse>

    @POST("api/cultivation/blueprint")
    suspend fun generateBlueprint(@Body request: GenerateBlueprintRequest): Response<BlueprintResponse>

    @GET("api/cultivation/blueprint/{plotId}")
    suspend fun getBlueprint(@Path("plotId") plotId: String): Response<BlueprintResponse>

    @PATCH("api/cultivation/tasks/status")
    suspend fun updateTaskStatus(@Body request: UpdateTaskStatusRequest): Response<UpdateTaskStatusResponse>

    @GET("api/nutrients/schedule")
    suspend fun getNutrientSchedule(
        @Query("varietyId") varietyId: String,
        @Query("type") type: String? = null
    ): Response<NutrientScheduleResponse>

    @GET("api/pathology/catalog")
    suspend fun getPathologyCatalog(@Query("cropId") cropId: String? = null): Response<PathologyCatalogResponse>

    @POST("api/pathology/diagnose")
    suspend fun diagnoseSymptoms(@Body request: DiagnoseSymptomsRequest): Response<PathologyDiagnosisResponse>

    @GET("api/notifications")
    suspend fun getNotifications(): Response<NotificationsResponse>

    @GET("api/bharat-vistaar/status")
    suspend fun getBharatVistaarStatus(): Response<ResponseBody>

    @POST("api/bharat-vistaar/query-draft")
    suspend fun submitBharatVistaarQuery(@Body request: BharatVistaarQueryRequest): Response<ResponseBody>
}

