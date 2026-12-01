package p319f1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.C13246f;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: loaded from: classes.dex */
public class C13472c extends AbstractC13485p {

    /* JADX INFO: renamed from: k */
    public ArrayList<AbstractC13485p> f75452k;

    /* JADX INFO: renamed from: l */
    public int f75453l;

    public C13472c(C13245e c13245e, int i10) {
        super(c13245e);
        this.f75452k = new ArrayList<>();
        this.f75520f = i10;
        m72116q();
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // p319f1.AbstractC13485p, p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        if (this.f75522h.f75472j && this.f75523i.f75472j) {
            C13245e c13245eM71092M = this.f75516b.m71092M();
            boolean zM71209V1 = c13245eM71092M instanceof C13246f ? ((C13246f) c13245eM71092M).m71209V1() : false;
            int i20 = this.f75523i.f75469g - this.f75522h.f75469g;
            int size = this.f75452k.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (this.f75452k.get(i21).f75516b.m71114X() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (this.f75452k.get(i23).f75516b.m71114X() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zM71209V1;
                    f10 = LlmConfig.TEMPERATURE_MIN;
                    f11 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = LlmConfig.TEMPERATURE_MIN;
                while (i25 < size) {
                    AbstractC13485p abstractC13485p = this.f75452k.get(i25);
                    if (abstractC13485p.f75516b.m71114X() == i11) {
                        z11 = zM71209V1;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += abstractC13485p.f75522h.f75468f;
                        }
                        C13476g c13476g = abstractC13485p.f75519e;
                        int i27 = c13476g.f75469g;
                        boolean z12 = abstractC13485p.f75518d != C13245e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.f75520f;
                            if (i28 == 0 && !abstractC13485p.f75516b.f74505e.f75519e.f75472j) {
                                return;
                            }
                            if (i28 == 1 && !abstractC13485p.f75516b.f74507f.f75519e.f75472j) {
                                return;
                            } else {
                                z11 = zM71209V1;
                            }
                        } else {
                            z11 = zM71209V1;
                            if (abstractC13485p.f75515a == 1 && i24 == 0) {
                                i27 = c13476g.f75484m;
                                i14++;
                            } else if (c13476g.f75472j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = abstractC13485p.f75516b.f74478N0[this.f75520f];
                            if (f13 >= LlmConfig.TEMPERATURE_MIN) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -abstractC13485p.f75523i.f75468f;
                        }
                    }
                    i25++;
                    zM71209V1 = z11;
                    i11 = 8;
                }
                z10 = zM71209V1;
                f10 = LlmConfig.TEMPERATURE_MIN;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zM71209V1 = z10;
                    i11 = 8;
                }
            }
            int i29 = this.f75522h.f75469g;
            if (z10) {
                i29 = this.f75523i.f75469g;
            }
            float f14 = 0.5f;
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f15 = i20 - i13;
                int i30 = (int) ((f15 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    AbstractC13485p abstractC13485p2 = this.f75452k.get(i31);
                    float f16 = f14;
                    int i33 = i29;
                    if (abstractC13485p2.f75516b.m71114X() != 8 && abstractC13485p2.f75518d == C13245e.b.MATCH_CONSTRAINT) {
                        C13476g c13476g2 = abstractC13485p2.f75519e;
                        if (c13476g2.f75472j) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((abstractC13485p2.f75516b.f74478N0[this.f75520f] * f15) / f11) + f16) : i30;
                            int i35 = this.f75520f;
                            C13245e c13245e = abstractC13485p2.f75516b;
                            if (i35 == 0) {
                                i18 = c13245e.f74451A;
                                i19 = c13245e.f74547z;
                            } else {
                                i18 = c13245e.f74457D;
                                i19 = c13245e.f74455C;
                            }
                            int i36 = i32;
                            int iMax = Math.max(i19, abstractC13485p2.f75515a == 1 ? Math.min(i34, c13476g2.f75484m) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i36 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i36;
                            }
                            abstractC13485p2.f75519e.mo72135d(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    f14 = f16;
                    i29 = i33;
                    f15 = f15;
                    i30 = i30;
                }
                i15 = i29;
                f12 = f14;
                int i37 = i32;
                if (i37 > 0) {
                    i14 -= i37;
                    i13 = 0;
                    for (int i38 = 0; i38 < size; i38++) {
                        AbstractC13485p abstractC13485p3 = this.f75452k.get(i38);
                        if (abstractC13485p3.f75516b.m71114X() != 8) {
                            if (i38 > 0 && i38 >= i21) {
                                i13 += abstractC13485p3.f75522h.f75468f;
                            }
                            i13 += abstractC13485p3.f75519e.f75469g;
                            if (i38 < i22 && i38 < i10) {
                                i13 += -abstractC13485p3.f75523i.f75468f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f75453l == 2 && i37 == 0) {
                    i16 = 0;
                    this.f75453l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i20) {
                this.f75453l = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.f75453l = i17;
            }
            int i39 = this.f75453l;
            if (i39 == 1) {
                int i40 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : i16;
                if (i14 > 0) {
                    i40 = i16;
                }
                int i41 = i15;
                while (i16 < size) {
                    AbstractC13485p abstractC13485p4 = this.f75452k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC13485p4.f75516b.m71114X() == 8) {
                        abstractC13485p4.f75522h.mo72135d(i41);
                        abstractC13485p4.f75523i.mo72135d(i41);
                    } else {
                        if (i16 > 0) {
                            i41 = z10 ? i41 - i40 : i41 + i40;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            C13475f c13475f = abstractC13485p4.f75522h;
                            i41 = z10 ? i41 - c13475f.f75468f : i41 + c13475f.f75468f;
                        }
                        if (z10) {
                            abstractC13485p4.f75523i.mo72135d(i41);
                        } else {
                            abstractC13485p4.f75522h.mo72135d(i41);
                        }
                        C13476g c13476g3 = abstractC13485p4.f75519e;
                        int i42 = c13476g3.f75469g;
                        if (abstractC13485p4.f75518d == C13245e.b.MATCH_CONSTRAINT && abstractC13485p4.f75515a == 1) {
                            i42 = c13476g3.f75484m;
                        }
                        i41 = z10 ? i41 - i42 : i41 + i42;
                        if (z10) {
                            abstractC13485p4.f75522h.mo72135d(i41);
                        } else {
                            abstractC13485p4.f75523i.mo72135d(i41);
                        }
                        abstractC13485p4.f75521g = true;
                        if (i16 < i22 && i16 < i10) {
                            C13475f c13475f2 = abstractC13485p4.f75523i;
                            i41 = z10 ? i41 - (-c13475f2.f75468f) : i41 + (-c13475f2.f75468f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i39 == 0) {
                int i43 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i43 = i16;
                }
                int i44 = i15;
                while (i16 < size) {
                    AbstractC13485p abstractC13485p5 = this.f75452k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC13485p5.f75516b.m71114X() == 8) {
                        abstractC13485p5.f75522h.mo72135d(i44);
                        abstractC13485p5.f75523i.mo72135d(i44);
                    } else {
                        int i45 = z10 ? i44 - i43 : i44 + i43;
                        if (i16 > 0 && i16 >= i21) {
                            C13475f c13475f3 = abstractC13485p5.f75522h;
                            i45 = z10 ? i45 - c13475f3.f75468f : i45 + c13475f3.f75468f;
                        }
                        if (z10) {
                            abstractC13485p5.f75523i.mo72135d(i45);
                        } else {
                            abstractC13485p5.f75522h.mo72135d(i45);
                        }
                        C13476g c13476g4 = abstractC13485p5.f75519e;
                        int iMin = c13476g4.f75469g;
                        if (abstractC13485p5.f75518d == C13245e.b.MATCH_CONSTRAINT && abstractC13485p5.f75515a == 1) {
                            iMin = Math.min(iMin, c13476g4.f75484m);
                        }
                        i44 = z10 ? i45 - iMin : i45 + iMin;
                        if (z10) {
                            abstractC13485p5.f75522h.mo72135d(i44);
                        } else {
                            abstractC13485p5.f75523i.mo72135d(i44);
                        }
                        if (i16 < i22 && i16 < i10) {
                            C13475f c13475f4 = abstractC13485p5.f75523i;
                            i44 = z10 ? i44 - (-c13475f4.f75468f) : i44 + (-c13475f4.f75468f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i39 == 2) {
                int i46 = this.f75520f;
                C13245e c13245e2 = this.f75516b;
                float fM71068A = i46 == 0 ? c13245e2.m71068A() : c13245e2.m71106T();
                if (z10) {
                    fM71068A = 1.0f - fM71068A;
                }
                int i47 = (int) (((i20 - i13) * fM71068A) + f12);
                if (i47 < 0 || i14 > 0) {
                    i47 = i16;
                }
                int i48 = z10 ? i15 - i47 : i15 + i47;
                while (i16 < size) {
                    AbstractC13485p abstractC13485p6 = this.f75452k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC13485p6.f75516b.m71114X() == 8) {
                        abstractC13485p6.f75522h.mo72135d(i48);
                        abstractC13485p6.f75523i.mo72135d(i48);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            C13475f c13475f5 = abstractC13485p6.f75522h;
                            i48 = z10 ? i48 - c13475f5.f75468f : i48 + c13475f5.f75468f;
                        }
                        if (z10) {
                            abstractC13485p6.f75523i.mo72135d(i48);
                        } else {
                            abstractC13485p6.f75522h.mo72135d(i48);
                        }
                        C13476g c13476g5 = abstractC13485p6.f75519e;
                        int i49 = c13476g5.f75469g;
                        if (abstractC13485p6.f75518d == C13245e.b.MATCH_CONSTRAINT && abstractC13485p6.f75515a == 1) {
                            i49 = c13476g5.f75484m;
                        }
                        i48 = z10 ? i48 - i49 : i48 + i49;
                        if (z10) {
                            abstractC13485p6.f75522h.mo72135d(i48);
                        } else {
                            abstractC13485p6.f75523i.mo72135d(i48);
                        }
                        if (i16 < i22 && i16 < i10) {
                            C13475f c13475f6 = abstractC13485p6.f75523i;
                            i48 = z10 ? i48 - (-c13475f6.f75468f) : i48 + (-c13475f6.f75468f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: d */
    public void mo72111d() {
        Iterator<AbstractC13485p> it = this.f75452k.iterator();
        while (it.hasNext()) {
            it.next().mo72111d();
        }
        int size = this.f75452k.size();
        if (size < 1) {
            return;
        }
        C13245e c13245e = this.f75452k.get(0).f75516b;
        C13245e c13245e2 = this.f75452k.get(size - 1).f75516b;
        if (this.f75520f == 0) {
            C13244d c13244d = c13245e.f74483Q;
            C13244d c13244d2 = c13245e2.f74487S;
            C13475f c13475fM72173i = m72173i(c13244d, 0);
            int iM71051f = c13244d.m71051f();
            C13245e c13245eM72117r = m72117r();
            if (c13245eM72117r != null) {
                iM71051f = c13245eM72117r.f74483Q.m71051f();
            }
            if (c13475fM72173i != null) {
                m72169b(this.f75522h, c13475fM72173i, iM71051f);
            }
            C13475f c13475fM72173i2 = m72173i(c13244d2, 0);
            int iM71051f2 = c13244d2.m71051f();
            C13245e c13245eM72118s = m72118s();
            if (c13245eM72118s != null) {
                iM71051f2 = c13245eM72118s.f74487S.m71051f();
            }
            if (c13475fM72173i2 != null) {
                m72169b(this.f75523i, c13475fM72173i2, -iM71051f2);
            }
        } else {
            C13244d c13244d3 = c13245e.f74485R;
            C13244d c13244d4 = c13245e2.f74489T;
            C13475f c13475fM72173i3 = m72173i(c13244d3, 1);
            int iM71051f3 = c13244d3.m71051f();
            C13245e c13245eM72117r2 = m72117r();
            if (c13245eM72117r2 != null) {
                iM71051f3 = c13245eM72117r2.f74485R.m71051f();
            }
            if (c13475fM72173i3 != null) {
                m72169b(this.f75522h, c13475fM72173i3, iM71051f3);
            }
            C13475f c13475fM72173i4 = m72173i(c13244d4, 1);
            int iM71051f4 = c13244d4.m71051f();
            C13245e c13245eM72118s2 = m72118s();
            if (c13245eM72118s2 != null) {
                iM71051f4 = c13245eM72118s2.f74489T.m71051f();
            }
            if (c13475fM72173i4 != null) {
                m72169b(this.f75523i, c13475fM72173i4, -iM71051f4);
            }
        }
        this.f75522h.f75463a = this;
        this.f75523i.f75463a = this;
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: e */
    public void mo72112e() {
        for (int i10 = 0; i10 < this.f75452k.size(); i10++) {
            this.f75452k.get(i10).mo72112e();
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: f */
    public void mo72113f() {
        this.f75517c = null;
        Iterator<AbstractC13485p> it = this.f75452k.iterator();
        while (it.hasNext()) {
            it.next().mo72113f();
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: j */
    public long mo72114j() {
        int size = this.f75452k.size();
        long jMo72114j = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC13485p abstractC13485p = this.f75452k.get(i10);
            jMo72114j = jMo72114j + ((long) abstractC13485p.f75522h.f75468f) + abstractC13485p.mo72114j() + ((long) abstractC13485p.f75523i.f75468f);
        }
        return jMo72114j;
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: m */
    public boolean mo72115m() {
        int size = this.f75452k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f75452k.get(i10).mo72115m()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m72116q() {
        C13245e c13245e;
        ArrayList<AbstractC13485p> arrayList;
        C13245e c13245e2 = this.f75516b;
        C13245e c13245eM71094N = c13245e2.m71094N(this.f75520f);
        while (true) {
            C13245e c13245e3 = c13245eM71094N;
            c13245e = c13245e2;
            c13245e2 = c13245e3;
            if (c13245e2 == null) {
                break;
            } else {
                c13245eM71094N = c13245e2.m71094N(this.f75520f);
            }
        }
        this.f75516b = c13245e;
        this.f75452k.add(c13245e.m71098P(this.f75520f));
        C13245e c13245eM71090L = c13245e.m71090L(this.f75520f);
        while (true) {
            arrayList = this.f75452k;
            if (c13245eM71090L == null) {
                break;
            }
            arrayList.add(c13245eM71090L.m71098P(this.f75520f));
            c13245eM71090L = c13245eM71090L.m71090L(this.f75520f);
        }
        for (AbstractC13485p abstractC13485p : arrayList) {
            int i10 = this.f75520f;
            if (i10 == 0) {
                abstractC13485p.f75516b.f74501c = this;
            } else if (i10 == 1) {
                abstractC13485p.f75516b.f74503d = this;
            }
        }
        if (this.f75520f == 0 && ((C13246f) this.f75516b.m71092M()).m71209V1() && this.f75452k.size() > 1) {
            ArrayList<AbstractC13485p> arrayList2 = this.f75452k;
            this.f75516b = arrayList2.get(arrayList2.size() - 1).f75516b;
        }
        int i11 = this.f75520f;
        C13245e c13245e4 = this.f75516b;
        this.f75453l = i11 == 0 ? c13245e4.m71070B() : c13245e4.m71108U();
    }

    /* JADX INFO: renamed from: r */
    public final C13245e m72117r() {
        for (int i10 = 0; i10 < this.f75452k.size(); i10++) {
            AbstractC13485p abstractC13485p = this.f75452k.get(i10);
            if (abstractC13485p.f75516b.m71114X() != 8) {
                return abstractC13485p.f75516b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final C13245e m72118s() {
        for (int size = this.f75452k.size() - 1; size >= 0; size--) {
            AbstractC13485p abstractC13485p = this.f75452k.get(size);
            if (abstractC13485p.f75516b.m71114X() != 8) {
                return abstractC13485p.f75516b;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f75520f == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC13485p abstractC13485p : this.f75452k) {
            sb2.append("<");
            sb2.append(abstractC13485p);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
