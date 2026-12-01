package com.baidu.navisdk.module.trucknavi.logic.plate;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.trucknavi.logic.calcroute.C5348a;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.logic.plate.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5350b implements InterfaceC5349a {

    /* JADX INFO: renamed from: b */
    static String f26149b;

    /* JADX INFO: renamed from: a */
    private C5351c f26150a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.logic.plate.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5350b f26151a = new C5350b();
    }

    private C5350b() {
        C5351c c5351c = new C5351c();
        this.f26150a = c5351c;
        c5351c.m25544a(C5352a.m25551m0().m25673z());
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC5349a m25536f() {
        return b.f26151a;
    }

    /* JADX INFO: renamed from: g */
    private void m25537g() {
        String str = f26149b;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TruckPlateManager", "getPlateFromLocal-> " + str);
        }
        if (C7283p0.m38228d(str)) {
            return;
        }
        this.f26150a.m25547a(str);
    }

    /* JADX INFO: renamed from: h */
    private void m25538h() {
        String vehicleInfoJsonStr = this.f26150a.getVehicleInfoJsonStr();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TruckPlateManager", "setPlateToLocal-> " + vehicleInfoJsonStr);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m25539i() {
        Bundle bundleM20972J = C4666b.m20972J();
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("syncPlateFromCarOwner-> bundle：");
            sb2.append(bundleM20972J == null ? null : bundleM20972J.toString());
            LogUtil.m37974e("TruckPlateManager", sb2.toString());
        }
        if (bundleM20972J == null) {
            m25537g();
            return;
        }
        C5351c c5351c = new C5351c(bundleM20972J);
        if (!this.f26150a.equals(c5351c)) {
            this.f26150a.m25546a(c5351c);
            m25538h();
        }
        if (TextUtils.isEmpty(this.f26150a.getPlate())) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("TruckPlateManager", "syncPlateFromCarOwner-> plate == null!");
            }
        } else {
            C5352a.m25551m0().m25654q(0);
            C5352a.m25551m0().m25643m(true);
            C5348a.m25526i().m25043a(32, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25540a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("TruckPlateManager", "setFuncOn-> value=" + i10);
        }
        C5352a.m25551m0().m25651p(i10);
        this.f26150a.m25544a(i10);
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: b */
    public void mo25532b(boolean z10) {
        int iM25673z = C5352a.m25551m0().m25673z();
        m25540a(z10 ? iM25673z & 2 : iM25673z | 1);
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: c */
    public int mo25533c() {
        int i10 = this.f26150a.f26154c;
        if (i10 == 3) {
            return 1;
        }
        return i10 == 1 ? 0 : -1;
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: d */
    public boolean mo25534d() {
        return (C5352a.m25551m0().m25673z() & 1) != 1;
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: e */
    public boolean mo25535e() {
        return (C5352a.m25551m0().m25673z() & 2) != 2;
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: b */
    public C5351c mo25531b() {
        m25539i();
        return this.f26150a;
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: a */
    public String mo25529a() {
        m25539i();
        return this.f26150a.getPlate();
    }

    /* JADX INFO: renamed from: a */
    public void m25541a(String str) {
        if (C7283p0.m38228d(str)) {
            return;
        }
        f26149b = str;
        this.f26150a.m25547a(str);
    }

    @Override // com.baidu.navisdk.module.trucknavi.logic.plate.InterfaceC5349a
    /* JADX INFO: renamed from: a */
    public void mo25530a(boolean z10) {
        int iM25673z = C5352a.m25551m0().m25673z();
        m25540a(z10 ? iM25673z & 1 : iM25673z | 2);
    }
}
