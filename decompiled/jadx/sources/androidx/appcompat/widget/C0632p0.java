package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.AbstractC0506a;
import com.artillery.ctc.uitls.MemoryConstants;
import p400j.C14701a;

/* JADX INFO: renamed from: androidx.appcompat.widget.p0 */
/* JADX INFO: loaded from: classes.dex */
public class C0632p0 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j */
    public static final Interpolator f2683j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public Runnable f2684a;

    /* JADX INFO: renamed from: b */
    public c f2685b;

    /* JADX INFO: renamed from: c */
    public LinearLayoutCompat f2686c;

    /* JADX INFO: renamed from: d */
    public Spinner f2687d;

    /* JADX INFO: renamed from: e */
    public boolean f2688e;

    /* JADX INFO: renamed from: f */
    public int f2689f;

    /* JADX INFO: renamed from: g */
    public int f2690g;

    /* JADX INFO: renamed from: h */
    public int f2691h;

    /* JADX INFO: renamed from: i */
    public int f2692i;

    /* JADX INFO: renamed from: androidx.appcompat.widget.p0$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f2693a;

        public a(View view) {
            this.f2693a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0632p0.this.smoothScrollTo(this.f2693a.getLeft() - ((C0632p0.this.getWidth() - this.f2693a.getWidth()) / 2), 0);
            C0632p0.this.f2684a = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.p0$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C0632p0.this.f2686c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((d) C0632p0.this.f2686c.getChildAt(i10)).m2722b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return C0632p0.this.m2717c((AbstractC0506a.c) getItem(i10), true);
            }
            ((d) view).m2721a((AbstractC0506a.c) getItem(i10));
            return view;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.p0$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).m2722b().m1946e();
            int childCount = C0632p0.this.f2686c.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = C0632p0.this.f2686c.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.p0$d */
    public class d extends LinearLayout {

        /* JADX INFO: renamed from: a */
        public final int[] f2697a;

        /* JADX INFO: renamed from: b */
        public AbstractC0506a.c f2698b;

        /* JADX INFO: renamed from: c */
        public TextView f2699c;

        /* JADX INFO: renamed from: d */
        public ImageView f2700d;

        /* JADX INFO: renamed from: e */
        public View f2701e;

        public d(Context context, AbstractC0506a.c cVar, boolean z10) {
            super(context, null, R$attr.actionBarTabStyle);
            int[] iArr = {R.attr.background};
            this.f2697a = iArr;
            this.f2698b = cVar;
            C0646w0 c0646w0M2775v = C0646w0.m2775v(context, null, iArr, R$attr.actionBarTabStyle, 0);
            if (c0646w0M2775v.m2794s(0)) {
                setBackgroundDrawable(c0646w0M2775v.m2782g(0));
            }
            c0646w0M2775v.m2796x();
            if (z10) {
                setGravity(8388627);
            }
            m2723c();
        }

        /* JADX INFO: renamed from: a */
        public void m2721a(AbstractC0506a.c cVar) {
            this.f2698b = cVar;
            m2723c();
        }

        /* JADX INFO: renamed from: b */
        public AbstractC0506a.c m2722b() {
            return this.f2698b;
        }

        /* JADX INFO: renamed from: c */
        public void m2723c() {
            AbstractC0506a.c cVar = this.f2698b;
            View viewM1943b = cVar.m1943b();
            if (viewM1943b != null) {
                ViewParent parent = viewM1943b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewM1943b);
                    }
                    addView(viewM1943b);
                }
                this.f2701e = viewM1943b;
                TextView textView = this.f2699c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f2700d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f2700d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f2701e;
            if (view != null) {
                removeView(view);
                this.f2701e = null;
            }
            Drawable drawableM1944c = cVar.m1944c();
            CharSequence charSequenceM1945d = cVar.m1945d();
            ImageView imageView2 = this.f2700d;
            if (drawableM1944c != null) {
                if (imageView2 == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f2700d = appCompatImageView;
                }
                this.f2700d.setImageDrawable(drawableM1944c);
                this.f2700d.setVisibility(0);
            } else if (imageView2 != null) {
                imageView2.setVisibility(8);
                this.f2700d.setImageDrawable(null);
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM1945d);
            TextView textView2 = this.f2699c;
            if (!zIsEmpty) {
                if (textView2 == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R$attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f2699c = appCompatTextView;
                }
                this.f2699c.setText(charSequenceM1945d);
                this.f2699c.setVisibility(0);
            } else if (textView2 != null) {
                textView2.setVisibility(8);
                this.f2699c.setText((CharSequence) null);
            }
            ImageView imageView3 = this.f2700d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.m1942a());
            }
            C0601b1.m2515a(this, zIsEmpty ? cVar.m1942a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (C0632p0.this.f2689f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = C0632p0.this.f2689f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, MemoryConstants.f12967GB), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2715a(int i10) {
        View childAt = this.f2686c.getChildAt(i10);
        Runnable runnable = this.f2684a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f2684a = aVar;
        post(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final Spinner m2716b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R$attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.C0577a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* JADX INFO: renamed from: c */
    public d m2717c(AbstractC0506a.c cVar, boolean z10) {
        d dVar = new d(getContext(), cVar, z10);
        if (z10) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f2691h));
            return dVar;
        }
        dVar.setFocusable(true);
        if (this.f2685b == null) {
            this.f2685b = new c();
        }
        dVar.setOnClickListener(this.f2685b);
        return dVar;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2718d() {
        Spinner spinner = this.f2687d;
        return spinner != null && spinner.getParent() == this;
    }

    /* JADX INFO: renamed from: e */
    public final void m2719e() {
        if (m2718d()) {
            return;
        }
        if (this.f2687d == null) {
            this.f2687d = m2716b();
        }
        removeView(this.f2686c);
        addView(this.f2687d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f2687d.getAdapter() == null) {
            this.f2687d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f2684a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f2684a = null;
        }
        this.f2687d.setSelection(this.f2692i);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2720f() {
        if (!m2718d()) {
            return false;
        }
        removeView(this.f2687d);
        addView(this.f2686c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f2687d.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f2684a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C14701a c14701aM76351b = C14701a.m76351b(getContext());
        setContentHeight(c14701aM76351b.m76356f());
        this.f2690g = c14701aM76351b.m76355e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f2684a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).m2722b().m1946e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.f2686c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f2689f = -1;
        } else {
            if (childCount > 2) {
                this.f2689f = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f2689f = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f2689f = Math.min(this.f2689f, this.f2690g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f2691h, MemoryConstants.f12967GB);
        if (z10 || !this.f2688e) {
            m2720f();
        } else {
            this.f2686c.measure(0, iMakeMeasureSpec);
            if (this.f2686c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                m2719e();
            } else {
                m2720f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f2692i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.f2688e = z10;
    }

    public void setContentHeight(int i10) {
        this.f2691h = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f2692i = i10;
        int childCount = this.f2686c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f2686c.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                m2715a(i10);
            }
            i11++;
        }
        Spinner spinner = this.f2687d;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }
}
