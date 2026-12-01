package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.base.C5429d;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5565n extends C5429d {

    /* JADX INFO: renamed from: b */
    private int f27073b = 1;

    /* JADX INFO: renamed from: c */
    private boolean f27074c = true;

    /* JADX INFO: renamed from: a */
    public final void m27101a(int i10) {
        BNRouteGuider.getInstance().setRouteDemoSpeed(i10);
        this.f27073b = i10;
    }

    /* JADX INFO: renamed from: d */
    public final int m27103d() {
        return this.f27073b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m27104e() {
        return this.f27074c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m27105f() {
        if (C7086h.m37839a()) {
            return false;
        }
        if (this.f27074c) {
            BNRouteGuider.getInstance().pauseRouteGuide();
        } else {
            BNRouteGuider.getInstance().resumeRouteGuide();
        }
        m27102a(!this.f27074c);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m27106g() {
        this.f27074c = true;
        this.f27073b = 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m27102a(boolean z10) {
        this.f27074c = z10;
    }
}
