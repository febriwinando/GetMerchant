package id.mutrans.user.utils.api.service;

import id.mutrans.user.json.CheckStatusTransaksiRequest;
import id.mutrans.user.json.CheckStatusTransaksiResponse;
import id.mutrans.user.json.DetailRequestJson;
import id.mutrans.user.json.DetailTransResponseJson;
import id.mutrans.user.json.GetNearRideCarRequestJson;
import id.mutrans.user.json.GetNearRideCarResponseJson;
import id.mutrans.user.json.ItemRequestJson;
import id.mutrans.user.json.LokasiDriverRequest;
import id.mutrans.user.json.LokasiDriverResponse;
import id.mutrans.user.json.RideCarRequestJson;
import id.mutrans.user.json.RideCarResponseJson;
import id.mutrans.user.json.SendRequestJson;
import id.mutrans.user.json.SendResponseJson;
import id.mutrans.user.json.fcm.CancelBookRequestJson;
import id.mutrans.user.json.fcm.CancelBookResponseJson;


import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * Created by Ourdevelops Team on 10/17/2019.
 */

public interface BookService {

    @POST("pelanggan/list_ride")
    Call<GetNearRideCarResponseJson> getNearRide(@Body GetNearRideCarRequestJson param);

    @POST("pelanggan/list_car")
    Call<GetNearRideCarResponseJson> getNearCar(@Body GetNearRideCarRequestJson param);

    @POST("pelanggan/request_transaksi")
    Call<RideCarResponseJson> requestTransaksi(@Body RideCarRequestJson param);

    @POST("pelanggan/inserttransaksimerchant")
    Call<RideCarResponseJson> requestTransaksiMerchant(@Body ItemRequestJson param);

    @POST("pelanggan/request_transaksi_send")
    Call<SendResponseJson> requestTransaksisend(@Body SendRequestJson param);

    @POST("pelanggan/check_status_transaksi")
    Call<CheckStatusTransaksiResponse> checkStatusTransaksi(@Body CheckStatusTransaksiRequest param);

    @POST("pelanggan/user_cancel")
    Call<CancelBookResponseJson> cancelOrder(@Body CancelBookRequestJson param);

    @POST("pelanggan/liat_lokasi_driver")
    Call<LokasiDriverResponse> liatLokasiDriver(@Body LokasiDriverRequest param);

    @POST("pelanggan/detail_transaksi")
    Call<DetailTransResponseJson> detailtrans(@Body DetailRequestJson param);


}
