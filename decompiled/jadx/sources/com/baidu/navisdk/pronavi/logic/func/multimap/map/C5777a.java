package com.baidu.navisdk.pronavi.logic.func.multimap.map;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.navimap.C5387a;
import com.baidu.navisdk.pronavi.p139hd.AbstractC5626b;
import com.baidu.navisdk.pronavi.p139hd.C5627c;
import com.baidu.navisdk.pronavi.p139hd.RGHDMapGestureManager;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.map.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5777a extends AbstractC5626b {

    /* JADX INFO: renamed from: l */
    private int f27753l;

    /* JADX INFO: renamed from: m */
    private int f27754m;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.p139hd.AbstractC5626b
    /* JADX INFO: renamed from: a */
    public void mo27423a(C7504b c7504b, int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f("setXYOffset isPortrait = " + z10 + ", mapHeight = " + this.f27754m);
        }
        if (c7504b == null) {
            return;
        }
        c7504b.f36064i = 0L;
        if (z10) {
            c7504b.f36065j = -((this.f27754m / 4) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_30dp));
            return;
        }
        boolean zM27437g = m27437g();
        int i11 = this.f27754m;
        if (zM27437g) {
            c7504b.f36065j = -((i11 / 4) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_10dp));
        } else {
            c7504b.f36065j = -((i11 / 4) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_20dp));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28198b(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RG2DSecondMap", "setMapElementShow: ");
        }
        C5387a c5387aM27430c = m27430c();
        c5387aM27430c.getClass();
        c5387aM27430c.m25875a(i10, z10);
    }

    @Override // com.baidu.navisdk.pronavi.p139hd.AbstractC5626b
    /* JADX INFO: renamed from: i */
    public C5627c mo27439i() {
        C5627c c5627c = new C5627c(true);
        c5627c.m27463l(false);
        c5627c.m27461j(false);
        c5627c.m27462k(false);
        c5627c.m27454f(false);
        c5627c.m27456g(false);
        c5627c.m27458h(false);
        c5627c.m27460i(false);
        c5627c.m27446b(true);
        c5627c.m27444a(true);
        c5627c.m27452e(true);
        c5627c.m27450d(false);
        c5627c.m27464m(true);
        c5627c.m27448c(false);
        return c5627c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.map.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28197a(int i10, int i11, int i12, int i13) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RG2DSecondMap", "onOrientationChange --> orientation =  " + i10 + ", mapWidth = " + i11 + ", mapHeight = " + i12);
        }
        this.f27753l = i11;
        this.f27754m = i12;
        m27432c(i10 != 2);
        mo21254a(m27419a(), m27438h());
        m27428b(m27419a(), i13, m27438h());
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4717e
    /* JADX INFO: renamed from: a */
    public void mo21254a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RG2DSecondMap", "setShowRect: " + i10 + ",:" + z10);
        }
        Rect rect = new Rect();
        rect.left = 0;
        rect.top = 0;
        rect.right = this.f27753l;
        rect.bottom = this.f27754m;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RG2DSecondMap", "setShowRect: " + rect);
        }
        C5387a c5387aM27430c = m27430c();
        if (c5387aM27430c != null) {
            c5387aM27430c.m25877a(rect);
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m28196a(Context context, int i10, int i11, int i12, boolean z10) {
        context.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RG2DSecondMap", "onCreate --> orientation =  " + i12 + ", mapWidth = " + i10 + ", mapHeight = " + i11 + ", isICar=" + z10);
        }
        this.f27753l = i10;
        this.f27754m = i11;
        View viewM27420a = super.m27420a(context, i12, "2DSecondMap", z10);
        m28198b(11, false);
        return viewM27420a;
    }

    @Override // com.baidu.navisdk.pronavi.p139hd.AbstractC5626b
    /* JADX INFO: renamed from: a */
    public boolean mo27425a(int i10) {
        if (i10 != 0 && i10 != 3) {
            return true;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38117c()) {
            return false;
        }
        enumC7268i.m38116c("RG2DSecondMap", "setMapStatus: to normal");
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p139hd.AbstractC5626b
    /* JADX INFO: renamed from: a */
    public void mo27421a(int i10, int i11, boolean z10) {
        super.mo27421a(i10, i11, z10);
        RGHDMapGestureManager rGHDMapGestureManagerM27426b = m27426b();
        if (rGHDMapGestureManagerM27426b != null) {
            rGHDMapGestureManagerM27426b.m27414a(i11 != 3);
        }
        C5387a c5387aM27430c = m27430c();
        c5387aM27430c.getClass();
        c5387aM27430c.m25890d(i11);
    }
}
