package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.SuggestAddrInfo;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.mapapi.search.route.WalkingRouteResult;
import com.baidu.platform.base.AbstractC7565b;
import com.baidu.platform.base.SearchType;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.route.l */
/* JADX INFO: loaded from: classes3.dex */
public class C7939l extends AbstractC7565b {

    /* JADX INFO: renamed from: b */
    SuggestAddrInfo f38419b = null;

    /* JADX INFO: renamed from: c */
    protected boolean f38420c;

    /* JADX INFO: renamed from: com.baidu.platform.core.route.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f38421a;

        static {
            int[] iArr = new int[SearchType.values().length];
            f38421a = iArr;
            try {
                iArr[SearchType.TRANSIT_ROUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38421a[SearchType.DRIVE_ROUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38421a[SearchType.WALK_ROUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private SuggestAddrInfo m42609a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("traffic_pois")) == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("option");
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("start_city");
            String strOptString = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("cname") : null;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("end_city");
            String strOptString2 = (jSONArrayOptJSONArray == null || (jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(0)) == null) ? null : jSONObject2.optString("cname");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("city_list");
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("prio_flag");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null) {
                int length = jSONArrayOptJSONArray2.length();
                boolean[] zArr = new boolean[length];
                boolean[] zArr2 = new boolean[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = Integer.parseInt(jSONArrayOptJSONArray2.optString(i10));
                    int i12 = Integer.parseInt(jSONArrayOptJSONArray3.optString(i10));
                    boolean z10 = true;
                    zArr[i10] = i11 == 1;
                    if (i12 != 1) {
                        z10 = false;
                    }
                    zArr2[i10] = z10;
                }
                SuggestAddrInfo suggestAddrInfo = new SuggestAddrInfo();
                for (int i13 = 0; i13 < length; i13++) {
                    if (!zArr2[i13]) {
                        if (zArr[i13]) {
                            if (i13 == 0) {
                                suggestAddrInfo.setSuggestStartCity(m42610a(jSONObjectOptJSONObject3.optJSONArray("start")));
                            } else if (i13 != length - 1 || i13 <= 0) {
                                suggestAddrInfo.setSuggestWpCity(m42613b(jSONObjectOptJSONObject3, "multi_waypoints"));
                            } else {
                                suggestAddrInfo.setSuggestEndCity(m42610a(jSONObjectOptJSONObject3.optJSONArray("end")));
                            }
                        } else if (i13 == 0) {
                            suggestAddrInfo.setSuggestStartNode(m42611a(jSONObjectOptJSONObject3.optJSONArray("start"), strOptString));
                        } else if (i13 != length - 1 || i13 <= 0) {
                            suggestAddrInfo.setSuggestWpNode(m42612a(jSONObjectOptJSONObject3, "multi_waypoints"));
                        } else {
                            suggestAddrInfo.setSuggestEndNode(m42611a(jSONObjectOptJSONObject3.optJSONArray("end"), strOptString2));
                        }
                    }
                }
                return suggestAddrInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private boolean m42614b(String str) {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("type") != 23 || jSONObjectOptJSONObject.optInt(C11869f.f67394U) != 0) {
                    return false;
                }
                SuggestAddrInfo suggestAddrInfoM42609a = m42609a(jSONObject);
                this.f38419b = suggestAddrInfoM42609a;
                return suggestAddrInfoM42609a != null;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private List<List<CityInfo>> m42613b(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return null;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            List<CityInfo> listM42610a = m42610a((JSONArray) jSONArrayOptJSONArray.opt(i10));
            if (listM42610a != null) {
                arrayList.add(listM42610a);
            }
        }
        return arrayList;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        SearchType searchTypeM40203a = m40203a();
        if (m42614b(str)) {
            this.f38420c = true;
        } else {
            this.f38420c = false;
        }
        int i10 = a.f38421a[searchTypeM40203a.ordinal()];
        if (i10 == 1) {
            TransitRouteResult transitRouteResult = new TransitRouteResult();
            if (!this.f38420c) {
                ((C7940m) this).m42620b(str, transitRouteResult);
                return transitRouteResult;
            }
            transitRouteResult.setSuggestAddrInfo(this.f38419b);
            transitRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
            return transitRouteResult;
        }
        if (i10 == 2) {
            DrivingRouteResult drivingRouteResult = new DrivingRouteResult();
            if (!this.f38420c) {
                ((C7930c) this).m42585a(str, drivingRouteResult);
                return drivingRouteResult;
            }
            drivingRouteResult.setSuggestAddrInfo(this.f38419b);
            drivingRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
            return drivingRouteResult;
        }
        if (i10 != 3) {
            return null;
        }
        WalkingRouteResult walkingRouteResult = new WalkingRouteResult();
        if (!this.f38420c) {
            ((C7942o) this).m42627b(str, walkingRouteResult);
            return walkingRouteResult;
        }
        walkingRouteResult.setSuggestAddrInfo(this.f38419b);
        walkingRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
        return walkingRouteResult;
    }

    /* JADX INFO: renamed from: a */
    private List<CityInfo> m42610a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i10);
            if (jSONObject != null) {
                CityInfo cityInfo = new CityInfo();
                cityInfo.num = jSONObject.optInt("num");
                cityInfo.city = jSONObject.optString("name");
                arrayList.add(cityInfo);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List<PoiInfo> m42611a(JSONArray jSONArray, String str) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i10);
            if (jSONObject != null) {
                PoiInfo poiInfo = new PoiInfo();
                poiInfo.address = jSONObject.optString("addr");
                poiInfo.uid = jSONObject.optString("uid");
                poiInfo.name = jSONObject.optString("name");
                poiInfo.location = CoordUtil.decodeLocation(jSONObject.optString("geo"));
                poiInfo.city = str;
                arrayList.add(poiInfo);
            }
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private List<List<PoiInfo>> m42612a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return null;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            List<PoiInfo> listM42611a = m42611a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optJSONArray("way_ponits"), "");
            if (listM42611a != null) {
                arrayList.add(listM42611a);
            }
        }
        return arrayList;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        OnGetRoutePlanResultListener onGetRoutePlanResultListener = (OnGetRoutePlanResultListener) obj;
        int i10 = a.f38421a[m40203a().ordinal()];
        if (i10 == 1) {
            onGetRoutePlanResultListener.onGetTransitRouteResult((TransitRouteResult) searchResult);
        } else if (i10 == 2) {
            onGetRoutePlanResultListener.onGetDrivingRouteResult((DrivingRouteResult) searchResult);
        } else {
            if (i10 != 3) {
                return;
            }
            onGetRoutePlanResultListener.onGetWalkingRouteResult((WalkingRouteResult) searchResult);
        }
    }
}
