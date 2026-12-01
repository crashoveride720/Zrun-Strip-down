package com.baidu.mapapi.search.weather;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherSearchOption {

    /* JADX INFO: renamed from: b */
    private String f19681b;

    /* JADX INFO: renamed from: c */
    private LatLng f19682c;

    /* JADX INFO: renamed from: a */
    private WeatherServerType f19680a = WeatherServerType.WEATHER_SERVER_TYPE_DEFAULT;

    /* JADX INFO: renamed from: d */
    private WeatherDataType f19683d = WeatherDataType.WEATHER_DATA_TYPE_REAL_TIME;

    /* JADX INFO: renamed from: e */
    private LanguageType f19684e = LanguageType.LanguageTypeChinese;

    public WeatherSearchOption districtID(String str) {
        this.f19681b = str;
        return this;
    }

    public WeatherDataType getDataType() {
        return this.f19683d;
    }

    public String getDistrictID() {
        return this.f19681b;
    }

    public LanguageType getLanguageType() {
        return this.f19684e;
    }

    public LatLng getLocation() {
        return this.f19682c;
    }

    public WeatherServerType getServerType() {
        return this.f19680a;
    }

    public WeatherSearchOption languageType(LanguageType languageType) {
        this.f19684e = languageType;
        return this;
    }

    public WeatherSearchOption location(LatLng latLng) {
        this.f19682c = latLng;
        return this;
    }

    public WeatherSearchOption serverType(WeatherServerType weatherServerType) {
        this.f19680a = weatherServerType;
        return this;
    }

    public WeatherSearchOption weatherDataType(WeatherDataType weatherDataType) {
        this.f19683d = weatherDataType;
        return this;
    }
}
