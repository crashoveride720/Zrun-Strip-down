package id;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15388p0;
import kg.AbstractC15407z;
import kg.InterfaceC15386o0;
import p438kd.InterfaceC15300e;
import p456ld.C15710s;
import p456ld.InterfaceC15684d;
import p603rc.C18077o0;
import p603rc.InterfaceC18082r;
import p640tb.AbstractC18809l3;

/* JADX INFO: renamed from: id.a */
/* JADX INFO: loaded from: classes3.dex */
public class C14585a extends AbstractC14589c {

    /* JADX INFO: renamed from: h */
    public final InterfaceC15300e f79830h;

    /* JADX INFO: renamed from: i */
    public final long f79831i;

    /* JADX INFO: renamed from: j */
    public final long f79832j;

    /* JADX INFO: renamed from: k */
    public final long f79833k;

    /* JADX INFO: renamed from: l */
    public final int f79834l;

    /* JADX INFO: renamed from: m */
    public final int f79835m;

    /* JADX INFO: renamed from: n */
    public final float f79836n;

    /* JADX INFO: renamed from: o */
    public final float f79837o;

    /* JADX INFO: renamed from: p */
    public final AbstractC15407z<a> f79838p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC15684d f79839q;

    /* JADX INFO: renamed from: r */
    public float f79840r;

    /* JADX INFO: renamed from: s */
    public int f79841s;

    /* JADX INFO: renamed from: t */
    public int f79842t;

    /* JADX INFO: renamed from: u */
    public long f79843u;

    /* JADX INFO: renamed from: id.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f79844a;

        /* JADX INFO: renamed from: b */
        public final long f79845b;

        public a(long j10, long j11) {
            this.f79844a = j10;
            this.f79845b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f79844a == aVar.f79844a && this.f79845b == aVar.f79845b;
        }

        public int hashCode() {
            return (((int) this.f79844a) * 31) + ((int) this.f79845b);
        }
    }

    public C14585a(C18077o0 c18077o0, int[] iArr, int i10, InterfaceC15300e interfaceC15300e, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List<a> list, InterfaceC15684d interfaceC15684d) {
        long j13;
        super(c18077o0, iArr, i10);
        if (j12 < j10) {
            C15710s.m80717i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f79830h = interfaceC15300e;
        this.f79831i = j10 * 1000;
        this.f79832j = j11 * 1000;
        this.f79833k = j13 * 1000;
        this.f79834l = i11;
        this.f79835m = i12;
        this.f79836n = f10;
        this.f79837o = f11;
        this.f79838p = AbstractC15407z.m79735w(list);
        this.f79839q = interfaceC15684d;
        this.f79840r = 1.0f;
        this.f79842t = 0;
        this.f79843u = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: o */
    public static void m75920o(List<AbstractC15407z.a<a>> list, long[] jArr) {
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

    /* JADX INFO: renamed from: p */
    public static AbstractC15407z<AbstractC15407z<a>> m75921p(InterfaceC14603q.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC14603q.a aVar : aVarArr) {
            if (aVar == null || aVar.f79964b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
                aVarM79731s.mo79454a(new a(0L, 0L));
                arrayList.add(aVarM79731s);
            }
        }
        long[][] jArrM75922q = m75922q(aVarArr);
        int[] iArr = new int[jArrM75922q.length];
        long[] jArr = new long[jArrM75922q.length];
        for (int i10 = 0; i10 < jArrM75922q.length; i10++) {
            long[] jArr2 = jArrM75922q[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m75920o(arrayList, jArr);
        AbstractC15407z<Integer> abstractC15407zM75923r = m75923r(jArrM75922q);
        for (int i11 = 0; i11 < abstractC15407zM75923r.size(); i11++) {
            int iIntValue = abstractC15407zM75923r.get(i11).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrM75922q[iIntValue][i12];
            m75920o(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        m75920o(arrayList, jArr);
        AbstractC15407z.a aVarM79731s2 = AbstractC15407z.m79731s();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            AbstractC15407z.a aVar2 = (AbstractC15407z.a) arrayList.get(i14);
            aVarM79731s2.mo79454a(aVar2 == null ? AbstractC15407z.m79719C() : aVar2.m79747m());
        }
        return aVarM79731s2.m79747m();
    }

    /* JADX INFO: renamed from: q */
    public static long[][] m75922q(InterfaceC14603q.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            InterfaceC14603q.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f79964b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f79964b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    jArr[i10][i11] = aVar.f79963a.m88217b(iArr[i11]).f95610h;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC15407z<Integer> m75923r(long[][] jArr) {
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

    @Override // id.AbstractC14589c, id.InterfaceC14603q
    /* JADX INFO: renamed from: d */
    public void mo75924d() {
    }

    @Override // id.InterfaceC14603q
    /* JADX INFO: renamed from: e */
    public int mo75925e() {
        return this.f79841s;
    }

    @Override // id.AbstractC14589c, id.InterfaceC14603q
    /* JADX INFO: renamed from: f */
    public void mo75926f(float f10) {
        this.f79840r = f10;
    }

    @Override // id.AbstractC14589c, id.InterfaceC14603q
    /* JADX INFO: renamed from: j */
    public void mo75927j() {
        this.f79843u = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: id.a$b */
    public static class b implements InterfaceC14603q.b {

        /* JADX INFO: renamed from: a */
        public final int f79846a;

        /* JADX INFO: renamed from: b */
        public final int f79847b;

        /* JADX INFO: renamed from: c */
        public final int f79848c;

        /* JADX INFO: renamed from: d */
        public final int f79849d;

        /* JADX INFO: renamed from: e */
        public final int f79850e;

        /* JADX INFO: renamed from: f */
        public final float f79851f;

        /* JADX INFO: renamed from: g */
        public final float f79852g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC15684d f79853h;

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, InterfaceC15684d interfaceC15684d) {
            this.f79846a = i10;
            this.f79847b = i11;
            this.f79848c = i12;
            this.f79849d = i13;
            this.f79850e = i14;
            this.f79851f = f10;
            this.f79852g = f11;
            this.f79853h = interfaceC15684d;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // id.InterfaceC14603q.b
        /* JADX INFO: renamed from: a */
        public final InterfaceC14603q[] mo75928a(InterfaceC14603q.a[] aVarArr, InterfaceC15300e interfaceC15300e, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l3) {
            InterfaceC15300e interfaceC15300e2;
            InterfaceC14603q interfaceC14603qM75929b;
            AbstractC15407z abstractC15407zM75921p = C14585a.m75921p(aVarArr);
            InterfaceC14603q[] interfaceC14603qArr = new InterfaceC14603q[aVarArr.length];
            int i10 = 0;
            while (i10 < aVarArr.length) {
                InterfaceC14603q.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f79964b;
                    if (iArr.length == 0) {
                        interfaceC15300e2 = interfaceC15300e;
                    } else {
                        int length = iArr.length;
                        C18077o0 c18077o0 = aVar.f79963a;
                        if (length == 1) {
                            interfaceC14603qM75929b = new C14604r(c18077o0, iArr[0], aVar.f79965c);
                            interfaceC15300e2 = interfaceC15300e;
                        } else {
                            interfaceC15300e2 = interfaceC15300e;
                            interfaceC14603qM75929b = m75929b(c18077o0, iArr, aVar.f79965c, interfaceC15300e2, (AbstractC15407z) abstractC15407zM75921p.get(i10));
                        }
                        interfaceC14603qArr[i10] = interfaceC14603qM75929b;
                    }
                } else {
                    interfaceC15300e2 = interfaceC15300e;
                }
                i10++;
                interfaceC15300e = interfaceC15300e2;
            }
            return interfaceC14603qArr;
        }

        /* JADX INFO: renamed from: b */
        public C14585a m75929b(C18077o0 c18077o0, int[] iArr, int i10, InterfaceC15300e interfaceC15300e, AbstractC15407z<a> abstractC15407z) {
            return new C14585a(c18077o0, iArr, i10, interfaceC15300e, this.f79846a, this.f79847b, this.f79848c, this.f79849d, this.f79850e, this.f79851f, this.f79852g, abstractC15407z, this.f79853h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, InterfaceC15684d.f83778a);
        }

        public b() {
            this(10000, ErrorCode.ERROR_IVW_ENGINE_UNINI, ErrorCode.ERROR_IVW_ENGINE_UNINI, 0.7f);
        }
    }
}
