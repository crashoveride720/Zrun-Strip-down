package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p566q1.C17536f;

/* JADX INFO: renamed from: androidx.fragment.app.s0 */
/* JADX INFO: loaded from: classes.dex */
public class C0998s0 extends AbstractC1000t0 {

    /* JADX INFO: renamed from: androidx.fragment.app.s0$a */
    public class a extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f4383a;

        public a(Rect rect) {
            this.f4383a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f4383a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.s0$b */
    public class b implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f4385a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f4386b;

        public b(View view, ArrayList arrayList) {
            this.f4385a = view;
            this.f4386b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f4385a.setVisibility(8);
            int size = this.f4386b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f4386b.get(i10)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.s0$c */
    public class c implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f4388a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f4389b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f4390c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ArrayList f4391d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f4392e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ArrayList f4393f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f4388a = obj;
            this.f4389b = arrayList;
            this.f4390c = obj2;
            this.f4391d = arrayList2;
            this.f4392e = obj3;
            this.f4393f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f4388a;
            if (obj != null) {
                C0998s0.this.m5132D(obj, this.f4389b, null);
            }
            Object obj2 = this.f4390c;
            if (obj2 != null) {
                C0998s0.this.m5132D(obj2, this.f4391d, null);
            }
            Object obj3 = this.f4392e;
            if (obj3 != null) {
                C0998s0.this.m5132D(obj3, this.f4393f, null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.s0$d */
    public class d implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f4395a;

        public d(Runnable runnable) {
            this.f4395a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f4395a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.s0$e */
    public class e extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f4397a;

        public e(Rect rect) {
            this.f4397a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f4397a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f4397a;
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m5129C(Transition transition) {
        return (AbstractC1000t0.m5150l(transition.getTargetIds()) && AbstractC1000t0.m5150l(transition.getTargetNames()) && AbstractC1000t0.m5150l(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: A */
    public void mo5130A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m5132D(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: B */
    public Object mo5131B(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: D */
    public void m5132D(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                m5132D(transitionSet.getTransitionAt(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m5129C(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i10 < size) {
            transition.addTarget(arrayList2.get(i10));
            i10++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: a */
    public void mo5133a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: b */
    public void mo5134b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                mo5134b(transitionSet.getTransitionAt(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m5129C(transition) || !AbstractC1000t0.m5150l(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.addTarget(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: e */
    public void mo5135e(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: g */
    public boolean mo5136g(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: h */
    public Object mo5137h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: m */
    public boolean mo5138m() {
        if (!FragmentManager.m4776L0(4)) {
            return false;
        }
        Log.i("FragmentManager", "Predictive back not available using Framework Transitions. Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: n */
    public boolean mo5139n(Object obj) {
        if (!FragmentManager.m4776L0(2)) {
            return false;
        }
        Log.v("FragmentManager", "Predictive back not available for framework transition " + obj + ". Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: o */
    public Object mo5140o(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: p */
    public Object mo5141p(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: r */
    public void mo5142r(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: s */
    public void mo5143s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: u */
    public void mo5144u(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: v */
    public void mo5145v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m5154k(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: w */
    public void mo5146w(Fragment fragment, Object obj, C17536f c17536f, Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: z */
    public void mo5147z(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1000t0.m5148f(targets, arrayList.get(i10));
        }
        targets.add(view);
        arrayList.add(view);
        mo5134b(transitionSet, arrayList);
    }
}
