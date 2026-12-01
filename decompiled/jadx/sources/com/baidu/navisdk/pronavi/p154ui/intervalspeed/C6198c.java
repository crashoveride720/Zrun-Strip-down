package com.baidu.navisdk.pronavi.p154ui.intervalspeed;

import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.speed.C6356a;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.C6364c;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e;
import com.baidu.navisdk.pronavi.util.C6378a;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.intervalspeed.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6198c extends C6356a {
    public /* synthetic */ C6198c(C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(c5978b, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public int mo28875a(boolean z10) {
        return C4662R.drawable.bnav_common_speed_bg;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: b */
    public int mo30291b(boolean z10) {
        if (z10) {
            return C4662R.drawable.bn_rg_ic_2d_speed_over_inner;
        }
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: d */
    public int mo30292d(boolean z10) {
        return z10 ? C4662R.drawable.bn_rg_ic_2d_speed_over_inner : C4662R.drawable.bn_rg_ic_2d_speed_normal_inner;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: e */
    public int mo30293e(boolean z10) {
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: f */
    public int mo30294f(boolean z10) {
        return z10 ? C4662R.color.nsdk_interval_cur_over_speed_color : C4662R.color.nsdk_interval_cur_speed_color;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    public int getLayoutId() {
        return C6378a.f29433a.m31110k() ? C4662R.layout.bnav_layout_rg_icar_speed_view : C4662R.layout.bnav_layout_rg_2d_speed_view;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    public InterfaceC6366e getRealAnimationHelper() {
        View mInnerView = getMInnerView();
        mInnerView.getClass();
        return new C6364c(this, mInnerView);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6356a, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    public Typeface getSpeedUnitStyle() {
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        typefaceDefaultFromStyle.getClass();
        return typefaceDefaultFromStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6198c(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b, attributeSet, i10);
        c5978b.getClass();
    }
}
