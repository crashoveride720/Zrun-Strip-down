package p505o3;

import java.io.IOException;
import java.util.Arrays;
import p472m3.C15880k0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15891q;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: o3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C16644e {

    /* JADX INFO: renamed from: a */
    public final C16643d f86521a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15888o0 f86522b;

    /* JADX INFO: renamed from: c */
    public final int f86523c;

    /* JADX INFO: renamed from: d */
    public final int f86524d;

    /* JADX INFO: renamed from: e */
    public final long f86525e;

    /* JADX INFO: renamed from: f */
    public int f86526f;

    /* JADX INFO: renamed from: g */
    public int f86527g;

    /* JADX INFO: renamed from: h */
    public int f86528h;

    /* JADX INFO: renamed from: i */
    public int f86529i;

    /* JADX INFO: renamed from: j */
    public int f86530j;

    /* JADX INFO: renamed from: k */
    public int f86531k;

    /* JADX INFO: renamed from: l */
    public long f86532l;

    /* JADX INFO: renamed from: m */
    public long[] f86533m;

    /* JADX INFO: renamed from: n */
    public int[] f86534n;

    public C16644e(int i10, C16643d c16643d, InterfaceC15888o0 interfaceC15888o0) {
        this.f86521a = c16643d;
        int iM83430b = c16643d.m83430b();
        boolean z10 = true;
        if (iM83430b != 1 && iM83430b != 2) {
            z10 = false;
        }
        C18598a.m90012a(z10);
        this.f86523c = m83431d(i10, iM83430b == 2 ? 1667497984 : 1651965952);
        this.f86525e = c16643d.m83429a();
        this.f86522b = interfaceC15888o0;
        this.f86524d = iM83430b == 2 ? m83431d(i10, 1650720768) : -1;
        this.f86532l = -1L;
        this.f86533m = new long[512];
        this.f86534n = new int[512];
        this.f86526f = c16643d.f86518e;
    }

    /* JADX INFO: renamed from: d */
    public static int m83431d(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    /* JADX INFO: renamed from: a */
    public void m83432a() {
        this.f86529i++;
    }

    /* JADX INFO: renamed from: b */
    public void m83433b(long j10, boolean z10) {
        if (this.f86532l == -1) {
            this.f86532l = j10;
        }
        if (z10) {
            if (this.f86531k == this.f86534n.length) {
                long[] jArr = this.f86533m;
                this.f86533m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.f86534n;
                this.f86534n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.f86533m;
            int i10 = this.f86531k;
            jArr2[i10] = j10;
            this.f86534n[i10] = this.f86530j;
            this.f86531k = i10 + 1;
        }
        this.f86530j++;
    }

    /* JADX INFO: renamed from: c */
    public void m83434c() {
        int i10;
        this.f86533m = Arrays.copyOf(this.f86533m, this.f86531k);
        this.f86534n = Arrays.copyOf(this.f86534n, this.f86531k);
        if (!m83441k() || this.f86521a.f86520g == 0 || (i10 = this.f86531k) <= 0) {
            return;
        }
        this.f86526f = i10;
    }

    /* JADX INFO: renamed from: e */
    public final long m83435e(int i10) {
        return (this.f86525e * ((long) i10)) / ((long) this.f86526f);
    }

    /* JADX INFO: renamed from: f */
    public long m83436f() {
        return m83435e(this.f86529i);
    }

    /* JADX INFO: renamed from: g */
    public long m83437g() {
        return m83435e(1);
    }

    /* JADX INFO: renamed from: h */
    public final C15880k0 m83438h(int i10) {
        return new C15880k0(((long) this.f86534n[i10]) * m83437g(), this.f86533m[i10]);
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC15878j0.a m83439i(long j10) {
        if (this.f86531k == 0) {
            return new InterfaceC15878j0.a(new C15880k0(0L, this.f86532l));
        }
        int iM83437g = (int) (j10 / m83437g());
        int iM90417f = C18643w0.m90417f(this.f86534n, iM83437g, true, true);
        if (this.f86534n[iM90417f] == iM83437g) {
            return new InterfaceC15878j0.a(m83438h(iM90417f));
        }
        C15880k0 c15880k0M83438h = m83438h(iM90417f);
        int i10 = iM90417f + 1;
        return i10 < this.f86533m.length ? new InterfaceC15878j0.a(c15880k0M83438h, m83438h(i10)) : new InterfaceC15878j0.a(c15880k0M83438h);
    }

    /* JADX INFO: renamed from: j */
    public boolean m83440j(int i10) {
        return this.f86523c == i10 || this.f86524d == i10;
    }

    /* JADX INFO: renamed from: k */
    public boolean m83441k() {
        return (this.f86523c & 1651965952) == 1651965952;
    }

    /* JADX INFO: renamed from: l */
    public boolean m83442l() {
        return Arrays.binarySearch(this.f86534n, this.f86529i) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public boolean m83443m(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10 = this.f86528h;
        int iM81267e = i10 - this.f86522b.m81267e(interfaceC15891q, i10, false);
        this.f86528h = iM81267e;
        boolean z10 = iM81267e == 0;
        if (z10) {
            if (this.f86527g > 0) {
                this.f86522b.mo72593b(m83436f(), m83442l() ? 1 : 0, this.f86527g, 0, null);
            }
            m83432a();
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public void m83444n(int i10) {
        this.f86527g = i10;
        this.f86528h = i10;
    }

    /* JADX INFO: renamed from: o */
    public void m83445o(long j10) {
        if (this.f86531k == 0) {
            this.f86529i = 0;
        } else {
            this.f86529i = this.f86534n[C18643w0.m90420g(this.f86533m, j10, true, true)];
        }
    }
}
