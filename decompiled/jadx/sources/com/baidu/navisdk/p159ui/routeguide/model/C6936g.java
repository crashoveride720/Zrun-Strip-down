package com.baidu.navisdk.p159ui.routeguide.model;

import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.pronavi.data.model.C5475p;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.g */
/* JADX INFO: loaded from: classes3.dex */
public class C6936g {

    /* JADX INFO: renamed from: f */
    private static C6936g f33634f = null;

    /* JADX INFO: renamed from: g */
    public static boolean f33635g = false;

    /* JADX INFO: renamed from: a */
    public boolean f33636a = true;

    /* JADX INFO: renamed from: b */
    private String f33637b = RouteGuideParams.NavState.NAV_STATE_NAVING;

    /* JADX INFO: renamed from: c */
    private C5978b f33638c = null;

    /* JADX INFO: renamed from: d */
    private boolean f33639d = false;

    /* JADX INFO: renamed from: e */
    public int f33640e = -1;

    /* JADX INFO: renamed from: g */
    public static C6936g m36525g() {
        if (f33634f == null) {
            f33634f = new C6936g();
        }
        return f33634f;
    }

    /* JADX INFO: renamed from: a */
    public boolean m36530a() {
        C5475p c5475p;
        C5978b c5978b = this.f33638c;
        if (c5978b == null || (c5475p = (C5475p) c5978b.m25968b(C5475p.class)) == null) {
            return false;
        }
        return Boolean.TRUE.equals(c5475p.m26575b().getValue());
    }

    /* JADX INFO: renamed from: b */
    public void m36532b(boolean z10) {
        C5475p c5475p;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGControlPanelModel", "updateFullviewState: " + z10);
        }
        if (z10) {
            ProNaviStatItem.m38884L().m38895D();
        } else {
            ProNaviStatItem.m38884L().m38892A();
        }
        C5978b c5978b = this.f33638c;
        if (c5978b == null || (c5475p = (C5475p) c5978b.m25968b(C5475p.class)) == null) {
            return;
        }
        c5475p.m26574a(z10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m36533c() {
        return RouteGuideParams.NavState.NAV_STATE_NAVING.equals(this.f33637b);
    }

    /* JADX INFO: renamed from: d */
    public boolean m36534d() {
        return this.f33639d;
    }

    /* JADX INFO: renamed from: e */
    public void m36535e() {
        LogUtil.m37974e("RGControlPanelModel", "reset");
        m36536f();
        this.f33637b = RouteGuideParams.NavState.NAV_STATE_NAVING;
    }

    /* JADX INFO: renamed from: f */
    public void m36536f() {
        this.f33640e = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m36527a(C5978b c5978b) {
        this.f33638c = c5978b;
    }

    /* JADX INFO: renamed from: a */
    public void m36526a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public void m36528a(String str) {
        this.f33637b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m36529a(boolean z10) {
        this.f33639d = z10;
    }

    /* JADX INFO: renamed from: b */
    public String m36531b() {
        return this.f33637b;
    }
}
