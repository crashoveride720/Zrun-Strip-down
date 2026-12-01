package com.baidu.platform.base;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.domain.C7958c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;

/* JADX INFO: renamed from: com.baidu.platform.base.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7566c {

    /* JADX INFO: renamed from: c */
    protected String f36396c;

    /* JADX INFO: renamed from: a */
    private boolean f36394a = true;

    /* JADX INFO: renamed from: b */
    private boolean f36395b = true;

    /* JADX INFO: renamed from: d */
    protected C7959a f36397d = new C7959a();

    /* JADX INFO: renamed from: a */
    public final String m40211a(PlanNode planNode) {
        if (planNode == null) {
            return null;
        }
        String str = new String("{");
        LatLng location = planNode.getLocation();
        if (location == null) {
            if (planNode.getName() == null) {
                return str;
            }
            String strConcat = str.concat("\"type\":2,");
            if (!TextUtils.isEmpty(planNode.getPoiId())) {
                strConcat = strConcat + "\"uid\":\"" + planNode.getPoiId() + "\",";
            }
            return strConcat + "\"keyword\":\"" + planNode.getName() + "\"}";
        }
        String strConcat2 = str.concat("\"type\":1,");
        Point pointLl2point = CoordUtil.ll2point(location);
        if (!TextUtils.isEmpty(planNode.getPoiId())) {
            strConcat2 = strConcat2 + "\"uid\":\"" + planNode.getPoiId() + "\",";
        }
        if (!TextUtils.isEmpty(planNode.getBid()) && !TextUtils.isEmpty(planNode.getFloor())) {
            strConcat2 = (strConcat2 + "\"building\":\"" + planNode.getBid() + "\",") + "\"floor\":\"" + planNode.getFloor() + "\",";
        }
        if (!TextUtils.isEmpty(planNode.getCityCode())) {
            strConcat2 = strConcat2 + "\"city\":\"" + planNode.getCityCode() + "\",";
        }
        return strConcat2 + "\"xy\":\"" + pointLl2point.f36417x + SystemInfoUtil.COMMA + pointLl2point.f36418y + "\"}";
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo40212a(InterfaceC7957b interfaceC7957b);

    /* JADX INFO: renamed from: b */
    public String m40214b(SearchType searchType) {
        String strMo40212a = mo40212a(C7958c.m42674a());
        SDKInitializer.getDebugMode();
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            Log.e("SearchRequest", "toUrlString get authtoken failed");
            int iPermissionCheck = PermissionCheck.permissionCheck();
            if (iPermissionCheck != 0) {
                Log.e("SearchRequest", "try permissionCheck result is: " + iPermissionCheck);
                return null;
            }
            authToken = HttpClient.getAuthToken();
        }
        if (this.f36394a) {
            this.f36397d.m42675a("token", authToken);
        }
        String strM42676a = this.f36397d.m42676a();
        if (m40209a(searchType)) {
            strM42676a = m40207a(searchType, strM42676a);
        }
        String str = strM42676a + HttpClient.getPhoneInfo();
        if (this.f36395b) {
            str = str + "&sign=" + AppMD5.getSignMD5String(str);
        }
        return strMo40212a + "?" + str;
    }

    /* JADX INFO: renamed from: b */
    public void m40215b(boolean z10) {
        this.f36394a = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m40213a(boolean z10) {
        this.f36395b = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m40210a() {
        return this.f36396c;
    }

    /* JADX INFO: renamed from: a */
    private String m40207a(SearchType searchType, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return SearchType.REVERSE_GEO_CODER == searchType ? m40208a(str) : str;
    }

    /* JADX INFO: renamed from: a */
    private String m40208a(String str) {
        String strSubstring = str.substring(str.indexOf("location=") + 9, str.indexOf("&", str.indexOf("location=")));
        if (TextUtils.isEmpty(strSubstring)) {
            return str;
        }
        byte[] urlNeedInfo = {0};
        try {
            urlNeedInfo = AlgorithmUtil.setUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), strSubstring.getBytes());
        } catch (Exception e10) {
            Log.e("BaseSearch", "get location failed", e10);
        }
        return str.replace(strSubstring, Base64.encodeToString(urlNeedInfo, 0).trim());
    }

    /* JADX INFO: renamed from: a */
    private boolean m40209a(SearchType searchType) {
        return SearchType.REVERSE_GEO_CODER == searchType;
    }
}
