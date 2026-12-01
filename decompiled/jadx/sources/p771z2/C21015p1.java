package p771z2;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p321f3.InterfaceC13505c0;
import p416jg.InterfaceC14897t;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: z2.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C21015p1 implements InterfaceC21057x3 {

    /* JADX INFO: renamed from: i */
    public static final InterfaceC14897t<String> f102285i = new InterfaceC14897t() { // from class: z2.o1
        @Override // p416jg.InterfaceC14897t
        public final Object get() {
            return C21015p1.m98338m();
        }
    };

    /* JADX INFO: renamed from: j */
    public static final Random f102286j = new Random();

    /* JADX INFO: renamed from: a */
    public final AbstractC17569k0.c f102287a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17569k0.b f102288b;

    /* JADX INFO: renamed from: c */
    public final HashMap<String, a> f102289c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14897t<String> f102290d;

    /* JADX INFO: renamed from: e */
    public InterfaceC21057x3.a f102291e;

    /* JADX INFO: renamed from: f */
    public AbstractC17569k0 f102292f;

    /* JADX INFO: renamed from: g */
    public String f102293g;

    /* JADX INFO: renamed from: h */
    public long f102294h;

    /* JADX INFO: renamed from: z2.p1$a */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final String f102295a;

        /* JADX INFO: renamed from: b */
        public int f102296b;

        /* JADX INFO: renamed from: c */
        public long f102297c;

        /* JADX INFO: renamed from: d */
        public InterfaceC13505c0.b f102298d;

        /* JADX INFO: renamed from: e */
        public boolean f102299e;

        /* JADX INFO: renamed from: f */
        public boolean f102300f;

        public a(String str, int i10, InterfaceC13505c0.b bVar) {
            this.f102295a = str;
            this.f102296b = i10;
            this.f102297c = bVar == null ? -1L : bVar.f75580d;
            if (bVar == null || !bVar.m72295b()) {
                return;
            }
            this.f102298d = bVar;
        }

        /* JADX INFO: renamed from: i */
        public boolean m98358i(int i10, InterfaceC13505c0.b bVar) {
            if (bVar == null) {
                return i10 == this.f102296b;
            }
            InterfaceC13505c0.b bVar2 = this.f102298d;
            if (bVar2 == null) {
                return !bVar.m72295b() && bVar.f75580d == this.f102297c;
            }
            return bVar.f75580d == bVar2.f75580d && bVar.f75578b == bVar2.f75578b && bVar.f75579c == bVar2.f75579c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m98359j(InterfaceC20943b.a aVar) {
            InterfaceC13505c0.b bVar = aVar.f102166d;
            if (bVar == null) {
                return this.f102296b != aVar.f102165c;
            }
            long j10 = this.f102297c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f75580d > j10) {
                return true;
            }
            if (this.f102298d == null) {
                return false;
            }
            int iMo72297b = aVar.f102164b.mo72297b(bVar.f75577a);
            int iMo72297b2 = aVar.f102164b.mo72297b(this.f102298d.f75577a);
            InterfaceC13505c0.b bVar2 = aVar.f102166d;
            if (bVar2.f75580d < this.f102298d.f75580d || iMo72297b < iMo72297b2) {
                return false;
            }
            if (iMo72297b > iMo72297b2) {
                return true;
            }
            boolean zM72295b = bVar2.m72295b();
            InterfaceC13505c0.b bVar3 = aVar.f102166d;
            if (!zM72295b) {
                int i10 = bVar3.f75581e;
                return i10 == -1 || i10 > this.f102298d.f75578b;
            }
            int i11 = bVar3.f75578b;
            int i12 = bVar3.f75579c;
            InterfaceC13505c0.b bVar4 = this.f102298d;
            int i13 = bVar4.f75578b;
            return i11 > i13 || (i11 == i13 && i12 > bVar4.f75579c);
        }

        /* JADX INFO: renamed from: k */
        public void m98360k(int i10, InterfaceC13505c0.b bVar) {
            if (this.f102297c != -1 || i10 != this.f102296b || bVar == null || bVar.f75580d < C21015p1.this.m98347n()) {
                return;
            }
            this.f102297c = bVar.f75580d;
        }

        /* JADX INFO: renamed from: l */
        public final int m98361l(AbstractC17569k0 abstractC17569k0, AbstractC17569k0 abstractC17569k1, int i10) {
            if (i10 >= abstractC17569k0.mo72302p()) {
                if (i10 < abstractC17569k1.mo72302p()) {
                    return i10;
                }
                return -1;
            }
            abstractC17569k0.m85735n(i10, C21015p1.this.f102287a);
            for (int i11 = C21015p1.this.f102287a.f89550n; i11 <= C21015p1.this.f102287a.f89551o; i11++) {
                int iMo72297b = abstractC17569k1.mo72297b(abstractC17569k0.mo72300m(i11));
                if (iMo72297b != -1) {
                    return abstractC17569k1.m85732f(iMo72297b, C21015p1.this.f102288b).f89516c;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: m */
        public boolean m98362m(AbstractC17569k0 abstractC17569k0, AbstractC17569k0 abstractC17569k1) {
            int iM98361l = m98361l(abstractC17569k0, abstractC17569k1, this.f102296b);
            this.f102296b = iM98361l;
            if (iM98361l == -1) {
                return false;
            }
            InterfaceC13505c0.b bVar = this.f102298d;
            return bVar == null || abstractC17569k1.mo72297b(bVar.f75577a) != -1;
        }
    }

    public C21015p1(InterfaceC14897t<String> interfaceC14897t) {
        this.f102290d = interfaceC14897t;
        this.f102287a = new AbstractC17569k0.c();
        this.f102288b = new AbstractC17569k0.b();
        this.f102289c = new HashMap<>();
        this.f102292f = AbstractC17569k0.f89505a;
        this.f102294h = -1L;
    }

    /* JADX INFO: renamed from: m */
    public static String m98338m() {
        byte[] bArr = new byte[12];
        f102286j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: a */
    public synchronized String mo98339a() {
        return this.f102293g;
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: b */
    public synchronized void mo98340b(InterfaceC20943b.a aVar, int i10) {
        try {
            C18598a.m90016e(this.f102291e);
            boolean z10 = i10 == 0;
            Iterator<a> it = this.f102289c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.m98359j(aVar)) {
                    it.remove();
                    if (next.f102299e) {
                        boolean zEquals = next.f102295a.equals(this.f102293g);
                        boolean z11 = z10 && zEquals && next.f102300f;
                        if (zEquals) {
                            m98346l(next);
                        }
                        this.f102291e.mo98409a(aVar, next.f102295a, z11);
                    }
                }
            }
            m98349p(aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: c */
    public synchronized String mo98341c(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar) {
        return m98348o(abstractC17569k0.mo72528h(bVar.f75577a, this.f102288b).f89516c, bVar).f102295a;
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: d */
    public synchronized void mo98342d(InterfaceC20943b.a aVar) {
        try {
            C18598a.m90016e(this.f102291e);
            AbstractC17569k0 abstractC17569k0 = this.f102292f;
            this.f102292f = aVar.f102164b;
            Iterator<a> it = this.f102289c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m98362m(abstractC17569k0, this.f102292f) || next.m98359j(aVar)) {
                    it.remove();
                    if (next.f102299e) {
                        if (next.f102295a.equals(this.f102293g)) {
                            m98346l(next);
                        }
                        this.f102291e.mo98409a(aVar, next.f102295a, false);
                    }
                }
            }
            m98349p(aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: e */
    public void mo98343e(InterfaceC21057x3.a aVar) {
        this.f102291e = aVar;
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: f */
    public synchronized void mo98344f(InterfaceC20943b.a aVar) {
        InterfaceC21057x3.a aVar2;
        try {
            String str = this.f102293g;
            if (str != null) {
                m98346l((a) C18598a.m90016e(this.f102289c.get(str)));
            }
            Iterator<a> it = this.f102289c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.f102299e && (aVar2 = this.f102291e) != null) {
                    aVar2.mo98409a(aVar, next.f102295a, false);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p771z2.InterfaceC21057x3
    /* JADX INFO: renamed from: g */
    public synchronized void mo98345g(InterfaceC20943b.a aVar) {
        C18598a.m90016e(this.f102291e);
        if (aVar.f102164b.m85736q()) {
            return;
        }
        InterfaceC13505c0.b bVar = aVar.f102166d;
        if (bVar != null) {
            if (bVar.f75580d < m98347n()) {
                return;
            }
            a aVar2 = this.f102289c.get(this.f102293g);
            if (aVar2 != null && aVar2.f102297c == -1 && aVar2.f102296b != aVar.f102165c) {
                return;
            }
        }
        a aVarM98348o = m98348o(aVar.f102165c, aVar.f102166d);
        if (this.f102293g == null) {
            this.f102293g = aVarM98348o.f102295a;
        }
        InterfaceC13505c0.b bVar2 = aVar.f102166d;
        if (bVar2 != null && bVar2.m72295b()) {
            InterfaceC13505c0.b bVar3 = aVar.f102166d;
            InterfaceC13505c0.b bVar4 = new InterfaceC13505c0.b(bVar3.f75577a, bVar3.f75580d, bVar3.f75578b);
            a aVarM98348o2 = m98348o(aVar.f102165c, bVar4);
            if (!aVarM98348o2.f102299e) {
                aVarM98348o2.f102299e = true;
                aVar.f102164b.mo72528h(aVar.f102166d.f75577a, this.f102288b);
                this.f102291e.mo98410i(new InterfaceC20943b.a(aVar.f102163a, aVar.f102164b, aVar.f102165c, bVar4, Math.max(0L, C18643w0.m90425h1(this.f102288b.m85743f(aVar.f102166d.f75578b)) + this.f102288b.m85750m()), aVar.f102168f, aVar.f102169g, aVar.f102170h, aVar.f102171i, aVar.f102172j), aVarM98348o2.f102295a);
            }
        }
        if (!aVarM98348o.f102299e) {
            aVarM98348o.f102299e = true;
            this.f102291e.mo98410i(aVar, aVarM98348o.f102295a);
        }
        if (aVarM98348o.f102295a.equals(this.f102293g) && !aVarM98348o.f102300f) {
            aVarM98348o.f102300f = true;
            this.f102291e.mo98411v(aVar, aVarM98348o.f102295a);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m98346l(a aVar) {
        if (aVar.f102297c != -1) {
            this.f102294h = aVar.f102297c;
        }
        this.f102293g = null;
    }

    /* JADX INFO: renamed from: n */
    public final long m98347n() {
        a aVar = this.f102289c.get(this.f102293g);
        return (aVar == null || aVar.f102297c == -1) ? this.f102294h + 1 : aVar.f102297c;
    }

    /* JADX INFO: renamed from: o */
    public final a m98348o(int i10, InterfaceC13505c0.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f102289c.values()) {
            aVar2.m98360k(i10, bVar);
            if (aVar2.m98358i(i10, bVar)) {
                long j11 = aVar2.f102297c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) C18643w0.m90423h(aVar)).f102298d != null && aVar2.f102298d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f102290d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f102289c.put(str, aVar3);
        return aVar3;
    }

    /* JADX INFO: renamed from: p */
    public final void m98349p(InterfaceC20943b.a aVar) {
        if (aVar.f102164b.m85736q()) {
            String str = this.f102293g;
            if (str != null) {
                m98346l((a) C18598a.m90016e(this.f102289c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = this.f102289c.get(this.f102293g);
        a aVarM98348o = m98348o(aVar.f102165c, aVar.f102166d);
        this.f102293g = aVarM98348o.f102295a;
        mo98345g(aVar);
        InterfaceC13505c0.b bVar = aVar.f102166d;
        if (bVar == null || !bVar.m72295b()) {
            return;
        }
        if (aVar2 != null && aVar2.f102297c == aVar.f102166d.f75580d && aVar2.f102298d != null && aVar2.f102298d.f75578b == aVar.f102166d.f75578b && aVar2.f102298d.f75579c == aVar.f102166d.f75579c) {
            return;
        }
        InterfaceC13505c0.b bVar2 = aVar.f102166d;
        this.f102291e.mo98395E(aVar, m98348o(aVar.f102165c, new InterfaceC13505c0.b(bVar2.f75577a, bVar2.f75580d)).f102295a, aVarM98348o.f102295a);
    }

    public C21015p1() {
        this(f102285i);
    }
}
