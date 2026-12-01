package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.core.view.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0823r0 {

    /* JADX INFO: renamed from: a */
    public final c f3843a;

    /* JADX INFO: renamed from: androidx.core.view.r0$a */
    public static class a extends c {

        /* JADX INFO: renamed from: a */
        public final View f3844a;

        public a(View view) {
            this.f3844a = view;
        }

        @Override // androidx.core.view.C0823r0.c
        /* JADX INFO: renamed from: a */
        public void mo4290a() {
            View view = this.f3844a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f3844a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.C0823r0.c
        /* JADX INFO: renamed from: b */
        public void mo4291b() {
            final View viewFindViewById = this.f3844a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f3844a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.q0
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.r0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public void mo4290a() {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public void mo4291b() {
            throw null;
        }
    }

    public C0823r0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3843a = new b(view);
        } else {
            this.f3843a = new a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4287a() {
        this.f3843a.mo4290a();
    }

    /* JADX INFO: renamed from: b */
    public void m4288b() {
        this.f3843a.mo4291b();
    }

    /* JADX INFO: renamed from: androidx.core.view.r0$b */
    public static class b extends a {

        /* JADX INFO: renamed from: b */
        public View f3845b;

        /* JADX INFO: renamed from: c */
        public WindowInsetsController f3846c;

        public b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f3846c = windowInsetsController;
        }

        @Override // androidx.core.view.C0823r0.a, androidx.core.view.C0823r0.c
        /* JADX INFO: renamed from: a */
        public void mo4290a() {
            View view;
            WindowInsetsController windowInsetsController = this.f3846c;
            if (windowInsetsController == null) {
                View view2 = this.f3845b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo4290a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.y0
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f3845b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f3845b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.C0823r0.a, androidx.core.view.C0823r0.c
        /* JADX INFO: renamed from: b */
        public void mo4291b() {
            View view = this.f3845b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f3846c;
            if (windowInsetsController == null) {
                View view2 = this.f3845b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo4291b();
        }

        public b(View view) {
            super(view);
            this.f3845b = view;
        }
    }

    @Deprecated
    public C0823r0(WindowInsetsController windowInsetsController) {
        this.f3843a = new b(windowInsetsController);
    }
}
