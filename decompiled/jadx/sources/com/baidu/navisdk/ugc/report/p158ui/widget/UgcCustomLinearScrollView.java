package com.baidu.navisdk.ugc.report.p158ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public class UgcCustomLinearScrollView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f31155a;

    /* JADX INFO: renamed from: b */
    private int f31156b;

    /* JADX INFO: renamed from: c */
    private int f31157c;

    /* JADX INFO: renamed from: d */
    private int f31158d;

    /* JADX INFO: renamed from: e */
    private Scroller f31159e;

    /* JADX INFO: renamed from: f */
    private boolean f31160f;

    /* JADX INFO: renamed from: g */
    private VelocityTracker f31161g;

    /* JADX INFO: renamed from: h */
    private InterfaceC6597b f31162h;

    /* JADX INFO: renamed from: i */
    int f31163i;

    /* JADX INFO: renamed from: j */
    int f31164j;

    /* JADX INFO: renamed from: k */
    int f31165k;

    /* JADX INFO: renamed from: l */
    boolean f31166l;

    /* JADX INFO: renamed from: m */
    boolean f31167m;

    /* JADX INFO: renamed from: n */
    int f31168n;

    /* JADX INFO: renamed from: o */
    boolean f31169o;

    /* JADX INFO: renamed from: p */
    private boolean f31170p;

    /* JADX INFO: renamed from: q */
    boolean f31171q;

    /* JADX INFO: renamed from: r */
    private InterfaceC6596a f31172r;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.UgcCustomLinearScrollView$a */
    public interface InterfaceC6596a {
        void onEventCatch(MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.UgcCustomLinearScrollView$b */
    public interface InterfaceC6597b {
        void onStatusChange(int i10);
    }

    public UgcCustomLinearScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31155a = false;
        this.f31163i = 0;
        this.f31165k = 0;
        this.f31166l = false;
        this.f31167m = false;
        this.f31169o = false;
        this.f31170p = false;
        this.f31171q = false;
        this.f31172r = null;
        this.f31159e = new Scroller(context);
    }

    /* JADX INFO: renamed from: a */
    private void m33092a(MotionEvent motionEvent) {
        if (this.f31161g == null) {
            this.f31161g = VelocityTracker.obtain();
        }
        this.f31161g.addMovement(motionEvent);
    }

    private int getVelocity() {
        this.f31161g.computeCurrentVelocity(1000);
        return (int) this.f31161g.getYVelocity();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f31159e.computeScrollOffset()) {
            scrollTo(0, this.f31159e.getCurrY());
            invalidate();
            return;
        }
        if (this.f31166l) {
            int scrollY = getScrollY();
            int i10 = (-this.f31163i) / 2;
            InterfaceC6597b interfaceC6597b = this.f31162h;
            if (scrollY < i10) {
                if (interfaceC6597b != null && !this.f31170p) {
                    interfaceC6597b.onStatusChange(1);
                }
                this.f31165k = 1;
            } else {
                if (interfaceC6597b != null && !this.f31170p) {
                    interfaceC6597b.onStatusChange(0);
                }
                this.f31165k = 0;
            }
            this.f31166l = false;
        }
        this.f31160f = false;
        if (this.f31169o) {
            if (this.f31165k == 1) {
                scrollTo(0, -this.f31163i);
            } else {
                scrollTo(0, 0);
            }
            this.f31169o = false;
            if (this.f31155a) {
                this.f31166l = true;
            }
        }
        this.f31170p = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC6596a interfaceC6596a = this.f31172r;
        if (interfaceC6596a != null) {
            interfaceC6596a.onEventCatch(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurStatus() {
        return this.f31165k;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        return this.f31171q;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (findViewById(C4662R.id.ugc_sub_fade_layer) != null && findViewById(C4662R.id.ugc_sub_scroll_layout) != null) {
            this.f31163i = findViewById(C4662R.id.ugc_sub_scroll_layout).getHeight();
            this.f31168n = findViewById(C4662R.id.ugc_sub_fade_layer).getHeight();
            this.f31164j = getHeight() - this.f31168n;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "UgcCustomLinearScrollView: onLayout bottomHight:" + this.f31163i + " button:" + this.f31168n + "topHight: " + this.f31164j);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f31167m) {
            super.onTouchEvent(motionEvent);
            return true;
        }
        if (this.f31160f) {
            super.onTouchEvent(motionEvent);
            return true;
        }
        int y10 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        m33092a(motionEvent);
        if (action == 0) {
            int scrollY = getScrollY();
            this.f31156b = scrollY;
            int i10 = this.f31163i;
            if (scrollY < (-i10) / 2) {
                this.f31165k = 1;
            } else {
                this.f31165k = 0;
            }
            int i11 = this.f31165k;
            int i12 = this.f31168n;
            if (i11 == 1) {
                if (y10 < i10 + i12) {
                    EnumC7268i.UGC.m38122e("UgcCustomLinearScrollView: return status_bottom", " " + y10);
                    return false;
                }
            } else if (y10 < i12) {
                EnumC7268i.UGC.m38122e("UgcCustomLinearScrollView: return status_top", " " + y10);
                return false;
            }
            EnumC7268i.UGC.m38122e("UgcCustomLinearScrollView: ACTION_DOWN ", " " + this.f31165k + "  " + this.f31156b + "  ");
            this.f31171q = true;
            this.f31158d = y10;
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f31159e.isFinished()) {
                    this.f31159e.abortAnimation();
                }
                int i13 = this.f31158d - y10;
                int scrollY2 = getScrollY();
                if (i13 > 0 && i13 + scrollY2 > 0) {
                    EnumC7268i.UGC.m38122e("UgcCustomLinearScrollView: break move1", " " + i13 + "  " + scrollY2);
                } else if ((-(scrollY2 + i13)) > this.f31163i) {
                    EnumC7268i.UGC.m38122e("UgcCustomLinearScrollView: break move2", " " + i13 + "  " + scrollY2);
                } else {
                    scrollBy(0, i13);
                    this.f31158d = y10;
                }
            }
        } else if (this.f31171q) {
            this.f31171q = false;
            int scrollY3 = getScrollY();
            this.f31157c = scrollY3;
            int i14 = scrollY3 - this.f31156b;
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "UgcCustomLinearScrollView: ACTION_UP " + this.f31157c + "  " + this.f31156b + "  " + i14);
            }
            int i15 = this.f31165k;
            int i16 = this.f31157c;
            if (i15 == 0) {
                int i17 = -(i16 - this.f31156b);
                int i18 = this.f31163i / 3;
                Scroller scroller = this.f31159e;
                if (i17 > i18) {
                    scroller.startScroll(0, getScrollY(), 0, -(this.f31163i + i14));
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("UgcModule_Others", "UgcCustomLinearScrollView: up 1");
                    }
                    this.f31165k = 1;
                    this.f31166l = true;
                    this.f31169o = true;
                } else {
                    scroller.startScroll(0, getScrollY(), 0, -i14);
                    this.f31169o = true;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("UgcModule_Others", "UgcCustomLinearScrollView: up 2");
                    }
                }
            } else if (i16 - this.f31156b > (this.f31164j - this.f31163i) / 3) {
                this.f31165k = 0;
                this.f31166l = true;
                this.f31169o = true;
                this.f31159e.startScroll(0, getScrollY(), 0, this.f31163i - i14);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_Others", "UgcCustomLinearScrollView: up 3");
                }
            } else {
                this.f31159e.startScroll(0, getScrollY(), 0, -i14);
                this.f31169o = true;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_Others", "UgcCustomLinearScrollView: up 4");
                }
            }
            this.f31160f = true;
            postInvalidate();
            m33091a();
        }
        return true;
    }

    public void setNeedStatusChange(boolean z10) {
        this.f31155a = z10;
    }

    public void setOnEventCatchListener(InterfaceC6596a interfaceC6596a) {
        this.f31172r = interfaceC6596a;
    }

    public void setOnStatusChangeListener(InterfaceC6597b interfaceC6597b) {
        this.f31162h = interfaceC6597b;
    }

    public void setScrollSupport(boolean z10) {
        this.f31167m = z10;
    }

    /* JADX INFO: renamed from: a */
    private void m33091a() {
        VelocityTracker velocityTracker = this.f31161g;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f31161g = null;
        }
    }

    public UgcCustomLinearScrollView(Context context) {
        this(context, null);
    }

    public UgcCustomLinearScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f31155a = false;
        this.f31163i = 0;
        this.f31165k = 0;
        this.f31166l = false;
        this.f31167m = false;
        this.f31169o = false;
        this.f31170p = false;
        this.f31171q = false;
        this.f31172r = null;
        this.f31159e = new Scroller(context);
    }
}
