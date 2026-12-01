package com.baidu.navisdk.pronavi.smallscreen.flipdevice;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.viewangle.InterfaceC6382a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.InterfaceC7543h;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.flipdevice.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5930a implements InterfaceC6382a {
    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    private final void m28855b(int i10, C5978b c5978b, Bundle bundle) {
        InterfaceC7543h interfaceC7543hM26205u;
        BNRouteGuider.getInstance().setRotateMode(0);
        C6818n.m34704f().m34713b();
        C6803d.m34416j().m34419a(true);
        C7504b mapStatus = (c5978b == null || (interfaceC7543hM26205u = c5978b.m26205u()) == null) ? null : interfaceC7543hM26205u.getMapStatus();
        if (mapStatus != null) {
            int i11 = -((c5978b.m26209y().getHeightPixels() / 2) - (i10 == 2 ? c5978b.m26176A().mo26156a(100) : c5978b.m26176A().mo26156a(130)));
            mapStatus.f36064i = 0L;
            mapStatus.f36065j = i11;
            float fGetCarRotateAngle = (float) BNRouteGuider.getInstance().GetCarRotateAngle();
            mapStatus.f36057b = fGetCarRotateAngle;
            if (fGetCarRotateAngle < 0.01f && fGetCarRotateAngle >= LlmConfig.TEMPERATURE_MIN) {
                mapStatus.f36057b = 0.01f;
            }
            mapStatus.f36058c = 0;
            Bundle bundle2 = new Bundle();
            boolean vehicleInfo = BNRouteGuider.getInstance().getVehicleInfo(bundle2);
            double d10 = bundle2.getDouble("vehicle_stPosX");
            double d11 = bundle2.getDouble("vehicle_stPosY");
            if (!vehicleInfo || d10 == 0.0d || d11 == 0.0d) {
                GeoPoint geoPointM38715a = C7366h.m38715a();
                if (geoPointM38715a == null || (!geoPointM38715a.isValid() && C7365g.m38703j().m38711f())) {
                    geoPointM38715a = C7365g.m38703j().m38708c();
                }
                if (geoPointM38715a != null) {
                    Bundle bundleM38260b = C7286r.m38260b(((double) geoPointM38715a.getLongitudeE6()) / 100000.0d, ((double) geoPointM38715a.getLatitudeE6()) / 100000.0d);
                    mapStatus.f36059d = bundleM38260b.getDouble("MCx_D");
                    mapStatus.f36060e = bundleM38260b.getDouble("MCy_D");
                }
            } else {
                Bundle bundleM38260b2 = C7286r.m38260b(d10, d11);
                mapStatus.f36059d = bundleM38260b2.getDouble("MCx_D");
                mapStatus.f36060e = bundleM38260b2.getDouble("MCy_D");
            }
            C7504b.b bVar = mapStatus.f36062g;
            bVar.f36080a = 0;
            bVar.f36082c = 0;
            bVar.f36081b = 0;
            bVar.f36083d = 0;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFlipNaviViewAngle", "setMapStatus -> " + mapStatus);
            }
            InterfaceC7543h interfaceC7543hM26205u2 = c5978b.m26205u();
            if (interfaceC7543hM26205u2 != null) {
                interfaceC7543hM26205u2.mo39994a((int) mapStatus.f36064i, (int) mapStatus.f36065j, true);
            }
            InterfaceC7543h interfaceC7543hM26205u3 = c5978b.m26205u();
            if (interfaceC7543hM26205u3 != null) {
                interfaceC7543hM26205u3.mo39992a(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationArc, 0, false);
            }
            BNRouteGuider.getInstance().setBrowseStatus(false);
        }
    }

    @Override // com.baidu.navisdk.pronavi.viewangle.InterfaceC6382a
    /* JADX INFO: renamed from: a */
    public void mo28857a(int i10, C5978b c5978b) {
        InterfaceC7543h interfaceC7543hM26205u;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFlipNaviViewAngle", "setMapShowScreenRect: " + i10);
        }
        if (c5978b == null || (interfaceC7543hM26205u = c5978b.m26205u()) == null) {
            return;
        }
        interfaceC7543hM26205u.mo39991a(0, c5978b.m26176A().mo26170b(C4662R.dimen.nsdk_rg_guide_panel_ss_view_height), c5978b.m26209y().getWidthPixels(), c5978b.m26209y().getHeightPixels());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.flipdevice.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.viewangle.InterfaceC6382a
    /* JADX INFO: renamed from: a */
    public void mo28856a(int i10, int i11, C5978b c5978b, Bundle bundle) {
        if (i11 == 1) {
            m28855b(i10, c5978b, bundle);
        } else {
            m28854a(i10, c5978b, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28854a(int i10, C5978b c5978b, Bundle bundle) {
    }
}
