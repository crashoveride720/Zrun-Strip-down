package com.baidu.platform.core.building;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.building.BuildingResult;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7565b;
import java.util.ArrayList;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.building.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7903a extends AbstractC7565b {

    /* JADX INFO: renamed from: b */
    private static final String f38400b = "a";

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        BuildingResult buildingResult = new BuildingResult();
        if (str == null || str.isEmpty()) {
            buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return buildingResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return buildingResult;
            }
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    buildingResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return buildingResult;
                }
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    strOptString.getClass();
                    if (strOptString.equals("NETWORK_ERROR")) {
                        buildingResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return buildingResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        buildingResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return buildingResult;
                    }
                    buildingResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return buildingResult;
                }
            }
            if (!m40206a(str, buildingResult, true)) {
                m42521a(str, buildingResult);
            }
            return buildingResult;
        } catch (JSONException e10) {
            Log.e(f38400b, "ParseBuidingResult: ", e10);
            buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return buildingResult;
        }
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj instanceof OnGetBuildingSearchResultListener) {
            ((OnGetBuildingSearchResultListener) obj).onGetBuildingResult((BuildingResult) searchResult);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m42521a(String str, BuildingResult buildingResult) {
        int i10 = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return false;
            }
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt == 0) {
                if ("in".equals(jSONObject.optString("relation"))) {
                    i10 = 1;
                } else {
                    buildingResult.setDistance(jSONObject.optDouble("distance", 0.0d));
                }
                buildingResult.setRelation(i10);
                return m42522a(jSONObject, buildingResult);
            }
            if (iOptInt == 1) {
                buildingResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
            } else if (iOptInt != 2) {
                buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            } else {
                buildingResult.error = SearchResult.ERRORNO.SEARCH_OPTION_ERROR;
            }
            return false;
        } catch (JSONException e10) {
            Log.e(f38400b, "ParseBuidingResult error: ", e10);
            buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m42522a(JSONObject jSONObject, BuildingResult buildingResult) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buildinginfo");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i10);
            if (jSONObject2 != null) {
                BuildingInfo buildingInfo = new BuildingInfo();
                float fOptLong = jSONObject2.optLong("height");
                buildingInfo.setLabel(jSONObject2.optString(AnnotatedPrivateKey.LABEL).equals("main") ? 1 : 0);
                buildingInfo.setStructID(jSONObject2.optString("struct_id"));
                buildingInfo.setHeight(fOptLong);
                buildingInfo.setAccuracy(jSONObject2.optInt("accuracy"));
                buildingInfo.setGeom(jSONObject2.optString("geom"));
                buildingInfo.setCenter(m42520a(jSONObject2));
                arrayList.add(buildingInfo);
            }
        }
        buildingResult.setBuildingList(arrayList);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42520a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("center");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        String[] strArrSplit = strOptString.split(SystemInfoUtil.COMMA);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }
}
