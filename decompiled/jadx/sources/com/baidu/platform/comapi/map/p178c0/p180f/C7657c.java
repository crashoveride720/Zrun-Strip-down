package com.baidu.platform.comapi.map.p178c0.p180f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.p178c0.C7649a;
import com.baidu.platform.comapi.map.p178c0.p179e.C7654b;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.f.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7657c extends AbstractC7655a {

    /* JADX INFO: renamed from: b */
    private boolean f37061b;

    /* JADX INFO: renamed from: c */
    private long f37062c;

    /* JADX INFO: renamed from: d */
    private MapController f37063d;

    public C7657c(MapController mapController) {
        super(mapController);
        this.f37061b = true;
        this.f37063d = mapController;
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p180f.AbstractC7655a
    /* JADX INFO: renamed from: a */
    public void mo40823a(C7654b c7654b, MotionEvent motionEvent) {
        C7649a.a aVar = c7654b.f37048b;
        C7649a.a aVar2 = c7654b.f37049c;
        MapStatus mapStatus = this.f37063d.getMapStatus();
        double d10 = aVar2.f37011a.f37014b - aVar.f37011a.f37014b;
        double d11 = aVar2.f37012b.f37014b - aVar.f37012b.f37014b;
        double d12 = d10 * d11;
        if (d12 > 0.0d) {
            m40827a(d10, mapStatus);
        } else if (d12 == 0.0d) {
            if (d10 != 0.0d) {
                m40827a(d10, mapStatus);
            } else if (d11 != 0.0d) {
                m40827a(d11, mapStatus);
            }
        } else if (Math.abs(d10) > Math.abs(d11)) {
            m40827a(d10, mapStatus);
        } else {
            m40827a(d11, mapStatus);
        }
        float x10 = motionEvent.getX(1) - motionEvent.getX(0);
        float y10 = motionEvent.getY(1) - motionEvent.getY(0);
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x10), (int) (motionEvent.getRawY() + y10));
        List<InterfaceC7677v> listeners = this.f37063d.getListeners();
        if (listeners != null) {
            C4100s mapStatusInner = this.f37063d.getMapStatusInner();
            for (int i10 = 0; i10 < listeners.size(); i10++) {
                InterfaceC7677v interfaceC7677v = listeners.get(i10);
                if (interfaceC7677v != null && interfaceC7677v.mo16720b(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        this.f37063d.setMapStatus(mapStatus);
        if (this.f37061b) {
            this.f37061b = false;
            this.f37063d.getGestureMonitor().m40800b();
        }
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p180f.AbstractC7655a
    /* JADX INFO: renamed from: a */
    public void mo40822a(C7654b c7654b, Pair<C7649a.d, C7649a.d> pair) {
        MapStatus mapStatus = this.f37063d.getMapStatus();
        if (mapStatus.bOverlookSpringback) {
            if (mapStatus.overlooking > 0.0d) {
                mapStatus.overlooking = 0.0d;
            } else {
                mapStatus.overlooking = mapStatus.minOverlooking;
            }
            this.f37063d.setMapStatusWithAnimation(mapStatus, 200);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40827a(double d10, MapStatus mapStatus) {
        if (this.f37062c == 0) {
            this.f37062c = System.currentTimeMillis();
        }
        this.f37062c = System.currentTimeMillis();
        if (0 > 50 || Math.abs(d10) < 4.0d) {
            return;
        }
        if (d10 > 0.0d) {
            mapStatus.overlooking -= 4.0d;
        } else {
            mapStatus.overlooking += 2.0d;
        }
    }
}
