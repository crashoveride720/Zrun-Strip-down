package com.baidu.navisdk.module.routeresultbase.logic.longdistance.route;

import com.baidu.navisdk.module.routeresultbase.logic.longdistance.InterfaceC5287a;
import com.baidu.nplatform.comapi.basestruct.C7505c;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5295a implements InterfaceC5287a, Comparable<C5295a> {

    /* JADX INFO: renamed from: a */
    public String f25854a = null;

    /* JADX INFO: renamed from: b */
    public String f25855b = null;

    /* JADX INFO: renamed from: c */
    public String f25856c = null;

    /* JADX INFO: renamed from: d */
    public int f25857d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f25858e = false;

    /* JADX INFO: renamed from: f */
    public C7505c f25859f = null;

    /* JADX INFO: renamed from: g */
    public C7505c f25860g = null;

    /* JADX INFO: renamed from: h */
    public C7505c f25861h = null;

    /* JADX INFO: renamed from: i */
    public int f25862i = 0;

    /* JADX INFO: renamed from: j */
    public boolean f25863j = false;

    /* JADX INFO: renamed from: a */
    public void m25218a(InterfaceC5287a interfaceC5287a) {
        if (interfaceC5287a instanceof C5295a) {
            C5295a c5295a = (C5295a) interfaceC5287a;
            this.f25854a = c5295a.f25854a;
            this.f25857d = c5295a.f25857d;
            C7505c c7505c = c5295a.f25859f;
            if (c7505c != null) {
                this.f25859f = new C7505c(c7505c.m39801c(), c5295a.f25859f.m39802d());
            }
            this.f25855b = c5295a.f25855b;
            this.f25856c = c5295a.f25856c;
            this.f25858e = c5295a.f25858e;
            this.f25862i = c5295a.f25862i;
        }
    }

    public String toString() {
        return "CarPassRouteInfo{mRoadName='" + this.f25854a + "', mLane='" + this.f25855b + "', mSpeed='" + this.f25856c + "', mRouteLength=" + this.f25857d + ", isHighWay=" + this.f25858e + ", mPoint=" + this.f25859f + ", mStartPoint=" + this.f25860g + ", mEndPoint=" + this.f25861h + ", mIndex=" + this.f25862i + ", isRoute=" + this.f25863j + '}';
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5295a c5295a) {
        int i10 = this.f25857d;
        int i11 = c5295a.f25857d;
        if (i10 < i11) {
            return 1;
        }
        return i10 > i11 ? -1 : 0;
    }
}
