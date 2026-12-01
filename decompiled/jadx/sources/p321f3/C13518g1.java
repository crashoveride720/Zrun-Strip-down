package p321f3;

import java.io.IOException;
import p359h3.InterfaceC14142y;
import p631t2.C18598a;
import p692w2.C19652f;
import p745y2.C20397c4;
import p745y2.C20507v2;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C13518g1 implements InterfaceC13502b0, InterfaceC13502b0.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13502b0 f75698a;

    /* JADX INFO: renamed from: b */
    public final long f75699b;

    /* JADX INFO: renamed from: c */
    public InterfaceC13502b0.a f75700c;

    /* JADX INFO: renamed from: f3.g1$a */
    public static final class a implements InterfaceC13561z0 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13561z0 f75701a;

        /* JADX INFO: renamed from: b */
        public final long f75702b;

        public a(InterfaceC13561z0 interfaceC13561z0, long j10) {
            this.f75701a = interfaceC13561z0;
            this.f75702b = j10;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC13561z0 m72372a() {
            return this.f75701a;
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: c */
        public boolean mo72311c() {
            return this.f75701a.mo72311c();
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: d */
        public void mo72312d() throws IOException {
            this.f75701a.mo72312d();
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: e */
        public int mo72313e(long j10) {
            return this.f75701a.mo72313e(j10 - this.f75702b);
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: f */
        public int mo72314f(C20507v2 c20507v2, C19652f c19652f, int i10) {
            int iMo72314f = this.f75701a.mo72314f(c20507v2, c19652f, i10);
            if (iMo72314f == -4) {
                c19652f.f98247f += this.f75702b;
            }
            return iMo72314f;
        }
    }

    public C13518g1(InterfaceC13502b0 interfaceC13502b0, long j10) {
        this.f75698a = interfaceC13502b0;
        this.f75699b = j10;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        long jMo72251a = this.f75698a.mo72251a();
        if (jMo72251a == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo72251a + this.f75699b;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        return this.f75698a.mo72252b();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        long jMo72253c = this.f75698a.mo72253c();
        if (jMo72253c == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo72253c + this.f75699b;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
        this.f75698a.mo72254d(j10 - this.f75699b);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        return this.f75698a.mo72257e(j10 - this.f75699b) + this.f75699b;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        return this.f75698a.mo72255f(c20522y2.m96840a().m96846f(c20522y2.f101118a - this.f75699b).m96844d());
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        long jMo72258g = this.f75698a.mo72258g();
        if (jMo72258g == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jMo72258g + this.f75699b;
    }

    @Override // p321f3.InterfaceC13502b0.a
    /* JADX INFO: renamed from: h */
    public void mo72265h(InterfaceC13502b0 interfaceC13502b0) {
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75700c)).mo72265h(this);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() throws IOException {
        this.f75698a.mo72259i();
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        return this.f75698a.mo72260k();
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC13502b0 m72370l() {
        return this.f75698a;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
        this.f75698a.mo72261m(j10 - this.f75699b, z10);
    }

    @Override // p321f3.InterfaceC13500a1.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo72256j(InterfaceC13502b0 interfaceC13502b0) {
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75700c)).mo72256j(this);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        return this.f75698a.mo72262o(j10 - this.f75699b, c20397c4) + this.f75699b;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        InterfaceC13561z0[] interfaceC13561z0Arr2 = new InterfaceC13561z0[interfaceC13561z0Arr.length];
        int i10 = 0;
        while (true) {
            InterfaceC13561z0 interfaceC13561z0M72372a = null;
            if (i10 >= interfaceC13561z0Arr.length) {
                break;
            }
            a aVar = (a) interfaceC13561z0Arr[i10];
            if (aVar != null) {
                interfaceC13561z0M72372a = aVar.m72372a();
            }
            interfaceC13561z0Arr2[i10] = interfaceC13561z0M72372a;
            i10++;
        }
        long jMo72263p = this.f75698a.mo72263p(interfaceC14142yArr, zArr, interfaceC13561z0Arr2, zArr2, j10 - this.f75699b);
        for (int i11 = 0; i11 < interfaceC13561z0Arr.length; i11++) {
            InterfaceC13561z0 interfaceC13561z0 = interfaceC13561z0Arr2[i11];
            if (interfaceC13561z0 == null) {
                interfaceC13561z0Arr[i11] = null;
            } else {
                InterfaceC13561z0 interfaceC13561z1 = interfaceC13561z0Arr[i11];
                if (interfaceC13561z1 == null || ((a) interfaceC13561z1).m72372a() != interfaceC13561z0) {
                    interfaceC13561z0Arr[i11] = new a(interfaceC13561z0, this.f75699b);
                }
            }
        }
        return jMo72263p + this.f75699b;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        this.f75700c = aVar;
        this.f75698a.mo72264v(this, j10 - this.f75699b);
    }
}
