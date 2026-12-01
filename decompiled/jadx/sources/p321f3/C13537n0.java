package p321f3;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kg.AbstractC15388p0;
import kg.InterfaceC15386o0;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p567q2.C17590w;
import p631t2.C18598a;
import p671v2.InterfaceC19176a0;

/* JADX INFO: renamed from: f3.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13537n0 extends AbstractC13516g<Integer> {

    /* JADX INFO: renamed from: w */
    public static final C17590w f75747w = new C17590w.c().m85847e("MergingMediaSource").m85843a();

    /* JADX INFO: renamed from: k */
    public final boolean f75748k;

    /* JADX INFO: renamed from: l */
    public final boolean f75749l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC13505c0[] f75750m;

    /* JADX INFO: renamed from: n */
    public final List<List<d>> f75751n;

    /* JADX INFO: renamed from: o */
    public final AbstractC17569k0[] f75752o;

    /* JADX INFO: renamed from: p */
    public final ArrayList<InterfaceC13505c0> f75753p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC13522i f75754q;

    /* JADX INFO: renamed from: r */
    public final Map<Object, Long> f75755r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC15386o0<Object, C13507d> f75756s;

    /* JADX INFO: renamed from: t */
    public int f75757t;

    /* JADX INFO: renamed from: u */
    public long[][] f75758u;

    /* JADX INFO: renamed from: v */
    public c f75759v;

    /* JADX INFO: renamed from: f3.n0$b */
    public static final class b extends AbstractC13552v {

        /* JADX INFO: renamed from: f */
        public final long[] f75760f;

        /* JADX INFO: renamed from: g */
        public final long[] f75761g;

        public b(AbstractC17569k0 abstractC17569k0, Map<Object, Long> map) {
            super(abstractC17569k0);
            int iMo72302p = abstractC17569k0.mo72302p();
            this.f75761g = new long[abstractC17569k0.mo72302p()];
            AbstractC17569k0.c cVar = new AbstractC17569k0.c();
            for (int i10 = 0; i10 < iMo72302p; i10++) {
                this.f75761g[i10] = abstractC17569k0.m85735n(i10, cVar).f89549m;
            }
            int iMo72299i = abstractC17569k0.mo72299i();
            this.f75760f = new long[iMo72299i];
            AbstractC17569k0.b bVar = new AbstractC17569k0.b();
            for (int i11 = 0; i11 < iMo72299i; i11++) {
                abstractC17569k0.mo72298g(i11, bVar, true);
                long jLongValue = ((Long) C18598a.m90016e(map.get(bVar.f89515b))).longValue();
                long[] jArr = this.f75760f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f89517d : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = bVar.f89517d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f75761g;
                    int i12 = bVar.f89516c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
            super.mo72298g(i10, bVar, z10);
            bVar.f89517d = this.f75760f[i10];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: o */
        public AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
            long jMin;
            super.mo72301o(i10, cVar, j10);
            long j11 = this.f75761g[i10];
            cVar.f89549m = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = cVar.f89548l;
                if (j12 == -9223372036854775807L) {
                    jMin = cVar.f89548l;
                } else {
                    jMin = Math.min(j12, j11);
                }
            } else {
                jMin = cVar.f89548l;
            }
            cVar.f89548l = jMin;
            return cVar;
        }
    }

    /* JADX INFO: renamed from: f3.n0$c */
    public static final class c extends IOException {

        /* JADX INFO: renamed from: a */
        public final int f75762a;

        public c(int i10) {
            this.f75762a = i10;
        }
    }

    /* JADX INFO: renamed from: f3.n0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13505c0.b f75763a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13502b0 f75764b;

        public d(InterfaceC13505c0.b bVar, InterfaceC13502b0 interfaceC13502b0) {
            this.f75763a = bVar;
            this.f75764b = interfaceC13502b0;
        }
    }

    public C13537n0(boolean z10, boolean z11, InterfaceC13522i interfaceC13522i, InterfaceC13505c0... interfaceC13505c0Arr) {
        this.f75748k = z10;
        this.f75749l = z11;
        this.f75750m = interfaceC13505c0Arr;
        this.f75754q = interfaceC13522i;
        this.f75753p = new ArrayList<>(Arrays.asList(interfaceC13505c0Arr));
        this.f75757t = -1;
        this.f75751n = new ArrayList(interfaceC13505c0Arr.length);
        for (int i10 = 0; i10 < interfaceC13505c0Arr.length; i10++) {
            this.f75751n.add(new ArrayList());
        }
        this.f75752o = new AbstractC17569k0[interfaceC13505c0Arr.length];
        this.f75758u = new long[0][];
        this.f75755r = new HashMap();
        this.f75756s = AbstractC15388p0.m79663a().m79670a().mo79669e();
    }

    @Override // p321f3.AbstractC13516g, p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
        super.mo72232A();
        Arrays.fill(this.f75752o, (Object) null);
        this.f75757t = -1;
        this.f75759v = null;
        this.f75753p.clear();
        Collections.addAll(this.f75753p, this.f75750m);
    }

    /* JADX INFO: renamed from: H */
    public final void m72417H() {
        AbstractC17569k0.b bVar = new AbstractC17569k0.b();
        for (int i10 = 0; i10 < this.f75757t; i10++) {
            long j10 = -this.f75752o[0].m85732f(i10, bVar).m85751n();
            int i11 = 1;
            while (true) {
                AbstractC17569k0[] abstractC17569k0Arr = this.f75752o;
                if (i11 < abstractC17569k0Arr.length) {
                    this.f75758u[i10][i11] = j10 - (-abstractC17569k0Arr[i11].m85732f(i10, bVar).m85751n());
                    i11++;
                }
            }
        }
    }

    @Override // p321f3.AbstractC13516g
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public InterfaceC13505c0.b mo72358C(Integer num, InterfaceC13505c0.b bVar) {
        List<d> list = this.f75751n.get(num.intValue());
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).f75763a.equals(bVar)) {
                return this.f75751n.get(0).get(i10).f75763a;
            }
        }
        return null;
    }

    @Override // p321f3.AbstractC13516g
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo72361F(Integer num, InterfaceC13505c0 interfaceC13505c0, AbstractC17569k0 abstractC17569k0) {
        if (this.f75759v != null) {
            return;
        }
        if (this.f75757t == -1) {
            this.f75757t = abstractC17569k0.mo72299i();
        } else if (abstractC17569k0.mo72299i() != this.f75757t) {
            this.f75759v = new c(0);
            return;
        }
        if (this.f75758u.length == 0) {
            this.f75758u = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f75757t, this.f75752o.length);
        }
        this.f75753p.remove(interfaceC13505c0);
        this.f75752o[num.intValue()] = abstractC17569k0;
        if (this.f75753p.isEmpty()) {
            if (this.f75748k) {
                m72417H();
            }
            AbstractC17569k0 bVar = this.f75752o[0];
            if (this.f75749l) {
                m72420K();
                bVar = new b(bVar, this.f75755r);
            }
            m72250z(bVar);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m72420K() {
        AbstractC17569k0[] abstractC17569k0Arr;
        AbstractC17569k0.b bVar = new AbstractC17569k0.b();
        for (int i10 = 0; i10 < this.f75757t; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                abstractC17569k0Arr = this.f75752o;
                if (i11 >= abstractC17569k0Arr.length) {
                    break;
                }
                long jM85747j = abstractC17569k0Arr[i11].m85732f(i10, bVar).m85747j();
                if (jM85747j != -9223372036854775807L) {
                    long j11 = jM85747j + this.f75758u[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object objMo72300m = abstractC17569k0Arr[0].mo72300m(i10);
            this.f75755r.put(objMo72300m, Long.valueOf(j10));
            Iterator<C13507d> it = this.f75756s.get(objMo72300m).iterator();
            while (it.hasNext()) {
                it.next().m72309u(0L, j10);
            }
        }
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: a */
    public C17590w mo72280a() {
        InterfaceC13505c0[] interfaceC13505c0Arr = this.f75750m;
        return interfaceC13505c0Arr.length > 0 ? interfaceC13505c0Arr[0].mo72280a() : f75747w;
    }

    @Override // p321f3.AbstractC13516g, p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: b */
    public void mo72281b() throws IOException {
        c cVar = this.f75759v;
        if (cVar != null) {
            throw cVar;
        }
        super.mo72281b();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: f */
    public void mo72284f(InterfaceC13502b0 interfaceC13502b0) {
        if (this.f75749l) {
            C13507d c13507d = (C13507d) interfaceC13502b0;
            for (Map.Entry<Object, C13507d> entry : this.f75756s.mo79383a()) {
                if (entry.getValue().equals(c13507d)) {
                    this.f75756s.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            interfaceC13502b0 = c13507d.f75597a;
        }
        C13535m0 c13535m0 = (C13535m0) interfaceC13502b0;
        for (int i10 = 0; i10 < this.f75750m.length; i10++) {
            List<d> list = this.f75751n.get(i10);
            InterfaceC13502b0 interfaceC13502b0M72412n = c13535m0.m72412n(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (list.get(i11).f75764b.equals(interfaceC13502b0M72412n)) {
                    list.remove(i11);
                    break;
                }
            }
            this.f75750m[i10].mo72284f(c13535m0.m72412n(i10));
        }
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: k */
    public InterfaceC13502b0 mo72285k(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        int length = this.f75750m.length;
        InterfaceC13502b0[] interfaceC13502b0Arr = new InterfaceC13502b0[length];
        int iMo72297b = this.f75752o[0].mo72297b(bVar.f75577a);
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC13505c0.b bVarM72294a = bVar.m72294a(this.f75752o[i10].mo72300m(iMo72297b));
            interfaceC13502b0Arr[i10] = this.f75750m[i10].mo72285k(bVarM72294a, interfaceC14464b, j10 - this.f75758u[iMo72297b][i10]);
            this.f75751n.get(i10).add(new d(bVarM72294a, interfaceC13502b0Arr[i10]));
        }
        C13535m0 c13535m0 = new C13535m0(this.f75754q, this.f75758u[iMo72297b], interfaceC13502b0Arr);
        if (!this.f75749l) {
            return c13535m0;
        }
        C13507d c13507d = new C13507d(c13535m0, false, 0L, ((Long) C18598a.m90016e(this.f75755r.get(bVar.f75577a))).longValue());
        this.f75756s.put(bVar.f75577a, c13507d);
        return c13507d;
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: o */
    public void mo72286o(C17590w c17590w) {
        this.f75750m[0].mo72286o(c17590w);
    }

    @Override // p321f3.AbstractC13516g, p321f3.AbstractC13498a
    /* JADX INFO: renamed from: y */
    public void mo72249y(InterfaceC19176a0 interfaceC19176a0) {
        super.mo72249y(interfaceC19176a0);
        for (int i10 = 0; i10 < this.f75750m.length; i10++) {
            m72362G(Integer.valueOf(i10), this.f75750m[i10]);
        }
    }

    public C13537n0(boolean z10, InterfaceC13505c0... interfaceC13505c0Arr) {
        this(z10, false, interfaceC13505c0Arr);
    }

    public C13537n0(boolean z10, boolean z11, InterfaceC13505c0... interfaceC13505c0Arr) {
        this(z10, z11, new C13525j(), interfaceC13505c0Arr);
    }

    public C13537n0(InterfaceC13505c0... interfaceC13505c0Arr) {
        this(false, interfaceC13505c0Arr);
    }
}
