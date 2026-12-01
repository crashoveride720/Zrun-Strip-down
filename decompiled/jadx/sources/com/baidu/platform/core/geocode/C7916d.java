package com.baidu.platform.core.geocode;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.base.AbstractC7565b;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.geocode.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7916d extends AbstractC7565b {
    /* JADX INFO: renamed from: a */
    private List<PoiInfo> m42539a(JSONObject jSONObject, String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || str == null || "".equals(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                PoiInfo poiInfo = new PoiInfo();
                poiInfo.setAddress(jSONObjectOptJSONObject.optString("addr"));
                poiInfo.setPhoneNum(jSONObjectOptJSONObject.optString("tel"));
                poiInfo.setUid(jSONObjectOptJSONObject.optString("uid"));
                poiInfo.setPostCode(jSONObjectOptJSONObject.optString("zip"));
                poiInfo.setName(jSONObjectOptJSONObject.optString("name"));
                poiInfo.setLocation(m42542b(jSONObjectOptJSONObject, "point"));
                poiInfo.setCity(str2);
                poiInfo.setDirection(jSONObjectOptJSONObject.optString("direction"));
                poiInfo.setDistance(jSONObjectOptJSONObject.optInt("distance"));
                poiInfo.setTag(jSONObjectOptJSONObject.optString(MapItem.KEY_CLICK_TAG));
                poiInfo.setParentPoi(m42538a(jSONObjectOptJSONObject.optJSONObject("parent_poi")));
                arrayList.add(poiInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private LatLng m42542b(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || str == null || "".equals(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            return null;
        }
        LatLng latLng = new LatLng(jSONObjectOptJSONObject.optDouble("y"), jSONObjectOptJSONObject.optDouble("x"));
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    /* JADX INFO: renamed from: c */
    private ReverseGeoCodeResult.AddressComponent m42543c(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            return null;
        }
        ReverseGeoCodeResult.AddressComponent addressComponent = new ReverseGeoCodeResult.AddressComponent();
        addressComponent.city = jSONObjectOptJSONObject.optString("city");
        addressComponent.setTown(jSONObjectOptJSONObject.optString("town"));
        addressComponent.district = jSONObjectOptJSONObject.optString("district");
        addressComponent.province = jSONObjectOptJSONObject.optString("province");
        addressComponent.adcode = jSONObjectOptJSONObject.optInt("adcode");
        addressComponent.street = jSONObjectOptJSONObject.optString("street");
        addressComponent.streetNumber = jSONObjectOptJSONObject.optString("street_number");
        addressComponent.countryName = jSONObjectOptJSONObject.optString(C11807bt.f67004O);
        addressComponent.countryCode = jSONObjectOptJSONObject.optInt("country_code");
        addressComponent.setDirection(jSONObjectOptJSONObject.optString("direction"));
        addressComponent.setDistance(jSONObjectOptJSONObject.optString("distance"));
        addressComponent.countryCodeIso = jSONObjectOptJSONObject.optString("country_code_iso");
        addressComponent.countryCodeIso2 = jSONObjectOptJSONObject.optString("country_code_iso2");
        addressComponent.townCode = jSONObjectOptJSONObject.optString("town_code");
        addressComponent.cityLevel = jSONObjectOptJSONObject.optInt("cityLevel");
        return addressComponent;
    }

    /* JADX INFO: renamed from: d */
    private List<ReverseGeoCodeResult.PoiRegionsInfo> m42544d(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                ReverseGeoCodeResult.PoiRegionsInfo poiRegionsInfo = new ReverseGeoCodeResult.PoiRegionsInfo();
                poiRegionsInfo.setDirectionDesc(jSONObjectOptJSONObject.optString("direction_desc"));
                poiRegionsInfo.setRegionName(jSONObjectOptJSONObject.optString("name"));
                poiRegionsInfo.setRegionTag(jSONObjectOptJSONObject.optString(MapItem.KEY_CLICK_TAG));
                arrayList.add(poiRegionsInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private List<ReverseGeoCodeResult.RoadInfo> m42545e(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                ReverseGeoCodeResult.RoadInfo roadInfo = new ReverseGeoCodeResult.RoadInfo();
                roadInfo.name = jSONObjectOptJSONObject.optString("name");
                roadInfo.distance = jSONObjectOptJSONObject.optString("distance");
                arrayList.add(roadInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42540a(String str, ReverseGeoCodeResult reverseGeoCodeResult) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("status");
                    if (iOptInt == 0) {
                        if (m42541a(jSONObject, reverseGeoCodeResult)) {
                            return true;
                        }
                        reverseGeoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                        return false;
                    }
                    if (iOptInt == 1) {
                        reverseGeoCodeResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    } else if (iOptInt != 2) {
                        reverseGeoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                    } else {
                        reverseGeoCodeResult.error = SearchResult.ERRORNO.SEARCH_OPTION_ERROR;
                    }
                    return false;
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                reverseGeoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return false;
            }
        }
        reverseGeoCodeResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42541a(JSONObject jSONObject, ReverseGeoCodeResult reverseGeoCodeResult) {
        JSONObject jSONObjectOptJSONObject;
        String str;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("result")) == null) {
            return false;
        }
        reverseGeoCodeResult.setCityCode(jSONObjectOptJSONObject.optInt("cityCode"));
        reverseGeoCodeResult.setAddress(jSONObjectOptJSONObject.optString("formatted_address"));
        reverseGeoCodeResult.setBusinessCircle(jSONObjectOptJSONObject.optString("business"));
        ReverseGeoCodeResult.AddressComponent addressComponentM42543c = m42543c(jSONObjectOptJSONObject, "addressComponent");
        reverseGeoCodeResult.setAddressDetail(addressComponentM42543c);
        reverseGeoCodeResult.setLocation(m42537a(jSONObjectOptJSONObject, "location"));
        if (addressComponentM42543c != null) {
            str = addressComponentM42543c.city;
            reverseGeoCodeResult.setAdcode(addressComponentM42543c.adcode);
        } else {
            str = "";
        }
        reverseGeoCodeResult.setPoiList(m42539a(jSONObjectOptJSONObject, "pois", str));
        reverseGeoCodeResult.setSematicDescription(jSONObjectOptJSONObject.optString("sematic_description"));
        reverseGeoCodeResult.setFormattedPoiAddress(jSONObjectOptJSONObject.optString("formatted_address_poi"));
        reverseGeoCodeResult.setPoiRegionsInfoList(m42544d(jSONObjectOptJSONObject, "poiRegions"));
        reverseGeoCodeResult.setRoadInfoList(m42545e(jSONObjectOptJSONObject, "roads"));
        reverseGeoCodeResult.error = SearchResult.ERRORNO.NO_ERROR;
        return true;
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42537a(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || str == null || "".equals(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            return null;
        }
        LatLng latLng = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble(C11869f.f67377D));
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        ReverseGeoCodeResult reverseGeoCodeResult = new ReverseGeoCodeResult();
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        reverseGeoCodeResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return reverseGeoCodeResult;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            reverseGeoCodeResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return reverseGeoCodeResult;
                        }
                        if (strOptString.equals("REQUEST_ERROR")) {
                            reverseGeoCodeResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return reverseGeoCodeResult;
                        }
                        reverseGeoCodeResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return reverseGeoCodeResult;
                    }
                }
                if (!m40206a(str, (SearchResult) reverseGeoCodeResult, false)) {
                    m42540a(str, reverseGeoCodeResult);
                }
                return reverseGeoCodeResult;
            } catch (Exception unused) {
                reverseGeoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return reverseGeoCodeResult;
            }
        }
        reverseGeoCodeResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return reverseGeoCodeResult;
    }

    /* JADX INFO: renamed from: a */
    private PoiInfo.ParentPoiInfo m42538a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        PoiInfo.ParentPoiInfo parentPoiInfo = new PoiInfo.ParentPoiInfo();
        parentPoiInfo.setParentPoiAddress(jSONObject.optString("addr"));
        parentPoiInfo.setParentPoiDirection(jSONObject.optString("direction"));
        parentPoiInfo.setParentPoiDistance(jSONObject.optInt("distance"));
        parentPoiInfo.setParentPoiName(jSONObject.optString("name"));
        parentPoiInfo.setParentPoiTag(jSONObject.optString(MapItem.KEY_CLICK_TAG));
        parentPoiInfo.setParentPoiUid(jSONObject.optString("uid"));
        parentPoiInfo.setParentPoiLocation(m42542b(jSONObject, "point"));
        return parentPoiInfo;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetGeoCoderResultListener)) {
            return;
        }
        ((OnGetGeoCoderResultListener) obj).onGetReverseGeoCodeResult((ReverseGeoCodeResult) searchResult);
    }
}
