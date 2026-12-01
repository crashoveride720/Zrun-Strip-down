package com.baidu.navisdk.p159ui.routeguide.control;

import com.baidu.navisdk.comapi.base.InterfaceC4542b;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.nplatform.comapi.basestruct.C7504b;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6803d {

    /* JADX INFO: renamed from: a */
    private static volatile C6803d f32241a;

    private C6803d() {
    }

    /* JADX INFO: renamed from: h */
    public static void m34414h() {
        if (f32241a != null) {
            synchronized (C6803d.class) {
                try {
                    if (f32241a != null) {
                        f32241a.m34415i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m34415i() {
    }

    /* JADX INFO: renamed from: j */
    public static C6803d m34416j() {
        if (f32241a == null) {
            synchronized (C6803d.class) {
                try {
                    if (f32241a == null) {
                        f32241a = new C6803d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32241a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34420a(int i10) {
        return BNMapController.getInstance().updateLayer(i10);
    }

    /* JADX INFO: renamed from: b */
    public C7504b m34422b() {
        return BNMapController.getInstance().getMapStatus();
    }

    /* JADX INFO: renamed from: c */
    public int m34424c() {
        return 21;
    }

    /* JADX INFO: renamed from: d */
    public int m34425d() {
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public int m34426e() {
        return BNMapController.getInstance().getZoomLevel();
    }

    /* JADX INFO: renamed from: f */
    public boolean m34427f() {
        return BNMapController.getInstance().zoomIn();
    }

    /* JADX INFO: renamed from: g */
    public boolean m34428g() {
        return BNMapController.getInstance().zoomOut();
    }

    /* JADX INFO: renamed from: a */
    public void m34417a() {
        BNMapController.getInstance().deleteAllObserver();
    }

    /* JADX INFO: renamed from: b */
    public void m34423b(InterfaceC4542b interfaceC4542b) {
        BNMapController.getInstance().deleteObserver(interfaceC4542b);
    }

    /* JADX INFO: renamed from: a */
    public void m34418a(InterfaceC4542b interfaceC4542b) {
        BNMapController.getInstance().addObserver(interfaceC4542b);
    }

    /* JADX INFO: renamed from: a */
    public void m34419a(boolean z10) {
        BNMapController.getInstance().enableTouchEventLookover(z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34421a(int i10, boolean z10) {
        return BNMapController.getInstance().showLayer(i10, z10);
    }
}
