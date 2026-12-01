package com.baidu.navisdk.module.newguide.widgets;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import androidx.core.view.C0762c1;
import androidx.core.widget.NestedScrollView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4771s;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.p159ui.widget.nestedscroll.BlankLinearLayout;
import com.baidu.navisdk.p159ui.widget.nestedscroll.FlingHelper;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class RGOutScrollView extends NestedScrollView implements C4751a.a {

    /* JADX INFO: renamed from: A */
    private InterfaceC5193c f25296A;

    /* JADX INFO: renamed from: B */
    private InterfaceC5194d f25297B;

    /* JADX INFO: renamed from: C */
    private OverScroller f25298C;

    /* JADX INFO: renamed from: a */
    protected boolean f25299a;

    /* JADX INFO: renamed from: b */
    protected VelocityTracker f25300b;

    /* JADX INFO: renamed from: c */
    protected FlingHelper f25301c;

    /* JADX INFO: renamed from: d */
    private int f25302d;

    /* JADX INFO: renamed from: e */
    protected Field f25303e;

    /* JADX INFO: renamed from: f */
    protected Field f25304f;

    /* JADX INFO: renamed from: g */
    private boolean f25305g;

    /* JADX INFO: renamed from: h */
    private BlankLinearLayout f25306h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f25307i;

    /* JADX INFO: renamed from: j */
    protected EnumC4915u f25308j;

    /* JADX INFO: renamed from: k */
    protected boolean f25309k;

    /* JADX INFO: renamed from: l */
    protected int f25310l;

    /* JADX INFO: renamed from: m */
    protected int f25311m;

    /* JADX INFO: renamed from: n */
    protected int f25312n;

    /* JADX INFO: renamed from: o */
    private int f25313o;

    /* JADX INFO: renamed from: p */
    private int f25314p;

    /* JADX INFO: renamed from: q */
    private int f25315q;

    /* JADX INFO: renamed from: r */
    private int f25316r;

    /* JADX INFO: renamed from: s */
    protected int f25317s;

    /* JADX INFO: renamed from: t */
    protected int f25318t;

    /* JADX INFO: renamed from: u */
    protected boolean f25319u;

    /* JADX INFO: renamed from: v */
    protected boolean f25320v;

    /* JADX INFO: renamed from: w */
    private View f25321w;

    /* JADX INFO: renamed from: x */
    private View f25322x;

    /* JADX INFO: renamed from: y */
    private final Rect f25323y;

    /* JADX INFO: renamed from: z */
    private final Rect f25324z;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.widgets.RGOutScrollView$a */
    public class RunnableC5191a implements Runnable {
        public RunnableC5191a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RGOutScrollView rGOutScrollView = RGOutScrollView.this;
            if (rGOutScrollView.f25308j == EnumC4915u.TOP) {
                rGOutScrollView.scrollTo(0, rGOutScrollView.getScrollToTopValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.widgets.RGOutScrollView$b */
    public static /* synthetic */ class C5192b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25326a;

        static {
            int[] iArr = new int[EnumC4915u.values().length];
            f25326a = iArr;
            try {
                iArr[EnumC4915u.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25326a[EnumC4915u.SPECIFIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25326a[EnumC4915u.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.widgets.RGOutScrollView$c */
    public interface InterfaceC5193c {
        /* JADX INFO: renamed from: a */
        void mo23852a(int i10);

        /* JADX INFO: renamed from: a */
        void mo23855a(EnumC4915u enumC4915u, EnumC4915u enumC4915u2, boolean z10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.widgets.RGOutScrollView$d */
    public interface InterfaceC5194d {
        /* JADX INFO: renamed from: F */
        void mo23836F();

        /* JADX INFO: renamed from: J */
        void mo23838J();

        /* JADX INFO: renamed from: o */
        void mo23870o();

        /* JADX INFO: renamed from: w */
        void mo23871w();

        /* JADX INFO: renamed from: y */
        void mo23872y();
    }

    public RGOutScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25299a = true;
        this.f25305g = false;
        this.f25308j = EnumC4915u.BOTTOM;
        this.f25309k = false;
        this.f25317s = 0;
        this.f25318t = 0;
        this.f25319u = false;
        this.f25320v = true;
        this.f25323y = new Rect();
        this.f25324z = new Rect();
        m24566a(context);
    }

    /* JADX INFO: renamed from: b */
    private boolean m24571b(float f10, float f11, View view) {
        m24567a(view);
        Rect rect = this.f25323y;
        return f11 > ((float) rect.top) && f11 < ((float) rect.bottom) && f10 >= ((float) rect.left) && f10 < ((float) rect.right);
    }

    /* JADX INFO: renamed from: d */
    private void m24572d() {
        int i10 = this.f25312n;
        int i11 = this.f25310l;
        int i12 = i10 - i11;
        int i13 = this.f25311m;
        int i14 = i13 - i10;
        int i15 = i13 - i11;
        this.f25313o = ((i12 - getScrollToBottomValue()) / 3) + getScrollToBottomValue();
        this.f25314p = ((i15 - getScrollToBottomValue()) / 3) + getScrollToBottomValue();
        this.f25316r = (((i15 - getScrollToBottomValue()) * 2) / 3) + getScrollToBottomValue();
        this.f25315q = ((i14 - getScrollToBottomValue()) / 2) + getScrollToBottomValue() + i14;
    }

    /* JADX INFO: renamed from: e */
    private void m24573e() {
        if (this.f25300b == null) {
            this.f25300b = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m24574f() {
        VelocityTracker velocityTracker = this.f25300b;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f25300b = null;
        }
    }

    private int getMiddleStatusScrollVal() {
        return getScrollToMiddleValue() - getScrollToBottomValue();
    }

    private OverScroller getOverScroller() {
        if (this.f25303e == null) {
            this.f25303e = FlingHelper.getDeclaredField(this, "mScroller");
        }
        try {
            Field field = this.f25303e;
            Object obj = field != null ? field.get(this) : null;
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
        } catch (IllegalAccessException e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                LogUtil.printException("RGOuterScrollView fling  IllegalAccessException!", e10);
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOuterScrollView", "getOverScroller: " + e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m24579a(EnumC4915u enumC4915u, boolean z10, int i10, boolean z11) {
        int iMax;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "updateStatus() --> status = " + enumC4915u + ", smooth = " + z10 + ", velocityY = " + i10);
        }
        InterfaceC5193c interfaceC5193c = this.f25296A;
        if (interfaceC5193c != null) {
            interfaceC5193c.mo23855a(this.f25308j, enumC4915u, z11);
        }
        EnumC4915u enumC4915u2 = this.f25308j;
        this.f25308j = enumC4915u;
        m24576a();
        int i11 = C5192b.f25326a[enumC4915u.ordinal()];
        if (i11 == 1) {
            if (!z10) {
                scrollTo(0, getScrollToBottomValue());
                return;
            }
            int scrollY = getScrollY();
            if (i10 > 0) {
                i10 = 0;
            }
            int velocityByDistance = (int) (((double) this.f25301c.getVelocityByDistance(scrollY)) * 2.2d);
            int i12 = -Math.max(Math.abs(i10), Math.abs(velocityByDistance));
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGOuterScrollView", "updateBottomStatus() --> velocityY = " + i10 + ", scrollDistance = " + scrollY + ", needVelocity = " + velocityByDistance + ", finalVelocity = " + i12);
            }
            if (velocityByDistance > 0) {
                fling(i12);
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            if (!z10) {
                scrollTo(0, getScrollToTopValue());
                return;
            }
            int maxScrollVal = getMaxScrollVal() - getScrollY();
            if (i10 < 0) {
                i10 = 0;
            }
            int velocityByDistance2 = (int) (((double) this.f25301c.getVelocityByDistance(maxScrollVal)) * 2.2d);
            int iMax2 = Math.max(Math.abs(i10), Math.abs(velocityByDistance2));
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGOuterScrollView", "updateTopStatus() --> velocityY = " + i10 + ", scrollDistance = " + maxScrollVal + ", needVelocity = " + velocityByDistance2 + ", finalVelocity = " + iMax2);
            }
            if (velocityByDistance2 > 0) {
                fling(iMax2);
                return;
            }
            return;
        }
        if (!z10) {
            scrollTo(0, getScrollToMiddleValue());
            return;
        }
        int iAbs = Math.abs(getMiddleStatusScrollVal() - getScrollY());
        int velocityByDistance3 = (int) (((double) this.f25301c.getVelocityByDistance(iAbs)) * 2.2d);
        if (enumC4915u2 == EnumC4915u.BOTTOM) {
            if (i10 < 0) {
                i10 = 0;
            }
            iMax = Math.max(Math.abs(i10), Math.abs(velocityByDistance3));
        } else {
            if (i10 > 0) {
                i10 = 0;
            }
            iMax = -Math.max(Math.abs(i10), Math.abs(velocityByDistance3));
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "updateSpecific() --> velocityY = " + i10 + ", scrollDistance = " + iAbs + ", needVelocity = " + velocityByDistance3 + ", finalVelocity = " + iMax);
        }
        if (velocityByDistance3 > 0) {
            fling(iMax);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m24585c() {
        return this.f25309k;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        int measuredHeight = 0;
        int bottom = getChildAt(0).getBottom();
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            bottom -= scrollY;
        } else if (scrollY > iMax) {
            bottom += scrollY - iMax;
        }
        this.f25317s = bottom;
        BlankLinearLayout blankLinearLayout = this.f25306h;
        if (blankLinearLayout != null) {
            measuredHeight = blankLinearLayout.getMeasuredHeight();
            LinearLayout linearLayout = this.f25307i;
            if (linearLayout != null && linearLayout.getChildAt(1) != null) {
                measuredHeight += this.f25307i.getChildAt(1).getMeasuredHeight();
            }
        }
        if (measuredHeight > 0) {
            this.f25317s = measuredHeight;
        }
        return this.f25317s;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[Catch: IllegalAccessException -> 0x0053, TryCatch #0 {IllegalAccessException -> 0x0053, blocks: (B:16:0x0035, B:18:0x003b, B:20:0x0044, B:22:0x004a, B:30:0x006d, B:32:0x0071, B:33:0x00a8, B:26:0x0058), top: B:48:0x0035 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0071, please report this as an issue */
    @Override // androidx.core.widget.NestedScrollView
    public void fling(int i10) {
        int scrollToTopValue;
        int scrollToTopValue2;
        int i11;
        int i12;
        if (!this.f25320v) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGOuterScrollView", "fling() --> 1 --> velocityY = " + i10);
            }
            super.fling(i10);
            return;
        }
        if (this.f25304f == null) {
            this.f25304f = FlingHelper.getDeclaredField(this, "mLastScrollerY");
        }
        if (this.f25298C == null || this.f25304f == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGOuterScrollView", "fling() --> 4 --> velocityY = " + i10);
            }
            super.fling(i10);
            return;
        }
        try {
            if (getChildCount() > 0) {
                startNestedScroll(2, 1);
                if (!this.f25320v) {
                    scrollToTopValue = Integer.MIN_VALUE;
                    scrollToTopValue2 = Integer.MAX_VALUE;
                } else {
                    if (this.f25308j != EnumC4915u.SPECIFIC) {
                        if (i10 > 0) {
                            scrollToTopValue = getScrollToTopValue();
                            scrollToTopValue2 = getScrollToTopValue();
                        } else {
                            i12 = 0;
                            i11 = 0;
                        }
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RGOuterScrollView", "fling() --> getScrollX = " + getScrollX() + ", getScrollY = " + getScrollY() + " velocityY = " + i10 + ", minY = " + i12 + ", maxY = " + i11);
                        }
                        this.f25298C.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, i12, i11, 0, 0);
                        this.f25304f.set(this, Integer.valueOf(getScrollY()));
                        C0762c1.m4001f0(this);
                    }
                    scrollToTopValue = getScrollToMiddleValue();
                    scrollToTopValue2 = getScrollToMiddleValue();
                }
                i12 = scrollToTopValue;
                i11 = scrollToTopValue2;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGOuterScrollView", "fling() --> getScrollX = " + getScrollX() + ", getScrollY = " + getScrollY() + " velocityY = " + i10 + ", minY = " + i12 + ", maxY = " + i11);
                }
                this.f25298C.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, i12, i11, 0, 0);
                this.f25304f.set(this, Integer.valueOf(getScrollY()));
                C0762c1.m4001f0(this);
            }
        } catch (IllegalAccessException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RGOuterScrollView fling  IllegalAccessException!", e10);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGOuterScrollView", "fling() --> 3 --> velocityY = " + i10);
            }
            super.fling(i10);
        }
    }

    public int getBottomStatusContentHeight() {
        return this.f25310l;
    }

    public LinearLayout getContentLayout() {
        return this.f25307i;
    }

    public int getMaxScrollVal() {
        return getScrollToTopValue() - getScrollToBottomValue();
    }

    public String getName() {
        return "RGOuterScrollView-OnEvent";
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public int getNestedScrollAxes() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "getNestedScrollAxes");
        }
        return super.getNestedScrollAxes();
    }

    public int getScrollToBottomValue() {
        return 0;
    }

    public int getScrollToMiddleValue() {
        return this.f25312n - this.f25310l;
    }

    public int getScrollToTopValue() {
        return this.f25311m - this.f25310l;
    }

    public EnumC4915u getStatus() {
        return this.f25308j;
    }

    public int getTopStatusContentHeight() {
        return this.f25311m;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4751a.m21395a().m21400a(this, C4771s.class, new Class[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4751a.m21395a().m21399a((C4751a.a) this);
        m24574f();
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        View childAt;
        if (obj instanceof C4771s) {
            BlankLinearLayout blankLinearLayout = this.f25306h;
            if (blankLinearLayout != null) {
                blankLinearLayout.requestLayout();
            }
            LinearLayout linearLayout = this.f25307i;
            if (linearLayout != null && (childAt = linearLayout.getChildAt(1)) != null) {
                childAt.requestLayout();
            }
            if (this.f25308j == EnumC4915u.TOP) {
                post(new RunnableC5191a());
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onInterceptTouchEvent() --> event = " + motionEvent);
        }
        if (!(this.f25306h == null ? false : m24570a(motionEvent, this.f25321w, this.f25322x)) && this.f25297B != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f25297B.mo23871w();
            } else if (action == 1) {
                this.f25297B.mo23836F();
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f25318t = i13 - i11;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onNestedFling() --> target = " + view + ", velocityX = " + f10 + ", velocityY = " + f11 + ", consumed = " + z10);
        }
        return super.onNestedFling(view, f10, f11, z10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        EnumC4915u enumC4915u;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onNestedPreFling() --> target = " + view + ", velocityX = " + f10 + ", velocityY = " + f11);
        }
        EnumC4915u enumC4915u2 = this.f25308j;
        EnumC4915u enumC4915u3 = EnumC4915u.SPECIFIC;
        if (enumC4915u2 != enumC4915u3) {
            if (f11 > LlmConfig.TEMPERATURE_MIN && view.canScrollVertically(1)) {
                return false;
            }
            if (f11 < LlmConfig.TEMPERATURE_MIN && view.canScrollVertically(-1)) {
                return false;
            }
        }
        this.f25319u = true;
        if (view.getScrollY() != 0 && (enumC4915u = this.f25308j) != EnumC4915u.BOTTOM && enumC4915u != enumC4915u3) {
            return super.onNestedPreFling(view, f10, f11);
        }
        if (this.f25320v) {
            int i10 = -((int) f11);
            EnumC4915u enumC4915uM24575a = m24575a(i10, getScrollY());
            if (enumC4915uM24575a != EnumC4915u.NULL) {
                m24579a(enumC4915uM24575a, true, i10, true);
            }
        } else {
            int iMax = ((int) Math.max(Math.abs(f11), Math.abs(this.f25301c.getVelocityByDistance(f11 < LlmConfig.TEMPERATURE_MIN ? getScrollY() : getMaxScrollVal() - getScrollY())))) + 500;
            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                iMax = -iMax;
            }
            fling(iMax);
        }
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0779g0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 != 0) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onNestedPreScroll() --> target = " + view + ", dx = " + i10 + ", dy = " + i11 + ", consumed = " + Arrays.toString(iArr));
        }
        if (this.f25308j == EnumC4915u.SPECIFIC) {
            scrollBy(0, i11);
            iArr[1] = i11;
        } else {
            boolean z10 = i11 > 0 && getScrollY() < getScrollToTopValue();
            boolean z11 = i11 < 0 && getScrollY() >= 0 && !view.canScrollVertically(-1);
            if (z10 || z11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGOuterScrollView", "onNestedPreScroll() --> scroll scrollview!");
                }
                scrollBy(0, i11);
                iArr[1] = i11;
            }
        }
        super.onNestedPreScroll(view, i10, i11, iArr, i12);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onNestedScroll() --> target = " + view + ", dxConsumed = " + i10 + ", dyConsumed = " + i11 + ", dxUnconsumed = " + i12 + ", dyUnconsumed = " + i13);
        }
        super.onNestedScroll(view, i10, i11, i12, i13);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onNestedScrollAccepted() --> child = " + view + ", target = " + view2 + ", axes = " + i10);
        }
        super.onNestedScrollAccepted(view, view2, i10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        InterfaceC5193c interfaceC5193c = this.f25296A;
        if (interfaceC5193c != null) {
            interfaceC5193c.mo23852a(i11);
        }
        boolean zM24580a = m24580a(i11);
        if (i11 == 0 || zM24580a) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGOuterScrollView", "onScrollChanged abortAnimation " + i11 + ",scroll_height: " + this.f25317s + ", view_height:" + this.f25318t);
            }
            m24576a();
        }
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0779g0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onStartNestedScroll() --> child = " + view + ", target = " + view2 + ", axes = " + i10 + ", scrollAvailable = " + this.f25299a);
        }
        if (i11 == 0 && this.f25299a && getScrollY() == getMaxScrollVal()) {
            return super.onStartNestedScroll(view, view2, i10, i11);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0779g0
    public void onStopNestedScroll(View view, int i10) {
        EnumC4915u enumC4915uM24575a;
        if (i10 != 0) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onStopNestedScroll() --> target = " + view + ", isStartNestFling = " + this.f25319u);
        }
        if (this.f25319u) {
            this.f25319u = false;
        } else if (this.f25320v && (enumC4915uM24575a = m24575a(0, getScrollY())) != EnumC4915u.NULL) {
            m24579a(enumC4915uM24575a, true, 0, true);
        }
        super.onStopNestedScroll(view, i10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC5194d interfaceC5194d;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onTouchEvent() --> scrollAvailable = " + this.f25299a + ", event = " + motionEvent);
        }
        if (!this.f25299a) {
            return false;
        }
        OverScroller overScroller = this.f25298C;
        if (overScroller != null && !overScroller.isFinished()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOuterScrollView", "onTouchEvent: mOverScroller not finished");
            }
            return true;
        }
        int action = motionEvent.getAction();
        if (this.f25297B != null) {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.f25297B.mo23870o();
            } else if (action2 == 1) {
                this.f25297B.mo23872y();
            }
        }
        if (this.f25306h == null ? false : m24570a(motionEvent, this.f25321w, this.f25322x)) {
            if (this.f25308j == EnumC4915u.BOTTOM || this.f25297B == null) {
                return false;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGOuterScrollView", "onTouchEvent: onScrollViewContentTouchOut");
            }
            this.f25297B.mo23838J();
            return true;
        }
        if (motionEvent.getAction() == 0 && (interfaceC5194d = this.f25297B) != null) {
            interfaceC5194d.mo23871w();
        }
        m24573e();
        this.f25300b.addMovement(motionEvent);
        if (action == 1 || action == 3) {
            if (this.f25320v) {
                this.f25300b.computeCurrentVelocity(1000, this.f25302d);
                int yVelocity = (int) this.f25300b.getYVelocity();
                EnumC4915u enumC4915uM24575a = m24575a(yVelocity, getScrollY());
                if (enumC4915uM24575a != EnumC4915u.NULL) {
                    m24579a(enumC4915uM24575a, true, yVelocity, true);
                }
                m24574f();
                return true;
            }
            m24574f();
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "scrollTo --> x = " + i10 + ", y = " + i11 + ", getScrollToBottomValue() = " + getScrollToBottomValue() + ", getScrollToTopValue() = " + getScrollToTopValue());
        }
        if (i11 < getScrollToBottomValue()) {
            i11 = getScrollToBottomValue();
        }
        if (i11 > getScrollToTopValue()) {
            i11 = getScrollToTopValue();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGOuterScrollView", "scrollTo contentLayout height:: " + this.f25307i.getHeight());
        }
        super.scrollTo(i10, i11);
    }

    public void setBottomStatusContentHeight(int i10) {
        this.f25310l = i10;
        if (this.f25312n > i10) {
            this.f25309k = true;
        }
        m24572d();
    }

    public void setMiddleStatusContentHeight(int i10) {
        this.f25312n = i10;
        if (i10 > this.f25310l) {
            this.f25309k = true;
        }
        m24572d();
    }

    public void setOnScrollViewTouchListener(InterfaceC5194d interfaceC5194d) {
        this.f25297B = interfaceC5194d;
    }

    public void setScrollAvailable(boolean z10) {
        this.f25299a = z10;
    }

    public void setScrollChangeListener(InterfaceC5193c interfaceC5193c) {
        this.f25296A = interfaceC5193c;
    }

    public void setStatus(EnumC4915u enumC4915u) {
        this.f25308j = enumC4915u;
    }

    public void setTopStatusContentHeight(int i10) {
        this.f25311m = i10;
        m24572d();
    }

    /* JADX INFO: renamed from: b */
    public void m24583b(int i10) {
        this.f25306h.setMinHeight(i10 - this.f25310l);
        this.f25306h.requestLayout();
    }

    /* JADX INFO: renamed from: b */
    public boolean m24584b() {
        return getScrollY() > getScrollToBottomValue();
    }

    public RGOutScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RGOutScrollView(Context context) {
        this(context, null);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0783h0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        iArr[0] = iArr[0] + i12;
        iArr[1] = iArr[1] + i13;
        super.onNestedScroll(view, i10, i11, i12, i14, i13);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        EnumC4915u enumC4915uM24575a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onStopNestedScroll() --> target = " + view + ", isStartNestFling = " + this.f25319u);
        }
        if (this.f25319u) {
            this.f25319u = false;
        } else if (this.f25320v && (enumC4915uM24575a = m24575a(0, getScrollY())) != EnumC4915u.NULL) {
            m24579a(enumC4915uM24575a, true, 0, true);
        }
        super.onStopNestedScroll(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onStartNestedScroll() --> child = " + view + ", target = " + view2 + ", axes = " + i10 + ", scrollAvailable = " + this.f25299a);
        }
        if (this.f25299a && getScrollY() == getMaxScrollVal()) {
            return super.onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "onNestedPreScroll() --> target = " + view + ", dx = " + i10 + ", dy = " + i11 + ", consumed = " + Arrays.toString(iArr));
        }
        if (this.f25308j == EnumC4915u.SPECIFIC) {
            scrollBy(0, i11);
            iArr[1] = i11;
        } else {
            boolean z10 = i11 > 0 && getScrollY() < getScrollToTopValue();
            boolean z11 = i11 < 0 && getScrollY() >= 0 && !view.canScrollVertically(-1);
            if (z10 || z11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGOuterScrollView", "onNestedPreScroll() --> scroll scrollview!");
                }
                scrollBy(0, i11);
                iArr[1] = i11;
            }
        }
        super.onNestedPreScroll(view, i10, i11, iArr);
    }

    /* JADX INFO: renamed from: a */
    private void m24566a(Context context) {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_out_scroll_view, this);
        this.f25306h = (BlankLinearLayout) findViewById(C4662R.id.ll_blank);
        this.f25307i = (LinearLayout) findViewById(C4662R.id.ll_content);
        this.f25301c = new FlingHelper(context);
        this.f25302d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.f25298C = getOverScroller();
    }

    /* JADX INFO: renamed from: a */
    private boolean m24570a(MotionEvent motionEvent, View view, View view2) {
        if (view == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            this.f25305g = false;
            return false;
        }
        boolean zM24569a = m24569a(motionEvent.getRawX(), motionEvent.getRawY(), view, view2);
        boolean z10 = !zM24569a;
        if (motionEvent.getAction() == 0) {
            this.f25305g = z10;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOuterScrollView", "canMoveMap x:" + motionEvent.getRawX() + ",y:" + motionEvent.getRawY());
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGOuterScrollView", "canMoveMap inside: " + z10 + ",isDownOnMap: " + this.f25305g + ", " + motionEvent.getAction());
        }
        return (!this.f25305g || zM24569a || motionEvent.getAction() == 1) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m24569a(float f10, float f11, View view, View view2) {
        return m24571b(f10, f11, view) && !m24568a(f10, f11, view2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m24568a(float f10, float f11, View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = this.f25324z;
        int i10 = iArr[0];
        rect.left = i10;
        rect.right = i10 + view.getWidth();
        Rect rect2 = this.f25324z;
        int i11 = iArr[1];
        rect2.top = i11;
        rect2.bottom = i11 + view.getHeight();
        Rect rect3 = this.f25324z;
        return f11 > ((float) rect3.top) && f11 < ((float) rect3.bottom) && f10 >= ((float) rect3.left) && f10 < ((float) rect3.right);
    }

    /* JADX INFO: renamed from: a */
    public EnumC4915u m24575a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGOuterScrollView", "calculateNextStatus() --> velocityY = " + i10 + ", scrollY = " + i11 + ", scrollToMiddleValue = " + this.f25314p + ", mStatus = " + this.f25308j);
        }
        int i12 = C5192b.f25326a[this.f25308j.ordinal()];
        if (i12 == 1) {
            if (this.f25309k) {
                if (i11 > getScrollToMiddleValue()) {
                    return EnumC4915u.TOP;
                }
                if ((i10 < 0 && Math.abs(i10) > 1000) || i11 > this.f25313o) {
                    return EnumC4915u.SPECIFIC;
                }
                return EnumC4915u.BOTTOM;
            }
            if ((i10 < 0 && Math.abs(i10) > 1000) || i11 > this.f25314p) {
                return EnumC4915u.TOP;
            }
            return EnumC4915u.BOTTOM;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                return EnumC4915u.BOTTOM;
            }
            if (i10 <= 500 && i11 >= this.f25316r) {
                return EnumC4915u.TOP;
            }
            return EnumC4915u.BOTTOM;
        }
        if ((i10 < 0 && Math.abs(i10) > 1000) || i11 > this.f25315q) {
            return EnumC4915u.TOP;
        }
        if ((i10 > 0 && Math.abs(i10) > 1000) || i11 < this.f25313o) {
            return EnumC4915u.BOTTOM;
        }
        return EnumC4915u.SPECIFIC;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX INFO: renamed from: a */
    public boolean m24582a(boolean z10) {
        EnumC4915u enumC4915u = this.f25308j;
        EnumC4915u enumC4915u2 = EnumC4915u.BOTTOM;
        if (enumC4915u == enumC4915u2) {
            return false;
        }
        EnumC4915u enumC4915u3 = EnumC4915u.NULL;
        if (this.f25309k) {
            if (enumC4915u == EnumC4915u.TOP) {
                enumC4915u2 = EnumC4915u.SPECIFIC;
            } else if (enumC4915u != EnumC4915u.SPECIFIC) {
                enumC4915u2 = enumC4915u3;
            }
        } else if (enumC4915u != EnumC4915u.TOP) {
            enumC4915u2 = enumC4915u3;
        }
        if (enumC4915u2 == enumC4915u3) {
            return false;
        }
        m24578a(enumC4915u2, z10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m24578a(EnumC4915u enumC4915u, boolean z10) {
        EnumC4915u enumC4915u2 = EnumC4915u.BOTTOM;
        if (enumC4915u != enumC4915u2 && !this.f25299a) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOuterScrollView", "updateStatus: " + enumC4915u + ",scrollAvailable: " + this.f25299a);
                return;
            }
            return;
        }
        EnumC4915u enumC4915u3 = this.f25308j;
        if (enumC4915u != enumC4915u3) {
            if (!this.f25309k && enumC4915u == EnumC4915u.SPECIFIC) {
                if (enumC4915u3 == enumC4915u2) {
                    enumC4915u = EnumC4915u.TOP;
                } else if (enumC4915u3 == EnumC4915u.TOP) {
                    enumC4915u = enumC4915u2;
                }
            }
            m24579a(enumC4915u, z10, 0, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m24580a(int i10) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m24576a() {
        OverScroller overScroller = this.f25298C;
        if (overScroller != null) {
            overScroller.abortAnimation();
            return;
        }
        try {
            if (this.f25303e == null) {
                this.f25303e = FlingHelper.getDeclaredField(this, "mScroller");
            }
            Field field = this.f25303e;
            Object obj = field != null ? field.get(this) : null;
            if (obj == null) {
                return;
            }
            obj.getClass().getMethod("abortAnimation", null).invoke(obj, null);
        } catch (IllegalAccessException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RGOuterScrollView abortAnimation IllegalAccessException!", e10);
            }
        } catch (NoSuchMethodException e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RGOuterScrollView abortAnimation NoSuchMethodException!", e11);
            }
        } catch (InvocationTargetException e12) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RGOuterScrollView abortAnimation InvocationTargetException!", e12);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24577a(View view, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(i11, this.f25311m);
            view.setLayoutParams(marginLayoutParams);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGOuterScrollView", "addContentView: " + i10 + "，" + i11);
        }
        marginLayoutParams.width = i11;
        marginLayoutParams.leftMargin = i10;
        marginLayoutParams.height = this.f25311m;
        C7266h.m38094a(view);
        this.f25321w = view;
        this.f25307i.addView(view);
    }

    /* JADX INFO: renamed from: a */
    private void m24567a(View view) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = this.f25323y;
            int i10 = iArr[0];
            rect.left = i10;
            rect.right = i10 + view.getWidth();
            Rect rect2 = this.f25323y;
            int i11 = iArr[1];
            rect2.top = i11;
            rect2.bottom = i11 + view.getHeight();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOuterScrollView", "mAddedViewRect initViewRect: " + Arrays.toString(iArr) + SystemInfoUtil.COMMA + this.f25323y);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m24581a(EnumC4915u enumC4915u) {
        return this.f25308j == enumC4915u;
    }
}
