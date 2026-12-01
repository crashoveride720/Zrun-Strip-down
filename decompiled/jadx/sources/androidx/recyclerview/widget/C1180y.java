package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import java.util.Map;
import java.util.WeakHashMap;
import p646u1.C18939t;
import p646u1.C18940u;

/* JADX INFO: renamed from: androidx.recyclerview.widget.y */
/* JADX INFO: loaded from: classes.dex */
public class C1180y extends C0750a {

    /* JADX INFO: renamed from: d */
    public final RecyclerView f5479d;

    /* JADX INFO: renamed from: e */
    public final a f5480e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.y$a */
    public static class a extends C0750a {

        /* JADX INFO: renamed from: d */
        public final C1180y f5481d;

        /* JADX INFO: renamed from: e */
        public Map<View, C0750a> f5482e = new WeakHashMap();

        public a(C1180y c1180y) {
            this.f5481d = c1180y;
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: a */
        public boolean mo3804a(View view, AccessibilityEvent accessibilityEvent) {
            C0750a c0750a = this.f5482e.get(view);
            return c0750a != null ? c0750a.mo3804a(view, accessibilityEvent) : super.mo3804a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: b */
        public C18940u mo3805b(View view) {
            C0750a c0750a = this.f5482e.get(view);
            return c0750a != null ? c0750a.mo3805b(view) : super.mo3805b(view);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: f */
        public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
            C0750a c0750a = this.f5482e.get(view);
            if (c0750a != null) {
                c0750a.mo3808f(view, accessibilityEvent);
            } else {
                super.mo3808f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            if (this.f5481d.m6395o() || this.f5481d.f5479d.getLayoutManager() == null) {
                super.mo3809g(view, c18939t);
                return;
            }
            this.f5481d.f5479d.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, c18939t);
            C0750a c0750a = this.f5482e.get(view);
            if (c0750a != null) {
                c0750a.mo3809g(view, c18939t);
            } else {
                super.mo3809g(view, c18939t);
            }
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: h */
        public void mo3810h(View view, AccessibilityEvent accessibilityEvent) {
            C0750a c0750a = this.f5482e.get(view);
            if (c0750a != null) {
                c0750a.mo3810h(view, accessibilityEvent);
            } else {
                super.mo3810h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: i */
        public boolean mo3811i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C0750a c0750a = this.f5482e.get(viewGroup);
            return c0750a != null ? c0750a.mo3811i(viewGroup, view, accessibilityEvent) : super.mo3811i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: j */
        public boolean mo3812j(View view, int i10, Bundle bundle) {
            if (this.f5481d.m6395o() || this.f5481d.f5479d.getLayoutManager() == null) {
                return super.mo3812j(view, i10, bundle);
            }
            C0750a c0750a = this.f5482e.get(view);
            if (c0750a != null) {
                if (c0750a.mo3812j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.mo3812j(view, i10, bundle)) {
                return true;
            }
            return this.f5481d.f5479d.getLayoutManager().performAccessibilityActionForItem(view, i10, bundle);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: l */
        public void mo3814l(View view, int i10) {
            C0750a c0750a = this.f5482e.get(view);
            if (c0750a != null) {
                c0750a.mo3814l(view, i10);
            } else {
                super.mo3814l(view, i10);
            }
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: m */
        public void mo3815m(View view, AccessibilityEvent accessibilityEvent) {
            C0750a c0750a = this.f5482e.get(view);
            if (c0750a != null) {
                c0750a.mo3815m(view, accessibilityEvent);
            } else {
                super.mo3815m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: renamed from: n */
        public C0750a m6396n(View view) {
            return this.f5482e.remove(view);
        }

        /* JADX INFO: renamed from: o */
        public void m6397o(View view) {
            C0750a c0750aM4014m = C0762c1.m4014m(view);
            if (c0750aM4014m == null || c0750aM4014m == this) {
                return;
            }
            this.f5482e.put(view, c0750aM4014m);
        }
    }

    public C1180y(RecyclerView recyclerView) {
        this.f5479d = recyclerView;
        C0750a c0750aM6394n = m6394n();
        if (c0750aM6394n == null || !(c0750aM6394n instanceof a)) {
            this.f5480e = new a(this);
        } else {
            this.f5480e = (a) c0750aM6394n;
        }
    }

    @Override // androidx.core.view.C0750a
    /* JADX INFO: renamed from: f */
    public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo3808f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m6395o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C0750a
    /* JADX INFO: renamed from: g */
    public void mo3809g(View view, C18939t c18939t) {
        super.mo3809g(view, c18939t);
        if (m6395o() || this.f5479d.getLayoutManager() == null) {
            return;
        }
        this.f5479d.getLayoutManager().onInitializeAccessibilityNodeInfo(c18939t);
    }

    @Override // androidx.core.view.C0750a
    /* JADX INFO: renamed from: j */
    public boolean mo3812j(View view, int i10, Bundle bundle) {
        if (super.mo3812j(view, i10, bundle)) {
            return true;
        }
        if (m6395o() || this.f5479d.getLayoutManager() == null) {
            return false;
        }
        return this.f5479d.getLayoutManager().performAccessibilityAction(i10, bundle);
    }

    /* JADX INFO: renamed from: n */
    public C0750a m6394n() {
        return this.f5480e;
    }

    /* JADX INFO: renamed from: o */
    public boolean m6395o() {
        return this.f5479d.hasPendingAdapterUpdates();
    }
}
