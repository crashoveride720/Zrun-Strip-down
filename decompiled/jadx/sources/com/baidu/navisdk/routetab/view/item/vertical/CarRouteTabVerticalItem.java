package com.baidu.navisdk.routetab.view.item.vertical;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNMultiTabLabelTextView;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.yellowtipdata.model.C7489b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CarRouteTabVerticalItem extends SingleRouteTabVerticalItem {
    public CarRouteTabVerticalItem(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public boolean mo31283a(C7489b.b bVar, Boolean bool) {
        return bool.booleanValue() ? C7489b.f35884a.m39519a(bVar.m39529d(), 2) : C7489b.f35884a.m39519a(bVar.m39529d(), 1);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getStaticVehicleType() {
        return "1";
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "CarRouteTabVerticalItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_vertical_selected_bg;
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
                BNMultiTabLabelTextView bNMultiTabLabelTextView = new BNMultiTabLabelTextView(getContext());
                bNMultiTabLabelTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                m31278a(arrayListM31256c.get(i10).f29575e, bNMultiTabLabelTextView);
                bNMultiTabLabelTextView.setLabelLineVisible(i10 != arrayListM31256c.size() - 1);
                if (arrayListM31256c.size() == 1 && isSelected()) {
                    bNMultiTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b, arrayListM31256c.get(i10).f29573c);
                } else {
                    bNMultiTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                }
                bNMultiTabLabelTextView.setTextBold(false);
                bNMultiTabLabelTextView.setTextSize(15.0f);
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
                i10++;
            }
        }
        m31317d();
    }

    public CarRouteTabVerticalItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CarRouteTabVerticalItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_car_route_tab_vertical_item;
    }
}
