package com.baidu.navisdk.routetab.view.tab;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.baidu.baidumaps.common.util.ScreenUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.data.C6413a;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.MultiTabHorizontalScrollView;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.routetab.view.item.multi.CarMultiRouteExtTabItem;
import com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CarRouteTabView extends RouteTabView {

    /* JADX INFO: renamed from: q */
    private LinearLayout f29652q;

    /* JADX INFO: renamed from: r */
    private MultiTabHorizontalScrollView f29653r;

    /* JADX INFO: renamed from: s */
    private View f29654s;

    /* JADX INFO: renamed from: t */
    protected CarMultiRouteExtTabItem[] f29655t;

    /* JADX INFO: renamed from: u */
    protected View[] f29656u;

    /* JADX INFO: renamed from: v */
    private float f29657v;

    /* JADX INFO: renamed from: w */
    private int f29658w;

    /* JADX INFO: renamed from: x */
    private int f29659x;

    /* JADX INFO: renamed from: y */
    private ArrayList<C6413a> f29660y;

    /* JADX INFO: renamed from: z */
    private MultiTabHorizontalScrollView.InterfaceC6415a f29661z;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.CarRouteTabView$a */
    public class C6424a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MultiRouteTabItem f29662a;

        public C6424a(MultiRouteTabItem multiRouteTabItem) {
            this.f29662a = multiRouteTabItem;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(CarRouteTabView.this.f29666a, "onAnimationCancel");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(CarRouteTabView.this.f29666a, "onAnimationEnd");
            }
            this.f29662a.m31314d();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(CarRouteTabView.this.f29666a, "onAnimationRepeat");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(CarRouteTabView.this.f29666a, "onAnimationStart");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.CarRouteTabView$b */
    public class C6425b implements MultiTabHorizontalScrollView.InterfaceC6415a {
        public C6425b() {
        }

        @Override // com.baidu.navisdk.routetab.view.MultiTabHorizontalScrollView.InterfaceC6415a
        /* JADX INFO: renamed from: a */
        public void mo31261a() {
            CarRouteTabView.this.setMaskViewVisibility(0);
            if (CarRouteTabView.this.f29661z != null) {
                CarRouteTabView.this.f29661z.mo31261a();
            }
        }

        @Override // com.baidu.navisdk.routetab.view.MultiTabHorizontalScrollView.InterfaceC6415a
        /* JADX INFO: renamed from: b */
        public void mo31262b() {
            CarRouteTabView.this.setMaskViewVisibility(8);
            if (CarRouteTabView.this.f29661z != null) {
                CarRouteTabView.this.f29661z.mo31262b();
            }
        }

        @Override // com.baidu.navisdk.routetab.view.MultiTabHorizontalScrollView.InterfaceC6415a
        /* JADX INFO: renamed from: c */
        public void mo31263c() {
            CarRouteTabView.this.setMaskViewVisibility(0);
            if (CarRouteTabView.this.f29661z != null) {
                CarRouteTabView.this.f29661z.mo31263c();
            }
        }
    }

    public CarRouteTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29657v = LlmConfig.TEMPERATURE_MIN;
        this.f29658w = -1;
        this.f29659x = 4;
        this.f29661z = null;
    }

    /* JADX INFO: renamed from: b */
    private void m31331b(int i10) {
        View[] viewArr = this.f29656u;
        if (viewArr == null || viewArr.length <= 0) {
            return;
        }
        C6414b c6414b = this.f29675j;
        int i11 = 0;
        int iM31252a = c6414b != null ? c6414b.m31252a() : 0;
        while (true) {
            View[] viewArr2 = this.f29656u;
            if (i11 >= viewArr2.length) {
                return;
            }
            if (this.f29657v > LlmConfig.TEMPERATURE_MIN) {
                viewArr2[i11].setVisibility(8);
            } else if (i11 == 0 && i10 == -1 && this.f29676k == iM31252a - 1) {
                viewArr2[i11].setVisibility(8);
            } else if (i11 == i10 || (i11 > 0 && i11 - 1 == i10)) {
                viewArr2[i11].setVisibility(8);
            } else {
                viewArr2[i11].setVisibility(8);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m31333c(int i10) {
        C6414b c6414b;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29666a, "updateMultiItemSelectLine --> curRouteIndex = " + i10);
        }
        View view = this.f29669d;
        if (view == null || this.f29670e == null) {
            return;
        }
        if (this.f29657v > LlmConfig.TEMPERATURE_MIN) {
            if (view.getVisibility() == 0) {
                this.f29669d.setVisibility(8);
            }
            if (this.f29670e.getVisibility() == 0) {
                this.f29670e.setVisibility(8);
                return;
            }
            return;
        }
        if (i10 != -1 || (c6414b = this.f29675j) == null) {
            return;
        }
        if (c6414b.m31252a() == 3) {
            this.f29669d.setVisibility(0);
            this.f29670e.setVisibility(0);
            return;
        }
        int iM31252a = this.f29675j.m31252a();
        View view2 = this.f29669d;
        if (iM31252a == 2) {
            view2.setVisibility(0);
            this.f29670e.setVisibility(8);
        } else {
            view2.setVisibility(8);
            this.f29670e.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m31334e() {
        CarMultiRouteExtTabItem[] carMultiRouteExtTabItemArr;
        CarMultiRouteExtTabItem carMultiRouteExtTabItem;
        if (getTotalRoutTabCount() >= 4 && this.f29657v <= LlmConfig.TEMPERATURE_MIN && (carMultiRouteExtTabItemArr = this.f29655t) != null && carMultiRouteExtTabItemArr.length != 0 && (carMultiRouteExtTabItem = carMultiRouteExtTabItemArr[0]) != null && carMultiRouteExtTabItem.getExtTabState() == 2) {
            return m31337h();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private void m31335f() {
        if (getTotalRoutTabCount() <= 3) {
            return;
        }
        if (this.f29676k == 0 && this.f29658w == -1) {
            this.f29653r.fullScroll(17);
        } else if (this.f29658w != -1) {
            this.f29653r.fullScroll(66);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m31336g() {
        this.f29653r.setOnScrollChangeListener(new C6425b());
    }

    private int getDefaultTabWidth() {
        return getTotalRoutTabCount() >= 4 ? m31347a(95) : getScreenWidthMinusMargin() / getTotalRoutTabCount();
    }

    private int getMinTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.25f);
    }

    private int getScreenWidthMinusMargin() {
        return ScreenUtils.getPageWidth() - getTabViewLeftAndRightMargin();
    }

    private int getSelectedThreeTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.36f);
    }

    private int getTabViewLeftAndRightMargin() {
        return m31347a(12);
    }

    private int getTwoTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.5f);
    }

    private int getUnSelectedThreeTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.32f);
    }

    /* JADX INFO: renamed from: h */
    private boolean m31337h() {
        CarMultiRouteExtTabItem[] carMultiRouteExtTabItemArr = this.f29655t;
        if (carMultiRouteExtTabItemArr == null || carMultiRouteExtTabItemArr.length <= 0) {
            return false;
        }
        Rect rect = new Rect();
        return !this.f29655t[0].getGlobalVisibleRect(rect) || rect.right - rect.left < this.f29655t[0].getWidth();
    }

    /* JADX INFO: renamed from: i */
    private void m31338i() {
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
                routeTabItem.mo31282a(false, this.f29676k, this.f29657v);
                if (this.f29657v == LlmConfig.TEMPERATURE_MIN) {
                    int iMo31339a = mo31339a(false, i10, false);
                    if (Math.abs(routeTabItem.getWidth() - iMo31339a) > 20 || mo31342c()) {
                        routeTabItem.m31297l(this.f29675j.m31253a(i10));
                        routeTabItem.m31281a(this.f29675j.m31253a(i10), this.f29677l);
                        routeTabItem.mo31293h(this.f29675j.m31253a(i10));
                        if (routeTabItem instanceof MultiRouteTabItem) {
                            MultiRouteTabItem multiRouteTabItem = (MultiRouteTabItem) routeTabItem;
                            multiRouteTabItem.setTabItemWidth(iMo31339a);
                            if (iMo31339a < multiRouteTabItem.getTabItemWidth()) {
                                iMo31339a = multiRouteTabItem.getTabItemWidth();
                            }
                            mo31340a(multiRouteTabItem, iMo31339a, true);
                        }
                    }
                } else {
                    routeTabItem.m31297l(this.f29675j.m31253a(i10));
                    routeTabItem.m31281a(this.f29675j.m31253a(i10), this.f29677l);
                    routeTabItem.mo31293h(this.f29675j.m31253a(i10));
                }
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaskViewVisibility(int i10) {
        if (i10 == 0 && m31334e()) {
            if (this.f29654s.getVisibility() != 0) {
                this.f29654s.setVisibility(0);
            }
        } else if (this.f29654s.getVisibility() != 8) {
            this.f29654s.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    /* JADX INFO: renamed from: a */
    public int mo31339a(boolean z10, int i10, boolean z11) {
        C6414b c6414b;
        int iMo31309b;
        if (getTotalRoutTabCount() == 2) {
            return getTwoTabWidth();
        }
        if (getTotalRoutTabCount() == 3) {
            return z10 ? getSelectedThreeTabWidth() : getUnSelectedThreeTabWidth();
        }
        float f10 = this.f29657v;
        if (f10 >= this.f29679n && f10 > LlmConfig.TEMPERATURE_MIN) {
            return getDefaultTabWidth();
        }
        if (z11) {
            ArrayList<C6413a> arrayList = this.f29660y;
            if (arrayList == null || arrayList.size() <= 0 || this.f29660y.get(i10) == null) {
                iMo31309b = 0;
            } else {
                iMo31309b = this.f29655t[i10].mo31309b(this.f29660y.get(i10).m31250e());
            }
        } else if (!(this.f29672g[i10] instanceof MultiRouteTabItem) || (c6414b = this.f29675j) == null || c6414b.m31253a(i10) == null) {
            iMo31309b = 0;
        } else {
            iMo31309b = ((MultiRouteTabItem) this.f29672g[i10]).mo31309b(String.valueOf(this.f29675j.m31253a(i10).m31258e()));
        }
        int minTabWidth = getMinTabWidth();
        if (z10) {
            minTabWidth = getSelectedMinTabWidth();
        }
        if (iMo31309b <= minTabWidth) {
            return minTabWidth;
        }
        return iMo31309b <= getMaxTabWidth() ? iMo31309b : getMaxTabWidth() + 24;
    }

    public int getMaxTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.36f);
    }

    public int getSelectedMinTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.34f);
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public String getTAG() {
        return "CarRouteTabView";
    }

    public int getTotalRoutTabCount() {
        CarMultiRouteExtTabItem[] carMultiRouteExtTabItemArr = this.f29655t;
        int length = carMultiRouteExtTabItemArr != null ? carMultiRouteExtTabItemArr.length : 0;
        C6414b c6414b = this.f29675j;
        int iM31252a = ((c6414b == null || c6414b.m31252a() <= 0) ? 1 : this.f29675j.m31252a()) + length;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29666a, "totalRouteCount = " + iM31252a);
        }
        return iM31252a;
    }

    public int getUnselectedMaxTabWidth() {
        return (int) (getScreenWidthMinusMargin() * 0.34f);
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void initView() {
        super.initView();
        this.f29652q = (LinearLayout) findViewById(C4662R.id.multi_ext_tabs_layout);
        this.f29653r = (MultiTabHorizontalScrollView) findViewById(C4662R.id.multi_tabs_horizontal_scrollView);
        this.f29654s = findViewById(C4662R.id.multi_tabs_horizontal_mask);
        setTag("CarRouteTabView");
        m31336g();
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_car_route_tab_view;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setCurRouteIndex(int i10) {
        this.f29676k = i10;
        if (mo31342c()) {
            m31332b(-1, true);
            if (i10 == 0) {
                m31335f();
            }
        }
        super.setCurRouteIndex(i10);
    }

    public void setExtCurRouteIndex(int i10) {
        m31332b(i10, true);
        m31338i();
        m31333c(-1);
        m31335f();
    }

    public void setExtTabAccessType(String str) {
    }

    public void setHorizontalScrollListener(MultiTabHorizontalScrollView.InterfaceC6415a interfaceC6415a) {
        this.f29661z = interfaceC6415a;
    }

    public CarRouteTabView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29657v = LlmConfig.TEMPERATURE_MIN;
        this.f29658w = -1;
        this.f29659x = 4;
        this.f29661z = null;
    }

    /* JADX INFO: renamed from: b */
    private void m31332b(int i10, boolean z10) {
        CarMultiRouteExtTabItem[] carMultiRouteExtTabItemArr = this.f29655t;
        if (carMultiRouteExtTabItemArr == null || carMultiRouteExtTabItemArr.length <= 0) {
            return;
        }
        this.f29658w = i10;
        int i11 = 0;
        while (true) {
            CarMultiRouteExtTabItem[] carMultiRouteExtTabItemArr2 = this.f29655t;
            if (i11 < carMultiRouteExtTabItemArr2.length) {
                CarMultiRouteExtTabItem carMultiRouteExtTabItem = carMultiRouteExtTabItemArr2[i11];
                if (carMultiRouteExtTabItem != null) {
                    carMultiRouteExtTabItem.mo31282a(i11 == i10, this.f29676k, this.f29657v);
                    int iMo31339a = mo31339a(i11 == i10, i11, true);
                    carMultiRouteExtTabItem.setTabItemWidth(iMo31339a);
                    ArrayList<C6413a> arrayList = this.f29660y;
                    if (arrayList != null && arrayList.size() > 0) {
                        carMultiRouteExtTabItem.m31308a(this.f29660y.get(i11), this.f29677l);
                    }
                    mo31340a(carMultiRouteExtTabItem, iMo31339a, z10);
                }
                i11++;
            } else {
                m31331b(i10);
                return;
            }
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    /* JADX INFO: renamed from: c */
    public boolean mo31342c() {
        return this.f29659x != 4;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    /* JADX INFO: renamed from: a */
    public void mo31340a(MultiRouteTabItem multiRouteTabItem, int i10, boolean z10) {
        if (!z10) {
            super.mo31340a(multiRouteTabItem, i10, false);
            return;
        }
        int width = multiRouteTabItem.getWidth() / 2;
        if (i10 < multiRouteTabItem.getWidth()) {
            width = multiRouteTabItem.getWidth();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(multiRouteTabItem, "width", i10);
        multiRouteTabItem.setPivotX(width);
        multiRouteTabItem.setPivotY(multiRouteTabItem.getHeight());
        objectAnimatorOfInt.setDuration(200L);
        objectAnimatorOfInt.addListener(new C6424a(multiRouteTabItem));
        objectAnimatorOfInt.start();
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    /* JADX INFO: renamed from: a */
    public boolean mo31341a(MultiRouteTabItem multiRouteTabItem, int i10) {
        if (Math.abs(multiRouteTabItem.getWidth() - i10) > 20 || mo31342c()) {
            return true;
        }
        C6414b c6414b = this.f29675j;
        return c6414b != null && c6414b.m31252a() == 2;
    }
}
