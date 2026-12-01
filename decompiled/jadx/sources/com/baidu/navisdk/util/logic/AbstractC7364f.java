package com.baidu.navisdk.util.logic;

import android.content.Context;
import com.baidu.navisdk.comapi.geolocate.InterfaceC4554b;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7364f {

    /* JADX INFO: renamed from: f */
    private static final String f35128f = "f";

    /* JADX INFO: renamed from: a */
    private C4906l f35129a = null;

    /* JADX INFO: renamed from: b */
    private long f35130b = 0;

    /* JADX INFO: renamed from: c */
    protected boolean f35131c = false;

    /* JADX INFO: renamed from: d */
    private List<InterfaceC4554b> f35132d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private List<a> f35133e = new ArrayList();

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.f$a */
    public interface a {
        void locationLost(boolean z10);
    }

    /* JADX INFO: renamed from: j */
    private void m38690j() {
        C4864a.m22006g().m22007a(this.f35129a);
    }

    /* JADX INFO: renamed from: a */
    public void m38693a(C4906l c4906l) {
        if (c4906l != null) {
            this.f35129a = c4906l;
            this.f35130b = System.currentTimeMillis();
            m38690j();
            synchronized (this.f35132d) {
                try {
                    for (InterfaceC4554b interfaceC4554b : this.f35132d) {
                        if (interfaceC4554b != null) {
                            interfaceC4554b.onLocationChange(this.f35129a);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public RoutePlanNode m38698b() {
        GeoPoint geoPointMo38675d = mo38675d();
        if (geoPointMo38675d != null) {
            return new RoutePlanNode(geoPointMo38675d, 3, null, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public C4906l m38701c() {
        return this.f35129a;
    }

    /* JADX INFO: renamed from: d */
    public GeoPoint mo38675d() {
        if (this.f35129a == null) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLongitudeE6((int) (this.f35129a.f23359b * 100000.0d));
        geoPoint.setLatitudeE6((int) (this.f35129a.f23358a * 100000.0d));
        return geoPoint;
    }

    /* JADX INFO: renamed from: e */
    public long m38702e() {
        return this.f35130b;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo38644f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo38645g();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo38646h();

    /* JADX INFO: renamed from: i */
    public synchronized void mo38676i() {
        LogUtil.m37974e(f35128f, "stopNaviLocate");
        this.f35131c = false;
    }

    /* JADX INFO: renamed from: b */
    public void m38699b(InterfaceC4554b interfaceC4554b) {
        synchronized (this.f35132d) {
            this.f35132d.remove(interfaceC4554b);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38700b(a aVar) {
        synchronized (this.f35133e) {
            this.f35133e.add(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public C4906l m38691a() {
        return this.f35129a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean mo38670a(Context context) {
        LogUtil.m37974e(f35128f, "startNaviLocate");
        this.f35131c = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m38697a(boolean z10, boolean z11) {
        synchronized (this.f35132d) {
            try {
                for (InterfaceC4554b interfaceC4554b : this.f35132d) {
                    if (interfaceC4554b != null) {
                        interfaceC4554b.onGpsStatusChange(z10, z11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38692a(InterfaceC4554b interfaceC4554b) {
        if (interfaceC4554b != null) {
            synchronized (this.f35132d) {
                try {
                    if (!this.f35132d.contains(interfaceC4554b)) {
                        this.f35132d.add(interfaceC4554b);
                        interfaceC4554b.onGpsStatusChange(mo38645g(), mo38644f());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38694a(C4906l c4906l, C4906l c4906l2) {
        if (c4906l == null && c4906l2 == null) {
            return;
        }
        synchronized (this.f35132d) {
            try {
                for (InterfaceC4554b interfaceC4554b : this.f35132d) {
                    if (interfaceC4554b != null) {
                        interfaceC4554b.onWGS84LocationChange(c4906l, c4906l2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38695a(a aVar) {
        if (aVar != null) {
            synchronized (this.f35133e) {
                try {
                    if (!this.f35133e.contains(aVar)) {
                        this.f35133e.add(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38696a(boolean z10) {
        synchronized (this.f35133e) {
            try {
                for (a aVar : this.f35133e) {
                    if (aVar != null) {
                        aVar.locationLost(z10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
