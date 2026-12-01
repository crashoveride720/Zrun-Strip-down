package com.baidu.navisdk.module.motorbike.logic.calcroute;

import android.text.TextUtils;
import com.baidu.navisdk.module.motorbike.logic.plate.C5112b;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.routepreference.AbstractC5262a;
import com.baidu.navisdk.module.routepreference.C5263b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.logic.calcroute.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5110a extends AbstractC5262a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.logic.calcroute.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5110a f24635a = new C5110a();
    }

    private C5110a() {
        super("MotorCalcRoutePreferController");
    }

    /* JADX INFO: renamed from: i */
    public static C5110a m23478i() {
        return b.f24635a;
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public int mo23480a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return C5112b.m23492d().mo23491c();
    }

    /* JADX INFO: renamed from: b */
    public void m23483b(boolean z10) {
        C5114a.m23500p0().m23604o(z10);
        m25043a(32, z10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: c */
    public int mo23484c() {
        return C5114a.m23500p0().m23624x();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: d */
    public String mo23485d() {
        return C5112b.m23492d().mo23489a();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: g */
    public boolean mo23487g() {
        return (C5114a.m23500p0().m23550c() & 32) != 0;
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: d */
    public void mo23486d(int i10) {
        C5114a.m23500p0().m23551c(i10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: b */
    public C5263b mo23482b(int i10) {
        return C5112b.m23492d().mo23490b();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: b */
    public int mo23481b() {
        return C5114a.m23500p0().m23529a(1);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public int mo23479a() {
        return C5114a.m23500p0().m23550c();
    }
}
