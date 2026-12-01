package com.baidu.navisdk.module.motorbike.logic.plate;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.motorbike.logic.calcroute.C5110a;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.logic.plate.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5112b implements InterfaceC5111a {

    /* JADX INFO: renamed from: a */
    private C5113c f24636a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.logic.plate.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5112b f24637a = new C5112b();
    }

    private C5112b() {
        this.f24636a = new C5113c();
        m23493e();
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC5111a m23492d() {
        return b.f24637a;
    }

    /* JADX INFO: renamed from: e */
    private void m23493e() {
        this.f24636a.setPlateInfo(C5114a.m23500p0().m23611r());
        this.f24636a.f24638a = C5114a.m23500p0().m23616t();
        this.f24636a.f24639b = C5114a.m23500p0().m23602o();
        this.f24636a.f24640c = C5114a.m23500p0().m23614s();
    }

    /* JADX INFO: renamed from: f */
    private void m23494f() {
        C5114a c5114aM23500p0 = C5114a.m23500p0();
        String plate = this.f24636a.getPlate();
        C5113c c5113c = this.f24636a;
        c5114aM23500p0.m23538a(plate, c5113c.f24638a, c5113c.f24639b, c5113c.f24640c);
    }

    /* JADX INFO: renamed from: g */
    private void m23495g() {
        Bundle bundleM20963A = C4666b.m20963A();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorPlateManager", "syncPlateFromCarOwner: " + bundleM20963A);
        }
        if (bundleM20963A == null) {
            m23493e();
            return;
        }
        C5113c c5113c = new C5113c(bundleM20963A);
        String plate = this.f24636a.getPlate();
        if (!this.f24636a.equals(c5113c)) {
            this.f24636a.m23498a(c5113c);
            m23494f();
        }
        if (!TextUtils.isEmpty(this.f24636a.getPlate())) {
            if (C5110a.m23478i().mo23487g()) {
                return;
            }
            C5114a.m23500p0().m23604o(true);
            C5110a.m23478i().m25043a(32, true);
            return;
        }
        C5114a.m23500p0().m23604o(false);
        C5110a.m23478i().m25043a(32, false);
        if (TextUtils.isEmpty(plate)) {
            return;
        }
        C5114a.m23500p0().m23586k(0);
    }

    @Override // com.baidu.navisdk.module.motorbike.logic.plate.InterfaceC5111a
    /* JADX INFO: renamed from: a */
    public String mo23489a() {
        m23495g();
        return this.f24636a.getPlate();
    }

    @Override // com.baidu.navisdk.module.motorbike.logic.plate.InterfaceC5111a
    /* JADX INFO: renamed from: b */
    public C5113c mo23490b() {
        m23495g();
        return this.f24636a;
    }

    @Override // com.baidu.navisdk.module.motorbike.logic.plate.InterfaceC5111a
    /* JADX INFO: renamed from: c */
    public int mo23491c() {
        int i10 = this.f24636a.f24639b;
        if (i10 == 1) {
            return 1;
        }
        return i10 == 0 ? 0 : -1;
    }
}
