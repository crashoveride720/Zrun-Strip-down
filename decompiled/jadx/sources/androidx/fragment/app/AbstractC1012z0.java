package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R$id;
import com.baidu.p055ar.C3091e0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p269d.C12910b;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20808w;

/* JADX INFO: renamed from: androidx.fragment.app.z0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1012z0 {

    /* JADX INFO: renamed from: g */
    public static final a f4430g = new a(null);

    /* JADX INFO: renamed from: a */
    public final ViewGroup f4431a;

    /* JADX INFO: renamed from: b */
    public final List<d> f4432b;

    /* JADX INFO: renamed from: c */
    public final List<d> f4433c;

    /* JADX INFO: renamed from: d */
    public boolean f4434d;

    /* JADX INFO: renamed from: e */
    public boolean f4435e;

    /* JADX INFO: renamed from: f */
    public boolean f4436f;

    /* JADX INFO: renamed from: androidx.fragment.app.z0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final boolean f4437a;

        /* JADX INFO: renamed from: b */
        public boolean f4438b;

        /* JADX INFO: renamed from: c */
        public boolean f4439c;

        /* JADX INFO: renamed from: a */
        public final void m5220a(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!this.f4439c) {
                mo5002c(viewGroup);
            }
            this.f4439c = true;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo5007b() {
            return this.f4437a;
        }

        /* JADX INFO: renamed from: c */
        public void mo5002c(ViewGroup viewGroup) {
            viewGroup.getClass();
        }

        /* JADX INFO: renamed from: d */
        public void mo5003d(ViewGroup viewGroup) {
            viewGroup.getClass();
        }

        /* JADX INFO: renamed from: e */
        public void mo5008e(C12910b c12910b, ViewGroup viewGroup) {
            c12910b.getClass();
            viewGroup.getClass();
        }

        /* JADX INFO: renamed from: f */
        public void mo5009f(ViewGroup viewGroup) {
            viewGroup.getClass();
        }

        /* JADX INFO: renamed from: g */
        public final void m5221g(ViewGroup viewGroup) {
            viewGroup.getClass();
            if (!this.f4438b) {
                mo5009f(viewGroup);
            }
            this.f4438b = true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z0$c */
    public static final class c extends d {

        /* JADX INFO: renamed from: l */
        public final C0990o0 f4440l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(d.b bVar, d.a aVar, C0990o0 c0990o0) {
            bVar.getClass();
            aVar.getClass();
            c0990o0.getClass();
            Fragment fragmentM5071k = c0990o0.m5071k();
            fragmentM5071k.getClass();
            super(bVar, aVar, fragmentM5071k);
            this.f4440l = c0990o0;
        }

        @Override // androidx.fragment.app.AbstractC1012z0.d
        /* JADX INFO: renamed from: d */
        public void mo5222d() {
            super.mo5222d();
            m5230h().mTransitioning = false;
            this.f4440l.m5073m();
        }

        @Override // androidx.fragment.app.AbstractC1012z0.d
        /* JADX INFO: renamed from: p */
        public void mo5223p() {
            if (m5236n()) {
                return;
            }
            super.mo5223p();
            if (m5231i() != d.a.ADDING) {
                if (m5231i() == d.a.REMOVING) {
                    Fragment fragmentM5071k = this.f4440l.m5071k();
                    fragmentM5071k.getClass();
                    View viewRequireView = fragmentM5071k.requireView();
                    viewRequireView.getClass();
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragmentM5071k);
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentM5071k2 = this.f4440l.m5071k();
            fragmentM5071k2.getClass();
            View viewFindFocus = fragmentM5071k2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentM5071k2.setFocusedView(viewFindFocus);
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentM5071k2);
                }
            }
            View viewRequireView2 = m5230h().requireView();
            viewRequireView2.getClass();
            if (viewRequireView2.getParent() == null) {
                this.f4440l.m5062b();
                viewRequireView2.setAlpha(LlmConfig.TEMPERATURE_MIN);
            }
            if (viewRequireView2.getAlpha() == LlmConfig.TEMPERATURE_MIN && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentM5071k2.getPostOnViewCreatedAlpha());
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z0$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public b f4441a;

        /* JADX INFO: renamed from: b */
        public a f4442b;

        /* JADX INFO: renamed from: c */
        public final Fragment f4443c;

        /* JADX INFO: renamed from: d */
        public final List<Runnable> f4444d;

        /* JADX INFO: renamed from: e */
        public boolean f4445e;

        /* JADX INFO: renamed from: f */
        public boolean f4446f;

        /* JADX INFO: renamed from: g */
        public boolean f4447g;

        /* JADX INFO: renamed from: h */
        public boolean f4448h;

        /* JADX INFO: renamed from: i */
        public boolean f4449i;

        /* JADX INFO: renamed from: j */
        public final List<b> f4450j;

        /* JADX INFO: renamed from: k */
        public final List<b> f4451k;

        /* JADX INFO: renamed from: androidx.fragment.app.z0$d$a */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: renamed from: androidx.fragment.app.z0$d$c */
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f4463a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f4463a = iArr;
            }
        }

        public d(b bVar, a aVar, Fragment fragment) {
            bVar.getClass();
            aVar.getClass();
            fragment.getClass();
            this.f4441a = bVar;
            this.f4442b = aVar;
            this.f4443c = fragment;
            this.f4444d = new ArrayList();
            this.f4449i = true;
            ArrayList arrayList = new ArrayList();
            this.f4450j = arrayList;
            this.f4451k = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m5224a(Runnable runnable) {
            runnable.getClass();
            this.f4444d.add(runnable);
        }

        /* JADX INFO: renamed from: b */
        public final void m5225b(b bVar) {
            bVar.getClass();
            this.f4450j.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        public final void m5226c(ViewGroup viewGroup) {
            viewGroup.getClass();
            this.f4448h = false;
            if (this.f4445e) {
                return;
            }
            this.f4445e = true;
            if (this.f4450j.isEmpty()) {
                mo5222d();
                return;
            }
            Iterator it = C20771a0.m97515D0(this.f4451k).iterator();
            while (it.hasNext()) {
                ((b) it.next()).m5220a(viewGroup);
            }
        }

        /* JADX INFO: renamed from: d */
        public void mo5222d() {
            this.f4448h = false;
            if (this.f4446f) {
                return;
            }
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f4446f = true;
            Iterator<T> it = this.f4444d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m5227e(b bVar) {
            bVar.getClass();
            if (this.f4450j.remove(bVar) && this.f4450j.isEmpty()) {
                mo5222d();
            }
        }

        /* JADX INFO: renamed from: f */
        public final List<b> m5228f() {
            return this.f4451k;
        }

        /* JADX INFO: renamed from: g */
        public final b m5229g() {
            return this.f4441a;
        }

        /* JADX INFO: renamed from: h */
        public final Fragment m5230h() {
            return this.f4443c;
        }

        /* JADX INFO: renamed from: i */
        public final a m5231i() {
            return this.f4442b;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m5232j() {
            return this.f4449i;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m5233k() {
            return this.f4445e;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m5234l() {
            return this.f4446f;
        }

        /* JADX INFO: renamed from: m */
        public final boolean m5235m() {
            return this.f4447g;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m5236n() {
            return this.f4448h;
        }

        /* JADX INFO: renamed from: o */
        public final void m5237o(b bVar, a aVar) {
            bVar.getClass();
            aVar.getClass();
            int i10 = c.f4463a[aVar.ordinal()];
            if (i10 == 1) {
                if (this.f4441a == b.REMOVED) {
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4443c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f4442b + " to ADDING.");
                    }
                    this.f4441a = b.VISIBLE;
                    this.f4442b = a.ADDING;
                    this.f4449i = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4443c + " mFinalState = " + this.f4441a + " -> REMOVED. mLifecycleImpact  = " + this.f4442b + " to REMOVING.");
                }
                this.f4441a = b.REMOVED;
                this.f4442b = a.REMOVING;
                this.f4449i = true;
                return;
            }
            if (i10 == 3 && this.f4441a != b.REMOVED) {
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4443c + " mFinalState = " + this.f4441a + " -> " + bVar + '.');
                }
                this.f4441a = bVar;
            }
        }

        /* JADX INFO: renamed from: p */
        public void mo5223p() {
            this.f4448h = true;
        }

        /* JADX INFO: renamed from: q */
        public final void m5238q(boolean z10) {
            this.f4449i = z10;
        }

        /* JADX INFO: renamed from: r */
        public final void m5239r(boolean z10) {
            this.f4447g = z10;
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f4441a + " lifecycleImpact = " + this.f4442b + " fragment = " + this.f4443c + '}';
        }

        /* JADX INFO: renamed from: androidx.fragment.app.z0$d$b */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: a */
            public static final a f4456a = new a(null);

            /* JADX INFO: renamed from: androidx.fragment.app.z0$d$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C21416b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f4462a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f4462a = iArr;
                }
            }

            /* JADX INFO: renamed from: c */
            public static final b m5242c(int i10) {
                return f4456a.m5245b(i10);
            }

            /* JADX INFO: renamed from: b */
            public final void m5243b(View view, ViewGroup viewGroup) {
                view.getClass();
                viewGroup.getClass();
                int i10 = C21416b.f4462a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        if (FragmentManager.m4776L0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                        }
                        viewGroup2.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.m4776L0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                        }
                        viewGroup.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }

            /* JADX INFO: renamed from: androidx.fragment.app.z0$d$b$a */
            public static final class a {
                public /* synthetic */ a(C15509j c15509j) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final b m5244a(View view) {
                    view.getClass();
                    return (view.getAlpha() == LlmConfig.TEMPERATURE_MIN && view.getVisibility() == 0) ? b.INVISIBLE : m5245b(view.getVisibility());
                }

                /* JADX INFO: renamed from: b */
                public final b m5245b(int i10) {
                    if (i10 == 0) {
                        return b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return b.GONE;
                    }
                    C3091e0.m13616a("Unknown visibility ", i10);
                    return null;
                }

                public a() {
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z0$e */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4464a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4464a = iArr;
        }
    }

    public AbstractC1012z0(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f4431a = viewGroup;
        this.f4432b = new ArrayList();
        this.f4433c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static void m5191a(AbstractC1012z0 abstractC1012z0, c cVar) {
        abstractC1012z0.getClass();
        cVar.getClass();
        if (abstractC1012z0.f4432b.contains(cVar)) {
            d.b bVarM5229g = cVar.m5229g();
            View view = cVar.m5230h().mView;
            view.getClass();
            bVarM5229g.m5243b(view, abstractC1012z0.f4431a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5192b(AbstractC1012z0 abstractC1012z0, c cVar) {
        abstractC1012z0.getClass();
        cVar.getClass();
        abstractC1012z0.f4432b.remove(cVar);
        abstractC1012z0.f4433c.remove(cVar);
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC1012z0 m5193s(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f4430g.m5218a(viewGroup, fragmentManager);
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC1012z0 m5194t(ViewGroup viewGroup, InterfaceC0961a1 interfaceC0961a1) {
        return f4430g.m5219b(viewGroup, interfaceC0961a1);
    }

    /* JADX INFO: renamed from: A */
    public final void m5195A() {
        for (d dVar : this.f4432b) {
            if (dVar.m5231i() == d.a.ADDING) {
                View viewRequireView = dVar.m5230h().requireView();
                viewRequireView.getClass();
                dVar.m5237o(d.b.f4456a.m5245b(viewRequireView.getVisibility()), d.a.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m5196B(boolean z10) {
        this.f4435e = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m5197c(d dVar) {
        dVar.getClass();
        if (dVar.m5232j()) {
            d.b bVarM5229g = dVar.m5229g();
            View viewRequireView = dVar.m5230h().requireView();
            viewRequireView.getClass();
            bVarM5229g.m5243b(viewRequireView, this.f4431a);
            dVar.m5238q(false);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo5001d(List<d> list, boolean z10);

    /* JADX INFO: renamed from: e */
    public void m5198e(List<d> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C20808w.m97740A(arrayList, ((d) it.next()).m5228f());
        }
        List listM97515D0 = C20771a0.m97515D0(C20771a0.m97519H0(arrayList));
        int size = listM97515D0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listM97515D0.get(i10)).mo5003d(this.f4431a);
        }
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            m5197c(list.get(i11));
        }
        List listM97515D1 = C20771a0.m97515D0(list);
        int size3 = listM97515D1.size();
        for (int i12 = 0; i12 < size3; i12++) {
            d dVar = (d) listM97515D1.get(i12);
            if (dVar.m5228f().isEmpty()) {
                dVar.mo5222d();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5199f() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        m5217z(this.f4433c);
        m5198e(this.f4433c);
    }

    /* JADX INFO: renamed from: g */
    public final void m5200g(d.b bVar, d.a aVar, C0990o0 c0990o0) {
        synchronized (this.f4432b) {
            try {
                Fragment fragmentM5071k = c0990o0.m5071k();
                fragmentM5071k.getClass();
                d dVarM5206m = m5206m(fragmentM5071k);
                if (dVarM5206m == null) {
                    if (c0990o0.m5071k().mTransitioning) {
                        Fragment fragmentM5071k2 = c0990o0.m5071k();
                        fragmentM5071k2.getClass();
                        dVarM5206m = m5207n(fragmentM5071k2);
                    } else {
                        dVarM5206m = null;
                    }
                }
                if (dVarM5206m != null) {
                    dVarM5206m.m5237o(bVar, aVar);
                    return;
                }
                final c cVar = new c(bVar, aVar, c0990o0);
                this.f4432b.add(cVar);
                cVar.m5224a(new Runnable() { // from class: androidx.fragment.app.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1012z0.m5191a(this.f4424a, cVar);
                    }
                });
                cVar.m5224a(new Runnable() { // from class: androidx.fragment.app.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1012z0.m5192b(this.f4427a, cVar);
                    }
                });
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5201h(d.b bVar, C0990o0 c0990o0) {
        bVar.getClass();
        c0990o0.getClass();
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + c0990o0.m5071k());
        }
        m5200g(bVar, d.a.ADDING, c0990o0);
    }

    /* JADX INFO: renamed from: i */
    public final void m5202i(C0990o0 c0990o0) {
        c0990o0.getClass();
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + c0990o0.m5071k());
        }
        m5200g(d.b.GONE, d.a.NONE, c0990o0);
    }

    /* JADX INFO: renamed from: j */
    public final void m5203j(C0990o0 c0990o0) {
        c0990o0.getClass();
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + c0990o0.m5071k());
        }
        m5200g(d.b.REMOVED, d.a.REMOVING, c0990o0);
    }

    /* JADX INFO: renamed from: k */
    public final void m5204k(C0990o0 c0990o0) {
        c0990o0.getClass();
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + c0990o0.m5071k());
        }
        m5200g(d.b.VISIBLE, d.a.NONE, c0990o0);
    }

    /* JADX INFO: renamed from: l */
    public final void m5205l() {
        boolean z10;
        if (this.f4436f) {
            return;
        }
        if (!this.f4431a.isAttachedToWindow()) {
            m5208o();
            this.f4435e = false;
            return;
        }
        synchronized (this.f4432b) {
            try {
                List<d> listM97517F0 = C20771a0.m97517F0(this.f4433c);
                this.f4433c.clear();
                Iterator it = listM97517F0.iterator();
                while (true) {
                    z10 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    d dVar = (d) it.next();
                    if (this.f4432b.isEmpty() || !dVar.m5230h().mTransitioning) {
                        z10 = false;
                    }
                    dVar.m5239r(z10);
                }
                for (d dVar2 : listM97517F0) {
                    if (this.f4434d) {
                        if (FragmentManager.m4776L0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + dVar2);
                        }
                        dVar2.mo5222d();
                    } else {
                        if (FragmentManager.m4776L0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar2);
                        }
                        dVar2.m5226c(this.f4431a);
                    }
                    this.f4434d = false;
                    if (!dVar2.m5234l()) {
                        this.f4433c.add(dVar2);
                    }
                }
                if (!this.f4432b.isEmpty()) {
                    m5195A();
                    List<d> listM97517F1 = C20771a0.m97517F0(this.f4432b);
                    if (listM97517F1.isEmpty()) {
                        return;
                    }
                    this.f4432b.clear();
                    this.f4433c.addAll(listM97517F1);
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    mo5001d(listM97517F1, this.f4435e);
                    boolean zM5212u = m5212u(listM97517F1);
                    boolean zM5213v = m5213v(listM97517F1);
                    if (!zM5213v || zM5212u) {
                        z10 = false;
                    }
                    this.f4434d = z10;
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zM5212u + " \ntransition = " + zM5213v);
                    }
                    if (!zM5213v) {
                        m5217z(listM97517F1);
                        m5198e(listM97517F1);
                    } else if (zM5212u) {
                        m5217z(listM97517F1);
                        int size = listM97517F1.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            m5197c(listM97517F1.get(i10));
                        }
                    }
                    this.f4435e = false;
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final d m5206m(Fragment fragment) {
        Object next;
        Iterator<T> it = this.f4432b.iterator();
        while (it.hasNext()) {
            next = it.next();
            d dVar = (d) next;
            if (C15526s.m79938b(dVar.m5230h(), fragment) && !dVar.m5233k()) {
                return (d) next;
            }
        }
        next = null;
        return (d) next;
    }

    /* JADX INFO: renamed from: n */
    public final d m5207n(Fragment fragment) {
        Object next;
        Iterator<T> it = this.f4433c.iterator();
        while (it.hasNext()) {
            next = it.next();
            d dVar = (d) next;
            if (C15526s.m79938b(dVar.m5230h(), fragment) && !dVar.m5233k()) {
                return (d) next;
            }
        }
        next = null;
        return (d) next;
    }

    /* JADX INFO: renamed from: o */
    public final void m5208o() {
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f4431a.isAttachedToWindow();
        synchronized (this.f4432b) {
            try {
                m5195A();
                m5217z(this.f4432b);
                List<d> listM97517F0 = C20771a0.m97517F0(this.f4433c);
                Iterator it = listM97517F0.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).m5239r(false);
                }
                for (d dVar : listM97517F0) {
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f4431a + " is not attached to window. ") + "Cancelling running operation " + dVar);
                    }
                    dVar.m5226c(this.f4431a);
                }
                List<d> listM97517F1 = C20771a0.m97517F0(this.f4432b);
                Iterator it2 = listM97517F1.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).m5239r(false);
                }
                for (d dVar2 : listM97517F1) {
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f4431a + " is not attached to window. ") + "Cancelling pending operation " + dVar2);
                    }
                    dVar2.m5226c(this.f4431a);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5209p() {
        if (this.f4436f) {
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f4436f = false;
            m5205l();
        }
    }

    /* JADX INFO: renamed from: q */
    public final d.a m5210q(C0990o0 c0990o0) {
        c0990o0.getClass();
        Fragment fragmentM5071k = c0990o0.m5071k();
        fragmentM5071k.getClass();
        d dVarM5206m = m5206m(fragmentM5071k);
        d.a aVarM5231i = dVarM5206m != null ? dVarM5206m.m5231i() : null;
        d dVarM5207n = m5207n(fragmentM5071k);
        d.a aVarM5231i2 = dVarM5207n != null ? dVarM5207n.m5231i() : null;
        int i10 = aVarM5231i == null ? -1 : e.f4464a[aVarM5231i.ordinal()];
        return (i10 == -1 || i10 == 1) ? aVarM5231i2 : aVarM5231i;
    }

    /* JADX INFO: renamed from: r */
    public final ViewGroup m5211r() {
        return this.f4431a;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m5212u(List<d> list) {
        boolean z10;
        List<d> list2 = list;
        Iterator<T> it = list2.iterator();
        loop0: while (true) {
            z10 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                d dVar = (d) it.next();
                if (!dVar.m5228f().isEmpty()) {
                    List<b> listM5228f = dVar.m5228f();
                    if (!(listM5228f instanceof Collection) || !listM5228f.isEmpty()) {
                        Iterator<T> it2 = listM5228f.iterator();
                        do {
                            if (!it2.hasNext()) {
                                break;
                            }
                        } while (((b) it2.next()).mo5007b());
                    } else {
                        break;
                    }
                }
                z10 = false;
            }
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                C20808w.m97740A(arrayList, ((d) it3.next()).m5228f());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m5213v(List<d> list) {
        Iterator<T> it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            if (!((d) it.next()).m5230h().mTransitioning) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m5214w() {
        return !this.f4432b.isEmpty();
    }

    /* JADX INFO: renamed from: x */
    public final void m5215x() {
        d dVarPrevious;
        synchronized (this.f4432b) {
            try {
                m5195A();
                List<d> list = this.f4432b;
                ListIterator<d> listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        dVarPrevious = null;
                        break;
                    }
                    dVarPrevious = listIterator.previous();
                    d dVar = dVarPrevious;
                    d.b.a aVar = d.b.f4456a;
                    View view = dVar.m5230h().mView;
                    view.getClass();
                    d.b bVarM5244a = aVar.m5244a(view);
                    d.b bVarM5229g = dVar.m5229g();
                    d.b bVar = d.b.VISIBLE;
                    if (bVarM5229g == bVar && bVarM5244a != bVar) {
                        break;
                    }
                }
                d dVar2 = dVarPrevious;
                Fragment fragmentM5230h = dVar2 != null ? dVar2.m5230h() : null;
                this.f4436f = fragmentM5230h != null ? fragmentM5230h.isPostponed() : false;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m5216y(C12910b c12910b) {
        c12910b.getClass();
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c12910b.m69753a());
        }
        List<d> list = this.f4433c;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C20808w.m97740A(arrayList, ((d) it.next()).m5228f());
        }
        List listM97515D0 = C20771a0.m97515D0(C20771a0.m97519H0(arrayList));
        int size = listM97515D0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listM97515D0.get(i10)).mo5008e(c12910b, this.f4431a);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m5217z(List<d> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).mo5223p();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C20808w.m97740A(arrayList, ((d) it.next()).m5228f());
        }
        List listM97515D0 = C20771a0.m97515D0(C20771a0.m97519H0(arrayList));
        int size2 = listM97515D0.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((b) listM97515D0.get(i11)).m5221g(this.f4431a);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1012z0 m5218a(ViewGroup viewGroup, FragmentManager fragmentManager) {
            viewGroup.getClass();
            fragmentManager.getClass();
            InterfaceC0961a1 interfaceC0961a1M4797D0 = fragmentManager.m4797D0();
            interfaceC0961a1M4797D0.getClass();
            return m5219b(viewGroup, interfaceC0961a1M4797D0);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC1012z0 m5219b(ViewGroup viewGroup, InterfaceC0961a1 interfaceC0961a1) {
            viewGroup.getClass();
            interfaceC0961a1.getClass();
            Object tag = viewGroup.getTag(R$id.special_effects_controller_view_tag);
            if (tag instanceof AbstractC1012z0) {
                return (AbstractC1012z0) tag;
            }
            AbstractC1012z0 abstractC1012z0Mo4915a = interfaceC0961a1.mo4915a(viewGroup);
            abstractC1012z0Mo4915a.getClass();
            viewGroup.setTag(R$id.special_effects_controller_view_tag, abstractC1012z0Mo4915a);
            return abstractC1012z0Mo4915a;
        }

        public a() {
        }
    }
}
