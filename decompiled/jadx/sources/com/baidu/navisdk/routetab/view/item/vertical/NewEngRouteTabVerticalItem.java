package com.baidu.navisdk.routetab.view.item.vertical;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNMultiTabLabelTextView;
import com.baidu.navisdk.p159ui.widget.BNTabLabelTextView;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.yellowtipdata.model.C7489b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes2.dex */
public class NewEngRouteTabVerticalItem extends SingleRouteTabVerticalItem {
    public NewEngRouteTabVerticalItem(Context context) {
        super(context);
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

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "NewEngRouteTabVerticalItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_vertical_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getTextBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_eng_time_text_pressed;
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public int getTextColor() {
        return C14715a.m76421b(getContext(), C4662R.color.nsdk_new_energy_text_green);
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public float getTextSize() {
        return 19.0f;
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: h */
    public void mo31293h(C6414b.a aVar) {
        super.mo31293h(aVar);
        if (this.f29604b != null) {
            ArrayList<C6414b.a.C21528a> arrayListM31256c = aVar.m31256c();
            if (arrayListM31256c == null || arrayListM31256c.size() < 1) {
                return;
            }
            this.f29604b.removeAllViews();
            int i10 = 0;
            while (i10 < arrayListM31256c.size()) {
                if (!isSelected()) {
                    BNMultiTabLabelTextView bNMultiTabLabelTextView = new BNMultiTabLabelTextView(getContext());
                    bNMultiTabLabelTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                    m31278a(arrayListM31256c.get(i10).f29575e, bNMultiTabLabelTextView);
                    bNMultiTabLabelTextView.setLabelLineVisible(i10 != arrayListM31256c.size() - 1);
                    bNMultiTabLabelTextView.setLabelIcon("");
                    bNMultiTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                    bNMultiTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                    bNMultiTabLabelTextView.setTextBold(false);
                    bNMultiTabLabelTextView.setTextSize(15.0f);
                    this.f29604b.addView(bNMultiTabLabelTextView);
                } else if (TextUtils.isEmpty(arrayListM31256c.get(i10).f29571a)) {
                    BNMultiTabLabelTextView bNMultiTabLabelTextView2 = new BNMultiTabLabelTextView(getContext());
                    bNMultiTabLabelTextView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                    m31278a(arrayListM31256c.get(i10).f29575e, bNMultiTabLabelTextView2);
                    bNMultiTabLabelTextView2.setLabelLineVisible(i10 != arrayListM31256c.size() - 1);
                    bNMultiTabLabelTextView2.setLabelIcon(arrayListM31256c.get(i10).f29571a);
                    bNMultiTabLabelTextView2.setText(arrayListM31256c.get(i10).f29572b);
                    bNMultiTabLabelTextView2.setTextColor(Color.parseColor(this.f29619q));
                    bNMultiTabLabelTextView2.setTextBold(false);
                    bNMultiTabLabelTextView2.setTextSize(15.0f);
                    this.f29604b.addView(bNMultiTabLabelTextView2);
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
                    bNTabLabelTextView.setTextSize(15.0f);
                }
                i10++;
            }
        }
        m31317d();
    }

    public NewEngRouteTabVerticalItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NewEngRouteTabVerticalItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_new_eng_route_tab_vertical_item;
    }
}
