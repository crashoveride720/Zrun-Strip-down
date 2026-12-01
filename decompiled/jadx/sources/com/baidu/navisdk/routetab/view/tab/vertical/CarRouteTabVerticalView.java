package com.baidu.navisdk.routetab.view.tab.vertical;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.data.C6413a;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.MultiTabHorizontalScrollView;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.routetab.view.item.vertical.CarRouteExtTabVerticalItem;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CarRouteTabVerticalView extends RouteTabVerticalView {

    /* JADX INFO: renamed from: s */
    private LinearLayout f29691s;

    /* JADX INFO: renamed from: t */
    protected CarRouteExtTabVerticalItem[] f29692t;

    /* JADX INFO: renamed from: u */
    protected View[] f29693u;

    /* JADX INFO: renamed from: v */
    private float f29694v;

    /* JADX INFO: renamed from: w */
    private int f29695w;

    /* JADX INFO: renamed from: x */
    private ArrayList<C6413a> f29696x;

    public CarRouteTabVerticalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29694v = LlmConfig.TEMPERATURE_MIN;
        this.f29695w = 4;
    }

    /* JADX INFO: renamed from: b */
    private void m31351b(int i10) {
        View[] viewArr = this.f29693u;
        if (viewArr == null || viewArr.length <= 0) {
            return;
        }
        C6414b c6414b = this.f29675j;
        int iM31252a = c6414b != null ? c6414b.m31252a() : 0;
        int i11 = 0;
        while (true) {
            View[] viewArr2 = this.f29693u;
            if (i11 >= viewArr2.length) {
                return;
            }
            if (i11 == 0 && i10 == -1 && this.f29676k == iM31252a - 1) {
                viewArr2[i11].setVisibility(8);
            } else if (i11 == i10 || (i11 > 0 && i11 - 1 == i10)) {
                viewArr2[i11].setVisibility(8);
            } else {
                viewArr2[i11].setVisibility(0);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m31353c(int i10) {
        C6414b c6414b;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29698q, "updateMultiItemSelectLine --> curRouteIndex = " + i10);
        }
        if (this.f29669d == null || this.f29670e == null || i10 != -1 || (c6414b = this.f29675j) == null) {
            return;
        }
        if (c6414b.m31252a() == 3) {
            this.f29669d.setVisibility(0);
            this.f29670e.setVisibility(0);
            return;
        }
        int iM31252a = this.f29675j.m31252a();
        View view = this.f29669d;
        if (iM31252a == 2) {
            view.setVisibility(0);
            this.f29670e.setVisibility(8);
        } else {
            view.setVisibility(8);
            this.f29670e.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m31354e() {
        C6414b c6414b;
        if (this.f29667b == null || this.f29672g == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            RouteTabItem[] routeTabItemArr = this.f29672g;
            if (i10 >= routeTabItemArr.length) {
                return;
            }
            RouteTabItem routeTabItem = routeTabItemArr[i10];
            if (routeTabItem != null && (c6414b = this.f29675j) != null && c6414b.m31253a(i10) != null) {
                routeTabItem.mo31282a(false, this.f29676k, this.f29694v);
                routeTabItem.m31297l(this.f29675j.m31253a(i10));
                routeTabItem.m31281a(this.f29675j.m31253a(i10), this.f29677l);
                routeTabItem.mo31293h(this.f29675j.m31253a(i10));
            }
            i10++;
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.vertical.RouteTabVerticalView, com.baidu.navisdk.routetab.view.tab.RouteTabView
    public String getTAG() {
        return "CarRouteTabVerticalView";
    }

    public int getTotalRoutTabCount() {
        CarRouteExtTabVerticalItem[] carRouteExtTabVerticalItemArr = this.f29692t;
        int length = carRouteExtTabVerticalItemArr != null ? carRouteExtTabVerticalItemArr.length : 0;
        C6414b c6414b = this.f29675j;
        int iM31252a = ((c6414b == null || c6414b.m31252a() <= 0) ? 1 : this.f29675j.m31252a()) + length;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29698q, "totalRouteCount = " + iM31252a);
        }
        return iM31252a;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void initView() {
        super.initView();
        this.f29691s = (LinearLayout) findViewById(C4662R.id.multi_ext_tabs_layout);
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_car_route_tab_vertical_view;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.vertical.RouteTabVerticalView, com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setCurRouteIndex(int i10) {
        this.f29676k = i10;
        if (mo31342c()) {
            m31352b(-1, true);
        }
        super.setCurRouteIndex(i10);
    }

    public void setExtCurRouteIndex(int i10) {
        m31352b(i10, true);
        m31354e();
        m31353c(-1);
    }

    public void setExtTabAccessType(String str) {
    }

    public void setHorizontalScrollListener(MultiTabHorizontalScrollView.InterfaceC6415a interfaceC6415a) {
    }

    public CarRouteTabVerticalView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29694v = LlmConfig.TEMPERATURE_MIN;
        this.f29695w = 4;
    }

    /* JADX INFO: renamed from: b */
    private void m31352b(int i10, boolean z10) {
        CarRouteExtTabVerticalItem[] carRouteExtTabVerticalItemArr = this.f29692t;
        if (carRouteExtTabVerticalItemArr == null || carRouteExtTabVerticalItemArr.length <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            CarRouteExtTabVerticalItem[] carRouteExtTabVerticalItemArr2 = this.f29692t;
            if (i11 < carRouteExtTabVerticalItemArr2.length) {
                CarRouteExtTabVerticalItem carRouteExtTabVerticalItem = carRouteExtTabVerticalItemArr2[i11];
                if (carRouteExtTabVerticalItem != null) {
                    carRouteExtTabVerticalItem.mo31282a(i11 == i10, this.f29676k, this.f29694v);
                    ArrayList<C6413a> arrayList = this.f29696x;
                    if (arrayList != null && arrayList.size() > 0) {
                        carRouteExtTabVerticalItem.m31327a(this.f29696x.get(i11), this.f29677l);
                    }
                }
                i11++;
            } else {
                m31351b(i10);
                return;
            }
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    /* JADX INFO: renamed from: c */
    public boolean mo31342c() {
        return this.f29695w != 4;
    }
}
