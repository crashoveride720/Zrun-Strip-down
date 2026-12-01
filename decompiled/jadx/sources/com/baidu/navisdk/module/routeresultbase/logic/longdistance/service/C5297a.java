package com.baidu.navisdk.module.routeresultbase.logic.longdistance.service;

import com.baidu.navisdk.model.service.C4928a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.InterfaceC5287a;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import java.util.Objects;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5297a implements InterfaceC5287a {

    /* JADX INFO: renamed from: a */
    public String f25868a = null;

    /* JADX INFO: renamed from: b */
    public int f25869b = 0;

    /* JADX INFO: renamed from: c */
    public int f25870c = 0;

    /* JADX INFO: renamed from: d */
    public C7505c f25871d = null;

    /* JADX INFO: renamed from: e */
    public boolean f25872e = true;

    /* JADX INFO: renamed from: f */
    public C4928a f25873f = null;

    /* JADX INFO: renamed from: g */
    public int f25874g = 0;

    /* JADX INFO: renamed from: a */
    public void m25225a(InterfaceC5287a interfaceC5287a) {
        if (interfaceC5287a instanceof C5297a) {
            C5297a c5297a = (C5297a) interfaceC5287a;
            this.f25868a = c5297a.f25868a;
            this.f25869b = c5297a.f25869b;
            this.f25870c = c5297a.f25870c;
            this.f25872e = c5297a.f25872e;
            this.f25873f = c5297a.f25873f;
            this.f25874g = c5297a.f25874g;
            C7505c c7505c = c5297a.f25871d;
            if (c7505c != null) {
                this.f25871d = new C7505c(c7505c.m39801c(), c5297a.f25871d.m39802d());
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5297a.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f25871d, ((C5297a) obj).f25871d);
    }

    public int hashCode() {
        C7505c c7505c = this.f25871d;
        if (c7505c != null) {
            return c7505c.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "CarPassServiceInfo{mServiceName='" + this.f25868a + "', mDistance=" + this.f25869b + ", mArriveTime=" + this.f25870c + ", mPoint=" + this.f25871d + ", isCanAdd=" + this.f25872e + ", serviceGasInfo=" + this.f25873f + ", serviceSupport=" + this.f25874g + '}';
    }
}
