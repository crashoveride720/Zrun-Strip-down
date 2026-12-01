package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9335pc implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f54373H = 0;

    /* JADX INFO: renamed from: A */
    public int f54374A;

    /* JADX INFO: renamed from: B */
    public int f54375B;

    /* JADX INFO: renamed from: C */
    public long f54376C;

    /* JADX INFO: renamed from: D */
    public InterfaceC8919e6 f54377D;

    /* JADX INFO: renamed from: E */
    public C9298oc[] f54378E;

    /* JADX INFO: renamed from: F */
    public long[][] f54379F;

    /* JADX INFO: renamed from: G */
    public int f54380G;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9709zd f54381a;

    /* JADX INFO: renamed from: b */
    public final int f54382b;

    /* JADX INFO: renamed from: c */
    public final rq2 f54383c;

    /* JADX INFO: renamed from: d */
    public final rq2 f54384d;

    /* JADX INFO: renamed from: e */
    public final rq2 f54385e;

    /* JADX INFO: renamed from: f */
    public final rq2 f54386f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f54387g;

    /* JADX INFO: renamed from: h */
    public final C9522uc f54388h;

    /* JADX INFO: renamed from: i */
    public final List f54389i;

    /* JADX INFO: renamed from: j */
    public final List f54390j;

    /* JADX INFO: renamed from: k */
    public final List f54391k;

    /* JADX INFO: renamed from: l */
    public m94 f54392l;

    /* JADX INFO: renamed from: m */
    public int f54393m;

    /* JADX INFO: renamed from: n */
    public int f54394n;

    /* JADX INFO: renamed from: o */
    public long f54395o;

    /* JADX INFO: renamed from: p */
    public int f54396p;

    /* JADX INFO: renamed from: q */
    public rq2 f54397q;

    /* JADX INFO: renamed from: r */
    public int f54398r;

    /* JADX INFO: renamed from: s */
    public int f54399s;

    /* JADX INFO: renamed from: t */
    public int f54400t;

    /* JADX INFO: renamed from: u */
    public int f54401u;

    /* JADX INFO: renamed from: v */
    public boolean f54402v;

    /* JADX INFO: renamed from: w */
    public boolean f54403w;

    /* JADX INFO: renamed from: x */
    public boolean f54404x;

    /* JADX INFO: renamed from: y */
    public long f54405y;

    /* JADX INFO: renamed from: z */
    public boolean f54406z;

    static {
        int i10 = C9186lc.f51934a;
    }

    public C9335pc(InterfaceC9709zd interfaceC9709zd, int i10) {
        this.f54381a = interfaceC9709zd;
        this.f54382b = i10;
        this.f54392l = m94.m52735r();
        this.f54393m = (i10 & 4) != 0 ? 3 : 0;
        this.f54388h = new C9522uc();
        this.f54389i = new ArrayList();
        this.f54386f = new rq2(16);
        this.f54387g = new ArrayDeque();
        this.f54383c = new rq2(g54.f48158a);
        this.f54384d = new rq2(6);
        this.f54385e = new rq2();
        this.f54398r = -1;
        this.f54377D = InterfaceC8919e6.f46772l1;
        this.f54378E = new C9298oc[0];
        this.f54390j = new ArrayList();
        this.f54391k = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m54213b(C8778ad c8778ad, long j10, long j11) {
        int iM54216j = m54216j(c8778ad, j10);
        return iM54216j == -1 ? j11 : Math.min(c8778ad.f42696c[iM54216j], j11);
    }

    /* JADX INFO: renamed from: h */
    private final void m54215h() {
        this.f54393m = 0;
        this.f54396p = 0;
    }

    /* JADX INFO: renamed from: j */
    public static int m54216j(C8778ad c8778ad, long j10) {
        int iM46194b = c8778ad.m46194b(j10);
        return iM46194b == -1 ? c8778ad.m46195c(j10) : iM46194b;
    }

    /* JADX INFO: renamed from: k */
    public static int m54217k(int i10) {
        return i10 != 1903435808 ? 0 : 1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f54387g.clear();
        this.f54396p = 0;
        this.f54398r = -1;
        this.f54399s = 0;
        this.f54400t = 0;
        this.f54401u = 0;
        this.f54402v = false;
        this.f54374A = 0;
        this.f54375B = 0;
        this.f54390j.clear();
        this.f54391k.clear();
        if (j10 == 0) {
            if (this.f54393m != 3) {
                m54215h();
                return;
            } else {
                this.f54388h.m56511a();
                this.f54389i.clear();
                return;
            }
        }
        for (C9298oc c9298oc : this.f54378E) {
            C8778ad c8778ad = c9298oc.f53780b;
            int iM46194b = c8778ad.m46194b(j11);
            if (iM46194b == -1) {
                iM46194b = c8778ad.m46195c(j11);
            }
            c9298oc.f53785g = iM46194b;
            C9330p7 c9330p7 = c9298oc.f53782d;
            if (c9330p7 != null) {
                c9330p7.m54125a();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        InterfaceC9071i7 interfaceC9071i7M56921b = C9559vc.m56921b(interfaceC8845c6);
        this.f54392l = interfaceC9071i7M56921b != null ? m94.m52736s(interfaceC9071i7M56921b) : m94.m52735r();
        return interfaceC9071i7M56921b == null;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:144:0x02df  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:220:0x0497 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cc  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        long j10;
        long j11;
        byte b10;
        long j12;
        char c10;
        int i10;
        int i11;
        int iM49611c;
        int i12;
        int iM55258b;
        long j13;
        byte b11;
        boolean z10;
        int i13;
        while (true) {
            int i14 = this.f54393m;
            boolean z11 = true;
            byte b12 = 0;
            if (i14 == 0) {
                if (this.f54396p == 0) {
                    rq2 rq2Var = this.f54386f;
                    if (!interfaceC8845c6.mo47652Z0(rq2Var.m55239H(), 0, 8, true)) {
                        return -1;
                    }
                    this.f54396p = 8;
                    rq2Var.m55238G(0);
                    this.f54395o = rq2Var.m55256Y();
                    this.f54394n = rq2Var.m55258b();
                }
                long j14 = this.f54395o;
                if (j14 == 1) {
                    rq2 rq2Var2 = this.f54386f;
                    interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 8, 8);
                    this.f54396p += 8;
                    this.f54395o = rq2Var2.m55266j();
                } else if (j14 == 0) {
                    long jMo47645P0 = interfaceC8845c6.mo47645P0();
                    if (jMo47645P0 == -1) {
                        nm3 nm3Var = (nm3) this.f54387g.peek();
                        jMo47645P0 = nm3Var != null ? nm3Var.f53419b : -1L;
                    }
                    if (jMo47645P0 != -1) {
                        this.f54395o = (jMo47645P0 - interfaceC8845c6.mo47644O0()) + ((long) this.f54396p);
                    }
                }
                long j15 = this.f54395o;
                int i15 = this.f54396p;
                long j16 = i15;
                if (j15 < j16) {
                    if (this.f54394n != 1718773093 || i15 != 8) {
                        throw C8896dj.m48238c("Atom size less than header length (unsupported).");
                    }
                    this.f54395o = j16;
                    i15 = 8;
                }
                int i16 = this.f54394n;
                if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1701082227 || i16 == 1835365473 || i16 == 1635284069 || i16 == 1953654118) {
                    long jMo47644O0 = interfaceC8845c6.mo47644O0();
                    long j17 = this.f54395o;
                    long j18 = jMo47644O0 + j17;
                    long j19 = this.f54396p;
                    if (j17 != j19 && this.f54394n == 1835365473) {
                        rq2 rq2Var3 = this.f54385e;
                        rq2Var3.m55279z(8);
                        interfaceC8845c6.mo47651Y0(rq2Var3.m55239H(), 0, 8);
                        C9558vb.m56900e(rq2Var3);
                        interfaceC8845c6.mo47654c(rq2Var3.m55237F());
                        interfaceC8845c6.mo47642K0();
                    }
                    long j20 = j18 - j19;
                    this.f54387g.push(new nm3(this.f54394n, j20));
                    if (this.f54395o == this.f54396p) {
                        m54218i(j20);
                    } else {
                        m54215h();
                    }
                } else {
                    if (i16 == 1835296868 || i16 == 1836476516 || i16 == 1751411826 || i16 == 1937011556 || i16 == 1937011827 || i16 == 1937011571 || i16 == 1668576371 || i16 == 1701606260 || i16 == 1937011555 || i16 == 1937011578 || i16 == 1937013298 || i16 == 1937007471 || i16 == 1668232756 || i16 == 1953196132 || i16 == 1718909296 || i16 == 1969517665 || i16 == 1801812339 || i16 == 1768715124 || i16 == 1667785072) {
                        g64.m49637h(i15 == 8);
                        g64.m49637h(this.f54395o <= 2147483647L);
                        rq2 rq2Var4 = new rq2((int) this.f54395o);
                        System.arraycopy(this.f54386f.m55239H(), 0, rq2Var4.m55239H(), 0, 8);
                        this.f54397q = rq2Var4;
                    } else {
                        this.f54397q = null;
                    }
                    this.f54393m = 1;
                }
            } else {
                if (i14 != 1) {
                    if (i14 != 2) {
                        if (i14 == 3) {
                            this.f54388h.m56512b(interfaceC8845c6, c8810b7, this.f54389i);
                            if (c8810b7.f44327a != 0) {
                                return 1;
                            }
                            m54215h();
                            return 1;
                        }
                        List list = this.f54390j;
                        C8778ad c8778ad = (C8778ad) list.get(this.f54374A);
                        int i17 = this.f54375B;
                        int i18 = c8778ad.f42695b;
                        if (i17 < i18) {
                            long j21 = c8778ad.f42696c[i17];
                            if (interfaceC8845c6.mo47644O0() != j21) {
                                c8810b7.f44327a = j21;
                                return 1;
                            }
                            int i19 = c8778ad.f42697d[this.f54375B];
                            rq2 rq2Var5 = this.f54385e;
                            rq2Var5.m55279z(i19);
                            interfaceC8845c6.mo47650X0(rq2Var5.m55239H(), 0, i19);
                            String strM55267k = rq2Var5.m55267k(Math.min(rq2Var5.m55250S(), rq2Var5.m55234C()), StandardCharsets.UTF_8);
                            long[] jArr = c8778ad.f42699f;
                            long jM52698S = m93.m52698S(jArr[this.f54375B]);
                            int i20 = this.f54375B + 1;
                            long jM52698S2 = i20 < i18 ? m93.m52698S(jArr[i20]) : m93.m52698S(c8778ad.f42702i);
                            List list2 = this.f54391k;
                            C8812b9 c8812b9 = new C8812b9();
                            c8812b9.m46875a(jM52698S);
                            c8812b9.m46876b(jM52698S2);
                            c8812b9.m46878d(new ox5(null, strM55267k));
                            list2.add(c8812b9.m46879e());
                            this.f54375B++;
                            return 0;
                        }
                        C9298oc[] c9298ocArr = this.f54378E;
                        int length = c9298ocArr.length;
                        int i21 = 0;
                        while (i21 < length) {
                            C9298oc c9298oc = c9298ocArr[i21];
                            if (c9298oc.f53779a.f59688l == c8778ad.f42694a.f59677a) {
                                lv5 lv5VarM53794c = c9298oc.m53794c();
                                lv5VarM53794c.getClass();
                                C9524ue c9524ue = lv5VarM53794c.f52277l;
                                ArrayList arrayList = new ArrayList();
                                if (c9524ue != null) {
                                    arrayList.addAll(c9524ue.m56546e(InterfaceC9486td.class, new i64() { // from class: com.google.android.gms.internal.ads.kc
                                        @Override // com.google.android.gms.internal.ads.i64
                                        /* JADX INFO: renamed from: a */
                                        public final /* synthetic */ boolean mo48098a(Object obj) {
                                            int i22 = C9335pc.f54373H;
                                            return !(((InterfaceC9486td) obj) instanceof InterfaceC8848c9);
                                        }
                                    }));
                                }
                                arrayList.addAll(this.f54391k);
                                gt5 gt5VarM52485a = lv5VarM53794c.m52485a();
                                gt5VarM52485a.m50016r0(new C9524ue(arrayList));
                                lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
                                String str = lv5VarM50013q.f52281p;
                                if (Objects.equals(str, "audio/mpeg") || C8771a6.m46028a(str)) {
                                    c9298oc.m53795d(lv5VarM50013q);
                                } else {
                                    c9298oc.f53781c.mo47478b(lv5VarM50013q);
                                    c9298oc.m53795d(null);
                                }
                            } else {
                                z11 = z11;
                            }
                            i21++;
                            z11 = z11;
                        }
                        this.f54374A++;
                        this.f54375B = 0;
                        this.f54391k.clear();
                        if (this.f54374A != list.size()) {
                            return 0;
                        }
                        this.f54393m = 2;
                        return 0;
                    }
                    long jMo47644O1 = interfaceC8845c6.mo47644O0();
                    int i22 = this.f54398r;
                    if (i22 == -1) {
                        j10 = 0;
                        int i23 = -1;
                        int i24 = -1;
                        int i25 = -1;
                        int i26 = 0;
                        byte b13 = 1;
                        byte b14 = 1;
                        long jMin = Long.MAX_VALUE;
                        long j22 = Long.MAX_VALUE;
                        long j23 = Long.MAX_VALUE;
                        long j24 = Long.MAX_VALUE;
                        long j25 = Long.MAX_VALUE;
                        j12 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                        while (true) {
                            C9298oc[] c9298ocArr2 = this.f54378E;
                            if (i26 >= c9298ocArr2.length) {
                                break;
                            }
                            C9298oc c9298oc2 = c9298ocArr2[i26];
                            int i27 = c9298oc2.f53785g;
                            C8778ad c8778ad2 = c9298oc2.f53780b;
                            byte b15 = b12;
                            if (i27 == c8778ad2.f42695b) {
                                j13 = jMo47644O1;
                            } else {
                                j13 = jMo47644O1;
                                long j26 = c8778ad2.f42699f[i27];
                                if (c9298oc2.m53792a()) {
                                    jMin = Math.min(jMin, j26);
                                } else if (c9298oc2.m53793b() && j26 < j23) {
                                    i23 = i26;
                                    j23 = j26;
                                }
                                long j27 = c8778ad2.f42696c[i27];
                                long[][] jArr2 = this.f54379F;
                                jArr2.getClass();
                                long j28 = jArr2[i26][i27];
                                long j29 = j27 - j13;
                                byte b16 = (j29 < 0 || j29 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) ? (byte) 1 : b15;
                                if (b16 == 0) {
                                    if (b14 == 0) {
                                        b11 = b15;
                                    } else {
                                        i25 = i26;
                                        b11 = b16;
                                        j25 = j29;
                                        j24 = j28;
                                    }
                                    if (j28 < j22) {
                                        i24 = i26;
                                        b13 = b16;
                                        j22 = j28;
                                    }
                                    b14 = b11;
                                } else {
                                    b11 = b14;
                                }
                                if (b16 == b11 && j29 < j25) {
                                    i25 = i26;
                                    b11 = b16;
                                    j25 = j29;
                                    j24 = j28;
                                }
                                if (j28 < j22) {
                                    i24 = i26;
                                    b13 = b16;
                                    j22 = j28;
                                }
                                b14 = b11;
                            }
                            i26++;
                            b12 = b15;
                            jMo47644O1 = j13;
                        }
                        j11 = jMo47644O1;
                        b10 = b12;
                        if (jMin == Long.MAX_VALUE || i23 == -1 || j23 > jMin) {
                            i22 = (j22 == Long.MAX_VALUE || b13 == 0 || j24 < j22 + 10485760) ? i25 : i24;
                        } else {
                            i22 = i23;
                        }
                        this.f54398r = i22;
                        if (i22 == -1) {
                            return -1;
                        }
                    } else {
                        j10 = 0;
                        j11 = jMo47644O1;
                        b10 = 0;
                        j12 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                    }
                    C9298oc c9298oc3 = this.f54378E[i22];
                    InterfaceC9293o7 interfaceC9293o7 = c9298oc3.f53781c;
                    int i28 = c9298oc3.f53785g;
                    C8778ad c8778ad3 = c9298oc3.f53780b;
                    long j30 = c8778ad3.f42696c[i28] + this.f54376C;
                    int[] iArr = c8778ad3.f42697d;
                    int i29 = iArr[i28];
                    C9330p7 c9330p7 = c9298oc3.f53782d;
                    long j31 = (j30 - j11) + ((long) this.f54399s);
                    if (j31 < j10 || j31 >= j12) {
                        c8810b7.f44327a = j30;
                        return 1;
                    }
                    C9634xc c9634xc = c9298oc3.f53779a;
                    if (c9634xc.f59684h == 1) {
                        j31 += 8;
                        i29 -= 8;
                    }
                    interfaceC8845c6.mo47654c((int) j31);
                    lv5 lv5Var = c9634xc.f59683g;
                    String str2 = lv5Var.f52281p;
                    if (!Objects.equals(str2, "video/avc") ? !(!Objects.equals(str2, "video/hevc") ? !Objects.equals(str2, "video/apv") : (this.f54382b & 128) == 0) : (this.f54382b & 32) == 0) {
                        c10 = 1;
                    } else {
                        c10 = 1;
                        this.f54402v = true;
                    }
                    int i30 = c9634xc.f59687k;
                    if (i30 == 0) {
                        lv5 lv5VarM53794c2 = c9298oc3.m53794c();
                        if ("audio/ac4".equals(str2)) {
                            if (this.f54400t == 0) {
                                rq2 rq2Var6 = this.f54385e;
                                C8882d5.m48057c(i29, rq2Var6);
                                interfaceC9293o7.mo49521a(rq2Var6, 7);
                                this.f54400t += 7;
                            }
                            i29 += 7;
                        } else if (lv5VarM53794c2 != null && Objects.equals(str2, "audio/mpeg")) {
                            rq2 rq2Var7 = this.f54385e;
                            rq2Var7.m55279z(4);
                            interfaceC8845c6.mo47651Y0(rq2Var7.m55239H(), 0, 4);
                            interfaceC8845c6.mo47642K0();
                            C9665y6 c9665y6 = new C9665y6();
                            if (c9665y6.m58138a(rq2Var7.m55258b()) && !Objects.equals(lv5VarM53794c2.f52281p, c9665y6.f60106b)) {
                                gt5 gt5VarM52485a2 = lv5VarM53794c2.m52485a();
                                String str3 = c9665y6.f60106b;
                                str3.getClass();
                                gt5VarM52485a2.m50022u0(str3);
                                lv5VarM53794c2 = gt5VarM52485a2.m50013q();
                            }
                            interfaceC9293o7.mo47478b(lv5VarM53794c2);
                            c9298oc3.m53795d(null);
                        } else if (lv5VarM53794c2 != null && C8771a6.m46028a(str2)) {
                            interfaceC9293o7.mo47478b(C8771a6.m46036i(interfaceC8845c6, i29, lv5VarM53794c2));
                            c9298oc3.m53795d(null);
                        } else if (c9330p7 != null) {
                            c9330p7.m54126b(interfaceC8845c6);
                        }
                        while (true) {
                            int i31 = this.f54400t;
                            if (i31 >= i29) {
                                break;
                            }
                            int iMo49522d = interfaceC9293o7.mo49522d(interfaceC8845c6, i29 - i31, false);
                            this.f54399s += iMo49522d;
                            this.f54400t += iMo49522d;
                            this.f54401u -= iMo49522d;
                        }
                    } else {
                        rq2 rq2Var8 = this.f54384d;
                        byte[] bArrM55239H = rq2Var8.m55239H();
                        bArrM55239H[b10] = b10;
                        bArrM55239H[c10] = b10;
                        bArrM55239H[2] = b10;
                        int i32 = 4 - i30;
                        i29 += i32;
                        while (this.f54400t < i29) {
                            int i33 = this.f54401u;
                            if (i33 == 0) {
                                if (this.f54402v) {
                                    i10 = i30;
                                } else {
                                    i10 = i30;
                                    if (g54.m49611c(lv5Var) + i30 <= iArr[i28] - this.f54399s) {
                                        iM49611c = g54.m49611c(lv5Var);
                                        i11 = i10 + iM49611c;
                                    }
                                    interfaceC8845c6.mo47650X0(bArrM55239H, i32, i11);
                                    this.f54399s += i11;
                                    i12 = b10;
                                    rq2Var8.m55238G(i12);
                                    iM55258b = rq2Var8.m55258b();
                                    if (iM55258b >= 0) {
                                        throw C8896dj.m48237b("Invalid NAL length", null);
                                    }
                                    this.f54401u = iM55258b - iM49611c;
                                    rq2 rq2Var9 = this.f54383c;
                                    rq2Var9.m55238G(i12);
                                    interfaceC9293o7.mo49521a(rq2Var9, 4);
                                    this.f54400t += 4;
                                    if (iM49611c > 0) {
                                        interfaceC9293o7.mo49521a(rq2Var8, iM49611c);
                                        this.f54400t += iM49611c;
                                        if (g54.m49612d(bArrM55239H, 4, iM49611c, lv5Var)) {
                                            this.f54402v = true;
                                        }
                                    }
                                }
                                i11 = i10;
                                iM49611c = b10;
                                interfaceC8845c6.mo47650X0(bArrM55239H, i32, i11);
                                this.f54399s += i11;
                                i12 = b10;
                                rq2Var8.m55238G(i12);
                                iM55258b = rq2Var8.m55258b();
                                if (iM55258b >= 0) {
                                    throw C8896dj.m48237b("Invalid NAL length", null);
                                }
                                this.f54401u = iM55258b - iM49611c;
                                rq2 rq2Var10 = this.f54383c;
                                rq2Var10.m55238G(i12);
                                interfaceC9293o7.mo49521a(rq2Var10, 4);
                                this.f54400t += 4;
                                if (iM49611c > 0) {
                                    interfaceC9293o7.mo49521a(rq2Var8, iM49611c);
                                    this.f54400t += iM49611c;
                                    if (g54.m49612d(bArrM55239H, 4, iM49611c, lv5Var)) {
                                        this.f54402v = true;
                                    }
                                }
                            } else {
                                i10 = i30;
                                int iMo49522d2 = interfaceC9293o7.mo49522d(interfaceC8845c6, i33, b10);
                                this.f54399s += iMo49522d2;
                                this.f54400t += iMo49522d2;
                                this.f54401u -= iMo49522d2;
                            }
                            i30 = i10;
                            b10 = 0;
                        }
                    }
                    long j32 = c8778ad3.f42699f[i28];
                    int i34 = c8778ad3.f42700g[i28];
                    if (!this.f54402v) {
                        i34 |= 67108864;
                    }
                    int i35 = i34;
                    if (c9330p7 != null) {
                        c9330p7.m54127c(interfaceC9293o7, j32, i35, i29, 0, null);
                        if (i28 + 1 == c8778ad3.f42695b) {
                            c9330p7.m54128d(interfaceC9293o7, null);
                        }
                    } else {
                        interfaceC9293o7.mo47479e(j32, i35, i29, 0, null);
                    }
                    c9298oc3.f53785g++;
                    this.f54398r = -1;
                    this.f54399s = 0;
                    this.f54400t = 0;
                    this.f54401u = 0;
                    this.f54402v = false;
                    return 0;
                }
                long j33 = this.f54395o - ((long) this.f54396p);
                long jMo47644O2 = interfaceC8845c6.mo47644O0() + j33;
                rq2 rq2Var11 = this.f54397q;
                if (rq2Var11 != null) {
                    interfaceC8845c6.mo47650X0(rq2Var11.m55239H(), this.f54396p, (int) j33);
                    if (this.f54394n == 1718909296) {
                        this.f54403w = true;
                        rq2Var11.m55238G(8);
                        if (m54217k(rq2Var11.m55258b()) == 0) {
                            rq2Var11.m55241J(4);
                            while (true) {
                                if (rq2Var11.m55234C() <= 0) {
                                    i13 = 0;
                                    break;
                                }
                                if (m54217k(rq2Var11.m55258b()) != 0) {
                                    i13 = 1;
                                    break;
                                }
                            }
                        } else {
                            i13 = 1;
                            break;
                        }
                        this.f54380G = i13;
                    } else {
                        ArrayDeque arrayDeque = this.f54387g;
                        if (!arrayDeque.isEmpty()) {
                            ((nm3) arrayDeque.peek()).m53517b(new on3(this.f54394n, rq2Var11));
                        }
                    }
                } else {
                    if (!this.f54403w && this.f54394n == 1835295092) {
                        this.f54380G = 1;
                    }
                    if (j33 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        interfaceC8845c6.mo47654c((int) j33);
                    } else {
                        c8810b7.f44327a = interfaceC8845c6.mo47644O0() + j33;
                        z10 = true;
                    }
                    m54218i(jMo47644O2);
                    if (this.f54404x) {
                        this.f54406z = true;
                        c8810b7.f44327a = this.f54405y;
                        this.f54404x = false;
                    } else if (!z10) {
                        continue;
                    }
                    if (this.f54393m != 2) {
                        return 1;
                    }
                }
                z10 = false;
                m54218i(jMo47644O2);
                if (this.f54404x) {
                    this.f54406z = true;
                    c8810b7.f44327a = this.f54405y;
                    this.f54404x = false;
                } else if (!z10) {
                    continue;
                }
                if (this.f54393m != 2) {
                    return 1;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        if ((this.f54382b & 16) == 0) {
            interfaceC8919e6 = new C8853ce(interfaceC8919e6, this.f54381a);
        }
        this.f54377D = interfaceC8919e6;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0302  */
    /* JADX WARN: Code duplicated, block: B:146:0x0314  */
    /* JADX WARN: Code duplicated, block: B:149:0x0325  */
    /* JADX WARN: Code duplicated, block: B:151:0x032c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0350  */
    /* JADX WARN: Code duplicated, block: B:160:0x0359  */
    /* JADX WARN: Code duplicated, block: B:163:0x0363  */
    /* JADX WARN: Code duplicated, block: B:166:0x0371 A[EDGE_INSN: B:166:0x0371->B:167:0x0373 BREAK  A[LOOP:6: B:161:0x035d->B:256:?]] */
    /* JADX WARN: Code duplicated, block: B:169:0x0377  */
    /* JADX WARN: Code duplicated, block: B:205:0x045b  */
    /* JADX WARN: Code duplicated, block: B:206:0x045d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0452 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0371 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x036f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[LOOP:6: B:161:0x035d->B:256:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final void m54218i(long j10) throws C8896dj {
        C9524ue c9524ueM56899d;
        ArrayDeque arrayDeque;
        int i10;
        C9524ue c9524ueM56897b;
        int i11;
        ArrayDeque arrayDeque2;
        int i12;
        List list;
        int i13;
        long j11;
        ArrayList arrayList;
        int i14;
        String str;
        ArrayList arrayList2;
        long j12;
        long j13;
        C9524ue c9524ue;
        List list2;
        C9524ue c9524ue2;
        C9524ue c9524ue3;
        C9524ue c9524ue4;
        lv5 lv5VarM50013q;
        String str2;
        boolean z10;
        int i15;
        boolean z11;
        C9298oc c9298oc;
        ArrayList arrayList3;
        Iterator it;
        int i16;
        xk3 xk3Var;
        int i17;
        while (true) {
            ArrayDeque arrayDeque3 = this.f54387g;
            if (arrayDeque3.isEmpty() || ((nm3) arrayDeque3.peek()).f53419b != j10) {
                break;
            }
            nm3 nm3Var = (nm3) arrayDeque3.pop();
            if (nm3Var.f54583a == 1836019574) {
                nm3 nm3VarM53520e = nm3Var.m53520e(1835365473);
                ArrayList arrayList4 = new ArrayList();
                if (nm3VarM53520e != null) {
                    c9524ueM56899d = C9558vb.m56899d(nm3VarM53520e);
                    if (this.f54406z) {
                        c9524ueM56899d.getClass();
                        xk3 xk3Var2 = (xk3) c9524ueM56899d.m56544c(xk3.class, new i64() { // from class: com.google.android.gms.internal.ads.ic
                            @Override // com.google.android.gms.internal.ads.i64
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ boolean mo48098a(Object obj) {
                                int i18 = C9335pc.f54373H;
                                return ((xk3) obj).f59785a.equals("auxiliary.tracks.interleaved");
                            }
                        });
                        if (xk3Var2 != null && xk3Var2.f59786b[0] == 0) {
                            this.f54376C = this.f54405y + 16;
                        }
                        xk3 xk3Var3 = (xk3) c9524ueM56899d.m56544c(xk3.class, new i64() { // from class: com.google.android.gms.internal.ads.jc
                            @Override // com.google.android.gms.internal.ads.i64
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ boolean mo48098a(Object obj) {
                                int i18 = C9335pc.f54373H;
                                return ((xk3) obj).f59785a.equals("auxiliary.tracks.map");
                            }
                        });
                        xk3Var3.getClass();
                        List listM57892b = xk3Var3.m57892b();
                        ArrayList arrayList5 = new ArrayList(listM57892b.size());
                        for (int i18 = 0; i18 < listM57892b.size(); i18++) {
                            int iIntValue = ((Integer) listM57892b.get(i18)).intValue();
                            if (iIntValue == 0) {
                                i17 = 1;
                            } else if (iIntValue != 1) {
                                i17 = 3;
                                if (iIntValue != 2) {
                                    i17 = iIntValue != 3 ? 0 : 4;
                                }
                            } else {
                                i17 = 2;
                            }
                            arrayList5.add(Integer.valueOf(i17));
                        }
                        arrayList4 = arrayList5;
                    } else {
                        if (c9524ueM56899d != null && (this.f54382b & 64) != 0 && (xk3Var = (xk3) c9524ueM56899d.m56544c(xk3.class, new i64() { // from class: com.google.android.gms.internal.ads.hc
                            @Override // com.google.android.gms.internal.ads.i64
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ boolean mo48098a(Object obj) {
                                int i19 = C9335pc.f54373H;
                                return ((xk3) obj).f59785a.equals("auxiliary.tracks.offset");
                            }
                        })) != null) {
                            long jM55266j = new rq2(xk3Var.f59786b).m55266j();
                            if (jM55266j > 0) {
                                this.f54405y = jM55266j;
                                this.f54404x = true;
                                arrayDeque = arrayDeque3;
                            }
                        }
                        arrayDeque.clear();
                        if (this.f54404x) {
                            if (true != this.f54390j.isEmpty()) {
                                i10 = 4;
                            } else {
                                i10 = 2;
                            }
                            this.f54393m = i10;
                        }
                    }
                } else {
                    c9524ueM56899d = null;
                }
                ArrayList arrayList6 = new ArrayList();
                int i19 = this.f54380G;
                ArrayList arrayList7 = arrayList4;
                C9516u6 c9516u6 = new C9516u6();
                on3 on3VarM53519d = nm3Var.m53519d(1969517665);
                if (on3VarM53519d != null) {
                    c9524ueM56897b = C9558vb.m56897b(on3VarM53519d, false);
                    c9516u6.m56423a(c9524ueM56897b);
                } else {
                    c9524ueM56897b = null;
                }
                on3 on3VarM53519d2 = nm3Var.m53519d(1836476516);
                on3VarM53519d2.getClass();
                boolean z12 = 1 == i19;
                C9524ue c9524ue5 = new C9524ue(-9223372036854775807L, C9558vb.m56898c(on3VarM53519d2.f53983b));
                int i20 = this.f54382b;
                ArrayList arrayList8 = arrayList7;
                ArrayList arrayList9 = arrayList6;
                C9524ue c9524ue6 = c9524ueM56897b;
                C9524ue c9524ue7 = c9524ue5;
                List<C8778ad> listM56896a = C9558vb.m56896a(nm3Var, c9516u6, -9223372036854775807L, null, 1 == (i20 & 1), z12, new x54() { // from class: com.google.android.gms.internal.ads.mc
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        C9634xc c9634xc = (C9634xc) obj;
                        if (c9634xc == null) {
                            return null;
                        }
                        return c9634xc;
                    }
                }, false);
                if (this.f54406z) {
                    g64.m49638i(arrayList8.size() == listM56896a.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(arrayList8.size()), Integer.valueOf(listM56896a.size())));
                }
                ArrayList arrayList10 = new ArrayList();
                Iterator it2 = listM56896a.iterator();
                while (true) {
                    i11 = -1;
                    if (!it2.hasNext()) {
                        break;
                    }
                    int i21 = ((C8778ad) it2.next()).f42694a.f59688l;
                    if (i21 != -1) {
                        Integer numValueOf = Integer.valueOf(i21);
                        if (!arrayList10.contains(numValueOf)) {
                            arrayList10.add(numValueOf);
                        }
                    }
                }
                List list3 = this.f54390j;
                list3.clear();
                for (C8778ad c8778ad : listM56896a) {
                    if (arrayList10.contains(Integer.valueOf(c8778ad.f42694a.f59677a))) {
                        list3.add(c8778ad);
                    }
                }
                String strM49687a = C9001gc.m49687a(listM56896a);
                long j14 = -9223372036854775807L;
                long j15 = -9223372036854775807L;
                int size = -1;
                int i22 = 0;
                int i23 = 0;
                while (i22 < listM56896a.size()) {
                    C8778ad c8778ad2 = (C8778ad) listM56896a.get(i22);
                    int i24 = c8778ad2.f42695b;
                    if (i24 == 0) {
                        arrayDeque2 = arrayDeque3;
                    } else {
                        C9634xc c9634xc = c8778ad2.f42694a;
                        arrayDeque2 = arrayDeque3;
                        if (c9634xc.f59689m) {
                            InterfaceC8919e6 interfaceC8919e6 = this.f54377D;
                            i12 = i23 + 1;
                            list = list3;
                            int i25 = c9634xc.f59678b;
                            C9298oc c9298oc2 = new C9298oc(c9634xc, c8778ad2, interfaceC8919e6.mo46052y(i23, i25));
                            int i26 = i20;
                            long j16 = c9634xc.f59681e;
                            if (j16 == j15) {
                                j16 = c8778ad2.f42702i;
                            }
                            i13 = i26;
                            InterfaceC9293o7 interfaceC9293o7 = c9298oc2.f53781c;
                            interfaceC9293o7.mo53749c(j16);
                            long jMax = Math.max(j14, j16);
                            lv5 lv5Var = c9634xc.f59683g;
                            j11 = jMax;
                            String str3 = lv5Var.f52281p;
                            boolean zEquals = "audio/true-hd".equals(str3);
                            int i27 = c8778ad2.f42698e;
                            int i28 = zEquals ? i27 * 16 : i27 + 30;
                            gt5 gt5VarM52485a = lv5Var.m52485a();
                            gt5VarM52485a.m50024v0(i28);
                            if (i25 == 2) {
                                int i29 = lv5Var.f52271f;
                                if ((i13 & 8) != 0) {
                                    i29 |= size == -1 ? 1 : 2;
                                }
                                if (this.f54406z) {
                                    arrayList = arrayList8;
                                    gt5VarM52485a.m50008n0(((Integer) arrayList.get(i22)).intValue());
                                    i29 |= 32768;
                                } else {
                                    arrayList = arrayList8;
                                }
                                gt5VarM52485a.m50006m0(i29);
                                i25 = 2;
                            } else {
                                arrayList = arrayList8;
                            }
                            if (C9676yh.m58224b(str3) && c8778ad2.m46193a()) {
                                i14 = i22;
                                boolean z13 = c8778ad2.f42703j;
                                arrayList2 = arrayList;
                                int iMin = Math.min(!z13 ? c8778ad2.f42701h.length : i24, 20);
                                g64.m49637h(j16 != j15);
                                str = str3;
                                long jMin = Math.min(j16, 10000000L);
                                int i30 = 0;
                                int i31 = 0;
                                int i32 = -1;
                                while (i30 < iMin) {
                                    int i33 = z13 ? i30 : c8778ad2.f42701h[i30];
                                    int i34 = iMin;
                                    long j17 = c8778ad2.f42699f[i33];
                                    if (j17 > jMin) {
                                        break;
                                    }
                                    if (j17 >= 0 && (i16 = c8778ad2.f42697d[i33]) > i31) {
                                        i31 = i16;
                                        i32 = i33;
                                    }
                                    i30++;
                                    iMin = i34;
                                }
                                if (i32 != -1) {
                                    j12 = c8778ad2.f42699f[i32];
                                }
                                if (j12 != j15) {
                                    j13 = j15;
                                    c9524ue = new C9524ue(j13, new C8998g9(j12));
                                } else {
                                    j13 = j15;
                                    c9524ue = null;
                                }
                                C8963fc.m49170b(i25, c9516u6, gt5VarM52485a);
                                C9524ue c9524ue8 = lv5Var.f52277l;
                                list2 = this.f54389i;
                                if (list2.isEmpty()) {
                                    c9524ue2 = null;
                                } else {
                                    c9524ue2 = new C9524ue(list2);
                                }
                                c9524ue3 = c9524ue6;
                                c9524ue4 = c9524ue7;
                                C8963fc.m49169a(i25, c9524ueM56899d, gt5VarM52485a, c9524ue8, c9524ue2, c9524ue3, c9524ue4, c9524ue);
                                gt5VarM52485a.m50020t0(strM49687a);
                                lv5VarM50013q = gt5VarM52485a.m50013q();
                                str2 = str;
                                if (!Objects.equals(str2, "audio/mpeg") || C8771a6.m46028a(str2)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                i15 = c9634xc.f59688l;
                                if (i15 != -1) {
                                    z11 = false;
                                    break;
                                }
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((C8778ad) it.next()).f42694a.f59677a == i15) {
                                            z11 = true;
                                            break;
                                        }
                                    } else {
                                        z11 = false;
                                        break;
                                    }
                                }
                                if (!z10 || z11) {
                                    c9298oc = c9298oc2;
                                    c9298oc.m53795d(lv5VarM50013q);
                                } else {
                                    interfaceC9293o7.mo47478b(lv5VarM50013q);
                                    c9298oc = c9298oc2;
                                }
                                i11 = -1;
                                if (i25 == 2 && size == -1) {
                                    size = arrayList9.size();
                                }
                                arrayList3 = arrayList9;
                                arrayList3.add(c9298oc);
                            } else {
                                i14 = i22;
                                str = str3;
                                arrayList2 = arrayList;
                            }
                            j12 = j15;
                            if (j12 != j15) {
                                j13 = j15;
                                c9524ue = new C9524ue(j13, new C8998g9(j12));
                            } else {
                                j13 = j15;
                                c9524ue = null;
                            }
                            C8963fc.m49170b(i25, c9516u6, gt5VarM52485a);
                            C9524ue c9524ue9 = lv5Var.f52277l;
                            list2 = this.f54389i;
                            if (list2.isEmpty()) {
                                c9524ue2 = null;
                            } else {
                                c9524ue2 = new C9524ue(list2);
                            }
                            c9524ue3 = c9524ue6;
                            c9524ue4 = c9524ue7;
                            C8963fc.m49169a(i25, c9524ueM56899d, gt5VarM52485a, c9524ue9, c9524ue2, c9524ue3, c9524ue4, c9524ue);
                            gt5VarM52485a.m50020t0(strM49687a);
                            lv5VarM50013q = gt5VarM52485a.m50013q();
                            str2 = str;
                            if (Objects.equals(str2, "audio/mpeg")) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            i15 = c9634xc.f59688l;
                            if (i15 != -1) {
                                z11 = false;
                                break;
                            }
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((C8778ad) it.next()).f42694a.f59677a == i15) {
                                        z11 = true;
                                        break;
                                    }
                                } else {
                                    z11 = false;
                                    break;
                                }
                            }
                            if (z10) {
                                c9298oc = c9298oc2;
                                c9298oc.m53795d(lv5VarM50013q);
                            } else {
                                c9298oc = c9298oc2;
                                c9298oc.m53795d(lv5VarM50013q);
                            }
                            i11 = -1;
                            if (i25 == 2) {
                                size = arrayList9.size();
                            }
                            arrayList3 = arrayList9;
                            arrayList3.add(c9298oc);
                        }
                        i22 = i14 + 1;
                        arrayList9 = arrayList3;
                        c9524ue6 = c9524ue3;
                        c9524ue7 = c9524ue4;
                        j15 = j13;
                        arrayDeque3 = arrayDeque2;
                        listM56896a = listM56896a;
                        i23 = i12;
                        list3 = list;
                        i20 = i13;
                        j14 = j11;
                        arrayList8 = arrayList2;
                    }
                    list = list3;
                    i12 = i23;
                    j11 = j14;
                    i13 = i20;
                    j13 = j15;
                    arrayList2 = arrayList8;
                    arrayList3 = arrayList9;
                    c9524ue3 = c9524ue6;
                    c9524ue4 = c9524ue7;
                    i11 = -1;
                    i14 = i22;
                    i22 = i14 + 1;
                    arrayList9 = arrayList3;
                    c9524ue6 = c9524ue3;
                    c9524ue7 = c9524ue4;
                    j15 = j13;
                    arrayDeque3 = arrayDeque2;
                    listM56896a = listM56896a;
                    i23 = i12;
                    list3 = list;
                    i20 = i13;
                    j14 = j11;
                    arrayList8 = arrayList2;
                }
                arrayDeque = arrayDeque3;
                C9298oc[] c9298ocArr = (C9298oc[]) arrayList9.toArray(new C9298oc[0]);
                this.f54378E = c9298ocArr;
                int length = c9298ocArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i35 = 0; i35 < c9298ocArr.length; i35++) {
                    jArr[i35] = new long[c9298ocArr[i35].f53780b.f42695b];
                    jArr2[i35] = c9298ocArr[i35].f53780b.f42699f[0];
                }
                int i36 = 0;
                long j18 = 0;
                while (i36 < c9298ocArr.length) {
                    long j19 = Long.MAX_VALUE;
                    int i37 = i11;
                    for (int i38 = 0; i38 < c9298ocArr.length; i38++) {
                        if (!zArr[i38]) {
                            long j20 = jArr2[i38];
                            if (j20 <= j19) {
                                i37 = i38;
                                j19 = j20;
                            }
                        }
                    }
                    int i39 = iArr[i37];
                    long[] jArr3 = jArr[i37];
                    jArr3[i39] = j18;
                    C8778ad c8778ad3 = c9298ocArr[i37].f53780b;
                    C9298oc[] c9298ocArr2 = c9298ocArr;
                    boolean[] zArr2 = zArr;
                    j18 += (long) c8778ad3.f42697d[i39];
                    int i40 = i39 + 1;
                    iArr[i37] = i40;
                    if (i40 < jArr3.length) {
                        jArr2[i37] = c8778ad3.f42699f[i40];
                    } else {
                        zArr2[i37] = true;
                        i36++;
                    }
                    c9298ocArr = c9298ocArr2;
                    zArr = zArr2;
                    i11 = -1;
                }
                this.f54379F = jArr;
                this.f54377D.mo46051w();
                this.f54377D.mo46053z(new C9261nc(j14, this.f54378E, size));
                arrayDeque.clear();
                if (this.f54404x) {
                    if (true != this.f54390j.isEmpty()) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    this.f54393m = i10;
                }
            } else if (!arrayDeque3.isEmpty()) {
                ((nm3) arrayDeque3.peek()).m53518c(nm3Var);
            }
        }
        int i41 = this.f54393m;
        if (i41 == 4 || i41 == 2) {
            return;
        }
        m54215h();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ List mo46842p() {
        return this.f54392l;
    }

    @Deprecated
    public C9335pc() {
        this(InterfaceC9709zd.f61001a, 16);
    }
}
