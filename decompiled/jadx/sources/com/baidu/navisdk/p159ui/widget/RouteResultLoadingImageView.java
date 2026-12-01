package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes3.dex */
public class RouteResultLoadingImageView extends LoadingAnimViewNew {
    public RouteResultLoadingImageView(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.p159ui.widget.LoadingAnimViewNew
    public void setExactlySize(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE || mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(ScreenUtil.getInstance().dip2px(60), ScreenUtil.getInstance().dip2px(60));
            this.backWidth = ScreenUtil.getInstance().dip2px(30);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.LoadingAnimViewNew
    public void setInitAttr(AttributeSet attributeSet, int i10) {
        this.backColor = Color.parseColor("#cccccc");
        this.centerImageId = C4662R.drawable.route_loading_15;
        this.backAnimId = C4662R.anim.normal_back_circle_set;
        this.centerAnimId = C4662R.anim.normal_center_image_set;
        this.isAutoStart = true;
    }

    public RouteResultLoadingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RouteResultLoadingImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
