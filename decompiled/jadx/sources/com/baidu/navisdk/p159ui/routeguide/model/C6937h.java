package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6937h {

    /* JADX INFO: renamed from: a */
    public int f33641a = 0;

    /* JADX INFO: renamed from: b */
    public int f33642b = 0;

    /* JADX INFO: renamed from: c */
    public int f33643c = 0;

    /* JADX INFO: renamed from: d */
    public long f33644d = 0;

    /* JADX INFO: renamed from: e */
    private Bundle f33645e = null;

    /* JADX INFO: renamed from: a */
    public void m36538a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDestinationEtaModel", "updateRemainDistAndTime nDist=" + i10 + ", nTime=" + i11);
        }
        this.f33641a = i10;
        this.f33642b = i11;
        this.f33644d = System.currentTimeMillis() + (((long) i11) * 1000);
        try {
            Bundle bundle = this.f33645e;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("updatetype", 2);
            bundle.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist, i10);
            bundle.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime, i11);
            this.f33645e = bundle;
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGDestinationEtaModel", "updateRemainDistAndTime exception : " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36539b() {
        this.f33642b = 0;
        this.f33641a = 0;
        this.f33644d = 0L;
        this.f33645e = null;
    }

    public String toString() {
        return "RGDestinationEtaModel{remainDist=" + this.f33641a + ", remainTime=" + this.f33642b + ", trafficLights=" + this.f33643c + ", arriveTime=" + this.f33644d + ", mTotalInfoBundle=" + this.f33645e + '}';
    }

    /* JADX INFO: renamed from: a */
    public Bundle m36537a() {
        if (this.f33645e == null) {
            this.f33645e = new Bundle();
        }
        return this.f33645e;
    }
}
