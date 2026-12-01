package com.baidu.mapapi.walknavi.model;

import android.app.Activity;
import android.view.View;
import com.baidu.mapapi.walknavi.WalkNavigateHelper;
import com.baidu.mapapi.walknavi.controllers.p081b.C3922a;
import com.baidu.platform.comapi.walknavi.C7699b;

/* JADX INFO: loaded from: classes2.dex */
public class WalkNormalNaviManager {

    /* JADX INFO: renamed from: a */
    private C3922a f19869a;

    /* JADX INFO: renamed from: b */
    Activity f19870b;

    public WalkNormalNaviManager(C3922a c3922a) {
        this.f19869a = c3922a;
    }

    public void exitNormalNavi(boolean z10) {
        if (z10) {
            C3922a c3922a = this.f19869a;
            if (c3922a != null) {
                c3922a.m17237d(false);
            }
            WalkNavigateHelper.getInstance().setIsSwitchNavi(true);
            return;
        }
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40271e();
        }
        if (this.f19869a != null && WalkNavigateHelper.getInstance().isInit()) {
            this.f19869a.m17247o();
            this.f19869a.m17248p();
        }
        C7699b.m41013m().m41085c();
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3922a c3922a2 = this.f19869a;
        if (c3922a2 != null) {
            c3922a2.m17245m();
            this.f19869a = null;
        }
        this.f19870b = null;
    }

    public View onCreate(Activity activity) {
        C3922a c3922a = this.f19869a;
        if (c3922a == null) {
            return null;
        }
        this.f19870b = activity;
        return c3922a.m17231b(activity);
    }

    public void pause() {
        C7699b.m41013m().m41034V();
        C3922a c3922a = this.f19869a;
        if (c3922a != null) {
            c3922a.m17246n();
        }
    }

    public void resume() {
        Activity activity = this.f19870b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C7699b.m41013m().m41083b0();
        C3922a c3922a = this.f19869a;
        if (c3922a != null) {
            c3922a.m17249q();
        }
    }
}
