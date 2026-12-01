package com.baidu.mapapi.favorite;

import android.util.Log;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapsdkplatform.comapi.favrite.C4081a;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.mapsdkplatform.comapi.map.C4086e;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FavoriteManager {

    /* JADX INFO: renamed from: a */
    private static FavoriteManager f18038a;

    /* JADX INFO: renamed from: b */
    private static C4081a f18039b;

    private FavoriteManager() {
    }

    public static FavoriteManager getInstance() {
        if (f18038a == null) {
            f18038a = new FavoriteManager();
        }
        return f18038a;
    }

    public int add(FavoritePoiInfo favoritePoiInfo) {
        if (f18039b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return 0;
        }
        if (favoritePoiInfo == null || favoritePoiInfo.f18042c == null) {
            Log.e("baidumapsdk", "object or pt can not be null!");
            return 0;
        }
        String str = favoritePoiInfo.f18041b;
        if (str == null || str.equals("")) {
            Log.e("baidumapsdk", "poiName can not be null or empty!");
            return -1;
        }
        FavSyncPoi favSyncPoiM16586a = C3768a.m16586a(favoritePoiInfo);
        int iM17539a = f18039b.m17539a(favSyncPoiM16586a.f20341b, favSyncPoiM16586a);
        if (iM17539a == 1) {
            favoritePoiInfo.f18040a = favSyncPoiM16586a.f20340a;
            favoritePoiInfo.f18046g = Long.parseLong(favSyncPoiM16586a.f20347h);
        }
        return iM17539a;
    }

    public boolean clearAllFavPois() {
        C4081a c4081a = f18039b;
        if (c4081a != null) {
            return c4081a.m17540a();
        }
        Log.e("baidumapsdk", "you may have not call init method!");
        return false;
    }

    public boolean deleteFavPoi(String str) {
        if (f18039b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return false;
        }
        if (str == null || str.equals("")) {
            return false;
        }
        return f18039b.m17541a(str);
    }

    public void destroy() {
        C4081a c4081a = f18039b;
        if (c4081a != null) {
            c4081a.m17543b();
            f18039b = null;
            BMapManager.destroy();
            C4086e.m17734a();
        }
    }

    public List<FavoritePoiInfo> getAllFavPois() {
        JSONArray jSONArrayOptJSONArray;
        C4081a c4081a = f18039b;
        if (c4081a == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return null;
        }
        String strM17545c = c4081a.m17545c();
        if (strM17545c != null && !strM17545c.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(strM17545c);
                if (jSONObject.optInt("favpoinum") != 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("favcontents")) != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                        if (jSONObject2 != null) {
                            arrayList.add(C3768a.m16585a(jSONObject2));
                        }
                    }
                    return arrayList;
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public FavoritePoiInfo getFavPoi(String str) {
        FavSyncPoi favSyncPoiM17542b;
        if (f18039b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return null;
        }
        if (str == null || str.equals("") || (favSyncPoiM17542b = f18039b.m17542b(str)) == null) {
            return null;
        }
        return C3768a.m16584a(favSyncPoiM17542b);
    }

    public void init() {
        if (f18039b == null) {
            C4086e.m17736c();
            BMapManager.init();
            f18039b = C4081a.m17534f();
        }
    }

    public boolean updateFavPoi(String str, FavoritePoiInfo favoritePoiInfo) {
        if (f18039b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return false;
        }
        if (str != null && !str.equals("") && favoritePoiInfo != null) {
            if (favoritePoiInfo.f18042c == null) {
                Log.e("baidumapsdk", "object or pt can not be null!");
                return false;
            }
            String str2 = favoritePoiInfo.f18041b;
            if (str2 != null && !str2.equals("")) {
                favoritePoiInfo.f18040a = str;
                return f18039b.m17544b(str, C3768a.m16586a(favoritePoiInfo));
            }
            Log.e("baidumapsdk", "poiName can not be null or empty!");
        }
        return false;
    }
}
