package com.trdo.retrofit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import com.trdo.retrofit.Category;

public interface ApiService {
    @GET("categories.php")
    Call<List<Category>> getCategoryAll();
}
