package p678v9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.NoSuchPropertyException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.AbstractC0890e;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import androidx.recyclerview.widget.C1163h;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.C1181z;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1570a;
import com.baidu.p057b.C3582i;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15546l;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p011aa.C0172b;
import p614rp.C18237m;
import p650u5.InterfaceC18964a;
import p699w9.C19683a;
import p699w9.InterfaceC19684b;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.InterfaceC20227i;
import p752y9.InterfaceC20563a;
import p752y9.InterfaceC20564b;
import p752y9.InterfaceC20566d;
import p752y9.InterfaceC20567e;
import p752y9.InterfaceC20568f;
import p752y9.InterfaceC20569g;
import p765yn.C20771a0;
import p778z9.C21113a;
import p778z9.C21117e;
import p778z9.C21119g;
import p778z9.InterfaceC21114b;
import p778z9.InterfaceC21115c;
import p778z9.InterfaceC21118f;

/* JADX INFO: renamed from: v9.e */
/* JADX INFO: loaded from: classes3.dex */
public class C19275e extends RecyclerView.AbstractC1126h<a> {

    /* JADX INFO: renamed from: S */
    public static final c f97327S = new c(null);

    /* JADX INFO: renamed from: T */
    public static final InterfaceC20227i<Boolean> f97328T = C20228j.m95603a(b.f97365f);

    /* JADX INFO: renamed from: A */
    public final Map<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>> f97329A;

    /* JADX INFO: renamed from: B */
    public final HashMap<Integer, C20232n<InterfaceC16571p<a, Integer, C20221e0>, Boolean>> f97330B;

    /* JADX INFO: renamed from: C */
    public final HashMap<Integer, InterfaceC16571p<a, Integer, C20221e0>> f97331C;

    /* JADX INFO: renamed from: D */
    public C1167l f97332D;

    /* JADX INFO: renamed from: E */
    public long f97333E;

    /* JADX INFO: renamed from: F */
    public InterfaceC19684b f97334F;

    /* JADX INFO: renamed from: G */
    public int f97335G;

    /* JADX INFO: renamed from: H */
    public boolean f97336H;

    /* JADX INFO: renamed from: I */
    public boolean f97337I;

    /* JADX INFO: renamed from: J */
    public boolean f97338J;

    /* JADX INFO: renamed from: K */
    public List<? extends Object> f97339K;

    /* JADX INFO: renamed from: L */
    public List<? extends Object> f97340L;

    /* JADX INFO: renamed from: M */
    public List<Object> f97341M;

    /* JADX INFO: renamed from: N */
    public InterfaceC21114b f97342N;

    /* JADX INFO: renamed from: O */
    public final List<Integer> f97343O;

    /* JADX INFO: renamed from: P */
    public int f97344P;

    /* JADX INFO: renamed from: Q */
    public boolean f97345Q;

    /* JADX INFO: renamed from: R */
    public boolean f97346R;

    /* JADX INFO: renamed from: q */
    public RecyclerView f97347q;

    /* JADX INFO: renamed from: r */
    public List<InterfaceC21115c> f97348r = new ArrayList();

    /* JADX INFO: renamed from: s */
    public int f97349s;

    /* JADX INFO: renamed from: t */
    public InterfaceC16571p<? super a, ? super Integer, C20221e0> f97350t;

    /* JADX INFO: renamed from: u */
    public InterfaceC16567l<? super a, C20221e0> f97351u;

    /* JADX INFO: renamed from: v */
    public InterfaceC16571p<? super a, ? super List<Object>, C20221e0> f97352v;

    /* JADX INFO: renamed from: w */
    public InterfaceC16571p<? super a, ? super Integer, C20221e0> f97353w;

    /* JADX INFO: renamed from: x */
    public InterfaceC16571p<? super a, ? super Integer, C20221e0> f97354x;

    /* JADX INFO: renamed from: y */
    public Context f97355y;

    /* JADX INFO: renamed from: z */
    public final Map<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>> f97356z;

    /* JADX INFO: renamed from: v9.e$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<Boolean> {

        /* JADX INFO: renamed from: f */
        public static final b f97365f = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            boolean z10;
            try {
                AbstractC0890e abstractC0890e = C0892g.f3908a;
                z10 = true;
            } catch (Throwable unused) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    public C19275e() {
        C1570a c1570a = C1570a.f7203a;
        this.f97349s = c1570a.m8214d();
        this.f97356z = new LinkedHashMap();
        this.f97329A = new LinkedHashMap();
        this.f97330B = new HashMap<>();
        this.f97331C = new HashMap<>();
        this.f97332D = new C1167l(new C21113a());
        this.f97333E = c1570a.m8211a();
        this.f97334F = new C19683a(LlmConfig.TEMPERATURE_MIN, 1, null);
        this.f97335G = -1;
        this.f97336H = true;
        this.f97339K = new ArrayList();
        this.f97340L = new ArrayList();
        this.f97342N = InterfaceC21114b.f102620a;
        this.f97343O = new ArrayList();
        this.f97344P = -1;
        this.f97345Q = true;
        this.f97346R = true;
    }

    /* JADX INFO: renamed from: Y */
    public static final void m93024Y(C1163h.e eVar, C19275e c19275e, Runnable runnable) {
        eVar.getClass();
        c19275e.getClass();
        eVar.m6268c(c19275e);
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m93034m(C19275e c19275e, Object obj, int i10, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: addFooter");
            return;
        }
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        c19275e.m93065l(obj, i10, z10);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m93035o(C19275e c19275e, Object obj, int i10, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: addHeader");
            return;
        }
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        c19275e.m93066n(obj, i10, z10);
    }

    /* JADX INFO: renamed from: q */
    public static final void m93036q(C19275e c19275e) {
        c19275e.getClass();
        RecyclerView recyclerView = c19275e.f97347q;
        if (recyclerView == null) {
            return;
        }
        recyclerView.invalidateItemDecorations();
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m93037s(C19275e c19275e, boolean z10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: clearFooter");
            return;
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c19275e.m93068r(z10);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ List m93038u(C19275e c19275e, List list, Boolean bool, int i10, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: flat");
            return null;
        }
        if ((i11 & 2) != 0) {
            bool = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return c19275e.m93069t(list, bool, i10);
    }

    /* JADX INFO: renamed from: A */
    public final Map<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>> m93039A() {
        return this.f97329A;
    }

    /* JADX INFO: renamed from: B */
    public final <M> M m93040B(int i10) {
        if (m93049K(i10)) {
            return (M) this.f97339K.get(i10);
        }
        if (m93048J(i10)) {
            return (M) this.f97340L.get((i10 - m93073y()) - m93041C());
        }
        List<Object> listM93043E = m93043E();
        listM93043E.getClass();
        return (M) listM93043E.get(i10 - m93073y());
    }

    /* JADX INFO: renamed from: C */
    public final int m93041C() {
        List<Object> listM93043E = m93043E();
        if (listM93043E == null) {
            return 0;
        }
        return listM93043E.size();
    }

    /* JADX INFO: renamed from: D */
    public final int m93042D() {
        return this.f97349s;
    }

    /* JADX INFO: renamed from: E */
    public final List<Object> m93043E() {
        return this.f97341M;
    }

    /* JADX INFO: renamed from: F */
    public final List<InterfaceC21115c> m93044F() {
        return this.f97348r;
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceC21118f m93045G() {
        return null;
    }

    /* JADX INFO: renamed from: H */
    public final RecyclerView m93046H() {
        return this.f97347q;
    }

    /* JADX INFO: renamed from: I */
    public final Map<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>> m93047I() {
        return this.f97356z;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m93048J(int i10) {
        return m93071w() > 0 && i10 >= m93073y() + m93041C() && i10 < getItemCount();
    }

    /* JADX INFO: renamed from: K */
    public final boolean m93049K(int i10) {
        return m93073y() > 0 && i10 < m93073y();
    }

    /* JADX INFO: renamed from: L */
    public final boolean m93050L(int i10) {
        InterfaceC20567e interfaceC20567e = null;
        if (m93049K(i10)) {
            Object obj = m93074z().get(i10);
            interfaceC20567e = (InterfaceC20567e) (obj instanceof InterfaceC20567e ? obj : null);
        } else if (m93048J(i10)) {
            Object obj2 = m93072x().get((i10 - m93073y()) - m93041C());
            interfaceC20567e = (InterfaceC20567e) (obj2 instanceof InterfaceC20567e ? obj2 : null);
        } else {
            List<Object> listM93043E = m93043E();
            if (listM93043E != null) {
                Object objM97535a0 = C20771a0.m97535a0(listM93043E, i10 - m93073y());
                interfaceC20567e = (InterfaceC20567e) (objM97535a0 instanceof InterfaceC20567e ? objM97535a0 : null);
            }
        }
        return interfaceC20567e != null && interfaceC20567e.m96989a() && this.f97346R;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m93051M(int i10) {
        return (m93049K(i10) || m93048J(i10)) ? false : true;
    }

    /* JADX INFO: renamed from: N */
    public final void m93052N(InterfaceC16567l<? super a, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f97351u = interfaceC16567l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10) {
        aVar.getClass();
        aVar.m93079e(m93040B(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10, List<Object> list) {
        aVar.getClass();
        list.getClass();
        if (this.f97352v == null || list.isEmpty()) {
            super.onBindViewHolder(aVar, i10, list);
            return;
        }
        InterfaceC16571p<? super a, ? super List<Object>, C20221e0> interfaceC16571p = this.f97352v;
        if (interfaceC16571p == null) {
            return;
        }
        interfaceC16571p.invoke(aVar, list);
    }

    /* JADX INFO: renamed from: Q */
    public final void m93055Q(int i10, InterfaceC16571p<? super a, ? super Integer, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f97330B.put(Integer.valueOf(i10), new C20232n<>(interfaceC16571p, Boolean.FALSE));
    }

    /* JADX INFO: renamed from: R */
    public final void m93056R(int[] iArr, InterfaceC16571p<? super a, ? super Integer, C20221e0> interfaceC16571p) {
        iArr.getClass();
        interfaceC16571p.getClass();
        int length = iArr.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = iArr[i10];
            i10++;
            this.f97330B.put(Integer.valueOf(i11), new C20232n<>(interfaceC16571p, Boolean.FALSE));
        }
        this.f97353w = interfaceC16571p;
    }

    /* JADX INFO: renamed from: S */
    public final void m93057S(InterfaceC16571p<? super a, ? super Integer, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f97350t = interfaceC16571p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        AbstractC0901o abstractC0901oM4501a;
        a aVar;
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false);
        if (f97327S.m93090b()) {
            try {
                abstractC0901oM4501a = C0892g.m4501a(viewInflate);
            } catch (Throwable unused) {
                abstractC0901oM4501a = null;
            }
            if (abstractC0901oM4501a == null) {
                viewInflate.getClass();
                aVar = new a(this, viewInflate);
            } else {
                aVar = new a(this, abstractC0901oM4501a);
            }
        } else {
            viewInflate.getClass();
            aVar = new a(this, viewInflate);
        }
        C1181z.m6398a(aVar, i10);
        InterfaceC16571p<? super a, ? super Integer, C20221e0> interfaceC16571p = this.f97350t;
        if (interfaceC16571p != null) {
            interfaceC16571p.invoke(aVar, Integer.valueOf(i10));
        }
        return aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(a aVar) {
        aVar.getClass();
        int layoutPosition = aVar.getLayoutPosition();
        if (this.f97337I && (this.f97338J || this.f97335G < layoutPosition)) {
            InterfaceC19684b interfaceC19684b = this.f97334F;
            View view = aVar.itemView;
            view.getClass();
            interfaceC19684b.mo94161a(view);
            this.f97335G = layoutPosition;
        }
        Object objM93085n = aVar.m93085n();
        if (!(objM93085n instanceof InterfaceC20563a)) {
            objM93085n = null;
        }
        InterfaceC20563a interfaceC20563a = (InterfaceC20563a) objM93085n;
        if (interfaceC20563a == null) {
            return;
        }
        interfaceC20563a.m96982b(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(a aVar) {
        aVar.getClass();
        Object objM93085n = aVar.m93085n();
        if (!(objM93085n instanceof InterfaceC20563a)) {
            objM93085n = null;
        }
        InterfaceC20563a interfaceC20563a = (InterfaceC20563a) objM93085n;
        if (interfaceC20563a == null) {
            return;
        }
        interfaceC20563a.m96981a(aVar);
    }

    /* JADX INFO: renamed from: W */
    public final void m93061W(Object obj, boolean z10) {
        if (m93073y() == 0 || !this.f97339K.contains(obj)) {
            return;
        }
        int iIndexOf = this.f97339K.indexOf(obj);
        C15520o0.m79914c(this.f97339K).remove(obj);
        if (z10) {
            notifyItemRemoved(iIndexOf);
        } else {
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m93062X(List<? extends Object> list, boolean z10, final Runnable runnable) {
        List<? extends Object> list2;
        C19275e c19275e;
        List<Object> listM93038u;
        List<Object> list3 = this.f97341M;
        if (list instanceof ArrayList) {
            listM93038u = m93038u(this, list, null, 0, 6, null);
            list2 = list;
            c19275e = this;
        } else {
            list2 = list;
            if (list2 != null) {
                c19275e = this;
                listM93038u = m93038u(c19275e, C20771a0.m97517F0(list2), null, 0, 6, null);
            } else {
                c19275e = this;
                listM93038u = null;
            }
        }
        c19275e.f97341M = listM93038u;
        final C1163h.e eVarM6256c = C1163h.m6256c(new C21119g(list2, list3, c19275e.f97342N), z10);
        eVarM6256c.getClass();
        Looper mainLooper = Looper.getMainLooper();
        if (C15526s.m79938b(Looper.myLooper(), mainLooper)) {
            eVarM6256c.m6268c(this);
            if (runnable != null) {
                runnable.run();
            }
        } else {
            new Handler(mainLooper).post(new Runnable() { // from class: v9.a
                @Override // java.lang.Runnable
                public final void run() {
                    C19275e.m93024Y(eVarM6256c, this, runnable);
                }
            });
        }
        c19275e.f97343O.clear();
        if (!c19275e.f97336H) {
            c19275e.f97335G = getItemCount() - 1;
        } else {
            c19275e.f97335G = -1;
            c19275e.f97336H = false;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m93063Z(InterfaceC21114b interfaceC21114b) {
        interfaceC21114b.getClass();
        this.f97342N = interfaceC21114b;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* JADX INFO: renamed from: a0 */
    public final void m93064a0(List<? extends Object> list) {
        C19275e c19275e;
        List<Object> listM93038u;
        if (list instanceof ArrayList) {
            listM93038u = m93038u(this, list, null, 0, 6, null);
            c19275e = this;
        } else if (list != null) {
            c19275e = this;
            listM93038u = m93038u(c19275e, C20771a0.m97517F0(list), null, 0, 6, null);
        } else {
            c19275e = this;
            listM93038u = null;
        }
        c19275e.f97341M = listM93038u;
        notifyDataSetChanged();
        c19275e.f97343O.clear();
        if (!c19275e.f97336H) {
            c19275e.f97335G = getItemCount() - 1;
        } else {
            c19275e.f97335G = -1;
            c19275e.f97336H = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return m93073y() + m93041C() + m93071w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        InterfaceC20569g interfaceC20569g = null;
        if (m93049K(i10)) {
            Object obj = m93074z().get(i10);
            interfaceC20569g = (InterfaceC20569g) (obj instanceof InterfaceC20569g ? obj : null);
        } else if (m93048J(i10)) {
            Object obj2 = m93072x().get((i10 - m93073y()) - m93041C());
            interfaceC20569g = (InterfaceC20569g) (obj2 instanceof InterfaceC20569g ? obj2 : null);
        } else {
            List<Object> listM93043E = m93043E();
            if (listM93043E != null) {
                Object objM97535a0 = C20771a0.m97535a0(listM93043E, i10 - m93073y());
                interfaceC20569g = (InterfaceC20569g) (objM97535a0 instanceof InterfaceC20569g ? objM97535a0 : null);
            }
        }
        if (interfaceC20569g == null) {
            return -1L;
        }
        return interfaceC20569g.getItemId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        InterfaceC16571p<Object, Integer, Integer> value;
        InterfaceC16571p<Object, Integer, Integer> value2;
        Object objM93040B = m93040B(i10);
        Iterator<Map.Entry<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>>> it = this.f97356z.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            Map.Entry<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>> next = it.next();
            value = C0172b.m795a(next.getKey(), objM93040B) ? next.getValue() : null;
        } while (value == null);
        Integer numInvoke = value == null ? null : value.invoke(objM93040B, Integer.valueOf(i10));
        if (numInvoke != null) {
            return numInvoke.intValue();
        }
        Iterator<Map.Entry<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>>> it2 = this.f97329A.entrySet().iterator();
        do {
            if (!it2.hasNext()) {
                value2 = null;
                break;
            }
            Map.Entry<InterfaceC15546l, InterfaceC16571p<Object, Integer, Integer>> next2 = it2.next();
            value2 = C0172b.m796b(next2.getKey(), objM93040B) ? next2.getValue() : null;
        } while (value2 == null);
        Integer numInvoke2 = value2 != null ? value2.invoke(objM93040B, Integer.valueOf(i10)) : null;
        if (numInvoke2 != null) {
            return numInvoke2.intValue();
        }
        throw new NoSuchPropertyException("Please add item model type : addType<" + ((Object) objM93040B.getClass().getName()) + ">(R.layout.item)");
    }

    /* JADX INFO: renamed from: l */
    public final void m93065l(Object obj, int i10, boolean z10) {
        if (i10 == -1) {
            C15520o0.m79914c(this.f97340L).add(obj);
            if (z10) {
                notifyItemInserted(getItemCount());
            }
        } else if (i10 <= m93071w()) {
            C15520o0.m79914c(this.f97340L).add(i10, obj);
            if (z10) {
                notifyItemInserted(m93073y() + m93041C() + i10);
            }
        }
        if (z10) {
            return;
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: n */
    public final void m93066n(Object obj, int i10, boolean z10) {
        if (i10 == -1) {
            C15520o0.m79914c(this.f97339K).add(0, obj);
            if (z10) {
                notifyItemInserted(0);
            }
        } else if (i10 <= m93073y()) {
            C15520o0.m79914c(this.f97339K).add(i10, obj);
            if (z10) {
                notifyItemInserted(i10);
            }
        }
        if (z10) {
            return;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        recyclerView.getClass();
        this.f97347q = recyclerView;
        if (this.f97355y == null) {
            this.f97355y = recyclerView.getContext();
        }
        C1167l c1167l = this.f97332D;
        if (c1167l == null) {
            return;
        }
        c1167l.m6324d(recyclerView);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* JADX INFO: renamed from: p */
    public final void m93067p(List<? extends Object> list, boolean z10, int i10) {
        int size;
        C19275e c19275e;
        List<? extends Object> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        List<? extends Object> listM97517F0 = list instanceof ArrayList ? list : C20771a0.m97517F0(list2);
        if (m93043E() == null) {
            m93064a0(m93038u(this, listM97517F0, null, 0, 6, null));
            notifyDataSetChanged();
            return;
        }
        List<Object> listM93043E = m93043E();
        if (listM93043E != null && listM93043E.isEmpty()) {
            List<Object> listM93043E2 = m93043E();
            if (!C15520o0.m79923l(listM93043E2)) {
                listM93043E2 = null;
            }
            if (listM93043E2 == null) {
                return;
            }
            listM93043E2.addAll(m93038u(this, listM97517F0, null, 0, 6, null));
            notifyDataSetChanged();
            return;
        }
        List<Object> listM93043E3 = m93043E();
        if (listM93043E3 == null) {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
            return;
        }
        List listM79914c = C15520o0.m79914c(listM93043E3);
        int iM93073y = m93073y();
        if (i10 == -1 || listM79914c.size() < i10) {
            size = listM79914c.size() + iM93073y;
            c19275e = this;
            listM79914c.addAll(m93038u(c19275e, listM97517F0, null, 0, 6, null));
        } else {
            if (!this.f97343O.isEmpty()) {
                int size2 = list.size();
                ListIterator<Integer> listIterator = this.f97343O.listIterator();
                while (listIterator.hasNext()) {
                    listIterator.set(Integer.valueOf(listIterator.next().intValue() + size2));
                }
            }
            size = iM93073y + i10;
            listM79914c.addAll(i10, m93038u(this, listM97517F0, null, 0, 6, null));
            c19275e = this;
        }
        if (!z10) {
            notifyDataSetChanged();
            return;
        }
        notifyItemRangeInserted(size, listM97517F0.size());
        RecyclerView recyclerView = c19275e.f97347q;
        if (recyclerView == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: v9.b
            @Override // java.lang.Runnable
            public final void run() {
                C19275e.m93036q(this.f97320a);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public final void m93068r(boolean z10) {
        if (this.f97340L.isEmpty()) {
            return;
        }
        int iM93071w = m93071w();
        C15520o0.m79914c(this.f97340L).clear();
        if (z10) {
            notifyItemRangeRemoved(m93073y() + m93041C(), getItemCount() + iM93071w);
        } else {
            notifyDataSetChanged();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX INFO: renamed from: t */
    public final List<Object> m93069t(List<Object> list, Boolean bool, int i10) {
        int i11;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            int i12 = 0;
            List<Object> list2 = null;
            for (Object obj : arrayList) {
                if (list2 != null) {
                    List<Object> list3 = list;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (obj == it.next()) {
                                }
                            }
                        }
                    }
                }
                list.add(obj);
                if (obj instanceof InterfaceC20566d) {
                    InterfaceC20566d interfaceC20566d = (InterfaceC20566d) obj;
                    interfaceC20566d.m96985a(i12);
                    if (bool == null || i10 == 0) {
                        i11 = i10;
                    } else {
                        interfaceC20566d.m96987c(bool.booleanValue());
                        if (i10 > 0) {
                            i11 = i10 - 1;
                        } else {
                            i11 = i10;
                        }
                    }
                    List<Object> listM96988d = interfaceC20566d.m96988d();
                    if (listM96988d != null) {
                        List<Object> list4 = listM96988d;
                        if (!list4.isEmpty() && (interfaceC20566d.m96986b() || (i10 != 0 && bool != null))) {
                            list.addAll(m93069t(C20771a0.m97517F0(list4), bool, i11));
                        }
                    }
                    list2 = listM96988d;
                } else {
                    list2 = null;
                }
                i12++;
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: v */
    public final long m93070v() {
        return this.f97333E;
    }

    /* JADX INFO: renamed from: w */
    public final int m93071w() {
        return this.f97340L.size();
    }

    /* JADX INFO: renamed from: x */
    public final List<Object> m93072x() {
        return this.f97340L;
    }

    /* JADX INFO: renamed from: y */
    public final int m93073y() {
        return this.f97339K.size();
    }

    /* JADX INFO: renamed from: z */
    public final List<Object> m93074z() {
        return this.f97339K;
    }

    /* JADX INFO: renamed from: v9.e$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final boolean m93090b() {
            return ((Boolean) C19275e.f97328T.getValue()).booleanValue();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: v9.e$a */
    public final class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public Context f97357G;

        /* JADX INFO: renamed from: H */
        public final C19275e f97358H;

        /* JADX INFO: renamed from: I */
        public Object f97359I;

        /* JADX INFO: renamed from: J */
        public InterfaceC18964a f97360J;

        /* JADX INFO: renamed from: K */
        public final /* synthetic */ C19275e f97361K;

        /* JADX INFO: renamed from: v9.e$a$a, reason: collision with other inner class name */
        public static final class C21783a extends AbstractC15528u implements InterfaceC16567l<View, C20221e0> {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Map.Entry<Integer, C20232n<InterfaceC16571p<a, Integer, C20221e0>, Boolean>> f97362f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C19275e f97363g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ a f97364h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21783a(Map.Entry<Integer, C20232n<InterfaceC16571p<a, Integer, C20221e0>, Boolean>> entry, C19275e c19275e, a aVar) {
                super(1);
                this.f97362f = entry;
                this.f97363g = c19275e;
                this.f97364h = aVar;
            }

            /* JADX INFO: renamed from: b */
            public final void m93087b(View view) {
                view.getClass();
                InterfaceC16571p<a, Integer, C20221e0> interfaceC16571pM95608c = this.f97362f.getValue().m95608c();
                if (interfaceC16571pM95608c == null) {
                    interfaceC16571pM95608c = this.f97363g.f97353w;
                }
                if (interfaceC16571pM95608c == null) {
                    return;
                }
                interfaceC16571pM95608c.invoke(this.f97364h, Integer.valueOf(view.getId()));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ C20221e0 invoke(View view) {
                m93087b(view);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19275e c19275e, AbstractC0901o abstractC0901o) {
            super(abstractC0901o.m4557s());
            c19275e.getClass();
            abstractC0901o.getClass();
            this.f97361K = c19275e;
            Context context = c19275e.f97355y;
            context.getClass();
            this.f97357G = context;
            this.f97358H = c19275e;
            for (final Map.Entry entry : c19275e.f97330B.entrySet()) {
                View viewFindViewById = this.itemView.findViewById(((Number) entry.getKey()).intValue());
                if (viewFindViewById != null) {
                    boolean zBooleanValue = ((Boolean) ((C20232n) entry.getValue()).m95609d()).booleanValue();
                    final C19275e c19275e2 = this.f97361K;
                    if (zBooleanValue) {
                        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: v9.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                C19275e.a.m93077c(entry, c19275e2, this, view);
                            }
                        });
                    } else {
                        C21117e.m98637a(viewFindViewById, c19275e2.m93070v(), new C21783a(entry, this.f97361K, this));
                    }
                }
            }
            for (final Map.Entry entry2 : this.f97361K.f97331C.entrySet()) {
                View viewFindViewById2 = this.itemView.findViewById(((Number) entry2.getKey()).intValue());
                if (viewFindViewById2 != null) {
                    final C19275e c19275e3 = this.f97361K;
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: v9.d
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return C19275e.a.m93078d(entry2, c19275e3, this, view);
                        }
                    });
                }
            }
            this.f97360J = abstractC0901o;
        }

        /* JADX INFO: renamed from: c */
        public static final void m93077c(Map.Entry entry, C19275e c19275e, a aVar, View view) {
            entry.getClass();
            c19275e.getClass();
            aVar.getClass();
            InterfaceC16571p interfaceC16571p = (InterfaceC16571p) ((C20232n) entry.getValue()).m95608c();
            if (interfaceC16571p == null) {
                interfaceC16571p = c19275e.f97353w;
            }
            if (interfaceC16571p == null) {
                return;
            }
            interfaceC16571p.invoke(aVar, Integer.valueOf(view.getId()));
        }

        /* JADX INFO: renamed from: d */
        public static final boolean m93078d(Map.Entry entry, C19275e c19275e, a aVar, View view) {
            entry.getClass();
            c19275e.getClass();
            aVar.getClass();
            InterfaceC16571p interfaceC16571p = (InterfaceC16571p) entry.getValue();
            if (interfaceC16571p == null) {
                interfaceC16571p = c19275e.f97354x;
            }
            if (interfaceC16571p == null) {
                return true;
            }
            interfaceC16571p.invoke(aVar, Integer.valueOf(view.getId()));
            return true;
        }

        /* JADX INFO: renamed from: e */
        public final void m93079e(Object obj) {
            obj.getClass();
            this.f97359I = obj;
            List<InterfaceC21115c> listM93044F = this.f97361K.m93044F();
            C19275e c19275e = this.f97361K;
            for (InterfaceC21115c interfaceC21115c : listM93044F) {
                RecyclerView recyclerViewM93046H = c19275e.m93046H();
                recyclerViewM93046H.getClass();
                interfaceC21115c.m98634a(recyclerViewM93046H, m93081j(), this, getAdapterPosition());
            }
            if (obj instanceof InterfaceC20568f) {
                ((InterfaceC20568f) obj).m96990a(m93083l());
            }
            if (obj instanceof InterfaceC20564b) {
                ((InterfaceC20564b) obj).m96983a(this);
            }
            InterfaceC16567l interfaceC16567l = this.f97361K.f97351u;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(this);
            }
            InterfaceC18964a interfaceC18964a = this.f97360J;
            if (C19275e.f97327S.m93090b() && (interfaceC18964a instanceof AbstractC0901o)) {
                try {
                    ((AbstractC0901o) interfaceC18964a).mo4549J(this.f97361K.m93042D(), obj);
                    ((AbstractC0901o) interfaceC18964a).m4556n();
                } catch (Exception e10) {
                    Log.e(a.class.getSimpleName(), "DataBinding type mismatch (" + ((Object) this.f97357G.getResources().getResourceEntryName(getItemViewType())) + ".xml:1)", e10);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final <V extends View> V m93080f(int i10) {
            return (V) this.itemView.findViewById(i10);
        }

        /* JADX INFO: renamed from: j */
        public final C19275e m93081j() {
            return this.f97358H;
        }

        /* JADX INFO: renamed from: k */
        public final <M> M m93082k() {
            return (M) m93085n();
        }

        /* JADX INFO: renamed from: l */
        public final int m93083l() {
            return getLayoutPosition() - this.f97361K.m93073y();
        }

        /* JADX INFO: renamed from: m */
        public final InterfaceC18964a m93084m() {
            return this.f97360J;
        }

        /* JADX INFO: renamed from: n */
        public final Object m93085n() {
            Object obj = this.f97359I;
            if (obj != null) {
                return obj;
            }
            C15526s.m79949m("_data");
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: o */
        public final void m93086o(InterfaceC18964a interfaceC18964a) {
            this.f97360J = interfaceC18964a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19275e c19275e, View view) {
            super(view);
            c19275e.getClass();
            view.getClass();
            this.f97361K = c19275e;
            Context context = c19275e.f97355y;
            context.getClass();
            this.f97357G = context;
            this.f97358H = c19275e;
            for (final Map.Entry entry : c19275e.f97330B.entrySet()) {
                View viewFindViewById = this.itemView.findViewById(((Number) entry.getKey()).intValue());
                if (viewFindViewById != null) {
                    boolean zBooleanValue = ((Boolean) ((C20232n) entry.getValue()).m95609d()).booleanValue();
                    final C19275e c19275e2 = this.f97361K;
                    if (zBooleanValue) {
                        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: v9.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                C19275e.a.m93077c(entry, c19275e2, this, view2);
                            }
                        });
                    } else {
                        C21117e.m98637a(viewFindViewById, c19275e2.m93070v(), new C21783a(entry, this.f97361K, this));
                    }
                }
            }
            for (final Map.Entry entry2 : this.f97361K.f97331C.entrySet()) {
                View viewFindViewById2 = this.itemView.findViewById(((Number) entry2.getKey()).intValue());
                if (viewFindViewById2 != null) {
                    final C19275e c19275e3 = this.f97361K;
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: v9.d
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            return C19275e.a.m93078d(entry2, c19275e3, this, view2);
                        }
                    });
                }
            }
        }
    }
}
