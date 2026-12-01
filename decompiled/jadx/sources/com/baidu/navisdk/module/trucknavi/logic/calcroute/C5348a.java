package com.baidu.navisdk.module.trucknavi.logic.calcroute;

import android.text.TextUtils;
import com.baidu.navisdk.module.routepreference.AbstractC5262a;
import com.baidu.navisdk.module.routepreference.C5263b;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.logic.calcroute.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5348a extends AbstractC5262a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.logic.calcroute.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5348a f26148a = new C5348a();
    }

    private C5348a() {
        super("TruckCalcRoutePreferController");
    }

    /* JADX INFO: renamed from: i */
    public static C5348a m25526i() {
        return b.f26148a;
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public int mo23480a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return C5350b.m25536f().mo25533c();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: b */
    public int mo23481b() {
        return C5352a.m25551m0().m25579a(1);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: c */
    public int mo23484c() {
        return C5352a.m25551m0().m25661t();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: d */
    public String mo23485d() {
        return C5350b.m25536f().mo25529a();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: g */
    public boolean mo23487g() {
        return (C5352a.m25551m0().m25598c() & 32) != 0;
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: d */
    public void mo23486d(int i10) {
        C5352a.m25551m0().m25599c(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m25527b(boolean z10) {
        m25043a(32, z10);
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: b */
    public C5263b mo23482b(int i10) {
        return C5350b.m25536f().mo25531b();
    }

    @Override // com.baidu.navisdk.module.routepreference.AbstractC5262a
    /* JADX INFO: renamed from: a */
    public int mo23479a() {
        return C5352a.m25551m0().m25598c();
    }
}
