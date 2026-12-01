package id;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kg.AbstractC15387p;
import kg.AbstractC15400v0;
import kg.AbstractC15407z;
import ng.C16475f;
import p456ld.C15678a;
import p456ld.C15682c;
import p456ld.C15703m0;
import p603rc.C18077o0;
import p603rc.C18081q0;
import p603rc.InterfaceC18082r;
import p640tb.AbstractC18809l3;
import p640tb.C18759b3;
import p640tb.C18822o1;
import p640tb.C18835r;
import p640tb.InterfaceC18754a3;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: id.l */
/* JADX INFO: loaded from: classes3.dex */
public class C14598l extends AbstractC14605s {

    /* JADX INFO: renamed from: f */
    public static final AbstractC15400v0<Integer> f79874f = AbstractC15400v0.m79693b(new Comparator() { // from class: id.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C14598l.m75959p((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: g */
    public static final AbstractC15400v0<Integer> f79875g = AbstractC15400v0.m79693b(new Comparator() { // from class: id.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C14598l.m75958o((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    public final InterfaceC14603q.b f79876d;

    /* JADX INFO: renamed from: e */
    public final AtomicReference<d> f79877e;

    /* JADX INFO: renamed from: id.l$b */
    public static final class b extends h<b> implements Comparable<b> {

        /* JADX INFO: renamed from: e */
        public final int f79878e;

        /* JADX INFO: renamed from: f */
        public final boolean f79879f;

        /* JADX INFO: renamed from: g */
        public final String f79880g;

        /* JADX INFO: renamed from: h */
        public final d f79881h;

        /* JADX INFO: renamed from: i */
        public final boolean f79882i;

        /* JADX INFO: renamed from: j */
        public final int f79883j;

        /* JADX INFO: renamed from: k */
        public final int f79884k;

        /* JADX INFO: renamed from: l */
        public final int f79885l;

        /* JADX INFO: renamed from: m */
        public final boolean f79886m;

        /* JADX INFO: renamed from: n */
        public final int f79887n;

        /* JADX INFO: renamed from: o */
        public final int f79888o;

        /* JADX INFO: renamed from: p */
        public final boolean f79889p;

        /* JADX INFO: renamed from: q */
        public final int f79890q;

        /* JADX INFO: renamed from: r */
        public final int f79891r;

        /* JADX INFO: renamed from: s */
        public final int f79892s;

        /* JADX INFO: renamed from: t */
        public final int f79893t;

        /* JADX INFO: renamed from: u */
        public final boolean f79894u;

        /* JADX INFO: renamed from: v */
        public final boolean f79895v;

        public b(int i10, C18077o0 c18077o0, int i11, d dVar, int i12, boolean z10) {
            int i13;
            int iM75967z;
            int iM75967z2;
            super(i10, c18077o0, i11);
            this.f79881h = dVar;
            this.f79880g = C14598l.m75955L(this.f79948d.f95605c);
            this.f79882i = C14598l.m75953I(i12, false);
            int i14 = 0;
            while (true) {
                i13 = Integer.MAX_VALUE;
                if (i14 >= dVar.f80002n.size()) {
                    iM75967z = 0;
                    i14 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM75967z = C14598l.m75967z(this.f79948d, dVar.f80002n.get(i14), false);
                    if (iM75967z > 0) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.f79884k = i14;
            this.f79883j = iM75967z;
            this.f79885l = C14598l.m75951E(this.f79948d.f95607e, dVar.f80003o);
            C18822o1 c18822o1 = this.f79948d;
            int i15 = c18822o1.f95607e;
            this.f79886m = i15 == 0 || (i15 & 1) != 0;
            this.f79889p = (c18822o1.f95606d & 1) != 0;
            int i16 = c18822o1.f95627y;
            this.f79890q = i16;
            this.f79891r = c18822o1.f95628z;
            int i17 = c18822o1.f95610h;
            this.f79892s = i17;
            this.f79879f = (i17 == -1 || i17 <= dVar.f80005q) && (i16 == -1 || i16 <= dVar.f80004p);
            String[] strArrM80621c0 = C15703m0.m80621c0();
            int i18 = 0;
            while (true) {
                if (i18 >= strArrM80621c0.length) {
                    iM75967z2 = 0;
                    i18 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM75967z2 = C14598l.m75967z(this.f79948d, strArrM80621c0[i18], false);
                    if (iM75967z2 > 0) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            this.f79887n = i18;
            this.f79888o = iM75967z2;
            for (int i19 = 0; i19 < dVar.f80006r.size(); i19++) {
                String str = this.f79948d.f95614l;
                if (str != null && str.equals(dVar.f80006r.get(i19))) {
                    i13 = i19;
                    break;
                }
            }
            this.f79893t = i13;
            this.f79894u = InterfaceC18754a3.m90924j(i12) == 128;
            this.f79895v = InterfaceC18754a3.m90929s(i12) == 64;
            this.f79878e = m75988f(i12, z10);
        }

        /* JADX INFO: renamed from: c */
        public static int m75983c(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        /* JADX INFO: renamed from: e */
        public static AbstractC15407z<b> m75984e(int i10, C18077o0 c18077o0, d dVar, int[] iArr, boolean z10) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i11 = 0; i11 < c18077o0.f92957a; i11++) {
                aVarM79731s.mo79454a(new b(i10, c18077o0, i11, dVar, iArr[i11], z10));
            }
            return aVarM79731s.m79747m();
        }

        @Override // id.C14598l.h
        /* JADX INFO: renamed from: a */
        public int mo75985a() {
            return this.f79878e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            AbstractC15400v0 abstractC15400v0Mo79372g = (this.f79879f && this.f79882i) ? C14598l.f79874f : C14598l.f79874f.mo79372g();
            AbstractC15387p abstractC15387pMo79658f = AbstractC15387p.m79655j().mo79659g(this.f79882i, bVar.f79882i).mo79658f(Integer.valueOf(this.f79884k), Integer.valueOf(bVar.f79884k), AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f79883j, bVar.f79883j).mo79656d(this.f79885l, bVar.f79885l).mo79659g(this.f79889p, bVar.f79889p).mo79659g(this.f79886m, bVar.f79886m).mo79658f(Integer.valueOf(this.f79887n), Integer.valueOf(bVar.f79887n), AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f79888o, bVar.f79888o).mo79659g(this.f79879f, bVar.f79879f).mo79658f(Integer.valueOf(this.f79893t), Integer.valueOf(bVar.f79893t), AbstractC15400v0.m79694d().mo79372g()).mo79658f(Integer.valueOf(this.f79892s), Integer.valueOf(bVar.f79892s), this.f79881h.f80010v ? C14598l.f79874f.mo79372g() : C14598l.f79875g).mo79659g(this.f79894u, bVar.f79894u).mo79659g(this.f79895v, bVar.f79895v).mo79658f(Integer.valueOf(this.f79890q), Integer.valueOf(bVar.f79890q), abstractC15400v0Mo79372g).mo79658f(Integer.valueOf(this.f79891r), Integer.valueOf(bVar.f79891r), abstractC15400v0Mo79372g);
            Integer numValueOf = Integer.valueOf(this.f79892s);
            Integer numValueOf2 = Integer.valueOf(bVar.f79892s);
            if (!C15703m0.m80620c(this.f79880g, bVar.f79880g)) {
                abstractC15400v0Mo79372g = C14598l.f79875g;
            }
            return abstractC15387pMo79658f.mo79658f(numValueOf, numValueOf2, abstractC15400v0Mo79372g).mo79661i();
        }

        /* JADX INFO: renamed from: f */
        public final int m75988f(int i10, boolean z10) {
            if (!C14598l.m75953I(i10, this.f79881h.f79911M)) {
                return 0;
            }
            if (!this.f79879f && !this.f79881h.f79906H) {
                return 0;
            }
            if (!C14598l.m75953I(i10, false) || !this.f79879f || this.f79948d.f95610h == -1) {
                return 1;
            }
            d dVar = this.f79881h;
            if (dVar.f80011w || dVar.f80010v) {
                return 1;
            }
            return (dVar.f79913O || !z10) ? 2 : 1;
        }

        @Override // id.C14598l.h
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean mo75986b(b bVar) {
            int i10;
            String str;
            int i11;
            d dVar = this.f79881h;
            if (!dVar.f79909K && ((i11 = this.f79948d.f95627y) == -1 || i11 != bVar.f79948d.f95627y)) {
                return false;
            }
            if (!dVar.f79907I && ((str = this.f79948d.f95614l) == null || !TextUtils.equals(str, bVar.f79948d.f95614l))) {
                return false;
            }
            d dVar2 = this.f79881h;
            if (!dVar2.f79908J && ((i10 = this.f79948d.f95628z) == -1 || i10 != bVar.f79948d.f95628z)) {
                return false;
            }
            if (dVar2.f79910L) {
                return true;
            }
            return this.f79894u == bVar.f79894u && this.f79895v == bVar.f79895v;
        }
    }

    /* JADX INFO: renamed from: id.l$c */
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a */
        public final boolean f79896a;

        /* JADX INFO: renamed from: b */
        public final boolean f79897b;

        public c(C18822o1 c18822o1, int i10) {
            this.f79896a = (c18822o1.f95606d & 1) != 0;
            this.f79897b = C14598l.m75953I(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return AbstractC15387p.m79655j().mo79659g(this.f79897b, cVar.f79897b).mo79659g(this.f79896a, cVar.f79896a).mo79661i();
        }
    }

    /* JADX INFO: renamed from: id.l$d */
    public static final class d extends C14612z implements InterfaceC18790i {

        /* JADX INFO: renamed from: R */
        public static final d f79898R;

        /* JADX INFO: renamed from: S */
        @Deprecated
        public static final d f79899S;

        /* JADX INFO: renamed from: T */
        public static final InterfaceC18790i.a<d> f79900T;

        /* JADX INFO: renamed from: C */
        public final int f79901C;

        /* JADX INFO: renamed from: D */
        public final boolean f79902D;

        /* JADX INFO: renamed from: E */
        public final boolean f79903E;

        /* JADX INFO: renamed from: F */
        public final boolean f79904F;

        /* JADX INFO: renamed from: G */
        public final boolean f79905G;

        /* JADX INFO: renamed from: H */
        public final boolean f79906H;

        /* JADX INFO: renamed from: I */
        public final boolean f79907I;

        /* JADX INFO: renamed from: J */
        public final boolean f79908J;

        /* JADX INFO: renamed from: K */
        public final boolean f79909K;

        /* JADX INFO: renamed from: L */
        public final boolean f79910L;

        /* JADX INFO: renamed from: M */
        public final boolean f79911M;

        /* JADX INFO: renamed from: N */
        public final boolean f79912N;

        /* JADX INFO: renamed from: O */
        public final boolean f79913O;

        /* JADX INFO: renamed from: P */
        public final SparseArray<Map<C18081q0, f>> f79914P;

        /* JADX INFO: renamed from: Q */
        public final SparseBooleanArray f79915Q;

        static {
            d dVarMo76050z = new e().mo76050z();
            f79898R = dVarMo76050z;
            f79899S = dVarMo76050z;
            f79900T = new InterfaceC18790i.a() { // from class: id.m
                @Override // p640tb.InterfaceC18790i.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC18790i mo76066a(Bundle bundle) {
                    return new C14598l.e(bundle).mo76050z();
                }
            };
        }

        public d(e eVar) {
            super(eVar);
            this.f79902D = eVar.f79930z;
            this.f79903E = eVar.f79916A;
            this.f79904F = eVar.f79917B;
            this.f79905G = eVar.f79918C;
            this.f79906H = eVar.f79919D;
            this.f79907I = eVar.f79920E;
            this.f79908J = eVar.f79921F;
            this.f79909K = eVar.f79922G;
            this.f79910L = eVar.f79923H;
            this.f79901C = eVar.f79924I;
            this.f79911M = eVar.f79925J;
            this.f79912N = eVar.f79926K;
            this.f79913O = eVar.f79927L;
            this.f79914P = eVar.f79928M;
            this.f79915Q = eVar.f79929N;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static String m75991d(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: i */
        public static boolean m75996i(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: j */
        public static boolean m75997j(SparseArray<Map<C18081q0, f>> sparseArray, SparseArray<Map<C18081q0, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !m75998k(sparseArray.valueAt(i10), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: k */
        public static boolean m75998k(Map<C18081q0, f> map, Map<C18081q0, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C18081q0, f> entry : map.entrySet()) {
                C18081q0 key = entry.getKey();
                if (!map2.containsKey(key) || !C15703m0.m80620c(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: m */
        public static d m75999m(Context context) {
            return new e(context).mo76050z();
        }

        @Override // id.C14612z
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (super.equals(dVar) && this.f79902D == dVar.f79902D && this.f79903E == dVar.f79903E && this.f79904F == dVar.f79904F && this.f79905G == dVar.f79905G && this.f79906H == dVar.f79906H && this.f79907I == dVar.f79907I && this.f79908J == dVar.f79908J && this.f79909K == dVar.f79909K && this.f79910L == dVar.f79910L && this.f79901C == dVar.f79901C && this.f79911M == dVar.f79911M && this.f79912N == dVar.f79912N && this.f79913O == dVar.f79913O && m75996i(this.f79915Q, dVar.f79915Q) && m75997j(this.f79914P, dVar.f79914P)) {
                    return true;
                }
            }
            return false;
        }

        @Override // id.C14612z
        public int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f79902D ? 1 : 0)) * 31) + (this.f79903E ? 1 : 0)) * 31) + (this.f79904F ? 1 : 0)) * 31) + (this.f79905G ? 1 : 0)) * 31) + (this.f79906H ? 1 : 0)) * 31) + (this.f79907I ? 1 : 0)) * 31) + (this.f79908J ? 1 : 0)) * 31) + (this.f79909K ? 1 : 0)) * 31) + (this.f79910L ? 1 : 0)) * 31) + this.f79901C) * 31) + (this.f79911M ? 1 : 0)) * 31) + (this.f79912N ? 1 : 0)) * 31) + (this.f79913O ? 1 : 0);
        }

        @Override // id.C14612z
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public e mo76000c() {
            return new e(this);
        }

        /* JADX INFO: renamed from: n */
        public final boolean m76002n(int i10) {
            return this.f79915Q.get(i10);
        }

        @Deprecated
        /* JADX INFO: renamed from: o */
        public final f m76003o(int i10, C18081q0 c18081q0) {
            Map<C18081q0, f> map = this.f79914P.get(i10);
            if (map != null) {
                return map.get(c18081q0);
            }
            return null;
        }

        @Deprecated
        /* JADX INFO: renamed from: p */
        public final boolean m76004p(int i10, C18081q0 c18081q0) {
            Map<C18081q0, f> map = this.f79914P.get(i10);
            return map != null && map.containsKey(c18081q0);
        }
    }

    /* JADX INFO: renamed from: id.l$g */
    public static final class g extends h<g> implements Comparable<g> {

        /* JADX INFO: renamed from: e */
        public final int f79936e;

        /* JADX INFO: renamed from: f */
        public final boolean f79937f;

        /* JADX INFO: renamed from: g */
        public final boolean f79938g;

        /* JADX INFO: renamed from: h */
        public final boolean f79939h;

        /* JADX INFO: renamed from: i */
        public final int f79940i;

        /* JADX INFO: renamed from: j */
        public final int f79941j;

        /* JADX INFO: renamed from: k */
        public final int f79942k;

        /* JADX INFO: renamed from: l */
        public final int f79943l;

        /* JADX INFO: renamed from: m */
        public final boolean f79944m;

        public g(int i10, C18077o0 c18077o0, int i11, d dVar, int i12, String str) {
            int iM75967z;
            super(i10, c18077o0, i11);
            int i13 = 0;
            this.f79937f = C14598l.m75953I(i12, false);
            int i14 = this.f79948d.f95606d & (~dVar.f79901C);
            this.f79938g = (i14 & 1) != 0;
            this.f79939h = (i14 & 2) != 0;
            AbstractC15407z<String> abstractC15407zM79720D = dVar.f80007s.isEmpty() ? AbstractC15407z.m79720D("") : dVar.f80007s;
            int i15 = 0;
            while (true) {
                if (i15 >= abstractC15407zM79720D.size()) {
                    i15 = Integer.MAX_VALUE;
                    iM75967z = 0;
                    break;
                } else {
                    iM75967z = C14598l.m75967z(this.f79948d, abstractC15407zM79720D.get(i15), dVar.f80009u);
                    if (iM75967z > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f79940i = i15;
            this.f79941j = iM75967z;
            int iM75951E = C14598l.m75951E(this.f79948d.f95607e, dVar.f80008t);
            this.f79942k = iM75951E;
            this.f79944m = (this.f79948d.f95607e & 1088) != 0;
            int iM75967z2 = C14598l.m75967z(this.f79948d, str, C14598l.m75955L(str) == null);
            this.f79943l = iM75967z2;
            boolean z10 = iM75967z > 0 || (dVar.f80007s.isEmpty() && iM75951E > 0) || this.f79938g || (this.f79939h && iM75967z2 > 0);
            if (C14598l.m75953I(i12, dVar.f79911M) && z10) {
                i13 = 1;
            }
            this.f79936e = i13;
        }

        /* JADX INFO: renamed from: c */
        public static int m76054c(List<g> list, List<g> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        /* JADX INFO: renamed from: e */
        public static AbstractC15407z<g> m76055e(int i10, C18077o0 c18077o0, d dVar, int[] iArr, String str) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i11 = 0; i11 < c18077o0.f92957a; i11++) {
                aVarM79731s.mo79454a(new g(i10, c18077o0, i11, dVar, iArr[i11], str));
            }
            return aVarM79731s.m79747m();
        }

        @Override // id.C14598l.h
        /* JADX INFO: renamed from: a */
        public int mo75985a() {
            return this.f79936e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            AbstractC15387p abstractC15387pMo79656d = AbstractC15387p.m79655j().mo79659g(this.f79937f, gVar.f79937f).mo79658f(Integer.valueOf(this.f79940i), Integer.valueOf(gVar.f79940i), AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f79941j, gVar.f79941j).mo79656d(this.f79942k, gVar.f79942k).mo79659g(this.f79938g, gVar.f79938g).mo79658f(Boolean.valueOf(this.f79939h), Boolean.valueOf(gVar.f79939h), this.f79941j == 0 ? AbstractC15400v0.m79694d() : AbstractC15400v0.m79694d().mo79372g()).mo79656d(this.f79943l, gVar.f79943l);
            if (this.f79942k == 0) {
                abstractC15387pMo79656d = abstractC15387pMo79656d.mo79660h(this.f79944m, gVar.f79944m);
            }
            return abstractC15387pMo79656d.mo79661i();
        }

        @Override // id.C14598l.h
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public boolean mo75986b(g gVar) {
            return false;
        }
    }

    /* JADX INFO: renamed from: id.l$h */
    public static abstract class h<T extends h<T>> {

        /* JADX INFO: renamed from: a */
        public final int f79945a;

        /* JADX INFO: renamed from: b */
        public final C18077o0 f79946b;

        /* JADX INFO: renamed from: c */
        public final int f79947c;

        /* JADX INFO: renamed from: d */
        public final C18822o1 f79948d;

        /* JADX INFO: renamed from: id.l$h$a */
        public interface a<T extends h<T>> {
            /* JADX INFO: renamed from: a */
            List<T> mo75948a(int i10, C18077o0 c18077o0, int[] iArr);
        }

        public h(int i10, C18077o0 c18077o0, int i11) {
            this.f79945a = i10;
            this.f79946b = c18077o0;
            this.f79947c = i11;
            this.f79948d = c18077o0.m88217b(i11);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo75985a();

        /* JADX INFO: renamed from: b */
        public abstract boolean mo75986b(T t10);
    }

    /* JADX INFO: renamed from: id.l$i */
    public static final class i extends h<i> {

        /* JADX INFO: renamed from: e */
        public final boolean f79949e;

        /* JADX INFO: renamed from: f */
        public final d f79950f;

        /* JADX INFO: renamed from: g */
        public final boolean f79951g;

        /* JADX INFO: renamed from: h */
        public final boolean f79952h;

        /* JADX INFO: renamed from: i */
        public final int f79953i;

        /* JADX INFO: renamed from: j */
        public final int f79954j;

        /* JADX INFO: renamed from: k */
        public final int f79955k;

        /* JADX INFO: renamed from: l */
        public final int f79956l;

        /* JADX INFO: renamed from: m */
        public final boolean f79957m;

        /* JADX INFO: renamed from: n */
        public final boolean f79958n;

        /* JADX INFO: renamed from: o */
        public final int f79959o;

        /* JADX INFO: renamed from: p */
        public final boolean f79960p;

        /* JADX INFO: renamed from: q */
        public final boolean f79961q;

        /* JADX INFO: renamed from: r */
        public final int f79962r;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public i(int i10, C18077o0 c18077o0, int i11, d dVar, int i12, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            C18822o1 c18822o1;
            int i14;
            int i15;
            int i16;
            C18822o1 c18822o2;
            int i17;
            int i18;
            int i19;
            super(i10, c18077o0, i11);
            this.f79950f = dVar;
            int i20 = dVar.f79904F ? 24 : 16;
            this.f79958n = dVar.f79903E && (i13 & i20) != 0;
            if (!z10 || (((i17 = (c18822o2 = this.f79948d).f95619q) != -1 && i17 > dVar.f79989a) || ((i18 = c18822o2.f95620r) != -1 && i18 > dVar.f79990b))) {
                z11 = false;
            } else {
                float f10 = c18822o2.f95621s;
                if ((f10 == -1.0f || f10 <= dVar.f79991c) && ((i19 = c18822o2.f95610h) == -1 || i19 <= dVar.f79992d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f79949e = z11;
            if (!z10 || (((i14 = (c18822o1 = this.f79948d).f95619q) != -1 && i14 < dVar.f79993e) || ((i15 = c18822o1.f95620r) != -1 && i15 < dVar.f79994f))) {
                z12 = false;
            } else {
                float f11 = c18822o1.f95621s;
                if ((f11 == -1.0f || f11 >= dVar.f79995g) && ((i16 = c18822o1.f95610h) == -1 || i16 >= dVar.f79996h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f79951g = z12;
            this.f79952h = C14598l.m75953I(i12, false);
            C18822o1 c18822o3 = this.f79948d;
            this.f79953i = c18822o3.f95610h;
            this.f79954j = c18822o3.m91416f();
            this.f79956l = C14598l.m75951E(this.f79948d.f95607e, dVar.f80001m);
            int i21 = this.f79948d.f95607e;
            this.f79957m = i21 == 0 || (i21 & 1) != 0;
            int i22 = 0;
            while (true) {
                if (i22 >= dVar.f80000l.size()) {
                    i22 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f79948d.f95614l;
                if (str != null && str.equals(dVar.f80000l.get(i22))) {
                    break;
                } else {
                    i22++;
                }
            }
            this.f79955k = i22;
            this.f79960p = InterfaceC18754a3.m90924j(i12) == 128;
            this.f79961q = InterfaceC18754a3.m90929s(i12) == 64;
            this.f79962r = C14598l.m75952F(this.f79948d.f95614l);
            this.f79959o = m76064l(i12, i20);
        }

        /* JADX INFO: renamed from: e */
        public static int m76060e(i iVar, i iVar2) {
            AbstractC15387p abstractC15387pMo79659g = AbstractC15387p.m79655j().mo79659g(iVar.f79952h, iVar2.f79952h).mo79656d(iVar.f79956l, iVar2.f79956l).mo79659g(iVar.f79957m, iVar2.f79957m).mo79659g(iVar.f79949e, iVar2.f79949e).mo79659g(iVar.f79951g, iVar2.f79951g).mo79658f(Integer.valueOf(iVar.f79955k), Integer.valueOf(iVar2.f79955k), AbstractC15400v0.m79694d().mo79372g()).mo79659g(iVar.f79960p, iVar2.f79960p).mo79659g(iVar.f79961q, iVar2.f79961q);
            if (iVar.f79960p && iVar.f79961q) {
                abstractC15387pMo79659g = abstractC15387pMo79659g.mo79656d(iVar.f79962r, iVar2.f79962r);
            }
            return abstractC15387pMo79659g.mo79661i();
        }

        /* JADX INFO: renamed from: f */
        public static int m76061f(i iVar, i iVar2) {
            AbstractC15400v0 abstractC15400v0Mo79372g = (iVar.f79949e && iVar.f79952h) ? C14598l.f79874f : C14598l.f79874f.mo79372g();
            return AbstractC15387p.m79655j().mo79658f(Integer.valueOf(iVar.f79953i), Integer.valueOf(iVar2.f79953i), iVar.f79950f.f80010v ? C14598l.f79874f.mo79372g() : C14598l.f79875g).mo79658f(Integer.valueOf(iVar.f79954j), Integer.valueOf(iVar2.f79954j), abstractC15400v0Mo79372g).mo79658f(Integer.valueOf(iVar.f79953i), Integer.valueOf(iVar2.f79953i), abstractC15400v0Mo79372g).mo79661i();
        }

        /* JADX INFO: renamed from: g */
        public static int m76062g(List<i> list, List<i> list2) {
            return AbstractC15387p.m79655j().mo79658f((i) Collections.max(list, new Comparator() { // from class: id.o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14598l.i.m76060e((C14598l.i) obj, (C14598l.i) obj2);
                }
            }), (i) Collections.max(list2, new Comparator() { // from class: id.o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14598l.i.m76060e((C14598l.i) obj, (C14598l.i) obj2);
                }
            }), new Comparator() { // from class: id.o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14598l.i.m76060e((C14598l.i) obj, (C14598l.i) obj2);
                }
            }).mo79656d(list.size(), list2.size()).mo79658f((i) Collections.max(list, new Comparator() { // from class: id.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14598l.i.m76061f((C14598l.i) obj, (C14598l.i) obj2);
                }
            }), (i) Collections.max(list2, new Comparator() { // from class: id.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14598l.i.m76061f((C14598l.i) obj, (C14598l.i) obj2);
                }
            }), new Comparator() { // from class: id.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14598l.i.m76061f((C14598l.i) obj, (C14598l.i) obj2);
                }
            }).mo79661i();
        }

        /* JADX INFO: renamed from: h */
        public static AbstractC15407z<i> m76063h(int i10, C18077o0 c18077o0, d dVar, int[] iArr, int i11) {
            int iM75949B = C14598l.m75949B(c18077o0, dVar.f79997i, dVar.f79998j, dVar.f79999k);
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i12 = 0; i12 < c18077o0.f92957a; i12++) {
                int iM91416f = c18077o0.m88217b(i12).m91416f();
                aVarM79731s.mo79454a(new i(i10, c18077o0, i12, dVar, iArr[i12], i11, iM75949B == Integer.MAX_VALUE || (iM91416f != -1 && iM91416f <= iM75949B)));
            }
            return aVarM79731s.m79747m();
        }

        @Override // id.C14598l.h
        /* JADX INFO: renamed from: a */
        public int mo75985a() {
            return this.f79959o;
        }

        /* JADX INFO: renamed from: l */
        public final int m76064l(int i10, int i11) {
            if ((this.f79948d.f95607e & 16384) != 0 || !C14598l.m75953I(i10, this.f79950f.f79911M)) {
                return 0;
            }
            if (!this.f79949e && !this.f79950f.f79902D) {
                return 0;
            }
            if (!C14598l.m75953I(i10, false) || !this.f79951g || !this.f79949e || this.f79948d.f95610h == -1) {
                return 1;
            }
            d dVar = this.f79950f;
            return (dVar.f80011w || dVar.f80010v || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // id.C14598l.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean mo75986b(i iVar) {
            if (!this.f79958n && !C15703m0.m80620c(this.f79948d.f95614l, iVar.f79948d.f95614l)) {
                return false;
            }
            if (this.f79950f.f79905G) {
                return true;
            }
            return this.f79960p == iVar.f79960p && this.f79961q == iVar.f79961q;
        }
    }

    public C14598l(d dVar, InterfaceC14603q.b bVar) {
        this.f79876d = bVar;
        this.f79877e = new AtomicReference<>(dVar);
    }

    /* JADX INFO: renamed from: B */
    public static int m75949B(C18077o0 c18077o0, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < c18077o0.f92957a; i14++) {
                C18822o1 c18822o1M88217b = c18077o0.m88217b(i14);
                int i15 = c18822o1M88217b.f95619q;
                if (i15 > 0 && (i12 = c18822o1M88217b.f95620r) > 0) {
                    Point pointM75950C = m75950C(z10, i10, i11, i15, i12);
                    int i16 = c18822o1M88217b.f95619q;
                    int i17 = c18822o1M88217b.f95620r;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointM75950C.x * 0.98f)) && i17 >= ((int) (pointM75950C.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: C */
    public static Point m75950C(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        } else {
            i11 = i10;
            i10 = i11;
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, C15703m0.m80638l(i15, i12)) : new Point(C15703m0.m80638l(i14, i13), i10);
    }

    /* JADX INFO: renamed from: E */
    public static int m75951E(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: F */
    public static int m75952F(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: I */
    public static boolean m75953I(int i10, boolean z10) {
        int iM90922A = InterfaceC18754a3.m90922A(i10);
        if (iM90922A != 4) {
            return z10 && iM90922A == 3;
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static void m75954J(AbstractC14605s.a aVar, int[][][] iArr, C18759b3[] c18759b3Arr, InterfaceC14603q[] interfaceC14603qArr) {
        boolean z10;
        boolean z11 = false;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= aVar.m76077d()) {
                z10 = true;
                break;
            }
            int iM76078e = aVar.m76078e(i12);
            InterfaceC14603q interfaceC14603q = interfaceC14603qArr[i12];
            if ((iM76078e == 1 || iM76078e == 2) && interfaceC14603q != null && m75956M(iArr[i12], aVar.m76079f(i12), interfaceC14603q)) {
                if (iM76078e == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
            i12++;
        }
        if (i11 != -1 && i10 != -1) {
            z11 = true;
        }
        if (z10 && z11) {
            C18759b3 c18759b3 = new C18759b3(true);
            c18759b3Arr[i11] = c18759b3;
            c18759b3Arr[i10] = c18759b3;
        }
    }

    /* JADX INFO: renamed from: L */
    public static String m75955L(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m75956M(int[][] iArr, C18081q0 c18081q0, InterfaceC14603q interfaceC14603q) {
        if (interfaceC14603q == null) {
            return false;
        }
        int iM88226c = c18081q0.m88226c(interfaceC14603q.mo75946h());
        for (int i10 = 0; i10 < interfaceC14603q.length(); i10++) {
            if (InterfaceC18754a3.m90926m(iArr[iM88226c][interfaceC14603q.mo75944b(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ int m75958o(Integer num, Integer num2) {
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ int m75959p(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: renamed from: z */
    public static int m75967z(C18822o1 c18822o1, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c18822o1.f95605c)) {
            return 4;
        }
        String strM75955L = m75955L(str);
        String strM75955L2 = m75955L(c18822o1.f95605c);
        if (strM75955L2 == null || strM75955L == null) {
            return (z10 && strM75955L2 == null) ? 1 : 0;
        }
        if (strM75955L2.startsWith(strM75955L) || strM75955L.startsWith(strM75955L2)) {
            return 3;
        }
        return C15703m0.m80588G0(strM75955L2, "-")[0].equals(C15703m0.m80588G0(strM75955L, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC14603q.a m75968A(AbstractC14605s.a aVar, d dVar, int i10) {
        C18081q0 c18081q0M76079f = aVar.m76079f(i10);
        f fVarM76003o = dVar.m76003o(i10, c18081q0M76079f);
        if (fVarM76003o == null) {
            return null;
        }
        return new InterfaceC14603q.a(c18081q0M76079f.m88225b(fVarM76003o.f79932a), fVarM76003o.f79933b, fVarM76003o.f79935d);
    }

    @Override // id.AbstractC14586a0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public d mo75931b() {
        return this.f79877e.get();
    }

    /* JADX INFO: renamed from: G */
    public final boolean m75970G(AbstractC14605s.a aVar, d dVar, int i10) {
        return dVar.m76004p(i10, aVar.m76079f(i10));
    }

    /* JADX INFO: renamed from: H */
    public final boolean m75971H(AbstractC14605s.a aVar, d dVar, int i10) {
        return dVar.m76002n(i10) || dVar.f80013y.contains(Integer.valueOf(aVar.m76078e(i10)));
    }

    /* JADX INFO: renamed from: K */
    public final void m75972K(SparseArray<Pair<C14609w.c, Integer>> sparseArray, C14609w.c cVar, int i10) {
        if (cVar == null) {
            return;
        }
        int iM76091b = cVar.m76091b();
        Pair<C14609w.c, Integer> pair = sparseArray.get(iM76091b);
        if (pair == null || ((C14609w.c) pair.first).f79985b.isEmpty()) {
            sparseArray.put(iM76091b, Pair.create(cVar, Integer.valueOf(i10)));
        }
    }

    /* JADX INFO: renamed from: N */
    public InterfaceC14603q.a[] m75973N(AbstractC14605s.a aVar, int[][][] iArr, int[] iArr2, d dVar) throws C18835r {
        String str;
        int iM76077d = aVar.m76077d();
        InterfaceC14603q.a[] aVarArr = new InterfaceC14603q.a[iM76077d];
        Pair<InterfaceC14603q.a, Integer> pairM75978S = m75978S(aVar, iArr, iArr2, dVar);
        if (pairM75978S != null) {
            aVarArr[((Integer) pairM75978S.second).intValue()] = (InterfaceC14603q.a) pairM75978S.first;
        }
        Pair<InterfaceC14603q.a, Integer> pairM75974O = m75974O(aVar, iArr, iArr2, dVar);
        if (pairM75974O != null) {
            aVarArr[((Integer) pairM75974O.second).intValue()] = (InterfaceC14603q.a) pairM75974O.first;
        }
        if (pairM75974O == null) {
            str = null;
        } else {
            Object obj = pairM75974O.first;
            str = ((InterfaceC14603q.a) obj).f79963a.m88217b(((InterfaceC14603q.a) obj).f79964b[0]).f95605c;
        }
        Pair<InterfaceC14603q.a, Integer> pairM75976Q = m75976Q(aVar, iArr, dVar, str);
        if (pairM75976Q != null) {
            aVarArr[((Integer) pairM75976Q.second).intValue()] = (InterfaceC14603q.a) pairM75976Q.first;
        }
        for (int i10 = 0; i10 < iM76077d; i10++) {
            int iM76078e = aVar.m76078e(i10);
            if (iM76078e != 2 && iM76078e != 1 && iM76078e != 3) {
                aVarArr[i10] = m75975P(iM76078e, aVar.m76079f(i10), iArr[i10], dVar);
            }
        }
        return aVarArr;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: O */
    public Pair<InterfaceC14603q.a, Integer> m75974O(AbstractC14605s.a aVar, int[][][] iArr, int[] iArr2, final d dVar) throws C18835r {
        final boolean z10 = false;
        for (int i10 = 0; i10 < aVar.m76077d(); i10++) {
            if (2 == aVar.m76078e(i10) && aVar.m76079f(i10).f92968a > 0) {
                z10 = true;
                break;
            }
        }
        return m75977R(1, aVar, iArr, new h.a() { // from class: id.h
            @Override // id.C14598l.h.a
            /* JADX INFO: renamed from: a */
            public final List mo75948a(int i11, C18077o0 c18077o0, int[] iArr3) {
                return C14598l.b.m75984e(i11, c18077o0, dVar, iArr3, z10);
            }
        }, new Comparator() { // from class: id.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14598l.b.m75983c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: P */
    public InterfaceC14603q.a m75975P(int i10, C18081q0 c18081q0, int[][] iArr, d dVar) throws C18835r {
        C18077o0 c18077o0 = null;
        c cVar = null;
        int i11 = 0;
        for (int i12 = 0; i12 < c18081q0.f92968a; i12++) {
            C18077o0 c18077o0M88225b = c18081q0.m88225b(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < c18077o0M88225b.f92957a; i13++) {
                if (m75953I(iArr2[i13], dVar.f79911M)) {
                    c cVar2 = new c(c18077o0M88225b.m88217b(i13), iArr2[i13]);
                    if (cVar == null || cVar2.compareTo(cVar) > 0) {
                        c18077o0 = c18077o0M88225b;
                        i11 = i13;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (c18077o0 == null) {
            return null;
        }
        return new InterfaceC14603q.a(c18077o0, i11);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: Q */
    public Pair<InterfaceC14603q.a, Integer> m75976Q(AbstractC14605s.a aVar, int[][][] iArr, final d dVar, final String str) throws C18835r {
        return m75977R(3, aVar, iArr, new h.a() { // from class: id.j
            @Override // id.C14598l.h.a
            /* JADX INFO: renamed from: a */
            public final List mo75948a(int i10, C18077o0 c18077o0, int[] iArr2) {
                return C14598l.g.m76055e(i10, c18077o0, dVar, iArr2, str);
            }
        }, new Comparator() { // from class: id.k
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14598l.g.m76054c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: R */
    public final <T extends h<T>> Pair<InterfaceC14603q.a, Integer> m75977R(int i10, AbstractC14605s.a aVar, int[][][] iArr, h.a<T> aVar2, Comparator<List<T>> comparator) {
        int i11;
        RandomAccess randomAccessM79720D;
        AbstractC14605s.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iM76077d = aVar3.m76077d();
        int i12 = 0;
        while (i12 < iM76077d) {
            if (i10 == aVar3.m76078e(i12)) {
                C18081q0 c18081q0M76079f = aVar3.m76079f(i12);
                for (int i13 = 0; i13 < c18081q0M76079f.f92968a; i13++) {
                    C18077o0 c18077o0M88225b = c18081q0M76079f.m88225b(i13);
                    List<T> listMo75948a = aVar2.mo75948a(i12, c18077o0M88225b, iArr[i12][i13]);
                    boolean[] zArr = new boolean[c18077o0M88225b.f92957a];
                    int i14 = 0;
                    while (i14 < c18077o0M88225b.f92957a) {
                        T t10 = listMo75948a.get(i14);
                        int iMo75985a = t10.mo75985a();
                        if (zArr[i14] || iMo75985a == 0) {
                            i11 = iM76077d;
                        } else {
                            if (iMo75985a == 1) {
                                randomAccessM79720D = AbstractC15407z.m79720D(t10);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t10);
                                int i15 = i14 + 1;
                                while (i15 < c18077o0M88225b.f92957a) {
                                    T t11 = listMo75948a.get(i15);
                                    int i16 = iM76077d;
                                    if (t11.mo75985a() == 2 && t10.mo75986b(t11)) {
                                        arrayList2.add(t11);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iM76077d = i16;
                                }
                                randomAccessM79720D = arrayList2;
                            }
                            i11 = iM76077d;
                            arrayList.add(randomAccessM79720D);
                        }
                        i14++;
                        iM76077d = i11;
                    }
                }
            }
            i12++;
            aVar3 = aVar;
            iM76077d = iM76077d;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((h) list.get(i17)).f79947c;
        }
        h hVar = (h) list.get(0);
        return Pair.create(new InterfaceC14603q.a(hVar.f79946b, iArr2), Integer.valueOf(hVar.f79945a));
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: S */
    public Pair<InterfaceC14603q.a, Integer> m75978S(AbstractC14605s.a aVar, int[][][] iArr, final int[] iArr2, final d dVar) throws C18835r {
        return m75977R(2, aVar, iArr, new h.a() { // from class: id.f
            @Override // id.C14598l.h.a
            /* JADX INFO: renamed from: a */
            public final List mo75948a(int i10, C18077o0 c18077o0, int[] iArr3) {
                return C14598l.i.m76063h(i10, c18077o0, dVar, iArr3, iArr2[i10]);
            }
        }, new Comparator() { // from class: id.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C14598l.i.m76062g((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final void m75979T(d dVar) {
        C15678a.m80393e(dVar);
        if (this.f79877e.getAndSet(dVar).equals(dVar)) {
            return;
        }
        m75933d();
    }

    @Override // id.AbstractC14586a0
    /* JADX INFO: renamed from: e */
    public boolean mo75934e() {
        return true;
    }

    @Override // id.AbstractC14586a0
    /* JADX INFO: renamed from: h */
    public void mo75937h(C14612z c14612z) {
        if (c14612z instanceof d) {
            m75979T((d) c14612z);
        }
        m75979T(new e(this.f79877e.get()).m76029c0(c14612z).mo76050z());
    }

    @Override // id.AbstractC14605s
    /* JADX INFO: renamed from: m */
    public final Pair<C18759b3[], InterfaceC14603q[]> mo75980m(AbstractC14605s.a aVar, int[][][] iArr, int[] iArr2, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l3) throws C18835r {
        d dVar = this.f79877e.get();
        int iM76077d = aVar.m76077d();
        InterfaceC14603q.a[] aVarArrM75973N = m75973N(aVar, iArr, iArr2, dVar);
        SparseArray<Pair<C14609w.c, Integer>> sparseArrayM75982y = m75982y(aVar, dVar);
        for (int i10 = 0; i10 < sparseArrayM75982y.size(); i10++) {
            Pair<C14609w.c, Integer> pairValueAt = sparseArrayM75982y.valueAt(i10);
            m75981x(aVar, aVarArrM75973N, sparseArrayM75982y.keyAt(i10), (C14609w.c) pairValueAt.first, ((Integer) pairValueAt.second).intValue());
        }
        for (int i11 = 0; i11 < iM76077d; i11++) {
            if (m75970G(aVar, dVar, i11)) {
                aVarArrM75973N[i11] = m75968A(aVar, dVar, i11);
            }
        }
        for (int i12 = 0; i12 < iM76077d; i12++) {
            if (m75971H(aVar, dVar, i12)) {
                aVarArrM75973N[i12] = null;
            }
        }
        InterfaceC14603q[] interfaceC14603qArrMo75928a = this.f79876d.mo75928a(aVarArrM75973N, m75930a(), bVar, abstractC18809l3);
        C18759b3[] c18759b3Arr = new C18759b3[iM76077d];
        for (int i13 = 0; i13 < iM76077d; i13++) {
            c18759b3Arr[i13] = (dVar.m76002n(i13) || dVar.f80013y.contains(Integer.valueOf(aVar.m76078e(i13))) || (aVar.m76078e(i13) != -2 && interfaceC14603qArrMo75928a[i13] == null)) ? null : C18759b3.f95279b;
        }
        if (dVar.f79912N) {
            m75954J(aVar, iArr, c18759b3Arr, interfaceC14603qArrMo75928a);
        }
        return Pair.create(c18759b3Arr, interfaceC14603qArrMo75928a);
    }

    /* JADX INFO: renamed from: x */
    public final void m75981x(AbstractC14605s.a aVar, InterfaceC14603q.a[] aVarArr, int i10, C14609w.c cVar, int i11) {
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            if (i11 == i12) {
                aVarArr[i12] = new InterfaceC14603q.a(cVar.f79984a, C16475f.m82791n(cVar.f79985b));
            } else if (aVar.m76078e(i12) == i10) {
                aVarArr[i12] = null;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final SparseArray<Pair<C14609w.c, Integer>> m75982y(AbstractC14605s.a aVar, d dVar) {
        SparseArray<Pair<C14609w.c, Integer>> sparseArray = new SparseArray<>();
        int iM76077d = aVar.m76077d();
        for (int i10 = 0; i10 < iM76077d; i10++) {
            C18081q0 c18081q0M76079f = aVar.m76079f(i10);
            for (int i11 = 0; i11 < c18081q0M76079f.f92968a; i11++) {
                m75972K(sparseArray, dVar.f80012x.m76085c(c18081q0M76079f.m88225b(i11)), i10);
            }
        }
        C18081q0 c18081q0M76081h = aVar.m76081h();
        for (int i12 = 0; i12 < c18081q0M76081h.f92968a; i12++) {
            m75972K(sparseArray, dVar.f80012x.m76085c(c18081q0M76081h.m88225b(i12)), -1);
        }
        return sparseArray;
    }

    public C14598l(Context context, InterfaceC14603q.b bVar) {
        this(d.m75999m(context), bVar);
    }

    public C14598l(Context context) {
        this(context, new C14585a.b());
    }

    /* JADX INFO: renamed from: id.l$f */
    public static final class f implements InterfaceC18790i {

        /* JADX INFO: renamed from: e */
        public static final InterfaceC18790i.a<f> f79931e = new InterfaceC18790i.a() { // from class: id.n
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return C14598l.f.m76051a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final int f79932a;

        /* JADX INFO: renamed from: b */
        public final int[] f79933b;

        /* JADX INFO: renamed from: c */
        public final int f79934c;

        /* JADX INFO: renamed from: d */
        public final int f79935d;

        public f(int i10, int[] iArr, int i11) {
            this.f79932a = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f79933b = iArrCopyOf;
            this.f79934c = iArr.length;
            this.f79935d = i11;
            Arrays.sort(iArrCopyOf);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ f m76051a(Bundle bundle) {
            boolean z10 = false;
            int i10 = bundle.getInt(m76052c(0), -1);
            int[] intArray = bundle.getIntArray(m76052c(1));
            int i11 = bundle.getInt(m76052c(2), -1);
            if (i10 >= 0 && i11 >= 0) {
                z10 = true;
            }
            C15678a.m80389a(z10);
            C15678a.m80393e(intArray);
            return new f(i10, intArray, i11);
        }

        /* JADX INFO: renamed from: c */
        private static String m76052c(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: b */
        public boolean m76053b(int i10) {
            for (int i11 : this.f79933b) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.f79932a == fVar.f79932a && Arrays.equals(this.f79933b, fVar.f79933b) && this.f79935d == fVar.f79935d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f79932a * 31) + Arrays.hashCode(this.f79933b)) * 31) + this.f79935d;
        }

        public f(int i10, int... iArr) {
            this(i10, iArr, 0);
        }
    }

    /* JADX INFO: renamed from: id.l$e */
    public static final class e extends C14612z.a {

        /* JADX INFO: renamed from: A */
        public boolean f79916A;

        /* JADX INFO: renamed from: B */
        public boolean f79917B;

        /* JADX INFO: renamed from: C */
        public boolean f79918C;

        /* JADX INFO: renamed from: D */
        public boolean f79919D;

        /* JADX INFO: renamed from: E */
        public boolean f79920E;

        /* JADX INFO: renamed from: F */
        public boolean f79921F;

        /* JADX INFO: renamed from: G */
        public boolean f79922G;

        /* JADX INFO: renamed from: H */
        public boolean f79923H;

        /* JADX INFO: renamed from: I */
        public int f79924I;

        /* JADX INFO: renamed from: J */
        public boolean f79925J;

        /* JADX INFO: renamed from: K */
        public boolean f79926K;

        /* JADX INFO: renamed from: L */
        public boolean f79927L;

        /* JADX INFO: renamed from: M */
        public final SparseArray<Map<C18081q0, f>> f79928M;

        /* JADX INFO: renamed from: N */
        public final SparseBooleanArray f79929N;

        /* JADX INFO: renamed from: z */
        public boolean f79930z;

        public e(Bundle bundle) {
            super(bundle);
            d dVar = d.f79898R;
            m76042p0(bundle.getBoolean(d.m75991d(1000), dVar.f79902D));
            m76036j0(bundle.getBoolean(d.m75991d(1001), dVar.f79903E));
            m76037k0(bundle.getBoolean(d.m75991d(1002), dVar.f79904F));
            m76035i0(bundle.getBoolean(d.m75991d(1015), dVar.f79905G));
            m76040n0(bundle.getBoolean(d.m75991d(1003), dVar.f79906H));
            m76032f0(bundle.getBoolean(d.m75991d(1004), dVar.f79907I));
            m76033g0(bundle.getBoolean(d.m75991d(1005), dVar.f79908J));
            m76030d0(bundle.getBoolean(d.m75991d(1006), dVar.f79909K));
            m76031e0(bundle.getBoolean(d.m75991d(1016), dVar.f79910L));
            m76038l0(bundle.getInt(d.m75991d(1007), dVar.f79901C));
            m76041o0(bundle.getBoolean(d.m75991d(1008), dVar.f79911M));
            m76047u0(bundle.getBoolean(d.m75991d(1009), dVar.f79912N));
            m76034h0(bundle.getBoolean(d.m75991d(1010), dVar.f79913O));
            this.f79928M = new SparseArray<>();
            m76045s0(bundle);
            this.f79929N = m76028b0(bundle.getIntArray(d.m75991d(1014)));
        }

        /* JADX INFO: renamed from: Z */
        public static SparseArray<Map<C18081q0, f>> m76020Z(SparseArray<Map<C18081q0, f>> sparseArray) {
            SparseArray<Map<C18081q0, f>> sparseArray2 = new SparseArray<>();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                sparseArray2.put(sparseArray.keyAt(i10), new HashMap(sparseArray.valueAt(i10)));
            }
            return sparseArray2;
        }

        @Override // id.C14612z.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public d mo76050z() {
            return new d(this);
        }

        /* JADX INFO: renamed from: a0 */
        public final void m76027a0() {
            this.f79930z = true;
            this.f79916A = false;
            this.f79917B = true;
            this.f79918C = false;
            this.f79919D = true;
            this.f79920E = false;
            this.f79921F = false;
            this.f79922G = false;
            this.f79923H = false;
            this.f79924I = 0;
            this.f79925J = true;
            this.f79926K = false;
            this.f79927L = true;
        }

        /* JADX INFO: renamed from: b0 */
        public final SparseBooleanArray m76028b0(int[] iArr) {
            if (iArr == null) {
                return new SparseBooleanArray();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
            for (int i10 : iArr) {
                sparseBooleanArray.append(i10, true);
            }
            return sparseBooleanArray;
        }

        /* JADX INFO: renamed from: c0 */
        public e m76029c0(C14612z c14612z) {
            super.m76122C(c14612z);
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public e m76030d0(boolean z10) {
            this.f79922G = z10;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public e m76031e0(boolean z10) {
            this.f79923H = z10;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public e m76032f0(boolean z10) {
            this.f79920E = z10;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public e m76033g0(boolean z10) {
            this.f79921F = z10;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public e m76034h0(boolean z10) {
            this.f79927L = z10;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public e m76035i0(boolean z10) {
            this.f79918C = z10;
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public e m76036j0(boolean z10) {
            this.f79916A = z10;
            return this;
        }

        /* JADX INFO: renamed from: k0 */
        public e m76037k0(boolean z10) {
            this.f79917B = z10;
            return this;
        }

        /* JADX INFO: renamed from: l0 */
        public e m76038l0(int i10) {
            this.f79924I = i10;
            return this;
        }

        @Override // id.C14612z.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public e mo76021D(Set<Integer> set) {
            super.mo76021D(set);
            return this;
        }

        /* JADX INFO: renamed from: n0 */
        public e m76040n0(boolean z10) {
            this.f79919D = z10;
            return this;
        }

        /* JADX INFO: renamed from: o0 */
        public e m76041o0(boolean z10) {
            this.f79925J = z10;
            return this;
        }

        /* JADX INFO: renamed from: p0 */
        public e m76042p0(boolean z10) {
            this.f79930z = z10;
            return this;
        }

        @Override // id.C14612z.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public e mo76022E(Context context) {
            super.mo76022E(context);
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: r0 */
        public final e m76044r0(int i10, C18081q0 c18081q0, f fVar) {
            Map<C18081q0, f> map = this.f79928M.get(i10);
            if (map == null) {
                map = new HashMap<>();
                this.f79928M.put(i10, map);
            }
            if (map.containsKey(c18081q0) && C15703m0.m80620c(map.get(c18081q0), fVar)) {
                return this;
            }
            map.put(c18081q0, fVar);
            return this;
        }

        /* JADX INFO: renamed from: s0 */
        public final void m76045s0(Bundle bundle) {
            int[] intArray = bundle.getIntArray(d.m75991d(1011));
            List listM80464c = C15682c.m80464c(C18081q0.f92967e, bundle.getParcelableArrayList(d.m75991d(ARPMessageType.MSG_TYPE_MUSIC_RESET)), AbstractC15407z.m79719C());
            SparseArray sparseArrayM80465d = C15682c.m80465d(f.f79931e, bundle.getSparseParcelableArray(d.m75991d(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES)), new SparseArray());
            if (intArray == null || intArray.length != listM80464c.size()) {
                return;
            }
            for (int i10 = 0; i10 < intArray.length; i10++) {
                m76044r0(intArray[i10], (C18081q0) listM80464c.get(i10), (f) sparseArrayM80465d.get(i10));
            }
        }

        @Override // id.C14612z.a
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public e mo76023G(C14609w c14609w) {
            super.mo76023G(c14609w);
            return this;
        }

        /* JADX INFO: renamed from: u0 */
        public e m76047u0(boolean z10) {
            this.f79926K = z10;
            return this;
        }

        @Override // id.C14612z.a
        /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
        public e mo76024H(int i10, int i11, boolean z10) {
            super.mo76024H(i10, i11, z10);
            return this;
        }

        @Override // id.C14612z.a
        /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
        public e mo76025I(Context context, boolean z10) {
            super.mo76025I(context, z10);
            return this;
        }

        @Deprecated
        public e() {
            this.f79928M = new SparseArray<>();
            this.f79929N = new SparseBooleanArray();
            m76027a0();
        }

        public e(Context context) {
            super(context);
            this.f79928M = new SparseArray<>();
            this.f79929N = new SparseBooleanArray();
            m76027a0();
        }

        public e(d dVar) {
            super(dVar);
            this.f79924I = dVar.f79901C;
            this.f79930z = dVar.f79902D;
            this.f79916A = dVar.f79903E;
            this.f79917B = dVar.f79904F;
            this.f79918C = dVar.f79905G;
            this.f79919D = dVar.f79906H;
            this.f79920E = dVar.f79907I;
            this.f79921F = dVar.f79908J;
            this.f79922G = dVar.f79909K;
            this.f79923H = dVar.f79910L;
            this.f79925J = dVar.f79911M;
            this.f79926K = dVar.f79912N;
            this.f79927L = dVar.f79913O;
            this.f79928M = m76020Z(dVar.f79914P);
            this.f79929N = dVar.f79915Q.clone();
        }
    }
}
