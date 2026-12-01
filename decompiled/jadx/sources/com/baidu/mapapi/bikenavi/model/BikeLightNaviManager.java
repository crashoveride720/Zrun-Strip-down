package com.baidu.mapapi.bikenavi.model;

import android.app.Activity;
import android.view.View;
import com.baidu.mapapi.bikenavi.BikeNavigateHelper;
import com.baidu.mapapi.bikenavi.controllers.p079a.C3764a;
import com.baidu.platform.comapi.walknavi.C7699b;

/* JADX INFO: loaded from: classes2.dex */
public class BikeLightNaviManager {

    /* JADX INFO: renamed from: a */
    private C3764a f18002a;

    /* JADX INFO: renamed from: b */
    Activity f18003b;

    public BikeLightNaviManager(C3764a c3764a) {
        this.f18002a = c3764a;
    }

    public void exitLightNavi(boolean z10) {
        if (z10) {
            return;
        }
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40271e();
        }
        C7699b.m41013m().m41085c();
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3764a c3764a = this.f18002a;
        if (c3764a != null) {
            c3764a.m16546k();
            this.f18002a = null;
        }
        this.f18003b = null;
    }

    public View onCreate(Activity activity) {
        C3764a c3764a = this.f18002a;
        if (c3764a == null) {
            return null;
        }
        this.f18003b = activity;
        return c3764a.m16517a(activity);
    }

    public void pause() {
        C7699b.m41013m().m41034V();
        C3764a c3764a = this.f18002a;
        if (c3764a != null) {
            c3764a.m16547l();
        }
    }

    public void resume() {
        Activity activity = this.f18003b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C7699b.m41013m().m41083b0();
        C3764a c3764a = this.f18002a;
        if (c3764a != null) {
            c3764a.m16548m();
        }
    }

    public void switchLightToNormalBikeNavi() {
        C3764a c3764a = this.f18002a;
        if (c3764a != null) {
            c3764a.m16539d(true);
        }
        BikeNavigateHelper.getInstance().setIsSwitchNavi(true);
    }
}
