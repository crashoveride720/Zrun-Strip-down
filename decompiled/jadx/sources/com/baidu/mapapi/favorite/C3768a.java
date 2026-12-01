package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.platform.comapi.basestruct.Point;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapapi.favorite.a */
/* JADX INFO: loaded from: classes2.dex */
class C3768a {
    /* JADX INFO: renamed from: a */
    public static FavoritePoiInfo m16585a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pt");
        if (jSONObjectOptJSONObject != null) {
            favoritePoiInfo.f18042c = new LatLng(((double) jSONObjectOptJSONObject.optInt("y")) / 1000000.0d, ((double) jSONObjectOptJSONObject.optInt("x")) / 1000000.0d);
        }
        favoritePoiInfo.f18041b = jSONObject.optString("uspoiname");
        favoritePoiInfo.f18046g = Long.parseLong(jSONObject.optString("addtimesec"));
        favoritePoiInfo.f18043d = jSONObject.optString("addr");
        favoritePoiInfo.f18045f = jSONObject.optString("uspoiuid");
        favoritePoiInfo.f18044e = jSONObject.optString("ncityid");
        favoritePoiInfo.f18040a = jSONObject.optString("key");
        return favoritePoiInfo;
    }

    /* JADX INFO: renamed from: a */
    public static FavoritePoiInfo m16584a(FavSyncPoi favSyncPoi) {
        if (favSyncPoi == null || favSyncPoi.f20342c == null || favSyncPoi.f20341b.equals("")) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        favoritePoiInfo.f18040a = favSyncPoi.f20340a;
        favoritePoiInfo.f18041b = favSyncPoi.f20341b;
        Point point = favSyncPoi.f20342c;
        favoritePoiInfo.f18042c = new LatLng(((double) point.f36418y) / 1000000.0d, ((double) point.f36417x) / 1000000.0d);
        favoritePoiInfo.f18044e = favSyncPoi.f20344e;
        favoritePoiInfo.f18045f = favSyncPoi.f20345f;
        favoritePoiInfo.f18043d = favSyncPoi.f20343d;
        favoritePoiInfo.f18046g = Long.parseLong(favSyncPoi.f20347h);
        return favoritePoiInfo;
    }

    /* JADX INFO: renamed from: a */
    public static FavSyncPoi m16586a(FavoritePoiInfo favoritePoiInfo) {
        String str;
        if (favoritePoiInfo == null || favoritePoiInfo.f18042c == null || (str = favoritePoiInfo.f18041b) == null || str.equals("")) {
            return null;
        }
        FavSyncPoi favSyncPoi = new FavSyncPoi();
        favSyncPoi.f20341b = favoritePoiInfo.f18041b;
        LatLng latLng = favoritePoiInfo.f18042c;
        favSyncPoi.f20342c = new Point((int) (latLng.longitude * 1000000.0d), (int) (latLng.latitude * 1000000.0d));
        favSyncPoi.f20343d = favoritePoiInfo.f18043d;
        favSyncPoi.f20344e = favoritePoiInfo.f18044e;
        favSyncPoi.f20345f = favoritePoiInfo.f18045f;
        favSyncPoi.f20348i = false;
        return favSyncPoi;
    }
}
