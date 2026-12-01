package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import androidx.core.view.C0792j1;
import androidx.core.view.InterfaceC0796k1;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0596a extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final a f2479a;

    /* JADX INFO: renamed from: b */
    public final Context f2480b;

    /* JADX INFO: renamed from: c */
    public ActionMenuView f2481c;

    /* JADX INFO: renamed from: d */
    public ActionMenuPresenter f2482d;

    /* JADX INFO: renamed from: e */
    public int f2483e;

    /* JADX INFO: renamed from: f */
    public C0792j1 f2484f;

    /* JADX INFO: renamed from: g */
    public boolean f2485g;

    /* JADX INFO: renamed from: h */
    public boolean f2486h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a */
    public class a implements InterfaceC0796k1 {

        /* JADX INFO: renamed from: a */
        public boolean f2487a = false;

        /* JADX INFO: renamed from: b */
        public int f2488b;

        public a() {
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: a */
        public void mo2475a(View view) {
            this.f2487a = true;
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: b */
        public void mo1893b(View view) {
            if (this.f2487a) {
                return;
            }
            AbstractC0596a abstractC0596a = AbstractC0596a.this;
            abstractC0596a.f2484f = null;
            AbstractC0596a.super.setVisibility(this.f2488b);
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: c */
        public void mo1894c(View view) {
            AbstractC0596a.super.setVisibility(0);
            this.f2487a = false;
        }

        /* JADX INFO: renamed from: d */
        public a m2476d(C0792j1 c0792j1, int i10) {
            AbstractC0596a.this.f2484f = c0792j1;
            this.f2488b = i10;
            return this;
        }
    }

    public AbstractC0596a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2479a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f2480b = context;
        } else {
            this.f2480b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m2472d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    /* JADX INFO: renamed from: c */
    public int m2473c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* JADX INFO: renamed from: e */
    public int m2474e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: f */
    public C0792j1 mo2251f(int i10, long j10) {
        C0792j1 c0792j1 = this.f2484f;
        if (c0792j1 != null) {
            c0792j1.m4201c();
        }
        if (i10 != 0) {
            C0792j1 c0792j1M4200b = C0762c1.m3998e(this).m4200b(LlmConfig.TEMPERATURE_MIN);
            c0792j1M4200b.m4203e(j10);
            c0792j1M4200b.m4205g(this.f2479a.m2476d(c0792j1M4200b, i10));
            return c0792j1M4200b;
        }
        if (getVisibility() != 0) {
            setAlpha(LlmConfig.TEMPERATURE_MIN);
        }
        C0792j1 c0792j1M4200b2 = C0762c1.m3998e(this).m4200b(1.0f);
        c0792j1M4200b2.m4203e(j10);
        c0792j1M4200b2.m4205g(this.f2479a.m2476d(c0792j1M4200b2, i10));
        return c0792j1M4200b2;
    }

    public int getAnimatedVisibility() {
        return this.f2484f != null ? this.f2479a.f2488b : getVisibility();
    }

    public int getContentHeight() {
        return this.f2483e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f2482d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m2295H(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2486h = false;
        }
        if (!this.f2486h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2486h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2486h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2485g = false;
        }
        if (!this.f2485g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2485g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2485g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f2483e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C0792j1 c0792j1 = this.f2484f;
            if (c0792j1 != null) {
                c0792j1.m4201c();
            }
            super.setVisibility(i10);
        }
    }

    public AbstractC0596a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
