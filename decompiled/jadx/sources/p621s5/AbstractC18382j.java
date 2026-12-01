package p621s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.core.view.C0762c1;
import com.baidu.p057b.p065d.C3573d;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p295e2.AbstractC13256b;
import p295e2.C13258d;
import p295e2.C13259e;
import p295e2.C13260f;
import p614rp.C18248r0;
import p630t1.InterfaceC18587a;
import p743y0.C20363a;
import p743y0.C20371i;

/* JADX INFO: renamed from: s5.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18382j implements Cloneable {

    /* JADX INFO: renamed from: L */
    public static final Animator[] f93824L = new Animator[0];

    /* JADX INFO: renamed from: M */
    public static final int[] f93825M = {2, 1, 3, 4};

    /* JADX INFO: renamed from: N */
    public static final AbstractC18376g f93826N = new a();

    /* JADX INFO: renamed from: O */
    public static ThreadLocal<C20363a<Animator, d>> f93827O = new ThreadLocal<>();

    /* JADX INFO: renamed from: F */
    public e f93833F;

    /* JADX INFO: renamed from: G */
    public C20363a<String, String> f93834G;

    /* JADX INFO: renamed from: I */
    public long f93836I;

    /* JADX INFO: renamed from: J */
    public g f93837J;

    /* JADX INFO: renamed from: K */
    public long f93838K;

    /* JADX INFO: renamed from: t */
    public ArrayList<C18400w> f93858t;

    /* JADX INFO: renamed from: u */
    public ArrayList<C18400w> f93859u;

    /* JADX INFO: renamed from: v */
    public h[] f93860v;

    /* JADX INFO: renamed from: a */
    public String f93839a = getClass().getName();

    /* JADX INFO: renamed from: b */
    public long f93840b = -1;

    /* JADX INFO: renamed from: c */
    public long f93841c = -1;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f93842d = null;

    /* JADX INFO: renamed from: e */
    public ArrayList<Integer> f93843e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public ArrayList<View> f93844f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ArrayList<String> f93845g = null;

    /* JADX INFO: renamed from: h */
    public ArrayList<Class<?>> f93846h = null;

    /* JADX INFO: renamed from: i */
    public ArrayList<Integer> f93847i = null;

    /* JADX INFO: renamed from: j */
    public ArrayList<View> f93848j = null;

    /* JADX INFO: renamed from: k */
    public ArrayList<Class<?>> f93849k = null;

    /* JADX INFO: renamed from: l */
    public ArrayList<String> f93850l = null;

    /* JADX INFO: renamed from: m */
    public ArrayList<Integer> f93851m = null;

    /* JADX INFO: renamed from: n */
    public ArrayList<View> f93852n = null;

    /* JADX INFO: renamed from: o */
    public ArrayList<Class<?>> f93853o = null;

    /* JADX INFO: renamed from: p */
    public C18401x f93854p = new C18401x();

    /* JADX INFO: renamed from: q */
    public C18401x f93855q = new C18401x();

    /* JADX INFO: renamed from: r */
    public C18398u f93856r = null;

    /* JADX INFO: renamed from: s */
    public int[] f93857s = f93825M;

    /* JADX INFO: renamed from: w */
    public boolean f93861w = false;

    /* JADX INFO: renamed from: x */
    public ArrayList<Animator> f93862x = new ArrayList<>();

    /* JADX INFO: renamed from: y */
    public Animator[] f93863y = f93824L;

    /* JADX INFO: renamed from: z */
    public int f93864z = 0;

    /* JADX INFO: renamed from: A */
    public boolean f93828A = false;

    /* JADX INFO: renamed from: B */
    public boolean f93829B = false;

    /* JADX INFO: renamed from: C */
    public AbstractC18382j f93830C = null;

    /* JADX INFO: renamed from: D */
    public ArrayList<h> f93831D = null;

    /* JADX INFO: renamed from: E */
    public ArrayList<Animator> f93832E = new ArrayList<>();

    /* JADX INFO: renamed from: H */
    public AbstractC18376g f93835H = f93826N;

    /* JADX INFO: renamed from: s5.j$a */
    public class a extends AbstractC18376g {
        @Override // p621s5.AbstractC18376g
        /* JADX INFO: renamed from: a */
        public Path mo89207a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: s5.j$b */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20363a f93865a;

        public b(C20363a c20363a) {
            this.f93865a = c20363a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f93865a.remove(animator);
            AbstractC18382j.this.f93862x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC18382j.this.f93862x.add(animator);
        }
    }

    /* JADX INFO: renamed from: s5.j$c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC18382j.this.m89268s();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: s5.j$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public View f93868a;

        /* JADX INFO: renamed from: b */
        public String f93869b;

        /* JADX INFO: renamed from: c */
        public C18400w f93870c;

        /* JADX INFO: renamed from: d */
        public WindowId f93871d;

        /* JADX INFO: renamed from: e */
        public AbstractC18382j f93872e;

        /* JADX INFO: renamed from: f */
        public Animator f93873f;

        public d(View view, String str, AbstractC18382j abstractC18382j, WindowId windowId, C18400w c18400w, Animator animator) {
            this.f93868a = view;
            this.f93869b = str;
            this.f93870c = c18400w;
            this.f93871d = windowId;
            this.f93872e = abstractC18382j;
            this.f93873f = animator;
        }
    }

    /* JADX INFO: renamed from: s5.j$e */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: s5.j$f */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static long m89276a(Animator animator) {
            return animator.getTotalDuration();
        }

        /* JADX INFO: renamed from: b */
        public static void m89277b(Animator animator, long j10) {
            ((AnimatorSet) animator).setCurrentPlayTime(j10);
        }
    }

    /* JADX INFO: renamed from: s5.j$g */
    public class g extends C18394q implements InterfaceC18397t, AbstractC13256b.r {

        /* JADX INFO: renamed from: d */
        public boolean f93877d;

        /* JADX INFO: renamed from: e */
        public boolean f93878e;

        /* JADX INFO: renamed from: f */
        public C13259e f93879f;

        /* JADX INFO: renamed from: i */
        public Runnable f93882i;

        /* JADX INFO: renamed from: a */
        public long f93874a = -1;

        /* JADX INFO: renamed from: b */
        public ArrayList<InterfaceC18587a<InterfaceC18397t>> f93875b = null;

        /* JADX INFO: renamed from: c */
        public ArrayList<InterfaceC18587a<InterfaceC18397t>> f93876c = null;

        /* JADX INFO: renamed from: g */
        public InterfaceC18587a<InterfaceC18397t>[] f93880g = null;

        /* JADX INFO: renamed from: h */
        public final C18402y f93881h = new C18402y();

        public g() {
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m89278n(g gVar, AbstractC13256b abstractC13256b, boolean z10, float f10, float f11) {
            if (z10) {
                gVar.getClass();
                return;
            }
            if (f10 >= 1.0f) {
                AbstractC18382j.this.m89239V(i.f93885b, false);
                return;
            }
            long jMo89281e = gVar.mo89281e();
            AbstractC18382j abstractC18382jM89316s0 = ((C18398u) AbstractC18382j.this).m89316s0(0);
            AbstractC18382j abstractC18382j = abstractC18382jM89316s0.f93830C;
            abstractC18382jM89316s0.f93830C = null;
            AbstractC18382j.this.mo89251f0(-1L, gVar.f93874a);
            AbstractC18382j.this.mo89251f0(jMo89281e, -1L);
            gVar.f93874a = jMo89281e;
            Runnable runnable = gVar.f93882i;
            if (runnable != null) {
                runnable.run();
            }
            AbstractC18382j.this.f93832E.clear();
            if (abstractC18382j != null) {
                abstractC18382j.m89239V(i.f93885b, true);
            }
        }

        @Override // p621s5.C18394q, p621s5.AbstractC18382j.h
        /* JADX INFO: renamed from: b */
        public void mo89176b(AbstractC18382j abstractC18382j) {
            this.f93878e = true;
        }

        @Override // p621s5.InterfaceC18397t
        /* JADX INFO: renamed from: c */
        public boolean mo89279c() {
            return this.f93877d;
        }

        @Override // p621s5.InterfaceC18397t
        /* JADX INFO: renamed from: d */
        public void mo89280d() {
            m89285p();
            this.f93879f.m71381s(mo89281e() + 1);
        }

        @Override // p621s5.InterfaceC18397t
        /* JADX INFO: renamed from: e */
        public long mo89281e() {
            return AbstractC18382j.this.m89228H();
        }

        @Override // p295e2.AbstractC13256b.r
        /* JADX INFO: renamed from: g */
        public void mo71378g(AbstractC13256b abstractC13256b, float f10, float f11) {
            long jMax = Math.max(-1L, Math.min(mo89281e() + 1, Math.round(f10)));
            AbstractC18382j.this.mo89251f0(jMax, this.f93874a);
            this.f93874a = jMax;
            m89284o();
        }

        @Override // p621s5.InterfaceC18397t
        /* JADX INFO: renamed from: h */
        public void mo89282h(long j10) {
            if (this.f93879f != null) {
                C18248r0.m88772a("setCurrentPlayTimeMillis() called after animation has been started");
                return;
            }
            if (j10 == this.f93874a || !mo89279c()) {
                return;
            }
            if (!this.f93878e) {
                if (j10 != 0 || this.f93874a <= 0) {
                    long jMo89281e = mo89281e();
                    if (j10 == jMo89281e && this.f93874a < jMo89281e) {
                        j10 = 1 + jMo89281e;
                    }
                } else {
                    j10 = -1;
                }
                long j11 = this.f93874a;
                if (j10 != j11) {
                    AbstractC18382j.this.mo89251f0(j10, j11);
                    this.f93874a = j10;
                }
            }
            m89284o();
            this.f93881h.m89328a(AnimationUtils.currentAnimationTimeMillis(), j10);
        }

        @Override // p621s5.InterfaceC18397t
        /* JADX INFO: renamed from: j */
        public void mo89283j(Runnable runnable) {
            this.f93882i = runnable;
            m89285p();
            this.f93879f.m71381s(LlmConfig.TEMPERATURE_MIN);
        }

        /* JADX INFO: renamed from: o */
        public final void m89284o() {
            ArrayList<InterfaceC18587a<InterfaceC18397t>> arrayList = this.f93876c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f93876c.size();
            if (this.f93880g == null) {
                this.f93880g = new InterfaceC18587a[size];
            }
            InterfaceC18587a<InterfaceC18397t>[] interfaceC18587aArr = (InterfaceC18587a[]) this.f93876c.toArray(this.f93880g);
            this.f93880g = null;
            for (int i10 = 0; i10 < size; i10++) {
                interfaceC18587aArr[i10].accept(this);
                interfaceC18587aArr[i10] = null;
            }
            this.f93880g = interfaceC18587aArr;
        }

        /* JADX INFO: renamed from: p */
        public final void m89285p() {
            if (this.f93879f != null) {
                return;
            }
            this.f93881h.m89328a(AnimationUtils.currentAnimationTimeMillis(), this.f93874a);
            this.f93879f = new C13259e(new C13258d());
            C13260f c13260f = new C13260f();
            c13260f.m71388d(1.0f);
            c13260f.m71390f(200.0f);
            this.f93879f.m71384v(c13260f);
            this.f93879f.m71341m(this.f93874a);
            this.f93879f.m71332c(this);
            this.f93879f.m71342n(this.f93881h.m89329b());
            this.f93879f.m71337i(mo89281e() + 1);
            this.f93879f.m71338j(-1.0f);
            this.f93879f.m71339k(4.0f);
            this.f93879f.m71331b(new AbstractC13256b.q() { // from class: s5.k
                @Override // p295e2.AbstractC13256b.q
                /* JADX INFO: renamed from: a */
                public final void mo71377a(AbstractC13256b abstractC13256b, boolean z10, float f10, float f11) {
                    AbstractC18382j.g.m89278n(this.f93890a, abstractC13256b, z10, f10, f11);
                }
            });
        }

        /* JADX INFO: renamed from: q */
        public void m89286q() {
            long j10 = mo89281e() == 0 ? 1L : 0L;
            AbstractC18382j.this.mo89251f0(j10, this.f93874a);
            this.f93874a = j10;
        }

        /* JADX INFO: renamed from: r */
        public void m89287r() {
            this.f93877d = true;
            ArrayList<InterfaceC18587a<InterfaceC18397t>> arrayList = this.f93875b;
            if (arrayList != null) {
                this.f93875b = null;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(this);
                }
            }
            m89284o();
        }
    }

    /* JADX INFO: renamed from: s5.j$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo89175a(AbstractC18382j abstractC18382j);

        /* JADX INFO: renamed from: b */
        void mo89176b(AbstractC18382j abstractC18382j);

        /* JADX INFO: renamed from: f */
        void mo89177f(AbstractC18382j abstractC18382j);

        /* JADX INFO: renamed from: i */
        default void mo89188i(AbstractC18382j abstractC18382j, boolean z10) {
            mo89177f(abstractC18382j);
        }

        /* JADX INFO: renamed from: k */
        void mo89178k(AbstractC18382j abstractC18382j);

        /* JADX INFO: renamed from: l */
        void mo89179l(AbstractC18382j abstractC18382j);

        /* JADX INFO: renamed from: m */
        default void m89288m(AbstractC18382j abstractC18382j, boolean z10) {
            mo89178k(abstractC18382j);
        }
    }

    /* JADX INFO: renamed from: s5.j$i */
    public interface i {

        /* JADX INFO: renamed from: a */
        public static final i f93884a = new i() { // from class: s5.l
            @Override // p621s5.AbstractC18382j.i
            /* JADX INFO: renamed from: a */
            public final void mo89292a(AbstractC18382j.h hVar, AbstractC18382j abstractC18382j, boolean z10) {
                hVar.mo89188i(abstractC18382j, z10);
            }
        };

        /* JADX INFO: renamed from: b */
        public static final i f93885b = new i() { // from class: s5.m
            @Override // p621s5.AbstractC18382j.i
            /* JADX INFO: renamed from: a */
            public final void mo89292a(AbstractC18382j.h hVar, AbstractC18382j abstractC18382j, boolean z10) {
                hVar.m89288m(abstractC18382j, z10);
            }
        };

        /* JADX INFO: renamed from: c */
        public static final i f93886c = new i() { // from class: s5.n
            @Override // p621s5.AbstractC18382j.i
            /* JADX INFO: renamed from: a */
            public final void mo89292a(AbstractC18382j.h hVar, AbstractC18382j abstractC18382j, boolean z10) {
                hVar.mo89176b(abstractC18382j);
            }
        };

        /* JADX INFO: renamed from: d */
        public static final i f93887d = new i() { // from class: s5.o
            @Override // p621s5.AbstractC18382j.i
            /* JADX INFO: renamed from: a */
            public final void mo89292a(AbstractC18382j.h hVar, AbstractC18382j abstractC18382j, boolean z10) {
                hVar.mo89175a(abstractC18382j);
            }
        };

        /* JADX INFO: renamed from: e */
        public static final i f93888e = new i() { // from class: s5.p
            @Override // p621s5.AbstractC18382j.i
            /* JADX INFO: renamed from: a */
            public final void mo89292a(AbstractC18382j.h hVar, AbstractC18382j abstractC18382j, boolean z10) {
                hVar.mo89179l(abstractC18382j);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo89292a(h hVar, AbstractC18382j abstractC18382j, boolean z10);
    }

    /* JADX INFO: renamed from: B */
    public static C20363a<Animator, d> m89217B() {
        C20363a<Animator, d> c20363a = f93827O.get();
        if (c20363a != null) {
            return c20363a;
        }
        C20363a<Animator, d> c20363a2 = new C20363a<>();
        f93827O.set(c20363a2);
        return c20363a2;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m89218O(C18400w c18400w, C18400w c18400w2, String str) {
        Object obj = c18400w.f93928a.get(str);
        Object obj2 = c18400w2.f93928a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: g */
    public static void m89221g(C18401x c18401x, View view, C18400w c18400w) {
        c18401x.f93931a.put(view, c18400w);
        int id2 = view.getId();
        if (id2 >= 0) {
            int iIndexOfKey = c18401x.f93932b.indexOfKey(id2);
            SparseArray<View> sparseArray = c18401x.f93932b;
            if (iIndexOfKey >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        String strM3970J = C0762c1.m3970J(view);
        if (strM3970J != null) {
            boolean zContainsKey = c18401x.f93934d.containsKey(strM3970J);
            C20363a<String, View> c20363a = c18401x.f93934d;
            if (zContainsKey) {
                c20363a.put(strM3970J, null);
            } else {
                c20363a.put(strM3970J, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c18401x.f93933c.m96025f(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c18401x.f93933c.m96028i(itemIdAtPosition, view);
                    return;
                }
                View viewM96024d = c18401x.f93933c.m96024d(itemIdAtPosition);
                if (viewM96024d != null) {
                    viewM96024d.setHasTransientState(false);
                    c18401x.f93933c.m96028i(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final AbstractC18382j m89222A() {
        C18398u c18398u = this.f93856r;
        return c18398u != null ? c18398u.m89222A() : this;
    }

    /* JADX INFO: renamed from: C */
    public long m89223C() {
        return this.f93840b;
    }

    /* JADX INFO: renamed from: D */
    public List<Integer> m89224D() {
        return this.f93843e;
    }

    /* JADX INFO: renamed from: E */
    public List<String> m89225E() {
        return this.f93845g;
    }

    /* JADX INFO: renamed from: F */
    public List<Class<?>> m89226F() {
        return this.f93846h;
    }

    /* JADX INFO: renamed from: G */
    public List<View> m89227G() {
        return this.f93844f;
    }

    /* JADX INFO: renamed from: H */
    public final long m89228H() {
        return this.f93836I;
    }

    /* JADX INFO: renamed from: I */
    public String[] mo89162I() {
        return null;
    }

    /* JADX INFO: renamed from: J */
    public C18400w m89229J(View view, boolean z10) {
        C18398u c18398u = this.f93856r;
        if (c18398u != null) {
            return c18398u.m89229J(view, z10);
        }
        return (z10 ? this.f93854p : this.f93855q).f93931a.get(view);
    }

    /* JADX INFO: renamed from: K */
    public boolean mo89230K() {
        return !this.f93862x.isEmpty();
    }

    /* JADX INFO: renamed from: L */
    public boolean mo89163L() {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public boolean mo89231M(C18400w c18400w, C18400w c18400w2) {
        if (c18400w != null && c18400w2 != null) {
            String[] strArrMo89162I = mo89162I();
            if (strArrMo89162I != null) {
                for (String str : strArrMo89162I) {
                    if (m89218O(c18400w, c18400w2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = c18400w.f93928a.keySet().iterator();
                while (it.hasNext()) {
                    if (m89218O(c18400w, c18400w2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public boolean m89232N(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f93847i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f93848j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f93849k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f93849k.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f93850l != null && C0762c1.m3970J(view) != null && this.f93850l.contains(C0762c1.m3970J(view))) {
            return false;
        }
        if ((this.f93843e.size() == 0 && this.f93844f.size() == 0 && (((arrayList = this.f93846h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f93845g) == null || arrayList2.isEmpty()))) || this.f93843e.contains(Integer.valueOf(id2)) || this.f93844f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f93845g;
        if (arrayList6 != null && arrayList6.contains(C0762c1.m3970J(view))) {
            return true;
        }
        if (this.f93846h != null) {
            for (int i11 = 0; i11 < this.f93846h.size(); i11++) {
                if (this.f93846h.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final void m89233P(C20363a<View, C18400w> c20363a, C20363a<View, C18400w> c20363a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View viewValueAt = sparseArray.valueAt(i10);
            if (viewValueAt != null && m89232N(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && m89232N(view)) {
                C18400w c18400w = c20363a.get(viewValueAt);
                C18400w c18400w2 = c20363a2.get(view);
                if (c18400w != null && c18400w2 != null) {
                    this.f93858t.add(c18400w);
                    this.f93859u.add(c18400w2);
                    c20363a.remove(viewValueAt);
                    c20363a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m89234Q(C20363a<View, C18400w> c20363a, C20363a<View, C18400w> c20363a2) {
        C18400w c18400wRemove;
        for (int size = c20363a.size() - 1; size >= 0; size--) {
            View viewM96046f = c20363a.m96046f(size);
            if (viewM96046f != null && m89232N(viewM96046f) && (c18400wRemove = c20363a2.remove(viewM96046f)) != null && m89232N(c18400wRemove.f93929b)) {
                this.f93858t.add(c20363a.mo74628j(size));
                this.f93859u.add(c18400wRemove);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m89235R(C20363a<View, C18400w> c20363a, C20363a<View, C18400w> c20363a2, C20371i<View> c20371i, C20371i<View> c20371i2) {
        View viewM96024d;
        int iM96031l = c20371i.m96031l();
        for (int i10 = 0; i10 < iM96031l; i10++) {
            View viewM96032m = c20371i.m96032m(i10);
            if (viewM96032m != null && m89232N(viewM96032m) && (viewM96024d = c20371i2.m96024d(c20371i.m96027h(i10))) != null && m89232N(viewM96024d)) {
                C18400w c18400w = c20363a.get(viewM96032m);
                C18400w c18400w2 = c20363a2.get(viewM96024d);
                if (c18400w != null && c18400w2 != null) {
                    this.f93858t.add(c18400w);
                    this.f93859u.add(c18400w2);
                    c20363a.remove(viewM96032m);
                    c20363a2.remove(viewM96024d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m89236S(C20363a<View, C18400w> c20363a, C20363a<View, C18400w> c20363a2, C20363a<String, View> c20363a3, C20363a<String, View> c20363a4) {
        View view;
        int size = c20363a3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View viewM96047l = c20363a3.m96047l(i10);
            if (viewM96047l != null && m89232N(viewM96047l) && (view = c20363a4.get(c20363a3.m96046f(i10))) != null && m89232N(view)) {
                C18400w c18400w = c20363a.get(viewM96047l);
                C18400w c18400w2 = c20363a2.get(view);
                if (c18400w != null && c18400w2 != null) {
                    this.f93858t.add(c18400w);
                    this.f93859u.add(c18400w2);
                    c20363a.remove(viewM96047l);
                    c20363a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m89237T(C18401x c18401x, C18401x c18401x2) {
        C20363a<View, C18400w> c20363a = new C20363a<>(c18401x.f93931a);
        C20363a<View, C18400w> c20363a2 = new C20363a<>(c18401x2.f93931a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f93857s;
            if (i10 >= iArr.length) {
                m89250f(c20363a, c20363a2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                m89234Q(c20363a, c20363a2);
            } else if (i11 == 2) {
                m89236S(c20363a, c20363a2, c18401x.f93934d, c18401x2.f93934d);
            } else if (i11 == 3) {
                m89233P(c20363a, c20363a2, c18401x.f93932b, c18401x2.f93932b);
            } else if (i11 == 4) {
                m89235R(c20363a, c20363a2, c18401x.f93933c, c18401x2.f93933c);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m89238U(AbstractC18382j abstractC18382j, i iVar, boolean z10) {
        AbstractC18382j abstractC18382j2 = this.f93830C;
        if (abstractC18382j2 != null) {
            abstractC18382j2.m89238U(abstractC18382j, iVar, z10);
        }
        ArrayList<h> arrayList = this.f93831D;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f93831D.size();
        h[] hVarArr = this.f93860v;
        if (hVarArr == null) {
            hVarArr = new h[size];
        }
        this.f93860v = null;
        h[] hVarArr2 = (h[]) this.f93831D.toArray(hVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            iVar.mo89292a(hVarArr2[i10], abstractC18382j, z10);
            hVarArr2[i10] = null;
        }
        this.f93860v = hVarArr2;
    }

    /* JADX INFO: renamed from: V */
    public void m89239V(i iVar, boolean z10) {
        m89238U(this, iVar, z10);
    }

    /* JADX INFO: renamed from: X */
    public void mo89240X(View view) {
        if (this.f93829B) {
            return;
        }
        int size = this.f93862x.size();
        Animator[] animatorArr = (Animator[]) this.f93862x.toArray(this.f93863y);
        this.f93863y = f93824L;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f93863y = animatorArr;
        m89239V(i.f93887d, false);
        this.f93828A = true;
    }

    /* JADX INFO: renamed from: Y */
    public void m89241Y(ViewGroup viewGroup) {
        d dVar;
        this.f93858t = new ArrayList<>();
        this.f93859u = new ArrayList<>();
        m89237T(this.f93854p, this.f93855q);
        C20363a<Animator, d> c20363aM89217B = m89217B();
        int size = c20363aM89217B.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animatorM96046f = c20363aM89217B.m96046f(i10);
            if (animatorM96046f != null && (dVar = c20363aM89217B.get(animatorM96046f)) != null && dVar.f93868a != null && windowId.equals(dVar.f93871d)) {
                C18400w c18400w = dVar.f93870c;
                View view = dVar.f93868a;
                C18400w c18400wM89229J = m89229J(view, true);
                C18400w c18400wM89272w = m89272w(view, true);
                if (c18400wM89229J == null && c18400wM89272w == null) {
                    c18400wM89272w = this.f93855q.f93931a.get(view);
                }
                if ((c18400wM89229J != null || c18400wM89272w != null) && dVar.f93872e.mo89231M(c18400w, c18400wM89272w)) {
                    AbstractC18382j abstractC18382j = dVar.f93872e;
                    if (abstractC18382j.m89222A().f93837J != null) {
                        animatorM96046f.cancel();
                        abstractC18382j.f93862x.remove(animatorM96046f);
                        c20363aM89217B.remove(animatorM96046f);
                        if (abstractC18382j.f93862x.size() == 0) {
                            abstractC18382j.m89239V(i.f93886c, false);
                            if (!abstractC18382j.f93829B) {
                                abstractC18382j.f93829B = true;
                                abstractC18382j.m89239V(i.f93885b, false);
                            }
                        }
                    } else if (animatorM96046f.isRunning() || animatorM96046f.isStarted()) {
                        animatorM96046f.cancel();
                    } else {
                        c20363aM89217B.remove(animatorM96046f);
                    }
                }
            }
        }
        mo89266q(viewGroup, this.f93854p, this.f93855q, this.f93858t, this.f93859u);
        if (this.f93837J == null) {
            mo89249e0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            mo89242Z();
            this.f93837J.m89286q();
            this.f93837J.m89287r();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void mo89242Z() {
        C20363a<Animator, d> c20363aM89217B = m89217B();
        this.f93836I = 0L;
        int i10 = 0;
        while (true) {
            int size = this.f93832E.size();
            ArrayList<Animator> arrayList = this.f93832E;
            if (i10 >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = arrayList.get(i10);
            d dVar = c20363aM89217B.get(animator);
            if (animator != null && dVar != null) {
                if (m89269t() >= 0) {
                    dVar.f93873f.setDuration(m89269t());
                }
                if (m89223C() >= 0) {
                    dVar.f93873f.setStartDelay(m89223C() + dVar.f93873f.getStartDelay());
                }
                if (m89271v() != null) {
                    dVar.f93873f.setInterpolator(m89271v());
                }
                this.f93862x.add(animator);
                this.f93836I = Math.max(this.f93836I, f.m89276a(animator));
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public AbstractC18382j mo89243a0(h hVar) {
        AbstractC18382j abstractC18382j;
        ArrayList<h> arrayList = this.f93831D;
        if (arrayList != null) {
            if (!arrayList.remove(hVar) && (abstractC18382j = this.f93830C) != null) {
                abstractC18382j.mo89243a0(hVar);
            }
            if (this.f93831D.size() == 0) {
                this.f93831D = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    public AbstractC18382j mo89244b0(View view) {
        this.f93844f.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC18382j mo89245c(h hVar) {
        if (this.f93831D == null) {
            this.f93831D = new ArrayList<>();
        }
        this.f93831D.add(hVar);
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    public void mo89246c0(View view) {
        if (this.f93828A) {
            if (!this.f93829B) {
                int size = this.f93862x.size();
                Animator[] animatorArr = (Animator[]) this.f93862x.toArray(this.f93863y);
                this.f93863y = f93824L;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f93863y = animatorArr;
                m89239V(i.f93888e, false);
            }
            this.f93828A = false;
        }
    }

    public void cancel() {
        int size = this.f93862x.size();
        Animator[] animatorArr = (Animator[]) this.f93862x.toArray(this.f93863y);
        this.f93863y = f93824L;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f93863y = animatorArr;
        m89239V(i.f93886c, false);
    }

    /* JADX INFO: renamed from: d */
    public AbstractC18382j mo89247d(View view) {
        this.f93844f.add(view);
        return this;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m89248d0(Animator animator, C20363a<Animator, d> c20363a) {
        if (animator != null) {
            animator.addListener(new b(c20363a));
            m89253h(animator);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void mo89249e0() {
        m89262m0();
        C20363a<Animator, d> c20363aM89217B = m89217B();
        for (Animator animator : this.f93832E) {
            if (c20363aM89217B.containsKey(animator)) {
                m89262m0();
                m89248d0(animator, c20363aM89217B);
            }
        }
        this.f93832E.clear();
        m89268s();
    }

    /* JADX INFO: renamed from: f */
    public final void m89250f(C20363a<View, C18400w> c20363a, C20363a<View, C18400w> c20363a2) {
        for (int i10 = 0; i10 < c20363a.size(); i10++) {
            C18400w c18400wM96047l = c20363a.m96047l(i10);
            if (m89232N(c18400wM96047l.f93929b)) {
                this.f93858t.add(c18400wM96047l);
                this.f93859u.add(null);
            }
        }
        for (int i11 = 0; i11 < c20363a2.size(); i11++) {
            C18400w c18400wM96047l2 = c20363a2.m96047l(i11);
            if (m89232N(c18400wM96047l2.f93929b)) {
                this.f93859u.add(c18400wM96047l2);
                this.f93858t.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void mo89251f0(long j10, long j11) {
        long jM89228H = m89228H();
        int i10 = 0;
        boolean z10 = j10 < j11;
        if ((j11 < 0 && j10 >= 0) || (j11 > jM89228H && j10 <= jM89228H)) {
            this.f93829B = false;
            m89239V(i.f93884a, z10);
        }
        int size = this.f93862x.size();
        Animator[] animatorArr = (Animator[]) this.f93862x.toArray(this.f93863y);
        this.f93863y = f93824L;
        while (i10 < size) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            f.m89277b(animator, Math.min(Math.max(0L, j10), f.m89276a(animator)));
            i10++;
            jM89228H = jM89228H;
        }
        long j12 = jM89228H;
        this.f93863y = animatorArr;
        if ((j10 <= j12 || j11 > j12) && (j10 >= 0 || j11 < 0)) {
            return;
        }
        if (j10 > j12) {
            this.f93829B = true;
        }
        m89239V(i.f93885b, z10);
    }

    /* JADX INFO: renamed from: g0 */
    public AbstractC18382j mo89252g0(long j10) {
        this.f93841c = j10;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m89253h(Animator animator) {
        if (animator == null) {
            m89268s();
            return;
        }
        if (m89269t() >= 0) {
            animator.setDuration(m89269t());
        }
        if (m89223C() >= 0) {
            animator.setStartDelay(m89223C() + animator.getStartDelay());
        }
        if (m89271v() != null) {
            animator.setInterpolator(m89271v());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: renamed from: h0 */
    public void mo89254h0(e eVar) {
        this.f93833F = eVar;
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo60761i(C18400w c18400w);

    /* JADX INFO: renamed from: i0 */
    public AbstractC18382j mo89255i0(TimeInterpolator timeInterpolator) {
        this.f93842d = timeInterpolator;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m89256j(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f93847i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList<View> arrayList2 = this.f93848j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f93849k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f93849k.get(i10).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C18400w c18400w = new C18400w(view);
                    if (z10) {
                        mo60762l(c18400w);
                    } else {
                        mo60761i(c18400w);
                    }
                    c18400w.f93930c.add(this);
                    mo89258k(c18400w);
                    if (z10) {
                        m89221g(this.f93854p, view, c18400w);
                    } else {
                        m89221g(this.f93855q, view, c18400w);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f93851m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList<View> arrayList5 = this.f93852n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f93853o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (this.f93853o.get(i11).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                m89256j(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void mo89257j0(AbstractC18376g abstractC18376g) {
        if (abstractC18376g == null) {
            this.f93835H = f93826N;
        } else {
            this.f93835H = abstractC18376g;
        }
    }

    /* JADX INFO: renamed from: k */
    public void mo89258k(C18400w c18400w) {
    }

    /* JADX INFO: renamed from: k0 */
    public void mo89259k0(AbstractC18396s abstractC18396s) {
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo60762l(C18400w c18400w);

    /* JADX INFO: renamed from: l0 */
    public AbstractC18382j mo89260l0(long j10) {
        this.f93840b = j10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public void m89261m(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C20363a<String, String> c20363a;
        m89263n(z10);
        if ((this.f93843e.size() > 0 || this.f93844f.size() > 0) && (((arrayList = this.f93845g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f93846h) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f93843e.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(this.f93843e.get(i10).intValue());
                if (viewFindViewById != null) {
                    C18400w c18400w = new C18400w(viewFindViewById);
                    if (z10) {
                        mo60762l(c18400w);
                    } else {
                        mo60761i(c18400w);
                    }
                    c18400w.f93930c.add(this);
                    mo89258k(c18400w);
                    if (z10) {
                        m89221g(this.f93854p, viewFindViewById, c18400w);
                    } else {
                        m89221g(this.f93855q, viewFindViewById, c18400w);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f93844f.size(); i11++) {
                View view = this.f93844f.get(i11);
                C18400w c18400w2 = new C18400w(view);
                if (z10) {
                    mo60762l(c18400w2);
                } else {
                    mo60761i(c18400w2);
                }
                c18400w2.f93930c.add(this);
                mo89258k(c18400w2);
                if (z10) {
                    m89221g(this.f93854p, view, c18400w2);
                } else {
                    m89221g(this.f93855q, view, c18400w2);
                }
            }
        } else {
            m89256j(viewGroup, z10);
        }
        if (z10 || (c20363a = this.f93834G) == null) {
            return;
        }
        int size = c20363a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add(this.f93854p.f93934d.remove(this.f93834G.m96046f(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f93854p.f93934d.put(this.f93834G.m96047l(i13), view2);
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m89262m0() {
        if (this.f93864z == 0) {
            m89239V(i.f93884a, false);
            this.f93829B = false;
        }
        this.f93864z++;
    }

    /* JADX INFO: renamed from: n */
    public void m89263n(boolean z10) {
        if (z10) {
            this.f93854p.f93931a.clear();
            this.f93854p.f93932b.clear();
            this.f93854p.f93933c.m96021a();
        } else {
            this.f93855q.f93931a.clear();
            this.f93855q.f93932b.clear();
            this.f93855q.f93933c.m96021a();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public String mo89264n0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f93841c != -1) {
            sb2.append("dur(");
            sb2.append(this.f93841c);
            sb2.append(") ");
        }
        if (this.f93840b != -1) {
            sb2.append("dly(");
            sb2.append(this.f93840b);
            sb2.append(") ");
        }
        if (this.f93842d != null) {
            sb2.append("interp(");
            sb2.append(this.f93842d);
            sb2.append(") ");
        }
        if (this.f93843e.size() > 0 || this.f93844f.size() > 0) {
            sb2.append("tgts(");
            if (this.f93843e.size() > 0) {
                for (int i10 = 0; i10 < this.f93843e.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f93843e.get(i10));
                }
            }
            if (this.f93844f.size() > 0) {
                for (int i11 = 0; i11 < this.f93844f.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f93844f.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // 
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC18382j clone() {
        try {
            AbstractC18382j abstractC18382j = (AbstractC18382j) super.clone();
            abstractC18382j.f93832E = new ArrayList<>();
            abstractC18382j.f93854p = new C18401x();
            abstractC18382j.f93855q = new C18401x();
            abstractC18382j.f93858t = null;
            abstractC18382j.f93859u = null;
            abstractC18382j.f93837J = null;
            abstractC18382j.f93830C = this;
            abstractC18382j.f93831D = null;
            return abstractC18382j;
        } catch (CloneNotSupportedException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public Animator mo60763p(ViewGroup viewGroup, C18400w c18400w, C18400w c18400w2) {
        return null;
    }

    /* JADX INFO: renamed from: q */
    public void mo89266q(ViewGroup viewGroup, C18401x c18401x, C18401x c18401x2, ArrayList<C18400w> arrayList, ArrayList<C18400w> arrayList2) {
        View view;
        C18400w c18400w;
        Animator animator;
        Animator animator2;
        AbstractC18382j abstractC18382j = this;
        C20363a<Animator, d> c20363aM89217B = m89217B();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z10 = abstractC18382j.m89222A().f93837J != null;
        for (int i10 = 0; i10 < size; i10++) {
            C18400w c18400w2 = arrayList.get(i10);
            C18400w c18400w3 = arrayList2.get(i10);
            if (c18400w2 != null && !c18400w2.f93930c.contains(abstractC18382j)) {
                c18400w2 = null;
            }
            if (c18400w3 != null && !c18400w3.f93930c.contains(abstractC18382j)) {
                c18400w3 = null;
            }
            if ((c18400w2 != null || c18400w3 != null) && (c18400w2 == null || c18400w3 == null || abstractC18382j.mo89231M(c18400w2, c18400w3))) {
                Animator animatorMo60763p = abstractC18382j.mo60763p(viewGroup, c18400w2, c18400w3);
                if (animatorMo60763p != null) {
                    if (c18400w3 != null) {
                        view = c18400w3.f93929b;
                        String[] strArrMo89162I = abstractC18382j.mo89162I();
                        if (strArrMo89162I != null && strArrMo89162I.length > 0) {
                            c18400w = new C18400w(view);
                            C18400w c18400w4 = c18401x2.f93931a.get(view);
                            if (c18400w4 != null) {
                                int i11 = 0;
                                while (i11 < strArrMo89162I.length) {
                                    Map<String, Object> map = c18400w.f93928a;
                                    String[] strArr = strArrMo89162I;
                                    String str = strArr[i11];
                                    map.put(str, c18400w4.f93928a.get(str));
                                    i11++;
                                    strArrMo89162I = strArr;
                                    animatorMo60763p = animatorMo60763p;
                                }
                            }
                            Animator animator3 = animatorMo60763p;
                            int size2 = c20363aM89217B.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    animator2 = animator3;
                                    break;
                                }
                                d dVar = c20363aM89217B.get(c20363aM89217B.m96046f(i12));
                                if (dVar.f93870c != null && dVar.f93868a == view && dVar.f93869b.equals(m89273x()) && dVar.f93870c.equals(c18400w)) {
                                    animator2 = null;
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            animator2 = animatorMo60763p;
                            c18400w = null;
                        }
                        animatorMo60763p = animator2;
                    } else {
                        view = c18400w2.f93929b;
                        c18400w = null;
                    }
                    View view2 = view;
                    if (animatorMo60763p != null) {
                        Animator animator4 = animatorMo60763p;
                        abstractC18382j = this;
                        d dVar2 = new d(view2, m89273x(), abstractC18382j, viewGroup.getWindowId(), c18400w, animator4);
                        if (z10) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator4);
                            animator = animatorSet;
                        } else {
                            animator = animator4;
                        }
                        c20363aM89217B.put(animator, dVar2);
                        abstractC18382j.f93832E.add(animator);
                    } else {
                        abstractC18382j = this;
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                d dVar3 = c20363aM89217B.get(abstractC18382j.f93832E.get(sparseIntArray.keyAt(i13)));
                dVar3.f93873f.setStartDelay((((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE) + dVar3.f93873f.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC18397t m89267r() {
        g gVar = new g();
        this.f93837J = gVar;
        mo89245c(gVar);
        return this.f93837J;
    }

    /* JADX INFO: renamed from: s */
    public void m89268s() {
        int i10 = this.f93864z - 1;
        this.f93864z = i10;
        if (i10 == 0) {
            m89239V(i.f93885b, false);
            for (int i11 = 0; i11 < this.f93854p.f93933c.m96031l(); i11++) {
                View viewM96032m = this.f93854p.f93933c.m96032m(i11);
                if (viewM96032m != null) {
                    viewM96032m.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f93855q.f93933c.m96031l(); i12++) {
                View viewM96032m2 = this.f93855q.f93933c.m96032m(i12);
                if (viewM96032m2 != null) {
                    viewM96032m2.setHasTransientState(false);
                }
            }
            this.f93829B = true;
        }
    }

    /* JADX INFO: renamed from: t */
    public long m89269t() {
        return this.f93841c;
    }

    public String toString() {
        return mo89264n0("");
    }

    /* JADX INFO: renamed from: u */
    public e m89270u() {
        return this.f93833F;
    }

    /* JADX INFO: renamed from: v */
    public TimeInterpolator m89271v() {
        return this.f93842d;
    }

    /* JADX INFO: renamed from: w */
    public C18400w m89272w(View view, boolean z10) {
        C18398u c18398u = this.f93856r;
        if (c18398u != null) {
            return c18398u.m89272w(view, z10);
        }
        ArrayList<C18400w> arrayList = z10 ? this.f93858t : this.f93859u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            C18400w c18400w = arrayList.get(i10);
            if (c18400w == null) {
                return null;
            }
            if (c18400w.f93929b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f93859u : this.f93858t).get(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public String m89273x() {
        return this.f93839a;
    }

    /* JADX INFO: renamed from: y */
    public AbstractC18376g m89274y() {
        return this.f93835H;
    }

    /* JADX INFO: renamed from: z */
    public AbstractC18396s m89275z() {
        return null;
    }
}
