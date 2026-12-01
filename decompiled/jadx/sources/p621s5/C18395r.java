package p621s5;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p490n6.C16412h0;
import p743y0.C20363a;

/* JADX INFO: renamed from: s5.r */
/* JADX INFO: loaded from: classes.dex */
public class C18395r {

    /* JADX INFO: renamed from: a */
    public static AbstractC18382j f93911a = new C18364a();

    /* JADX INFO: renamed from: b */
    public static ThreadLocal<WeakReference<C20363a<ViewGroup, ArrayList<AbstractC18382j>>>> f93912b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c */
    public static ArrayList<ViewGroup> f93913c = new ArrayList<>();

    /* JADX INFO: renamed from: s5.r$a */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public AbstractC18382j f93914a;

        /* JADX INFO: renamed from: b */
        public ViewGroup f93915b;

        /* JADX INFO: renamed from: s5.r$a$a, reason: collision with other inner class name */
        public class C21774a extends C18394q {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20363a f93916a;

            public C21774a(C20363a c20363a) {
                this.f93916a = c20363a;
            }

            @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
            /* JADX INFO: renamed from: k */
            public void mo89178k(AbstractC18382j abstractC18382j) {
                ((ArrayList) this.f93916a.get(a.this.f93915b)).remove(abstractC18382j);
                abstractC18382j.mo89243a0(this);
            }
        }

        public a(AbstractC18382j abstractC18382j, ViewGroup viewGroup) {
            this.f93914a = abstractC18382j;
            this.f93915b = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m89309a() {
            this.f93915b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f93915b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m89309a();
            if (!C18395r.f93913c.remove(this.f93915b)) {
                return true;
            }
            C20363a<ViewGroup, ArrayList<AbstractC18382j>> c20363aM89306c = C18395r.m89306c();
            ArrayList<AbstractC18382j> arrayList = c20363aM89306c.get(this.f93915b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c20363aM89306c.put(this.f93915b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f93914a);
            this.f93914a.mo89245c(new C21774a(c20363aM89306c));
            this.f93914a.m89261m(this.f93915b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC18382j) it.next()).mo89246c0(this.f93915b);
                }
            }
            this.f93914a.m89241Y(this.f93915b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m89309a();
            C18395r.f93913c.remove(this.f93915b);
            ArrayList<AbstractC18382j> arrayList = C18395r.m89306c().get(this.f93915b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC18382j> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo89246c0(this.f93915b);
                }
            }
            this.f93914a.m89263n(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89304a(ViewGroup viewGroup, AbstractC18382j abstractC18382j) {
        if (f93913c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f93913c.add(viewGroup);
        if (abstractC18382j == null) {
            abstractC18382j = f93911a;
        }
        AbstractC18382j abstractC18382jClone = abstractC18382j.clone();
        m89308e(viewGroup, abstractC18382jClone);
        C18380i.m89214c(viewGroup, null);
        m89307d(viewGroup, abstractC18382jClone);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC18397t m89305b(ViewGroup viewGroup, AbstractC18382j abstractC18382j) {
        if (f93913c.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!abstractC18382j.mo89163L()) {
            C16412h0.m82600a("The Transition must support seeking.");
            return null;
        }
        f93913c.add(viewGroup);
        AbstractC18382j abstractC18382jClone = abstractC18382j.clone();
        C18398u c18398u = new C18398u();
        c18398u.m89314q0(abstractC18382jClone);
        m89308e(viewGroup, c18398u);
        C18380i.m89214c(viewGroup, null);
        m89307d(viewGroup, c18398u);
        viewGroup.invalidate();
        return c18398u.m89267r();
    }

    /* JADX INFO: renamed from: c */
    public static C20363a<ViewGroup, ArrayList<AbstractC18382j>> m89306c() {
        C20363a<ViewGroup, ArrayList<AbstractC18382j>> c20363a;
        WeakReference<C20363a<ViewGroup, ArrayList<AbstractC18382j>>> weakReference = f93912b.get();
        if (weakReference != null && (c20363a = weakReference.get()) != null) {
            return c20363a;
        }
        C20363a<ViewGroup, ArrayList<AbstractC18382j>> c20363a2 = new C20363a<>();
        f93912b.set(new WeakReference<>(c20363a2));
        return c20363a2;
    }

    /* JADX INFO: renamed from: d */
    public static void m89307d(ViewGroup viewGroup, AbstractC18382j abstractC18382j) {
        if (abstractC18382j == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC18382j, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: renamed from: e */
    public static void m89308e(ViewGroup viewGroup, AbstractC18382j abstractC18382j) {
        ArrayList<AbstractC18382j> arrayList = m89306c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC18382j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo89240X(viewGroup);
            }
        }
        if (abstractC18382j != null) {
            abstractC18382j.m89261m(viewGroup, true);
        }
        C18380i c18380iM89213b = C18380i.m89213b(viewGroup);
        if (c18380iM89213b != null) {
            c18380iM89213b.m89215a();
        }
    }
}
