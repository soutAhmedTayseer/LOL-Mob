package com.example.recyclerviewapp;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("cdn/16.1.1/data/en_US/champion.json")
    Call<ChampionResponse> getChampions();
}