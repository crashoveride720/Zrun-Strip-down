package com.baidu.navisdk.p159ui.routeguide.control;

import android.graphics.Bitmap;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h;
import com.baidu.navisdk.module.carlogo.control.C5011d;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5020c;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.l */
/* JADX INFO: loaded from: classes3.dex */
public class C6816l implements InterfaceC5020c, InterfaceC4720h, InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private C5011d f32337a;

    /* JADX INFO: renamed from: b */
    private Bitmap f32338b;

    /* JADX INFO: renamed from: c */
    private String f32339c;

    /* JADX INFO: renamed from: d */
    private String f32340d;

    /* JADX INFO: renamed from: e */
    private int f32341e = -1;

    /* JADX INFO: renamed from: f */
    private boolean f32342f;

    /* JADX INFO: renamed from: c */
    private void m34676c() {
        this.f32338b = null;
        this.f32339c = null;
        this.f32340d = null;
        this.f32341e = -1;
    }

    /* JADX INFO: renamed from: d */
    private void m34677d() {
        this.f32341e = 0;
        BNMapController.getInstance().setCarLogoTriangle();
        C5254j.m24998g().m25003a(true);
        C6851a.m35113X1().m35306j(0);
    }

    /* JADX INFO: renamed from: e */
    private void m34678e() {
        this.f32341e = 227;
        BNMapController.getInstance().setCarLogoSpeed();
        C5254j.m24998g().m25003a(false);
        C6851a.m35113X1().m35306j(8);
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5020c
    /* JADX INFO: renamed from: a */
    public void mo23049a(Bitmap bitmap, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "on2DSuccess: " + str);
        }
        if (!C6784b.m34170h0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCurrentCarLogoControl", "on2DSuccess is not navi begin");
                return;
            }
            return;
        }
        m34676c();
        if (bitmap == null) {
            if (this.f32342f) {
                return;
            }
            m34677d();
        } else {
            this.f32338b = bitmap;
            if (!this.f32342f) {
                BNMapController.getInstance().setCarImageToMap(bitmap);
            }
            C5254j.m24998g().m25003a(true);
            C6851a.m35113X1().m35306j(0);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5020c
    /* JADX INFO: renamed from: b */
    public boolean mo23050b(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "on3DSuccess: " + str + ", configFileName:" + str2);
        }
        if (!C6784b.m34170h0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCurrentCarLogoControl", "on3DSuccess is not navi begin");
            }
            return false;
        }
        m34676c();
        this.f32339c = str;
        this.f32340d = str2;
        if (this.f32342f) {
            return true;
        }
        boolean z10 = BNMapController.getInstance().set3DCarLogoToMap(str, str2);
        if (z10) {
            C5254j.m24998g().m25003a(true);
            C6851a.m35113X1().m35306j(0);
        }
        return z10;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h
    public void onDestroy() {
        C5011d c5011d = this.f32337a;
        if (c5011d != null) {
            c5011d.m23021a();
            this.f32337a = null;
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5020c
    public void onFailed() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "onFailed: ");
        }
        if (C6784b.m34170h0()) {
            m34677d();
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "onFailed is not navi begin");
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5020c
    /* JADX INFO: renamed from: a */
    public void mo23048a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "onLocalSuccess: " + i10);
        }
        m34676c();
        this.f32341e = i10;
        if (this.f32342f) {
            return;
        }
        if (i10 == 0) {
            m34677d();
        } else if (i10 == 227) {
            m34678e();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h
    /* JADX INFO: renamed from: b */
    public void mo21260b() {
        String str;
        boolean z10 = this.f32342f;
        this.f32342f = false;
        if (C6813d.m34556K().m34633l()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "restoreUserCarLogo: " + z10);
        }
        if (z10) {
            if (this.f32338b != null) {
                BNMapController.getInstance().setCarImageToMap(this.f32338b);
                return;
            }
            String str2 = this.f32339c;
            if (str2 != null && (str = this.f32340d) != null) {
                mo23050b(str2, str);
            } else if (this.f32341e == 227) {
                m34678e();
            } else {
                m34677d();
            }
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h
    /* JADX INFO: renamed from: a */
    public void mo21257a() {
        if (this.f32337a == null) {
            this.f32337a = new C5011d();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "requestCurrentCarLogo: ");
        }
        try {
            this.f32337a.m23022a(C5369b.m25766i().mo21370c(), this);
        } catch (Throwable th2) {
            th2.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGCurrentCarLogoControl", "requestCurrentCarLogo Throwable");
            }
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h
    /* JADX INFO: renamed from: a */
    public void mo21258a(Bitmap bitmap) {
        if (C6813d.m34556K().m34633l()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "setCustomCarLogo: ");
        }
        this.f32342f = true;
        BNMapController.getInstance().setCarImageToMap(bitmap);
        C5254j.m24998g().m25003a(true);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h
    /* JADX INFO: renamed from: a */
    public boolean mo21259a(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurrentCarLogoControl", "set3DCarLogo: " + str + ", " + str2);
        }
        return mo23050b(str, str2);
    }
}
