package com.baidu.navisdk.util.common;

import android.app.Activity;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.mapframework.location.LocationManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.C4921e;
import com.baidu.navisdk.model.InterfaceC4870d;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.hjq.permissions.Permission;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C7300y {

    /* JADX INFO: renamed from: a */
    public static final C7300y f34846a = new C7300y();

    /* JADX INFO: renamed from: b */
    private static final C4921e<InterfaceC7297w0, b> f34847b;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.y$a */
    public static final class a implements InterfaceC4870d<InterfaceC7297w0, b> {
        @Override // com.baidu.navisdk.model.InterfaceC4870d
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo22032a(InterfaceC7297w0 interfaceC7297w0, b bVar) {
            if (bVar != null) {
                C7424a.m39130a(bVar.m38331a());
                LocationManager.getInstance().removeLocationChangeLister(bVar);
            }
        }
    }

    static {
        C4921e<InterfaceC7297w0, b> c4921e = new C4921e<>();
        f34847b = c4921e;
        c4921e.m22450a(new a());
    }

    private C7300y() {
    }

    /* JADX INFO: renamed from: a */
    public final void m38329a(InterfaceC7297w0 interfaceC7297w0, int i10) {
        interfaceC7297w0.getClass();
        boolean zIsLocationValid = LocationManager.getInstance().isLocationValid();
        if (zIsLocationValid) {
            zIsLocationValid = m38327a(LocationManager.getInstance().getCurLocation((LocationChangeListener.CoordType) null));
        }
        if (zIsLocationValid) {
            interfaceC7297w0.mo20513a();
            return;
        }
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b == null) {
            return;
        }
        if (!(activityM20961b.checkSelfPermission(Permission.ACCESS_FINE_LOCATION) == 0)) {
            interfaceC7297w0.onFailed();
            return;
        }
        b bVar = new b(interfaceC7297w0);
        f34847b.m22451a(interfaceC7297w0, bVar);
        LocationManager.getInstance().addLocationChangeLister(bVar);
        C7424a.m39133a(bVar.m38331a(), 10002, ((long) i10) * 1000);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.y$b */
    public static final class b implements LocationChangeListener {

        /* JADX INFO: renamed from: a */
        private final WeakReference<InterfaceC7297w0> f34848a;

        /* JADX INFO: renamed from: b */
        private final AbstractRunnableC7425b f34849b;

        /* JADX INFO: renamed from: com.baidu.navisdk.util.common.y$b$a */
        public static final class a extends AbstractRunnableC7425b {
            public a() {
                super("WaitLocationRunnable");
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                InterfaceC7297w0 interfaceC7297w0 = (InterfaceC7297w0) b.this.f34848a.get();
                if (interfaceC7297w0 != null) {
                    boolean zM22452a = C7300y.f34847b.m22452a(interfaceC7297w0);
                    C7300y.f34846a.m38328a(interfaceC7297w0);
                    if (zM22452a) {
                        interfaceC7297w0.onFailed();
                    }
                }
            }
        }

        public b(InterfaceC7297w0 interfaceC7297w0) {
            interfaceC7297w0.getClass();
            this.f34848a = new WeakReference<>(interfaceC7297w0);
            this.f34849b = new a();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractRunnableC7425b m38331a() {
            return this.f34849b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m38328a(InterfaceC7297w0 interfaceC7297w0) {
        b bVarM22453b;
        if (interfaceC7297w0 == null || (bVarM22453b = f34847b.m22453b(interfaceC7297w0)) == null) {
            return;
        }
        C7424a.m39130a(bVarM22453b.m38331a());
        LocationManager.getInstance().removeLocationChangeLister(bVarM22453b);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m38327a(LocationManager.LocData locData) {
        if (locData == null) {
            return false;
        }
        double d10 = locData.longitude / 100000.0d;
        double d11 = locData.latitude / 100000.0d;
        return d10 > 1.0d || d10 < -1.0d || d11 > 1.0d || d11 < -1.0d;
    }
}
