package com.baidu.navisdk.pronavi.carlogooffset.strategy;

import android.os.Bundle;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5744f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.strategy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5437c extends AbstractC5435a {

    /* JADX INFO: renamed from: a */
    private final int f26495a = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.bnav_j_bottom_bar_height);

    /* JADX INFO: renamed from: b */
    private final int f26496b = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_87dp);

    /* JADX INFO: renamed from: c */
    private final int f26497c = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.bnav_j_guide_panel_height);

    /* JADX INFO: renamed from: d */
    private final float f26498d = JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_65dp);

    /* JADX INFO: renamed from: e */
    private final int f26499e = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_40dp);

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final C20232n<Integer, Integer> m26232a(boolean z10, C5978b c5978b, Bundle bundle) {
        int iM35362x;
        int iM28057a;
        C5744f c5744f;
        int i10;
        int iM35341r;
        int i11 = 0;
        boolean z11 = bundle != null ? bundle.getBoolean("isEnlargeShow", false) : false;
        if (z10) {
            if (bundle == null || !bundle.containsKey("height")) {
                iM28057a = (c5978b == null || (c5744f = (C5744f) c5978b.mo25969c(C5744f.class)) == null) ? this.f26496b : C5744f.m28057a(c5744f, 0, 1, null);
            } else {
                iM28057a = bundle.getInt("height");
            }
            int heightPixels = ScreenUtil.getInstance().getHeightPixels();
            int i12 = heightPixels / 2;
            if (z11) {
                iM35341r = C6828x.m34987a().m35341r();
                i10 = 0;
            } else {
                i10 = this.f26499e;
                iM35341r = 0;
            }
            int iM37608p = C7050b.m37608p();
            int i13 = this.f26497c;
            int i14 = (i12 - (((((((((heightPixels - iM37608p) - i13) - iM35341r) - iM28057a) - this.f26495a) / 2) + iM37608p) + i13) + iM35341r)) - i10;
            iM35362x = 0;
            i11 = i14;
        } else {
            iM35362x = C6828x.m34987a().m35362x() / 2;
        }
        return new C20232n<>(Integer.valueOf(iM35362x), Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: b */
    private final C20232n<Integer, Integer> m26233b(boolean z10, C5978b c5978b, Bundle bundle) {
        int iM35362x;
        int heightPixels;
        int iM28057a;
        C5744f c5744f;
        if (z10) {
            iM35362x = 0;
            if (bundle == null || !bundle.containsKey("height")) {
                iM28057a = (c5978b == null || (c5744f = (C5744f) c5978b.mo25969c(C5744f.class)) == null) ? this.f26496b : C5744f.m28057a(c5744f, 0, 1, null);
            } else {
                iM28057a = bundle.getInt("height");
            }
            heightPixels = (int) ((ScreenUtil.getInstance().getHeightPixels() / 2) - (((ScreenUtil.getInstance().getHeightPixels() - iM28057a) - this.f26495a) - this.f26498d));
        } else {
            iM35362x = C6828x.m34987a().m35362x() / 2;
            heightPixels = -((ScreenUtil.getInstance().getWidthPixels() / 2) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_map_status_y_offset));
        }
        return new C20232n<>(Integer.valueOf(iM35362x), Integer.valueOf(heightPixels));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.strategy.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a
    /* JADX INFO: renamed from: a */
    public C20232n<Integer, Integer> mo26229a(int i10, int i11, C5978b c5978b, Bundle bundle) {
        boolean z10 = i10 != 2;
        if (i11 == 2) {
            return m26232a(z10, c5978b, bundle);
        }
        return m26233b(z10, c5978b, bundle);
    }

    @Override // com.baidu.navisdk.pronavi.carlogooffset.strategy.AbstractC5435a, com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a
    /* JADX INFO: renamed from: a */
    public String mo26228a() {
        return "RGJModelOffsetStrategy";
    }
}
