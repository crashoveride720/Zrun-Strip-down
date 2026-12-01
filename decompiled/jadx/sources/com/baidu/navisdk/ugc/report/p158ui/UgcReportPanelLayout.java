package com.baidu.navisdk.ugc.report.p158ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class UgcReportPanelLayout extends FrameLayout {
    public UgcReportPanelLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m32850a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m32850a(Context context, AttributeSet attributeSet) {
        setBackgroundResource(C4662R.color.nsdk_ugc_menu_background);
        JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_navi_route_report_panel, this);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.UgcReportPanelLayout);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportPanelLayout_nsdk_panel_margin_left) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.UgcReportPanelLayout_nsdk_panel_margin_left, 0) : 0;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportPanelLayout_nsdk_panel_margin_right) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.UgcReportPanelLayout_nsdk_panel_margin_right, 0) : 0;
        typedArrayObtainStyledAttributes.recycle();
        setPadding(dimensionPixelSize, 0, dimensionPixelSize2, 0);
    }

    public UgcReportPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UgcReportPanelLayout(Context context) {
        this(context, null);
    }

    @TargetApi(21)
    public UgcReportPanelLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        m32850a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m32851a(int i10, int i11) {
        setPadding(i10, 0, i11, 0);
    }
}
