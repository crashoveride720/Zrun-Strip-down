package com.baidu.navisdk.cruiser.view.toolbar.views;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.p159ui.widget.nestedscroll.OuterScrollView;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public class CruiseOuterScrollView extends OuterScrollView {

    /* JADX INFO: renamed from: a */
    private int f22168a;

    /* JADX INFO: renamed from: b */
    private int f22169b;

    public CruiseOuterScrollView(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.p159ui.widget.nestedscroll.OuterScrollView
    public int getScreenHeight() {
        return this.mOrientation == 1 ? this.f22169b : this.f22168a;
    }

    @Override // com.baidu.navisdk.p159ui.widget.nestedscroll.OuterScrollView
    public void init(Context context) {
        this.f22168a = ScreenUtil.getInstance().getWidthPixels();
        this.f22169b = ScreenUtil.getInstance().getHeightPixels();
        super.init(context);
    }

    @Override // com.baidu.navisdk.p159ui.widget.nestedscroll.OuterScrollView
    public boolean isNeedStopScroll(int i10) {
        return false;
    }

    public CruiseOuterScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CruiseOuterScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
