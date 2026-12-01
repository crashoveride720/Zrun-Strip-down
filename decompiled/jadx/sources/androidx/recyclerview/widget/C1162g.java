package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.C0762c1;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g */
/* JADX INFO: loaded from: classes.dex */
public class C1162g extends AbstractC1154b0 {

    /* JADX INFO: renamed from: s */
    public static TimeInterpolator f5274s;

    /* JADX INFO: renamed from: h */
    public ArrayList<RecyclerView.AbstractC1122d0> f5275h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    public ArrayList<RecyclerView.AbstractC1122d0> f5276i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public ArrayList<j> f5277j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public ArrayList<i> f5278k = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    public ArrayList<ArrayList<RecyclerView.AbstractC1122d0>> f5279l = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    public ArrayList<ArrayList<j>> f5280m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    public ArrayList<ArrayList<i>> f5281n = new ArrayList<>();

    /* JADX INFO: renamed from: o */
    public ArrayList<RecyclerView.AbstractC1122d0> f5282o = new ArrayList<>();

    /* JADX INFO: renamed from: p */
    public ArrayList<RecyclerView.AbstractC1122d0> f5283p = new ArrayList<>();

    /* JADX INFO: renamed from: q */
    public ArrayList<RecyclerView.AbstractC1122d0> f5284q = new ArrayList<>();

    /* JADX INFO: renamed from: r */
    public ArrayList<RecyclerView.AbstractC1122d0> f5285r = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f5286a;

        public a(ArrayList arrayList) {
            this.f5286a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f5286a) {
                C1162g.this.m6246U(jVar.f5320a, jVar.f5321b, jVar.f5322c, jVar.f5323d, jVar.f5324e);
            }
            this.f5286a.clear();
            C1162g.this.f5280m.remove(this.f5286a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f5288a;

        public b(ArrayList arrayList) {
            this.f5288a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5288a.iterator();
            while (it.hasNext()) {
                C1162g.this.m6245T((i) it.next());
            }
            this.f5288a.clear();
            C1162g.this.f5281n.remove(this.f5288a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f5290a;

        public c(ArrayList arrayList) {
            this.f5290a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5290a.iterator();
            while (it.hasNext()) {
                C1162g.this.m6244S((RecyclerView.AbstractC1122d0) it.next());
            }
            this.f5290a.clear();
            C1162g.this.f5279l.remove(this.f5290a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$d */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC1122d0 f5292a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f5293b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f5294c;

        public d(RecyclerView.AbstractC1122d0 abstractC1122d0, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5292a = abstractC1122d0;
            this.f5293b = viewPropertyAnimator;
            this.f5294c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5293b.setListener(null);
            this.f5294c.setAlpha(1.0f);
            C1162g.this.m6154H(this.f5292a);
            C1162g.this.f5284q.remove(this.f5292a);
            C1162g.this.m6249X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1162g.this.m6155I(this.f5292a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$e */
    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC1122d0 f5296a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f5297b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewPropertyAnimator f5298c;

        public e(RecyclerView.AbstractC1122d0 abstractC1122d0, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5296a = abstractC1122d0;
            this.f5297b = view;
            this.f5298c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5297b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5298c.setListener(null);
            C1162g.this.m6148B(this.f5296a);
            C1162g.this.f5282o.remove(this.f5296a);
            C1162g.this.m6249X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1162g.this.m6149C(this.f5296a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$f */
    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC1122d0 f5300a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f5301b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f5302c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f5303d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewPropertyAnimator f5304e;

        public f(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5300a = abstractC1122d0;
            this.f5301b = i10;
            this.f5302c = view;
            this.f5303d = i11;
            this.f5304e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f5301b != 0) {
                this.f5302c.setTranslationX(LlmConfig.TEMPERATURE_MIN);
            }
            if (this.f5303d != 0) {
                this.f5302c.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5304e.setListener(null);
            C1162g.this.m6152F(this.f5300a);
            C1162g.this.f5283p.remove(this.f5300a);
            C1162g.this.m6249X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1162g.this.m6153G(this.f5300a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$g */
    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f5306a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f5307b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f5308c;

        public g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5306a = iVar;
            this.f5307b = viewPropertyAnimator;
            this.f5308c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5307b.setListener(null);
            this.f5308c.setAlpha(1.0f);
            this.f5308c.setTranslationX(LlmConfig.TEMPERATURE_MIN);
            this.f5308c.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            C1162g.this.m6150D(this.f5306a.f5314a, true);
            C1162g.this.f5285r.remove(this.f5306a.f5314a);
            C1162g.this.m6249X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1162g.this.m6151E(this.f5306a.f5314a, true);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$h */
    public class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f5310a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f5311b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f5312c;

        public h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5310a = iVar;
            this.f5311b = viewPropertyAnimator;
            this.f5312c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5311b.setListener(null);
            this.f5312c.setAlpha(1.0f);
            this.f5312c.setTranslationX(LlmConfig.TEMPERATURE_MIN);
            this.f5312c.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            C1162g.this.m6150D(this.f5310a.f5315b, false);
            C1162g.this.f5285r.remove(this.f5310a.f5315b);
            C1162g.this.m6249X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1162g.this.m6151E(this.f5310a.f5315b, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC1122d0 f5320a;

        /* JADX INFO: renamed from: b */
        public int f5321b;

        /* JADX INFO: renamed from: c */
        public int f5322c;

        /* JADX INFO: renamed from: d */
        public int f5323d;

        /* JADX INFO: renamed from: e */
        public int f5324e;

        public j(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, int i11, int i12, int i13) {
            this.f5320a = abstractC1122d0;
            this.f5321b = i10;
            this.f5322c = i11;
            this.f5323d = i12;
            this.f5324e = i13;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1154b0
    /* JADX INFO: renamed from: A */
    public boolean mo6147A(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6253b0(abstractC1122d0);
        this.f5275h.add(abstractC1122d0);
        return true;
    }

    /* JADX INFO: renamed from: S */
    public void m6244S(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        View view = abstractC1122d0.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f5282o.add(abstractC1122d0);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m5924l()).setListener(new e(abstractC1122d0, view, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: T */
    public void m6245T(i iVar) {
        RecyclerView.AbstractC1122d0 abstractC1122d0 = iVar.f5314a;
        View view = abstractC1122d0 == null ? null : abstractC1122d0.itemView;
        RecyclerView.AbstractC1122d0 abstractC1122d1 = iVar.f5315b;
        View view2 = abstractC1122d1 != null ? abstractC1122d1.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m5925m());
            this.f5285r.add(iVar.f5314a);
            duration.translationX(iVar.f5318e - iVar.f5316c);
            duration.translationY(iVar.f5319f - iVar.f5317d);
            duration.alpha(LlmConfig.TEMPERATURE_MIN).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f5285r.add(iVar.f5315b);
            viewPropertyAnimatorAnimate.translationX(LlmConfig.TEMPERATURE_MIN).translationY(LlmConfig.TEMPERATURE_MIN).setDuration(m5925m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m6246U(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, int i11, int i12, int i13) {
        View view = abstractC1122d0.itemView;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(LlmConfig.TEMPERATURE_MIN);
        }
        if (i15 != 0) {
            view.animate().translationY(LlmConfig.TEMPERATURE_MIN);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f5283p.add(abstractC1122d0);
        viewPropertyAnimatorAnimate.setDuration(m5926n()).setListener(new f(abstractC1122d0, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: V */
    public final void m6247V(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        View view = abstractC1122d0.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f5284q.add(abstractC1122d0);
        viewPropertyAnimatorAnimate.setDuration(m5927o()).alpha(LlmConfig.TEMPERATURE_MIN).setListener(new d(abstractC1122d0, viewPropertyAnimatorAnimate, view)).start();
    }

    /* JADX INFO: renamed from: W */
    public void m6248W(List<RecyclerView.AbstractC1122d0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m6249X() {
        if (mo5928p()) {
            return;
        }
        m5921i();
    }

    /* JADX INFO: renamed from: Y */
    public final void m6250Y(List<i> list, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (m6252a0(iVar, abstractC1122d0) && iVar.f5314a == null && iVar.f5315b == null) {
                list.remove(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m6251Z(i iVar) {
        RecyclerView.AbstractC1122d0 abstractC1122d0 = iVar.f5314a;
        if (abstractC1122d0 != null) {
            m6252a0(iVar, abstractC1122d0);
        }
        RecyclerView.AbstractC1122d0 abstractC1122d1 = iVar.f5315b;
        if (abstractC1122d1 != null) {
            m6252a0(iVar, abstractC1122d1);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m6252a0(i iVar, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        boolean z10 = false;
        if (iVar.f5315b == abstractC1122d0) {
            iVar.f5315b = null;
        } else {
            if (iVar.f5314a != abstractC1122d0) {
                return false;
            }
            iVar.f5314a = null;
            z10 = true;
        }
        abstractC1122d0.itemView.setAlpha(1.0f);
        abstractC1122d0.itemView.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        abstractC1122d0.itemView.setTranslationY(LlmConfig.TEMPERATURE_MIN);
        m6150D(abstractC1122d0, z10);
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m6253b0(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        if (f5274s == null) {
            f5274s = new ValueAnimator().getInterpolator();
        }
        abstractC1122d0.itemView.animate().setInterpolator(f5274s);
        mo5922j(abstractC1122d0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: g */
    public boolean mo5919g(RecyclerView.AbstractC1122d0 abstractC1122d0, List<Object> list) {
        return !list.isEmpty() || super.mo5919g(abstractC1122d0, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: j */
    public void mo5922j(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        View view = abstractC1122d0.itemView;
        view.animate().cancel();
        int size = this.f5277j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f5277j.get(size).f5320a == abstractC1122d0) {
                view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
                view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
                m6152F(abstractC1122d0);
                this.f5277j.remove(size);
            }
        }
        m6250Y(this.f5278k, abstractC1122d0);
        if (this.f5275h.remove(abstractC1122d0)) {
            view.setAlpha(1.0f);
            m6154H(abstractC1122d0);
        }
        if (this.f5276i.remove(abstractC1122d0)) {
            view.setAlpha(1.0f);
            m6148B(abstractC1122d0);
        }
        for (int size2 = this.f5281n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f5281n.get(size2);
            m6250Y(arrayList, abstractC1122d0);
            if (arrayList.isEmpty()) {
                this.f5281n.remove(size2);
            }
        }
        for (int size3 = this.f5280m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f5280m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).f5320a == abstractC1122d0) {
                    view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
                    view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
                    m6152F(abstractC1122d0);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f5280m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f5279l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC1122d0> arrayList3 = this.f5279l.get(size5);
            if (arrayList3.remove(abstractC1122d0)) {
                view.setAlpha(1.0f);
                m6148B(abstractC1122d0);
                if (arrayList3.isEmpty()) {
                    this.f5279l.remove(size5);
                }
            }
        }
        this.f5284q.remove(abstractC1122d0);
        this.f5282o.remove(abstractC1122d0);
        this.f5285r.remove(abstractC1122d0);
        this.f5283p.remove(abstractC1122d0);
        m6249X();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: k */
    public void mo5923k() {
        ArrayList<i> arrayList;
        int size = this.f5277j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f5277j.get(size);
            View view = jVar.f5320a.itemView;
            view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
            m6152F(jVar.f5320a);
            this.f5277j.remove(size);
        }
        for (int size2 = this.f5275h.size() - 1; size2 >= 0; size2--) {
            m6154H(this.f5275h.get(size2));
            this.f5275h.remove(size2);
        }
        int size3 = this.f5276i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC1122d0 abstractC1122d0 = this.f5276i.get(size3);
            abstractC1122d0.itemView.setAlpha(1.0f);
            m6148B(abstractC1122d0);
            this.f5276i.remove(size3);
        }
        int size4 = this.f5278k.size();
        while (true) {
            size4--;
            arrayList = this.f5278k;
            if (size4 < 0) {
                break;
            } else {
                m6251Z(arrayList.get(size4));
            }
        }
        arrayList.clear();
        if (mo5928p()) {
            for (int size5 = this.f5280m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList2 = this.f5280m.get(size5);
                for (int size6 = arrayList2.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList2.get(size6);
                    View view2 = jVar2.f5320a.itemView;
                    view2.setTranslationY(LlmConfig.TEMPERATURE_MIN);
                    view2.setTranslationX(LlmConfig.TEMPERATURE_MIN);
                    m6152F(jVar2.f5320a);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.f5280m.remove(arrayList2);
                    }
                }
            }
            for (int size7 = this.f5279l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC1122d0> arrayList3 = this.f5279l.get(size7);
                for (int size8 = arrayList3.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC1122d0 abstractC1122d1 = arrayList3.get(size8);
                    abstractC1122d1.itemView.setAlpha(1.0f);
                    m6148B(abstractC1122d1);
                    arrayList3.remove(size8);
                    if (arrayList3.isEmpty()) {
                        this.f5279l.remove(arrayList3);
                    }
                }
            }
            for (int size9 = this.f5281n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList4 = this.f5281n.get(size9);
                for (int size10 = arrayList4.size() - 1; size10 >= 0; size10--) {
                    m6251Z(arrayList4.get(size10));
                    if (arrayList4.isEmpty()) {
                        this.f5281n.remove(arrayList4);
                    }
                }
            }
            m6248W(this.f5284q);
            m6248W(this.f5283p);
            m6248W(this.f5282o);
            m6248W(this.f5285r);
            m5921i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: p */
    public boolean mo5928p() {
        return (this.f5276i.isEmpty() && this.f5278k.isEmpty() && this.f5277j.isEmpty() && this.f5275h.isEmpty() && this.f5283p.isEmpty() && this.f5284q.isEmpty() && this.f5282o.isEmpty() && this.f5285r.isEmpty() && this.f5280m.isEmpty() && this.f5279l.isEmpty() && this.f5281n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: v */
    public void mo5934v() {
        boolean zIsEmpty = this.f5275h.isEmpty();
        boolean zIsEmpty2 = this.f5277j.isEmpty();
        boolean zIsEmpty3 = this.f5278k.isEmpty();
        boolean zIsEmpty4 = this.f5276i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.AbstractC1122d0> it = this.f5275h.iterator();
        while (it.hasNext()) {
            m6247V(it.next());
        }
        this.f5275h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList = new ArrayList<>();
            arrayList.addAll(this.f5277j);
            this.f5280m.add(arrayList);
            this.f5277j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                C0762c1.m4005h0(arrayList.get(0).f5320a.itemView, aVar, m5927o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f5278k);
            this.f5281n.add(arrayList2);
            this.f5278k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                C0762c1.m4005h0(arrayList2.get(0).f5314a.itemView, bVar, m5927o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.AbstractC1122d0> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.f5276i);
        this.f5279l.add(arrayList3);
        this.f5276i.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            C0762c1.m4005h0(arrayList3.get(0).itemView, cVar, (!zIsEmpty ? m5927o() : 0L) + Math.max(!zIsEmpty2 ? m5926n() : 0L, zIsEmpty3 ? 0L : m5925m()));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1154b0
    /* JADX INFO: renamed from: x */
    public boolean mo6165x(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6253b0(abstractC1122d0);
        abstractC1122d0.itemView.setAlpha(LlmConfig.TEMPERATURE_MIN);
        this.f5276i.add(abstractC1122d0);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1154b0
    /* JADX INFO: renamed from: y */
    public boolean mo6166y(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1, int i10, int i11, int i12, int i13) {
        if (abstractC1122d0 == abstractC1122d1) {
            return mo6167z(abstractC1122d0, i10, i11, i12, i13);
        }
        float translationX = abstractC1122d0.itemView.getTranslationX();
        float translationY = abstractC1122d0.itemView.getTranslationY();
        float alpha = abstractC1122d0.itemView.getAlpha();
        m6253b0(abstractC1122d0);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        abstractC1122d0.itemView.setTranslationX(translationX);
        abstractC1122d0.itemView.setTranslationY(translationY);
        abstractC1122d0.itemView.setAlpha(alpha);
        if (abstractC1122d1 != null) {
            m6253b0(abstractC1122d1);
            abstractC1122d1.itemView.setTranslationX(-i14);
            abstractC1122d1.itemView.setTranslationY(-i15);
            abstractC1122d1.itemView.setAlpha(LlmConfig.TEMPERATURE_MIN);
        }
        this.f5278k.add(new i(abstractC1122d0, abstractC1122d1, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1154b0
    /* JADX INFO: renamed from: z */
    public boolean mo6167z(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, int i11, int i12, int i13) {
        View view = abstractC1122d0.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) abstractC1122d0.itemView.getTranslationY());
        m6253b0(abstractC1122d0);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            m6152F(abstractC1122d0);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f5277j.add(new j(abstractC1122d0, translationX, translationY, i12, i13));
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC1122d0 f5314a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC1122d0 f5315b;

        /* JADX INFO: renamed from: c */
        public int f5316c;

        /* JADX INFO: renamed from: d */
        public int f5317d;

        /* JADX INFO: renamed from: e */
        public int f5318e;

        /* JADX INFO: renamed from: f */
        public int f5319f;

        public i(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1, int i10, int i11, int i12, int i13) {
            this(abstractC1122d0, abstractC1122d1);
            this.f5316c = i10;
            this.f5317d = i11;
            this.f5318e = i12;
            this.f5319f = i13;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f5314a + ", newHolder=" + this.f5315b + ", fromX=" + this.f5316c + ", fromY=" + this.f5317d + ", toX=" + this.f5318e + ", toY=" + this.f5319f + '}';
        }

        public i(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1) {
            this.f5314a = abstractC1122d0;
            this.f5315b = abstractC1122d1;
        }
    }
}
