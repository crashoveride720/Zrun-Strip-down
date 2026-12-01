package com.baidu.mapapi.walknavi.model;

import android.app.Activity;
import android.view.View;
import com.baidu.mapapi.walknavi.WalkNavigateHelper;
import com.baidu.mapapi.walknavi.controllers.p081b.C3922a;
import com.baidu.platform.comapi.walknavi.C7699b;

/* JADX INFO: loaded from: classes2.dex */
public class WalkLightNaviManager {

    /* JADX INFO: renamed from: a */
    private C3922a f19843a;

    /* JADX INFO: renamed from: b */
    Activity f19844b;

    public WalkLightNaviManager(C3922a c3922a) {
        this.f19843a = c3922a;
    }

    public void exitLightNavi(boolean z10) {
        if (z10) {
            return;
        }
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40271e();
        }
        if (this.f19843a != null && WalkNavigateHelper.getInstance().isInit()) {
            this.f19843a.m17247o();
            this.f19843a.m17248p();
        }
        C7699b.m41013m().m41085c();
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3922a c3922a = this.f19843a;
        if (c3922a != null) {
            c3922a.m17245m();
            this.f19843a = null;
        }
        this.f19844b = null;
    }

    public View onCreate(Activity activity) {
        C3922a c3922a = this.f19843a;
        if (c3922a == null) {
            return null;
        }
        this.f19844b = activity;
        return c3922a.m17231b(activity);
    }

    public void pause() {
        C7699b.m41013m().m41034V();
        C3922a c3922a = this.f19843a;
        if (c3922a != null) {
            c3922a.m17246n();
        }
    }

    public void resume() {
        Activity activity = this.f19844b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C7699b.m41013m().m41083b0();
        C3922a c3922a = this.f19843a;
        if (c3922a != null) {
            c3922a.m17249q();
        }
    }

    public void switchLightToNormalWalkNavi() {
        C3922a c3922a = this.f19843a;
        if (c3922a != null) {
            c3922a.m17237d(true);
        }
        WalkNavigateHelper.getInstance().setIsSwitchNavi(true);
    }
}
