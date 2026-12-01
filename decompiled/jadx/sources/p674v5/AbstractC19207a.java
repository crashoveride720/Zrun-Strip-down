package p674v5;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.C0762c1;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.baidu.p055ar.C2968b0;
import com.google.gson.C10591b;
import java.util.Iterator;
import p614rp.C18248r0;
import p630t1.C18595i;
import p743y0.C20365c;
import p743y0.C20371i;

/* JADX INFO: renamed from: v5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19207a extends RecyclerView.AbstractC1126h<C19208b> implements InterfaceC19209c {

    /* JADX INFO: renamed from: q */
    public final AbstractC1035j f97111q;

    /* JADX INFO: renamed from: r */
    public final FragmentManager f97112r;

    /* JADX INFO: renamed from: s */
    public final C20371i<Fragment> f97113s;

    /* JADX INFO: renamed from: t */
    public final C20371i<Fragment.SavedState> f97114t;

    /* JADX INFO: renamed from: u */
    public final C20371i<Integer> f97115u;

    /* JADX INFO: renamed from: v */
    public g f97116v;

    /* JADX INFO: renamed from: w */
    public boolean f97117w;

    /* JADX INFO: renamed from: x */
    public boolean f97118x;

    /* JADX INFO: renamed from: v5.a$a */
    public class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FrameLayout f97119a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19208b f97120b;

        public a(FrameLayout frameLayout, C19208b c19208b) {
            this.f97119a = frameLayout;
            this.f97120b = c19208b;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (this.f97119a.getParent() != null) {
                this.f97119a.removeOnLayoutChangeListener(this);
                AbstractC19207a.this.m92756s(this.f97120b);
            }
        }
    }

    /* JADX INFO: renamed from: v5.a$b */
    public class b implements InterfaceC1043n {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19208b f97122a;

        public b(C19208b c19208b) {
            this.f97122a = c19208b;
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            if (AbstractC19207a.this.m92760w()) {
                return;
            }
            lifecycleOwner.getLifecycle().mo5296d(this);
            if (C0762c1.m3982S(this.f97122a.m92766j())) {
                AbstractC19207a.this.m92756s(this.f97122a);
            }
        }
    }

    /* JADX INFO: renamed from: v5.a$c */
    public class c extends FragmentManager.AbstractC0951k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Fragment f97124a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FrameLayout f97125b;

        public c(Fragment fragment, FrameLayout frameLayout) {
            this.f97124a = fragment;
            this.f97125b = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.AbstractC0951k
        /* JADX INFO: renamed from: m */
        public void mo4934m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.f97124a) {
                fragmentManager.m4905z1(this);
                AbstractC19207a.this.m92744b(view, this.f97125b);
            }
        }
    }

    /* JADX INFO: renamed from: v5.a$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC19207a abstractC19207a = AbstractC19207a.this;
            abstractC19207a.f97117w = false;
            abstractC19207a.m92748i();
        }
    }

    /* JADX INFO: renamed from: v5.a$e */
    public class e implements InterfaceC1043n {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Handler f97128a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Runnable f97129b;

        public e(Handler handler, Runnable runnable) {
            this.f97128a = handler;
            this.f97129b = runnable;
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            if (aVar == AbstractC1035j.a.ON_DESTROY) {
                this.f97128a.removeCallbacks(this.f97129b);
                lifecycleOwner.getLifecycle().mo5296d(this);
            }
        }
    }

    /* JADX INFO: renamed from: v5.a$g */
    public class g {

        /* JADX INFO: renamed from: a */
        public ViewPager2.AbstractC1269i f97131a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC1128j f97132b;

        /* JADX INFO: renamed from: c */
        public InterfaceC1043n f97133c;

        /* JADX INFO: renamed from: d */
        public ViewPager2 f97134d;

        /* JADX INFO: renamed from: e */
        public long f97135e = -1;

        /* JADX INFO: renamed from: v5.a$g$a */
        public class a extends ViewPager2.AbstractC1269i {
            public a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
            /* JADX INFO: renamed from: a */
            public void mo6740a(int i10) {
                g.this.m92764d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1269i
            /* JADX INFO: renamed from: c */
            public void mo6741c(int i10) {
                g.this.m92764d(false);
            }
        }

        /* JADX INFO: renamed from: v5.a$g$b */
        public class b extends f {
            public b() {
                super(null);
            }

            @Override // p674v5.AbstractC19207a.f, androidx.recyclerview.widget.RecyclerView.AbstractC1128j
            public void onChanged() {
                g.this.m92764d(true);
            }
        }

        /* JADX INFO: renamed from: v5.a$g$c */
        public class c implements InterfaceC1043n {
            public c() {
            }

            @Override // androidx.lifecycle.InterfaceC1043n
            public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                g.this.m92764d(false);
            }
        }

        public g() {
        }

        /* JADX INFO: renamed from: a */
        public final ViewPager2 m92761a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            C10591b.m61653a("Expected ViewPager2 instance. Got: ", parent);
            return null;
        }

        /* JADX INFO: renamed from: b */
        public void m92762b(RecyclerView recyclerView) {
            this.f97134d = m92761a(recyclerView);
            a aVar = new a();
            this.f97131a = aVar;
            this.f97134d.m6727g(aVar);
            b bVar = new b();
            this.f97132b = bVar;
            AbstractC19207a.this.registerAdapterDataObserver(bVar);
            c cVar = new c();
            this.f97133c = cVar;
            AbstractC19207a.this.f97111q.mo5293a(cVar);
        }

        /* JADX INFO: renamed from: c */
        public void m92763c(RecyclerView recyclerView) {
            m92761a(recyclerView).m6734n(this.f97131a);
            AbstractC19207a.this.unregisterAdapterDataObserver(this.f97132b);
            AbstractC19207a.this.f97111q.mo5296d(this.f97133c);
            this.f97134d = null;
        }

        /* JADX INFO: renamed from: d */
        public void m92764d(boolean z10) {
            int currentItem;
            Fragment fragmentM96024d;
            if (AbstractC19207a.this.m92760w() || this.f97134d.getScrollState() != 0 || AbstractC19207a.this.f97113s.m96026g() || AbstractC19207a.this.getItemCount() == 0 || (currentItem = this.f97134d.getCurrentItem()) >= AbstractC19207a.this.getItemCount()) {
                return;
            }
            long itemId = AbstractC19207a.this.getItemId(currentItem);
            if ((itemId != this.f97135e || z10) && (fragmentM96024d = AbstractC19207a.this.f97113s.m96024d(itemId)) != null && fragmentM96024d.isAdded()) {
                this.f97135e = itemId;
                AbstractC0994q0 abstractC0994q0M4873p = AbstractC19207a.this.f97112r.m4873p();
                Fragment fragment = null;
                for (int i10 = 0; i10 < AbstractC19207a.this.f97113s.m96031l(); i10++) {
                    long jM96027h = AbstractC19207a.this.f97113s.m96027h(i10);
                    Fragment fragmentM96032m = AbstractC19207a.this.f97113s.m96032m(i10);
                    if (fragmentM96032m.isAdded()) {
                        if (jM96027h != this.f97135e) {
                            abstractC0994q0M4873p.mo4971t(fragmentM96032m, AbstractC1035j.b.STARTED);
                        } else {
                            fragment = fragmentM96032m;
                        }
                        fragmentM96032m.setMenuVisibility(jM96027h == this.f97135e);
                    }
                }
                if (fragment != null) {
                    abstractC0994q0M4873p.mo4971t(fragment, AbstractC1035j.b.RESUMED);
                }
                if (abstractC0994q0M4873p.mo4969o()) {
                    return;
                }
                abstractC0994q0M4873p.mo4965j();
            }
        }
    }

    public AbstractC19207a(FragmentManager fragmentManager, AbstractC1035j abstractC1035j) {
        this.f97113s = new C20371i<>();
        this.f97114t = new C20371i<>();
        this.f97115u = new C20371i<>();
        this.f97117w = false;
        this.f97118x = false;
        this.f97112r = fragmentManager;
        this.f97111q = abstractC1035j;
        super.setHasStableIds(true);
    }

    /* JADX INFO: renamed from: g */
    public static String m92740g(String str, long j10) {
        return str + j10;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m92741k(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    /* JADX INFO: renamed from: r */
    public static long m92742r(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    @Override // p674v5.InterfaceC19209c
    /* JADX INFO: renamed from: a */
    public final void mo92743a(Parcelable parcelable) {
        if (!this.f97114t.m96026g() || !this.f97113s.m96026g()) {
            C18248r0.m88772a("Expected the adapter to be 'fresh' while restoring state.");
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (m92741k(str, "f#")) {
                this.f97113s.m96028i(m92742r(str, "f#"), this.f97112r.m4889u0(bundle, str));
            } else {
                if (!m92741k(str, "s#")) {
                    C2968b0.m13077a("Unexpected key in savedState: ", str);
                    return;
                }
                long jM92742r = m92742r(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (m92745c(jM92742r)) {
                    this.f97114t.m96028i(jM92742r, savedState);
                }
            }
        }
        if (this.f97113s.m96026g()) {
            return;
        }
        this.f97118x = true;
        this.f97117w = true;
        m92748i();
        m92758u();
    }

    /* JADX INFO: renamed from: b */
    public void m92744b(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            C18248r0.m88772a("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: renamed from: c */
    public boolean m92745c(long j10) {
        return j10 >= 0 && j10 < ((long) getItemCount());
    }

    @Override // p674v5.InterfaceC19209c
    /* JADX INFO: renamed from: e */
    public final Parcelable mo92746e() {
        Bundle bundle = new Bundle(this.f97113s.m96031l() + this.f97114t.m96031l());
        for (int i10 = 0; i10 < this.f97113s.m96031l(); i10++) {
            long jM96027h = this.f97113s.m96027h(i10);
            Fragment fragmentM96024d = this.f97113s.m96024d(jM96027h);
            if (fragmentM96024d != null && fragmentM96024d.isAdded()) {
                this.f97112r.m4854h1(bundle, m92740g("f#", jM96027h), fragmentM96024d);
            }
        }
        for (int i11 = 0; i11 < this.f97114t.m96031l(); i11++) {
            long jM96027h2 = this.f97114t.m96027h(i11);
            if (m92745c(jM96027h2)) {
                bundle.putParcelable(m92740g("s#", jM96027h2), this.f97114t.m96024d(jM96027h2));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public abstract Fragment mo10457f(int i10);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m92747h(int i10) {
        long itemId = getItemId(i10);
        if (this.f97113s.m96023c(itemId)) {
            return;
        }
        Fragment fragmentMo10457f = mo10457f(i10);
        fragmentMo10457f.setInitialSavedState(this.f97114t.m96024d(itemId));
        this.f97113s.m96028i(itemId, fragmentMo10457f);
    }

    /* JADX INFO: renamed from: i */
    public void m92748i() {
        if (!this.f97118x || m92760w()) {
            return;
        }
        C20365c c20365c = new C20365c();
        for (int i10 = 0; i10 < this.f97113s.m96031l(); i10++) {
            long jM96027h = this.f97113s.m96027h(i10);
            if (!m92745c(jM96027h)) {
                c20365c.add(Long.valueOf(jM96027h));
                this.f97115u.m96029j(jM96027h);
            }
        }
        if (!this.f97117w) {
            this.f97118x = false;
            for (int i11 = 0; i11 < this.f97113s.m96031l(); i11++) {
                long jM96027h2 = this.f97113s.m96027h(i11);
                if (!m92749j(jM96027h2)) {
                    c20365c.add(Long.valueOf(jM96027h2));
                }
            }
        }
        Iterator<E> it = c20365c.iterator();
        while (it.hasNext()) {
            m92757t(((Long) it.next()).longValue());
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m92749j(long j10) {
        View view;
        if (this.f97115u.m96023c(j10)) {
            return true;
        }
        Fragment fragmentM96024d = this.f97113s.m96024d(j10);
        return (fragmentM96024d == null || (view = fragmentM96024d.getView()) == null || view.getParent() == null) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public final Long m92750l(int i10) {
        Long lValueOf = null;
        for (int i11 = 0; i11 < this.f97115u.m96031l(); i11++) {
            if (this.f97115u.m96032m(i11).intValue() == i10) {
                if (lValueOf != null) {
                    C18248r0.m88772a("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(this.f97115u.m96027h(i11));
            }
        }
        return lValueOf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C19208b c19208b, int i10) {
        long itemId = c19208b.getItemId();
        int id2 = c19208b.m92766j().getId();
        Long lM92750l = m92750l(id2);
        if (lM92750l != null && lM92750l.longValue() != itemId) {
            m92757t(lM92750l.longValue());
            this.f97115u.m96029j(lM92750l.longValue());
        }
        this.f97115u.m96028i(itemId, Integer.valueOf(id2));
        m92747h(i10);
        FrameLayout frameLayoutM92766j = c19208b.m92766j();
        if (C0762c1.m3982S(frameLayoutM92766j)) {
            if (frameLayoutM92766j.getParent() != null) {
                C18248r0.m88772a("Design assumption violated.");
                return;
            }
            frameLayoutM92766j.addOnLayoutChangeListener(new a(frameLayoutM92766j, c19208b));
        }
        m92748i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final C19208b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return C19208b.m92765a(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final boolean onFailedToRecycleView(C19208b c19208b) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C18595i.m90001a(this.f97116v == null);
        g gVar = new g();
        this.f97116v = gVar;
        gVar.m92762b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f97116v.m92763c(recyclerView);
        this.f97116v = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void onViewAttachedToWindow(C19208b c19208b) {
        m92756s(c19208b);
        m92748i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void onViewRecycled(C19208b c19208b) {
        Long lM92750l = m92750l(c19208b.m92766j().getId());
        if (lM92750l != null) {
            m92757t(lM92750l.longValue());
            this.f97115u.m96029j(lM92750l.longValue());
        }
    }

    /* JADX INFO: renamed from: s */
    public void m92756s(C19208b c19208b) {
        Fragment fragmentM96024d = this.f97113s.m96024d(c19208b.getItemId());
        if (fragmentM96024d == null) {
            C18248r0.m88772a("Design assumption violated.");
            return;
        }
        FrameLayout frameLayoutM92766j = c19208b.m92766j();
        View view = fragmentM96024d.getView();
        if (!fragmentM96024d.isAdded() && view != null) {
            C18248r0.m88772a("Design assumption violated.");
            return;
        }
        if (fragmentM96024d.isAdded() && view == null) {
            m92759v(fragmentM96024d, frameLayoutM92766j);
            return;
        }
        if (fragmentM96024d.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutM92766j) {
                m92744b(view, frameLayoutM92766j);
            }
        } else {
            if (fragmentM96024d.isAdded()) {
                m92744b(view, frameLayoutM92766j);
                return;
            }
            if (m92760w()) {
                if (this.f97112r.m4810K0()) {
                    return;
                }
                this.f97111q.mo5293a(new b(c19208b));
            } else {
                m92759v(fragmentM96024d, frameLayoutM92766j);
                this.f97112r.m4873p().m5116e(fragmentM96024d, "f" + c19208b.getItemId()).mo4971t(fragmentM96024d, AbstractC1035j.b.STARTED).mo4965j();
                this.f97116v.m92764d(false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    /* JADX INFO: renamed from: t */
    public final void m92757t(long j10) {
        ViewParent parent;
        Fragment fragmentM96024d = this.f97113s.m96024d(j10);
        if (fragmentM96024d == null) {
            return;
        }
        if (fragmentM96024d.getView() != null && (parent = fragmentM96024d.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!m92745c(j10)) {
            this.f97114t.m96029j(j10);
        }
        if (!fragmentM96024d.isAdded()) {
            this.f97113s.m96029j(j10);
            return;
        }
        if (m92760w()) {
            this.f97118x = true;
            return;
        }
        if (fragmentM96024d.isAdded() && m92745c(j10)) {
            this.f97114t.m96028i(j10, this.f97112r.m4878q1(fragmentM96024d));
        }
        this.f97112r.m4873p().mo4970p(fragmentM96024d).mo4965j();
        this.f97113s.m96029j(j10);
    }

    /* JADX INFO: renamed from: u */
    public final void m92758u() {
        Handler handler = new Handler(Looper.getMainLooper());
        d dVar = new d();
        this.f97111q.mo5293a(new e(handler, dVar));
        handler.postDelayed(dVar, 10000L);
    }

    /* JADX INFO: renamed from: v */
    public final void m92759v(Fragment fragment, FrameLayout frameLayout) {
        this.f97112r.m4857i1(new c(fragment, frameLayout), false);
    }

    /* JADX INFO: renamed from: w */
    public boolean m92760w() {
        return this.f97112r.m4825S0();
    }

    /* JADX INFO: renamed from: v5.a$f */
    public static abstract class f extends RecyclerView.AbstractC1128j {
        public f() {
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

        public /* synthetic */ f(a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public final void onItemRangeChanged(int i10, int i11, Object obj) {
            onChanged();
        }
    }

    public AbstractC19207a(Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    public AbstractC19207a(FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }
}
