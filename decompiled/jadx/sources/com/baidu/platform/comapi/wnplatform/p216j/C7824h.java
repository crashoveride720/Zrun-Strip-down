package com.baidu.platform.comapi.wnplatform.p216j;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.bikenavi.params.BikeNaviLaunchParam;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.walknavi.params.WalkNaviLaunchParam;
import com.baidu.mapsdkplatform.comapi.map.MessageCenter;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.C7834c;
import com.baidu.platform.comapi.wnplatform.model.C7842j;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p210e.C7804e;
import com.baidu.platform.comapi.wnplatform.p210e.InterfaceC7800a;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7824h extends AbstractC7698a {

    /* JADX INFO: renamed from: c */
    private List<InterfaceC7821e> f38124c;

    /* JADX INFO: renamed from: d */
    private List<InterfaceC7818b> f38125d;

    /* JADX INFO: renamed from: e */
    private List<InterfaceC7822f> f38126e;

    /* JADX INFO: renamed from: j */
    private Handler f38131j;

    /* JADX INFO: renamed from: a */
    private InterfaceC7822f f38122a = null;

    /* JADX INFO: renamed from: b */
    private InterfaceC7820d f38123b = null;

    /* JADX INFO: renamed from: f */
    private Object f38127f = new Object();

    /* JADX INFO: renamed from: g */
    private int f38128g = 1;

    /* JADX INFO: renamed from: h */
    private int f38129h = 0;

    /* JADX INFO: renamed from: i */
    private boolean f38130i = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.h$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        @SuppressLint({"HandlerLeak"})
        public void handleMessage(Message message) {
            C7799a.m42018b("WRoutePlaner", "msg.arg1" + message.arg1 + "; msg.what" + message.what);
            int i10 = message.what;
            if (i10 == 4099) {
                int i11 = message.arg1;
                int i12 = message.arg2;
                if (i11 == 0) {
                    Bundle bundle = new Bundle();
                    if (C7699b.m41013m().m41116r().m41965l(bundle)) {
                        C7842j.m42232a().m42233a(message.what, 0, 0, bundle);
                    }
                }
                if (i11 == 0 && WorkModeConfig.m41893b().m41900d()) {
                    if (C7699b.m41013m().m41096f().m42185a(C7824h.this.m42139c())) {
                        C7834c c7834cM41096f = C7699b.m41013m().m41096f();
                        C7824h c7824h = C7824h.this;
                        c7834cM41096f.m42183a(c7824h.m42122c(c7824h.f38128g), C7824h.this.f38128g);
                        C7699b.m41013m().m41096f().m42184a(C7699b.m41013m().m41116r().m41967m());
                    }
                    C7824h.this.m42126d(0);
                }
                if (i12 == 1 || i12 == 0) {
                    if (i11 != 0) {
                        C7824h.this.m42117a(2, i11);
                        if (C7824h.this.f38123b != null) {
                            C7824h.this.f38123b.m42100a(i11);
                            return;
                        }
                        return;
                    }
                    if (C7699b.m41013m().m41096f().m42185a(C7824h.this.m42139c()) || C7699b.m41013m().m41026M() != null) {
                        C7834c c7834cM41096f2 = C7699b.m41013m().m41096f();
                        C7824h c7824h2 = C7824h.this;
                        c7834cM41096f2.m42183a(c7824h2.m42122c(c7824h2.f38128g), C7824h.this.f38128g);
                        C7699b.m41013m().m41096f().m42184a(C7699b.m41013m().m41116r().m41967m());
                    }
                    C7824h.this.m42126d(1);
                    if (C7824h.this.f38123b != null) {
                        C7824h.this.f38123b.m42099a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i10 == 2008) {
                if (WorkModeConfig.m41893b().m41906j() && C7824h.this.f38124c != null && !C7824h.this.f38124c.isEmpty() && !C7699b.m41013m().m41029Q()) {
                    boolean zM42185a = C7699b.m41013m().m41096f().m42185a(C7824h.this.m42135b());
                    C7824h c7824h3 = C7824h.this;
                    if (zM42185a) {
                        c7824h3.f38130i = true;
                        Iterator it = C7824h.this.f38124c.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC7821e) it.next()).mo17197b();
                        }
                    } else {
                        c7824h3.f38130i = false;
                        Iterator it2 = C7824h.this.f38124c.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC7821e) it2.next()).mo17196a(message.arg1);
                        }
                    }
                }
                if (!WorkModeConfig.m41893b().m41901e() || C7824h.this.f38125d == null || C7824h.this.f38125d.isEmpty() || C7699b.m41013m().m41029Q()) {
                    return;
                }
                boolean zM42185a2 = C7699b.m41013m().m41096f().m42185a(C7824h.this.m42135b());
                C7824h c7824h4 = C7824h.this;
                if (zM42185a2) {
                    c7824h4.f38130i = true;
                    Iterator it3 = C7824h.this.f38125d.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC7818b) it3.next()).mo16511b();
                    }
                    return;
                }
                c7824h4.f38130i = false;
                Iterator it4 = C7824h.this.f38125d.iterator();
                while (it4.hasNext()) {
                    ((InterfaceC7818b) it4.next()).mo16510a(message.arg1);
                }
            }
        }
    }

    public C7824h() {
        a aVar = new a();
        this.f38131j = aVar;
        MessageCenter.registMessage(2008, aVar);
        MessageCenter.registMessage(4099, this.f38131j);
        m42125d();
    }

    /* JADX INFO: renamed from: a */
    private String m42115a(BikeNaviLaunchParam bikeNaviLaunchParam, MapLanguage mapLanguage) {
        int i10;
        String str;
        C7804e c7804e = new C7804e();
        c7804e.m42030a(C11807bt.f67003N, MapLanguage.ENGLISH == mapLanguage ? "en" : "cn");
        c7804e.m42030a("qt", "cycleplan");
        c7804e.m42030a("ie", DataUtil.UTF8);
        c7804e.m42030a("sn", bikeNaviLaunchParam.getStartNodeInfo().toQuery());
        c7804e.m42030a("en", bikeNaviLaunchParam.getEndNodeInfo().toQuery());
        c7804e.m42029a("vehicle", bikeNaviLaunchParam.getVehicle());
        try {
            i10 = Integer.parseInt(bikeNaviLaunchParam.mRoadPrefer, 0);
        } catch (Exception unused) {
            i10 = 0;
        }
        c7804e.m42029a("road_prefer", i10);
        c7804e.m42029a("mt_rt", -1);
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < bikeNaviLaunchParam.getViaNodes().size(); i11++) {
            try {
                jSONArray.put(new JSONObject(bikeNaviLaunchParam.getViaNodes().get(i11).toQuery()));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        if (jSONArray.length() != 0) {
            c7804e.m42030a("wp", jSONArray.toString());
        }
        int cityCode = bikeNaviLaunchParam.getStartNodeInfo().getCityCode();
        if (cityCode != -1) {
            c7804e.m42029a("sc", cityCode);
        }
        WLocData wLocDataM42004b = C7699b.m41013m().m41114p().m42004b();
        if (wLocDataM42004b != null && (str = wLocDataM42004b.cityCode) != null && !str.isEmpty()) {
            c7804e.m42030a(C11807bt.f67028aL, str);
        }
        int cityCode2 = bikeNaviLaunchParam.getEndNodeInfo().getCityCode();
        if (cityCode2 != -1) {
            c7804e.m42029a("ec", cityCode2);
        }
        c7804e.m42029a("version", 6);
        c7804e.m42030a("rp_format", "pb");
        c7804e.m42029a("from_navi", 0);
        c7804e.m42029a("spath_type", 1);
        if (PermissionUtils.getInstance().isIndoorNaviAuthorized()) {
            c7804e.m42029a("with_indoor_navi", 1);
        }
        c7804e.m42029a("wb_ver", 1);
        c7804e.m42032a(14);
        c7804e.m42031a(true);
        c7804e.m42034b(false);
        c7804e.m42027a(C7804e.a.PROTOBUF);
        c7804e.m42028a(C7804e.b.GET);
        c7804e.m42033b(219);
        return c7804e.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public Bundle m42122c(int i10) {
        return C7699b.m41013m().m41116r().m41946f(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m42126d(int i10) {
        m42117a(i10, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m42138b(InterfaceC7822f interfaceC7822f) {
        synchronized (this.f38127f) {
            try {
                List<InterfaceC7822f> list = this.f38126e;
                if (list != null && list.size() > 0) {
                    this.f38126e.remove(interfaceC7822f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m42140e() {
        C7699b.m41013m().m41116r().m41977w();
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        MessageCenter.unregistMessage(4099, this.f38131j);
        MessageCenter.unregistMessage(2008, this.f38131j);
        this.f38122a = null;
        this.f38126e = null;
        this.f38123b = null;
        this.f38130i = false;
        this.f38131j = null;
    }

    /* JADX INFO: renamed from: d */
    private void m42125d() {
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC7800a m42139c() {
        return C7699b.m41013m().m41116r().m41963l();
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC7800a m42135b() {
        if (this.f38129h != 0) {
            return C7699b.m41013m().m41116r().m41940d(this.f38129h);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m42137b(InterfaceC7821e interfaceC7821e) {
        List<InterfaceC7821e> list = this.f38124c;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f38124c.remove(interfaceC7821e);
    }

    /* JADX INFO: renamed from: b */
    public void m42136b(InterfaceC7818b interfaceC7818b) {
        List<InterfaceC7818b> list = this.f38125d;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f38125d.remove(interfaceC7818b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m42117a(int i10, int i11) {
        synchronized (this.f38127f) {
            try {
                List<InterfaceC7822f> list = this.f38126e;
                if (list != null && list.size() > 0) {
                    for (InterfaceC7822f interfaceC7822f : new ArrayList(this.f38126e)) {
                        if (i10 == 0) {
                            interfaceC7822f.mo16549a();
                        } else if (i10 == 1) {
                            interfaceC7822f.onRoutePlanSuccess();
                        } else if (i10 == 2) {
                            interfaceC7822f.mo16550a(i11);
                        } else if (i10 == 3) {
                            interfaceC7822f.onRoutePlanStart();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42132a(InterfaceC7822f interfaceC7822f) {
        if (interfaceC7822f != null) {
            if (this.f38126e == null) {
                this.f38126e = new ArrayList();
            }
            if (this.f38126e.contains(interfaceC7822f)) {
                return;
            }
            this.f38126e.add(interfaceC7822f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42131a(InterfaceC7821e interfaceC7821e) {
        if (interfaceC7821e != null) {
            if (this.f38124c == null) {
                this.f38124c = new ArrayList();
            }
            if (this.f38124c.contains(interfaceC7821e)) {
                return;
            }
            this.f38124c.add(interfaceC7821e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42130a(InterfaceC7818b interfaceC7818b) {
        if (interfaceC7818b != null) {
            if (this.f38125d == null) {
                this.f38125d = new ArrayList();
            }
            if (this.f38125d.contains(interfaceC7818b)) {
                return;
            }
            this.f38125d.add(interfaceC7818b);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42133a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, String[] strArr) {
        return C7699b.m41013m().m41116r().m41929a(iArr, iArr2, iArr3, iArr4, strArr);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42134a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, String[] strArr, String[] strArr2, String[] strArr3) {
        return C7699b.m41013m().m41116r().m41930a(iArr, iArr2, iArr3, iArr4, strArr, strArr2, strArr3);
    }

    /* JADX INFO: renamed from: a */
    public int m42127a(int i10, int i11, int i12, int i13, byte[] bArr, MapLanguage mapLanguage, String str) {
        m42126d(3);
        return C7699b.m41013m().m41116r().m41917a(i10, i11, i12, i13, bArr, mapLanguage, str);
    }

    /* JADX INFO: renamed from: a */
    public int m42129a(WalkNaviLaunchParam walkNaviLaunchParam) {
        List<InterfaceC7821e> list = this.f38124c;
        if (list != null && !list.isEmpty()) {
            Iterator<InterfaceC7821e> it = this.f38124c.iterator();
            while (it.hasNext()) {
                it.next().mo17195a();
            }
        }
        MapLanguage languageType = MapLanguage.CHINESE;
        EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
        if (engineOptionsM41106i != null && engineOptionsM41106i.getLanguageType() != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        this.f38129h = C7699b.m41013m().m41116r().m41918a(m42116a(walkNaviLaunchParam, languageType));
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m42128a(BikeNaviLaunchParam bikeNaviLaunchParam) {
        List<InterfaceC7818b> list = this.f38125d;
        if (list != null && !list.isEmpty()) {
            Iterator<InterfaceC7818b> it = this.f38125d.iterator();
            while (it.hasNext()) {
                it.next().mo16509a();
            }
        }
        MapLanguage languageType = MapLanguage.CHINESE;
        EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
        if (engineOptionsM41106i != null && engineOptionsM41106i.getLanguageType() != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        this.f38129h = C7699b.m41013m().m41116r().m41918a(m42115a(bikeNaviLaunchParam, languageType));
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private String m42116a(WalkNaviLaunchParam walkNaviLaunchParam, MapLanguage mapLanguage) {
        String str;
        C7804e c7804e = new C7804e();
        c7804e.m42030a(C11807bt.f67003N, MapLanguage.ENGLISH == mapLanguage ? "en" : "cn");
        c7804e.m42030a("qt", "walkplan");
        c7804e.m42030a("sn", walkNaviLaunchParam.getStartNodeInfo().toQuery());
        c7804e.m42030a("en", walkNaviLaunchParam.getEndNodeInfo().toQuery());
        c7804e.m42029a("run", 0);
        c7804e.m42029a("mt_rt", -1);
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < walkNaviLaunchParam.getViaNodes().size(); i10++) {
            try {
                jSONArray.put(new JSONObject(walkNaviLaunchParam.getViaNodes().get(i10).toQuery()));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        if (jSONArray.length() != 0) {
            c7804e.m42030a("wp", jSONArray.toString());
        }
        int citycode = walkNaviLaunchParam.getStartNodeInfo().getCitycode();
        if (citycode != -1) {
            c7804e.m42029a("sc", citycode);
        }
        WLocData wLocDataM42004b = C7699b.m41013m().m41114p().m42004b();
        if (wLocDataM42004b != null && (str = wLocDataM42004b.cityCode) != null && !str.isEmpty()) {
            c7804e.m42030a(C11807bt.f67028aL, str);
        }
        int citycode2 = walkNaviLaunchParam.getEndNodeInfo().getCitycode();
        if (citycode2 != -1) {
            c7804e.m42029a("ec", citycode2);
        }
        c7804e.m42029a("version", 6);
        c7804e.m42030a("rp_format", "pb");
        c7804e.m42029a("from_navi", 0);
        c7804e.m42029a("spath_type", 1);
        if (PermissionUtils.getInstance().isIndoorNaviAuthorized()) {
            c7804e.m42029a("with_indoor_navi", 1);
        }
        c7804e.m42032a(13);
        c7804e.m42031a(true);
        c7804e.m42034b(false);
        c7804e.m42027a(C7804e.a.PROTOBUF);
        c7804e.m42028a(C7804e.b.GET);
        c7804e.m42033b(208);
        return c7804e.toString();
    }
}
