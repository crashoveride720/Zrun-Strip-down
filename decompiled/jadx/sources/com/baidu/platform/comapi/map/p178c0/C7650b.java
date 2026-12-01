package com.baidu.platform.comapi.map.p178c0;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.p178c0.p179e.C7653a;
import com.baidu.platform.comapi.map.p178c0.p179e.C7654b;
import com.baidu.platform.comapi.map.p178c0.p180f.C7656b;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7650b {

    /* JADX INFO: renamed from: a */
    private MapController f37020a;

    /* JADX INFO: renamed from: b */
    private C7654b f37021b;

    /* JADX INFO: renamed from: c */
    private C7653a f37022c;

    /* JADX INFO: renamed from: d */
    C7653a.a f37023d = new a();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.b$a */
    public class a implements C7653a.a {
        public a() {
        }

        @Override // com.baidu.platform.comapi.map.p178c0.p179e.C7653a.a
        /* JADX INFO: renamed from: a */
        public boolean mo40792a(C7653a c7653a) {
            if (!C7650b.this.f37020a.isTwoTouchClickZoomEnabled()) {
                return false;
            }
            C7650b.this.f37020a.setActingTwoClickZoom(true);
            C7650b.this.f37020a.getGestureMonitor().m40801b(C7650b.this.f37020a.getZoomLevel() - 1.0f);
            C7650b.this.f37020a.mapStatusChangeStart();
            C7650b.this.f37020a.MapMsgProc(8193, 4, 0);
            if (C7650b.this.f37020a.isNaviMode() && C7650b.this.f37020a.getNaviMapViewListener() != null) {
                C7650b.this.f37020a.getNaviMapViewListener().onAction(521, null);
            }
            return true;
        }
    }

    public C7650b(MapController mapController) {
        this.f37020a = mapController;
        this.f37021b = new C7654b(new C7656b(mapController));
        this.f37022c = new C7653a(this.f37023d, mapController);
    }

    /* JADX INFO: renamed from: a */
    public void m40791a(MotionEvent motionEvent) {
        this.f37021b.m40817b(motionEvent);
        this.f37022c.m40812b(motionEvent);
    }
}
