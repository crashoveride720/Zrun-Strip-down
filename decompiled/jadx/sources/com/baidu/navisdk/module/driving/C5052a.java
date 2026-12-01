package com.baidu.navisdk.module.driving;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.listeners.InterfaceC4856a;
import com.baidu.navisdk.model.datastruct.C4871a;
import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.driving.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5052a {

    /* JADX INFO: renamed from: a */
    private final C4871a f24451a = new C4871a();

    /* JADX INFO: renamed from: b */
    private InterfaceC4856a f24452b;

    /* JADX INFO: renamed from: c */
    private C7291t0 f24453c;

    /* JADX INFO: renamed from: d */
    private C7291t0.b f24454d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.driving.a$a */
    public class a implements C7291t0.b {
        public a() {
        }

        @Override // com.baidu.navisdk.util.common.C7291t0.b
        public void onTick(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNDrivingDistanceTimeSe", "onTick: " + i10);
            }
            C5052a.this.m23278e();
            if (C5052a.this.f24452b != null) {
                C5052a.this.f24452b.mo21942a(C5052a.this.f24451a);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m23277d() {
        if (this.f24454d == null) {
            this.f24454d = new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m23278e() {
        Bundle bundle = new Bundle();
        boolean routeDrivingInfo = BNRouteGuider.getInstance().getRouteDrivingInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNDrivingDistanceTimeSe", "getRouteDrivingInfo: " + routeDrivingInfo + SystemInfoUtil.COMMA + bundle);
        }
        if (bundle.containsKey("distance")) {
            long j10 = bundle.getLong("distance", this.f24451a.f23038a);
            if (j10 >= 0) {
                this.f24451a.f23038a = (int) j10;
            }
        }
        if (bundle.containsKey("time")) {
            long j11 = bundle.getLong("time", this.f24451a.f23039b);
            if (j11 >= 0) {
                this.f24451a.f23039b = j11;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23280a(long j10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNDrivingDistanceTimeSe", "startLoopUpdate: " + j10);
        }
        m23284c();
        if (this.f24453c == null) {
            this.f24453c = new C7291t0("BNDriveDistance-UT");
        }
        m23277d();
        this.f24453c.m38303a(j10);
        this.f24453c.m38304a(this.f24454d);
        this.f24453c.m38302a(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public C4871a m23282b() {
        m23278e();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNDrivingDistanceTimeSe", "getLatestData: " + this.f24451a);
        }
        return this.f24451a;
    }

    /* JADX INFO: renamed from: c */
    public void m23284c() {
        C7291t0 c7291t0 = this.f24453c;
        if (c7291t0 != null) {
            c7291t0.m38301a();
            this.f24453c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23283b(InterfaceC4856a interfaceC4856a) {
        if (interfaceC4856a == this.f24452b) {
            this.f24452b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23281a(InterfaceC4856a interfaceC4856a) {
        this.f24452b = interfaceC4856a;
    }

    /* JADX INFO: renamed from: a */
    public void m23279a() {
        m23284c();
        this.f24452b = null;
        this.f24454d = null;
    }
}
