package com.baidu.navisdk.p159ui.widget.ugc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class BNUgcReportFixBannerView extends ConstraintLayout {
    private View rightArrow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNUgcReportFixBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_ugc_report_fix_banner_layout, this);
        viewInflate.getClass();
        View viewFindViewById = viewInflate.findViewById(C4662R.id.right_arrow);
        viewFindViewById.getClass();
        this.rightArrow = viewFindViewById;
    }

    public final View getRightArrow() {
        return this.rightArrow;
    }

    public final void setBannerClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        View rootView = getRootView();
        if (rootView != null) {
            rootView.setOnClickListener(onClickListener);
        }
    }

    public final void setRightArrow(View view) {
        view.getClass();
        this.rightArrow = view;
    }

    public final void setRightArrowVisibility(int i10) {
        this.rightArrow.setVisibility(i10);
    }

    public /* synthetic */ BNUgcReportFixBannerView(Context context, AttributeSet attributeSet, int i10, C15509j c15509j) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BNUgcReportFixBannerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }
}
