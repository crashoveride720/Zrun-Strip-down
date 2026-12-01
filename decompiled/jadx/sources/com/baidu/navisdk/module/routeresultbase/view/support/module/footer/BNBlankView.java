package com.baidu.navisdk.module.routeresultbase.view.support.module.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BNBlankView extends View {

    /* JADX INFO: renamed from: a */
    private int f25882a;

    public BNBlankView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        this.f25882a = i10;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(-1, i11);
        if (this.f25882a <= 0) {
            this.f25882a = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rr_bottom_footer_height) + ScreenUtil.getInstance().dip2px(20);
        }
        setMeasuredDimension(getMeasuredWidth(), this.f25882a);
    }
}
