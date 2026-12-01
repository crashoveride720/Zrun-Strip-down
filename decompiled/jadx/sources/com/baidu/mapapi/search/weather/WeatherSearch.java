package com.baidu.mapapi.search.weather;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.weather.C7955c;
import com.baidu.platform.core.weather.IWeatherSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearch extends C3868b {

    /* JADX INFO: renamed from: a */
    IWeatherSearch f19651a = new C7955c();

    public static WeatherSearch newInstance() {
        BMapManager.init();
        return new WeatherSearch();
    }

    public void destroy() {
        IWeatherSearch iWeatherSearch = this.f19651a;
        if (iWeatherSearch != null) {
            iWeatherSearch.destroy();
        }
        BMapManager.destroy();
    }

    public boolean request(WeatherSearchOption weatherSearchOption) {
        IWeatherSearch iWeatherSearch = this.f19651a;
        if (iWeatherSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (weatherSearchOption != null) {
            return iWeatherSearch.searchWeather(weatherSearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option can not be null");
        return false;
    }

    public void setWeatherSearchResultListener(OnGetWeatherResultListener onGetWeatherResultListener) {
        IWeatherSearch iWeatherSearch = this.f19651a;
        if (iWeatherSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
        } else if (onGetWeatherResultListener != null) {
            iWeatherSearch.setOnGetWeatherSearchResultListener(onGetWeatherResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
