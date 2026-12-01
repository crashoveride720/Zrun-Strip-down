package com.baidu.platform.core.poi;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiChildrenInfo;
import com.baidu.mapapi.search.core.PoiDetailInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener;
import com.baidu.mapapi.search.poi.PoiResult;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.base.AbstractC7565b;
import com.baidu.platform.base.SearchType;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.poi.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7923f extends AbstractC7565b {

    /* JADX INFO: renamed from: b */
    private static final String f38412b = "f";

    /* JADX INFO: renamed from: c */
    private int f38413c;

    /* JADX INFO: renamed from: d */
    private int f38414d;

    /* JADX INFO: renamed from: com.baidu.platform.core.poi.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f38415a;

        static {
            int[] iArr = new int[SearchType.values().length];
            f38415a = iArr;
            try {
                iArr[SearchType.POI_NEAR_BY_SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38415a[SearchType.POI_IN_CITY_SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38415a[SearchType.POI_IN_BOUND_SEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C7923f(int i10, int i11) {
        this.f38413c = i10;
        this.f38414d = i11;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42557a(JSONObject jSONObject, PoiResult poiResult) {
        if (jSONObject != null && jSONObject.length() != 0) {
            poiResult.error = SearchResult.ERRORNO.NO_ERROR;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                String strOptString = jSONObject.optString("result_type");
                if (!TextUtils.isEmpty(strOptString)) {
                    poiResult.setResultType(strOptString);
                }
                String strOptString2 = jSONObject.optString("query_type");
                if (!TextUtils.isEmpty(strOptString2)) {
                    poiResult.setQueryType(strOptString2);
                }
                int iOptInt = jSONObject.optInt("total");
                poiResult.setTotalPoiNum(iOptInt);
                int length = jSONArrayOptJSONArray.length();
                poiResult.setCurrentPageCapacity(length);
                poiResult.setCurrentPageNum(this.f38413c);
                if (length != 0) {
                    int i10 = this.f38414d;
                    poiResult.setTotalPageNum((iOptInt / i10) + (iOptInt % i10 > 0 ? 1 : 0));
                }
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i11);
                    if (jSONObject2 != null && jSONObject2.length() != 0) {
                        PoiInfo poiInfo = new PoiInfo();
                        poiInfo.setName(jSONObject2.optString("name"));
                        poiInfo.setAddress(jSONObject2.optString("address"));
                        poiInfo.setProvince(jSONObject2.optString("province"));
                        poiInfo.setCity(jSONObject2.optString("city"));
                        poiInfo.setArea(jSONObject2.optString("area"));
                        poiInfo.setStreetId(jSONObject2.optString("street_id"));
                        poiInfo.setUid(jSONObject2.optString("uid"));
                        poiInfo.setPhoneNum(jSONObject2.optString("telephone"));
                        poiInfo.setDetail(jSONObject2.optInt("detail"));
                        poiInfo.setAdCode(jSONObject2.optInt("adcode"));
                        poiInfo.setLocation(m42555a(jSONObject2.optJSONObject("location")));
                        String strOptString3 = jSONObject2.optString("detail_info");
                        if (strOptString3 != null && strOptString3.length() != 0) {
                            poiInfo.setPoiDetailInfo(m42558b(strOptString3));
                        }
                        arrayList.add(poiInfo);
                    }
                }
                poiResult.setPoiInfo(arrayList);
                return true;
            }
            poiResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private PoiDetailInfo m42558b(String str) {
        PoiDetailInfo poiDetailInfo = new PoiDetailInfo();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                return null;
            }
            poiDetailInfo.setDistance(jSONObject.optInt("distance", 0));
            poiDetailInfo.setTag(jSONObject.optString(MapItem.KEY_CLICK_TAG));
            poiDetailInfo.setDetailUrl(jSONObject.optString("detail_url"));
            poiDetailInfo.setType(jSONObject.optString("type"));
            poiDetailInfo.setPrice(jSONObject.optDouble("price", 0.0d));
            poiDetailInfo.setOverallRating(jSONObject.optDouble("overall_rating", 0.0d));
            poiDetailInfo.setTasteRating(jSONObject.optDouble("taste_rating", 0.0d));
            poiDetailInfo.setServiceRating(jSONObject.optDouble("service_rating", 0.0d));
            poiDetailInfo.setEnvironmentRating(jSONObject.optDouble("environment_rating", 0.0d));
            poiDetailInfo.setFacilityRating(jSONObject.optDouble("facility_rating", 0.0d));
            poiDetailInfo.setHygieneRating(jSONObject.optDouble("hygiene_rating", 0.0d));
            poiDetailInfo.setTechnologyRating(jSONObject.optDouble("technology_rating", 0.0d));
            poiDetailInfo.setImage(jSONObject.optString("image"));
            poiDetailInfo.setImageNum(jSONObject.optInt("image_num"));
            poiDetailInfo.setGrouponNum(jSONObject.optInt("groupon_num"));
            poiDetailInfo.setCommentNum(jSONObject.optInt("comment_num"));
            poiDetailInfo.setDiscountNum(jSONObject.optInt("discount_num"));
            poiDetailInfo.setFavoriteNum(jSONObject.optInt("favorite_num"));
            poiDetailInfo.setCheckinNum(jSONObject.optInt("checkin_num"));
            poiDetailInfo.setBrand(jSONObject.optString("brand"));
            poiDetailInfo.setLabel(jSONObject.optString(AnnotatedPrivateKey.LABEL));
            poiDetailInfo.setShopHours(jSONObject.optString("shop_hours"));
            poiDetailInfo.setLabel(jSONObject.optString(AnnotatedPrivateKey.LABEL));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("photos");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    if (!TextUtils.isEmpty(jSONArrayOptJSONArray.optString(i10))) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i10));
                    }
                }
                poiDetailInfo.setPhotos(arrayList);
            }
            poiDetailInfo.naviLocation = m42555a(jSONObject.optJSONObject("navi_location"));
            SearchType searchTypeM40203a = m40203a();
            if (SearchType.POI_IN_CITY_SEARCH != searchTypeM40203a && SearchType.POI_NEAR_BY_SEARCH != searchTypeM40203a) {
                return poiDetailInfo;
            }
            poiDetailInfo.setPoiChildrenInfoList(m42559b(jSONObject));
            return poiDetailInfo;
        } catch (JSONException e10) {
            Log.e(f38412b, "Parse poi search detail info failed", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m42556a(String str, PoiResult poiResult) {
        if (str != null && !str.equals("") && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("status");
                if (iOptInt == 0) {
                    return m42557a(jSONObject, poiResult);
                }
                if (iOptInt == 1) {
                    poiResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                } else if (iOptInt != 2) {
                    poiResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                } else {
                    poiResult.error = SearchResult.ERRORNO.SEARCH_OPTION_ERROR;
                }
                return false;
            } catch (JSONException e10) {
                Log.e(f38412b, "Parse poi search failed", e10);
                poiResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        PoiResult poiResult = new PoiResult();
        if (str != null && !str.equals("") && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        poiResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return poiResult;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        strOptString.getClass();
                        if (strOptString.equals("NETWORK_ERROR")) {
                            poiResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return poiResult;
                        }
                        if (!strOptString.equals("REQUEST_ERROR")) {
                            poiResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                            return poiResult;
                        }
                        poiResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return poiResult;
                    }
                }
                if (m40206a(str, poiResult, false)) {
                    return poiResult;
                }
                poiResult.error = m42556a(str, poiResult) ? SearchResult.ERRORNO.NO_ERROR : SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return poiResult;
            } catch (JSONException e10) {
                Log.e(f38412b, "Parse poi search error", e10);
                poiResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return poiResult;
            }
        }
        poiResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return poiResult;
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42555a(JSONObject jSONObject) {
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
        if (obj == null || !(obj instanceof OnGetPoiSearchResultListener)) {
            return;
        }
        int i10 = a.f38415a[m40203a().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            ((OnGetPoiSearchResultListener) obj).onGetPoiResult((PoiResult) searchResult);
        }
    }

    /* JADX INFO: renamed from: b */
    private List<PoiChildrenInfo> m42559b(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                PoiChildrenInfo poiChildrenInfo = new PoiChildrenInfo();
                poiChildrenInfo.setUid(jSONObjectOptJSONObject.optString("uid"));
                poiChildrenInfo.setName(jSONObjectOptJSONObject.optString("name"));
                poiChildrenInfo.setShowName(jSONObjectOptJSONObject.optString("show_name"));
                poiChildrenInfo.setTag(jSONObjectOptJSONObject.optString(MapItem.KEY_CLICK_TAG));
                poiChildrenInfo.setLocation(m42555a(jSONObjectOptJSONObject.optJSONObject("location")));
                poiChildrenInfo.setAddress(jSONObjectOptJSONObject.optString("address"));
                arrayList.add(poiChildrenInfo);
            }
        }
        return arrayList;
    }
}
