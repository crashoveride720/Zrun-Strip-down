package com.baidu.navisdk.routetab.view.item.multi;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.utils.C7432b;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultiRouteTabItem extends RouteTabItem {

    /* JADX INFO: renamed from: v */
    protected int f29639v;

    public MultiRouteTabItem(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        super.setSelected(z10);
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            ImageView imageView = this.f29612j;
            if (imageView != null) {
                imageView.setVisibility(z10 ? 0 : 8);
            }
            if (z10) {
                setBackgroundResource(getTabBackgroundDrawable());
            } else {
                setBackground(null);
            }
            mo31310e();
        }
        super.mo31282a(z10, i10, f10);
    }

    /* JADX INFO: renamed from: b */
    public int mo31309b(String str) {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m31314d() {
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        TextView textView3 = this.f29608f;
        if (textView3 != null && textView3.getVisibility() == 0 && C7432b.m39145a(this.f29608f)) {
            this.f29608f.setVisibility(8);
            ImageView imageView = this.f29613k;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView4 = this.f29610h;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        }
        TextView textView5 = this.f29608f;
        if (textView5 != null && textView5.getVisibility() == 0 && (textView = this.f29610h) != null && textView.getVisibility() == 4 && !C7432b.m39145a(this.f29610h) && (textView2 = this.f29610h) != null) {
            textView2.setVisibility(0);
        }
        TextView textView6 = this.f29609g;
        if (textView6 != null && textView6.getVisibility() == 0 && C7432b.m39145a(this.f29609g)) {
            TextView textView7 = this.f29608f;
            if (textView7 != null) {
                textView7.setVisibility(8);
                ImageView imageView2 = this.f29613k;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                TextView textView8 = this.f29610h;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            } else {
                this.f29609g.setVisibility(8);
                ImageView imageView3 = this.f29614l;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
            }
        }
        if (isSelected() || (linearLayout = this.f29604b) == null) {
            return;
        }
        if (linearLayout.getChildCount() > 2) {
            for (int i10 = 2; i10 < this.f29604b.getChildCount(); i10++) {
                View childAt = this.f29604b.getChildAt(i10);
                Rect rect = new Rect();
                if (!childAt.getGlobalVisibleRect(rect) || rect.right - rect.left < childAt.getWidth()) {
                    this.f29604b.removeViewAt(i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo31310e() {
        if (isSelected()) {
            setPadding(ScreenUtil.getInstance().dip2px(9), ScreenUtil.getInstance().dip2px(5), ScreenUtil.getInstance().dip2px(9), ScreenUtil.getInstance().dip2px(5));
        } else {
            setPadding(ScreenUtil.getInstance().dip2px(7), ScreenUtil.getInstance().dip2px(5), ScreenUtil.getInstance().dip2px(0), ScreenUtil.getInstance().dip2px(5));
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public abstract String getTAG();

    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_selected_bg;
    }

    public int getTabItemWidth() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29603a, "getTabItemWidth -- > tabItemWidth = " + this.f29639v);
        }
        return this.f29639v;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public void initView() {
        super.initView();
        TextView textView = this.f29606d;
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: k */
    public void mo31296k(C6414b.a aVar) {
        super.mo31296k(aVar);
        TextView textView = this.f29606d;
        if (textView != null) {
            textView.setTextSize(18.0f);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: m */
    public void mo31298m(C6414b.a aVar) {
        TextView textView;
        if (this.f29623u <= 2) {
            super.mo31298m(aVar);
            return;
        }
        if (isSelected() && ((textView = this.f29609g) == null || textView.getVisibility() != 0)) {
            super.mo31298m(aVar);
            return;
        }
        TextView textView2 = this.f29610h;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public void setTabItemWidth(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29603a, "setTabItemWidth -- > tabItemWidth = " + i10);
        }
        this.f29639v = i10;
    }

    public void setTrafficLightVisible(boolean z10) {
        TextView textView = this.f29608f;
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setWidth(int i10) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i10;
        setLayoutParams(layoutParams);
        requestLayout();
        invalidate();
    }

    public MultiRouteTabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MultiRouteTabItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public String mo31277a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_multi_route_tabs_item;
    }
}
