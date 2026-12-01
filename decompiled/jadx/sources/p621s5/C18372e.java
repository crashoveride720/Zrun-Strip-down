package p621s5;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1000t0;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import p566q1.C17536f;

/* JADX INFO: renamed from: s5.e */
/* JADX INFO: loaded from: classes.dex */
public class C18372e extends AbstractC1000t0 {

    /* JADX INFO: renamed from: s5.e$a */
    public class a extends AbstractC18382j.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f93803a;

        public a(Rect rect) {
            this.f93803a = rect;
        }
    }

    /* JADX INFO: renamed from: s5.e$b */
    public class b implements AbstractC18382j.h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f93805a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f93806b;

        public b(View view, ArrayList arrayList) {
            this.f93805a = view;
            this.f93806b = arrayList;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
            abstractC18382j.mo89243a0(this);
            abstractC18382j.mo89245c(this);
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            abstractC18382j.mo89243a0(this);
            this.f93805a.setVisibility(8);
            int size = this.f93806b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f93806b.get(i10)).setVisibility(0);
            }
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
        }
    }

    /* JADX INFO: renamed from: s5.e$c */
    public class c extends C18394q {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f93808a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f93809b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f93810c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ArrayList f93811d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f93812e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ArrayList f93813f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f93808a = obj;
            this.f93809b = arrayList;
            this.f93810c = obj2;
            this.f93811d = arrayList2;
            this.f93812e = obj3;
            this.f93813f = arrayList3;
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
            Object obj = this.f93808a;
            if (obj != null) {
                C18372e.this.m89202E(obj, this.f93809b, null);
            }
            Object obj2 = this.f93810c;
            if (obj2 != null) {
                C18372e.this.m89202E(obj2, this.f93811d, null);
            }
            Object obj3 = this.f93812e;
            if (obj3 != null) {
                C18372e.this.m89202E(obj3, this.f93813f, null);
            }
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            abstractC18382j.mo89243a0(this);
        }
    }

    /* JADX INFO: renamed from: s5.e$d */
    public class d implements AbstractC18382j.h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f93815a;

        public d(Runnable runnable) {
            this.f93815a = runnable;
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: a */
        public void mo89175a(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: f */
        public void mo89177f(AbstractC18382j abstractC18382j) {
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: k */
        public void mo89178k(AbstractC18382j abstractC18382j) {
            this.f93815a.run();
        }

        @Override // p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: l */
        public void mo89179l(AbstractC18382j abstractC18382j) {
        }
    }

    /* JADX INFO: renamed from: s5.e$e */
    public class e extends AbstractC18382j.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f93817a;

        public e(Rect rect) {
            this.f93817a = rect;
        }
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m89200C(Runnable runnable, AbstractC18382j abstractC18382j, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC18382j.cancel();
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: D */
    public static boolean m89201D(AbstractC18382j abstractC18382j) {
        return (AbstractC1000t0.m5150l(abstractC18382j.m89224D()) && AbstractC1000t0.m5150l(abstractC18382j.m89225E()) && AbstractC1000t0.m5150l(abstractC18382j.m89226F())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: A */
    public void mo5130A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C18398u c18398u = (C18398u) obj;
        if (c18398u != null) {
            c18398u.m89227G().clear();
            c18398u.m89227G().addAll(arrayList2);
            m89202E(c18398u, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: B */
    public Object mo5131B(Object obj) {
        if (obj == null) {
            return null;
        }
        C18398u c18398u = new C18398u();
        c18398u.m89314q0((AbstractC18382j) obj);
        return c18398u;
    }

    /* JADX INFO: renamed from: E */
    public void m89202E(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        AbstractC18382j abstractC18382j = (AbstractC18382j) obj;
        int i10 = 0;
        if (abstractC18382j instanceof C18398u) {
            C18398u c18398u = (C18398u) abstractC18382j;
            int iM89317t0 = c18398u.m89317t0();
            while (i10 < iM89317t0) {
                m89202E(c18398u.m89316s0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m89201D(abstractC18382j)) {
            return;
        }
        List<View> listM89227G = abstractC18382j.m89227G();
        if (listM89227G.size() == arrayList.size() && listM89227G.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                abstractC18382j.mo89247d(arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC18382j.mo89244b0(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: a */
    public void mo5133a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC18382j) obj).mo89247d(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: b */
    public void mo5134b(Object obj, ArrayList<View> arrayList) {
        AbstractC18382j abstractC18382j = (AbstractC18382j) obj;
        if (abstractC18382j == null) {
            return;
        }
        int i10 = 0;
        if (abstractC18382j instanceof C18398u) {
            C18398u c18398u = (C18398u) abstractC18382j;
            int iM89317t0 = c18398u.m89317t0();
            while (i10 < iM89317t0) {
                mo5134b(c18398u.m89316s0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m89201D(abstractC18382j) || !AbstractC1000t0.m5150l(abstractC18382j.m89227G())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            abstractC18382j.mo89247d(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: c */
    public void mo5151c(Object obj) {
        ((InterfaceC18397t) obj).mo89280d();
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: d */
    public void mo5152d(Object obj, Runnable runnable) {
        ((InterfaceC18397t) obj).mo89283j(runnable);
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: e */
    public void mo5135e(ViewGroup viewGroup, Object obj) {
        C18395r.m89304a(viewGroup, (AbstractC18382j) obj);
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: g */
    public boolean mo5136g(Object obj) {
        return obj instanceof AbstractC18382j;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: h */
    public Object mo5137h(Object obj) {
        if (obj != null) {
            return ((AbstractC18382j) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: j */
    public Object mo5153j(ViewGroup viewGroup, Object obj) {
        return C18395r.m89305b(viewGroup, (AbstractC18382j) obj);
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: m */
    public boolean mo5138m() {
        return true;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: n */
    public boolean mo5139n(Object obj) {
        boolean zMo89163L = ((AbstractC18382j) obj).mo89163L();
        if (!zMo89163L) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zMo89163L;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: o */
    public Object mo5140o(Object obj, Object obj2, Object obj3) {
        AbstractC18382j abstractC18382jM89323z0 = (AbstractC18382j) obj;
        AbstractC18382j abstractC18382j = (AbstractC18382j) obj2;
        AbstractC18382j abstractC18382j2 = (AbstractC18382j) obj3;
        if (abstractC18382jM89323z0 != null && abstractC18382j != null) {
            abstractC18382jM89323z0 = new C18398u().m89314q0(abstractC18382jM89323z0).m89314q0(abstractC18382j).m89323z0(1);
        } else if (abstractC18382jM89323z0 == null) {
            abstractC18382jM89323z0 = abstractC18382j != null ? abstractC18382j : null;
        }
        if (abstractC18382j2 == null) {
            return abstractC18382jM89323z0;
        }
        C18398u c18398u = new C18398u();
        if (abstractC18382jM89323z0 != null) {
            c18398u.m89314q0(abstractC18382jM89323z0);
        }
        c18398u.m89314q0(abstractC18382j2);
        return c18398u;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: p */
    public Object mo5141p(Object obj, Object obj2, Object obj3) {
        C18398u c18398u = new C18398u();
        if (obj != null) {
            c18398u.m89314q0((AbstractC18382j) obj);
        }
        if (obj2 != null) {
            c18398u.m89314q0((AbstractC18382j) obj2);
        }
        if (obj3 != null) {
            c18398u.m89314q0((AbstractC18382j) obj3);
        }
        return c18398u;
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: r */
    public void mo5142r(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC18382j) obj).mo89245c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: s */
    public void mo5143s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC18382j) obj).mo89245c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: t */
    public void mo5156t(Object obj, float f10) {
        InterfaceC18397t interfaceC18397t = (InterfaceC18397t) obj;
        if (interfaceC18397t.mo89279c()) {
            long jMo89281e = (long) (f10 * interfaceC18397t.mo89281e());
            if (jMo89281e == 0) {
                jMo89281e = 1;
            }
            if (jMo89281e == interfaceC18397t.mo89281e()) {
                jMo89281e = interfaceC18397t.mo89281e() - 1;
            }
            interfaceC18397t.mo89282h(jMo89281e);
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: u */
    public void mo5144u(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC18382j) obj).mo89254h0(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: v */
    public void mo5145v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m5154k(view, rect);
            ((AbstractC18382j) obj).mo89254h0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: w */
    public void mo5146w(Fragment fragment, Object obj, C17536f c17536f, Runnable runnable) {
        mo5157x(fragment, obj, c17536f, null, runnable);
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: x */
    public void mo5157x(Fragment fragment, Object obj, C17536f c17536f, final Runnable runnable, final Runnable runnable2) {
        final AbstractC18382j abstractC18382j = (AbstractC18382j) obj;
        c17536f.m85574b(new C17536f.a() { // from class: s5.d
            @Override // p566q1.C17536f.a
            public final void onCancel() {
                C18372e.m89200C(runnable, abstractC18382j, runnable2);
            }
        });
        abstractC18382j.mo89245c(new d(runnable2));
    }

    @Override // androidx.fragment.app.AbstractC1000t0
    /* JADX INFO: renamed from: z */
    public void mo5147z(Object obj, View view, ArrayList<View> arrayList) {
        C18398u c18398u = (C18398u) obj;
        List<View> listM89227G = c18398u.m89227G();
        listM89227G.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1000t0.m5148f(listM89227G, arrayList.get(i10));
        }
        listM89227G.add(view);
        arrayList.add(view);
        mo5134b(c18398u, arrayList);
    }
}
