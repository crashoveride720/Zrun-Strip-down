package com.baidu.navisdk.pronavi.jmode.p144ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5744f;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJVirtualHumanLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private C5744f f27558a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGJVirtualHumanLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        this.f27558a = (C5744f) C6784b.m34169g0().m34245v().mo25969c(C5744f.class);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C5744f c5744f = this.f27558a;
        if (c5744f != null) {
            c5744f.m28060b(i13 - i11);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGJVirtualHumanLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGJVirtualHumanLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ RGJVirtualHumanLayout(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGJVirtualHumanLayout(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }
}
