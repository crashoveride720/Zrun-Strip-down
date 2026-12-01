package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes3.dex */
public class EmptyTopLayout extends FrameLayout {
    private boolean isHide4ICarLand;

    public EmptyTopLayout(Context context, boolean z10) {
        super(context);
        this.isHide4ICarLand = z10;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.EmptyTopLayout);
        this.isHide4ICarLand = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.EmptyTopLayout_bn_sHide4ICarLand, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        boolean zMo21352h;
        boolean zMo21354j;
        boolean zMo21346b;
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        int statusBarHeightFullScreen = 0;
        if (abstractC4714bM21157g != null) {
            zMo21352h = abstractC4714bM21157g.mo21250c0().mo21352h();
            zMo21354j = abstractC4714bM21157g.mo21250c0().mo21354j();
            zMo21346b = abstractC4714bM21157g.mo21250c0().mo21346b();
        } else {
            zMo21352h = true;
            zMo21354j = false;
            zMo21346b = true;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("EmptyTopLayout", "onMeasure: " + zMo21352h + SystemInfoUtil.COMMA + this.isHide4ICarLand + SystemInfoUtil.COMMA + zMo21354j + SystemInfoUtil.COMMA + zMo21346b);
        }
        if (!zMo21352h) {
            if (!zMo21354j || this.isHide4ICarLand) {
                super.onMeasure(i10, i11);
                return;
            } else {
                super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_16dp), MemoryConstants.f12967GB));
                return;
            }
        }
        if (!this.isHide4ICarLand || !zMo21354j || zMo21346b) {
            statusBarHeightFullScreen = ScreenUtil.getInstance().getStatusBarHeightFullScreen(getContext());
            if (zMo21354j) {
                statusBarHeightFullScreen += JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_status_bar_add_height);
            }
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(statusBarHeightFullScreen, MemoryConstants.f12967GB));
    }

    public EmptyTopLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isHide4ICarLand = false;
        init(context, attributeSet);
    }

    public EmptyTopLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isHide4ICarLand = false;
        init(context, attributeSet);
    }
}
