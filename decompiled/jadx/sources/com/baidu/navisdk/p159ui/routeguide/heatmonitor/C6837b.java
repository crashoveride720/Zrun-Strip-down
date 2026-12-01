package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4672a;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6837b {

    /* JADX INFO: renamed from: a */
    private C6841f f32463a;

    /* JADX INFO: renamed from: b */
    private C6840e f32464b;

    public C6837b() {
        m35026e();
        m35025d();
        m35029a();
    }

    /* JADX INFO: renamed from: d */
    private void m35025d() {
        String strM23102a = C5032a.m23099b().m23102a("heat_monitor_heat_level_data", "");
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHMDataRepository", "updateHeatLevelModel(), jsonStr = " + strM23102a);
        }
        if (TextUtils.isEmpty(strM23102a)) {
            this.f32464b = C6840e.m35051b();
        } else {
            this.f32464b = C6840e.m35049a(strM23102a);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m35026e() {
        C6841f c6841fM35028g = m35028g();
        C6841f c6841fM35027f = m35027f();
        if (c6841fM35027f != null) {
            c6841fM35028g = c6841fM35027f;
        }
        this.f32463a = c6841fM35028g;
    }

    /* JADX INFO: renamed from: f */
    private C6841f m35027f() {
        Bundle bundleMo21132f;
        InterfaceC4672a interfaceC4672aM21148a = C4678c.m21147p().m21148a();
        if (interfaceC4672aM21148a == null || (bundleMo21132f = interfaceC4672aM21148a.mo21132f(13)) == null || !bundleMo21132f.containsKey("strContentJson")) {
            return null;
        }
        String string = bundleMo21132f.getString("strContentJson", "");
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHMDataRepository", "updateModelFromABTest(), json = " + string);
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        C6841f c6841fM35057a = C6841f.m35057a(string);
        if (c6841fM35057a != null) {
            c6841fM35057a.m35060a(EnumC6836a.ABTEST);
        }
        return c6841fM35057a;
    }

    /* JADX INFO: renamed from: g */
    private C6841f m35028g() {
        String strM23102a = C5032a.m23099b().m23102a("heat_monitor_data", "");
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHMDataRepository", "updateModelFromClound(), jsonStr = " + strM23102a);
        }
        if (TextUtils.isEmpty(strM23102a)) {
            return null;
        }
        C6841f c6841fM35057a = C6841f.m35057a(strM23102a);
        if (c6841fM35057a != null) {
            c6841fM35057a.m35060a(EnumC6836a.CLOUND);
        }
        return c6841fM35057a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m35029a() {
        EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHMDataRepository", "check(), mModel = " + this.f32463a + " mHeatLevelModel = " + this.f32464b);
        }
        return (this.f32463a == null || this.f32464b == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public C6840e m35030b() {
        return this.f32464b;
    }

    /* JADX INFO: renamed from: c */
    public C6841f m35031c() {
        return this.f32463a;
    }
}
