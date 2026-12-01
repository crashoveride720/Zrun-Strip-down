package p321f3;

import androidx.media3.common.C1072a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p359h3.InterfaceC14142y;
import p384i3.C14474l;
import p384i3.InterfaceC14472j;
import p404j3.InterfaceExecutorC14734a;
import p567q2.C17549a0;
import p567q2.C17571l0;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p671v2.C19188l;
import p671v2.C19189m;
import p671v2.C19202z;
import p671v2.InterfaceC19176a0;
import p671v2.InterfaceC19182f;
import p692w2.C19652f;
import p745y2.C20397c4;
import p745y2.C20507v2;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C13509d1 implements InterfaceC13502b0, C14474l.b<c> {

    /* JADX INFO: renamed from: a */
    public final C19189m f75609a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19182f.a f75610b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19176a0 f75611c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14472j f75612d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13526j0.a f75613e;

    /* JADX INFO: renamed from: f */
    public final C13527j1 f75614f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<b> f75615g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public final long f75616h;

    /* JADX INFO: renamed from: i */
    public final C14474l f75617i;

    /* JADX INFO: renamed from: j */
    public final C1072a f75618j;

    /* JADX INFO: renamed from: k */
    public final boolean f75619k;

    /* JADX INFO: renamed from: l */
    public boolean f75620l;

    /* JADX INFO: renamed from: m */
    public byte[] f75621m;

    /* JADX INFO: renamed from: n */
    public int f75622n;

    /* JADX INFO: renamed from: f3.d1$b */
    public final class b implements InterfaceC13561z0 {

        /* JADX INFO: renamed from: a */
        public int f75623a;

        /* JADX INFO: renamed from: b */
        public boolean f75624b;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m72325a() {
            if (this.f75624b) {
                return;
            }
            C13509d1.this.f75613e.m72383i(C17549a0.m85621j(C13509d1.this.f75618j.f4704o), C13509d1.this.f75618j, 0, null, 0L);
            this.f75624b = true;
        }

        /* JADX INFO: renamed from: b */
        public void m72326b() {
            if (this.f75623a == 2) {
                this.f75623a = 1;
            }
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: c */
        public boolean mo72311c() {
            return C13509d1.this.f75620l;
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: d */
        public void mo72312d() throws IOException {
            C13509d1 c13509d1 = C13509d1.this;
            if (c13509d1.f75619k) {
                return;
            }
            c13509d1.f75617i.m75745j();
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: e */
        public int mo72313e(long j10) {
            m72325a();
            if (j10 <= 0 || this.f75623a == 2) {
                return 0;
            }
            this.f75623a = 2;
            return 1;
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: f */
        public int mo72314f(C20507v2 c20507v2, C19652f c19652f, int i10) {
            m72325a();
            C13509d1 c13509d1 = C13509d1.this;
            boolean z10 = c13509d1.f75620l;
            if (z10 && c13509d1.f75621m == null) {
                this.f75623a = 2;
            }
            int i11 = this.f75623a;
            if (i11 == 2) {
                c19652f.m94041e(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                c20507v2.f101089b = c13509d1.f75618j;
                this.f75623a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            C18598a.m90016e(c13509d1.f75621m);
            c19652f.m94041e(1);
            c19652f.f98247f = 0L;
            if ((i10 & 4) == 0) {
                c19652f.m94057t(C13509d1.this.f75622n);
                ByteBuffer byteBuffer = c19652f.f98245d;
                C13509d1 c13509d2 = C13509d1.this;
                byteBuffer.put(c13509d2.f75621m, 0, c13509d2.f75622n);
            }
            if ((i10 & 1) == 0) {
                this.f75623a = 2;
            }
            return -4;
        }
    }

    /* JADX INFO: renamed from: f3.d1$c */
    public static final class c implements C14474l.e {

        /* JADX INFO: renamed from: a */
        public final long f75626a = C13556x.m72555a();

        /* JADX INFO: renamed from: b */
        public final C19189m f75627b;

        /* JADX INFO: renamed from: c */
        public final C19202z f75628c;

        /* JADX INFO: renamed from: d */
        public byte[] f75629d;

        public c(C19189m c19189m, InterfaceC19182f interfaceC19182f) {
            this.f75627b = c19189m;
            this.f75628c = new C19202z(interfaceC19182f);
        }

        @Override // p384i3.C14474l.e
        /* JADX INFO: renamed from: a */
        public void mo72329a() throws IOException {
            this.f75628c.m92738r();
            try {
                this.f75628c.mo72531l(this.f75627b);
                int i10 = 0;
                while (true) {
                    C19202z c19202z = this.f75628c;
                    if (i10 == -1) {
                        return;
                    }
                    int iM92735o = (int) c19202z.m92735o();
                    byte[] bArr = this.f75629d;
                    if (bArr == null) {
                        this.f75629d = new byte[1024];
                    } else if (iM92735o == bArr.length) {
                        this.f75629d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    C19202z c19202z2 = this.f75628c;
                    byte[] bArr2 = this.f75629d;
                    i10 = c19202z2.read(bArr2, iM92735o, bArr2.length - iM92735o);
                }
            } finally {
                C19188l.m92685a(this.f75628c);
            }
        }

        @Override // p384i3.C14474l.e
        /* JADX INFO: renamed from: b */
        public void mo72330b() {
        }
    }

    public C13509d1(C19189m c19189m, InterfaceC19182f.a aVar, InterfaceC19176a0 interfaceC19176a0, C1072a c1072a, long j10, InterfaceC14472j interfaceC14472j, InterfaceC13526j0.a aVar2, boolean z10, InterfaceExecutorC14734a interfaceExecutorC14734a) {
        this.f75609a = c19189m;
        this.f75610b = aVar;
        this.f75611c = interfaceC19176a0;
        this.f75618j = c1072a;
        this.f75616h = j10;
        this.f75612d = interfaceC14472j;
        this.f75613e = aVar2;
        this.f75619k = z10;
        this.f75614f = new C13527j1(new C17571l0(c1072a));
        this.f75617i = interfaceExecutorC14734a != null ? new C14474l(interfaceExecutorC14734a) : new C14474l("SingleSampleMediaPeriod");
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        return (this.f75620l || this.f75617i.m75744i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        return this.f75617i.m75744i();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        return this.f75620l ? Long.MIN_VALUE : 0L;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        for (int i10 = 0; i10 < this.f75615g.size(); i10++) {
            this.f75615g.get(i10).m72326b();
        }
        return j10;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        if (this.f75620l || this.f75617i.m75744i() || this.f75617i.m75743h()) {
            return false;
        }
        InterfaceC19182f interfaceC19182fMo92679a = this.f75610b.mo92679a();
        InterfaceC19176a0 interfaceC19176a0 = this.f75611c;
        if (interfaceC19176a0 != null) {
            interfaceC19182fMo92679a.mo72532n(interfaceC19176a0);
        }
        this.f75617i.m75749n(new c(this.f75609a, interfaceC19182fMo92679a), this, this.f75612d.mo75733a(1));
        return true;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        return -9223372036854775807L;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() {
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo72321s(c cVar, long j10, long j11, boolean z10) {
        C19202z c19202z = cVar.f75628c;
        C13556x c13556x = new C13556x(cVar.f75626a, cVar.f75627b, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o());
        this.f75612d.m75735b(cVar.f75626a);
        this.f75613e.m72385k(c13556x, 1, -1, null, 0, null, 0L, this.f75616h);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        return this.f75614f;
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo72320r(c cVar, long j10, long j11) {
        this.f75622n = (int) cVar.f75628c.m92735o();
        this.f75621m = (byte[]) C18598a.m90016e(cVar.f75629d);
        this.f75620l = true;
        C19202z c19202z = cVar.f75628c;
        C13556x c13556x = new C13556x(cVar.f75626a, cVar.f75627b, c19202z.m92736p(), c19202z.m92737q(), j10, j11, this.f75622n);
        this.f75612d.m75735b(cVar.f75626a);
        this.f75613e.m72387m(c13556x, 1, -1, this.f75618j, 0, null, 0L, this.f75616h);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C14474l.c mo72319q(c cVar, long j10, long j11, IOException iOException, int i10) {
        C14474l.c cVarM75740g;
        C19202z c19202z = cVar.f75628c;
        C13556x c13556x = new C13556x(cVar.f75626a, cVar.f75627b, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o());
        long jMo75734c = this.f75612d.mo75734c(new InterfaceC14472j.a(c13556x, new C13499a0(1, -1, this.f75618j, 0, null, 0L, C18643w0.m90425h1(this.f75616h)), iOException, i10));
        boolean z10 = jMo75734c == -9223372036854775807L || i10 >= this.f75612d.mo75733a(1);
        if (this.f75619k && z10) {
            C18642w.m90345j("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f75620l = true;
            cVarM75740g = C14474l.f79556f;
        } else {
            cVarM75740g = jMo75734c != -9223372036854775807L ? C14474l.m75740g(false, jMo75734c) : C14474l.f79557g;
        }
        C14474l.c cVar2 = cVarM75740g;
        boolean zM75752c = cVar2.m75752c();
        this.f75613e.m72389o(c13556x, 1, -1, this.f75618j, 0, null, 0L, this.f75616h, iOException, !zM75752c);
        if (!zM75752c) {
            this.f75612d.m75735b(cVar.f75626a);
        }
        return cVar2;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        return j10;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < interfaceC14142yArr.length; i10++) {
            InterfaceC13561z0 interfaceC13561z0 = interfaceC13561z0Arr[i10];
            if (interfaceC13561z0 != null && (interfaceC14142yArr[i10] == null || !zArr[i10])) {
                this.f75615g.remove(interfaceC13561z0);
                interfaceC13561z0Arr[i10] = null;
            }
            if (interfaceC13561z0Arr[i10] == null && interfaceC14142yArr[i10] != null) {
                b bVar = new b();
                this.f75615g.add(bVar);
                interfaceC13561z0Arr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo72322t(c cVar, long j10, long j11, int i10) {
        C19202z c19202z = cVar.f75628c;
        this.f75613e.m72391q(i10 == 0 ? new C13556x(cVar.f75626a, cVar.f75627b, j10) : new C13556x(cVar.f75626a, cVar.f75627b, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o()), 1, -1, this.f75618j, 0, null, 0L, this.f75616h, i10);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        aVar.mo72265h(this);
    }

    /* JADX INFO: renamed from: w */
    public void m72324w() {
        this.f75617i.m75747l();
    }
}
