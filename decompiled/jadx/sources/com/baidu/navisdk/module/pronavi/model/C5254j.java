package com.baidu.navisdk.module.pronavi.model;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5254j {

    /* JADX INFO: renamed from: n */
    private static C5254j f25677n;

    /* JADX INFO: renamed from: e */
    public boolean f25682e;

    /* JADX INFO: renamed from: f */
    public boolean f25683f;

    /* JADX INFO: renamed from: g */
    public boolean f25684g;

    /* JADX INFO: renamed from: i */
    public int f25686i;

    /* JADX INFO: renamed from: a */
    private Bundle f25678a = new Bundle();

    /* JADX INFO: renamed from: b */
    private List<Object> f25679b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private int f25680c = 0;

    /* JADX INFO: renamed from: d */
    private int f25681d = 0;

    /* JADX INFO: renamed from: h */
    private double f25685h = 0.0d;

    /* JADX INFO: renamed from: j */
    public int f25687j = -1;

    /* JADX INFO: renamed from: k */
    private boolean f25688k = true;

    /* JADX INFO: renamed from: l */
    private boolean f25689l = false;

    /* JADX INFO: renamed from: m */
    private boolean f25690m = false;

    /* JADX INFO: renamed from: g */
    public static C5254j m24998g() {
        if (f25677n == null) {
            synchronized (C5254j.class) {
                try {
                    if (f25677n == null) {
                        f25677n = new C5254j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25677n;
    }

    /* JADX INFO: renamed from: a */
    public void m25000a(double d10) {
        if (d10 >= 0.0d) {
            this.f25680c = (int) C7255b0.m37984a(d10);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAssistGuideModel", "updateCurCarSpeed-> speed = " + d10 + ", mCurCarSpeed = " + this.f25680c);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m25005b() {
        return this.f25690m;
    }

    /* JADX INFO: renamed from: c */
    public boolean m25007c() {
        return this.f25689l;
    }

    /* JADX INFO: renamed from: d */
    public boolean m25009d() {
        return this.f25688k && !C7255b0.m38005s();
    }

    /* JADX INFO: renamed from: e */
    public void m25010e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAssistGuideModel", "reset");
        }
        this.f25685h = 0.0d;
        this.f25680c = 0;
        this.f25687j = -1;
        this.f25681d = 0;
        List<Object> list = this.f25679b;
        if (list != null) {
            list.clear();
        }
        Bundle bundle = this.f25678a;
        if (bundle != null) {
            bundle.clear();
        }
        this.f25690m = false;
        m25008d(false);
    }

    /* JADX INFO: renamed from: f */
    public void m25011f() {
        this.f25685h = BNRouteGuider.getInstance().getCarProgress();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAssistGuideModel", "updateCarProgress " + this.f25685h);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25004b(boolean z10) {
        this.f25690m = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m25006c(boolean z10) {
    }

    /* JADX INFO: renamed from: d */
    public void m25008d(boolean z10) {
        this.f25689l = z10;
        if (z10) {
            return;
        }
        m25002a(0, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m25003a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAssistGuideModel", "setCurCarSpeedVisiable: " + z10);
        }
        this.f25688k = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m25002a(int i10, int i11) {
    }

    /* JADX INFO: renamed from: a */
    public void m25001a(float f10) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN) {
            this.f25681d = (int) C7255b0.m37984a(f10);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAssistGuideModel", "updateCurVdrSpeed-> speed = " + f10 + ", mCurVdrSpeed = " + this.f25681d);
        }
    }

    /* JADX INFO: renamed from: a */
    public double m24999a() {
        return this.f25685h;
    }
}
