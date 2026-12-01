package com.baidu.navisdk.util.common;

import com.baidu.navisdk.model.datastruct.RoutePlanTime;
import java.util.Calendar;
import java.util.TimeZone;
import p630t1.C18590d;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.k0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7273k0 {

    /* JADX INFO: renamed from: e */
    private static C7273k0 f34786e;

    /* JADX INFO: renamed from: c */
    private C18590d<RoutePlanTime, RoutePlanTime> f34789c;

    /* JADX INFO: renamed from: a */
    private boolean f34787a = false;

    /* JADX INFO: renamed from: b */
    private RoutePlanTime f34788b = new RoutePlanTime(0, 0, true);

    /* JADX INFO: renamed from: d */
    private Calendar f34790d = Calendar.getInstance(TimeZone.getDefault());

    private C7273k0() {
    }

    /* JADX INFO: renamed from: g */
    public static C7273k0 m38157g() {
        if (f34786e == null) {
            f34786e = new C7273k0();
        }
        return f34786e;
    }

    /* JADX INFO: renamed from: a */
    public void m38159a(RoutePlanTime routePlanTime, C18590d<RoutePlanTime, RoutePlanTime> c18590d) {
        if (routePlanTime == null) {
            m38165f();
            return;
        }
        this.f34787a = true;
        this.f34788b = routePlanTime.m99641clone();
        if (c18590d == null) {
            this.f34789c = null;
            return;
        }
        RoutePlanTime routePlanTime2 = c18590d.f94413a;
        RoutePlanTime routePlanTimeM99641clone = routePlanTime2 != null ? routePlanTime2.m99641clone() : null;
        RoutePlanTime routePlanTime3 = c18590d.f94414b;
        this.f34789c = new C18590d<>(routePlanTimeM99641clone, routePlanTime3 != null ? routePlanTime3.m99641clone() : null);
    }

    /* JADX INFO: renamed from: b */
    public int m38161b() {
        return this.f34790d.get(12);
    }

    /* JADX INFO: renamed from: c */
    public RoutePlanTime m38162c() {
        if (!this.f34787a) {
            m38165f();
        }
        return this.f34788b;
    }

    /* JADX INFO: renamed from: d */
    public C18590d<RoutePlanTime, RoutePlanTime> m38163d() {
        if (!this.f34787a) {
            m38165f();
        }
        return this.f34789c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m38164e() {
        return this.f34787a;
    }

    /* JADX INFO: renamed from: f */
    public void m38165f() {
        this.f34787a = false;
        this.f34788b.setHour(m38158a());
        this.f34788b.setMinute(m38161b());
        this.f34789c = null;
    }

    /* JADX INFO: renamed from: a */
    public int m38158a() {
        return this.f34790d.get(11);
    }

    /* JADX INFO: renamed from: a */
    public void m38160a(boolean z10) {
        this.f34788b.setValid(z10);
    }
}
