package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import com.zijun.voicelib.llm.LlmConfig;
import p646u1.C18939t;
import p646u1.InterfaceC18942w;
import p744y1.C20379c;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0734c<V> {

    /* JADX INFO: renamed from: a */
    public C20379c f62360a;

    /* JADX INFO: renamed from: b */
    public InterfaceC10286c f62361b;

    /* JADX INFO: renamed from: c */
    public boolean f62362c;

    /* JADX INFO: renamed from: d */
    public boolean f62363d;

    /* JADX INFO: renamed from: f */
    public boolean f62365f;

    /* JADX INFO: renamed from: e */
    public float f62364e = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: g */
    public int f62366g = 2;

    /* JADX INFO: renamed from: h */
    public float f62367h = 0.5f;

    /* JADX INFO: renamed from: i */
    public float f62368i = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: j */
    public float f62369j = 0.5f;

    /* JADX INFO: renamed from: k */
    public final C20379c.c f62370k = new C10284a();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    public class C10284a extends C20379c.c {

        /* JADX INFO: renamed from: a */
        public int f62371a;

        /* JADX INFO: renamed from: b */
        public int f62372b = -1;

        public C10284a() {
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: a */
        public int mo4632a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = C0762c1.m3952A(view) == 1;
            int i12 = SwipeDismissBehavior.this.f62366g;
            if (i12 == 0) {
                width = this.f62371a;
                if (z10) {
                    width -= view.getWidth();
                    width2 = this.f62371a;
                } else {
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 == 1) {
                width = this.f62371a;
                if (z10) {
                    width3 = view.getWidth();
                    width2 = width3 + width;
                } else {
                    width -= view.getWidth();
                    width2 = this.f62371a;
                }
            } else {
                width = this.f62371a - view.getWidth();
                width2 = view.getWidth() + this.f62371a;
            }
            return SwipeDismissBehavior.m59720L(width, i10, width2);
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: b */
        public int mo4633b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: d */
        public int mo4634d(View view) {
            return view.getWidth();
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: i */
        public void mo4638i(View view, int i10) {
            this.f62372b = i10;
            this.f62371a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f62363d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f62363d = false;
            }
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: j */
        public void mo4639j(int i10) {
            InterfaceC10286c interfaceC10286c = SwipeDismissBehavior.this.f62361b;
            if (interfaceC10286c != null) {
                interfaceC10286c.mo59731b(i10);
            }
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: k */
        public void mo4640k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f62368i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f62369j;
            float fAbs = Math.abs(i10 - this.f62371a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(LlmConfig.TEMPERATURE_MIN);
            } else {
                view.setAlpha(SwipeDismissBehavior.m59719K(LlmConfig.TEMPERATURE_MIN, 1.0f - SwipeDismissBehavior.m59721N(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: l */
        public void mo4641l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            InterfaceC10286c interfaceC10286c;
            this.f62372b = -1;
            int width = view.getWidth();
            if (m59729n(view, f10)) {
                if (f10 >= LlmConfig.TEMPERATURE_MIN) {
                    int left = view.getLeft();
                    int i11 = this.f62371a;
                    if (left < i11) {
                        i10 = this.f62371a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f62371a - width;
                }
                z10 = true;
            } else {
                i10 = this.f62371a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f62360a.m96127O(i10, view.getTop())) {
                C0762c1.m4003g0(view, new RunnableC10287d(view, z10));
            } else {
                if (!z10 || (interfaceC10286c = SwipeDismissBehavior.this.f62361b) == null) {
                    return;
                }
                interfaceC10286c.mo59730a(view);
            }
        }

        @Override // p744y1.C20379c.c
        /* JADX INFO: renamed from: m */
        public boolean mo4642m(View view, int i10) {
            int i11 = this.f62372b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.mo59722J(view);
        }

        /* JADX INFO: renamed from: n */
        public final boolean m59729n(View view, float f10) {
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return Math.abs(view.getLeft() - this.f62371a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f62367h);
            }
            boolean z10 = C0762c1.m3952A(view) == 1;
            int i10 = SwipeDismissBehavior.this.f62366g;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < LlmConfig.TEMPERATURE_MIN;
                }
                return f10 > LlmConfig.TEMPERATURE_MIN;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > LlmConfig.TEMPERATURE_MIN;
                }
                if (f10 < LlmConfig.TEMPERATURE_MIN) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    public class C10285b implements InterfaceC18942w {
        public C10285b() {
        }

        @Override // p646u1.InterfaceC18942w
        /* JADX INFO: renamed from: a */
        public boolean mo4625a(View view, InterfaceC18942w.a aVar) {
            if (!SwipeDismissBehavior.this.mo59722J(view)) {
                return false;
            }
            boolean z10 = C0762c1.m3952A(view) == 1;
            int i10 = SwipeDismissBehavior.this.f62366g;
            C0762c1.m3988Y(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(LlmConfig.TEMPERATURE_MIN);
            InterfaceC10286c interfaceC10286c = SwipeDismissBehavior.this.f62361b;
            if (interfaceC10286c != null) {
                interfaceC10286c.mo59730a(view);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    public interface InterfaceC10286c {
        /* JADX INFO: renamed from: a */
        void mo59730a(View view);

        /* JADX INFO: renamed from: b */
        void mo59731b(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    public class RunnableC10287d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final View f62375a;

        /* JADX INFO: renamed from: b */
        public final boolean f62376b;

        public RunnableC10287d(View view, boolean z10) {
            this.f62375a = view;
            this.f62376b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC10286c interfaceC10286c;
            C20379c c20379c = SwipeDismissBehavior.this.f62360a;
            if (c20379c != null && c20379c.m96143m(true)) {
                C0762c1.m4003g0(this.f62375a, this);
            } else {
                if (!this.f62376b || (interfaceC10286c = SwipeDismissBehavior.this.f62361b) == null) {
                    return;
                }
                interfaceC10286c.mo59730a(this.f62375a);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static float m59719K(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    /* JADX INFO: renamed from: L */
    public static int m59720L(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    /* JADX INFO: renamed from: N */
    public static float m59721N(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: H */
    public boolean mo3710H(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (this.f62360a == null) {
            return false;
        }
        if (this.f62363d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f62360a.m96118F(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: J */
    public boolean mo59722J(View view) {
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final void m59723M(ViewGroup viewGroup) {
        if (this.f62360a == null) {
            this.f62360a = this.f62365f ? C20379c.m96111n(viewGroup, this.f62364e, this.f62370k) : C20379c.m96112o(viewGroup, this.f62370k);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m59724O(float f10) {
        this.f62369j = m59719K(LlmConfig.TEMPERATURE_MIN, f10, 1.0f);
    }

    /* JADX INFO: renamed from: P */
    public void m59725P(InterfaceC10286c interfaceC10286c) {
        this.f62361b = interfaceC10286c;
    }

    /* JADX INFO: renamed from: Q */
    public void m59726Q(float f10) {
        this.f62368i = m59719K(LlmConfig.TEMPERATURE_MIN, f10, 1.0f);
    }

    /* JADX INFO: renamed from: R */
    public void m59727R(int i10) {
        this.f62366g = i10;
    }

    /* JADX INFO: renamed from: S */
    public final void m59728S(View view) {
        C0762c1.m4007i0(view, 1048576);
        if (mo59722J(view)) {
            C0762c1.m4011k0(view, C18939t.a.f96193y, null, new C10285b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: o */
    public boolean mo3721o(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean zM3694u = this.f62362c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM3694u = coordinatorLayout.m3694u(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f62362c = zM3694u;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f62362c = false;
        }
        if (zM3694u) {
            m59723M(coordinatorLayout);
            if (!this.f62363d && this.f62360a.m96128P(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: p */
    public boolean mo3722p(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        boolean zMo3722p = super.mo3722p(coordinatorLayout, v10, i10);
        if (C0762c1.m4038y(v10) == 0) {
            C0762c1.m4037x0(v10, 1);
            m59728S(v10);
        }
        return zMo3722p;
    }
}
