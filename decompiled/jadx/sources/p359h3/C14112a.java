package p359h3;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15388p0;
import kg.AbstractC15407z;
import kg.InterfaceC15386o0;
import p321f3.InterfaceC13505c0;
import p384i3.InterfaceC14466d;
import p567q2.AbstractC17569k0;
import p567q2.C17571l0;
import p631t2.C18642w;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: h3.a */
/* JADX INFO: loaded from: classes.dex */
public class C14112a extends AbstractC14116c {

    /* JADX INFO: renamed from: i */
    public final InterfaceC14466d f77924i;

    /* JADX INFO: renamed from: j */
    public final long f77925j;

    /* JADX INFO: renamed from: k */
    public final long f77926k;

    /* JADX INFO: renamed from: l */
    public final long f77927l;

    /* JADX INFO: renamed from: m */
    public final int f77928m;

    /* JADX INFO: renamed from: n */
    public final int f77929n;

    /* JADX INFO: renamed from: o */
    public final float f77930o;

    /* JADX INFO: renamed from: p */
    public final float f77931p;

    /* JADX INFO: renamed from: q */
    public final AbstractC15407z<a> f77932q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC18614i f77933r;

    /* JADX INFO: renamed from: s */
    public float f77934s;

    /* JADX INFO: renamed from: t */
    public int f77935t;

    /* JADX INFO: renamed from: u */
    public int f77936u;

    /* JADX INFO: renamed from: v */
    public long f77937v;

    /* JADX INFO: renamed from: w */
    public long f77938w;

    /* JADX INFO: renamed from: h3.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f77939a;

        /* JADX INFO: renamed from: b */
        public final long f77940b;

        public a(long j10, long j11) {
            this.f77939a = j10;
            this.f77940b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f77939a == aVar.f77939a && this.f77940b == aVar.f77940b;
        }

        public int hashCode() {
            return (((int) this.f77939a) * 31) + ((int) this.f77940b);
        }
    }

    public C14112a(C17571l0 c17571l0, int[] iArr, int i10, InterfaceC14466d interfaceC14466d, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List<a> list, InterfaceC18614i interfaceC18614i) {
        long j13;
        super(c17571l0, iArr, i10);
        if (j12 < j10) {
            C18642w.m90344i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f77924i = interfaceC14466d;
        this.f77925j = j10 * 1000;
        this.f77926k = j11 * 1000;
        this.f77927l = j13 * 1000;
        this.f77928m = i11;
        this.f77929n = i12;
        this.f77930o = f10;
        this.f77931p = f11;
        this.f77932q = AbstractC15407z.m79735w(list);
        this.f77933r = interfaceC18614i;
        this.f77934s = 1.0f;
        this.f77936u = 0;
        this.f77937v = -9223372036854775807L;
        this.f77938w = -2147483647L;
    }

    /* JADX INFO: renamed from: p */
    public static void m74331p(List<AbstractC15407z.a<a>> list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC15407z.a<a> aVar = list.get(i10);
            if (aVar != null) {
                aVar.mo79454a(new a(j10, jArr[i10]));
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC15407z<AbstractC15407z<a>> m74332q(InterfaceC14142y.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC14142y.a aVar : aVarArr) {
            if (aVar == null || aVar.f78119b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
                aVarM79731s.mo79454a(new a(0L, 0L));
                arrayList.add(aVarM79731s);
            }
        }
        long[][] jArrM74333r = m74333r(aVarArr);
        int[] iArr = new int[jArrM74333r.length];
        long[] jArr = new long[jArrM74333r.length];
        for (int i10 = 0; i10 < jArrM74333r.length; i10++) {
            long[] jArr2 = jArrM74333r[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m74331p(arrayList, jArr);
        AbstractC15407z<Integer> abstractC15407zM74334s = m74334s(jArrM74333r);
        for (int i11 = 0; i11 < abstractC15407zM74334s.size(); i11++) {
            int iIntValue = abstractC15407zM74334s.get(i11).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrM74333r[iIntValue][i12];
            m74331p(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        m74331p(arrayList, jArr);
        AbstractC15407z.a aVarM79731s2 = AbstractC15407z.m79731s();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            AbstractC15407z.a aVar2 = (AbstractC15407z.a) arrayList.get(i14);
            aVarM79731s2.mo79454a(aVar2 == null ? AbstractC15407z.m79719C() : aVar2.m79747m());
        }
        return aVarM79731s2.m79747m();
    }

    /* JADX INFO: renamed from: r */
    public static long[][] m74333r(InterfaceC14142y.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            InterfaceC14142y.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f78119b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f78119b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f78118a.m85769a(iArr[i11]).f4699j;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC15407z<Integer> m74334s(long[][] jArr) {
        InterfaceC15386o0 interfaceC15386o0Mo79669e = AbstractC15388p0.m79665c().m79670a().mo79669e();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    interfaceC15386o0Mo79669e.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return AbstractC15407z.m79735w(interfaceC15386o0Mo79669e.values());
    }

    @Override // p359h3.AbstractC14116c, p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: d */
    public void mo74335d() {
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: e */
    public int mo74336e() {
        return this.f77935t;
    }

    @Override // p359h3.AbstractC14116c, p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: f */
    public void mo74337f(float f10) {
        this.f77934s = f10;
    }

    @Override // p359h3.AbstractC14116c, p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: j */
    public void mo74338j() {
        this.f77937v = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h3.a$b */
    public static class b implements InterfaceC14142y.b {

        /* JADX INFO: renamed from: a */
        public final int f77941a;

        /* JADX INFO: renamed from: b */
        public final int f77942b;

        /* JADX INFO: renamed from: c */
        public final int f77943c;

        /* JADX INFO: renamed from: d */
        public final int f77944d;

        /* JADX INFO: renamed from: e */
        public final int f77945e;

        /* JADX INFO: renamed from: f */
        public final float f77946f;

        /* JADX INFO: renamed from: g */
        public final float f77947g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC18614i f77948h;

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, InterfaceC18614i interfaceC18614i) {
            this.f77941a = i10;
            this.f77942b = i11;
            this.f77943c = i12;
            this.f77944d = i13;
            this.f77945e = i14;
            this.f77946f = f10;
            this.f77947g = f11;
            this.f77948h = interfaceC18614i;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p359h3.InterfaceC14142y.b
        /* JADX INFO: renamed from: a */
        public final InterfaceC14142y[] mo74339a(InterfaceC14142y.a[] aVarArr, InterfaceC14466d interfaceC14466d, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0) {
            InterfaceC14466d interfaceC14466d2;
            InterfaceC14142y interfaceC14142yM74340b;
            AbstractC15407z abstractC15407zM74332q = C14112a.m74332q(aVarArr);
            InterfaceC14142y[] interfaceC14142yArr = new InterfaceC14142y[aVarArr.length];
            int i10 = 0;
            while (i10 < aVarArr.length) {
                InterfaceC14142y.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f78119b;
                    if (iArr.length == 0) {
                        interfaceC14466d2 = interfaceC14466d;
                    } else {
                        int length = iArr.length;
                        C17571l0 c17571l0 = aVar.f78118a;
                        if (length == 1) {
                            interfaceC14142yM74340b = new C14143z(c17571l0, iArr[0], aVar.f78120c);
                            interfaceC14466d2 = interfaceC14466d;
                        } else {
                            interfaceC14466d2 = interfaceC14466d;
                            interfaceC14142yM74340b = m74340b(c17571l0, iArr, aVar.f78120c, interfaceC14466d2, (AbstractC15407z) abstractC15407zM74332q.get(i10));
                        }
                        interfaceC14142yArr[i10] = interfaceC14142yM74340b;
                    }
                } else {
                    interfaceC14466d2 = interfaceC14466d;
                }
                i10++;
                interfaceC14466d = interfaceC14466d2;
            }
            return interfaceC14142yArr;
        }

        /* JADX INFO: renamed from: b */
        public C14112a m74340b(C17571l0 c17571l0, int[] iArr, int i10, InterfaceC14466d interfaceC14466d, AbstractC15407z<a> abstractC15407z) {
            return new C14112a(c17571l0, iArr, i10, interfaceC14466d, this.f77941a, this.f77942b, this.f77943c, this.f77944d, this.f77945e, this.f77946f, this.f77947g, abstractC15407z, this.f77948h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, InterfaceC18614i.f94451a);
        }

        public b() {
            this(10000, ErrorCode.ERROR_IVW_ENGINE_UNINI, ErrorCode.ERROR_IVW_ENGINE_UNINI, 0.7f);
        }
    }
}
