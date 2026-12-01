package com.baidu.platform.core.geocode;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.geocode.GeoCodeResult;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC7565b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11869f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.geocode.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7914b extends AbstractC7565b {

    /* JADX INFO: renamed from: b */
    private static final String f38407b = "b";

    /* JADX INFO: renamed from: c */
    private String f38408c;

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        GeoCodeResult geoCodeResult = new GeoCodeResult();
        if (str == null || str.equals("")) {
            geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return geoCodeResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("SDK_InnerError")) {
                if (!m40206a(str, geoCodeResult, false) && !m42534a(str, geoCodeResult)) {
                    geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                }
                return geoCodeResult;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
            if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                geoCodeResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                return geoCodeResult;
            }
            if (!jSONObjectOptJSONObject.has("httpStateError")) {
                geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return geoCodeResult;
            }
            String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
            strOptString.getClass();
            if (strOptString.equals("NETWORK_ERROR")) {
                geoCodeResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                return geoCodeResult;
            }
            if (strOptString.equals("REQUEST_ERROR")) {
                geoCodeResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                return geoCodeResult;
            }
            geoCodeResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
            return geoCodeResult;
        } catch (JSONException e10) {
            Log.e(f38407b, "JSONException caught", e10);
            geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return geoCodeResult;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42535b(String str) {
        this.f38408c = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42534a(String str, GeoCodeResult geoCodeResult) {
        if (TextUtils.isEmpty(str) || geoCodeResult == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt != 0) {
                if (iOptInt == 1) {
                    geoCodeResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                } else if (iOptInt != 2) {
                    geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                } else {
                    geoCodeResult.error = SearchResult.ERRORNO.SEARCH_OPTION_ERROR;
                }
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject == null) {
                geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return false;
            }
            geoCodeResult.setLocation(m42533a(jSONObjectOptJSONObject.optJSONObject("location")));
            geoCodeResult.setAddress(this.f38408c);
            geoCodeResult.setPrecise(jSONObjectOptJSONObject.optInt("precise"));
            geoCodeResult.setConfidence(jSONObjectOptJSONObject.optInt("confidence"));
            geoCodeResult.setLevel(jSONObjectOptJSONObject.optString(MapBundleKey.MapObjKey.OBJ_LEVEL));
            geoCodeResult.error = SearchResult.ERRORNO.NO_ERROR;
            return true;
        } catch (JSONException e10) {
            geoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            Log.e(f38407b, "Parse GeoCodeResult catch JSONException", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42533a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        double dOptDouble = jSONObject.optDouble("lat");
        double dOptDouble2 = jSONObject.optDouble(C11869f.f67377D);
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            return CoordTrans.baiduToGcj(new LatLng(dOptDouble, dOptDouble2));
        }
        return new LatLng(dOptDouble, dOptDouble2);
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetGeoCoderResultListener)) {
            return;
        }
        ((OnGetGeoCoderResultListener) obj).onGetGeoCodeResult((GeoCodeResult) searchResult);
    }
}
