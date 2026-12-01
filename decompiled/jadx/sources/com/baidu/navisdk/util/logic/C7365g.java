package com.baidu.navisdk.util.logic;

import android.content.Context;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7365g {

    /* JADX INFO: renamed from: b */
    private static C7365g f35134b;

    /* JADX INFO: renamed from: a */
    private AbstractC7364f f35135a;

    private C7365g() {
    }

    /* JADX INFO: renamed from: j */
    public static C7365g m38703j() {
        if (f35134b == null) {
            synchronized (C7365g.class) {
                try {
                    if (f35134b == null) {
                        f35134b = new C7365g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35134b;
    }

    /* JADX INFO: renamed from: a */
    public C4906l m38704a() {
        C4906l c4906lM38691a = C7359a.m38638j().m38691a();
        if (c4906lM38691a != null && c4906lM38691a.m22381b()) {
            return c4906lM38691a;
        }
        C4906l c4906lM38691a2 = C7369k.m38753r().m38691a();
        if (c4906lM38691a2 != null) {
            c4906lM38691a2.m22381b();
        }
        return c4906lM38691a2;
    }

    /* JADX INFO: renamed from: b */
    public int m38707b() {
        int i10;
        if (C7359a.m38638j().mo38645g()) {
            i10 = C7359a.m38638j().mo38644f() ? 1 : 2;
        } else {
            i10 = 0;
        }
        if (i10 == 1) {
            return i10;
        }
        if (C7369k.m38753r().mo38645g()) {
            return C7369k.m38753r().mo38644f() ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public GeoPoint m38708c() {
        GeoPoint geoPointMo38675d = C7359a.m38638j().mo38675d();
        if (geoPointMo38675d != null && geoPointMo38675d.isValid()) {
            return geoPointMo38675d;
        }
        GeoPoint geoPointMo38675d2 = C7369k.m38753r().mo38675d();
        if (geoPointMo38675d2 != null) {
            geoPointMo38675d2.isValid();
        }
        return geoPointMo38675d2;
    }

    /* JADX INFO: renamed from: d */
    public C4906l m38709d() {
        AbstractC7364f abstractC7364f = this.f35135a;
        if (abstractC7364f != null) {
            return abstractC7364f.m38691a();
        }
        LogUtil.m37974e("BNLocationManagerProxy", "getNavingCurLocation mNavingLocationManager is null");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public GeoPoint m38710e() {
        AbstractC7364f abstractC7364f = this.f35135a;
        if (abstractC7364f != null) {
            return abstractC7364f.mo38675d();
        }
        LogUtil.m37974e("BNLocationManagerProxy", "getNavingLastValidLocation mNavingLocationManager is null");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m38711f() {
        boolean zMo38644f = C7359a.m38638j().mo38644f();
        return zMo38644f ? zMo38644f : C7369k.m38753r().m38769m();
    }

    /* JADX INFO: renamed from: g */
    public boolean m38712g() {
        if (this.f35135a == null) {
            LogUtil.m37974e("BNLocationManagerProxy", "isMock mNavingLocationManager is null");
            return false;
        }
        if (LogUtil.LOGGABLE) {
            TipTool.onCreateDebugToast(C4665a.m20958c().m20959a(), "触发反作弊：" + this.f35135a.mo38646h());
        }
        return this.f35135a.mo38646h();
    }

    /* JADX INFO: renamed from: h */
    public boolean m38713h() {
        AbstractC7364f abstractC7364f = this.f35135a;
        if (abstractC7364f != null) {
            return abstractC7364f.mo38644f() && this.f35135a.m38691a() != null;
        }
        LogUtil.m37974e("BNLocationManagerProxy", "isNavingLocationValid mNavingLocationManager is null");
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m38714i() {
    }

    /* JADX INFO: renamed from: a */
    public void m38705a(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public void m38706a(AbstractC7364f abstractC7364f) {
        this.f35135a = abstractC7364f;
    }
}
