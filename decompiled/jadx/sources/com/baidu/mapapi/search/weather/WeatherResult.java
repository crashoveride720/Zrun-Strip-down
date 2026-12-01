package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WeatherResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<WeatherResult> CREATOR = new C3907a();

    /* JADX INFO: renamed from: a */
    private WeatherSearchRealTime f19645a;

    /* JADX INFO: renamed from: b */
    private WeatherSearchLocation f19646b;

    /* JADX INFO: renamed from: c */
    private List<WeatherSearchForecasts> f19647c;

    /* JADX INFO: renamed from: d */
    private List<WeatherSearchForecastForHours> f19648d;

    /* JADX INFO: renamed from: e */
    private List<WeatherLifeIndexes> f19649e;

    /* JADX INFO: renamed from: f */
    private List<WeatherSearchAlerts> f19650f;

    public WeatherResult(Parcel parcel) {
        super(parcel);
        this.f19645a = (WeatherSearchRealTime) parcel.readParcelable(WeatherSearchRealTime.class.getClassLoader());
        this.f19646b = (WeatherSearchLocation) parcel.readParcelable(WeatherSearchLocation.class.getClassLoader());
        this.f19647c = parcel.createTypedArrayList(WeatherSearchForecasts.CREATOR);
        this.f19648d = parcel.createTypedArrayList(WeatherSearchForecastForHours.CREATOR);
        this.f19649e = parcel.createTypedArrayList(WeatherLifeIndexes.CREATOR);
        this.f19650f = parcel.createTypedArrayList(WeatherSearchAlerts.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WeatherSearchForecastForHours> getForecastHours() {
        return this.f19648d;
    }

    public List<WeatherSearchForecasts> getForecasts() {
        return this.f19647c;
    }

    public List<WeatherLifeIndexes> getLifeIndexes() {
        return this.f19649e;
    }

    public WeatherSearchLocation getLocation() {
        return this.f19646b;
    }

    public WeatherSearchRealTime getRealTimeWeather() {
        return this.f19645a;
    }

    public List<WeatherSearchAlerts> getWeatherAlerts() {
        return this.f19650f;
    }

    public void setForecastHours(List<WeatherSearchForecastForHours> list) {
        this.f19648d = list;
    }

    public void setForecasts(List<WeatherSearchForecasts> list) {
        this.f19647c = list;
    }

    public void setLifeIndexes(List<WeatherLifeIndexes> list) {
        this.f19649e = list;
    }

    public void setLocation(WeatherSearchLocation weatherSearchLocation) {
        this.f19646b = weatherSearchLocation;
    }

    public void setRealTimeWeather(WeatherSearchRealTime weatherSearchRealTime) {
        this.f19645a = weatherSearchRealTime;
    }

    public void setWeatherAlerts(List<WeatherSearchAlerts> list) {
        this.f19650f = list;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f19645a, i10);
        parcel.writeParcelable(this.f19646b, i10);
        parcel.writeTypedList(this.f19647c);
        parcel.writeTypedList(this.f19648d);
        parcel.writeTypedList(this.f19649e);
        parcel.writeTypedList(this.f19650f);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.weather.WeatherResult$a */
    public static class C3907a implements Parcelable.Creator<WeatherResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherResult createFromParcel(Parcel parcel) {
            return new WeatherResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherResult[] newArray(int i10) {
            return new WeatherResult[i10];
        }
    }

    public WeatherResult() {
    }
}
