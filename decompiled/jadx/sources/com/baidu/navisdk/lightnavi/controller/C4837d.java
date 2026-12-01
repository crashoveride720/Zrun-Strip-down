package com.baidu.navisdk.lightnavi.controller;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.lightnavi.asr.C4833d;
import com.baidu.navisdk.lightnavi.utils.C4852c;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4837d {

    /* JADX INFO: renamed from: a */
    private boolean f22814a;

    /* JADX INFO: renamed from: h */
    private void m21782h() {
        C4834a.getInstance().m21767e();
        BNRouteGuider.getInstance().setNaviMode(2);
        C4834a.getInstance().m21768f();
    }

    /* JADX INFO: renamed from: a */
    public void m21784a() {
        int[] lightNaviRouteMargin = BNSettingManager.getLightNaviRouteMargin();
        if (lightNaviRouteMargin == null || lightNaviRouteMargin.length != 4) {
            C4852c.m21925b();
        } else {
            C4852c.m21923a(lightNaviRouteMargin[0], lightNaviRouteMargin[1], lightNaviRouteMargin[2], lightNaviRouteMargin[3], BNMapController.getInstance().getScreenHeight(), BNMapController.getInstance().getScreenWidth());
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m21787b(boolean z10) {
        LogUtil.m37974e("LightNaviBasicLogicPresenter", "quitLightNavi switchToNavi --> " + z10 + ",mHasQuitLight=" + this.f22814a);
        if (this.f22814a) {
            return false;
        }
        this.f22814a = true;
        if (BNMapController.getInstance().getMapController() != null) {
            BNMapController.getInstance().getMapController().m40145q(false);
        }
        BNMapController.getInstance().setRouteSearchStatus(false);
        C4834a.getInstance().m21758a(z10);
        C4833d.m21748a();
        if (!z10) {
            BNRouteGuider.getInstance().setBrowseStatus(false);
        }
        C4834a.getInstance().m21775m();
        BNRouteGuider.getInstance().setNaviMode(1);
        if (!z10) {
            C4835b.m21777c().m21781b();
            C7411b.m39083r().m39094n();
        }
        if (BNMapController.getInstance().getMapController() != null) {
            BNMapController.getInstance().getMapController().m40130k(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m21788c() {
        C4852c.m21921a();
        m21784a();
    }

    /* JADX INFO: renamed from: d */
    public void m21789d() {
    }

    /* JADX INFO: renamed from: e */
    public void m21790e() {
    }

    /* JADX INFO: renamed from: f */
    public void m21791f() {
        this.f22814a = false;
        m21782h();
    }

    /* JADX INFO: renamed from: g */
    public boolean m21792g() {
        return C4834a.getInstance().m21759a(0);
    }

    /* JADX INFO: renamed from: a */
    public void m21785a(boolean z10) {
        if (C4820j.m21710e()) {
            m21787b(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public View m21783a(Activity activity) {
        return new FrameLayout(activity);
    }

    /* JADX INFO: renamed from: b */
    public void m21786b() {
    }
}
