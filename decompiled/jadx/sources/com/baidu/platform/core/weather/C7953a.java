package com.baidu.platform.core.weather;

import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherLifeIndexes;
import com.baidu.mapapi.search.weather.WeatherResult;
import com.baidu.mapapi.search.weather.WeatherSearchAlerts;
import com.baidu.mapapi.search.weather.WeatherSearchForecastForHours;
import com.baidu.mapapi.search.weather.WeatherSearchForecasts;
import com.baidu.mapapi.search.weather.WeatherSearchLocation;
import com.baidu.mapapi.search.weather.WeatherSearchRealTime;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.platform.base.AbstractC7565b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.weather.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7953a extends AbstractC7565b {
    /* JADX INFO: renamed from: a */
    private void m42639a(WeatherSearchRealTime weatherSearchRealTime, JSONObject jSONObject) {
        weatherSearchRealTime.setPhenomenon(jSONObject.optString(TextBundle.TEXT_ENTRY));
        weatherSearchRealTime.setTemperature(jSONObject.optInt("temp"));
        weatherSearchRealTime.setSensoryTemp(jSONObject.optInt("feels_like"));
        weatherSearchRealTime.setRelativeHumidity(jSONObject.optInt("rh"));
        weatherSearchRealTime.setWindPower(jSONObject.optString("wind_class"));
        weatherSearchRealTime.setWindDirection(jSONObject.optString("wind_dir"));
        weatherSearchRealTime.setUpdateTime(jSONObject.optString("uptime"));
        weatherSearchRealTime.setCO((float) jSONObject.optDouble("co"));
        weatherSearchRealTime.setNO2(jSONObject.optInt("no2"));
        weatherSearchRealTime.setPM10(jSONObject.optInt("pm10"));
        weatherSearchRealTime.setPM2_5(jSONObject.optInt("pm25"));
        weatherSearchRealTime.setClouds(jSONObject.optInt("clouds"));
        weatherSearchRealTime.setAirQualityIndex(jSONObject.optInt("aqi"));
        weatherSearchRealTime.setSO2(jSONObject.optInt("so2"));
        weatherSearchRealTime.setVisibility(jSONObject.optInt("vis"));
        weatherSearchRealTime.setO3(jSONObject.optInt("o3"));
        weatherSearchRealTime.setHourlyPrecipitation(jSONObject.optInt("prec_1h"));
    }

    /* JADX INFO: renamed from: b */
    private boolean m42641b(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("forecast_hours")) == null) {
            return false;
        }
        if (weatherResult.getForecastHours() == null) {
            weatherResult.setForecastHours(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i10);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherSearchForecastForHours weatherSearchForecastForHours = new WeatherSearchForecastForHours();
                weatherSearchForecastForHours.setClouds(jSONObject2.optInt("clouds"));
                weatherSearchForecastForHours.setDataTime(jSONObject2.optString("data_time"));
                weatherSearchForecastForHours.setHourlyPrecipitation(jSONObject2.optInt("prec_1h"));
                weatherSearchForecastForHours.setRelativeHumidity(jSONObject2.optInt("rh"));
                weatherSearchForecastForHours.setTemperature(jSONObject2.optInt("temp_fc"));
                weatherSearchForecastForHours.setPhenomenon(jSONObject2.optString(TextBundle.TEXT_ENTRY));
                weatherSearchForecastForHours.setWindDirection(jSONObject2.optString("wind_dir"));
                weatherSearchForecastForHours.setWindPower(jSONObject2.optString("wind_class"));
                weatherResult.getForecastHours().add(weatherSearchForecastForHours);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m42642c(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        JSONException e10;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("forecasts")) == null) {
            return false;
        }
        if (weatherResult.getForecasts() == null) {
            weatherResult.setForecasts(new ArrayList());
        }
        JSONObject jSONObject3 = null;
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i10);
                try {
                    new WeatherSearchForecasts();
                } catch (JSONException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                }
            } catch (JSONException e12) {
                jSONObject2 = jSONObject3;
                e10 = e12;
            }
            jSONObject3 = jSONObject2;
            if (jSONObject3 != null) {
                WeatherSearchForecasts weatherSearchForecasts = new WeatherSearchForecasts();
                weatherSearchForecasts.setDate(jSONObject3.optString("date"));
                weatherSearchForecasts.setHighestTemp(jSONObject3.optInt("high"));
                weatherSearchForecasts.setLowestTemp(jSONObject3.optInt("low"));
                weatherSearchForecasts.setPhenomenonDay(jSONObject3.optString("text_day"));
                weatherSearchForecasts.setPhenomenonNight(jSONObject3.optString("text_night"));
                weatherSearchForecasts.setWeek(jSONObject3.optString("week"));
                weatherSearchForecasts.setWindDirectionDay(jSONObject3.optString("wd_day"));
                weatherSearchForecasts.setWindPowerDay(jSONObject3.optString("wc_day"));
                weatherSearchForecasts.setWindDirectionNight(jSONObject3.optString("wd_night"));
                weatherSearchForecasts.setWindPowerNight(jSONObject3.optString("wc_night"));
                weatherSearchForecasts.setAirQualityIndex(jSONObject3.optInt("aqi"));
                weatherResult.getForecasts().add(weatherSearchForecasts);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m42643d(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indexes")) == null) {
            return false;
        }
        if (weatherResult.getLifeIndexes() == null) {
            weatherResult.setLifeIndexes(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i10);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherLifeIndexes weatherLifeIndexes = new WeatherLifeIndexes();
                weatherLifeIndexes.setBrief(jSONObject2.optString("brief"));
                weatherLifeIndexes.setDetail(jSONObject2.optString("detail"));
                weatherLifeIndexes.setName(jSONObject2.optString("name"));
                weatherResult.getLifeIndexes().add(weatherLifeIndexes);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m42644e(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || weatherResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("location")) == null) {
            return false;
        }
        if (weatherResult.getLocation() != null) {
            m42638a(weatherResult.getLocation(), jSONObjectOptJSONObject);
            return true;
        }
        WeatherSearchLocation weatherSearchLocation = new WeatherSearchLocation();
        m42638a(weatherSearchLocation, jSONObjectOptJSONObject);
        weatherResult.setLocation(weatherSearchLocation);
        return true;
    }

    /* JADX INFO: renamed from: f */
    private boolean m42645f(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || weatherResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("now")) == null) {
            return false;
        }
        if (weatherResult.getRealTimeWeather() != null) {
            m42639a(weatherResult.getRealTimeWeather(), jSONObjectOptJSONObject);
            return true;
        }
        WeatherSearchRealTime weatherSearchRealTime = new WeatherSearchRealTime();
        m42639a(weatherSearchRealTime, jSONObjectOptJSONObject);
        weatherResult.setRealTimeWeather(weatherSearchRealTime);
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m42646g(JSONObject jSONObject, WeatherResult weatherResult) {
        weatherResult.status = jSONObject.optInt("status");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        m42644e(jSONObjectOptJSONObject, weatherResult);
        m42645f(jSONObjectOptJSONObject, weatherResult);
        m42640a(jSONObjectOptJSONObject, weatherResult);
        m42641b(jSONObjectOptJSONObject, weatherResult);
        m42642c(jSONObjectOptJSONObject, weatherResult);
        m42643d(jSONObjectOptJSONObject, weatherResult);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m42638a(WeatherSearchLocation weatherSearchLocation, JSONObject jSONObject) {
        weatherSearchLocation.setCountry(jSONObject.optString(C11807bt.f67004O));
        weatherSearchLocation.setProvince(jSONObject.optString("province"));
        weatherSearchLocation.setCity(jSONObject.optString("city"));
        weatherSearchLocation.setDistrictName(jSONObject.optString("name"));
        weatherSearchLocation.setDistrictID(jSONObject.optString("id"));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        JSONObject jSONObject;
        WeatherResult weatherResult = new WeatherResult();
        if (str == null) {
            weatherResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return weatherResult;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject != null && jSONObject.length() != 0) {
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    weatherResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return weatherResult;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    strOptString.getClass();
                    if (strOptString.equals("NETWORK_ERROR")) {
                        weatherResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                    } else if (!strOptString.equals("REQUEST_ERROR")) {
                        weatherResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    } else {
                        weatherResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                    }
                } else if (!m40206a(str, weatherResult, true)) {
                    m42646g(jSONObject, weatherResult);
                }
            } else if (!m40206a(str, weatherResult, true)) {
                m42646g(jSONObject, weatherResult);
            }
            return weatherResult;
        }
        weatherResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return weatherResult;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42640a(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("alerts")) == null) {
            return false;
        }
        if (weatherResult.getWeatherAlerts() == null) {
            weatherResult.setWeatherAlerts(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i10);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherSearchAlerts weatherSearchAlerts = new WeatherSearchAlerts();
                weatherSearchAlerts.setDesc(jSONObject2.optString(MapParams.PanoramaKeys.DESC));
                weatherSearchAlerts.setLevel(jSONObject2.optString(MapBundleKey.MapObjKey.OBJ_LEVEL));
                weatherSearchAlerts.setTitle(jSONObject2.optString(MessageBundle.TITLE_ENTRY));
                weatherSearchAlerts.setType(jSONObject2.optString("type"));
                weatherResult.getWeatherAlerts().add(weatherSearchAlerts);
            }
        }
        return true;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetWeatherResultListener)) {
            return;
        }
        ((OnGetWeatherResultListener) obj).onGetWeatherResultListener((WeatherResult) searchResult);
    }
}
