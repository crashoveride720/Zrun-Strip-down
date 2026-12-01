package com.baidu.navisdk.pronavi.jmode.p145vm;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5744f extends C5429d {

    /* JADX INFO: renamed from: c */
    private int f27661c;

    /* JADX INFO: renamed from: b */
    private final int f27660b = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_80dp);

    /* JADX INFO: renamed from: d */
    private final C4750d<Integer> f27662d = new C4750d<>(0);

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m28057a(C5744f c5744f, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = c5744f.f27660b;
        }
        return c5744f.m28059a(i10);
    }

    /* JADX INFO: renamed from: d */
    private final void m28058d() {
        this.f27662d.setValue(Integer.valueOf(this.f27661c));
    }

    /* JADX INFO: renamed from: b */
    public final void m28060b(int i10) {
        if (this.f27661c != i10) {
            this.f27661c = i10;
            m28058d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m28059a(int i10) {
        int i11 = this.f27661c;
        return i11 <= 0 ? i10 : i11;
    }
}
