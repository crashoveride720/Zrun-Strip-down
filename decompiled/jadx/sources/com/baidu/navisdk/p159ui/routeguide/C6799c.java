package com.baidu.navisdk.p159ui.routeguide;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6799c {

    /* JADX INFO: renamed from: f */
    private static C6799c f32181f;

    /* JADX INFO: renamed from: a */
    private boolean f32182a = false;

    /* JADX INFO: renamed from: b */
    private int f32183b = 0;

    /* JADX INFO: renamed from: c */
    private int f32184c = 0;

    /* JADX INFO: renamed from: d */
    private int f32185d = 0;

    /* JADX INFO: renamed from: e */
    private int f32186e = 0;

    private C6799c() {
    }

    /* JADX INFO: renamed from: f */
    public static C6799c m34298f() {
        if (f32181f == null) {
            synchronized (C6799c.class) {
                f32181f = new C6799c();
            }
        }
        return f32181f;
    }

    /* JADX INFO: renamed from: a */
    public int m34299a() {
        if (this.f32183b == 0) {
            this.f32183b = BNSettingManager.getCarIconOffsetForLightNavi()[0];
        }
        return this.f32183b;
    }

    /* JADX INFO: renamed from: b */
    public int m34302b() {
        if (this.f32185d == 0 || !C4820j.m21710e()) {
            if (BNSettingManager.getUserCarIconOffsetForNavi()[0] == 0) {
                this.f32185d = BNSettingManager.getCarIconOffsetForNavi()[0];
            } else {
                this.f32185d = BNSettingManager.getUserCarIconOffsetForNavi()[0];
            }
        }
        return this.f32185d;
    }

    /* JADX INFO: renamed from: c */
    public int m34304c() {
        if (this.f32184c == 0) {
            this.f32184c = BNSettingManager.getCarIconOffsetForLightNavi()[1];
        }
        return this.f32184c;
    }

    /* JADX INFO: renamed from: d */
    public int m34305d() {
        if (this.f32186e == 0 || !C4820j.m21710e()) {
            if (BNSettingManager.getUserCarIconOffsetForNavi()[1] == 0) {
                this.f32186e = BNSettingManager.getCarIconOffsetForNavi()[1];
            } else {
                this.f32186e = BNSettingManager.getUserCarIconOffsetForNavi()[1];
            }
            if (C6851a.m35113X1().m35333p() != 0) {
                int i10 = C5044f.m23195c().f24119c.f24280a0;
                int i11 = this.f32186e;
                if (i10 != 0) {
                    this.f32186e = i11 + ScreenUtil.getInstance().dip2px(C5044f.m23195c().f24119c.f24280a0);
                } else {
                    this.f32186e = i11 + ScreenUtil.getInstance().dip2px(69);
                }
            }
        }
        return this.f32186e;
    }

    /* JADX INFO: renamed from: e */
    public boolean m34306e() {
        return this.f32182a;
    }

    /* JADX INFO: renamed from: a */
    public void m34300a(int i10, int i11) {
        this.f32183b = i10;
        this.f32184c = i11;
        BNSettingManager.setCarIconOffsetForLightNavi(i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m34301a(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public void m34303b(boolean z10) {
        this.f32182a = z10;
    }
}
