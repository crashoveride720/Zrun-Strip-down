package com.baidu.navisdk.pronavi.p157vm.view;

import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.vm.view.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6383a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final b f29445b = new b();

    /* JADX INFO: renamed from: c */
    private final C1014a0<b> f29446c = new C1014a0<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: e */
    private final void m31125e() {
        m25964a(this.f29446c, this.f29445b);
    }

    /* JADX INFO: renamed from: a */
    public final void m31126a(int i10) {
        if (i10 != this.f29445b.m31129a()) {
            this.f29445b.m31130a(i10);
            m31125e();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31127b(int i10) {
        if (!RouteGuideFSM.getInstance().isEqualCurrentState(RGFSMTable.FsmState.NearbySearch) || i10 == this.f29445b.m31129a()) {
            return;
        }
        this.f29445b.m31130a(i10);
        m31125e();
    }

    /* JADX INFO: renamed from: d */
    public final void m31128d() {
        int i10;
        String str;
        int screenWidth = BNMapController.getInstance().getScreenWidth();
        int zoomLevel = BNMapController.getInstance().getZoomLevel();
        double zoomUnitsInMeter = BNMapController.getInstance().getZoomUnitsInMeter();
        int iM40014n = ViewOnKeyListenerC7547l.m40014n(zoomLevel);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScaleLevelLogoViewVM", "updateScale: updateScale dis= " + iM40014n + " level: " + zoomLevel + " + " + zoomUnitsInMeter);
        }
        double dCeil = Math.ceil(((double) iM40014n) / zoomUnitsInMeter);
        while (true) {
            i10 = (int) dCeil;
            if (i10 <= screenWidth / 2 || zoomLevel < 4 || zoomLevel > 21) {
                break;
            }
            zoomLevel++;
            iM40014n = ViewOnKeyListenerC7547l.m40014n(zoomLevel);
            dCeil = Math.ceil(((double) iM40014n) / zoomUnitsInMeter);
        }
        this.f29445b.m31132b(i10);
        b bVar = this.f29445b;
        if (iM40014n >= 1000) {
            str = (iM40014n / 1000) + JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_kilometer);
        } else {
            str = iM40014n + JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_meter);
        }
        bVar.m31131a(str);
        m31125e();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.vm.view.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f29447a = -1;

        /* JADX INFO: renamed from: b */
        private int f29448b = -1;

        /* JADX INFO: renamed from: c */
        private String f29449c;

        /* JADX INFO: renamed from: d */
        private String f29450d;

        /* JADX INFO: renamed from: a */
        public final int m31129a() {
            return this.f29447a;
        }

        /* JADX INFO: renamed from: b */
        public final void m31132b(int i10) {
            this.f29448b = i10;
        }

        public String toString() {
            return "RGScaleLevelLogoShowModel(curModel=" + this.f29447a + ", pxLen=" + this.f29448b + ", scale=" + this.f29449c + ", scaleUnit=" + this.f29450d + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m31130a(int i10) {
            this.f29447a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m31131a(String str) {
            this.f29449c = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.vm.view.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
