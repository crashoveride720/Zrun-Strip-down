package p771z2;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import kg.C15369i0;
import p004a3.InterfaceC0122z;
import p321f3.C13499a0;
import p321f3.C13556x;
import p321f3.InterfaceC13505c0;
import p567q2.AbstractC17569k0;
import p567q2.C17550b;
import p567q2.C17557e0;
import p567q2.C17559f0;
import p567q2.C17572m;
import p567q2.C17577o0;
import p567q2.C17578p;
import p567q2.C17587t0;
import p567q2.C17590w;
import p567q2.C17592y;
import p567q2.C17593z;
import p567q2.InterfaceC17561g0;
import p618s2.C18339a;
import p618s2.C18341c;
import p631t2.C18598a;
import p631t2.C18640v;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;
import p745y2.C20434j;
import p745y2.C20440k;
import p745y2.C20471p0;

/* JADX INFO: renamed from: z2.n1 */
/* JADX INFO: loaded from: classes.dex */
public class C21005n1 implements InterfaceC20937a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18614i f102260a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17569k0.b f102261b;

    /* JADX INFO: renamed from: c */
    public final AbstractC17569k0.c f102262c;

    /* JADX INFO: renamed from: d */
    public final a f102263d;

    /* JADX INFO: renamed from: e */
    public final SparseArray<InterfaceC20943b.a> f102264e;

    /* JADX INFO: renamed from: f */
    public C18640v<InterfaceC20943b> f102265f;

    /* JADX INFO: renamed from: g */
    public InterfaceC17561g0 f102266g;

    /* JADX INFO: renamed from: h */
    public InterfaceC18634s f102267h;

    /* JADX INFO: renamed from: i */
    public boolean f102268i;

    /* JADX INFO: renamed from: z2.n1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC17569k0.b f102269a;

        /* JADX INFO: renamed from: b */
        public AbstractC15407z<InterfaceC13505c0.b> f102270b = AbstractC15407z.m79719C();

        /* JADX INFO: renamed from: c */
        public AbstractC15348b0<InterfaceC13505c0.b, AbstractC17569k0> f102271c = AbstractC15348b0.m79337p();

        /* JADX INFO: renamed from: d */
        public InterfaceC13505c0.b f102272d;

        /* JADX INFO: renamed from: e */
        public InterfaceC13505c0.b f102273e;

        /* JADX INFO: renamed from: f */
        public InterfaceC13505c0.b f102274f;

        public a(AbstractC17569k0.b bVar) {
            this.f102269a = bVar;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC13505c0.b m98318c(InterfaceC17561g0 interfaceC17561g0, AbstractC15407z<InterfaceC13505c0.b> abstractC15407z, InterfaceC13505c0.b bVar, AbstractC17569k0.b bVar2) {
            AbstractC17569k0 abstractC17569k0Mo85676m = interfaceC17561g0.mo85676m();
            int iMo85678o = interfaceC17561g0.mo85678o();
            Object objMo72300m = abstractC17569k0Mo85676m.m85736q() ? null : abstractC17569k0Mo85676m.mo72300m(iMo85678o);
            int iM85741d = (interfaceC17561g0.mo85669b() || abstractC17569k0Mo85676m.m85736q()) ? -1 : abstractC17569k0Mo85676m.m85732f(iMo85678o, bVar2).m85741d(C18643w0.m90371K0(interfaceC17561g0.getCurrentPosition()) - bVar2.m85751n());
            for (int i10 = 0; i10 < abstractC15407z.size(); i10++) {
                InterfaceC13505c0.b bVar3 = abstractC15407z.get(i10);
                if (m98319i(bVar3, objMo72300m, interfaceC17561g0.mo85669b(), interfaceC17561g0.mo85674j(), interfaceC17561g0.mo85679q(), iM85741d)) {
                    return bVar3;
                }
            }
            if (abstractC15407z.isEmpty() && bVar != null && m98319i(bVar, objMo72300m, interfaceC17561g0.mo85669b(), interfaceC17561g0.mo85674j(), interfaceC17561g0.mo85679q(), iM85741d)) {
                return bVar;
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        public static boolean m98319i(InterfaceC13505c0.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f75577a.equals(obj)) {
                return false;
            }
            if (z10 && bVar.f75578b == i10 && bVar.f75579c == i11) {
                return true;
            }
            return !z10 && bVar.f75578b == -1 && bVar.f75581e == i12;
        }

        /* JADX INFO: renamed from: b */
        public final void m98320b(AbstractC15348b0.a<InterfaceC13505c0.b, AbstractC17569k0> aVar, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0) {
            if (bVar == null) {
                return;
            }
            if (abstractC17569k0.mo72297b(bVar.f75577a) != -1) {
                aVar.mo79352f(bVar, abstractC17569k0);
                return;
            }
            AbstractC17569k0 abstractC17569k1 = this.f102271c.get(bVar);
            if (abstractC17569k1 != null) {
                aVar.mo79352f(bVar, abstractC17569k1);
            }
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC13505c0.b m98321d() {
            return this.f102272d;
        }

        /* JADX INFO: renamed from: e */
        public InterfaceC13505c0.b m98322e() {
            if (this.f102270b.isEmpty()) {
                return null;
            }
            return (InterfaceC13505c0.b) C15369i0.m79513f(this.f102270b);
        }

        /* JADX INFO: renamed from: f */
        public AbstractC17569k0 m98323f(InterfaceC13505c0.b bVar) {
            return this.f102271c.get(bVar);
        }

        /* JADX INFO: renamed from: g */
        public InterfaceC13505c0.b m98324g() {
            return this.f102273e;
        }

        /* JADX INFO: renamed from: h */
        public InterfaceC13505c0.b m98325h() {
            return this.f102274f;
        }

        /* JADX INFO: renamed from: j */
        public void m98326j(InterfaceC17561g0 interfaceC17561g0) {
            this.f102272d = m98318c(interfaceC17561g0, this.f102270b, this.f102273e, this.f102269a);
        }

        /* JADX INFO: renamed from: k */
        public void m98327k(List<InterfaceC13505c0.b> list, InterfaceC13505c0.b bVar, InterfaceC17561g0 interfaceC17561g0) {
            this.f102270b = AbstractC15407z.m79735w(list);
            if (!list.isEmpty()) {
                this.f102273e = list.get(0);
                this.f102274f = (InterfaceC13505c0.b) C18598a.m90016e(bVar);
            }
            if (this.f102272d == null) {
                this.f102272d = m98318c(interfaceC17561g0, this.f102270b, this.f102273e, this.f102269a);
            }
            m98329m(interfaceC17561g0.mo85676m());
        }

        /* JADX INFO: renamed from: l */
        public void m98328l(InterfaceC17561g0 interfaceC17561g0) {
            this.f102272d = m98318c(interfaceC17561g0, this.f102270b, this.f102273e, this.f102269a);
            m98329m(interfaceC17561g0.mo85676m());
        }

        /* JADX INFO: renamed from: m */
        public final void m98329m(AbstractC17569k0 abstractC17569k0) {
            AbstractC15407z<InterfaceC13505c0.b> abstractC15407z;
            AbstractC15348b0.a<InterfaceC13505c0.b, AbstractC17569k0> aVarM79332a = AbstractC15348b0.m79332a();
            if (this.f102270b.isEmpty()) {
                m98320b(aVarM79332a, this.f102273e, abstractC17569k0);
                if (!Objects.equals(this.f102274f, this.f102273e)) {
                    m98320b(aVarM79332a, this.f102274f, abstractC17569k0);
                }
                if (!Objects.equals(this.f102272d, this.f102273e) && !Objects.equals(this.f102272d, this.f102274f)) {
                    m98320b(aVarM79332a, this.f102272d, abstractC17569k0);
                }
            } else {
                int i10 = 0;
                while (true) {
                    int size = this.f102270b.size();
                    abstractC15407z = this.f102270b;
                    if (i10 >= size) {
                        break;
                    }
                    m98320b(aVarM79332a, abstractC15407z.get(i10), abstractC17569k0);
                    i10++;
                }
                if (!abstractC15407z.contains(this.f102272d)) {
                    m98320b(aVarM79332a, this.f102272d, abstractC17569k0);
                }
            }
            this.f102271c = aVarM79332a.mo79349c();
        }
    }

    public C21005n1(InterfaceC18614i interfaceC18614i) {
        this.f102260a = (InterfaceC18614i) C18598a.m90016e(interfaceC18614i);
        this.f102265f = new C18640v<>(C18643w0.m90386S(), interfaceC18614i, new C18640v.b() { // from class: z2.i
            @Override // p631t2.C18640v.b
            /* JADX INFO: renamed from: a */
            public final void mo90332a(Object obj, C17578p c17578p) {
                C21005n1.m98286h1((InterfaceC20943b) obj, c17578p);
            }
        });
        AbstractC17569k0.b bVar = new AbstractC17569k0.b();
        this.f102261b = bVar;
        this.f102262c = new AbstractC17569k0.c();
        this.f102263d = new a(bVar);
        this.f102264e = new SparseArray<>();
    }

    /* JADX INFO: renamed from: A0 */
    public static /* synthetic */ void m98244A0(InterfaceC20943b.a aVar, boolean z10, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.m98151D(aVar, z10);
        interfaceC20943b.m98212w(aVar, z10);
    }

    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ void m98253J0(InterfaceC20943b.a aVar, int i10, InterfaceC17561g0.e eVar, InterfaceC17561g0.e eVar2, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.m98188i0(aVar, i10);
        interfaceC20943b.mo98174b(aVar, eVar, eVar2, i10);
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ void m98271a0(InterfaceC20943b.a aVar, int i10, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.m98159M(aVar);
        interfaceC20943b.m98172Z(aVar, i10);
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ void m98275c0(InterfaceC20943b.a aVar, String str, long j10, long j11, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.m98207s(aVar, str, j10);
        interfaceC20943b.m98201p(aVar, str, j11, j10);
    }

    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ void m98286h1(InterfaceC20943b interfaceC20943b, C17578p c17578p) {
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ void m98289j0(InterfaceC20943b.a aVar, C17587t0 c17587t0, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.mo98156J(aVar, c17587t0);
        interfaceC20943b.m98157K(aVar, c17587t0.f89717a, c17587t0.f89718b, 0, c17587t0.f89720d);
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ void m98291k0(InterfaceC20943b.a aVar, C13556x c13556x, C13499a0 c13499a0, int i10, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.m98161O(aVar, c13556x, c13499a0);
        interfaceC20943b.m98163Q(aVar, c13556x, c13499a0, i10);
    }

    /* JADX INFO: renamed from: u0 */
    public static /* synthetic */ void m98301u0(InterfaceC20943b.a aVar, String str, long j10, long j11, InterfaceC20943b interfaceC20943b) {
        interfaceC20943b.m98209t(aVar, str, j10);
        interfaceC20943b.m98214y(aVar, str, j11, j10);
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: A */
    public final void mo98119A(final C1072a c1072a, final C20440k c20440k) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1009, new C18640v.a() { // from class: z2.w0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98150C(aVarM98313q1, c1072a, c20440k);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: B */
    public final void mo85691B(final C17557e0 c17557e0) {
        final InterfaceC20943b.a aVarM98314r1 = m98314r1(c17557e0);
        m98316t1(aVarM98314r1, 10, new C18640v.a() { // from class: z2.j
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).mo98185g0(aVarM98314r1, c17557e0);
            }
        });
    }

    @Override // p321f3.InterfaceC13526j0
    /* JADX INFO: renamed from: C */
    public final void mo72363C(int i10, InterfaceC13505c0.b bVar, final C13499a0 c13499a0) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1004, new C18640v.a() { // from class: z2.p
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).mo98179d0(aVarM98311o1, c13499a0);
            }
        });
    }

    @Override // p321f3.InterfaceC13526j0
    /* JADX INFO: renamed from: D */
    public final void mo72364D(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0, final IOException iOException, final boolean z10) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1003, new C18640v.a() { // from class: z2.t
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).mo98162P(aVarM98311o1, c13556x, c13499a0, iOException, z10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: E */
    public void mo85692E(final InterfaceC17561g0.b bVar) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 13, new C18640v.a() { // from class: z2.u0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98167U(aVarM98307k1, bVar);
            }
        });
    }

    @Override // p025b3.InterfaceC1507t
    /* JADX INFO: renamed from: F */
    public final void mo7951F(int i10, InterfaceC13505c0.b bVar) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1026, new C18640v.a() { // from class: z2.s0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98208s0(aVarM98311o1);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: G */
    public final void mo85693G(AbstractC17569k0 abstractC17569k0, final int i10) {
        this.f102263d.m98328l((InterfaceC17561g0) C18598a.m90016e(this.f102266g));
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 0, new C18640v.a() { // from class: z2.f1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98184g(aVarM98307k1, i10);
            }
        });
    }

    @Override // p025b3.InterfaceC1507t
    /* JADX INFO: renamed from: H */
    public final void mo7952H(int i10, InterfaceC13505c0.b bVar) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1025, new C18640v.a() { // from class: z2.v0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98164R(aVarM98311o1);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: I */
    public void mo85694I(final C17592y c17592y) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 14, new C18640v.a() { // from class: z2.y
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98202p0(aVarM98307k1, c17592y);
            }
        });
    }

    @Override // p025b3.InterfaceC1507t
    /* JADX INFO: renamed from: J */
    public final void mo7953J(int i10, InterfaceC13505c0.b bVar) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1027, new C18640v.a() { // from class: z2.e0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98182f(aVarM98311o1);
            }
        });
    }

    @Override // p321f3.InterfaceC13526j0
    /* JADX INFO: renamed from: K */
    public final void mo72365K(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0, final int i11) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1000, new C18640v.a() { // from class: z2.r
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98291k0(aVarM98311o1, c13556x, c13499a0, i11, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: L */
    public void mo85695L(InterfaceC17561g0 interfaceC17561g0, InterfaceC17561g0.c cVar) {
    }

    @Override // p025b3.InterfaceC1507t
    /* JADX INFO: renamed from: M */
    public final void mo7954M(int i10, InterfaceC13505c0.b bVar) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1023, new C18640v.a() { // from class: z2.a1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98211u(aVarM98311o1);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: N */
    public final void mo85696N(final C17550b c17550b) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 20, new C18640v.a() { // from class: z2.u
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98152F(aVarM98313q1, c17550b);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: O */
    public void mo85697O(final C17577o0 c17577o0) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 2, new C18640v.a() { // from class: z2.n
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98215z(aVarM98307k1, c17577o0);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: P */
    public void mo98120P(final int i10, final int i11, final boolean z10) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1033, new C18640v.a() { // from class: z2.h
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98171Y(aVarM98313q1, i10, i11, z10);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: Q */
    public final void mo98121Q(List<InterfaceC13505c0.b> list, InterfaceC13505c0.b bVar) {
        this.f102263d.m98327k(list, bVar, (InterfaceC17561g0) C18598a.m90016e(this.f102266g));
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: R */
    public final void mo85698R(final InterfaceC17561g0.e eVar, final InterfaceC17561g0.e eVar2, final int i10) {
        if (i10 == 1) {
            this.f102268i = false;
        }
        this.f102263d.m98326j((InterfaceC17561g0) C18598a.m90016e(this.f102266g));
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 11, new C18640v.a() { // from class: z2.l
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98253J0(aVarM98307k1, i10, eVar, eVar2, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: S */
    public void mo85699S(final C17572m c17572m) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 29, new C18640v.a() { // from class: z2.a0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98158L(aVarM98307k1, c17572m);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: T */
    public void mo98122T(final InterfaceC17561g0 interfaceC17561g0, Looper looper) {
        C18598a.m90018g(this.f102266g == null || this.f102263d.f102270b.isEmpty());
        this.f102266g = (InterfaceC17561g0) C18598a.m90016e(interfaceC17561g0);
        this.f102267h = this.f102260a.mo90080d(looper, null);
        this.f102265f = this.f102265f.m90325e(looper, new C18640v.b() { // from class: z2.l1
            @Override // p631t2.C18640v.b
            /* JADX INFO: renamed from: a */
            public final void mo90332a(Object obj, C17578p c17578p) {
                InterfaceC20943b interfaceC20943b = (InterfaceC20943b) obj;
                interfaceC20943b.mo98210t0(interfaceC17561g0, new InterfaceC20943b.b(c17578p, this.f102246a.f102264e));
            }
        });
    }

    @Override // p321f3.InterfaceC13526j0
    /* JADX INFO: renamed from: U */
    public final void mo72366U(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1001, new C18640v.a() { // from class: z2.c0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98183f0(aVarM98311o1, c13556x, c13499a0);
            }
        });
    }

    @Override // p321f3.InterfaceC13526j0
    /* JADX INFO: renamed from: V */
    public final void mo72367V(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1002, new C18640v.a() { // from class: z2.x
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98175b0(aVarM98311o1, c13556x, c13499a0);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: W */
    public void mo85700W(final C17557e0 c17557e0) {
        final InterfaceC20943b.a aVarM98314r1 = m98314r1(c17557e0);
        m98316t1(aVarM98314r1, 10, new C18640v.a() { // from class: z2.f
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98191k(aVarM98314r1, c17557e0);
            }
        });
    }

    @Override // p025b3.InterfaceC1507t
    /* JADX INFO: renamed from: X */
    public final void mo7955X(int i10, InterfaceC13505c0.b bVar, final Exception exc) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1024, new C18640v.a() { // from class: z2.b0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98168V(aVarM98311o1, exc);
            }
        });
    }

    @Override // p025b3.InterfaceC1507t
    /* JADX INFO: renamed from: Y */
    public final void mo7956Y(int i10, InterfaceC13505c0.b bVar, final int i11) {
        final InterfaceC20943b.a aVarM98311o1 = m98311o1(i10, bVar);
        m98316t1(aVarM98311o1, 1022, new C18640v.a() { // from class: z2.z
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98271a0(aVarM98311o1, i11, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: a */
    public final void mo98123a(final Exception exc) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1014, new C18640v.a() { // from class: z2.b1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98166T(aVarM98313q1, exc);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: b */
    public final void mo98124b(final String str) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1019, new C18640v.a() { // from class: z2.o0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98169W(aVarM98313q1, str);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: c */
    public final void mo85701c(final C17587t0 c17587t0) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 25, new C18640v.a() { // from class: z2.d1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98289j0(aVarM98313q1, c17587t0, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: d */
    public final void mo98125d(final String str, final long j10, final long j11) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1016, new C18640v.a() { // from class: z2.z0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98301u0(aVarM98313q1, str, j11, j10, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: e */
    public final void mo98126e(final String str) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, ARPMessageType.MSG_TYPE_MUSIC_RESET, new C18640v.a() { // from class: z2.i0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98195m(aVarM98313q1, str);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: f */
    public final void mo98127f(final String str, final long j10, final long j11) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1008, new C18640v.a() { // from class: z2.n0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98275c0(aVarM98313q1, str, j11, j10, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: g */
    public final void mo98128g(final long j10) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1010, new C18640v.a() { // from class: z2.m0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98160N(aVarM98313q1, j10);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: h */
    public final void mo98129h(final Exception exc) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1030, new C18640v.a() { // from class: z2.k0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98190j0(aVarM98313q1, exc);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: i */
    public final void mo98130i(final int i10, final long j10) {
        final InterfaceC20943b.a aVarM98312p1 = m98312p1();
        m98316t1(aVarM98312p1, 1018, new C18640v.a() { // from class: z2.p0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98180e(aVarM98312p1, i10, j10);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: j */
    public final void mo98131j(final Object obj, final long j10) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 26, new C18640v.a() { // from class: z2.e1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj2) {
                ((InterfaceC20943b) obj2).m98213x(aVarM98313q1, obj, j10);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: k */
    public final void mo98132k(final Exception exc) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1029, new C18640v.a() { // from class: z2.y0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98153G(aVarM98313q1, exc);
            }
        });
    }

    /* JADX INFO: renamed from: k1 */
    public final InterfaceC20943b.a m98307k1() {
        return m98308l1(this.f102263d.m98321d());
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: l */
    public final void mo98133l(final int i10, final long j10, final long j11) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1011, new C18640v.a() { // from class: z2.c1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98206r0(aVarM98313q1, i10, j10, j11);
            }
        });
    }

    /* JADX INFO: renamed from: l1 */
    public final InterfaceC20943b.a m98308l1(InterfaceC13505c0.b bVar) {
        C18598a.m90016e(this.f102266g);
        AbstractC17569k0 abstractC17569k0M98323f = bVar == null ? null : this.f102263d.m98323f(bVar);
        if (bVar != null && abstractC17569k0M98323f != null) {
            return m98309m1(abstractC17569k0M98323f, abstractC17569k0M98323f.mo72528h(bVar.f75577a, this.f102261b).f89516c, bVar);
        }
        int iMo85681t = this.f102266g.mo85681t();
        AbstractC17569k0 abstractC17569k0Mo85676m = this.f102266g.mo85676m();
        if (iMo85681t >= abstractC17569k0Mo85676m.mo72302p()) {
            abstractC17569k0Mo85676m = AbstractC17569k0.f89505a;
        }
        return m98309m1(abstractC17569k0Mo85676m, iMo85681t, null);
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: m */
    public final void mo98134m(final long j10, final int i10) {
        final InterfaceC20943b.a aVarM98312p1 = m98312p1();
        m98316t1(aVarM98312p1, 1021, new C18640v.a() { // from class: z2.q0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98149B(aVarM98312p1, j10, i10);
            }
        });
    }

    /* JADX INFO: renamed from: m1 */
    public final InterfaceC20943b.a m98309m1(AbstractC17569k0 abstractC17569k0, int i10, InterfaceC13505c0.b bVar) {
        InterfaceC13505c0.b bVar2 = abstractC17569k0.m85736q() ? null : bVar;
        long jMo90077a = this.f102260a.mo90077a();
        boolean z10 = abstractC17569k0.equals(this.f102266g.mo85676m()) && i10 == this.f102266g.mo85681t();
        long jM85759b = 0;
        if (bVar2 == null || !bVar2.m72295b()) {
            if (z10) {
                jM85759b = this.f102266g.mo85680r();
            } else if (!abstractC17569k0.m85736q()) {
                jM85759b = abstractC17569k0.m85735n(i10, this.f102262c).m85759b();
            }
        } else if (z10 && this.f102266g.mo85674j() == bVar2.f75578b && this.f102266g.mo85679q() == bVar2.f75579c) {
            jM85759b = this.f102266g.getCurrentPosition();
        }
        return new InterfaceC20943b.a(jMo90077a, abstractC17569k0, i10, bVar2, jM85759b, this.f102266g.mo85676m(), this.f102266g.mo85681t(), this.f102263d.m98321d(), this.f102266g.getCurrentPosition(), this.f102266g.mo85670c());
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: n */
    public void mo98135n(final InterfaceC0122z.a aVar) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1032, new C18640v.a() { // from class: z2.i1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98203q(aVarM98313q1, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: n1 */
    public final InterfaceC20943b.a m98310n1() {
        return m98308l1(this.f102263d.m98322e());
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: o */
    public void mo98136o(final InterfaceC0122z.a aVar) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, ARPMessageType.MSG_TYPE_VIDEO_PLAY_INFO_UPDATE, new C18640v.a() { // from class: z2.h1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98199o(aVarM98313q1, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: o1 */
    public final InterfaceC20943b.a m98311o1(int i10, InterfaceC13505c0.b bVar) {
        C18598a.m90016e(this.f102266g);
        if (bVar != null) {
            return this.f102263d.m98323f(bVar) != null ? m98308l1(bVar) : m98309m1(AbstractC17569k0.f89505a, i10, bVar);
        }
        AbstractC17569k0 abstractC17569k0Mo85676m = this.f102266g.mo85676m();
        if (i10 >= abstractC17569k0Mo85676m.mo72302p()) {
            abstractC17569k0Mo85676m = AbstractC17569k0.f89505a;
        }
        return m98309m1(abstractC17569k0Mo85676m, i10, null);
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onAudioSessionIdChanged(final int i10) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 21, new C18640v.a() { // from class: z2.d0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98181e0(aVarM98313q1, i10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public void onCues(final List<C18339a> list) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 27, new C18640v.a() { // from class: z2.w
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98198n0(aVarM98307k1, list);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public void onDeviceVolumeChanged(final int i10, final boolean z10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 30, new C18640v.a() { // from class: z2.v
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98192k0(aVarM98307k1, i10, z10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onIsLoadingChanged(final boolean z10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 3, new C18640v.a() { // from class: z2.j0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C21005n1.m98244A0(aVarM98307k1, z10, (InterfaceC20943b) obj);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public void onIsPlayingChanged(final boolean z10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 7, new C18640v.a() { // from class: z2.d
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98154H(aVarM98307k1, z10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public void onLoadingChanged(boolean z10) {
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 5, new C18640v.a() { // from class: z2.g
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98170X(aVarM98307k1, z10, i10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onPlaybackStateChanged(final int i10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 4, new C18640v.a() { // from class: z2.k
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98197n(aVarM98307k1, i10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onPlaybackSuppressionReasonChanged(final int i10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 6, new C18640v.a() { // from class: z2.e
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98148A(aVarM98307k1, i10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, -1, new C18640v.a() { // from class: z2.m1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98205r(aVarM98307k1, z10, i10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public void onPositionDiscontinuity(int i10) {
    }

    @Override // p567q2.InterfaceC17561g0.d
    public void onRenderedFirstFrame() {
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onSkipSilenceEnabledChanged(final boolean z10) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 23, new C18640v.a() { // from class: z2.g1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98194l0(aVarM98313q1, z10);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onSurfaceSizeChanged(final int i10, final int i11) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 24, new C18640v.a() { // from class: z2.o
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98200o0(aVarM98313q1, i10, i11);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    public final void onVolumeChanged(final float f10) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 22, new C18640v.a() { // from class: z2.k1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98193l(aVarM98313q1, f10);
            }
        });
    }

    @Override // p384i3.InterfaceC14466d.a
    /* JADX INFO: renamed from: p */
    public final void mo75707p(final int i10, final long j10, final long j11) {
        final InterfaceC20943b.a aVarM98310n1 = m98310n1();
        m98316t1(aVarM98310n1, 1006, new C18640v.a() { // from class: z2.f0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).mo98178d(aVarM98310n1, i10, j10, j11);
            }
        });
    }

    /* JADX INFO: renamed from: p1 */
    public final InterfaceC20943b.a m98312p1() {
        return m98308l1(this.f102263d.m98324g());
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: q */
    public final void mo98137q(final C20434j c20434j) {
        final InterfaceC20943b.a aVarM98312p1 = m98312p1();
        m98316t1(aVarM98312p1, ARPMessageType.MSG_TYPE_MUSIC_RESET_RES, new C18640v.a() { // from class: z2.r0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98165S(aVarM98312p1, c20434j);
            }
        });
    }

    /* JADX INFO: renamed from: q1 */
    public final InterfaceC20943b.a m98313q1() {
        return m98308l1(this.f102263d.m98325h());
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: r */
    public final void mo98138r(final C20434j c20434j) {
        final InterfaceC20943b.a aVarM98312p1 = m98312p1();
        m98316t1(aVarM98312p1, 1020, new C18640v.a() { // from class: z2.g0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).mo98177c0(aVarM98312p1, c20434j);
            }
        });
    }

    /* JADX INFO: renamed from: r1 */
    public final InterfaceC20943b.a m98314r1(C17557e0 c17557e0) {
        InterfaceC13505c0.b bVar;
        return (!(c17557e0 instanceof C20471p0) || (bVar = ((C20471p0) c17557e0).f100849o) == null) ? m98307k1() : m98308l1(bVar);
    }

    @Override // p771z2.InterfaceC20937a
    public void release() {
        ((InterfaceC18634s) C18598a.m90020i(this.f102267h)).mo90197g(new Runnable() { // from class: z2.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f102248a.m98315s1();
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: s */
    public final void mo85702s(final C17559f0 c17559f0) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 12, new C18640v.a() { // from class: z2.c
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98189j(aVarM98307k1, c17559f0);
            }
        });
    }

    /* JADX INFO: renamed from: s1 */
    public final void m98315s1() {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 1028, new C18640v.a() { // from class: z2.s
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98176c(aVarM98307k1);
            }
        });
        this.f102265f.m90329i();
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: t */
    public final void mo98139t(final C20434j c20434j) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1015, new C18640v.a() { // from class: z2.x0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98204q0(aVarM98313q1, c20434j);
            }
        });
    }

    /* JADX INFO: renamed from: t1 */
    public final void m98316t1(InterfaceC20943b.a aVar, int i10, C18640v.a<InterfaceC20943b> aVar2) {
        this.f102264e.put(i10, aVar);
        this.f102265f.m90330j(i10, aVar2);
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: u */
    public final void mo98140u(final C1072a c1072a, final C20440k c20440k) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1017, new C18640v.a() { // from class: z2.t0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98187h0(aVarM98313q1, c1072a, c20440k);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: v */
    public final void mo85703v(final C17590w c17590w, final int i10) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 1, new C18640v.a() { // from class: z2.j1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98186h(aVarM98307k1, c17590w, i10);
            }
        });
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: w */
    public void mo98141w(InterfaceC20943b interfaceC20943b) {
        C18598a.m90016e(interfaceC20943b);
        this.f102265f.m90323c(interfaceC20943b);
    }

    @Override // p771z2.InterfaceC20937a
    /* JADX INFO: renamed from: x */
    public final void mo98142x(final C20434j c20434j) {
        final InterfaceC20943b.a aVarM98313q1 = m98313q1();
        m98316t1(aVarM98313q1, 1007, new C18640v.a() { // from class: z2.h0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98196m0(aVarM98313q1, c20434j);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: y */
    public void mo85704y(final C18341c c18341c) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 27, new C18640v.a() { // from class: z2.q
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98173a0(aVarM98307k1, c18341c);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0.d
    /* JADX INFO: renamed from: z */
    public final void mo85705z(final C17593z c17593z) {
        final InterfaceC20943b.a aVarM98307k1 = m98307k1();
        m98316t1(aVarM98307k1, 28, new C18640v.a() { // from class: z2.l0
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC20943b) obj).m98155I(aVarM98307k1, c17593z);
            }
        });
    }
}
