package com.guilhermeweber.wasteless.activity.helper;

import com.guilhermeweber.wasteless.activity.model.CEP;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

/** Interface Retrofit para o webservice ViaCEP (https://viacep.com.br/). */
public interface RESTService {

    //consultar CEP no webservice do ViaCEP
    @GET("{cep}/json/")
    Call<CEP> consultarCEP(@Path("cep") String cep);
}
