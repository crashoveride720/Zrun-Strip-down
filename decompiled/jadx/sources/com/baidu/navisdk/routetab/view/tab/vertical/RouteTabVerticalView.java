package com.baidu.navisdk.routetab.view.tab.vertical;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.routetab.view.tab.RouteTabView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RouteTabVerticalView extends RouteTabView {

    /* JADX INFO: renamed from: q */
    protected final String f29698q;

    /* JADX INFO: renamed from: r */
    private float f29699r;

    public RouteTabVerticalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29698q = getTAG();
        this.f29699r = LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public abstract String getTAG();

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_vertical_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setCurRouteIndex(int i10) {
        C6414b c6414b;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f29698q, "setCurRouteIndex --> curRouteIndex = " + i10 + ", routeTabData = " + this.f29675j);
        }
        this.f29676k = i10;
        C6414b c6414b2 = this.f29675j;
        int iM31252a = c6414b2 != null ? c6414b2.m31252a() : -1;
        if (iM31252a <= 0 || iM31252a > 3) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f29698q, "setCurRouteIndex --> routeCount错误!");
                return;
            }
            return;
        }
        if (this.f29671f == null || this.f29667b == null || this.f29672g == null || this.f29673h == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f29698q, "setCurRouteIndex --> layout inflate错误!");
                return;
            }
            return;
        }
        boolean z10 = iM31252a > 1 || mo31342c();
        this.f29678m = z10;
        if (!z10) {
            this.f29673h.setSelected(true);
            return;
        }
        int i11 = 0;
        while (true) {
            RouteTabItem[] routeTabItemArr = this.f29672g;
            if (i11 >= routeTabItemArr.length) {
                break;
            }
            RouteTabItem routeTabItem = routeTabItemArr[i11];
            if (routeTabItem != null && (c6414b = this.f29675j) != null && c6414b.m31253a(i11) != null) {
                routeTabItem.mo31282a(i11 == i10, i10, this.f29699r);
                routeTabItem.m31297l(this.f29675j.m31253a(i11));
                routeTabItem.m31281a(this.f29675j.m31253a(i11), this.f29677l);
                routeTabItem.mo31293h(this.f29675j.m31253a(i11));
            }
            i11++;
        }
        C6414b c6414b3 = this.f29675j;
        if (c6414b3 != null) {
            setDivideLineVisible(c6414b3.m31252a());
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setDivideLineVisible(int i10) {
        View view = this.f29669d;
        if (view == null || this.f29670e == null) {
            return;
        }
        if (i10 != 3) {
            view.setVisibility(8);
            this.f29670e.setVisibility(8);
            return;
        }
        int i11 = this.f29676k;
        if (i11 == 0) {
            view.setVisibility(8);
            this.f29670e.setVisibility(0);
        } else if (i11 == 2) {
            view.setVisibility(0);
            this.f29670e.setVisibility(8);
        } else {
            view.setVisibility(8);
            this.f29670e.setVisibility(8);
        }
    }

    public RouteTabVerticalView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29698q = getTAG();
        this.f29699r = LlmConfig.TEMPERATURE_MIN;
    }
}
