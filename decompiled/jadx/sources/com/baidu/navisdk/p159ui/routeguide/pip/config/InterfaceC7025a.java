package com.baidu.navisdk.p159ui.routeguide.pip.config;

import android.graphics.Rect;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.pronavi.util.C6378a;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.config.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7025a {
    /* JADX INFO: renamed from: a */
    int mo37411a();

    /* JADX INFO: renamed from: a */
    int mo37412a(int i10);

    /* JADX INFO: renamed from: b */
    int mo37413b();

    /* JADX INFO: renamed from: c */
    int mo37414c();

    /* JADX INFO: renamed from: d */
    Rect mo37415d();

    /* JADX INFO: renamed from: e */
    int mo37416e();

    /* JADX INFO: renamed from: f */
    int mo37417f();

    /* JADX INFO: renamed from: g */
    C20232n<Integer, Integer> mo37418g();

    /* JADX INFO: renamed from: h */
    int mo37419h();

    /* JADX INFO: renamed from: i */
    float mo37420i();

    /* JADX INFO: renamed from: j */
    int mo37421j();

    /* JADX INFO: renamed from: k */
    int mo37422k();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.config.a$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m37424a(InterfaceC7025a interfaceC7025a, int i10) {
            if (i10 == 2) {
                return 0;
            }
            return C6378a.f29433a.m31090a(-10);
        }

        /* JADX INFO: renamed from: b */
        public static int m37425b(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(12);
        }

        /* JADX INFO: renamed from: c */
        public static int m37426c(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(16);
        }

        /* JADX INFO: renamed from: d */
        public static int m37427d(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(12);
        }

        /* JADX INFO: renamed from: e */
        public static int m37428e(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(12);
        }

        /* JADX INFO: renamed from: f */
        public static C20232n<Integer, Integer> m37429f(InterfaceC7025a interfaceC7025a) {
            int iM31090a = C6378a.f29433a.m31090a(32);
            return new C20232n<>(Integer.valueOf(iM31090a), Integer.valueOf(iM31090a));
        }

        /* JADX INFO: renamed from: g */
        public static float m37430g(InterfaceC7025a interfaceC7025a) {
            return BNMapController.getInstance().getDpiScale() * 0.8f;
        }

        /* JADX INFO: renamed from: h */
        public static int m37431h(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(14);
        }

        /* JADX INFO: renamed from: i */
        public static int m37432i(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(14);
        }

        /* JADX INFO: renamed from: j */
        public static int m37433j(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(3);
        }

        /* JADX INFO: renamed from: k */
        public static Rect m37434k(InterfaceC7025a interfaceC7025a) {
            return new Rect(0, 0, 0, C6378a.f29433a.m31090a(-7));
        }

        /* JADX INFO: renamed from: a */
        public static int m37423a(InterfaceC7025a interfaceC7025a) {
            return C6378a.f29433a.m31090a(45);
        }
    }
}
