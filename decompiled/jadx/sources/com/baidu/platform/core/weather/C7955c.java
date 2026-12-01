package com.baidu.platform.core.weather;

import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherSearchOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.weather.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7955c extends AbstractC7564a implements IWeatherSearch {

    /* JADX INFO: renamed from: g */
    private OnGetWeatherResultListener f38430g;

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38430g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public boolean searchWeather(WeatherSearchOption weatherSearchOption) {
        C7953a c7953a = new C7953a();
        c7953a.m40205a(SearchType.WEATHER_SEARCH);
        return m40201a(new C7954b(weatherSearchOption), this.f38430g, c7953a);
    }

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public void setOnGetWeatherSearchResultListener(OnGetWeatherResultListener onGetWeatherResultListener) {
        this.f36381c.lock();
        this.f38430g = onGetWeatherResultListener;
        this.f36381c.unlock();
    }
}
