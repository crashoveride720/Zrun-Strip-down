package com.blankj.utilcode.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.C0762c1;
import com.blankj.utilcode.R$id;
import com.blankj.utilcode.R$layout;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import p382i1.C14452r;

/* JADX INFO: loaded from: classes3.dex */
public final class ToastUtils {

    /* JADX INFO: renamed from: l */
    public static final ToastUtils f39617l = m43334n();

    /* JADX INFO: renamed from: m */
    public static WeakReference<InterfaceC8185e> f39618m;

    /* JADX INFO: renamed from: a */
    public String f39619a;

    /* JADX INFO: renamed from: b */
    public int f39620b = -1;

    /* JADX INFO: renamed from: c */
    public int f39621c = -1;

    /* JADX INFO: renamed from: d */
    public int f39622d = -1;

    /* JADX INFO: renamed from: e */
    public int f39623e = -16777217;

    /* JADX INFO: renamed from: f */
    public int f39624f = -1;

    /* JADX INFO: renamed from: g */
    public int f39625g = -16777217;

    /* JADX INFO: renamed from: h */
    public int f39626h = -1;

    /* JADX INFO: renamed from: i */
    public boolean f39627i = false;

    /* JADX INFO: renamed from: j */
    public Drawable[] f39628j = new Drawable[4];

    /* JADX INFO: renamed from: k */
    public boolean f39629k = false;

    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {

        /* JADX INFO: renamed from: a */
        public static final int f39630a = C8198j.m43514d(80.0f);

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.widget.RelativeLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C8198j.m43519i() - f39630a, Integer.MIN_VALUE), i11);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$a */
    public class RunnableC8181a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (ToastUtils.f39618m != null) {
                InterfaceC8185e interfaceC8185e = (InterfaceC8185e) ToastUtils.f39618m.get();
                if (interfaceC8185e != null) {
                    interfaceC8185e.cancel();
                }
                WeakReference unused = ToastUtils.f39618m = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$b */
    public class RunnableC8182b implements Runnable {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f39632b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CharSequence f39633c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f39634d;

        public RunnableC8182b(View view, CharSequence charSequence, int i10) {
            this.f39632b = view;
            this.f39633c = charSequence;
            this.f39634d = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.m43332l();
            InterfaceC8185e interfaceC8185eM43335o = ToastUtils.m43335o(ToastUtils.this);
            WeakReference unused = ToastUtils.f39618m = new WeakReference(interfaceC8185eM43335o);
            View view = this.f39632b;
            if (view != null) {
                interfaceC8185eM43335o.mo43340a(view);
            } else {
                interfaceC8185eM43335o.mo43341b(this.f39633c);
            }
            interfaceC8185eM43335o.show(this.f39634d);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$c */
    public static abstract class AbstractC8183c implements InterfaceC8185e {

        /* JADX INFO: renamed from: a */
        public Toast f39635a = new Toast(C8196h.m43469a());

        /* JADX INFO: renamed from: b */
        public ToastUtils f39636b;

        /* JADX INFO: renamed from: c */
        public View f39637c;

        public AbstractC8183c(ToastUtils toastUtils) {
            this.f39636b = toastUtils;
            if (toastUtils.f39620b == -1 && this.f39636b.f39621c == -1 && this.f39636b.f39622d == -1) {
                return;
            }
            this.f39635a.setGravity(this.f39636b.f39620b, this.f39636b.f39621c, this.f39636b.f39622d);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        /* JADX INFO: renamed from: a */
        public void mo43340a(View view) {
            this.f39637c = view;
            this.f39635a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        /* JADX INFO: renamed from: b */
        public void mo43341b(CharSequence charSequence) {
            View viewM43339s = this.f39636b.m43339s(charSequence);
            if (viewM43339s != null) {
                mo43340a(viewM43339s);
                m43343d();
                return;
            }
            View view = this.f39635a.getView();
            this.f39637c = view;
            if (view == null || view.findViewById(R.id.message) == null) {
                mo43340a(C8198j.m43502A(R$layout.utils_toast_view));
            }
            TextView textView = (TextView) this.f39637c.findViewById(R.id.message);
            textView.setText(charSequence);
            if (this.f39636b.f39625g != -16777217) {
                textView.setTextColor(this.f39636b.f39625g);
            }
            if (this.f39636b.f39626h != -1) {
                textView.setTextSize(this.f39636b.f39626h);
            }
            m43344e(textView);
            m43343d();
        }

        /* JADX INFO: renamed from: c */
        public View m43342c(int i10) {
            Bitmap bitmapM43509H = C8198j.m43509H(this.f39637c);
            ImageView imageView = new ImageView(C8196h.m43469a());
            imageView.setTag("TAG_TOAST" + i10);
            imageView.setImageBitmap(bitmapM43509H);
            return imageView;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        public void cancel() {
            Toast toast = this.f39635a;
            if (toast != null) {
                toast.cancel();
            }
            this.f39635a = null;
            this.f39637c = null;
        }

        /* JADX INFO: renamed from: d */
        public final void m43343d() {
            if (C8198j.m43534x()) {
                mo43340a(m43342c(-1));
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m43344e(TextView textView) {
            if (this.f39636b.f39624f != -1) {
                this.f39637c.setBackgroundResource(this.f39636b.f39624f);
                textView.setBackgroundColor(0);
                return;
            }
            if (this.f39636b.f39623e != -16777217) {
                Drawable background = this.f39637c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background != null && background2 != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.f39636b.f39623e, PorterDuff.Mode.SRC_IN));
                    textView.setBackgroundColor(0);
                } else if (background != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.f39636b.f39623e, PorterDuff.Mode.SRC_IN));
                } else if (background2 != null) {
                    background2.mutate().setColorFilter(new PorterDuffColorFilter(this.f39636b.f39623e, PorterDuff.Mode.SRC_IN));
                } else {
                    this.f39637c.setBackgroundColor(this.f39636b.f39623e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$d */
    public static final class C8184d extends AbstractC8183c {

        /* JADX INFO: renamed from: f */
        public static int f39638f;

        /* JADX INFO: renamed from: d */
        public C8196h.a f39639d;

        /* JADX INFO: renamed from: e */
        public InterfaceC8185e f39640e;

        /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$d$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C8184d.this.cancel();
            }
        }

        /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$d$b */
        public class b extends C8196h.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f39642a;

            public b(int i10) {
                this.f39642a = i10;
            }

            @Override // com.blankj.utilcode.util.C8196h.a
            /* JADX INFO: renamed from: a */
            public void mo43353a(Activity activity) {
                if (C8184d.this.m43347h()) {
                    C8184d.this.m43350k(activity, this.f39642a, false);
                }
            }
        }

        public C8184d(ToastUtils toastUtils) {
            super(toastUtils);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC8183c, com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        public void cancel() {
            Window window;
            if (m43347h()) {
                m43352m();
                for (Activity activity : C8198j.m43518h()) {
                    if (C8198j.m43530t(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb2 = new StringBuilder("TAG_TOAST");
                        sb2.append(f39638f - 1);
                        View viewFindViewWithTag = viewGroup.findViewWithTag(sb2.toString());
                        if (viewFindViewWithTag != null) {
                            try {
                                viewGroup.removeView(viewFindViewWithTag);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            InterfaceC8185e interfaceC8185e = this.f39640e;
            if (interfaceC8185e != null) {
                interfaceC8185e.cancel();
                this.f39640e = null;
            }
            super.cancel();
        }

        /* JADX INFO: renamed from: h */
        public final boolean m43347h() {
            return this.f39639d != null;
        }

        /* JADX INFO: renamed from: i */
        public final void m43348i() {
            b bVar = new b(f39638f);
            this.f39639d = bVar;
            C8198j.m43511a(bVar);
        }

        /* JADX INFO: renamed from: j */
        public final InterfaceC8185e m43349j(int i10) {
            C8186f c8186f = new C8186f(this.f39636b);
            c8186f.f39635a = this.f39635a;
            c8186f.show(i10);
            return c8186f;
        }

        /* JADX INFO: renamed from: k */
        public final void m43350k(Activity activity, int i10, boolean z10) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.f39635a.getGravity();
                layoutParams.bottomMargin = this.f39635a.getYOffset() + C8198j.m43525o();
                layoutParams.topMargin = this.f39635a.getYOffset() + C8198j.m43528r();
                layoutParams.leftMargin = this.f39635a.getXOffset();
                View viewM43342c = m43342c(i10);
                if (z10) {
                    viewM43342c.setAlpha(LlmConfig.TEMPERATURE_MIN);
                    viewM43342c.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(viewM43342c, layoutParams);
            }
        }

        /* JADX INFO: renamed from: l */
        public final InterfaceC8185e m43351l(Activity activity, int i10) {
            C8187g c8187g = new C8187g(this.f39636b, activity.getWindowManager(), 99);
            c8187g.f39637c = m43342c(-1);
            c8187g.f39635a = this.f39635a;
            c8187g.show(i10);
            return c8187g;
        }

        /* JADX INFO: renamed from: m */
        public final void m43352m() {
            C8198j.m43505D(this.f39639d);
            this.f39639d = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        public void show(int i10) {
            if (this.f39635a == null) {
                return;
            }
            if (!C8198j.m43531u()) {
                this.f39640e = m43349j(i10);
                return;
            }
            boolean z10 = false;
            for (Activity activity : C8198j.m43518h()) {
                if (C8198j.m43530t(activity)) {
                    if (z10) {
                        m43350k(activity, f39638f, true);
                    } else {
                        this.f39640e = m43351l(activity, i10);
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                this.f39640e = m43349j(i10);
                return;
            }
            m43348i();
            C8198j.m43507F(new a(), i10 == 0 ? 2000L : 3500L);
            f39638f++;
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$e */
    public interface InterfaceC8185e {
        /* JADX INFO: renamed from: a */
        void mo43340a(View view);

        /* JADX INFO: renamed from: b */
        void mo43341b(CharSequence charSequence);

        void cancel();

        void show(int i10);
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$f */
    public static final class C8186f extends AbstractC8183c {
        public C8186f(ToastUtils toastUtils) {
            super(toastUtils);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        public void show(int i10) {
            Toast toast = this.f39635a;
            if (toast == null) {
                return;
            }
            toast.setDuration(i10);
            this.f39635a.show();
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m43332l() {
        C8198j.m43506E(new RunnableC8181a());
    }

    /* JADX INFO: renamed from: m */
    public static CharSequence m43333m(CharSequence charSequence) {
        if (charSequence == null) {
            return "toast null";
        }
        return charSequence.length() == 0 ? "toast nothing" : charSequence;
    }

    /* JADX INFO: renamed from: n */
    public static ToastUtils m43334n() {
        return new ToastUtils();
    }

    /* JADX INFO: renamed from: o */
    public static InterfaceC8185e m43335o(ToastUtils toastUtils) {
        if (toastUtils.f39629k || !C14452r.m75546b(C8196h.m43469a()).m75547a() || C8198j.m43533w()) {
            return C8198j.m43533w() ? new C8187g(toastUtils, 2038) : new C8184d(toastUtils);
        }
        return new C8186f(toastUtils);
    }

    /* JADX INFO: renamed from: p */
    public static void m43336p(View view, CharSequence charSequence, int i10, ToastUtils toastUtils) {
        C8198j.m43506E(toastUtils.new RunnableC8182b(view, charSequence, i10));
    }

    /* JADX INFO: renamed from: q */
    public static void m43337q(CharSequence charSequence, int i10, ToastUtils toastUtils) {
        m43336p(null, m43333m(charSequence), i10, toastUtils);
    }

    /* JADX INFO: renamed from: r */
    public static void m43338r(String str, Object... objArr) {
        m43337q(C8198j.m43516f(str, objArr), 0, f39617l);
    }

    /* JADX INFO: renamed from: s */
    public final View m43339s(CharSequence charSequence) {
        if (!"dark".equals(this.f39619a) && !"light".equals(this.f39619a)) {
            Drawable[] drawableArr = this.f39628j;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View viewM43502A = C8198j.m43502A(R$layout.utils_toast_view);
        TextView textView = (TextView) viewM43502A.findViewById(R.id.message);
        if ("dark".equals(this.f39619a)) {
            ((GradientDrawable) viewM43502A.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.f39628j[0] != null) {
            View viewFindViewById = viewM43502A.findViewById(R$id.utvLeftIconView);
            C0762c1.m4027s0(viewFindViewById, this.f39628j[0]);
            viewFindViewById.setVisibility(0);
        }
        if (this.f39628j[1] != null) {
            View viewFindViewById2 = viewM43502A.findViewById(R$id.utvTopIconView);
            C0762c1.m4027s0(viewFindViewById2, this.f39628j[1]);
            viewFindViewById2.setVisibility(0);
        }
        if (this.f39628j[2] != null) {
            View viewFindViewById3 = viewM43502A.findViewById(R$id.utvRightIconView);
            C0762c1.m4027s0(viewFindViewById3, this.f39628j[2]);
            viewFindViewById3.setVisibility(0);
        }
        if (this.f39628j[3] != null) {
            View viewFindViewById4 = viewM43502A.findViewById(R$id.utvBottomIconView);
            C0762c1.m4027s0(viewFindViewById4, this.f39628j[3]);
            viewFindViewById4.setVisibility(0);
        }
        return viewM43502A;
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$g */
    public static final class C8187g extends AbstractC8183c {

        /* JADX INFO: renamed from: d */
        public WindowManager f39644d;

        /* JADX INFO: renamed from: e */
        public WindowManager.LayoutParams f39645e;

        /* JADX INFO: renamed from: com.blankj.utilcode.util.ToastUtils$g$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C8187g.this.cancel();
            }
        }

        public C8187g(ToastUtils toastUtils, int i10) {
            super(toastUtils);
            this.f39645e = new WindowManager.LayoutParams();
            this.f39644d = (WindowManager) C8196h.m43469a().getSystemService("window");
            this.f39645e.type = i10;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.AbstractC8183c, com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        public void cancel() {
            try {
                WindowManager windowManager = this.f39644d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.f39637c);
                    this.f39644d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.InterfaceC8185e
        public void show(int i10) {
            if (this.f39635a == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = this.f39645e;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation.Toast;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.f39645e;
            layoutParams2.flags = 152;
            layoutParams2.packageName = C8196h.m43469a().getPackageName();
            this.f39645e.gravity = this.f39635a.getGravity();
            WindowManager.LayoutParams layoutParams3 = this.f39645e;
            int i11 = layoutParams3.gravity;
            if ((i11 & 7) == 7) {
                layoutParams3.horizontalWeight = 1.0f;
            }
            if ((i11 & 112) == 112) {
                layoutParams3.verticalWeight = 1.0f;
            }
            layoutParams3.x = this.f39635a.getXOffset();
            this.f39645e.y = this.f39635a.getYOffset();
            this.f39645e.horizontalMargin = this.f39635a.getHorizontalMargin();
            this.f39645e.verticalMargin = this.f39635a.getVerticalMargin();
            try {
                WindowManager windowManager = this.f39644d;
                if (windowManager != null) {
                    windowManager.addView(this.f39637c, this.f39645e);
                }
            } catch (Exception unused) {
            }
            C8198j.m43507F(new a(), i10 == 0 ? 2000L : 3500L);
        }

        public C8187g(ToastUtils toastUtils, WindowManager windowManager, int i10) {
            super(toastUtils);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f39645e = layoutParams;
            this.f39644d = windowManager;
            layoutParams.type = i10;
        }
    }
}
