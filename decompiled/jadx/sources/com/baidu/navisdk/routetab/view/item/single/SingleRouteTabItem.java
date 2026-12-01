package com.baidu.navisdk.routetab.view.item.single;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SingleRouteTabItem extends RouteTabItem {

    /* JADX INFO: renamed from: v */
    protected ConstraintLayout f29642v;

    /* JADX INFO: renamed from: w */
    protected ConstraintLayout f29643w;

    public SingleRouteTabItem(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        super.setSelected(z10);
        super.mo31282a(z10, i10, f10);
    }

    /* JADX INFO: renamed from: d */
    public void m31317d() {
        TextView textView = this.f29608f;
        boolean z10 = textView != null && textView.getVisibility() == 0;
        TextView textView2 = this.f29609g;
        boolean z11 = textView2 != null && textView2.getVisibility() == 0;
        TextView textView3 = this.f29611i;
        boolean z12 = textView3 != null && textView3.getVisibility() == 0;
        LinearLayout linearLayout = this.f29604b;
        if (linearLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            if (z10 || z11 || z12) {
                layoutParams.leftMargin = ScreenUtil.getInstance().dip2px(7);
            } else {
                layoutParams.leftMargin = 0;
            }
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public abstract String getTAG();

    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_selected_bg;
    }

    public int getTextColor() {
        return Color.parseColor("#3377FF");
    }

    public float getTextSize() {
        return 17.0f;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: h */
    public void mo31293h(C6414b.a aVar) {
        super.mo31293h(aVar);
        m31317d();
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public void initView() {
        super.initView();
        this.f29642v = (ConstraintLayout) findViewById(C4662R.id.first_row);
        this.f29643w = (ConstraintLayout) findViewById(C4662R.id.sec_row);
        TextView textView = this.f29606d;
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
        }
        TextView textView2 = this.f29607e;
        if (textView2 != null) {
            textView2.getPaint().setFakeBoldText(true);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: m */
    public void mo31298m(C6414b.a aVar) {
        TextView textView;
        String strM31292g = m31292g(aVar);
        if (this.f29610h != null) {
            if (TextUtils.isEmpty(strM31292g) || !((textView = this.f29608f) == null || textView.getVisibility() == 0)) {
                this.f29610h.setVisibility(8);
                return;
            }
            this.f29610h.setVisibility(0);
            this.f29610h.setText(strM31292g);
            this.f29610h.setTextColor(Color.parseColor(this.f29619q));
        }
    }

    public SingleRouteTabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SingleRouteTabItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_single_route_tab_item;
    }
}
