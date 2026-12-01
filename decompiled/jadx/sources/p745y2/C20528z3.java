package p745y2;

import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.Objects;
import p296e3.C13263c;
import p321f3.InterfaceC13505c0;
import p321f3.InterfaceC13561z0;
import p344g3.C13826i;
import p359h3.C14123f0;
import p359h3.InterfaceC14142y;
import p428k3.InterfaceC15225v;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;

/* JADX INFO: renamed from: y2.z3 */
/* JADX INFO: loaded from: classes.dex */
public class C20528z3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20513w3 f101129a;

    /* JADX INFO: renamed from: b */
    public final int f101130b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20513w3 f101131c;

    /* JADX INFO: renamed from: d */
    public int f101132d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f101133e = false;

    /* JADX INFO: renamed from: f */
    public boolean f101134f = false;

    public C20528z3(InterfaceC20513w3 interfaceC20513w3, InterfaceC20513w3 interfaceC20513w4, int i10) {
        this.f101129a = interfaceC20513w3;
        this.f101130b = i10;
        this.f101131c = interfaceC20513w4;
    }

    /* JADX INFO: renamed from: i */
    public static C1072a[] m96849i(InterfaceC14142y interfaceC14142y) {
        int length = interfaceC14142y != null ? interfaceC14142y.length() : 0;
        C1072a[] c1072aArr = new C1072a[length];
        for (int i10 = 0; i10 < length; i10++) {
            c1072aArr[i10] = ((InterfaceC14142y) C18598a.m90016e(interfaceC14142y)).mo72414a(i10);
        }
        return c1072aArr;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m96850z(InterfaceC20513w3 interfaceC20513w3) {
        return interfaceC20513w3.getState() != 0;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m96851A() {
        return this.f101132d == 3;
    }

    /* JADX INFO: renamed from: B */
    public void m96852B(InterfaceC13561z0 interfaceC13561z0, C20458n c20458n, long j10, boolean z10) throws C20471p0 {
        m96853C(this.f101129a, interfaceC13561z0, c20458n, j10, z10);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            m96853C(interfaceC20513w3, interfaceC13561z0, c20458n, j10, z10);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m96853C(InterfaceC20513w3 interfaceC20513w3, InterfaceC13561z0 interfaceC13561z0, C20458n c20458n, long j10, boolean z10) throws C20471p0 {
        if (m96850z(interfaceC20513w3)) {
            if (interfaceC13561z0 != interfaceC20513w3.getStream()) {
                m96880d(interfaceC20513w3, c20458n);
            } else if (z10) {
                interfaceC20513w3.mo96447y(j10);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public void m96854D() throws C20471p0 {
        int i10 = this.f101132d;
        if (i10 == 3 || i10 == 4) {
            m96876Z(i10 == 4);
            this.f101132d = this.f101132d != 4 ? 1 : 0;
        } else if (i10 == 2) {
            this.f101132d = 0;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m96855E(boolean z10) {
        if (z10) {
            if (this.f101133e) {
                this.f101129a.reset();
                this.f101133e = false;
                return;
            }
            return;
        }
        if (this.f101134f) {
            ((InterfaceC20513w3) C18598a.m90016e(this.f101131c)).reset();
            this.f101134f = false;
        }
    }

    /* JADX INFO: renamed from: F */
    public void m96856F(C14123f0 c14123f0, C14123f0 c14123f1, long j10) {
        int i10;
        boolean zM74380c = c14123f0.m74380c(this.f101130b);
        boolean zM74380c2 = c14123f1.m74380c(this.f101130b);
        InterfaceC20513w3 interfaceC20513w3 = (this.f101131c == null || (i10 = this.f101132d) == 3 || (i10 == 0 && m96850z(this.f101129a))) ? this.f101129a : (InterfaceC20513w3) C18598a.m90016e(this.f101131c);
        if (!zM74380c || interfaceC20513w3.mo96444r()) {
            return;
        }
        boolean z10 = m96888m() == -2;
        C20523y3[] c20523y3Arr = c14123f0.f77970b;
        int i11 = this.f101130b;
        C20523y3 c20523y3 = c20523y3Arr[i11];
        C20523y3 c20523y4 = c14123f1.f77970b[i11];
        if (!zM74380c2 || !Objects.equals(c20523y4, c20523y3) || z10 || m96896u()) {
            m96866P(interfaceC20513w3, j10);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m96857G(C20384a3 c20384a3) throws IOException {
        ((InterfaceC20513w3) C18598a.m90016e(m96887l(c20384a3))).mo96442q();
    }

    /* JADX INFO: renamed from: H */
    public void m96858H() {
        this.f101129a.release();
        this.f101133e = false;
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            interfaceC20513w3.release();
            this.f101134f = false;
        }
    }

    /* JADX INFO: renamed from: I */
    public void m96859I(long j10, long j11) throws C20471p0 {
        if (m96850z(this.f101129a)) {
            this.f101129a.mo9056h(j10, j11);
        }
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) {
            return;
        }
        this.f101131c.mo9056h(j10, j11);
    }

    /* JADX INFO: renamed from: J */
    public int m96860J(C20384a3 c20384a3, C14123f0 c14123f0, C20458n c20458n) throws C20471p0 {
        int iM96861K = m96861K(this.f101129a, c20384a3, c14123f0, c20458n);
        return iM96861K == 1 ? m96861K(this.f101131c, c20384a3, c14123f0, c20458n) : iM96861K;
    }

    /* JADX INFO: renamed from: K */
    public final int m96861K(InterfaceC20513w3 interfaceC20513w3, C20384a3 c20384a3, C14123f0 c14123f0, C20458n c20458n) throws C20471p0 {
        if (interfaceC20513w3 == null || !m96850z(interfaceC20513w3) || ((interfaceC20513w3 == this.f101129a && m96898w()) || (interfaceC20513w3 == this.f101131c && m96851A()))) {
            return 1;
        }
        InterfaceC13561z0 stream = interfaceC20513w3.getStream();
        InterfaceC13561z0[] interfaceC13561z0Arr = c20384a3.f100457c;
        int i10 = this.f101130b;
        boolean z10 = stream != interfaceC13561z0Arr[i10];
        boolean zM74380c = c14123f0.m74380c(i10);
        if (zM74380c && !z10) {
            return 1;
        }
        if (!interfaceC20513w3.mo96444r()) {
            interfaceC20513w3.mo96418L(m96849i(c14123f0.f77971c[this.f101130b]), (InterfaceC13561z0) C18598a.m90016e(c20384a3.f100457c[this.f101130b]), c20384a3.m96188n(), c20384a3.m96187m(), c20384a3.f100462h.f100475a);
            return 3;
        }
        if (!interfaceC20513w3.mo629a()) {
            return 0;
        }
        m96880d(interfaceC20513w3, c20458n);
        if (!zM74380c || m96896u()) {
            m96855E(interfaceC20513w3 == this.f101129a);
        }
        return 1;
    }

    /* JADX INFO: renamed from: L */
    public void m96862L() {
        if (!m96850z(this.f101129a)) {
            m96855E(true);
        }
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 == null || m96850z(interfaceC20513w3)) {
            return;
        }
        m96855E(false);
    }

    /* JADX INFO: renamed from: M */
    public void m96863M(C20384a3 c20384a3, long j10) throws C20471p0 {
        InterfaceC20513w3 interfaceC20513w3M96887l = m96887l(c20384a3);
        if (interfaceC20513w3M96887l != null) {
            interfaceC20513w3M96887l.mo96447y(j10);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m96864N(long j10) {
        int i10;
        if (m96850z(this.f101129a) && (i10 = this.f101132d) != 4 && i10 != 2) {
            m96866P(this.f101129a, j10);
        }
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 == null || !m96850z(interfaceC20513w3) || this.f101132d == 3) {
            return;
        }
        m96866P(this.f101131c, j10);
    }

    /* JADX INFO: renamed from: O */
    public void m96865O(C20384a3 c20384a3, long j10) {
        m96866P((InterfaceC20513w3) C18598a.m90016e(m96887l(c20384a3)), j10);
    }

    /* JADX INFO: renamed from: P */
    public final void m96866P(InterfaceC20513w3 interfaceC20513w3, long j10) {
        interfaceC20513w3.mo96438k();
        if (interfaceC20513w3 instanceof C13826i) {
            ((C13826i) interfaceC20513w3).m73335H0(j10);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m96867Q(float f10, float f11) throws C20471p0 {
        this.f101129a.mo69938v(f10, f11);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            interfaceC20513w3.mo69938v(f10, f11);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m96868R(C20391b4 c20391b4) throws C20471p0 {
        this.f101129a.mo641p(18, c20391b4);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            interfaceC20513w3.mo641p(18, c20391b4);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m96869S(AbstractC17569k0 abstractC17569k0) {
        this.f101129a.mo96419N(abstractC17569k0);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            interfaceC20513w3.mo96419N(abstractC17569k0);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m96870T(InterfaceC15225v interfaceC15225v) throws C20471p0 {
        if (m96888m() != 2) {
            return;
        }
        this.f101129a.mo641p(7, interfaceC15225v);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            interfaceC20513w3.mo641p(7, interfaceC15225v);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m96871U(Object obj) throws C20471p0 {
        if (m96888m() != 2) {
            return;
        }
        int i10 = this.f101132d;
        if (i10 == 4 || i10 == 1) {
            ((InterfaceC20513w3) C18598a.m90016e(this.f101131c)).mo641p(1, obj);
        } else {
            this.f101129a.mo641p(1, obj);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m96872V(float f10) throws C20471p0 {
        if (m96888m() != 1) {
            return;
        }
        this.f101129a.mo641p(2, Float.valueOf(f10));
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            interfaceC20513w3.mo641p(2, Float.valueOf(f10));
        }
    }

    /* JADX INFO: renamed from: W */
    public void m96873W() throws C20471p0 {
        if (this.f101129a.getState() == 1 && this.f101132d != 4) {
            this.f101129a.start();
            return;
        }
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 == null || interfaceC20513w3.getState() != 1 || this.f101132d == 3) {
            return;
        }
        this.f101131c.start();
    }

    /* JADX INFO: renamed from: X */
    public void m96874X() {
        int i10;
        C18598a.m90018g(!m96896u());
        if (m96850z(this.f101129a)) {
            i10 = 3;
        } else {
            InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
            i10 = (interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) ? 2 : 4;
        }
        this.f101132d = i10;
    }

    /* JADX INFO: renamed from: Y */
    public void m96875Y() {
        if (m96850z(this.f101129a)) {
            m96883g(this.f101129a);
        }
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) {
            return;
        }
        m96883g(this.f101131c);
    }

    /* JADX INFO: renamed from: Z */
    public final void m96876Z(boolean z10) throws C20471p0 {
        if (z10) {
            ((InterfaceC20513w3) C18598a.m90016e(this.f101131c)).mo641p(17, this.f101129a);
        } else {
            this.f101129a.mo641p(17, C18598a.m90016e(this.f101131c));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m96877a(C20384a3 c20384a3) {
        InterfaceC20513w3 interfaceC20513w3M96887l = m96887l(c20384a3);
        return interfaceC20513w3M96887l == null || interfaceC20513w3M96887l.mo96436i() || interfaceC20513w3M96887l.mo631c() || interfaceC20513w3M96887l.mo629a();
    }

    /* JADX INFO: renamed from: b */
    public void m96878b(C20458n c20458n) throws C20471p0 {
        m96880d(this.f101129a, c20458n);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 != null) {
            boolean z10 = m96850z(interfaceC20513w3) && this.f101132d != 3;
            m96880d(this.f101131c, c20458n);
            m96855E(false);
            if (z10) {
                m96876Z(true);
            }
        }
        this.f101132d = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m96879c(C20458n c20458n) {
        if (m96896u()) {
            int i10 = this.f101132d;
            boolean z10 = i10 == 4 || i10 == 2;
            int i11 = i10 != 4 ? 0 : 1;
            m96880d(z10 ? this.f101129a : (InterfaceC20513w3) C18598a.m90016e(this.f101131c), c20458n);
            m96855E(z10);
            this.f101132d = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m96880d(InterfaceC20513w3 interfaceC20513w3, C20458n c20458n) {
        C18598a.m90018g(this.f101129a == interfaceC20513w3 || this.f101131c == interfaceC20513w3);
        if (m96850z(interfaceC20513w3)) {
            c20458n.m96505a(interfaceC20513w3);
            m96883g(interfaceC20513w3);
            interfaceC20513w3.mo96433d();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m96881e(C20523y3 c20523y3, InterfaceC14142y interfaceC14142y, InterfaceC13561z0 interfaceC13561z0, long j10, boolean z10, boolean z11, long j11, long j12, InterfaceC13505c0.b bVar, C20458n c20458n) throws C20471p0 {
        C1072a[] c1072aArrM96849i = m96849i(interfaceC14142y);
        int i10 = this.f101132d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            this.f101133e = true;
            this.f101129a.mo96420P(c20523y3, c1072aArrM96849i, interfaceC13561z0, j10, z10, z11, j11, j12, bVar);
            c20458n.m96506b(this.f101129a);
        } else {
            this.f101134f = true;
            ((InterfaceC20513w3) C18598a.m90016e(this.f101131c)).mo96420P(c20523y3, c1072aArrM96849i, interfaceC13561z0, j10, z10, z11, j11, j12, bVar);
            c20458n.m96506b(this.f101131c);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m96882f() {
        if (m96850z(this.f101129a)) {
            this.f101129a.mo78531E();
            return;
        }
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        if (interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) {
            return;
        }
        this.f101131c.mo78531E();
    }

    /* JADX INFO: renamed from: g */
    public final void m96883g(InterfaceC20513w3 interfaceC20513w3) {
        if (interfaceC20513w3.getState() == 2) {
            interfaceC20513w3.stop();
        }
    }

    /* JADX INFO: renamed from: h */
    public int m96884h() {
        boolean zM96850z = m96850z(this.f101129a);
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        return (zM96850z ? 1 : 0) + ((interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) ? 0 : 1);
    }

    /* JADX INFO: renamed from: j */
    public long m96885j(long j10, long j11) {
        long jMo69898O = m96850z(this.f101129a) ? this.f101129a.mo69898O(j10, j11) : Long.MAX_VALUE;
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        return (interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) ? jMo69898O : Math.min(jMo69898O, this.f101131c.mo69898O(j10, j11));
    }

    /* JADX INFO: renamed from: k */
    public long m96886k(C20384a3 c20384a3) {
        InterfaceC20513w3 interfaceC20513w3M96887l = m96887l(c20384a3);
        Objects.requireNonNull(interfaceC20513w3M96887l);
        return interfaceC20513w3M96887l.mo96446x();
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC20513w3 m96887l(C20384a3 c20384a3) {
        if (c20384a3 != null && c20384a3.f100457c[this.f101130b] != null) {
            if (this.f101129a.getStream() == c20384a3.f100457c[this.f101130b]) {
                return this.f101129a;
            }
            InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
            if (interfaceC20513w3 != null && interfaceC20513w3.getStream() == c20384a3.f100457c[this.f101130b]) {
                return this.f101131c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m96888m() {
        return this.f101129a.mo96434f();
    }

    /* JADX INFO: renamed from: n */
    public void m96889n(int i10, Object obj, C20384a3 c20384a3) throws C20471p0 {
        ((InterfaceC20513w3) C18598a.m90016e(m96887l(c20384a3))).mo641p(i10, obj);
    }

    /* JADX INFO: renamed from: o */
    public boolean m96890o(C20384a3 c20384a3) {
        return m96891p(c20384a3, this.f101129a) && m96891p(c20384a3, this.f101131c);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m96891p(C20384a3 c20384a3, InterfaceC20513w3 interfaceC20513w3) {
        if (interfaceC20513w3 == null) {
            return true;
        }
        InterfaceC13561z0 interfaceC13561z0 = c20384a3.f100457c[this.f101130b];
        if (interfaceC20513w3.getStream() == null || (interfaceC20513w3.getStream() == interfaceC13561z0 && (interfaceC13561z0 == null || interfaceC20513w3.mo96436i() || m96892q(interfaceC20513w3, c20384a3)))) {
            return true;
        }
        C20384a3 c20384a3M96185k = c20384a3.m96185k();
        return c20384a3M96185k != null && c20384a3M96185k.f100457c[this.f101130b] == interfaceC20513w3.getStream();
    }

    /* JADX INFO: renamed from: q */
    public final boolean m96892q(InterfaceC20513w3 interfaceC20513w3, C20384a3 c20384a3) {
        C20384a3 c20384a3M96185k = c20384a3.m96185k();
        if (c20384a3.f100462h.f100481g && c20384a3M96185k != null && c20384a3M96185k.f100460f) {
            return (interfaceC20513w3 instanceof C13826i) || (interfaceC20513w3 instanceof C13263c) || interfaceC20513w3.mo96446x() >= c20384a3M96185k.m96188n();
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public boolean m96893r(C20384a3 c20384a3) {
        return ((InterfaceC20513w3) C18598a.m90016e(m96887l(c20384a3))).mo96436i();
    }

    /* JADX INFO: renamed from: s */
    public boolean m96894s() {
        return this.f101131c != null;
    }

    /* JADX INFO: renamed from: t */
    public boolean m96895t() {
        boolean zMo629a = m96850z(this.f101129a) ? this.f101129a.mo629a() : true;
        InterfaceC20513w3 interfaceC20513w3 = this.f101131c;
        return (interfaceC20513w3 == null || !m96850z(interfaceC20513w3)) ? zMo629a : zMo629a & this.f101131c.mo629a();
    }

    /* JADX INFO: renamed from: u */
    public boolean m96896u() {
        return m96898w() || m96851A();
    }

    /* JADX INFO: renamed from: v */
    public boolean m96897v(C20384a3 c20384a3) {
        return (m96898w() && m96887l(c20384a3) == this.f101129a) || (m96851A() && m96887l(c20384a3) == this.f101131c);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m96898w() {
        int i10 = this.f101132d;
        return i10 == 2 || i10 == 4;
    }

    /* JADX INFO: renamed from: x */
    public boolean m96899x(C20384a3 c20384a3) {
        return m96887l(c20384a3) != null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m96900y() {
        int i10 = this.f101132d;
        return (i10 == 0 || i10 == 2 || i10 == 4) ? m96850z(this.f101129a) : m96850z((InterfaceC20513w3) C18598a.m90016e(this.f101131c));
    }
}
