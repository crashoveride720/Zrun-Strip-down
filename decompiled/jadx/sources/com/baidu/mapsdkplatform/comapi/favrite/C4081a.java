package com.baidu.mapsdkplatform.comapi.favrite;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comjni.map.favorite.NAFavorite;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.favrite.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4081a {

    /* JADX INFO: renamed from: a */
    private static C4081a f20350a;

    /* JADX INFO: renamed from: b */
    private NAFavorite f20351b = null;

    /* JADX INFO: renamed from: c */
    private boolean f20352c = false;

    /* JADX INFO: renamed from: d */
    private boolean f20353d = false;

    /* JADX INFO: renamed from: e */
    private Vector<String> f20354e = null;

    /* JADX INFO: renamed from: f */
    private Vector<String> f20355f = null;

    /* JADX INFO: renamed from: g */
    private boolean f20356g = false;

    /* JADX INFO: renamed from: h */
    private d f20357h;

    /* JADX INFO: renamed from: i */
    private c f20358i;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$b */
    public class b implements Comparator<String> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str2.compareTo(str);
        }
    }

    private C4081a() {
        this.f20357h = new d();
        this.f20358i = new c();
    }

    /* JADX INFO: renamed from: f */
    public static C4081a m17534f() {
        if (f20350a == null) {
            synchronized (C4081a.class) {
                try {
                    if (f20350a == null) {
                        C4081a c4081a = new C4081a();
                        f20350a = c4081a;
                        c4081a.m17535g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f20350a;
    }

    /* JADX INFO: renamed from: g */
    private boolean m17535g() {
        if (this.f20351b == null) {
            NAFavorite nAFavorite = new NAFavorite();
            this.f20351b = nAFavorite;
            if (nAFavorite.m42509b() == 0) {
                this.f20351b = null;
                return false;
            }
            m17536h();
            m17537i();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private void m17536h() {
        this.f20352c = false;
        this.f20353d = false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m17537i() {
        if (this.f20351b == null) {
            return false;
        }
        String str = SysOSUtil.getModuleFileName() + WatchConstant.FAT_FS_ROOT;
        this.f20351b.m42506a(1);
        return this.f20351b.m42508a(str, "fav_poi", "fifo", 10, 501, -1);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m17538j() {
        NAFavorite nAFavorite;
        C4081a c4081a = f20350a;
        return (c4081a == null || (nAFavorite = c4081a.f20351b) == null || !nAFavorite.m42514d()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m17539a(String str, FavSyncPoi favSyncPoi) {
        if (this.f20351b == null) {
            return 0;
        }
        if (str != null && !str.equals("") && favSyncPoi != null) {
            m17536h();
            ArrayList<String> arrayListM17547d = m17547d();
            if ((arrayListM17547d != null ? arrayListM17547d.size() : 0) + 1 > 500) {
                return -2;
            }
            if (arrayListM17547d != null && arrayListM17547d.size() > 0) {
                Iterator<String> it = arrayListM17547d.iterator();
                while (it.hasNext()) {
                    FavSyncPoi favSyncPoiM17542b = m17542b(it.next());
                    if (favSyncPoiM17542b != null && str.equals(favSyncPoiM17542b.f20341b)) {
                        return -1;
                    }
                }
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    favSyncPoi.f20341b = str;
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String str2 = strValueOf + JNISearchConst.LAYER_ID_DIVIDER + favSyncPoi.hashCode();
                    favSyncPoi.f20347h = strValueOf;
                    favSyncPoi.f20340a = str2;
                    jSONObject.put("bdetail", favSyncPoi.f20348i);
                    jSONObject.put("uspoiname", favSyncPoi.f20341b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", favSyncPoi.f20342c.getDoubleX());
                    jSONObject2.put("y", favSyncPoi.f20342c.getDoubleY());
                    jSONObject.put("pt", jSONObject2);
                    jSONObject.put("ncityid", favSyncPoi.f20344e);
                    jSONObject.put("npoitype", favSyncPoi.f20346g);
                    jSONObject.put("uspoiuid", favSyncPoi.f20345f);
                    jSONObject.put("addr", favSyncPoi.f20343d);
                    jSONObject.put("addtimesec", favSyncPoi.f20347h);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Fav_Sync", jSONObject);
                    jSONObject3.put("Fav_Content", favSyncPoi.f20349j);
                    if (!this.f20351b.m42507a(str2, jSONObject3.toString())) {
                        m17538j();
                        return 0;
                    }
                    m17536h();
                    m17538j();
                    return 1;
                } catch (JSONException unused) {
                    m17538j();
                    return 0;
                }
            } catch (Throwable th2) {
                m17538j();
                throw th2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m17544b(String str, FavSyncPoi favSyncPoi) {
        boolean z10 = false;
        if (this.f20351b != null && str != null && !str.equals("") && favSyncPoi != null) {
            if (!m17546c(str)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uspoiname", favSyncPoi.f20341b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", favSyncPoi.f20342c.getDoubleX());
                jSONObject2.put("y", favSyncPoi.f20342c.getDoubleY());
                jSONObject.put("pt", jSONObject2);
                jSONObject.put("ncityid", favSyncPoi.f20344e);
                jSONObject.put("npoitype", favSyncPoi.f20346g);
                jSONObject.put("uspoiuid", favSyncPoi.f20345f);
                jSONObject.put("addr", favSyncPoi.f20343d);
                String strValueOf = String.valueOf(System.currentTimeMillis());
                favSyncPoi.f20347h = strValueOf;
                jSONObject.put("addtimesec", strValueOf);
                jSONObject.put("bdetail", false);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Fav_Sync", jSONObject);
                jSONObject3.put("Fav_Content", favSyncPoi.f20349j);
                m17536h();
                NAFavorite nAFavorite = this.f20351b;
                if (nAFavorite != null && nAFavorite.m42511b(str, jSONObject3.toString())) {
                    z10 = true;
                }
                return z10;
            } catch (JSONException unused) {
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public String m17545c() {
        String strM42504a;
        if (this.f20358i.m17550a() && !this.f20357h.m17563c() && !this.f20357h.m17560b()) {
            return this.f20357h.m17556a();
        }
        this.f20358i.m17554c();
        if (this.f20351b == null) {
            return null;
        }
        ArrayList<String> arrayListM17548e = m17548e();
        JSONObject jSONObject = new JSONObject();
        if (arrayListM17548e != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                int i10 = 0;
                for (String str : arrayListM17548e) {
                    if (str != null && !str.equals("data_version") && (strM42504a = this.f20351b.m42504a(str)) != null && !strM42504a.equals("")) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strM42504a).optJSONObject("Fav_Sync");
                        jSONObjectOptJSONObject.put("key", str);
                        jSONArray.put(i10, jSONObjectOptJSONObject);
                        i10++;
                    }
                }
                if (i10 > 0) {
                    jSONObject.put("favcontents", jSONArray);
                    jSONObject.put("favpoinum", i10);
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        this.f20358i.m17552b();
        this.f20357h.m17558a(jSONObject.toString());
        return this.f20357h.m17556a();
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<String> m17547d() {
        if (this.f20351b == null) {
            return null;
        }
        if (this.f20352c && this.f20354e != null) {
            return new ArrayList<>(this.f20354e);
        }
        try {
            Bundle bundle = new Bundle();
            this.f20351b.m42503a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            Vector<String> vector = this.f20354e;
            if (stringArray != null) {
                if (vector == null) {
                    this.f20354e = new Vector<>();
                } else {
                    vector.clear();
                }
                for (String str : stringArray) {
                    if (!str.equals("data_version")) {
                        this.f20354e.add(str);
                    }
                }
                if (this.f20354e.size() > 0) {
                    try {
                        Collections.sort(this.f20354e, new b());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.f20352c = true;
                }
            } else if (vector != null) {
                vector.clear();
                this.f20354e = null;
            }
            Vector<String> vector2 = this.f20354e;
            if (vector2 == null || vector2.size() == 0) {
                return null;
            }
            return new ArrayList<>(this.f20354e);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<String> m17548e() {
        String strM42504a;
        if (this.f20351b == null) {
            return null;
        }
        if (this.f20353d && this.f20355f != null) {
            return new ArrayList<>(this.f20355f);
        }
        try {
            Bundle bundle = new Bundle();
            this.f20351b.m42503a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            Vector<String> vector = this.f20355f;
            if (stringArray != null) {
                if (vector == null) {
                    this.f20355f = new Vector<>();
                } else {
                    vector.clear();
                }
                for (int i10 = 0; i10 < stringArray.length; i10++) {
                    if (!stringArray[i10].equals("data_version") && (strM42504a = this.f20351b.m42504a(stringArray[i10])) != null && !strM42504a.equals("")) {
                        this.f20355f.add(stringArray[i10]);
                    }
                }
                if (this.f20355f.size() > 0) {
                    try {
                        Collections.sort(this.f20355f, new b());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.f20353d = true;
                }
            } else if (vector != null) {
                vector.clear();
                this.f20355f = null;
            }
            Vector<String> vector2 = this.f20355f;
            if (vector2 != null && !vector2.isEmpty()) {
                return new ArrayList<>(this.f20355f);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$d */
    public class d {

        /* JADX INFO: renamed from: a */
        private String f20363a;

        /* JADX INFO: renamed from: b */
        private long f20364b;

        /* JADX INFO: renamed from: c */
        private long f20365c;

        private d() {
            this.f20364b = 5000L;
            this.f20365c = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m17558a(String str) {
            this.f20363a = str;
            this.f20365c = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m17560b() {
            return TextUtils.isEmpty(this.f20363a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public boolean m17563c() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public String m17556a() {
            return this.f20363a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$c */
    public class c {

        /* JADX INFO: renamed from: a */
        private long f20360a;

        /* JADX INFO: renamed from: b */
        private long f20361b;

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public boolean m17550a() {
            return this.f20361b - this.f20360a > 1000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m17552b() {
            this.f20361b = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m17554c() {
            this.f20360a = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m17546c(String str) {
        return (this.f20351b == null || str == null || str.equals("") || !this.f20351b.m42510b(str)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public FavSyncPoi m17542b(String str) {
        if (this.f20351b != null && str != null && !str.equals("")) {
            try {
                if (!m17546c(str)) {
                    return null;
                }
                FavSyncPoi favSyncPoi = new FavSyncPoi();
                String strM42504a = this.f20351b.m42504a(str);
                if (strM42504a != null && !strM42504a.equals("")) {
                    JSONObject jSONObject = new JSONObject(strM42504a);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Fav_Sync");
                    String strOptString = jSONObject.optString("Fav_Content");
                    favSyncPoi.f20341b = jSONObjectOptJSONObject.optString("uspoiname");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pt");
                    favSyncPoi.f20342c = new Point(jSONObjectOptJSONObject2.optInt("x"), jSONObjectOptJSONObject2.optInt("y"));
                    favSyncPoi.f20344e = jSONObjectOptJSONObject.optString("ncityid");
                    favSyncPoi.f20345f = jSONObjectOptJSONObject.optString("uspoiuid");
                    favSyncPoi.f20346g = jSONObjectOptJSONObject.optInt("npoitype");
                    favSyncPoi.f20343d = jSONObjectOptJSONObject.optString("addr");
                    favSyncPoi.f20347h = jSONObjectOptJSONObject.optString("addtimesec");
                    favSyncPoi.f20348i = jSONObjectOptJSONObject.optBoolean("bdetail");
                    favSyncPoi.f20349j = strOptString;
                    favSyncPoi.f20340a = str;
                    return favSyncPoi;
                }
                return null;
            } catch (NullPointerException e10) {
                e10.printStackTrace();
            } catch (JSONException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m17543b() {
        C4081a c4081a = f20350a;
        if (c4081a != null) {
            NAFavorite nAFavorite = c4081a.f20351b;
            if (nAFavorite != null) {
                nAFavorite.m42512c();
                f20350a.f20351b = null;
            }
            f20350a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m17541a(String str) {
        if (this.f20351b == null) {
            return false;
        }
        if (str != null && !str.equals("")) {
            if (!m17546c(str)) {
                return false;
            }
            m17536h();
            return this.f20351b.m42513c(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m17540a() {
        if (this.f20351b == null) {
            return false;
        }
        m17536h();
        boolean zM42505a = this.f20351b.m42505a();
        m17538j();
        return zM42505a;
    }
}
