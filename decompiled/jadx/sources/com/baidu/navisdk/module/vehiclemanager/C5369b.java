package com.baidu.navisdk.module.vehiclemanager;

import com.baidu.navisdk.framework.interfaces.InterfaceC4739u;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.C3050d0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5369b implements InterfaceC4739u {

    /* JADX INFO: renamed from: a */
    private int f26249a;

    /* JADX INFO: renamed from: b */
    private int f26250b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final InterfaceC4739u f26251a = new C5369b();
    }

    private C5369b() {
        this.f26249a = 1;
        this.f26250b = 0;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC4739u m25766i() {
        return b.f26251a;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: a */
    public void mo21368a(int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNVehicleManager", "updateVehicle(), current mVehicle = " + this.f26249a + ", set vehicle = " + i10 + ",mSubVehicle = " + this.f26250b + ", set subVehicle = " + i11 + ",source:" + C5368a.m25763a(i12));
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                C3050d0.m13405a("BNVehicleManager updateVehicle vehicle value(%d) exception", new Object[]{Integer.valueOf(i10)});
                return;
            }
        }
        this.f26249a = i10;
        this.f26250b = i11;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: b */
    public String mo21369b() {
        int i10 = this.f26249a;
        if (i10 == 2) {
            return "motor";
        }
        return i10 == 3 ? "truck" : "car";
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: c */
    public int mo21370c() {
        return this.f26249a;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: d */
    public boolean mo21371d() {
        return this.f26249a == 2;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: e */
    public boolean mo21372e() {
        return this.f26249a == 1 && this.f26250b == 0;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: f */
    public boolean mo21373f() {
        return this.f26249a == 1;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: g */
    public boolean mo21374g() {
        return this.f26249a == 1 && this.f26250b == 1;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: h */
    public boolean mo21375h() {
        return this.f26249a == 3;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4739u
    /* JADX INFO: renamed from: a */
    public int mo21367a() {
        return this.f26250b;
    }
}
