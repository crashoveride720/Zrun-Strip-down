package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0762c1;
import androidx.recyclerview.widget.C1176u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.R$styleable;
import com.umeng.analytics.pro.C11759a0;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p646u1.C18939t;
import p646u1.InterfaceC18942w;
import p674v5.InterfaceC19209c;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: u */
    public static boolean f5909u = true;

    /* JADX INFO: renamed from: a */
    public final Rect f5910a;

    /* JADX INFO: renamed from: b */
    public final Rect f5911b;

    /* JADX INFO: renamed from: c */
    public C1276b f5912c;

    /* JADX INFO: renamed from: d */
    public int f5913d;

    /* JADX INFO: renamed from: e */
    public boolean f5914e;

    /* JADX INFO: renamed from: f */
    public RecyclerView.AbstractC1128j f5915f;

    /* JADX INFO: renamed from: g */
    public LinearLayoutManager f5916g;

    /* JADX INFO: renamed from: h */
    public int f5917h;

    /* JADX INFO: renamed from: i */
    public Parcelable f5918i;

    /* JADX INFO: renamed from: j */
    public RecyclerView f5919j;

    /* JADX INFO: renamed from: k */
    public C1176u f5920k;

    /* JADX INFO: renamed from: l */
    public C1279e f5921l;

    /* JADX INFO: renamed from: m */
    public C1276b f5922m;

    /* JADX INFO: renamed from: n */
    public C1277c f5923n;

    /* JADX INFO: renamed from: o */
    public C1278d f5924o;

    /* JADX INFO: renamed from: p */
    public RecyclerView.AbstractC1131m f5925p;

    /* JADX INFO: renamed from: q */
    public boolean f5926q;

    /* JADX INFO: renamed from: r */
    public boolean f5927r;

    /* JADX INFO: renamed from: s */
    public int f5928s;

    /* JADX INFO: renamed from: t */
    public AbstractC1265e f5929t;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$a */
    public class C1261a extends AbstractC1267g {
        public C1261a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1267g, androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f5914e = true;
            viewPager2.f5921l.m6786j();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$b */
    public class C1262b extends AbstractC1269i {
        public C1262b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
        /* JADX INFO: renamed from: a */
        public void mo6740a(int i10) {
            if (i10 == 0) {
                ViewPager2.this.m6735o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
        /* JADX INFO: renamed from: c */
        public void mo6741c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f5913d != i10) {
                viewPager2.f5913d = i10;
                viewPager2.f5929t.mo6758q();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$c */
    public class C1263c extends AbstractC1269i {
        public C1263c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
        /* JADX INFO: renamed from: c */
        public void mo6741c(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f5919j.requestFocus(2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$d */
    public class C1264d implements RecyclerView.InterfaceC1136r {
        public C1264d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1136r
        /* JADX INFO: renamed from: a */
        public void mo5952a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1136r
        /* JADX INFO: renamed from: b */
        public void mo5953b(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c1135q).width == -1 && ((ViewGroup.MarginLayoutParams) c1135q).height == -1) {
                return;
            }
            C18248r0.m88772a("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$f */
    public class C1266f extends AbstractC1265e {
        public C1266f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: b */
        public boolean mo6743b(int i10) {
            return (i10 == 8192 || i10 == 4096) && !ViewPager2.this.m6725e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: d */
        public boolean mo6745d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: j */
        public void mo6751j(C18939t c18939t) {
            if (ViewPager2.this.m6725e()) {
                return;
            }
            c18939t.m91972Z(C18939t.a.f96186r);
            c18939t.m91972Z(C18939t.a.f96185q);
            c18939t.m92022z0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: k */
        public boolean mo6752k(int i10) {
            if (mo6743b(i10)) {
                return false;
            }
            C11759a0.m64510a();
            return false;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: n */
        public CharSequence mo6755n() {
            if (mo6745d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            C11759a0.m64510a();
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$h */
    public class C1268h extends LinearLayoutManager {
        public C1268h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.C1116a0 c1116a0, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(c1116a0, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
        public void onInitializeAccessibilityNodeInfo(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, C18939t c18939t) {
            super.onInitializeAccessibilityNodeInfo(c1141w, c1116a0, c18939t);
            ViewPager2.this.f5929t.mo6751j(c18939t);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
        public boolean performAccessibilityAction(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10, Bundle bundle) {
            return ViewPager2.this.f5929t.mo6743b(i10) ? ViewPager2.this.f5929t.mo6752k(i10) : super.performAccessibilityAction(c1141w, c1116a0, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$i */
    public static abstract class AbstractC1269i {
        /* JADX INFO: renamed from: a */
        public void mo6740a(int i10) {
        }

        /* JADX INFO: renamed from: b */
        public void mo6761b(int i10, float f10, int i11) {
        }

        /* JADX INFO: renamed from: c */
        public void mo6741c(int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j */
    public class C1270j extends AbstractC1265e {

        /* JADX INFO: renamed from: b */
        public final InterfaceC18942w f5940b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18942w f5941c;

        /* JADX INFO: renamed from: d */
        public RecyclerView.AbstractC1128j f5942d;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        public class a implements InterfaceC18942w {
            public a() {
            }

            @Override // p646u1.InterfaceC18942w
            /* JADX INFO: renamed from: a */
            public boolean mo4625a(View view, InterfaceC18942w.a aVar) {
                C1270j.this.m6764v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        public class b implements InterfaceC18942w {
            public b() {
            }

            @Override // p646u1.InterfaceC18942w
            /* JADX INFO: renamed from: a */
            public boolean mo4625a(View view, InterfaceC18942w.a aVar) {
                C1270j.this.m6764v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        public class c extends AbstractC1267g {
            public c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1267g, androidx.recyclerview.widget.RecyclerView.AbstractC1128j
            public void onChanged() {
                C1270j.this.m6765w();
            }
        }

        public C1270j() {
            super(ViewPager2.this, null);
            this.f5940b = new a();
            this.f5941c = new b();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: a */
        public boolean mo6742a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: c */
        public boolean mo6744c(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: e */
        public void mo6746e(RecyclerView.AbstractC1126h<?> abstractC1126h) {
            m6765w();
            if (abstractC1126h != null) {
                abstractC1126h.registerAdapterDataObserver(this.f5942d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: f */
        public void mo6747f(RecyclerView.AbstractC1126h<?> abstractC1126h) {
            if (abstractC1126h != null) {
                abstractC1126h.unregisterAdapterDataObserver(this.f5942d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: g */
        public String mo6748g() {
            if (mo6742a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            C11759a0.m64510a();
            return null;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: h */
        public void mo6749h(C1276b c1276b, RecyclerView recyclerView) {
            C0762c1.m4037x0(recyclerView, 2);
            this.f5942d = new c();
            if (C0762c1.m4038y(ViewPager2.this) == 0) {
                C0762c1.m4037x0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: i */
        public void mo6750i(AccessibilityNodeInfo accessibilityNodeInfo) {
            m6762t(accessibilityNodeInfo);
            m6763u(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: l */
        public boolean mo6753l(int i10, Bundle bundle) {
            if (!mo6744c(i10, bundle)) {
                C11759a0.m64510a();
                return false;
            }
            ViewPager2 viewPager2 = ViewPager2.this;
            m6764v(i10 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: m */
        public void mo6754m() {
            m6765w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: o */
        public void mo6756o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo6748g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: p */
        public void mo6757p() {
            m6765w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: q */
        public void mo6758q() {
            m6765w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: r */
        public void mo6759r() {
            m6765w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1265e
        /* JADX INFO: renamed from: s */
        public void mo6760s() {
            m6765w();
        }

        /* JADX INFO: renamed from: t */
        public final void m6762t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.getAdapter() != null) {
                int orientation = ViewPager2.this.getOrientation();
                ViewPager2 viewPager2 = ViewPager2.this;
                if (orientation == 1) {
                    itemCount = viewPager2.getAdapter().getItemCount();
                    itemCount2 = 0;
                } else {
                    itemCount2 = viewPager2.getAdapter().getItemCount();
                    itemCount = 0;
                }
            } else {
                itemCount = 0;
                itemCount2 = 0;
            }
            C18939t.m91935J0(accessibilityNodeInfo).m91989i0(C18939t.e.m92036b(itemCount, itemCount2, false, 0));
        }

        /* JADX INFO: renamed from: u */
        public final void m6763u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.AbstractC1126h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.m6725e()) {
                return;
            }
            if (ViewPager2.this.f5913d > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f5913d < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        /* JADX INFO: renamed from: v */
        public void m6764v(int i10) {
            if (ViewPager2.this.m6725e()) {
                ViewPager2.this.m6731k(i10, true);
            }
        }

        /* JADX INFO: renamed from: w */
        public void m6765w() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i10 = R.id.accessibilityActionPageLeft;
            C0762c1.m4007i0(viewPager2, R.id.accessibilityActionPageLeft);
            C0762c1.m4007i0(viewPager2, R.id.accessibilityActionPageRight);
            C0762c1.m4007i0(viewPager2, R.id.accessibilityActionPageUp);
            C0762c1.m4007i0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.m6725e()) {
                return;
            }
            int orientation = ViewPager2.this.getOrientation();
            ViewPager2 viewPager3 = ViewPager2.this;
            if (orientation != 0) {
                if (viewPager3.f5913d < itemCount - 1) {
                    C0762c1.m4011k0(viewPager2, new C18939t.a(R.id.accessibilityActionPageDown, null), null, this.f5940b);
                }
                if (ViewPager2.this.f5913d > 0) {
                    C0762c1.m4011k0(viewPager2, new C18939t.a(R.id.accessibilityActionPageUp, null), null, this.f5941c);
                    return;
                }
                return;
            }
            boolean zM6724d = viewPager3.m6724d();
            int i11 = zM6724d ? 16908360 : 16908361;
            if (zM6724d) {
                i10 = 16908361;
            }
            if (ViewPager2.this.f5913d < itemCount - 1) {
                C0762c1.m4011k0(viewPager2, new C18939t.a(i11, null), null, this.f5940b);
            }
            if (ViewPager2.this.f5913d > 0) {
                C0762c1.m4011k0(viewPager2, new C18939t.a(i10, null), null, this.f5941c);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$k */
    public interface InterfaceC1271k {
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$l */
    public class C1272l extends C1176u {
        public C1272l() {
        }

        @Override // androidx.recyclerview.widget.C1176u, androidx.recyclerview.widget.AbstractC1156c0
        /* JADX INFO: renamed from: f */
        public View mo6176f(RecyclerView.AbstractC1134p abstractC1134p) {
            if (ViewPager2.this.m6723c()) {
                return null;
            }
            return super.mo6176f(abstractC1134p);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$m */
    public class C1273m extends RecyclerView {
        public C1273m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f5929t.mo6745d() ? ViewPager2.this.f5929t.mo6755n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f5913d);
            accessibilityEvent.setToIndex(ViewPager2.this.f5913d);
            ViewPager2.this.f5929t.mo6756o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m6725e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m6725e() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$n */
    public static class RunnableC1274n implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f5949a;

        /* JADX INFO: renamed from: b */
        public final RecyclerView f5950b;

        public RunnableC1274n(int i10, RecyclerView recyclerView) {
            this.f5949a = i10;
            this.f5950b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5950b.smoothScrollToPosition(this.f5949a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f5910a = new Rect();
        this.f5911b = new Rect();
        this.f5912c = new C1276b(3);
        this.f5914e = false;
        this.f5915f = new C1261a();
        this.f5917h = -1;
        this.f5925p = null;
        this.f5926q = false;
        this.f5927r = true;
        this.f5928s = -1;
        m6722b(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final RecyclerView.InterfaceC1136r m6721a() {
        return new C1264d();
    }

    /* JADX INFO: renamed from: b */
    public final void m6722b(Context context, AttributeSet attributeSet) {
        this.f5929t = f5909u ? new C1270j() : new C1266f();
        C1273m c1273m = new C1273m(context);
        this.f5919j = c1273m;
        c1273m.setId(C0762c1.m4012l());
        this.f5919j.setDescendantFocusability(131072);
        C1268h c1268h = new C1268h(context);
        this.f5916g = c1268h;
        this.f5919j.setLayoutManager(c1268h);
        this.f5919j.setScrollingTouchSlop(1);
        m6732l(context, attributeSet);
        this.f5919j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f5919j.addOnChildAttachStateChangeListener(m6721a());
        C1279e c1279e = new C1279e(this);
        this.f5921l = c1279e;
        this.f5923n = new C1277c(this, c1279e, this.f5919j);
        C1272l c1272l = new C1272l();
        this.f5920k = c1272l;
        c1272l.m6172b(this.f5919j);
        this.f5919j.addOnScrollListener(this.f5921l);
        C1276b c1276b = new C1276b(3);
        this.f5922m = c1276b;
        this.f5921l.m6789m(c1276b);
        C1262b c1262b = new C1262b();
        C1263c c1263c = new C1263c();
        this.f5922m.m6771d(c1262b);
        this.f5922m.m6771d(c1263c);
        this.f5929t.mo6749h(this.f5922m, this.f5919j);
        this.f5922m.m6771d(this.f5912c);
        C1278d c1278d = new C1278d(this.f5916g);
        this.f5924o = c1278d;
        this.f5922m.m6771d(c1278d);
        RecyclerView recyclerView = this.f5919j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* JADX INFO: renamed from: c */
    public boolean m6723c() {
        return this.f5923n.m6774a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f5919j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f5919j.canScrollVertically(i10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m6724d() {
        return this.f5916g.getLayoutDirection() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i10 = ((SavedState) parcelable).f5930a;
            sparseArray.put(this.f5919j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m6729i();
    }

    /* JADX INFO: renamed from: e */
    public boolean m6725e() {
        return this.f5927r;
    }

    /* JADX INFO: renamed from: f */
    public final void m6726f(RecyclerView.AbstractC1126h<?> abstractC1126h) {
        if (abstractC1126h != null) {
            abstractC1126h.registerAdapterDataObserver(this.f5915f);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6727g(AbstractC1269i abstractC1269i) {
        this.f5912c.m6771d(abstractC1269i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f5929t.mo6742a() ? this.f5929t.mo6748g() : super.getAccessibilityClassName();
    }

    public RecyclerView.AbstractC1126h getAdapter() {
        return this.f5919j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f5913d;
    }

    public RecyclerView.AbstractC1133o getItemDecorationAt(int i10) {
        return this.f5919j.getItemDecorationAt(i10);
    }

    public int getItemDecorationCount() {
        return this.f5919j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f5928s;
    }

    public int getOrientation() {
        return this.f5916g.getOrientation();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f5919j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f5921l.m6782f();
    }

    /* JADX INFO: renamed from: h */
    public void m6728h() {
        this.f5924o.m6775d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m6729i() {
        RecyclerView.AbstractC1126h adapter;
        if (this.f5917h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f5918i;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC19209c) {
                ((InterfaceC19209c) adapter).mo92743a(parcelable);
            }
            this.f5918i = null;
        }
        int iMax = Math.max(0, Math.min(this.f5917h, adapter.getItemCount() - 1));
        this.f5913d = iMax;
        this.f5917h = -1;
        this.f5919j.scrollToPosition(iMax);
        this.f5929t.mo6754m();
    }

    /* JADX INFO: renamed from: j */
    public void m6730j(int i10, boolean z10) {
        if (m6723c()) {
            C18248r0.m88772a("Cannot change current item when ViewPager2 is fake dragging");
        } else {
            m6731k(i10, z10);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m6731k(int i10, boolean z10) {
        RecyclerView.AbstractC1126h adapter = getAdapter();
        if (adapter == null) {
            if (this.f5917h != -1) {
                this.f5917h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.getItemCount() - 1);
        if (iMin == this.f5913d && this.f5921l.m6784h()) {
            return;
        }
        int i11 = this.f5913d;
        if (iMin == i11 && z10) {
            return;
        }
        double dM6781e = i11;
        this.f5913d = iMin;
        this.f5929t.mo6758q();
        if (!this.f5921l.m6784h()) {
            dM6781e = this.f5921l.m6781e();
        }
        this.f5921l.m6787k(iMin, z10);
        if (!z10) {
            this.f5919j.scrollToPosition(iMin);
            return;
        }
        double d10 = iMin;
        double dAbs = Math.abs(d10 - dM6781e);
        RecyclerView recyclerView = this.f5919j;
        if (dAbs <= 3.0d) {
            recyclerView.smoothScrollToPosition(iMin);
            return;
        }
        recyclerView.scrollToPosition(d10 > dM6781e ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView2 = this.f5919j;
        recyclerView2.post(new RunnableC1274n(iMin, recyclerView2));
    }

    /* JADX INFO: renamed from: l */
    public final void m6732l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ViewPager2);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, R$styleable.ViewPager2, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6733m(RecyclerView.AbstractC1126h<?> abstractC1126h) {
        if (abstractC1126h != null) {
            abstractC1126h.unregisterAdapterDataObserver(this.f5915f);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m6734n(AbstractC1269i abstractC1269i) {
        this.f5912c.m6772e(abstractC1269i);
    }

    /* JADX INFO: renamed from: o */
    public void m6735o() {
        C1176u c1176u = this.f5920k;
        if (c1176u == null) {
            C18248r0.m88772a("Design assumption violated.");
            return;
        }
        View viewMo6176f = c1176u.mo6176f(this.f5916g);
        if (viewMo6176f == null) {
            return;
        }
        int position = this.f5916g.getPosition(viewMo6176f);
        if (position != this.f5913d && getScrollState() == 0) {
            this.f5922m.mo6741c(position);
        }
        this.f5914e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f5929t.mo6750i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f5919j.getMeasuredWidth();
        int measuredHeight = this.f5919j.getMeasuredHeight();
        this.f5910a.left = getPaddingLeft();
        this.f5910a.right = (i12 - i10) - getPaddingRight();
        this.f5910a.top = getPaddingTop();
        this.f5910a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f5910a, this.f5911b);
        RecyclerView recyclerView = this.f5919j;
        Rect rect = this.f5911b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f5914e) {
            m6735o();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        measureChild(this.f5919j, i10, i11);
        int measuredWidth = this.f5919j.getMeasuredWidth();
        int measuredHeight = this.f5919j.getMeasuredHeight();
        int measuredState = this.f5919j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f5917h = savedState.f5931b;
        this.f5918i = savedState.f5932c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5930a = this.f5919j.getId();
        int i10 = this.f5917h;
        if (i10 == -1) {
            i10 = this.f5913d;
        }
        savedState.f5931b = i10;
        Parcelable parcelable = this.f5918i;
        if (parcelable != null) {
            savedState.f5932c = parcelable;
            return savedState;
        }
        Object adapter = this.f5919j.getAdapter();
        if (adapter instanceof InterfaceC19209c) {
            savedState.f5932c = ((InterfaceC19209c) adapter).mo92746e();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        return this.f5929t.mo6744c(i10, bundle) ? this.f5929t.mo6753l(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(RecyclerView.AbstractC1126h abstractC1126h) {
        RecyclerView.AbstractC1126h adapter = this.f5919j.getAdapter();
        this.f5929t.mo6747f(adapter);
        m6733m(adapter);
        this.f5919j.setAdapter(abstractC1126h);
        this.f5913d = 0;
        m6729i();
        this.f5929t.mo6746e(abstractC1126h);
        m6726f(abstractC1126h);
    }

    public void setCurrentItem(int i10) {
        m6730j(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f5929t.mo6757p();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            C16412h0.m82600a("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.f5928s = i10;
            this.f5919j.requestLayout();
        }
    }

    public void setOrientation(int i10) {
        this.f5916g.setOrientation(i10);
        this.f5929t.mo6759r();
    }

    public void setPageTransformer(InterfaceC1271k interfaceC1271k) {
        boolean z10 = this.f5926q;
        if (interfaceC1271k != null) {
            if (!z10) {
                this.f5925p = this.f5919j.getItemAnimator();
                this.f5926q = true;
            }
            this.f5919j.setItemAnimator(null);
        } else if (z10) {
            this.f5919j.setItemAnimator(this.f5925p);
            this.f5925p = null;
            this.f5926q = false;
        }
        this.f5924o.m6775d();
        if (interfaceC1271k == null) {
            return;
        }
        this.f5924o.m6776e(interfaceC1271k);
        m6728h();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f5927r = z10;
        this.f5929t.mo6760s();
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$g */
    public static abstract class AbstractC1267g extends RecyclerView.AbstractC1128j {
        public AbstractC1267g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        public /* synthetic */ AbstractC1267g(C1261a c1261a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public final void onItemRangeChanged(int i10, int i11, Object obj) {
            onChanged();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$e */
    public abstract class AbstractC1265e {
        public AbstractC1265e() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo6742a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo6743b(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo6744c(int i10, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public boolean mo6745d() {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void mo6746e(RecyclerView.AbstractC1126h<?> abstractC1126h) {
        }

        /* JADX INFO: renamed from: f */
        public void mo6747f(RecyclerView.AbstractC1126h<?> abstractC1126h) {
        }

        /* JADX INFO: renamed from: g */
        public String mo6748g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: h */
        public void mo6749h(C1276b c1276b, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: i */
        public void mo6750i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* JADX INFO: renamed from: j */
        public void mo6751j(C18939t c18939t) {
        }

        /* JADX INFO: renamed from: k */
        public boolean mo6752k(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: l */
        public boolean mo6753l(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: m */
        public void mo6754m() {
        }

        /* JADX INFO: renamed from: n */
        public CharSequence mo6755n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: o */
        public void mo6756o(AccessibilityEvent accessibilityEvent) {
        }

        /* JADX INFO: renamed from: p */
        public void mo6757p() {
        }

        /* JADX INFO: renamed from: q */
        public void mo6758q() {
        }

        /* JADX INFO: renamed from: r */
        public void mo6759r() {
        }

        /* JADX INFO: renamed from: s */
        public void mo6760s() {
        }

        public /* synthetic */ AbstractC1265e(ViewPager2 viewPager2, C1261a c1261a) {
            this();
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1260a();

        /* JADX INFO: renamed from: a */
        public int f5930a;

        /* JADX INFO: renamed from: b */
        public int f5931b;

        /* JADX INFO: renamed from: c */
        public Parcelable f5932c;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$SavedState$a */
        public static class C1260a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m6736a(parcel, classLoader);
        }

        /* JADX INFO: renamed from: a */
        public final void m6736a(Parcel parcel, ClassLoader classLoader) {
            this.f5930a = parcel.readInt();
            this.f5931b = parcel.readInt();
            this.f5932c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f5930a);
            parcel.writeInt(this.f5931b);
            parcel.writeParcelable(this.f5932c, i10);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5910a = new Rect();
        this.f5911b = new Rect();
        this.f5912c = new C1276b(3);
        this.f5914e = false;
        this.f5915f = new C1261a();
        this.f5917h = -1;
        this.f5925p = null;
        this.f5926q = false;
        this.f5927r = true;
        this.f5928s = -1;
        m6722b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5910a = new Rect();
        this.f5911b = new Rect();
        this.f5912c = new C1276b(3);
        this.f5914e = false;
        this.f5915f = new C1261a();
        this.f5917h = -1;
        this.f5925p = null;
        this.f5926q = false;
        this.f5927r = true;
        this.f5928s = -1;
        m6722b(context, attributeSet);
    }
}
