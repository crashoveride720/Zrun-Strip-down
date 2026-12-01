package com.baidu.navisdk.routetab.view.item.multi;

import android.content.Context;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.widget.BNMultiTabLabelTextView;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.tab.CarRouteTabView;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.yellowtipdata.model.C7489b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CarMultiRouteTabItem extends MultiRouteTabItem {

    /* JADX INFO: renamed from: w */
    private CarRouteTabView f29637w;

    /* JADX INFO: renamed from: x */
    private int f29638x;

    public CarMultiRouteTabItem(Context context) {
        super(context);
        this.f29638x = 0;
    }

    /* JADX INFO: renamed from: c */
    private int m31312c(int i10) {
        CarRouteTabView carRouteTabView = this.f29637w;
        if (carRouteTabView == null || carRouteTabView.getTotalRoutTabCount() <= 3) {
            return this.f29639v;
        }
        int tabItemPadding = i10 + getTabItemPadding();
        int maxTabWidth = this.f29637w.getMaxTabWidth();
        if (!isSelected()) {
            maxTabWidth = this.f29637w.getUnselectedMaxTabWidth();
        }
        int i11 = this.f29639v;
        if (tabItemPadding <= i11) {
            return i11;
        }
        return tabItemPadding <= maxTabWidth ? tabItemPadding : maxTabWidth;
    }

    /* JADX INFO: renamed from: f */
    private void m31313f() {
        this.f29638x = 0;
        if (this.f29607e.getVisibility() == 0) {
            this.f29638x += ((int) this.f29607e.getPaint().measureText(this.f29607e.getText().toString())) + ScreenUtil.getInstance().dip2px(3);
        }
        if (this.f29608f.getVisibility() == 0) {
            this.f29638x += ((int) this.f29608f.getPaint().measureText(this.f29608f.getText().toString())) + ScreenUtil.getInstance().dip2px(15);
        }
        if (this.f29609g.getVisibility() == 0) {
            this.f29638x += ((int) this.f29609g.getPaint().measureText(this.f29609g.getText().toString())) + ScreenUtil.getInstance().dip2px(12);
        }
    }

    private int getTabItemPadding() {
        return isSelected() ? ScreenUtil.getInstance().dip2px(18) : ScreenUtil.getInstance().dip2px(10);
    }

    private int getTagIconWidth() {
        ImageView imageView = this.f29612j;
        return (imageView == null || imageView.getWidth() == 0) ? ScreenUtil.getInstance().dip2px(12) : this.f29612j.getWidth() + ScreenUtil.getInstance().dip2px(6);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public boolean mo31283a(C7489b.b bVar, Boolean bool) {
        return bool.booleanValue() ? C7489b.f35884a.m39519a(bVar.m39529d(), 2) : C7489b.f35884a.m39519a(bVar.m39529d(), 1);
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    /* JADX INFO: renamed from: b */
    public int mo31309b(String str) {
        float tabItemPadding;
        int iDip2px;
        String eTAInCarPage = JNIGuidanceControl.getInstance().getETAInCarPage(Integer.parseInt(str));
        TextPaint paint = this.f29606d.getPaint();
        if (TextUtils.isEmpty(eTAInCarPage)) {
            eTAInCarPage = "";
        }
        float fMeasureText = paint.measureText(eTAInCarPage);
        if (this.f29606d == null) {
            return super.mo31309b(str);
        }
        if (!isSelected() || this.f29612j == null) {
            tabItemPadding = fMeasureText + getTabItemPadding();
            iDip2px = ScreenUtil.getInstance().dip2px(6);
        } else {
            tabItemPadding = fMeasureText + getTabItemPadding();
            iDip2px = getTagIconWidth();
        }
        return (int) (tabItemPadding + iDip2px);
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    /* JADX INFO: renamed from: e */
    public void mo31310e() {
        if (isSelected()) {
            setPadding(ScreenUtil.getInstance().dip2px(9), ScreenUtil.getInstance().dip2px(5), ScreenUtil.getInstance().dip2px(9), ScreenUtil.getInstance().dip2px(5));
        } else {
            setPadding(ScreenUtil.getInstance().dip2px(7), ScreenUtil.getInstance().dip2px(5), ScreenUtil.getInstance().dip2px(2), ScreenUtil.getInstance().dip2px(5));
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getStaticVehicleType() {
        return "1";
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "CarRouteTabItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getTextBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_car_time_text_pressed;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getUnSelectMaxLabels() {
        return 2;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: h */
    public void mo31293h(C6414b.a aVar) {
        if (this.f29604b != null) {
            m31313f();
            ArrayList<C6414b.a.C21528a> arrayListM31256c = aVar.m31256c();
            if (arrayListM31256c == null || arrayListM31256c.size() < 1) {
                return;
            }
            this.f29637w = (CarRouteTabView) getRootView().findViewWithTag("CarRouteTabView");
            this.f29604b.removeAllViews();
            int size = arrayListM31256c.size();
            if (!isSelected() && getUnSelectMaxLabels() > 0) {
                size = Math.min(getUnSelectMaxLabels(), size);
            }
            int i10 = 0;
            int labelWidth = 0;
            while (i10 < size) {
                BNMultiTabLabelTextView bNMultiTabLabelTextView = new BNMultiTabLabelTextView(getContext());
                bNMultiTabLabelTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                m31278a(arrayListM31256c.get(i10).f29575e, bNMultiTabLabelTextView);
                bNMultiTabLabelTextView.setLabelLineVisible(i10 != size + (-1));
                bNMultiTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                if (isSelected()) {
                    bNMultiTabLabelTextView.setLabelIcon(arrayListM31256c.get(i10).f29571a);
                    if (TextUtils.isEmpty(arrayListM31256c.get(i10).f29571a)) {
                        bNMultiTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                    } else {
                        bNMultiTabLabelTextView.setTextColor(Color.parseColor("#FFFFFF"));
                    }
                } else {
                    bNMultiTabLabelTextView.setLabelIcon("");
                    bNMultiTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                }
                this.f29604b.addView(bNMultiTabLabelTextView);
                labelWidth += bNMultiTabLabelTextView.getLabelWidth(arrayListM31256c.get(i10).f29572b, arrayListM31256c.get(i10).f29573c);
                i10++;
            }
            this.f29639v = m31312c(Math.max(labelWidth, this.f29638x));
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: k */
    public void mo31296k(C6414b.a aVar) {
        super.mo31296k(aVar);
        TextView textView = this.f29606d;
        if (textView != null) {
            if (this.f29617o) {
                textView.setTextSize(1, 17.0f);
            } else {
                textView.setTextSize(1, 18.0f);
            }
        }
    }

    public CarMultiRouteTabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29638x = 0;
    }

    public CarMultiRouteTabItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29638x = 0;
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            TextView textView = this.f29606d;
            if (z10) {
                textView.setBackgroundResource(getTextBackgroundDrawable());
            } else {
                textView.setBackgroundResource(C4662R.drawable.nsdk_drawable_time_text_normal);
            }
        }
        super.mo31282a(z10, i10, f10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_car_multi_route_tabs_item;
    }
}
