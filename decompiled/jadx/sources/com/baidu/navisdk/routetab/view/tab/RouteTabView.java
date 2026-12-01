package com.baidu.navisdk.routetab.view.tab;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.baidu.baidumaps.common.util.ScreenUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.routetab.InterfaceC6411a;
import com.baidu.navisdk.routetab.InterfaceC6412b;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem;
import com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RouteTabView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    protected final String f29666a;

    /* JADX INFO: renamed from: b */
    protected View f29667b;

    /* JADX INFO: renamed from: c */
    protected View f29668c;

    /* JADX INFO: renamed from: d */
    protected View f29669d;

    /* JADX INFO: renamed from: e */
    protected View f29670e;

    /* JADX INFO: renamed from: f */
    protected View f29671f;

    /* JADX INFO: renamed from: g */
    protected RouteTabItem[] f29672g;

    /* JADX INFO: renamed from: h */
    protected SingleRouteTabItem f29673h;

    /* JADX INFO: renamed from: i */
    protected InterfaceC6412b f29674i;

    /* JADX INFO: renamed from: j */
    protected C6414b f29675j;

    /* JADX INFO: renamed from: k */
    protected int f29676k;

    /* JADX INFO: renamed from: l */
    protected boolean f29677l;

    /* JADX INFO: renamed from: m */
    protected boolean f29678m;

    /* JADX INFO: renamed from: n */
    protected float f29679n;

    /* JADX INFO: renamed from: o */
    private int f29680o;

    /* JADX INFO: renamed from: p */
    private float f29681p;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.RouteTabView$a */
    public class ViewOnClickListenerC6426a implements View.OnClickListener {
        public ViewOnClickListenerC6426a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RouteTabView.this.m31344a(view, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.RouteTabView$b */
    public class ViewOnClickListenerC6427b implements View.OnClickListener {
        public ViewOnClickListenerC6427b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RouteTabView.this.m31344a(view, 1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.RouteTabView$c */
    public class ViewOnClickListenerC6428c implements View.OnClickListener {
        public ViewOnClickListenerC6428c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RouteTabView.this.m31344a(view, 2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.RouteTabView$d */
    public class ViewOnClickListenerC6429d implements View.OnClickListener {
        public ViewOnClickListenerC6429d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RouteTabView.this.m31344a(view, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.RouteTabView$e */
    public class C6430e implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MultiRouteTabItem f29686a;

        public C6430e(MultiRouteTabItem multiRouteTabItem) {
            this.f29686a = multiRouteTabItem;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(RouteTabView.this.f29666a, "onAnimationCancel");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(RouteTabView.this.f29666a, "onAnimationEnd");
            }
            this.f29686a.m31314d();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(RouteTabView.this.f29666a, "onAnimationRepeat");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(RouteTabView.this.f29666a, "onAnimationStart");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.tab.RouteTabView$f */
    public class ViewTreeObserverOnGlobalLayoutListenerC6431f implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MultiRouteTabItem f29688a;

        public ViewTreeObserverOnGlobalLayoutListenerC6431f(MultiRouteTabItem multiRouteTabItem) {
            this.f29688a = multiRouteTabItem;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f29688a.m31314d();
            RouteTabView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public RouteTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29666a = getTAG();
        this.f29679n = 30.0f;
        this.f29681p = LlmConfig.TEMPERATURE_MIN;
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(layoutId(), (ViewGroup) this, true);
        initView();
        m31349d();
    }

    /* JADX INFO: renamed from: a */
    public void mo31340a(MultiRouteTabItem multiRouteTabItem, int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f29666a, "current tab width = " + i10);
        }
        if (!z10) {
            multiRouteTabItem.setWidth(i10);
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC6431f(multiRouteTabItem));
            return;
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(multiRouteTabItem, "width", i10);
        multiRouteTabItem.setPivotX(multiRouteTabItem.getWidth() / 2);
        multiRouteTabItem.setPivotY(multiRouteTabItem.getHeight());
        objectAnimatorOfInt.setDuration(200L);
        objectAnimatorOfInt.addListener(new C6430e(multiRouteTabItem));
        objectAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: b */
    public int m31348b(boolean z10) {
        int iDip2px = ScreenUtil.getInstance().dip2px(15.0f);
        int i10 = this.f29680o;
        if (z10) {
            return i10 + iDip2px;
        }
        return this.f29672g[2].getVisibility() == 0 ? i10 - (iDip2px / 2) : i10 - iDip2px;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo31342c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m31349d() {
        this.f29672g[0].setOnClickListener(new ViewOnClickListenerC6426a());
        this.f29672g[1].setOnClickListener(new ViewOnClickListenerC6427b());
        this.f29672g[2].setOnClickListener(new ViewOnClickListenerC6428c());
        this.f29673h.setOnClickListener(new ViewOnClickListenerC6429d());
    }

    public abstract String getTAG();

    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_container_bg;
    }

    public void initView() {
        this.f29668c = findViewById(C4662R.id.tabs_container);
        this.f29667b = findViewById(C4662R.id.multi_tabs_container);
        this.f29669d = findViewById(C4662R.id.multi_tabs_line1);
        this.f29670e = findViewById(C4662R.id.multi_tabs_line2);
        this.f29671f = findViewById(C4662R.id.single_tab_container);
        RouteTabItem[] routeTabItemArr = new RouteTabItem[3];
        this.f29672g = routeTabItemArr;
        routeTabItemArr[0] = (RouteTabItem) findViewById(C4662R.id.multi_tabs_one);
        this.f29672g[1] = (RouteTabItem) findViewById(C4662R.id.multi_tabs_two);
        this.f29672g[2] = (RouteTabItem) findViewById(C4662R.id.multi_tabs_three);
        this.f29673h = (SingleRouteTabItem) findViewById(C4662R.id.single_tab);
    }

    public abstract int layoutId();

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29666a, "onDetachedFromWindow()");
        }
    }

    public void setCurRouteIndex(int i10) {
        C6414b c6414b;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f29666a, "setCurRouteIndex --> curRouteIndex = " + i10 + ", routeTabData = " + this.f29675j);
        }
        this.f29676k = i10;
        C6414b c6414b2 = this.f29675j;
        int iM31252a = c6414b2 != null ? c6414b2.m31252a() : -1;
        if (iM31252a <= 0 || iM31252a > 3) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f29666a, "setCurRouteIndex --> routeCount错误!");
                return;
            }
            return;
        }
        m31346b(iM31252a);
        if (this.f29671f == null || this.f29667b == null || this.f29672g == null || this.f29673h == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f29666a, "setCurRouteIndex --> layout inflate错误!");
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
                routeTabItem.mo31282a(i11 == i10, i10, this.f29681p);
                if (this.f29681p == LlmConfig.TEMPERATURE_MIN && (routeTabItem instanceof MultiRouteTabItem)) {
                    MultiRouteTabItem multiRouteTabItem = (MultiRouteTabItem) routeTabItem;
                    int iMo31339a = mo31339a(i11 == i10, i11, false);
                    if (mo31341a(multiRouteTabItem, iMo31339a)) {
                        routeTabItem.m31297l(this.f29675j.m31253a(i11));
                        routeTabItem.m31281a(this.f29675j.m31253a(i11), this.f29677l);
                        routeTabItem.mo31293h(this.f29675j.m31253a(i11));
                        multiRouteTabItem.setTabItemWidth(iMo31339a);
                        if (iMo31339a < multiRouteTabItem.getTabItemWidth()) {
                            iMo31339a = multiRouteTabItem.getTabItemWidth();
                        }
                        mo31340a(multiRouteTabItem, iMo31339a, true);
                    }
                } else {
                    routeTabItem.m31297l(this.f29675j.m31253a(i11));
                    routeTabItem.m31281a(this.f29675j.m31253a(i11), this.f29677l);
                    routeTabItem.mo31293h(this.f29675j.m31253a(i11));
                }
            }
            i11++;
        }
        C6414b c6414b3 = this.f29675j;
        if (c6414b3 != null) {
            setDivideLineVisible(c6414b3.m31252a());
        }
    }

    public void setDivideLineVisible(int i10) {
        View view = this.f29669d;
        if (view == null || this.f29670e == null) {
            return;
        }
        if (this.f29681p > LlmConfig.TEMPERATURE_MIN) {
            if (view.getVisibility() == 0) {
                this.f29669d.setVisibility(8);
            }
            if (this.f29670e.getVisibility() == 0) {
                this.f29670e.setVisibility(8);
                return;
            }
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

    public void setExtItemSelectListener(InterfaceC6411a interfaceC6411a) {
    }

    public void setItemSelectListener(InterfaceC6412b interfaceC6412b) {
        this.f29674i = interfaceC6412b;
    }

    public void setMidStatusScrollProgress(float f10) {
        this.f29679n = f10;
        if (!this.f29678m) {
            SingleRouteTabItem singleRouteTabItem = this.f29673h;
            if (singleRouteTabItem != null) {
                singleRouteTabItem.setMidStatusScrollProgress(f10);
                return;
            }
            return;
        }
        RouteTabItem[] routeTabItemArr = this.f29672g;
        if (routeTabItemArr != null) {
            for (RouteTabItem routeTabItem : routeTabItemArr) {
                if (routeTabItem != null) {
                    routeTabItem.setMidStatusScrollProgress(f10);
                }
            }
        }
    }

    public RouteTabView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29666a = getTAG();
        this.f29679n = 30.0f;
        this.f29681p = LlmConfig.TEMPERATURE_MIN;
        init(context);
    }

    /* JADX INFO: renamed from: b */
    private void m31346b(int i10) {
        this.f29680o = (ScreenUtils.getPageWidth() - ScreenUtil.getInstance().dip2px(12)) / i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31344a(View view, int i10) {
        C6414b c6414b = this.f29675j;
        InterfaceC6412b interfaceC6412b = this.f29674i;
        if (interfaceC6412b != null && c6414b != null) {
            boolean zM31245a = interfaceC6412b.m31245a(view, c6414b.m31253a(i10), i10);
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f29666a, "click route tab --> index = " + i10 + ", isSelectSuccess = " + zM31245a);
            }
            if (!zM31245a) {
                TipTool.onCreateToastDialog(getContext(), "切换失败，请刷新路线后重试");
                return;
            } else {
                setCurRouteIndex(i10);
                return;
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29666a, "click route tab --> mItemSelectListener is null!");
        }
        TipTool.onCreateToastDialog(getContext(), "切换失败，请刷新路线后重试");
    }

    /* JADX INFO: renamed from: a */
    public int mo31339a(boolean z10, int i10, boolean z11) {
        return m31348b(z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo31341a(MultiRouteTabItem multiRouteTabItem, int i10) {
        return Math.abs(multiRouteTabItem.getWidth() - i10) > 20;
    }

    /* JADX INFO: renamed from: a */
    public int m31347a(int i10) {
        return ScreenUtil.getInstance().dip2px(i10);
    }
}
