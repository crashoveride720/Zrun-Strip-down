package p319f1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13248h;
import p294e1.C13250j;

/* JADX INFO: renamed from: f1.e */
/* JADX INFO: loaded from: classes.dex */
public class C13474e {

    /* JADX INFO: renamed from: a */
    public C13246f f75454a;

    /* JADX INFO: renamed from: d */
    public C13246f f75457d;

    /* JADX INFO: renamed from: b */
    public boolean f75455b = true;

    /* JADX INFO: renamed from: c */
    public boolean f75456c = true;

    /* JADX INFO: renamed from: e */
    public ArrayList<AbstractC13485p> f75458e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public ArrayList<C13482m> f75459f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public C13471b.b f75460g = null;

    /* JADX INFO: renamed from: h */
    public C13471b.a f75461h = new C13471b.a();

    /* JADX INFO: renamed from: i */
    public ArrayList<C13482m> f75462i = new ArrayList<>();

    public C13474e(C13246f c13246f) {
        this.f75454a = c13246f;
        this.f75457d = c13246f;
    }

    /* JADX INFO: renamed from: a */
    public final void m72119a(C13475f c13475f, int i10, int i11, C13475f c13475f2, ArrayList<C13482m> arrayList, C13482m c13482m) {
        int i12;
        C13475f c13475f3;
        ArrayList<C13482m> arrayList2;
        AbstractC13485p abstractC13485p = c13475f.f75466d;
        if (abstractC13485p.f75517c == null) {
            C13246f c13246f = this.f75454a;
            if (abstractC13485p == c13246f.f74505e || abstractC13485p == c13246f.f74507f) {
                return;
            }
            if (c13482m == null) {
                c13482m = new C13482m(abstractC13485p, i11);
                arrayList.add(c13482m);
            }
            C13482m c13482m2 = c13482m;
            abstractC13485p.f75517c = c13482m2;
            c13482m2.m72154a(abstractC13485p);
            for (InterfaceC13473d interfaceC13473d : abstractC13485p.f75522h.f75473k) {
                if (interfaceC13473d instanceof C13475f) {
                    i12 = i10;
                    c13475f3 = c13475f2;
                    arrayList2 = arrayList;
                    m72119a((C13475f) interfaceC13473d, i12, 0, c13475f3, arrayList2, c13482m2);
                } else {
                    i12 = i10;
                    c13475f3 = c13475f2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                c13475f2 = c13475f3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            C13475f c13475f4 = c13475f2;
            ArrayList<C13482m> arrayList3 = arrayList;
            for (InterfaceC13473d interfaceC13473d2 : abstractC13485p.f75523i.f75473k) {
                if (interfaceC13473d2 instanceof C13475f) {
                    m72119a((C13475f) interfaceC13473d2, i13, 1, c13475f4, arrayList3, c13482m2);
                }
            }
            if (i13 == 1 && (abstractC13485p instanceof C13483n)) {
                for (InterfaceC13473d interfaceC13473d3 : ((C13483n) abstractC13485p).f75498k.f75473k) {
                    if (interfaceC13473d3 instanceof C13475f) {
                        m72119a((C13475f) interfaceC13473d3, i13, 2, c13475f4, arrayList3, c13482m2);
                    }
                }
            }
            for (C13475f c13475f5 : abstractC13485p.f75522h.f75474l) {
                if (c13475f5 == c13475f4) {
                    c13482m2.f75492b = true;
                }
                m72119a(c13475f5, i13, 0, c13475f4, arrayList3, c13482m2);
            }
            for (C13475f c13475f6 : abstractC13485p.f75523i.f75474l) {
                if (c13475f6 == c13475f4) {
                    c13482m2.f75492b = true;
                }
                m72119a(c13475f6, i13, 1, c13475f4, arrayList3, c13482m2);
            }
            if (i13 == 1 && (abstractC13485p instanceof C13483n)) {
                Iterator<C13475f> it = ((C13483n) abstractC13485p).f75498k.f75474l.iterator();
                while (it.hasNext()) {
                    m72119a(it.next(), i13, 2, c13475f4, arrayList3, c13482m2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final boolean m72120b(C13246f c13246f) {
        C13245e.b bVar;
        int i10;
        char c10;
        C13245e.b bVar2;
        C13245e.b bVar3;
        C13245e.b bVar4;
        C13245e.b bVar5;
        for (C13245e c13245e : c13246f.f74653V0) {
            C13245e.b[] bVarArr = c13245e.f74500b0;
            C13245e.b bVar6 = bVarArr[0];
            C13245e.b bVar7 = bVarArr[1];
            if (c13245e.m71114X() == 8) {
                c13245e.f74497a = true;
            } else {
                if (c13245e.f74453B < 1.0f && bVar6 == C13245e.b.MATCH_CONSTRAINT) {
                    c13245e.f74541w = 2;
                }
                if (c13245e.f74459E < 1.0f && bVar7 == C13245e.b.MATCH_CONSTRAINT) {
                    c13245e.f74543x = 2;
                }
                if (c13245e.m71180x() > LlmConfig.TEMPERATURE_MIN) {
                    C13245e.b bVar8 = C13245e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == C13245e.b.WRAP_CONTENT || bVar7 == C13245e.b.FIXED)) {
                        c13245e.f74541w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == C13245e.b.WRAP_CONTENT || bVar6 == C13245e.b.FIXED)) {
                        c13245e.f74543x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (c13245e.f74541w == 0) {
                            c13245e.f74541w = 3;
                        }
                        if (c13245e.f74543x == 0) {
                            c13245e.f74543x = 3;
                        }
                    }
                }
                C13245e.b bVar9 = C13245e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && c13245e.f74541w == 1 && (c13245e.f74483Q.f74436f == null || c13245e.f74487S.f74436f == null)) {
                    bVar6 = C13245e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && c13245e.f74543x == 1 && (c13245e.f74485R.f74436f == null || c13245e.f74489T.f74436f == null)) {
                    bVar7 = C13245e.b.WRAP_CONTENT;
                }
                C13481l c13481l = c13245e.f74505e;
                c13481l.f75518d = bVar6;
                int i11 = c13245e.f74541w;
                c13481l.f75515a = i11;
                C13483n c13483n = c13245e.f74507f;
                c13483n.f75518d = bVar7;
                int i12 = c13245e.f74543x;
                c13483n.f75515a = i12;
                C13245e.b bVar10 = C13245e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == C13245e.b.FIXED || bVar6 == C13245e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == C13245e.b.FIXED || bVar7 == C13245e.b.WRAP_CONTENT)) {
                    C13245e.b bVar11 = bVar7;
                    C13245e.b bVar12 = bVar6;
                    int iM71116Y = c13245e.m71116Y();
                    if (bVar12 == bVar10) {
                        iM71116Y = (c13246f.m71116Y() - c13245e.f74483Q.f74437g) - c13245e.f74487S.f74437g;
                        bVar12 = C13245e.b.FIXED;
                    }
                    int i13 = iM71116Y;
                    int iM71184z = c13245e.m71184z();
                    if (bVar11 == bVar10) {
                        iM71184z = (c13246f.m71184z() - c13245e.f74485R.f74437g) - c13245e.f74489T.f74437g;
                        bVar11 = C13245e.b.FIXED;
                    }
                    m72130l(c13245e, bVar12, i13, bVar11, iM71184z);
                    c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                    c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                    c13245e.f74497a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        C13245e.b bVar13 = C13245e.b.WRAP_CONTENT;
                        c10 = 0;
                        if (bVar7 != bVar13 && bVar7 != C13245e.b.FIXED) {
                            bVar = bVar7;
                            i10 = 3;
                        } else if (i11 == 3) {
                            if (bVar7 == bVar13) {
                                m72130l(c13245e, bVar13, 0, bVar13, 0);
                            }
                            int iM71184z2 = c13245e.m71184z();
                            int i14 = (int) ((iM71184z2 * c13245e.f74508f0) + 0.5f);
                            C13245e.b bVar14 = C13245e.b.FIXED;
                            m72130l(c13245e, bVar14, i14, bVar14, iM71184z2);
                            c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                            c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                            c13245e.f74497a = true;
                        } else if (i11 == 1) {
                            m72130l(c13245e, bVar13, 0, bVar7, 0);
                            c13245e.f74505e.f75519e.f75484m = c13245e.m71116Y();
                        } else {
                            bVar = bVar7;
                            i10 = 3;
                            if (i11 == 2) {
                                C13245e.b bVar15 = c13246f.f74500b0[0];
                                C13245e.b bVar16 = C13245e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    m72130l(c13245e, bVar16, (int) ((c13245e.f74453B * c13246f.m71116Y()) + 0.5f), bVar, c13245e.m71184z());
                                    c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                                    c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                                    c13245e.f74497a = true;
                                }
                            } else {
                                C13244d[] c13244dArr = c13245e.f74495Y;
                                if (c13244dArr[0].f74436f == null || c13244dArr[1].f74436f == null) {
                                    m72130l(c13245e, bVar13, 0, bVar, 0);
                                    c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                                    c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                                    c13245e.f74497a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = C13245e.b.WRAP_CONTENT) || bVar6 == C13245e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i11 == 1 || i12 == 1) {
                                            C13245e.b bVar17 = C13245e.b.WRAP_CONTENT;
                                            m72130l(c13245e, bVar17, 0, bVar17, 0);
                                            c13245e.f74505e.f75519e.f75484m = c13245e.m71116Y();
                                            c13245e.f74507f.f75519e.f75484m = c13245e.m71184z();
                                        } else if (i12 == 2 && i11 == 2) {
                                            C13245e.b[] bVarArr2 = c13246f.f74500b0;
                                            C13245e.b bVar18 = bVarArr2[c10];
                                            C13245e.b bVar19 = C13245e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                m72130l(c13245e, bVar19, (int) ((c13245e.f74453B * c13246f.m71116Y()) + 0.5f), bVar19, (int) ((c13245e.f74459E * c13246f.m71184z()) + 0.5f));
                                                c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                                                c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                                                c13245e.f74497a = true;
                                            }
                                        }
                                    }
                                } else if (i12 == i10) {
                                    if (bVar6 == bVar4) {
                                        m72130l(c13245e, bVar4, 0, bVar4, 0);
                                    }
                                    int iM71116Y2 = c13245e.m71116Y();
                                    float f10 = c13245e.f74508f0;
                                    if (c13245e.m71182y() == -1) {
                                        f10 = 1.0f / f10;
                                    }
                                    C13245e.b bVar20 = C13245e.b.FIXED;
                                    m72130l(c13245e, bVar20, iM71116Y2, bVar20, (int) ((iM71116Y2 * f10) + 0.5f));
                                    c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                                    c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                                    c13245e.f74497a = true;
                                } else if (i12 == 1) {
                                    m72130l(c13245e, bVar6, 0, bVar4, 0);
                                    c13245e.f74507f.f75519e.f75484m = c13245e.m71184z();
                                } else {
                                    bVar3 = bVar6;
                                    if (i12 == 2) {
                                        C13245e.b bVar21 = c13246f.f74500b0[1];
                                        bVar5 = bVar;
                                        C13245e.b bVar22 = C13245e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            m72130l(c13245e, bVar3, c13245e.m71116Y(), bVar22, (int) ((c13245e.f74459E * c13246f.m71184z()) + 0.5f));
                                            c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                                            c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                                            c13245e.f74497a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        C13244d[] c13244dArr2 = c13245e.f74495Y;
                                        if (c13244dArr2[2].f74436f == null || c13244dArr2[i10].f74436f == null) {
                                            m72130l(c13245e, bVar4, 0, bVar5, 0);
                                            c13245e.f74505e.f75519e.mo72135d(c13245e.m71116Y());
                                            c13245e.f74507f.f75519e.mo72135d(c13245e.m71184z());
                                            c13245e.f74497a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i10 = 3;
                        c10 = 0;
                        bVar2 = bVar9;
                    }
                    if (bVar == bVar2) {
                    }
                    bVar3 = bVar6;
                    if (bVar3 != bVar2) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m72121c() {
        m72122d(this.f75458e);
        this.f75462i.clear();
        C13482m.f75490h = 0;
        m72127i(this.f75454a.f74505e, 0, this.f75462i);
        m72127i(this.f75454a.f74507f, 1, this.f75462i);
        this.f75455b = false;
    }

    /* JADX INFO: renamed from: d */
    public void m72122d(ArrayList<AbstractC13485p> arrayList) {
        arrayList.clear();
        this.f75457d.f74505e.mo72113f();
        this.f75457d.f74507f.mo72113f();
        arrayList.add(this.f75457d.f74505e);
        arrayList.add(this.f75457d.f74507f);
        HashSet hashSet = null;
        for (C13245e c13245e : this.f75457d.f74653V0) {
            if (c13245e instanceof C13248h) {
                arrayList.add(new C13479j(c13245e));
            } else {
                if (c13245e.m71146k0()) {
                    if (c13245e.f74501c == null) {
                        c13245e.f74501c = new C13472c(c13245e, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c13245e.f74501c);
                } else {
                    arrayList.add(c13245e.f74505e);
                }
                if (c13245e.m71152m0()) {
                    if (c13245e.f74503d == null) {
                        c13245e.f74503d = new C13472c(c13245e, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c13245e.f74503d);
                } else {
                    arrayList.add(c13245e.f74507f);
                }
                if (c13245e instanceof C13250j) {
                    arrayList.add(new C13480k(c13245e));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC13485p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().mo72113f();
        }
        for (AbstractC13485p abstractC13485p : arrayList) {
            if (abstractC13485p.f75516b != this.f75457d) {
                abstractC13485p.mo72111d();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m72123e(C13246f c13246f, int i10) {
        int size = this.f75462i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.f75462i.get(i11).m72155b(c13246f, i10));
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: f */
    public boolean m72124f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f75455b || this.f75456c) {
            for (C13245e c13245e : this.f75454a.f74653V0) {
                c13245e.m71159p();
                c13245e.f74497a = false;
                c13245e.f74505e.m72153r();
                c13245e.f74507f.m72158q();
            }
            this.f75454a.m71159p();
            C13246f c13246f = this.f75454a;
            c13246f.f74497a = false;
            c13246f.f74505e.m72153r();
            this.f75454a.f74507f.m72158q();
            this.f75456c = false;
        }
        if (m72120b(this.f75457d)) {
            return false;
        }
        this.f75454a.m71165r1(0);
        this.f75454a.m71168s1(0);
        C13245e.b bVarM71178w = this.f75454a.m71178w(0);
        C13245e.b bVarM71178w2 = this.f75454a.m71178w(1);
        if (this.f75455b) {
            m72121c();
        }
        int iM71118Z = this.f75454a.m71118Z();
        int iM71120a0 = this.f75454a.m71120a0();
        this.f75454a.f74505e.f75522h.mo72135d(iM71118Z);
        this.f75454a.f74507f.f75522h.mo72135d(iM71120a0);
        m72131m();
        C13245e.b bVar = C13245e.b.WRAP_CONTENT;
        if (bVarM71178w == bVar || bVarM71178w2 == bVar) {
            if (z10) {
                Iterator<AbstractC13485p> it = this.f75458e.iterator();
                while (it.hasNext()) {
                    if (!it.next().mo72115m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarM71178w == C13245e.b.WRAP_CONTENT) {
                this.f75454a.m71109U0(C13245e.b.FIXED);
                C13246f c13246f2 = this.f75454a;
                c13246f2.m71160p1(m72123e(c13246f2, 0));
                C13246f c13246f3 = this.f75454a;
                c13246f3.f74505e.f75519e.mo72135d(c13246f3.m71116Y());
            }
            if (z10 && bVarM71178w2 == C13245e.b.WRAP_CONTENT) {
                this.f75454a.m71150l1(C13245e.b.FIXED);
                C13246f c13246f4 = this.f75454a;
                c13246f4.m71101Q0(m72123e(c13246f4, 1));
                C13246f c13246f5 = this.f75454a;
                c13246f5.f74507f.f75519e.mo72135d(c13246f5.m71184z());
            }
        }
        C13246f c13246f6 = this.f75454a;
        C13245e.b bVar2 = c13246f6.f74500b0[0];
        C13245e.b bVar3 = C13245e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == C13245e.b.MATCH_PARENT) {
            int iM71116Y = c13246f6.m71116Y() + iM71118Z;
            this.f75454a.f74505e.f75523i.mo72135d(iM71116Y);
            this.f75454a.f74505e.f75519e.mo72135d(iM71116Y - iM71118Z);
            m72131m();
            C13246f c13246f7 = this.f75454a;
            C13245e.b bVar4 = c13246f7.f74500b0[1];
            if (bVar4 == bVar3 || bVar4 == C13245e.b.MATCH_PARENT) {
                int iM71184z = c13246f7.m71184z() + iM71120a0;
                this.f75454a.f74507f.f75523i.mo72135d(iM71184z);
                this.f75454a.f74507f.f75519e.mo72135d(iM71184z - iM71120a0);
            }
            m72131m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (AbstractC13485p abstractC13485p : this.f75458e) {
            if (abstractC13485p.f75516b != this.f75454a || abstractC13485p.f75521g) {
                abstractC13485p.mo72112e();
            }
        }
        for (AbstractC13485p abstractC13485p2 : this.f75458e) {
            if (z11 || abstractC13485p2.f75516b != this.f75454a) {
                if (!abstractC13485p2.f75522h.f75472j || ((!abstractC13485p2.f75523i.f75472j && !(abstractC13485p2 instanceof C13479j)) || (!abstractC13485p2.f75519e.f75472j && !(abstractC13485p2 instanceof C13472c) && !(abstractC13485p2 instanceof C13479j)))) {
                    this.f75454a.m71109U0(bVarM71178w);
                    this.f75454a.m71150l1(bVarM71178w2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f75454a.m71109U0(bVarM71178w);
        this.f75454a.m71150l1(bVarM71178w2);
        return z12;
    }

    /* JADX INFO: renamed from: g */
    public boolean m72125g(boolean z10) {
        if (this.f75455b) {
            for (C13245e c13245e : this.f75454a.f74653V0) {
                c13245e.m71159p();
                c13245e.f74497a = false;
                C13481l c13481l = c13245e.f74505e;
                c13481l.f75519e.f75472j = false;
                c13481l.f75521g = false;
                c13481l.m72153r();
                C13483n c13483n = c13245e.f74507f;
                c13483n.f75519e.f75472j = false;
                c13483n.f75521g = false;
                c13483n.m72158q();
            }
            this.f75454a.m71159p();
            C13246f c13246f = this.f75454a;
            c13246f.f74497a = false;
            C13481l c13481l2 = c13246f.f74505e;
            c13481l2.f75519e.f75472j = false;
            c13481l2.f75521g = false;
            c13481l2.m72153r();
            C13483n c13483n2 = this.f75454a.f74507f;
            c13483n2.f75519e.f75472j = false;
            c13483n2.f75521g = false;
            c13483n2.m72158q();
            m72121c();
        }
        if (m72120b(this.f75457d)) {
            return false;
        }
        this.f75454a.m71165r1(0);
        this.f75454a.m71168s1(0);
        this.f75454a.f74505e.f75522h.mo72135d(0);
        this.f75454a.f74507f.f75522h.mo72135d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX INFO: renamed from: h */
    public boolean m72126h(boolean z10, int i10) {
        boolean z11;
        C13245e.b bVar;
        boolean z12 = false;
        C13245e.b bVarM71178w = this.f75454a.m71178w(0);
        C13245e.b bVarM71178w2 = this.f75454a.m71178w(1);
        int iM71118Z = this.f75454a.m71118Z();
        int iM71120a0 = this.f75454a.m71120a0();
        if (z10 && (bVarM71178w == (bVar = C13245e.b.WRAP_CONTENT) || bVarM71178w2 == bVar)) {
            for (AbstractC13485p abstractC13485p : this.f75458e) {
                if (abstractC13485p.f75520f == i10 && !abstractC13485p.mo72115m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarM71178w == C13245e.b.WRAP_CONTENT) {
                    this.f75454a.m71109U0(C13245e.b.FIXED);
                    C13246f c13246f = this.f75454a;
                    c13246f.m71160p1(m72123e(c13246f, 0));
                    C13246f c13246f2 = this.f75454a;
                    c13246f2.f74505e.f75519e.mo72135d(c13246f2.m71116Y());
                }
            } else if (z10 && bVarM71178w2 == C13245e.b.WRAP_CONTENT) {
                this.f75454a.m71150l1(C13245e.b.FIXED);
                C13246f c13246f3 = this.f75454a;
                c13246f3.m71101Q0(m72123e(c13246f3, 1));
                C13246f c13246f4 = this.f75454a;
                c13246f4.f74507f.f75519e.mo72135d(c13246f4.m71184z());
            }
        }
        C13246f c13246f5 = this.f75454a;
        if (i10 == 0) {
            C13245e.b bVar2 = c13246f5.f74500b0[0];
            if (bVar2 == C13245e.b.FIXED || bVar2 == C13245e.b.MATCH_PARENT) {
                int iM71116Y = c13246f5.m71116Y() + iM71118Z;
                this.f75454a.f74505e.f75523i.mo72135d(iM71116Y);
                this.f75454a.f74505e.f75519e.mo72135d(iM71116Y - iM71118Z);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            C13245e.b bVar3 = c13246f5.f74500b0[1];
            if (bVar3 == C13245e.b.FIXED || bVar3 == C13245e.b.MATCH_PARENT) {
                int iM71184z = c13246f5.m71184z() + iM71120a0;
                this.f75454a.f74507f.f75523i.mo72135d(iM71184z);
                this.f75454a.f74507f.f75519e.mo72135d(iM71184z - iM71120a0);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m72131m();
        for (AbstractC13485p abstractC13485p2 : this.f75458e) {
            if (abstractC13485p2.f75520f == i10 && (abstractC13485p2.f75516b != this.f75454a || abstractC13485p2.f75521g)) {
                abstractC13485p2.mo72112e();
            }
        }
        for (AbstractC13485p abstractC13485p3 : this.f75458e) {
            if (abstractC13485p3.f75520f == i10 && (z11 || abstractC13485p3.f75516b != this.f75454a)) {
                if (!abstractC13485p3.f75522h.f75472j || !abstractC13485p3.f75523i.f75472j || (!(abstractC13485p3 instanceof C13472c) && !abstractC13485p3.f75519e.f75472j)) {
                    this.f75454a.m71109U0(bVarM71178w);
                    this.f75454a.m71150l1(bVarM71178w2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f75454a.m71109U0(bVarM71178w);
        this.f75454a.m71150l1(bVarM71178w2);
        return z12;
    }

    /* JADX INFO: renamed from: i */
    public final void m72127i(AbstractC13485p abstractC13485p, int i10, ArrayList<C13482m> arrayList) {
        for (InterfaceC13473d interfaceC13473d : abstractC13485p.f75522h.f75473k) {
            if (interfaceC13473d instanceof C13475f) {
                m72119a((C13475f) interfaceC13473d, i10, 0, abstractC13485p.f75523i, arrayList, null);
            } else if (interfaceC13473d instanceof AbstractC13485p) {
                m72119a(((AbstractC13485p) interfaceC13473d).f75522h, i10, 0, abstractC13485p.f75523i, arrayList, null);
            }
        }
        for (InterfaceC13473d interfaceC13473d2 : abstractC13485p.f75523i.f75473k) {
            if (interfaceC13473d2 instanceof C13475f) {
                m72119a((C13475f) interfaceC13473d2, i10, 1, abstractC13485p.f75522h, arrayList, null);
            } else if (interfaceC13473d2 instanceof AbstractC13485p) {
                m72119a(((AbstractC13485p) interfaceC13473d2).f75523i, i10, 1, abstractC13485p.f75522h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (InterfaceC13473d interfaceC13473d3 : ((C13483n) abstractC13485p).f75498k.f75473k) {
                if (interfaceC13473d3 instanceof C13475f) {
                    m72119a((C13475f) interfaceC13473d3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m72128j() {
        this.f75455b = true;
    }

    /* JADX INFO: renamed from: k */
    public void m72129k() {
        this.f75456c = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m72130l(C13245e c13245e, C13245e.b bVar, int i10, C13245e.b bVar2, int i11) {
        C13471b.a aVar = this.f75461h;
        aVar.f75442a = bVar;
        aVar.f75443b = bVar2;
        aVar.f75444c = i10;
        aVar.f75445d = i11;
        this.f75460g.mo3531b(c13245e, aVar);
        c13245e.m71160p1(this.f75461h.f75446e);
        c13245e.m71101Q0(this.f75461h.f75447f);
        c13245e.m71099P0(this.f75461h.f75449h);
        c13245e.m71079F0(this.f75461h.f75448g);
    }

    /* JADX INFO: renamed from: m */
    public void m72131m() {
        C13476g c13476g;
        for (C13245e c13245e : this.f75454a.f74653V0) {
            if (!c13245e.f74497a) {
                C13245e.b[] bVarArr = c13245e.f74500b0;
                boolean z10 = false;
                C13245e.b bVar = bVarArr[0];
                C13245e.b bVar2 = bVarArr[1];
                int i10 = c13245e.f74541w;
                int i11 = c13245e.f74543x;
                C13245e.b bVar3 = C13245e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == C13245e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == C13245e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                C13476g c13476g2 = c13245e.f74505e.f75519e;
                boolean z12 = c13476g2.f75472j;
                C13476g c13476g3 = c13245e.f74507f.f75519e;
                boolean z13 = c13476g3.f75472j;
                if (z12 && z13) {
                    C13245e.b bVar4 = C13245e.b.FIXED;
                    m72130l(c13245e, bVar4, c13476g2.f75469g, bVar4, c13476g3.f75469g);
                    c13245e.f74497a = true;
                } else if (z12 && z10) {
                    m72130l(c13245e, C13245e.b.FIXED, c13476g2.f75469g, bVar3, c13476g3.f75469g);
                    C13245e.b bVar5 = C13245e.b.MATCH_CONSTRAINT;
                    C13483n c13483n = c13245e.f74507f;
                    if (bVar2 == bVar5) {
                        c13483n.f75519e.f75484m = c13245e.m71184z();
                    } else {
                        c13483n.f75519e.mo72135d(c13245e.m71184z());
                        c13245e.f74497a = true;
                    }
                } else if (z13 && z11) {
                    m72130l(c13245e, bVar3, c13476g2.f75469g, C13245e.b.FIXED, c13476g3.f75469g);
                    C13245e.b bVar6 = C13245e.b.MATCH_CONSTRAINT;
                    C13481l c13481l = c13245e.f74505e;
                    if (bVar == bVar6) {
                        c13481l.f75519e.f75484m = c13245e.m71116Y();
                    } else {
                        c13481l.f75519e.mo72135d(c13245e.m71116Y());
                        c13245e.f74497a = true;
                    }
                }
                if (c13245e.f74497a && (c13476g = c13245e.f74507f.f75499l) != null) {
                    c13476g.mo72135d(c13245e.m71163r());
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m72132n(C13471b.b bVar) {
        this.f75460g = bVar;
    }
}
