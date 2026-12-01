package com.baidu.navisdk.routetab.view.item.vertical;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNTabLabelTextView;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SingleRouteTabVerticalItem extends SingleRouteTabItem {
    public SingleRouteTabVerticalItem(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        setSelected(z10);
        super.mo31282a(z10, i10, f10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public abstract String getTAG();

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_vertical_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: h */
    public void mo31293h(C6414b.a aVar) {
        LinearLayout linearLayout = this.f29604b;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ArrayList<C6414b.a.C21528a> arrayListM31256c = aVar.m31256c();
            int size = arrayListM31256c.size();
            if (!isSelected() && getUnSelectMaxLabels() > 0) {
                size = Math.min(getUnSelectMaxLabels(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                BNTabLabelTextView bNTabLabelTextView = new BNTabLabelTextView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (i10 != 0) {
                    layoutParams.leftMargin = ScreenUtil.getInstance().dip2px(2);
                }
                bNTabLabelTextView.setLayoutParams(layoutParams);
                m31279a(arrayListM31256c.get(i10).f29575e, bNTabLabelTextView);
                this.f29604b.addView(bNTabLabelTextView);
                if (arrayListM31256c.size() == 1 && isSelected()) {
                    bNTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b, arrayListM31256c.get(i10).f29573c);
                } else {
                    bNTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                }
                if (isSelected()) {
                    bNTabLabelTextView.setLabelIcon(arrayListM31256c.get(i10).f29571a);
                    if (TextUtils.isEmpty(arrayListM31256c.get(i10).f29571a)) {
                        bNTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                        bNTabLabelTextView.setBackgroundColor(m31275a(arrayListM31256c.get(i10).f29574d));
                    } else {
                        bNTabLabelTextView.setTextColor(Color.parseColor("#FFFFFF"));
                        bNTabLabelTextView.setBackground(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_shape_ne_tab_label_bg));
                    }
                } else {
                    bNTabLabelTextView.setLabelIcon("");
                    bNTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                    bNTabLabelTextView.setBackgroundColor(m31275a(3));
                }
                bNTabLabelTextView.setTextSize(15.0f);
            }
        }
        m31317d();
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        super.setSelected(z10);
        ImageView imageView = this.f29612j;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
        if (z10) {
            setBackgroundResource(getTabBackgroundDrawable());
        } else {
            setBackground(null);
        }
    }

    public SingleRouteTabVerticalItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SingleRouteTabVerticalItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_route_tab_vertical_item;
    }
}
