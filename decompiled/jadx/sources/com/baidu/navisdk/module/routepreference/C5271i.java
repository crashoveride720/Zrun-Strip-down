package com.baidu.navisdk.module.routepreference;

import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.module.motorbike.logic.calcroute.C5110a;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.routepreference.drivinghabit.C5266a;
import com.baidu.navisdk.module.trucknavi.logic.calcroute.C5348a;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.ArrayList;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5271i {

    /* JADX INFO: renamed from: f */
    private static final String f25751f = "i";

    /* JADX INFO: renamed from: g */
    private static C5271i f25752g;

    /* JADX INFO: renamed from: a */
    private ArrayList<C5272j> f25753a = null;

    /* JADX INFO: renamed from: b */
    private ArrayList<C5272j> f25754b = null;

    /* JADX INFO: renamed from: c */
    private ArrayList<C5272j> f25755c = null;

    /* JADX INFO: renamed from: d */
    public ArrayList<C5266a> f25756d = null;

    /* JADX INFO: renamed from: e */
    private boolean f25757e = false;

    /* JADX INFO: renamed from: f */
    private void m25078f() {
        if (m25077b(BNSettingManager.getLastRouteSearchMCarPrefer(), this.f25753a)) {
            return;
        }
        if ((BNSettingManager.getLastRouteSearchMCarPrefer() & 32) != 0) {
            BNSettingManager.setLastRouteSearchMCarPrefer(33);
            C5265d.m25064i().m25049f(33);
            BNSettingManager.setDefaultRouteSort(33);
        } else {
            BNSettingManager.setLastRouteSearchMCarPrefer(1);
            C5265d.m25064i().m25049f(1);
            BNSettingManager.setDefaultRouteSort(1);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m25079g() {
        int iM23550c = C5114a.m23500p0().m23550c();
        if (m25077b(iM23550c, this.f25753a)) {
            return;
        }
        if ((iM23550c & 32) != 0) {
            C5110a.m23478i().m25049f(33);
            C5114a.m23500p0().m23551c(33);
        } else {
            C5110a.m23478i().m25049f(1);
            C5114a.m23500p0().m23551c(1);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m25080h() {
        int iM25598c = C5352a.m25551m0().m25598c();
        if (m25077b(iM25598c, m25091d())) {
            return;
        }
        if ((iM25598c & 32) != 0) {
            C5348a.m25526i().m25049f(33);
            C5352a.m25551m0().m25599c(33);
        } else {
            C5348a.m25526i().m25049f(1);
            C5352a.m25551m0().m25599c(1);
        }
    }

    /* JADX INFO: renamed from: i */
    public static C5271i m25081i() {
        if (f25752g == null) {
            synchronized (C5271i.class) {
                try {
                    if (f25752g == null) {
                        f25752g = new C5271i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25752g;
    }

    /* JADX INFO: renamed from: j */
    private void m25082j() {
        if (this.f25754b == null) {
            if (C5369b.m25766i().mo21375h()) {
                ArrayList<C5272j> arrayList = new ArrayList<>();
                this.f25754b = arrayList;
                arrayList.add(new C5272j("智能推荐", 1));
                this.f25754b.add(new C5272j("躲避拥堵", 16));
                this.f25754b.add(new C5272j("省钱路线", 1024));
                this.f25754b.add(new C5272j("时间优先", 256));
                this.f25754b.add(new C5272j("高速优先", 512));
                this.f25754b.add(new C5272j("不走高速", 4));
                return;
            }
            ArrayList<C5272j> arrayList2 = new ArrayList<>();
            this.f25754b = arrayList2;
            arrayList2.add(new C5272j("智能推荐", 1));
            this.f25754b.add(new C5272j("躲避拥堵", 16));
            this.f25754b.add(new C5272j("时间优先", 256));
            this.f25754b.add(new C5272j("少收费", 8));
            this.f25754b.add(new C5272j("不走高速", 4));
            this.f25754b.add(new C5272j("高速优先", 512));
        }
    }

    /* JADX INFO: renamed from: k */
    private void m25083k() {
        ArrayList<C5272j> arrayList = new ArrayList<>();
        this.f25755c = arrayList;
        arrayList.add(new C5272j("智能推荐", 1));
        this.f25755c.add(new C5272j("躲避拥堵", 16));
        this.f25755c.add(new C5272j("省钱路线", 1024));
        this.f25755c.add(new C5272j("时间优先", 256));
        this.f25755c.add(new C5272j("高速优先", 512));
        this.f25755c.add(new C5272j("不走高速", 4));
    }

    /* JADX INFO: renamed from: a */
    public boolean m25086a(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("road_sort");
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            jSONObjectOptJSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 1);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("labels");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.f25753a = new ArrayList<>();
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    this.f25753a.add(new C5272j(jSONObject2.getString(AnnotatedPrivateKey.LABEL), jSONObject2.getInt(MapItem.KEY_CLICK_TAG)));
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("truck_labels");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                this.f25755c = new ArrayList<>();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i11);
                    this.f25755c.add(new C5272j(jSONObject3.getString(AnnotatedPrivateKey.LABEL), jSONObject3.getInt(MapItem.KEY_CLICK_TAG)));
                }
            }
            return true;
        } catch (Exception unused) {
            this.f25753a = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25089b(JSONObject jSONObject) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f25751f, "parseDrivingHabitData start jsonObject:" + jSONObject);
        }
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("isShowDrivingHabit")) {
            this.f25757e = jSONObject.optJSONObject("isShowDrivingHabit").optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN) == 1;
        }
        BNSettingManager.setIsShowedDrivingHabitEnter(this.f25757e);
        C5114a.m23500p0().m23588k(this.f25757e);
        if (jSONObject.has("drivingHabits")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("drivingHabits");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            ArrayList<C5266a> arrayList = this.f25756d;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f25756d = new ArrayList<>(length);
            }
            int routeSortDrivingHabitValue = BNSettingManager.getRouteSortDrivingHabitValue();
            int iM23502A = C5114a.m23500p0().m23502A();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                if (jSONObjectOptJSONObject != null) {
                    C5266a c5266a = new C5266a();
                    c5266a.f25720a = jSONObjectOptJSONObject.optString("titleName");
                    c5266a.f25721b = jSONObjectOptJSONObject.optString("titleSummary");
                    c5266a.f25722c = jSONObjectOptJSONObject.optInt("isMultiple") == 1;
                    if (!TextUtils.isEmpty(c5266a.f25720a)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("items");
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            int length2 = jSONArrayOptJSONArray2.length();
                            ArrayList<C5266a.a> arrayList2 = c5266a.f25723d;
                            if (arrayList2 == null) {
                                c5266a.f25723d = new ArrayList<>(length2);
                            } else {
                                arrayList2.clear();
                            }
                            for (int i13 = 0; i13 < length2; i13++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i13);
                                if (jSONObjectOptJSONObject2 != null) {
                                    C5266a.a aVar = new C5266a.a();
                                    aVar.f25724a = jSONObjectOptJSONObject2.optString("name");
                                    aVar.f25725b = jSONObjectOptJSONObject2.optString(ErrorBundle.SUMMARY_ENTRY);
                                    aVar.f25726c = jSONObjectOptJSONObject2.optInt("preferValue");
                                    if (!TextUtils.isEmpty(aVar.f25724a) && aVar.f25726c > 0) {
                                        c5266a.f25723d.add(aVar);
                                        int i14 = aVar.f25726c;
                                        if ((routeSortDrivingHabitValue & i14) == i14) {
                                            i10 |= i14;
                                        }
                                        if ((iM23502A & i14) == i14) {
                                            i11 = i14 | i10;
                                        }
                                    }
                                }
                            }
                        }
                        this.f25756d.add(c5266a);
                    }
                }
            }
            ArrayList<C5266a> arrayList3 = this.f25756d;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (i10 != routeSortDrivingHabitValue) {
                    BNSettingManager.setRouteSortDrivingHabitValue(i10);
                }
                if (i11 != iM23502A) {
                    C5114a.m23500p0().m23606p(i11);
                }
            }
        }
        if (LogUtil.LOGGABLE) {
            String str = f25751f;
            StringBuilder sb2 = new StringBuilder("parseDrivingHabitData done ");
            ArrayList<C5266a> arrayList4 = this.f25756d;
            sb2.append(arrayList4 == null ? "null" : arrayList4.toString());
            LogUtil.m37974e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C5272j> m25090c() {
        if (this.f25753a != null && !C5369b.m25766i().mo21375h()) {
            return this.f25753a;
        }
        m25082j();
        return this.f25754b;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C5272j> m25091d() {
        if (this.f25755c == null) {
            m25083k();
        }
        return this.f25755c;
    }

    /* JADX INFO: renamed from: e */
    public void m25092e() {
    }

    /* JADX INFO: renamed from: a */
    public void m25085a() {
        m25078f();
        m25079g();
        m25080h();
    }

    /* JADX INFO: renamed from: a */
    public String m25084a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f25751f, "getCurrentRouteSortName(), preferValue = " + i10);
        }
        return m25076a(i10, m25081i().m25090c());
    }

    /* JADX INFO: renamed from: a */
    private String m25076a(int i10, ArrayList<C5272j> arrayList) {
        if (arrayList == null) {
            return "";
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C5272j c5272j = arrayList.get(i11);
            if (c5272j != null && (c5272j.f25759b & i10) != 0) {
                return c5272j.f25758a;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public String m25087b() {
        int iMo21370c = C5369b.m25766i().mo21370c();
        if (iMo21370c == 3) {
            return m25088b(C5264c.m25060f(iMo21370c));
        }
        return m25084a(C5264c.m25060f(iMo21370c));
    }

    /* JADX INFO: renamed from: b */
    public String m25088b(int i10) {
        return m25076a(i10, m25081i().m25091d());
    }

    /* JADX INFO: renamed from: b */
    private boolean m25077b(int i10, ArrayList<C5272j> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                C5272j c5272j = arrayList.get(i11);
                if (c5272j != null && (c5272j.f25759b & i10) != 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
