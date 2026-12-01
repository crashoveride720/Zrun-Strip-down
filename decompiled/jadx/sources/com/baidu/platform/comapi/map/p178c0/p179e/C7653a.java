package com.baidu.platform.comapi.map.p178c0.p179e;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p178c0.C7649a;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.e.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7653a {

    /* JADX INFO: renamed from: a */
    private long f37042a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f37043b = false;

    /* JADX INFO: renamed from: c */
    private C7649a.a f37044c;

    /* JADX INFO: renamed from: d */
    private MapController f37045d;

    /* JADX INFO: renamed from: e */
    private a f37046e;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.e.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo40792a(C7653a c7653a);
    }

    public C7653a(a aVar, MapController mapController) {
        this.f37046e = aVar;
        this.f37045d = mapController;
    }

    /* JADX INFO: renamed from: a */
    private void m40810a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.f37044c == null) {
            return;
        }
        C7649a.a aVarM40785a = C7649a.a.m40785a(motionEvent);
        C7649a.a aVar = new C7649a.a(this.f37044c.f37011a, aVarM40785a.f37011a);
        C7649a.a aVar2 = new C7649a.a(this.f37044c.f37012b, aVarM40785a.f37012b);
        double dAbs = Math.abs(aVar.m40787b());
        boolean z10 = dAbs < 20.0d && Math.abs(aVar2.m40787b()) < 20.0d;
        boolean z11 = System.currentTimeMillis() - this.f37042a < 200;
        if (this.f37045d != null) {
            float x10 = motionEvent.getX(1) - motionEvent.getX(0);
            float y10 = motionEvent.getY(1) - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x10), (int) (motionEvent.getRawY() + y10));
            this.f37045d.getMapView();
            if (z10 && z11 && this.f37043b) {
                List<InterfaceC7677v> listeners = this.f37045d.getListeners();
                C4100s mapStatusInner = this.f37045d.getMapStatusInner();
                if (listeners != null) {
                    for (int i10 = 0; i10 < listeners.size(); i10++) {
                        InterfaceC7677v interfaceC7677v = listeners.get(i10);
                        if (interfaceC7677v != null && interfaceC7677v.mo16711a(point, point2, mapStatusInner)) {
                            return;
                        }
                    }
                }
                this.f37046e.mo40792a(this);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m40811c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.f37044c = C7649a.a.m40785a(motionEvent);
        this.f37043b = true;
    }

    /* JADX INFO: renamed from: b */
    public void m40812b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f37042a = System.currentTimeMillis();
            return;
        }
        if (action != 5) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                }
            }
            m40810a(motionEvent);
            m40809a();
            return;
        }
        m40811c(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private void m40809a() {
        this.f37043b = false;
        this.f37044c = null;
        this.f37042a = 0L;
    }
}
