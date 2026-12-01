package p321f3;

import androidx.media3.common.C1072a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import kg.C15378l0;
import p359h3.C14113a0;
import p359h3.InterfaceC14142y;
import p416jg.InterfaceC14884g;
import p567q2.C17571l0;
import p614rp.C18248r0;
import p631t2.C18598a;
import p745y2.C20397c4;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13535m0 implements InterfaceC13502b0, InterfaceC13502b0.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13502b0[] f75734a;

    /* JADX INFO: renamed from: b */
    public final boolean[] f75735b;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13522i f75737d;

    /* JADX INFO: renamed from: g */
    public InterfaceC13502b0.a f75740g;

    /* JADX INFO: renamed from: h */
    public C13527j1 f75741h;

    /* JADX INFO: renamed from: j */
    public InterfaceC13500a1 f75743j;

    /* JADX INFO: renamed from: e */
    public final ArrayList<InterfaceC13502b0> f75738e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public final HashMap<C17571l0, C17571l0> f75739f = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap<InterfaceC13561z0, Integer> f75736c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: i */
    public InterfaceC13502b0[] f75742i = new InterfaceC13502b0[0];

    /* JADX INFO: renamed from: f3.m0$a */
    public static final class a extends C14113a0 {

        /* JADX INFO: renamed from: b */
        public final C17571l0 f75744b;

        public a(InterfaceC14142y interfaceC14142y, C17571l0 c17571l0) {
            super(interfaceC14142y);
            this.f75744b = c17571l0;
        }

        @Override // p359h3.InterfaceC14117c0
        /* JADX INFO: renamed from: a */
        public C1072a mo72414a(int i10) {
            return this.f75744b.m85769a(m74347n().mo74341b(i10));
        }

        @Override // p359h3.C14113a0
        public boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.f75744b.equals(((a) obj).f75744b);
            }
            return false;
        }

        @Override // p359h3.InterfaceC14117c0
        /* JADX INFO: renamed from: h */
        public C17571l0 mo72415h() {
            return this.f75744b;
        }

        @Override // p359h3.C14113a0
        public int hashCode() {
            return (super.hashCode() * 31) + this.f75744b.hashCode();
        }

        @Override // p359h3.InterfaceC14142y
        /* JADX INFO: renamed from: k */
        public C1072a mo72416k() {
            return this.f75744b.m85769a(m74347n().mo74346m());
        }
    }

    public C13535m0(InterfaceC13522i interfaceC13522i, long[] jArr, InterfaceC13502b0... interfaceC13502b0Arr) {
        this.f75737d = interfaceC13522i;
        this.f75734a = interfaceC13502b0Arr;
        this.f75743j = interfaceC13522i.empty();
        this.f75735b = new boolean[interfaceC13502b0Arr.length];
        for (int i10 = 0; i10 < interfaceC13502b0Arr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f75735b[i10] = true;
                this.f75734a[i10] = new C13518g1(interfaceC13502b0Arr[i10], j10);
            }
        }
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        return this.f75743j.mo72251a();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        return this.f75743j.mo72252b();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        return this.f75743j.mo72253c();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
        this.f75743j.mo72254d(j10);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        long jMo72257e = this.f75742i[0].mo72257e(j10);
        int i10 = 1;
        while (true) {
            InterfaceC13502b0[] interfaceC13502b0Arr = this.f75742i;
            if (i10 >= interfaceC13502b0Arr.length) {
                return jMo72257e;
            }
            if (interfaceC13502b0Arr[i10].mo72257e(jMo72257e) != jMo72257e) {
                C18248r0.m88772a("Unexpected child seekToUs result.");
                return 0L;
            }
            i10++;
        }
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        if (this.f75738e.isEmpty()) {
            return this.f75743j.mo72255f(c20522y2);
        }
        int size = this.f75738e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f75738e.get(i10).mo72255f(c20522y2);
        }
        return false;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        long j10 = -9223372036854775807L;
        for (InterfaceC13502b0 interfaceC13502b0 : this.f75742i) {
            long jMo72258g = interfaceC13502b0.mo72258g();
            if (jMo72258g == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && interfaceC13502b0.mo72257e(j10) != j10) {
                    C18248r0.m88772a("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j10 == -9223372036854775807L) {
                for (InterfaceC13502b0 interfaceC13502b1 : this.f75742i) {
                    if (interfaceC13502b1 == interfaceC13502b0) {
                        break;
                    }
                    if (interfaceC13502b1.mo72257e(jMo72258g) != jMo72258g) {
                        C18248r0.m88772a("Unexpected child seekToUs result.");
                        return 0L;
                    }
                }
                j10 = jMo72258g;
            } else if (jMo72258g != j10) {
                C18248r0.m88772a("Conflicting discontinuities.");
                return 0L;
            }
        }
        return j10;
    }

    @Override // p321f3.InterfaceC13502b0.a
    /* JADX INFO: renamed from: h */
    public void mo72265h(InterfaceC13502b0 interfaceC13502b0) {
        this.f75738e.remove(interfaceC13502b0);
        if (!this.f75738e.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (InterfaceC13502b0 interfaceC13502b1 : this.f75734a) {
            i10 += interfaceC13502b1.mo72260k().f75720a;
        }
        C17571l0[] c17571l0Arr = new C17571l0[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            InterfaceC13502b0[] interfaceC13502b0Arr = this.f75734a;
            if (i11 >= interfaceC13502b0Arr.length) {
                this.f75741h = new C13527j1(c17571l0Arr);
                ((InterfaceC13502b0.a) C18598a.m90016e(this.f75740g)).mo72265h(this);
                return;
            }
            C13527j1 c13527j1Mo72260k = interfaceC13502b0Arr[i11].mo72260k();
            int i13 = c13527j1Mo72260k.f75720a;
            int i14 = 0;
            while (i14 < i13) {
                C17571l0 c17571l0M72396b = c13527j1Mo72260k.m72396b(i14);
                C1072a[] c1072aArr = new C1072a[c17571l0M72396b.f89556a];
                for (int i15 = 0; i15 < c17571l0M72396b.f89556a; i15++) {
                    C1072a c1072aM85769a = c17571l0M72396b.m85769a(i15);
                    C1072a.b bVarM5405b = c1072aM85769a.m5405b();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(SystemInfoUtil.COLON);
                    String str = c1072aM85769a.f4690a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    c1072aArr[i15] = bVarM5405b.m5474j0(sb2.toString()).m5454P();
                }
                C17571l0 c17571l0 = new C17571l0(i11 + SystemInfoUtil.COLON + c17571l0M72396b.f89557b, c1072aArr);
                this.f75739f.put(c17571l0, c17571l0M72396b);
                c17571l0Arr[i12] = c17571l0;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() throws IOException {
        for (InterfaceC13502b0 interfaceC13502b0 : this.f75734a) {
            interfaceC13502b0.mo72259i();
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        return (C13527j1) C18598a.m90016e(this.f75741h);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
        for (InterfaceC13502b0 interfaceC13502b0 : this.f75742i) {
            interfaceC13502b0.mo72261m(j10, z10);
        }
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC13502b0 m72412n(int i10) {
        boolean z10 = this.f75735b[i10];
        InterfaceC13502b0[] interfaceC13502b0Arr = this.f75734a;
        return z10 ? ((C13518g1) interfaceC13502b0Arr[i10]).m72370l() : interfaceC13502b0Arr[i10];
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        InterfaceC13502b0[] interfaceC13502b0Arr = this.f75742i;
        return (interfaceC13502b0Arr.length > 0 ? interfaceC13502b0Arr[0] : this.f75734a[0]).mo72262o(j10, c20397c4);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        int[] iArr = new int[interfaceC14142yArr.length];
        int[] iArr2 = new int[interfaceC14142yArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < interfaceC14142yArr.length; i11++) {
            InterfaceC13561z0 interfaceC13561z0 = interfaceC13561z0Arr[i11];
            Integer num = interfaceC13561z0 == null ? null : this.f75736c.get(interfaceC13561z0);
            iArr[i11] = num == null ? -1 : num.intValue();
            InterfaceC14142y interfaceC14142y = interfaceC14142yArr[i11];
            if (interfaceC14142y != null) {
                String str = interfaceC14142y.mo72415h().f89557b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(SystemInfoUtil.COLON)));
            } else {
                iArr2[i11] = -1;
            }
        }
        this.f75736c.clear();
        int length = interfaceC14142yArr.length;
        InterfaceC13561z0[] interfaceC13561z0Arr2 = new InterfaceC13561z0[length];
        InterfaceC13561z0[] interfaceC13561z0Arr3 = new InterfaceC13561z0[interfaceC14142yArr.length];
        InterfaceC14142y[] interfaceC14142yArr2 = new InterfaceC14142y[interfaceC14142yArr.length];
        ArrayList arrayList = new ArrayList(this.f75734a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f75734a.length) {
            for (int i13 = i10; i13 < interfaceC14142yArr.length; i13++) {
                interfaceC13561z0Arr3[i13] = iArr[i13] == i12 ? interfaceC13561z0Arr[i13] : null;
                if (iArr2[i13] == i12) {
                    InterfaceC14142y interfaceC14142y2 = (InterfaceC14142y) C18598a.m90016e(interfaceC14142yArr[i13]);
                    interfaceC14142yArr2[i13] = new a(interfaceC14142y2, (C17571l0) C18598a.m90016e(this.f75739f.get(interfaceC14142y2.mo72415h())));
                } else {
                    interfaceC14142yArr2[i13] = null;
                }
            }
            int i14 = i12;
            long jMo72263p = this.f75734a[i12].mo72263p(interfaceC14142yArr2, zArr, interfaceC13561z0Arr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jMo72263p;
            } else if (jMo72263p != j11) {
                C18248r0.m88772a("Children enabled at different positions.");
                return 0L;
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < interfaceC14142yArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    InterfaceC13561z0 interfaceC13561z1 = (InterfaceC13561z0) C18598a.m90016e(interfaceC13561z0Arr3[i15]);
                    interfaceC13561z0Arr2[i15] = interfaceC13561z0Arr3[i15];
                    this.f75736c.put(interfaceC13561z1, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    C18598a.m90018g(interfaceC13561z0Arr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(this.f75734a[i14]);
            }
            i12 = i14 + 1;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(interfaceC13561z0Arr2, i16, interfaceC13561z0Arr, i16, length);
        this.f75742i = (InterfaceC13502b0[]) arrayList.toArray(new InterfaceC13502b0[i16]);
        this.f75743j = this.f75737d.mo72374a(arrayList, C15378l0.m79565h(arrayList, new InterfaceC14884g() { // from class: f3.l0
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return ((InterfaceC13502b0) obj).mo72260k().m72397c();
            }
        }));
        return j11;
    }

    @Override // p321f3.InterfaceC13500a1.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo72256j(InterfaceC13502b0 interfaceC13502b0) {
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75740g)).mo72256j(this);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        this.f75740g = aVar;
        Collections.addAll(this.f75738e, this.f75734a);
        for (InterfaceC13502b0 interfaceC13502b0 : this.f75734a) {
            interfaceC13502b0.mo72264v(this, j10);
        }
    }
}
