package com.baidu.platform.comapi.bikenavi.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Scroller;
import com.baidu.bikenavi.C3594R;
import com.baidu.platform.comapi.wnplatform.p222o.EnumC7848c;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class CustomScrollView extends ScrollView {
    public static final Object TAG = new Object();

    /* JADX INFO: renamed from: a */
    private VelocityTracker f36467a;

    /* JADX INFO: renamed from: b */
    private int f36468b;
    public int bottom;

    /* JADX INFO: renamed from: c */
    private int f36469c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7582c f36470d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7582c f36471e;

    /* JADX INFO: renamed from: f */
    private GestureDetector f36472f;

    /* JADX INFO: renamed from: g */
    private GestureDetector f36473g;

    /* JADX INFO: renamed from: h */
    private int f36474h;

    /* JADX INFO: renamed from: i */
    private int f36475i;

    /* JADX INFO: renamed from: j */
    private LinearLayout f36476j;

    /* JADX INFO: renamed from: k */
    private View f36477k;

    /* JADX INFO: renamed from: l */
    private LinearLayout f36478l;

    /* JADX INFO: renamed from: m */
    private boolean f36479m;

    /* JADX INFO: renamed from: n */
    private EnumC7848c f36480n;
    protected Field scrollerField;
    public int top;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.CustomScrollView$a */
    public static /* synthetic */ class C7580a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36481a;

        static {
            int[] iArr = new int[EnumC7848c.values().length];
            f36481a = iArr;
            try {
                iArr[EnumC7848c.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36481a[EnumC7848c.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.CustomScrollView$b */
    public class C7581b extends GestureDetector.SimpleOnGestureListener {
        public C7581b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return f11 > LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.CustomScrollView$c */
    public interface InterfaceC7582c {
        /* JADX INFO: renamed from: a */
        void mo40301a(int i10);

        /* JADX INFO: renamed from: a */
        void mo40302a(EnumC7848c enumC7848c, EnumC7848c enumC7848c2);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.CustomScrollView$d */
    public class C7583d extends GestureDetector.SimpleOnGestureListener {
        public C7583d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return Math.abs(f11) > Math.abs(f10);
        }
    }

    public CustomScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36474h = 0;
        this.f36475i = 0;
        this.f36479m = false;
        this.f36480n = EnumC7848c.BOTTOM;
        m40297a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m40297a(Context context) {
        setTag(TAG);
        this.f36472f = new GestureDetector(context, new C7583d());
        this.f36473g = new GestureDetector(context, new C7581b());
        setFadingEdgeLength(0);
        setVerticalScrollBarEnabled(false);
        this.top = C7857h.m42334b(context) - C7857h.m42336d(context);
        this.bottom = 0;
        this.f36469c = 3;
        C7865a.m42372a((Activity) getContext(), C3594R.layout.wsdk_layout_custom_scroll_view, this);
        this.f36476j = (LinearLayout) findViewById(C3594R.id.ll_blank);
        LinearLayout linearLayout = (LinearLayout) findViewById(C3594R.id.ll_content);
        this.f36478l = linearLayout;
        linearLayout.setMinimumHeight(this.top);
    }

    public static Field getDeclaredField(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void addContentView(View view) {
        this.f36478l.addView(view);
    }

    @Override // android.widget.ScrollView, android.view.View
    public int computeVerticalScrollRange() {
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange();
        this.f36474h = iComputeVerticalScrollRange;
        return iComputeVerticalScrollRange;
    }

    public EnumC7848c getStatus() {
        return this.f36480n;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            m40296a();
        }
        return super.onInterceptTouchEvent(motionEvent) && this.f36472f.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f36475i = i13 - i11;
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        InterfaceC7582c interfaceC7582c = this.f36470d;
        if (interfaceC7582c != null) {
            interfaceC7582c.mo40301a(i11);
        }
        InterfaceC7582c interfaceC7582c2 = this.f36471e;
        if (interfaceC7582c2 != null) {
            interfaceC7582c2.mo40301a(i11);
        }
        boolean z10 = this.f36474h - this.f36475i == i11;
        if (i11 == 0 || z10) {
            try {
                if (this.scrollerField == null) {
                    this.scrollerField = getDeclaredField(this, "mScroller");
                }
                Object obj = this.scrollerField.get(this);
                if (obj != null && (obj instanceof Scroller)) {
                    ((Scroller) obj).abortAnimation();
                }
                return;
            } catch (Exception unused) {
            }
        }
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewConfiguration.get(getContext());
        this.f36468b = ViewConfiguration.getMaximumFlingVelocity();
        View view = this.f36477k;
        if ((view == null ? false : m40300a(motionEvent, view)) && this.f36480n == EnumC7848c.BOTTOM) {
            return false;
        }
        m40298a(motionEvent);
        if (motionEvent.getAction() == 1) {
            VelocityTracker velocityTracker = this.f36467a;
            velocityTracker.computeCurrentVelocity(1000, this.f36468b);
            EnumC7848c enumC7848cM40295a = m40295a((int) velocityTracker.getYVelocity(), getScrollY());
            if (enumC7848cM40295a != EnumC7848c.NULL) {
                updateStatus(enumC7848cM40295a, true);
                return true;
            }
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void removeContentView(View view) {
        LinearLayout linearLayout = this.f36478l;
        if (linearLayout != null) {
            linearLayout.removeView(view);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 == null || !((view2 instanceof WebView) || (view2 instanceof ListView) || (view2 instanceof ScrollView))) {
            super.requestChildFocus(view, view2);
        }
    }

    public void setBlankHeight(int i10) {
        this.f36476j.removeAllViews();
        this.f36477k = new View(getContext());
        this.f36477k.setLayoutParams(new AbsListView.LayoutParams(0, i10));
        this.f36476j.addView(this.f36477k);
    }

    public void setCustomOnScrollChangeListener(InterfaceC7582c interfaceC7582c) {
        this.f36471e = interfaceC7582c;
    }

    public void setOnScrollChangeListener(InterfaceC7582c interfaceC7582c) {
        this.f36470d = interfaceC7582c;
    }

    public void setStatusHeight(int i10, int i11) {
        this.f36478l.setMinimumHeight(i10);
        this.top = i10;
        this.bottom = i11;
        this.f36469c = 3;
    }

    public void updateStatus(EnumC7848c enumC7848c, boolean z10) {
        InterfaceC7582c interfaceC7582c = this.f36470d;
        if (interfaceC7582c != null) {
            interfaceC7582c.mo40302a(this.f36480n, enumC7848c);
        }
        InterfaceC7582c interfaceC7582c2 = this.f36471e;
        if (interfaceC7582c2 != null) {
            interfaceC7582c2.mo40302a(this.f36480n, enumC7848c);
        }
        this.f36480n = enumC7848c;
        int i10 = C7580a.f36481a[enumC7848c.ordinal()];
        if (i10 == 1) {
            int i11 = this.bottom;
            if (z10) {
                smoothScrollTo(0, i11);
                return;
            } else {
                scrollTo(0, i11);
                return;
            }
        }
        if (i10 != 2) {
            return;
        }
        int i12 = this.top;
        if (z10) {
            smoothScrollTo(0, i12);
        } else {
            scrollTo(0, i12);
        }
    }

    public CustomScrollView(Context context) {
        this(context, null);
    }

    public CustomScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f36474h = 0;
        this.f36475i = 0;
        this.f36479m = false;
        this.f36480n = EnumC7848c.BOTTOM;
        m40297a(context);
    }

    /* JADX INFO: renamed from: a */
    private EnumC7848c m40295a(int i10, int i11) {
        int i12 = C7580a.f36481a[this.f36480n.ordinal()];
        if (i12 == 1) {
            if ((i10 < 0 && Math.abs(i10) > 1000) || i11 > this.f36469c) {
                return EnumC7848c.TOP;
            }
            return EnumC7848c.BOTTOM;
        }
        if (i12 != 2) {
            return EnumC7848c.BOTTOM;
        }
        if (i10 <= 1000 && i11 >= this.f36469c) {
            if (i11 > this.top) {
                return EnumC7848c.NULL;
            }
            return EnumC7848c.TOP;
        }
        return EnumC7848c.BOTTOM;
    }

    /* JADX INFO: renamed from: a */
    private void m40298a(MotionEvent motionEvent) {
        if (this.f36467a == null) {
            this.f36467a = VelocityTracker.obtain();
        }
        this.f36467a.addMovement(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private boolean m40300a(MotionEvent motionEvent, View view) {
        boolean zM40299a = m40299a(motionEvent.getY(), view);
        if (motionEvent.getAction() == 0) {
            if (zM40299a) {
                this.f36479m = true;
            } else {
                this.f36479m = false;
            }
        }
        if (motionEvent.getAction() == 1) {
            this.f36479m = false;
        }
        return this.f36479m && zM40299a && motionEvent.getAction() != 1;
    }

    /* JADX INFO: renamed from: a */
    private boolean m40299a(float f10, View view) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        return f10 > ((float) rect.top) && f10 < ((float) (rect.bottom - getScrollY()));
    }

    /* JADX INFO: renamed from: a */
    private void m40296a() {
        try {
            if (this.scrollerField == null) {
                this.scrollerField = getDeclaredField(this, "mScroller");
            }
            Object obj = this.scrollerField.get(this);
            if (obj == null) {
                return;
            }
            obj.getClass().getMethod("abortAnimation", null).invoke(obj, null);
        } catch (Exception unused) {
        }
    }
}
