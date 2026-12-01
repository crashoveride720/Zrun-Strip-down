package p294e1;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p023b1.C1450d;
import p023b1.C1451e;
import p023b1.C1455i;
import p319f1.C13471b;
import p319f1.C13474e;
import p319f1.C13477h;
import p319f1.C13478i;

/* JADX INFO: renamed from: e1.f */
/* JADX INFO: loaded from: classes.dex */
public class C13246f extends C13254n {

    /* JADX INFO: renamed from: Y0 */
    public int f74557Y0;

    /* JADX INFO: renamed from: c1 */
    public int f74561c1;

    /* JADX INFO: renamed from: d1 */
    public int f74562d1;

    /* JADX INFO: renamed from: e1 */
    public int f74563e1;

    /* JADX INFO: renamed from: f1 */
    public int f74564f1;

    /* JADX INFO: renamed from: W0 */
    public C13471b f74555W0 = new C13471b(this);

    /* JADX INFO: renamed from: X0 */
    public C13474e f74556X0 = new C13474e(this);

    /* JADX INFO: renamed from: Z0 */
    public C13471b.b f74558Z0 = null;

    /* JADX INFO: renamed from: a1 */
    public boolean f74559a1 = false;

    /* JADX INFO: renamed from: b1 */
    public C1450d f74560b1 = new C1450d();

    /* JADX INFO: renamed from: g1 */
    public int f74565g1 = 0;

    /* JADX INFO: renamed from: h1 */
    public int f74566h1 = 0;

    /* JADX INFO: renamed from: i1 */
    public C13243c[] f74567i1 = new C13243c[4];

    /* JADX INFO: renamed from: j1 */
    public C13243c[] f74568j1 = new C13243c[4];

    /* JADX INFO: renamed from: k1 */
    public boolean f74569k1 = false;

    /* JADX INFO: renamed from: l1 */
    public boolean f74570l1 = false;

    /* JADX INFO: renamed from: m1 */
    public boolean f74571m1 = false;

    /* JADX INFO: renamed from: n1 */
    public int f74572n1 = 0;

    /* JADX INFO: renamed from: o1 */
    public int f74573o1 = 0;

    /* JADX INFO: renamed from: p1 */
    public int f74574p1 = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;

    /* JADX INFO: renamed from: q1 */
    public boolean f74575q1 = false;

    /* JADX INFO: renamed from: r1 */
    public boolean f74576r1 = false;

    /* JADX INFO: renamed from: s1 */
    public boolean f74577s1 = false;

    /* JADX INFO: renamed from: t1 */
    public int f74578t1 = 0;

    /* JADX INFO: renamed from: u1 */
    public WeakReference<C13244d> f74579u1 = null;

    /* JADX INFO: renamed from: v1 */
    public WeakReference<C13244d> f74580v1 = null;

    /* JADX INFO: renamed from: w1 */
    public WeakReference<C13244d> f74581w1 = null;

    /* JADX INFO: renamed from: x1 */
    public WeakReference<C13244d> f74582x1 = null;

    /* JADX INFO: renamed from: y1 */
    public HashSet<C13245e> f74583y1 = new HashSet<>();

    /* JADX INFO: renamed from: z1 */
    public C13471b.a f74584z1 = new C13471b.a();

    /* JADX INFO: renamed from: Y1 */
    public static boolean m71187Y1(int i10, C13245e c13245e, C13471b.b bVar, C13471b.a aVar, int i11) {
        int i12;
        int i13;
        if (bVar == null) {
            return false;
        }
        if (c13245e.m71114X() == 8 || (c13245e instanceof C13248h) || (c13245e instanceof C13241a)) {
            aVar.f75446e = 0;
            aVar.f75447f = 0;
            return false;
        }
        aVar.f75442a = c13245e.m71072C();
        aVar.f75443b = c13245e.m71110V();
        aVar.f75444c = c13245e.m71116Y();
        aVar.f75445d = c13245e.m71184z();
        aVar.f75450i = false;
        aVar.f75451j = i11;
        C13245e.b bVar2 = aVar.f75442a;
        C13245e.b bVar3 = C13245e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f75443b == bVar3;
        boolean z12 = z10 && c13245e.f74508f0 > LlmConfig.TEMPERATURE_MIN;
        boolean z13 = z11 && c13245e.f74508f0 > LlmConfig.TEMPERATURE_MIN;
        if (z10 && c13245e.m71124c0(0) && c13245e.f74541w == 0 && !z12) {
            aVar.f75442a = C13245e.b.WRAP_CONTENT;
            if (z11 && c13245e.f74543x == 0) {
                aVar.f75442a = C13245e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && c13245e.m71124c0(1) && c13245e.f74543x == 0 && !z13) {
            aVar.f75443b = C13245e.b.WRAP_CONTENT;
            if (z10 && c13245e.f74541w == 0) {
                aVar.f75443b = C13245e.b.FIXED;
            }
            z11 = false;
        }
        if (c13245e.mo71037p0()) {
            aVar.f75442a = C13245e.b.FIXED;
            z10 = false;
        }
        if (c13245e.mo71038q0()) {
            aVar.f75443b = C13245e.b.FIXED;
            z11 = false;
        }
        if (z12) {
            if (c13245e.f74545y[0] == 4) {
                aVar.f75442a = C13245e.b.FIXED;
            } else if (!z11) {
                C13245e.b bVar4 = aVar.f75443b;
                C13245e.b bVar5 = C13245e.b.FIXED;
                if (bVar4 == bVar5) {
                    i13 = aVar.f75445d;
                } else {
                    aVar.f75442a = C13245e.b.WRAP_CONTENT;
                    bVar.mo3531b(c13245e, aVar);
                    i13 = aVar.f75447f;
                }
                aVar.f75442a = bVar5;
                aVar.f75444c = (int) (c13245e.m71180x() * i13);
            }
        }
        if (z13) {
            if (c13245e.f74545y[1] == 4) {
                aVar.f75443b = C13245e.b.FIXED;
            } else if (!z10) {
                C13245e.b bVar6 = aVar.f75442a;
                C13245e.b bVar7 = C13245e.b.FIXED;
                if (bVar6 == bVar7) {
                    i12 = aVar.f75444c;
                } else {
                    aVar.f75443b = C13245e.b.WRAP_CONTENT;
                    bVar.mo3531b(c13245e, aVar);
                    i12 = aVar.f75446e;
                }
                aVar.f75443b = bVar7;
                if (c13245e.m71182y() == -1) {
                    aVar.f75445d = (int) (i12 / c13245e.m71180x());
                } else {
                    aVar.f75445d = (int) (c13245e.m71180x() * i12);
                }
            }
        }
        bVar.mo3531b(c13245e, aVar);
        c13245e.m71160p1(aVar.f75446e);
        c13245e.m71101Q0(aVar.f75447f);
        c13245e.m71099P0(aVar.f75449h);
        c13245e.m71079F0(aVar.f75448g);
        aVar.f75451j = C13471b.a.f75439k;
        return aVar.f75450i;
    }

    /* JADX INFO: renamed from: A1 */
    public void m71188A1(C13245e c13245e, int i10) {
        if (i10 == 0) {
            m71190C1(c13245e);
        } else if (i10 == 1) {
            m71195H1(c13245e);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public boolean m71189B1(C1450d c1450d) {
        C13246f c13246f;
        C1450d c1450d2;
        boolean zM71212Z1 = m71212Z1(64);
        mo71034g(c1450d, zM71212Z1);
        int size = this.f74653V0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C13245e c13245e = this.f74653V0.get(i10);
            c13245e.m71115X0(0, false);
            c13245e.m71115X0(1, false);
            if (c13245e instanceof C13241a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                C13245e c13245e2 = this.f74653V0.get(i11);
                if (c13245e2 instanceof C13241a) {
                    ((C13241a) c13245e2).m71030D1();
                }
            }
        }
        this.f74583y1.clear();
        for (int i12 = 0; i12 < size; i12++) {
            C13245e c13245e3 = this.f74653V0.get(i12);
            if (c13245e3.m71132f()) {
                if (c13245e3 instanceof C13253m) {
                    this.f74583y1.add(c13245e3);
                } else {
                    c13245e3.mo71034g(c1450d, zM71212Z1);
                }
            }
        }
        while (this.f74583y1.size() > 0) {
            int size2 = this.f74583y1.size();
            Iterator<C13245e> it = this.f74583y1.iterator();
            while (it.hasNext()) {
                C13253m c13253m = (C13253m) it.next();
                if (c13253m.m71295A1(this.f74583y1)) {
                    c13253m.mo71034g(c1450d, zM71212Z1);
                    this.f74583y1.remove(c13253m);
                    break;
                }
            }
            if (size2 == this.f74583y1.size()) {
                Iterator<C13245e> it2 = this.f74583y1.iterator();
                while (it2.hasNext()) {
                    it2.next().mo71034g(c1450d, zM71212Z1);
                }
                this.f74583y1.clear();
            }
        }
        if (C1450d.f6643s) {
            HashSet<C13245e> hashSet = new HashSet<>();
            for (int i13 = 0; i13 < size; i13++) {
                C13245e c13245e4 = this.f74653V0.get(i13);
                if (!c13245e4.m71132f()) {
                    hashSet.add(c13245e4);
                }
            }
            c13246f = this;
            c1450d2 = c1450d;
            c13246f.m71129e(this, c1450d2, hashSet, m71072C() == C13245e.b.WRAP_CONTENT ? 0 : 1, false);
            for (C13245e c13245e5 : hashSet) {
                C13251k.m71293a(this, c1450d2, c13245e5);
                c13245e5.mo71034g(c1450d2, zM71212Z1);
            }
        } else {
            c13246f = this;
            c1450d2 = c1450d;
            for (int i14 = 0; i14 < size; i14++) {
                C13245e c13245e6 = c13246f.f74653V0.get(i14);
                if (c13245e6 instanceof C13246f) {
                    C13245e.b[] bVarArr = c13245e6.f74500b0;
                    C13245e.b bVar = bVarArr[0];
                    C13245e.b bVar2 = bVarArr[1];
                    C13245e.b bVar3 = C13245e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        c13245e6.m71109U0(C13245e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        c13245e6.m71150l1(C13245e.b.FIXED);
                    }
                    c13245e6.mo71034g(c1450d2, zM71212Z1);
                    if (bVar == bVar3) {
                        c13245e6.m71109U0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        c13245e6.m71150l1(bVar2);
                    }
                } else {
                    C13251k.m71293a(this, c1450d2, c13245e6);
                    if (!c13245e6.m71132f()) {
                        c13245e6.mo71034g(c1450d2, zM71212Z1);
                    }
                }
            }
        }
        if (c13246f.f74565g1 > 0) {
            C13242b.m71042b(this, c1450d2, null, 0);
        }
        if (c13246f.f74566h1 > 0) {
            C13242b.m71042b(this, c1450d2, null, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m71190C1(C13245e c13245e) {
        int i10 = this.f74565g1 + 1;
        C13243c[] c13243cArr = this.f74568j1;
        if (i10 >= c13243cArr.length) {
            this.f74568j1 = (C13243c[]) Arrays.copyOf(c13243cArr, c13243cArr.length * 2);
        }
        this.f74568j1[this.f74565g1] = new C13243c(c13245e, 0, m71209V1());
        this.f74565g1++;
    }

    /* JADX INFO: renamed from: D1 */
    public void m71191D1(C13244d c13244d) {
        WeakReference<C13244d> weakReference = this.f74582x1;
        if (weakReference == null || weakReference.get() == null || c13244d.m71050e() > this.f74582x1.get().m71050e()) {
            this.f74582x1 = new WeakReference<>(c13244d);
        }
    }

    /* JADX INFO: renamed from: E1 */
    public void m71192E1(C13244d c13244d) {
        WeakReference<C13244d> weakReference = this.f74580v1;
        if (weakReference == null || weakReference.get() == null || c13244d.m71050e() > this.f74580v1.get().m71050e()) {
            this.f74580v1 = new WeakReference<>(c13244d);
        }
    }

    /* JADX INFO: renamed from: F1 */
    public final void m71193F1(C13244d c13244d, C1455i c1455i) {
        this.f74560b1.m7701h(c1455i, this.f74560b1.m7710q(c13244d), 0, 5);
    }

    /* JADX INFO: renamed from: G1 */
    public final void m71194G1(C13244d c13244d, C1455i c1455i) {
        this.f74560b1.m7701h(this.f74560b1.m7710q(c13244d), c1455i, 0, 5);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m71195H1(C13245e c13245e) {
        int i10 = this.f74566h1 + 1;
        C13243c[] c13243cArr = this.f74567i1;
        if (i10 >= c13243cArr.length) {
            this.f74567i1 = (C13243c[]) Arrays.copyOf(c13243cArr, c13243cArr.length * 2);
        }
        this.f74567i1[this.f74566h1] = new C13243c(c13245e, 1, m71209V1());
        this.f74566h1++;
    }

    /* JADX INFO: renamed from: I1 */
    public void m71196I1(C13244d c13244d) {
        WeakReference<C13244d> weakReference = this.f74581w1;
        if (weakReference == null || weakReference.get() == null || c13244d.m71050e() > this.f74581w1.get().m71050e()) {
            this.f74581w1 = new WeakReference<>(c13244d);
        }
    }

    /* JADX INFO: renamed from: J1 */
    public void m71197J1(C13244d c13244d) {
        WeakReference<C13244d> weakReference = this.f74579u1;
        if (weakReference == null || weakReference.get() == null || c13244d.m71050e() > this.f74579u1.get().m71050e()) {
            this.f74579u1 = new WeakReference<>(c13244d);
        }
    }

    /* JADX INFO: renamed from: K1 */
    public boolean m71198K1(boolean z10) {
        return this.f74556X0.m72124f(z10);
    }

    /* JADX INFO: renamed from: L1 */
    public boolean m71199L1(boolean z10) {
        return this.f74556X0.m72125g(z10);
    }

    /* JADX INFO: renamed from: M1 */
    public boolean m71200M1(boolean z10, int i10) {
        return this.f74556X0.m72126h(z10, i10);
    }

    /* JADX INFO: renamed from: N1 */
    public void m71201N1(C1451e c1451e) {
        this.f74560b1.m7714v(c1451e);
    }

    /* JADX INFO: renamed from: O1 */
    public C13471b.b m71202O1() {
        return this.f74558Z0;
    }

    /* JADX INFO: renamed from: P1 */
    public int m71203P1() {
        return this.f74574p1;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: Q */
    public void mo71100Q(StringBuilder sb2) {
        sb2.append(this.f74525o + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.f74504d0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f74506e0);
        sb2.append("\n");
        Iterator<C13245e> it = m71317w1().iterator();
        while (it.hasNext()) {
            it.next().mo71100Q(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    /* JADX INFO: renamed from: Q1 */
    public C1450d m71204Q1() {
        return this.f74560b1;
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m71205R1() {
        return false;
    }

    /* JADX INFO: renamed from: S1 */
    public void m71206S1() {
        this.f74556X0.m72128j();
    }

    /* JADX INFO: renamed from: T1 */
    public void m71207T1() {
        this.f74556X0.m72129k();
    }

    /* JADX INFO: renamed from: U1 */
    public boolean m71208U1() {
        return this.f74577s1;
    }

    /* JADX INFO: renamed from: V1 */
    public boolean m71209V1() {
        return this.f74559a1;
    }

    /* JADX INFO: renamed from: W1 */
    public boolean m71210W1() {
        return this.f74576r1;
    }

    /* JADX INFO: renamed from: X1 */
    public long m71211X1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f74561c1 = i17;
        this.f74562d1 = i18;
        return this.f74555W0.m72108d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: Z1 */
    public boolean m71212Z1(int i10) {
        return (this.f74574p1 & i10) == i10;
    }

    /* JADX INFO: renamed from: a2 */
    public final void m71213a2() {
        this.f74565g1 = 0;
        this.f74566h1 = 0;
    }

    /* JADX INFO: renamed from: b2 */
    public void m71214b2(C13471b.b bVar) {
        this.f74558Z0 = bVar;
        this.f74556X0.m72132n(bVar);
    }

    /* JADX INFO: renamed from: c2 */
    public void m71215c2(int i10) {
        this.f74574p1 = i10;
        C1450d.f6643s = m71212Z1(512);
    }

    /* JADX INFO: renamed from: d2 */
    public void m71216d2(int i10) {
        this.f74557Y0 = i10;
    }

    /* JADX INFO: renamed from: e2 */
    public void m71217e2(boolean z10) {
        this.f74559a1 = z10;
    }

    /* JADX INFO: renamed from: f2 */
    public boolean m71218f2(C1450d c1450d, boolean[] zArr) {
        zArr[2] = false;
        boolean zM71212Z1 = m71212Z1(64);
        mo71177v1(c1450d, zM71212Z1);
        int size = this.f74653V0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C13245e c13245e = this.f74653V0.get(i10);
            c13245e.mo71177v1(c1450d, zM71212Z1);
            if (c13245e.m71130e0()) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: g2 */
    public void m71219g2() {
        this.f74555W0.m72109e(this);
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: u1 */
    public void mo71174u1(boolean z10, boolean z11) {
        super.mo71174u1(z10, z11);
        int size = this.f74653V0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f74653V0.get(i10).mo71174u1(z10, z11);
        }
    }

    @Override // p294e1.C13254n, p294e1.C13245e
    /* JADX INFO: renamed from: v0 */
    public void mo71176v0() {
        this.f74560b1.m7693E();
        this.f74561c1 = 0;
        this.f74563e1 = 0;
        this.f74562d1 = 0;
        this.f74564f1 = 0;
        this.f74575q1 = false;
        super.mo71176v0();
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0213  */
    /* JADX WARN: Code duplicated, block: B:123:0x021a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221 A[LOOP:5: B:124:0x021f->B:125:0x0221, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:147:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x0303  */
    /* JADX WARN: Code duplicated, block: B:165:0x0324 A[PHI: r13 r19
      0x0324: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:151:0x02e0, B:160:0x0309, B:161:0x030b, B:163:0x0311] A[DONT_GENERATE, DONT_INLINE]
      0x0324: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:151:0x02e0, B:160:0x0309, B:161:0x030b, B:163:0x0311] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0328  */
    /* JADX WARN: Code duplicated, block: B:168:0x032b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // p294e1.C13254n
    /* JADX INFO: renamed from: x1 */
    public void mo71220x1() {
        int i10;
        int i11;
        boolean z10;
        int i12;
        ?? r18;
        char c10;
        ?? M71189B1;
        C1450d c1450d;
        int i13;
        ?? M71218f2;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i14;
        ?? r112;
        ?? r15;
        ?? r16;
        C13245e.b bVar;
        C13245e.b bVar2;
        ?? r10;
        C13245e.b bVar3;
        int i15 = 0;
        this.f74512h0 = 0;
        this.f74514i0 = 0;
        this.f74576r1 = false;
        this.f74577s1 = false;
        int size = this.f74653V0.size();
        int iMax3 = Math.max(0, m71116Y());
        int iMax4 = Math.max(0, m71184z());
        C13245e.b[] bVarArr = this.f74500b0;
        boolean z11 = true;
        C13245e.b bVar4 = bVarArr[1];
        C13245e.b bVar5 = bVarArr[0];
        if (this.f74557Y0 == 0 && C13251k.m71294b(this.f74574p1, 1)) {
            C13477h.m72144h(this, m71202O1());
            for (int i16 = 0; i16 < size; i16++) {
                C13245e c13245e = this.f74653V0.get(i16);
                if (c13245e.m71157o0() && !(c13245e instanceof C13248h) && !(c13245e instanceof C13241a) && !(c13245e instanceof C13253m) && !c13245e.m71154n0()) {
                    C13245e.b bVarM71178w = c13245e.m71178w(0);
                    C13245e.b bVarM71178w2 = c13245e.m71178w(1);
                    C13245e.b bVar6 = C13245e.b.MATCH_CONSTRAINT;
                    if (bVarM71178w != bVar6 || c13245e.f74541w == 1 || bVarM71178w2 != bVar6 || c13245e.f74543x == 1) {
                        m71187Y1(0, c13245e, this.f74558Z0, new C13471b.a(), C13471b.a.f75439k);
                    }
                }
            }
        }
        char c11 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = C13245e.b.WRAP_CONTENT) || bVar4 == bVar3) && C13251k.m71294b(this.f74574p1, 1024) && C13478i.m72148c(this, m71202O1()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= m71116Y() || iMax3 <= 0) {
                    iMax3 = m71116Y();
                } else {
                    m71160p1(iMax3);
                    this.f74576r1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= m71184z() || iMax4 <= 0) {
                    iMax4 = m71184z();
                } else {
                    m71101Q0(iMax4);
                    this.f74577s1 = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = m71212Z1(64) || m71212Z1(128);
        C1450d c1450d2 = this.f74560b1;
        c1450d2.f6658i = false;
        c1450d2.f6659j = false;
        if (this.f74574p1 != 0 && z12) {
            c1450d2.f6659j = true;
        }
        ArrayList<C13245e> arrayList = this.f74653V0;
        C13245e.b bVarM71072C = m71072C();
        C13245e.b bVar7 = C13245e.b.WRAP_CONTENT;
        boolean z13 = bVarM71072C == bVar7 || m71110V() == bVar7;
        m71213a2();
        for (int i17 = 0; i17 < size; i17++) {
            C13245e c13245e2 = this.f74653V0.get(i17);
            if (c13245e2 instanceof C13254n) {
                ((C13254n) c13245e2).mo71220x1();
            }
        }
        boolean zM71212Z1 = m71212Z1(64);
        ?? r17 = z10;
        int i18 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i19 = i18 + 1;
            try {
                this.f74560b1.m7693E();
                m71213a2();
                m71156o(this.f74560b1);
                int i20 = i15;
                while (i20 < size) {
                    i12 = i15;
                    try {
                        c10 = c11;
                        try {
                            this.f74653V0.get(i20).m71156o(this.f74560b1);
                            i20++;
                            i15 = i12;
                            c11 = c10;
                        } catch (Exception e10) {
                            e = e10;
                            r18 = z11;
                            M71189B1 = r113;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            c1450d = this.f74560b1;
                            if (M71189B1 != 0) {
                                M71218f2 = m71218f2(c1450d, C13251k.f74639a);
                            } else {
                                mo71177v1(c1450d, zM71212Z1);
                                for (i13 = i12; i13 < size; i13++) {
                                    this.f74653V0.get(i13).mo71177v1(this.f74560b1, zM71212Z1);
                                }
                                M71218f2 = i12;
                            }
                            if (z13) {
                                r19 = M71218f2 == true ? 1 : 0;
                            } else {
                                r19 = M71218f2 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f74526o0, m71116Y());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > m71116Y()) {
                                m71160p1(iMax);
                                this.f74500b0[i12] = C13245e.b.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.f74528p0, m71184z());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > m71184z()) {
                                m71101Q0(iMax2);
                                this.f74500b0[r18] = C13245e.b.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                bVar = this.f74500b0[i12];
                                bVar2 = C13245e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f74500b0[r10] == bVar2) {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i14 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i19 > i14) {
                                r16 = i12;
                            } else {
                                r16 = r112;
                            }
                            i18 = i19;
                            i15 = i12;
                            c11 = c10;
                            z11 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c10 = c11;
                    }
                }
                i12 = i15;
                c10 = c11;
                M71189B1 = m71189B1(this.f74560b1);
                WeakReference<C13244d> weakReference = this.f74579u1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z11;
                } else {
                    boolean z14 = z11;
                    try {
                        m71194G1(this.f74579u1.get(), this.f74560b1.m7710q(this.f74485R));
                        this.f74579u1 = null;
                        r18 = z14;
                    } catch (Exception e12) {
                        e = e12;
                        M71189B1 = M71189B1;
                        r18 = z14;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference<C13244d> weakReference2 = this.f74581w1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    m71193F1(this.f74581w1.get(), this.f74560b1.m7710q(this.f74489T));
                    this.f74581w1 = null;
                }
                WeakReference<C13244d> weakReference3 = this.f74580v1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    m71194G1(this.f74580v1.get(), this.f74560b1.m7710q(this.f74483Q));
                    this.f74580v1 = null;
                }
                WeakReference<C13244d> weakReference4 = this.f74582x1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    m71193F1(this.f74582x1.get(), this.f74560b1.m7710q(this.f74487S));
                    this.f74582x1 = null;
                }
                if (M71189B1 != 0) {
                    this.f74560b1.m7689A();
                }
            } catch (Exception e13) {
                e = e13;
                i12 = i15;
                r18 = z11;
                c10 = c11;
                M71189B1 = r113;
            }
            c1450d = this.f74560b1;
            if (M71189B1 != 0) {
                M71218f2 = m71218f2(c1450d, C13251k.f74639a);
            } else {
                mo71177v1(c1450d, zM71212Z1);
                while (i13 < size) {
                    this.f74653V0.get(i13).mo71177v1(this.f74560b1, zM71212Z1);
                }
                M71218f2 = i12;
            }
            if (z13 || i19 >= 8 || !C13251k.f74639a[c10]) {
                r19 = M71218f2 == true ? 1 : 0;
            } else {
                int i21 = i12;
                int iMax5 = i21;
                int iMax6 = iMax5;
                ?? r11 = M71218f2;
                while (i21 < size) {
                    C13245e c13245e3 = this.f74653V0.get(i21);
                    iMax5 = Math.max(iMax5, c13245e3.f74512h0 + c13245e3.m71116Y());
                    iMax6 = Math.max(iMax6, c13245e3.f74514i0 + c13245e3.m71184z());
                    i21++;
                    r11 = r11 == true ? 1 : 0;
                }
                ?? r116 = r11;
                int iMax7 = Math.max(this.f74526o0, iMax5);
                int iMax8 = Math.max(this.f74528p0, iMax6);
                C13245e.b bVar8 = C13245e.b.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (bVar5 == bVar8) {
                    r17 = r17;
                    r19 = r116;
                    if (m71116Y() < iMax7) {
                        m71160p1(iMax7);
                        this.f74500b0[i12] = bVar8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (bVar4 == bVar8 && m71184z() < iMax8) {
                    m71101Q0(iMax8);
                    this.f74500b0[r18] = bVar8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f74526o0, m71116Y());
            r13 = r17;
            r110 = r19;
            if (iMax > m71116Y()) {
                m71160p1(iMax);
                this.f74500b0[i12] = C13245e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f74528p0, m71184z());
            r14 = r13;
            r111 = r110;
            if (iMax2 > m71184z()) {
                m71101Q0(iMax2);
                this.f74500b0[r18] = C13245e.b.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                bVar = this.f74500b0[i12];
                bVar2 = C13245e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i11 <= 0 || m71116Y() <= i11) {
                    r10 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r12 = r18;
                    this.f74576r1 = r12;
                    this.f74500b0[i12] = C13245e.b.FIXED;
                    m71160p1(i11);
                    boolean z15 = r12 == true ? 1 : 0;
                    r111 = z15 ? 1 : 0;
                    r10 = r12;
                    r14 = z15;
                }
                if (this.f74500b0[r10] == bVar2 || i10 <= 0 || m71184z() <= i10) {
                    i14 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f74577s1 = r10;
                    this.f74500b0[r10] = C13245e.b.FIXED;
                    m71101Q0(i10);
                    i14 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i14 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i19 > i14) {
                r16 = i12;
            } else {
                r16 = r112;
            }
            i18 = i19;
            i15 = i12;
            c11 = c10;
            z11 = true;
            r17 = r15;
            r113 = r16;
        }
        int i22 = i15;
        this.f74653V0 = arrayList;
        if (r17 != 0) {
            C13245e.b[] bVarArr2 = this.f74500b0;
            bVarArr2[i22] = bVar5;
            bVarArr2[1] = bVar4;
        }
        mo71185z0(this.f74560b1.m7715w());
    }
}
