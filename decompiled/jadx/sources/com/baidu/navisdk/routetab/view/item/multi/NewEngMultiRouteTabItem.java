package com.baidu.navisdk.routetab.view.item.multi;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNMultiTabLabelTextView;
import com.baidu.navisdk.p159ui.widget.BNTabLabelTextView;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.tab.CarRouteTabView;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.yellowtipdata.model.C7489b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class NewEngMultiRouteTabItem extends MultiRouteTabItem {

    /* JADX INFO: renamed from: w */
    private CarRouteTabView f29640w;

    /* JADX INFO: renamed from: x */
    private int f29641x;

    public NewEngMultiRouteTabItem(Context context) {
        super(context);
        this.f29641x = 0;
    }

    /* JADX INFO: renamed from: c */
    private int m31315c(int i10) {
        CarRouteTabView carRouteTabView = this.f29640w;
        if (carRouteTabView == null || carRouteTabView.getTotalRoutTabCount() <= 3) {
            return this.f29639v;
        }
        int tabItemPadding = i10 + getTabItemPadding();
        int maxTabWidth = this.f29640w.getMaxTabWidth();
        if (!isSelected()) {
            maxTabWidth = this.f29640w.getUnselectedMaxTabWidth();
        }
        int i11 = this.f29639v;
        if (tabItemPadding <= i11) {
            return i11;
        }
        return tabItemPadding <= maxTabWidth ? tabItemPadding : maxTabWidth;
    }

    /* JADX INFO: renamed from: f */
    private void m31316f() {
        this.f29641x = 0;
        if (this.f29607e.getVisibility() == 0) {
            this.f29641x += ((int) this.f29607e.getPaint().measureText(this.f29607e.getText().toString())) + ScreenUtil.getInstance().dip2px(3);
        }
        if (this.f29608f.getVisibility() == 0) {
            this.f29641x += ((int) this.f29608f.getPaint().measureText(this.f29608f.getText().toString())) + ScreenUtil.getInstance().dip2px(15);
        }
        if (this.f29609g.getVisibility() == 0) {
            this.f29641x += ((int) this.f29609g.getPaint().measureText(this.f29609g.getText().toString())) + ScreenUtil.getInstance().dip2px(12);
        }
    }

    private int getTabItemPadding() {
        ScreenUtil screenUtil;
        int i10;
        if (isSelected()) {
            screenUtil = ScreenUtil.getInstance();
            i10 = 14;
        } else {
            screenUtil = ScreenUtil.getInstance();
            i10 = 9;
        }
        return screenUtil.dip2px(i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public boolean mo31283a(C7489b.b bVar, Boolean bool) {
        return bool.booleanValue() ? C7489b.f35884a.m39519a(bVar.m39529d(), 8) : C7489b.f35884a.m39519a(bVar.m39529d(), 4);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: b */
    public String mo31284b(int i10) {
        if (i10 == 0) {
            return "#FF813E";
        }
        if (i10 == 2) {
            return "#FF6E52";
        }
        if (i10 != 4) {
            return i10 != 5 ? "#11141A" : "#0FA47E";
        }
        return "#12B3B0";
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getStaticVehicleType() {
        return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "NewEngTabItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getTextBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_eng_time_text_pressed;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getUnSelectMaxLabels() {
        return 2;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: h */
    public void mo31293h(C6414b.a aVar) {
        int labelWidth;
        if (this.f29604b != null) {
            m31316f();
            ArrayList<C6414b.a.C21528a> arrayListM31256c = aVar.m31256c();
            if (arrayListM31256c == null || arrayListM31256c.size() < 1) {
                return;
            }
            this.f29640w = (CarRouteTabView) getRootView().findViewWithTag("CarRouteTabView");
            this.f29604b.removeAllViews();
            int size = arrayListM31256c.size();
            if (!isSelected() && getUnSelectMaxLabels() > 0) {
                size = Math.min(getUnSelectMaxLabels(), size);
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                if (isSelected()) {
                    if (TextUtils.isEmpty(arrayListM31256c.get(i10).f29571a)) {
                        BNMultiTabLabelTextView bNMultiTabLabelTextView = new BNMultiTabLabelTextView(getContext());
                        bNMultiTabLabelTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                        bNMultiTabLabelTextView.setLabelLineVisible(i10 != size + (-1));
                        m31278a(arrayListM31256c.get(i10).f29575e, bNMultiTabLabelTextView);
                        bNMultiTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                        bNMultiTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                        this.f29604b.addView(bNMultiTabLabelTextView);
                        labelWidth = bNMultiTabLabelTextView.getLabelWidth(arrayListM31256c.get(i10).f29572b, arrayListM31256c.get(i10).f29573c);
                    } else {
                        BNTabLabelTextView bNTabLabelTextView = new BNTabLabelTextView(getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                        layoutParams.rightMargin = ScreenUtil.getInstance().dip2px(2);
                        bNTabLabelTextView.setLayoutParams(layoutParams);
                        m31279a(arrayListM31256c.get(i10).f29575e, bNTabLabelTextView);
                        bNTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                        bNTabLabelTextView.setLabelIcon(arrayListM31256c.get(i10).f29571a);
                        bNTabLabelTextView.setTextColor(Color.parseColor("#FFFFFF"));
                        bNTabLabelTextView.setBackground(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_shape_ne_tab_label_bg));
                        this.f29604b.addView(bNTabLabelTextView);
                    }
                    i10++;
                } else {
                    BNMultiTabLabelTextView bNMultiTabLabelTextView2 = new BNMultiTabLabelTextView(getContext());
                    bNMultiTabLabelTextView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                    bNMultiTabLabelTextView2.setLabelLineVisible(i10 != size + (-1));
                    m31278a(arrayListM31256c.get(i10).f29575e, bNMultiTabLabelTextView2);
                    bNMultiTabLabelTextView2.setText(arrayListM31256c.get(i10).f29572b);
                    bNMultiTabLabelTextView2.setLabelIcon("");
                    bNMultiTabLabelTextView2.setTextColor(Color.parseColor(this.f29619q));
                    this.f29604b.addView(bNMultiTabLabelTextView2);
                    labelWidth = bNMultiTabLabelTextView2.getLabelWidth(arrayListM31256c.get(i10).f29572b, arrayListM31256c.get(i10).f29573c);
                }
                i11 += labelWidth;
                i10++;
            }
            this.f29639v = m31315c(Math.max(i11, this.f29641x));
        }
    }

    public NewEngMultiRouteTabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29641x = 0;
    }

    public NewEngMultiRouteTabItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29641x = 0;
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
        return C4662R.layout.nsdk_layout_new_eng_multi_route_tabs_item;
    }
}
