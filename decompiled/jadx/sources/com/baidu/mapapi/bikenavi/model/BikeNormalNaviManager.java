package com.baidu.mapapi.bikenavi.model;

import android.app.Activity;
import android.view.View;
import com.baidu.mapapi.bikenavi.BikeNavigateHelper;
import com.baidu.mapapi.bikenavi.controllers.p079a.C3764a;
import com.baidu.platform.comapi.walknavi.C7699b;

/* JADX INFO: loaded from: classes2.dex */
public class BikeNormalNaviManager {

    /* JADX INFO: renamed from: a */
    private C3764a f18004a;

    /* JADX INFO: renamed from: b */
    private Activity f18005b;

    public BikeNormalNaviManager(C3764a c3764a) {
        this.f18004a = c3764a;
    }

    public void exitNormalNavi(boolean z10) {
        if (z10) {
            C3764a c3764a = this.f18004a;
            if (c3764a != null) {
                c3764a.m16539d(false);
            }
            BikeNavigateHelper.getInstance().setIsSwitchNavi(true);
            return;
        }
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40271e();
        }
        C7699b.m41013m().m41085c();
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3764a c3764a2 = this.f18004a;
        if (c3764a2 != null) {
            c3764a2.m16546k();
            this.f18004a = null;
        }
        this.f18005b = null;
    }

    public View onCreate(Activity activity) {
        C3764a c3764a = this.f18004a;
        if (c3764a == null) {
            return null;
        }
        this.f18005b = activity;
        return c3764a.m16517a(activity);
    }

    public void pause() {
        C7699b.m41013m().m41034V();
        C3764a c3764a = this.f18004a;
        if (c3764a != null) {
            c3764a.m16547l();
        }
    }

    public void resume() {
        Activity activity = this.f18005b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C7699b.m41013m().m41083b0();
        C3764a c3764a = this.f18004a;
        if (c3764a != null) {
            c3764a.m16548m();
        }
    }
}
