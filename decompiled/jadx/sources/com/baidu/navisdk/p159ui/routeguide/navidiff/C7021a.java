package com.baidu.navisdk.p159ui.routeguide.navidiff;

import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navidiff.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7021a implements InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private int f34140a = 1;

    /* JADX INFO: renamed from: a */
    public boolean m37349a(int i10) {
        return C5264c.m25053a(this.f34140a, i10);
    }

    /* JADX INFO: renamed from: b */
    public int m37350b() {
        return C5264c.m25054b(this.f34140a);
    }

    /* JADX INFO: renamed from: c */
    public String m37352c() {
        return C5264c.m25056c(this.f34140a);
    }

    /* JADX INFO: renamed from: d */
    public void m37355d(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorBNDifferentController", "updateVehicle vehicle: " + i10);
        }
        if (i10 != this.f34140a) {
            this.f34140a = i10;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m37356e() {
        return C5264c.m25062h(this.f34140a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m37357f() {
        return this.f34140a == 2;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37358g() {
        return this.f34140a == 3;
    }

    /* JADX INFO: renamed from: h */
    public void m37359h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorBNDifferentController", "reset mVehicle:" + this.f34140a);
        }
        if (this.f34140a != 1) {
            this.f34140a = 1;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m37360i() {
        C5264c.m25063i(this.f34140a);
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    /* JADX INFO: renamed from: a */
    public int m37348a() {
        return C5264c.m25051a(this.f34140a);
    }

    /* JADX INFO: renamed from: b */
    public void m37351b(int i10) {
        C5264c.m25055b(this.f34140a, i10);
    }

    /* JADX INFO: renamed from: c */
    public void m37353c(int i10) {
        C5264c.m25057c(this.f34140a, i10);
    }

    /* JADX INFO: renamed from: d */
    public int m37354d() {
        return C5264c.m25059e(this.f34140a);
    }
}
