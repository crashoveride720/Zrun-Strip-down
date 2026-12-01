package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.C0758b2;
import androidx.core.view.C0759b3;
import androidx.core.view.C0762c1;
import androidx.core.view.InterfaceC0795k0;
import com.zijun.voicelib.llm.LlmConfig;
import p402j1.C14715a;
import p579qf.C17664d;

/* JADX INFO: renamed from: com.google.android.material.internal.w */
/* JADX INFO: loaded from: classes4.dex */
public class C10412w {

    /* JADX INFO: renamed from: com.google.android.material.internal.w$a */
    public class a implements InterfaceC0795k0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f63228a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ d f63229b;

        public a(c cVar, d dVar) {
            this.f63228a = cVar;
            this.f63229b = dVar;
        }

        @Override // androidx.core.view.InterfaceC0795k0
        public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
            return this.f63228a.mo59804a(view, c0758b2, new d(this.f63229b));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.w$b */
    public class b implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C0762c1.m4013l0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.w$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        C0758b2 mo59804a(View view, C0758b2 c0758b2, d dVar);
    }

    /* JADX INFO: renamed from: b */
    public static void m60783b(View view, c cVar) {
        C0762c1.m3955B0(view, new a(cVar, new d(C0762c1.m3962F(view), view.getPaddingTop(), C0762c1.m3960E(view), view.getPaddingBottom())));
        m60791j(view);
    }

    /* JADX INFO: renamed from: c */
    public static float m60784c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public static Integer m60785d(View view) {
        ColorStateList colorStateListM86213f = C17664d.m86213f(view.getBackground());
        if (colorStateListM86213f != null) {
            return Integer.valueOf(colorStateListM86213f.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static InputMethodManager m60786e(View view) {
        return (InputMethodManager) C14715a.m76427h(view.getContext(), InputMethodManager.class);
    }

    /* JADX INFO: renamed from: f */
    public static float m60787f(View view) {
        float fM4032v = LlmConfig.TEMPERATURE_MIN;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fM4032v += C0762c1.m4032v((View) parent);
        }
        return fM4032v;
    }

    /* JADX INFO: renamed from: g */
    public static void m60788g(View view, boolean z10) {
        C0759b3 c0759b3M3974L;
        if (z10 && (c0759b3M3974L = C0762c1.m3974L(view)) != null) {
            c0759b3M3974L.m3931a(C0758b2.l.m3923b());
            return;
        }
        InputMethodManager inputMethodManagerM60786e = m60786e(view);
        if (inputMethodManagerM60786e != null) {
            inputMethodManagerM60786e.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m60789h(View view) {
        return C0762c1.m3952A(view) == 1;
    }

    /* JADX INFO: renamed from: i */
    public static PorterDuff.Mode m60790i(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m60791j(View view) {
        if (C0762c1.m3982S(view)) {
            C0762c1.m4013l0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m60792k(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.v
            @Override // java.lang.Runnable
            public final void run() {
                C10412w.m60793l(view, z10);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static void m60793l(View view, boolean z10) {
        C0759b3 c0759b3M3974L;
        if (!z10 || (c0759b3M3974L = C0762c1.m3974L(view)) == null) {
            m60786e(view).showSoftInput(view, 1);
        } else {
            c0759b3M3974L.m3934d(C0758b2.l.m3923b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.w$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public int f63230a;

        /* JADX INFO: renamed from: b */
        public int f63231b;

        /* JADX INFO: renamed from: c */
        public int f63232c;

        /* JADX INFO: renamed from: d */
        public int f63233d;

        public d(d dVar) {
            this.f63230a = dVar.f63230a;
            this.f63231b = dVar.f63231b;
            this.f63232c = dVar.f63232c;
            this.f63233d = dVar.f63233d;
        }

        /* JADX INFO: renamed from: a */
        public void m60794a(View view) {
            C0762c1.m3957C0(view, this.f63230a, this.f63231b, this.f63232c, this.f63233d);
        }

        public d(int i10, int i11, int i12, int i13) {
            this.f63230a = i10;
            this.f63231b = i11;
            this.f63232c = i12;
            this.f63233d = i13;
        }
    }
}
