package com.baidu.platform.core.district;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.AbstractC7565b;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.district.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7910b extends AbstractC7565b {

    /* JADX INFO: renamed from: b */
    boolean f38403b = false;

    /* JADX INFO: renamed from: c */
    String f38404c = null;

    /* JADX INFO: renamed from: a */
    private boolean m42529a(String str, DistrictResult districtResult) {
        JSONObject jSONObjectOptJSONObject;
        if (str != null && !"".equals(str) && districtResult != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("result");
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("city_result");
                if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject3 == null || jSONObjectOptJSONObject2.optInt(C11869f.f67394U) != 0 || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("content")) == null) {
                    return false;
                }
                if (jSONObjectOptJSONObject.optJSONObject("sgeo") != null) {
                    districtResult.setCenterPt(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString("geo")));
                    districtResult.setCityCode(jSONObjectOptJSONObject.optInt("code"));
                    districtResult.setCityName(jSONObjectOptJSONObject.optString("cname"));
                    districtResult.error = SearchResult.ERRORNO.NO_ERROR;
                }
                districtResult.setCityName(jSONObjectOptJSONObject.optString("uid"));
                this.f38404c = jSONObjectOptJSONObject.optString("cname");
                districtResult.setCenterPt(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString("geo")));
                districtResult.setCityCode(jSONObjectOptJSONObject.optInt("code"));
                return false;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m42530b(String str, DistrictResult districtResult) {
        List<List<LatLng>> listDecodeLocationList2D;
        if (str != null && !str.equals("") && districtResult != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject.optInt(C11869f.f67394U) != 0) {
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                if (this.f38404c != null) {
                    try {
                        listDecodeLocationList2D = CoordUtil.decodeLocationList2D(jSONObjectOptJSONObject2.optString("geo"));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        listDecodeLocationList2D = null;
                    }
                } else {
                    listDecodeLocationList2D = null;
                }
                if (listDecodeLocationList2D != null) {
                    for (List<LatLng> list : listDecodeLocationList2D) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<LatLng> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next());
                        }
                        arrayList.add(arrayList2);
                    }
                }
                if (arrayList.size() > 0) {
                    districtResult.setPolylines(arrayList);
                }
                districtResult.setCityName(this.f38404c);
                districtResult.error = SearchResult.ERRORNO.NO_ERROR;
                this.f38404c = null;
                return true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m42531a(boolean z10) {
        this.f38403b = z10;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        DistrictResult districtResult = new DistrictResult();
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        districtResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return districtResult;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            districtResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return districtResult;
                        }
                        if (strOptString.equals("REQUEST_ERROR")) {
                            districtResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return districtResult;
                        }
                        districtResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return districtResult;
                    }
                }
                if (!m40206a(str, districtResult, false)) {
                    if (!this.f38403b) {
                        if (!m42529a(str, districtResult)) {
                            districtResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                            return districtResult;
                        }
                    } else {
                        m42530b(str, districtResult);
                    }
                }
                return districtResult;
            } catch (Exception unused) {
                districtResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return districtResult;
            }
        }
        districtResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return districtResult;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetDistricSearchResultListener)) {
            return;
        }
        ((OnGetDistricSearchResultListener) obj).onGetDistrictResult((DistrictResult) searchResult);
    }
}
