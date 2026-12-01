package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.core.widget.C0870g;
import com.artillery.ctc.uitls.MemoryConstants;
import java.lang.reflect.Method;
import p424k.InterfaceC15121f;

/* JADX INFO: renamed from: androidx.appcompat.widget.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C0620j0 implements InterfaceC15121f {

    /* JADX INFO: renamed from: G */
    public static Method f2601G;

    /* JADX INFO: renamed from: H */
    public static Method f2602H;

    /* JADX INFO: renamed from: A */
    public Runnable f2603A;

    /* JADX INFO: renamed from: B */
    public final Handler f2604B;

    /* JADX INFO: renamed from: C */
    public final Rect f2605C;

    /* JADX INFO: renamed from: D */
    public Rect f2606D;

    /* JADX INFO: renamed from: E */
    public boolean f2607E;

    /* JADX INFO: renamed from: F */
    public PopupWindow f2608F;

    /* JADX INFO: renamed from: a */
    public Context f2609a;

    /* JADX INFO: renamed from: b */
    public ListAdapter f2610b;

    /* JADX INFO: renamed from: c */
    public C0614g0 f2611c;

    /* JADX INFO: renamed from: d */
    public int f2612d;

    /* JADX INFO: renamed from: e */
    public int f2613e;

    /* JADX INFO: renamed from: f */
    public int f2614f;

    /* JADX INFO: renamed from: g */
    public int f2615g;

    /* JADX INFO: renamed from: h */
    public int f2616h;

    /* JADX INFO: renamed from: i */
    public boolean f2617i;

    /* JADX INFO: renamed from: j */
    public boolean f2618j;

    /* JADX INFO: renamed from: k */
    public boolean f2619k;

    /* JADX INFO: renamed from: l */
    public int f2620l;

    /* JADX INFO: renamed from: m */
    public boolean f2621m;

    /* JADX INFO: renamed from: n */
    public boolean f2622n;

    /* JADX INFO: renamed from: o */
    public int f2623o;

    /* JADX INFO: renamed from: p */
    public View f2624p;

    /* JADX INFO: renamed from: q */
    public int f2625q;

    /* JADX INFO: renamed from: r */
    public DataSetObserver f2626r;

    /* JADX INFO: renamed from: s */
    public View f2627s;

    /* JADX INFO: renamed from: t */
    public Drawable f2628t;

    /* JADX INFO: renamed from: u */
    public AdapterView.OnItemClickListener f2629u;

    /* JADX INFO: renamed from: v */
    public AdapterView.OnItemSelectedListener f2630v;

    /* JADX INFO: renamed from: w */
    public final i f2631w;

    /* JADX INFO: renamed from: x */
    public final h f2632x;

    /* JADX INFO: renamed from: y */
    public final g f2633y;

    /* JADX INFO: renamed from: z */
    public final e f2634z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewM2639t = C0620j0.this.m2639t();
            if (viewM2639t == null || viewM2639t.getWindowToken() == null) {
                return;
            }
            C0620j0.this.mo2114c();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$b */
    public class b implements AdapterView.OnItemSelectedListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            C0614g0 c0614g0;
            if (i10 == -1 || (c0614g0 = C0620j0.this.f2611c) == null) {
                return;
            }
            c0614g0.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static int m2646a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static void m2647a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* JADX INFO: renamed from: b */
        public static void m2648b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0620j0.this.m2637r();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$f */
    public class f extends DataSetObserver {
        public f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C0620j0.this.mo2113a()) {
                C0620j0.this.mo2114c();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C0620j0.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$g */
    public class g implements AbsListView.OnScrollListener {
        public g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || C0620j0.this.m2612A() || C0620j0.this.f2608F.getContentView() == null) {
                return;
            }
            C0620j0 c0620j0 = C0620j0.this;
            c0620j0.f2604B.removeCallbacks(c0620j0.f2631w);
            C0620j0.this.f2631w.run();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$h */
    public class h implements View.OnTouchListener {
        public h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C0620j0.this.f2608F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < C0620j0.this.f2608F.getWidth() && y10 >= 0 && y10 < C0620j0.this.f2608F.getHeight()) {
                C0620j0 c0620j0 = C0620j0.this;
                c0620j0.f2604B.postDelayed(c0620j0.f2631w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            C0620j0 c0620j1 = C0620j0.this;
            c0620j1.f2604B.removeCallbacks(c0620j1.f2631w);
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.j0$i */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0614g0 c0614g0 = C0620j0.this.f2611c;
            if (c0614g0 == null || !c0614g0.isAttachedToWindow() || C0620j0.this.f2611c.getCount() <= C0620j0.this.f2611c.getChildCount()) {
                return;
            }
            int childCount = C0620j0.this.f2611c.getChildCount();
            C0620j0 c0620j0 = C0620j0.this;
            if (childCount <= c0620j0.f2623o) {
                c0620j0.f2608F.setInputMethodMode(2);
                C0620j0.this.mo2114c();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f2601G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f2602H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public C0620j0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f2612d = -2;
        this.f2613e = -2;
        this.f2616h = 1002;
        this.f2620l = 0;
        this.f2621m = false;
        this.f2622n = false;
        this.f2623o = Integer.MAX_VALUE;
        this.f2625q = 0;
        this.f2631w = new i();
        this.f2632x = new h();
        this.f2633y = new g();
        this.f2634z = new e();
        this.f2605C = new Rect();
        this.f2609a = context;
        this.f2604B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i10, i11);
        this.f2614f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f2615g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2617i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0633q c0633q = new C0633q(context, attributeSet, i10, i11);
        this.f2608F = c0633q;
        c0633q.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: A */
    public boolean m2612A() {
        return this.f2608F.getInputMethodMode() == 2;
    }

    /* JADX INFO: renamed from: B */
    public boolean m2613B() {
        return this.f2607E;
    }

    /* JADX INFO: renamed from: C */
    public final void m2614C() {
        View view = this.f2624p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f2624p);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public void m2615D(View view) {
        this.f2627s = view;
    }

    /* JADX INFO: renamed from: E */
    public void m2616E(int i10) {
        this.f2608F.setAnimationStyle(i10);
    }

    /* JADX INFO: renamed from: F */
    public void m2617F(int i10) {
        Drawable background = this.f2608F.getBackground();
        if (background == null) {
            m2629R(i10);
            return;
        }
        background.getPadding(this.f2605C);
        Rect rect = this.f2605C;
        this.f2613e = rect.left + rect.right + i10;
    }

    /* JADX INFO: renamed from: G */
    public void m2618G(int i10) {
        this.f2620l = i10;
    }

    /* JADX INFO: renamed from: H */
    public void m2619H(Rect rect) {
        this.f2606D = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: I */
    public void m2620I(int i10) {
        this.f2608F.setInputMethodMode(i10);
    }

    /* JADX INFO: renamed from: J */
    public void m2621J(boolean z10) {
        this.f2607E = z10;
        this.f2608F.setFocusable(z10);
    }

    /* JADX INFO: renamed from: K */
    public void m2622K(PopupWindow.OnDismissListener onDismissListener) {
        this.f2608F.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: L */
    public void m2623L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f2629u = onItemClickListener;
    }

    /* JADX INFO: renamed from: M */
    public void m2624M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f2630v = onItemSelectedListener;
    }

    /* JADX INFO: renamed from: N */
    public void m2625N(boolean z10) {
        this.f2619k = true;
        this.f2618j = z10;
    }

    /* JADX INFO: renamed from: O */
    public final void m2626O(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.m2648b(this.f2608F, z10);
            return;
        }
        Method method = f2601G;
        if (method != null) {
            try {
                method.invoke(this.f2608F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public void m2627P(int i10) {
        this.f2625q = i10;
    }

    /* JADX INFO: renamed from: Q */
    public void m2628Q(int i10) {
        C0614g0 c0614g0 = this.f2611c;
        if (!mo2113a() || c0614g0 == null) {
            return;
        }
        c0614g0.setListSelectionHidden(false);
        c0614g0.setSelection(i10);
        if (c0614g0.getChoiceMode() != 0) {
            c0614g0.setItemChecked(i10, true);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m2629R(int i10) {
        this.f2613e = i10;
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: a */
    public boolean mo2113a() {
        return this.f2608F.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public void m2630b(Drawable drawable) {
        this.f2608F.setBackgroundDrawable(drawable);
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: c */
    public void mo2114c() {
        int iM2636q = m2636q();
        boolean zM2612A = m2612A();
        C0870g.m4408b(this.f2608F, this.f2616h);
        if (this.f2608F.isShowing()) {
            if (m2639t().isAttachedToWindow()) {
                int width = this.f2613e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m2639t().getWidth();
                }
                int i10 = this.f2612d;
                if (i10 == -1) {
                    if (!zM2612A) {
                        iM2636q = -1;
                    }
                    PopupWindow popupWindow = this.f2608F;
                    if (zM2612A) {
                        popupWindow.setWidth(this.f2613e == -1 ? -1 : 0);
                        this.f2608F.setHeight(0);
                    } else {
                        popupWindow.setWidth(this.f2613e == -1 ? -1 : 0);
                        this.f2608F.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iM2636q = i10;
                }
                this.f2608F.setOutsideTouchable((this.f2622n || this.f2621m) ? false : true);
                this.f2608F.update(m2639t(), this.f2614f, this.f2615g, width < 0 ? -1 : width, iM2636q < 0 ? -1 : iM2636q);
                return;
            }
            return;
        }
        int width2 = this.f2613e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m2639t().getWidth();
        }
        int i11 = this.f2612d;
        if (i11 == -1) {
            iM2636q = -1;
        } else if (i11 != -2) {
            iM2636q = i11;
        }
        this.f2608F.setWidth(width2);
        this.f2608F.setHeight(iM2636q);
        m2626O(true);
        this.f2608F.setOutsideTouchable((this.f2622n || this.f2621m) ? false : true);
        this.f2608F.setTouchInterceptor(this.f2632x);
        if (this.f2619k) {
            C0870g.m4407a(this.f2608F, this.f2618j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f2602H;
            if (method != null) {
                try {
                    method.invoke(this.f2608F, this.f2606D);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.m2647a(this.f2608F, this.f2606D);
        }
        C0870g.m4409c(this.f2608F, m2639t(), this.f2614f, this.f2615g, this.f2620l);
        this.f2611c.setSelection(-1);
        if (!this.f2607E || this.f2611c.isInTouchMode()) {
            m2637r();
        }
        if (this.f2607E) {
            return;
        }
        this.f2604B.post(this.f2634z);
    }

    /* JADX INFO: renamed from: d */
    public int m2631d() {
        return this.f2614f;
    }

    @Override // p424k.InterfaceC15121f
    public void dismiss() {
        this.f2608F.dismiss();
        m2614C();
        this.f2608F.setContentView(null);
        this.f2611c = null;
        this.f2604B.removeCallbacks(this.f2631w);
    }

    /* JADX INFO: renamed from: f */
    public void m2632f(int i10) {
        this.f2614f = i10;
    }

    /* JADX INFO: renamed from: h */
    public Drawable m2633h() {
        return this.f2608F.getBackground();
    }

    /* JADX INFO: renamed from: j */
    public void m2634j(int i10) {
        this.f2615g = i10;
        this.f2617i = true;
    }

    /* JADX INFO: renamed from: m */
    public int m2635m() {
        if (this.f2617i) {
            return this.f2615g;
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public void mo2342n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f2626r;
        if (dataSetObserver == null) {
            this.f2626r = new f();
        } else {
            ListAdapter listAdapter2 = this.f2610b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2610b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2626r);
        }
        C0614g0 c0614g0 = this.f2611c;
        if (c0614g0 != null) {
            c0614g0.setAdapter(this.f2610b);
        }
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: p */
    public ListView mo2120p() {
        return this.f2611c;
    }

    /* JADX INFO: renamed from: q */
    public final int m2636q() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f2611c == null) {
            Context context = this.f2609a;
            this.f2603A = new a();
            C0614g0 c0614g0Mo2638s = mo2638s(context, !this.f2607E);
            this.f2611c = c0614g0Mo2638s;
            Drawable drawable = this.f2628t;
            if (drawable != null) {
                c0614g0Mo2638s.setSelector(drawable);
            }
            this.f2611c.setAdapter(this.f2610b);
            this.f2611c.setOnItemClickListener(this.f2629u);
            this.f2611c.setFocusable(true);
            this.f2611c.setFocusableInTouchMode(true);
            this.f2611c.setOnItemSelectedListener(new b());
            this.f2611c.setOnScrollListener(this.f2633y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2630v;
            if (onItemSelectedListener != null) {
                this.f2611c.setOnItemSelectedListener(onItemSelectedListener);
            }
            C0614g0 c0614g0 = this.f2611c;
            View view2 = this.f2624p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f2625q;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(c0614g0, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f2625q);
                } else {
                    linearLayout.addView(c0614g0, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f2613e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = c0614g0;
            }
            this.f2608F.setContentView(view);
        } else {
            View view3 = this.f2624p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f2608F.getBackground();
        Rect rect = this.f2605C;
        if (background != null) {
            background.getPadding(rect);
            Rect rect2 = this.f2605C;
            int i14 = rect2.top;
            i10 = rect2.bottom + i14;
            if (!this.f2617i) {
                this.f2615g = -i14;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        int iM2640u = m2640u(m2639t(), this.f2615g, this.f2608F.getInputMethodMode() == 2);
        if (this.f2621m || this.f2612d == -1) {
            return iM2640u + i10;
        }
        int i15 = this.f2613e;
        if (i15 == -2) {
            int i16 = this.f2609a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f2605C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect3.left + rect3.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, MemoryConstants.f12967GB);
        } else {
            int i17 = this.f2609a.getResources().getDisplayMetrics().widthPixels;
            Rect rect4 = this.f2605C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect4.left + rect4.right), MemoryConstants.f12967GB);
        }
        int iMo2551d = this.f2611c.mo2551d(iMakeMeasureSpec, 0, -1, iM2640u - measuredHeight, -1);
        if (iMo2551d > 0) {
            measuredHeight += i10 + this.f2611c.getPaddingTop() + this.f2611c.getPaddingBottom();
        }
        return iMo2551d + measuredHeight;
    }

    /* JADX INFO: renamed from: r */
    public void m2637r() {
        C0614g0 c0614g0 = this.f2611c;
        if (c0614g0 != null) {
            c0614g0.setListSelectionHidden(true);
            c0614g0.requestLayout();
        }
    }

    /* JADX INFO: renamed from: s */
    public C0614g0 mo2638s(Context context, boolean z10) {
        return new C0614g0(context, z10);
    }

    /* JADX INFO: renamed from: t */
    public View m2639t() {
        return this.f2627s;
    }

    /* JADX INFO: renamed from: u */
    public final int m2640u(View view, int i10, boolean z10) {
        return c.m2646a(this.f2608F, view, i10, z10);
    }

    /* JADX INFO: renamed from: v */
    public Object m2641v() {
        if (mo2113a()) {
            return this.f2611c.getSelectedItem();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public long m2642w() {
        if (mo2113a()) {
            return this.f2611c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: x */
    public int m2643x() {
        if (mo2113a()) {
            return this.f2611c.getSelectedItemPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: y */
    public View m2644y() {
        if (mo2113a()) {
            return this.f2611c.getSelectedView();
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public int m2645z() {
        return this.f2613e;
    }

    public C0620j0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public C0620j0(Context context) {
        this(context, null, R$attr.listPopupWindowStyle);
    }
}
