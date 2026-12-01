package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dc */
/* JADX INFO: loaded from: classes4.dex */
public final class C8889dc implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: N */
    public static final byte[] f45840N;

    /* JADX INFO: renamed from: O */
    public static final lv5 f45841O;

    /* JADX INFO: renamed from: A */
    public C8851cc f45842A;

    /* JADX INFO: renamed from: B */
    public int f45843B;

    /* JADX INFO: renamed from: C */
    public int f45844C;

    /* JADX INFO: renamed from: D */
    public int f45845D;

    /* JADX INFO: renamed from: E */
    public boolean f45846E;

    /* JADX INFO: renamed from: F */
    public boolean f45847F;

    /* JADX INFO: renamed from: J */
    public boolean f45851J;

    /* JADX INFO: renamed from: K */
    public boolean f45852K;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9709zd f45855a;

    /* JADX INFO: renamed from: b */
    public final int f45856b;

    /* JADX INFO: renamed from: c */
    public final List f45857c;

    /* JADX INFO: renamed from: h */
    public final byte[] f45862h;

    /* JADX INFO: renamed from: i */
    public final rq2 f45863i;

    /* JADX INFO: renamed from: q */
    public int f45871q;

    /* JADX INFO: renamed from: r */
    public int f45872r;

    /* JADX INFO: renamed from: s */
    public long f45873s;

    /* JADX INFO: renamed from: t */
    public int f45874t;

    /* JADX INFO: renamed from: u */
    public rq2 f45875u;

    /* JADX INFO: renamed from: v */
    public long f45876v;

    /* JADX INFO: renamed from: w */
    public int f45877w;

    /* JADX INFO: renamed from: j */
    public final C9073i9 f45864j = new C9073i9();

    /* JADX INFO: renamed from: k */
    public final rq2 f45865k = new rq2(16);

    /* JADX INFO: renamed from: e */
    public final rq2 f45859e = new rq2(g54.f48158a);

    /* JADX INFO: renamed from: f */
    public final rq2 f45860f = new rq2(6);

    /* JADX INFO: renamed from: g */
    public final rq2 f45861g = new rq2();

    /* JADX INFO: renamed from: l */
    public final ArrayDeque f45866l = new ArrayDeque();

    /* JADX INFO: renamed from: m */
    public final ArrayDeque f45867m = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public final SparseArray f45858d = new SparseArray();

    /* JADX INFO: renamed from: p */
    public m94 f45870p = m94.m52735r();

    /* JADX INFO: renamed from: y */
    public long f45879y = -9223372036854775807L;

    /* JADX INFO: renamed from: x */
    public long f45878x = -9223372036854775807L;

    /* JADX INFO: renamed from: z */
    public long f45880z = -9223372036854775807L;

    /* JADX INFO: renamed from: G */
    public InterfaceC8919e6 f45848G = InterfaceC8919e6.f46772l1;

    /* JADX INFO: renamed from: H */
    public InterfaceC9293o7[] f45849H = new InterfaceC9293o7[0];

    /* JADX INFO: renamed from: I */
    public InterfaceC9293o7[] f45850I = new InterfaceC9293o7[0];

    /* JADX INFO: renamed from: n */
    public final dh4 f45868n = new dh4(new cg4() { // from class: com.google.android.gms.internal.ads.zb
        @Override // com.google.android.gms.internal.ads.cg4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo47778a(long j10, rq2 rq2Var) {
            this.f60975a.m48158b(j10, rq2Var);
        }
    });

    /* JADX INFO: renamed from: o */
    public final C9366q5 f45869o = new C9366q5();

    /* JADX INFO: renamed from: L */
    public long f45853L = -1;

    /* JADX INFO: renamed from: M */
    public long f45854M = -1;

    static {
        int i10 = C9670yb.f60174a;
        f45840N = new byte[]{CommandCode.COMMAND_TEST_LOED, 57, 79, CommandCode.COMMAND_GET_CONTACTS, 90, -101, 79, 20, CommandCode.COMMAND_TEST_LOED, 68, 108, CommandCode.COMMAND_GET_NOTIFY_TYPE, 124, 100, CommandCode.COMMAND_CON_INTERPRETATION, -12};
        gt5 gt5Var = new gt5();
        gt5Var.m50022u0("application/x-emsg");
        f45841O = gt5Var.m50013q();
    }

    public C8889dc(InterfaceC9709zd interfaceC9709zd, int i10, k63 k63Var, C9634xc c9634xc, List list, InterfaceC9293o7 interfaceC9293o7) {
        this.f45855a = interfaceC9709zd;
        this.f45856b = i10;
        this.f45857c = Collections.unmodifiableList(list);
        byte[] bArr = new byte[16];
        this.f45862h = bArr;
        this.f45863i = new rq2(bArr);
    }

    /* JADX INFO: renamed from: g */
    private final void m48152g() {
        this.f45871q = 0;
        this.f45874t = 0;
    }

    /* JADX INFO: renamed from: i */
    public static int m48153i(int i10) throws C8896dj {
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 27);
        sb2.append("Unexpected negative value: ");
        sb2.append(i10);
        throw C8896dj.m48237b(sb2.toString(), null);
    }

    /* JADX INFO: renamed from: j */
    public static void m48154j(rq2 rq2Var, int i10, C9708zc c9708zc) throws C8896dj {
        rq2Var.m55238G(i10 + 8);
        int iM55258b = rq2Var.m55258b();
        byte[] bArr = C9558vb.f58394a;
        if ((iM55258b & 1) != 0) {
            throw C8896dj.m48238c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iM55258b & 2) != 0;
        int iM55264h = rq2Var.m55264h();
        if (iM55264h == 0) {
            Arrays.fill(c9708zc.f60992l, 0, c9708zc.f60985e, false);
            return;
        }
        int i11 = c9708zc.f60985e;
        if (iM55264h != i11) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM55264h).length() + 58 + String.valueOf(i11).length());
            sb2.append("Senc sample count ");
            sb2.append(iM55264h);
            sb2.append(" is different from fragment sample count");
            sb2.append(i11);
            throw C8896dj.m48237b(sb2.toString(), null);
        }
        Arrays.fill(c9708zc.f60992l, 0, iM55264h, z10);
        c9708zc.m58613a(rq2Var.m55234C());
        rq2 rq2Var2 = c9708zc.f60994n;
        rq2Var.m55243L(rq2Var2.m55239H(), 0, rq2Var2.m55235D());
        rq2Var2.m55238G(0);
        c9708zc.f60995o = false;
    }

    /* JADX INFO: renamed from: k */
    public static Pair m48155k(rq2 rq2Var, long j10) throws C8896dj {
        long jM55266j;
        long jM55266j2;
        rq2 rq2Var2 = rq2Var;
        rq2Var2.m55238G(8);
        int iM55258b = rq2Var2.m55258b();
        byte[] bArr = C9558vb.f58394a;
        rq2Var2.m55241J(4);
        int i10 = (iM55258b >> 24) & 255;
        long jM55256Y = rq2Var2.m55256Y();
        if (i10 == 0) {
            jM55266j = rq2Var2.m55256Y();
            jM55266j2 = rq2Var2.m55256Y();
        } else {
            jM55266j = rq2Var2.m55266j();
            jM55266j2 = rq2Var2.m55266j();
        }
        long j11 = j10 + jM55266j2;
        long jM52702W = m93.m52702W(jM55266j, 1000000L, jM55256Y, RoundingMode.DOWN);
        rq2Var2.m55241J(2);
        int iM55250S = rq2Var2.m55250S();
        int[] iArr = new int[iM55250S];
        long[] jArr = new long[iM55250S];
        long[] jArr2 = new long[iM55250S];
        long[] jArr3 = new long[iM55250S];
        long j12 = j11;
        long j13 = jM52702W;
        int i11 = 0;
        while (i11 < iM55250S) {
            int iM55258b2 = rq2Var2.m55258b();
            if ((Integer.MIN_VALUE & iM55258b2) != 0) {
                throw C8896dj.m48237b("Unhandled indirect reference", null);
            }
            long jM55256Y2 = rq2Var2.m55256Y();
            iArr[i11] = iM55258b2 & Integer.MAX_VALUE;
            jArr[i11] = j12;
            jArr3[i11] = j13;
            jM55266j += jM55256Y2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jM52702W2 = m93.m52702W(jM55266j, 1000000L, jM55256Y, RoundingMode.DOWN);
            jArr4[i11] = jM52702W2 - jArr5[i11];
            rq2Var2.m55241J(4);
            j12 += (long) iArr[i11];
            i11++;
            rq2Var2 = rq2Var;
            iM55250S = iM55250S;
            j13 = jM52702W2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jM52702W), new C9328p5(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: l */
    public static zzq m48156l(List list) {
        int i10;
        UUID[] uuidArr;
        C9410rc c9410rc;
        int size = list.size();
        int i11 = 0;
        ArrayList arrayList = null;
        while (i11 < size) {
            on3 on3Var = (on3) list.get(i11);
            if (on3Var.f54583a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM55239H = on3Var.f53983b.m55239H();
                rq2 rq2Var = new rq2(bArrM55239H);
                if (rq2Var.m55235D() < 32) {
                    i10 = i11;
                    c9410rc = null;
                } else {
                    rq2Var.m55238G(0);
                    int iM55234C = rq2Var.m55234C();
                    int iM55258b = rq2Var.m55258b();
                    if (iM55258b != iM55234C) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM55258b).length() + 52 + String.valueOf(iM55234C).length());
                        sb2.append("Advertised atom size (");
                        sb2.append(iM55258b);
                        sb2.append(") does not match buffer size: ");
                        sb2.append(iM55234C);
                        t82.m56035c("PsshAtomUtil", sb2.toString());
                    } else {
                        int iM55258b2 = rq2Var.m55258b();
                        if (iM55258b2 != 1886614376) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iM55258b2).length() + 23);
                            sb3.append("Atom type is not pssh: ");
                            sb3.append(iM55258b2);
                            t82.m56035c("PsshAtomUtil", sb3.toString());
                        } else {
                            int iM55258b3 = rq2Var.m55258b();
                            byte[] bArr = C9558vb.f58394a;
                            int i12 = (iM55258b3 >> 24) & 255;
                            if (i12 > 1) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(i12).length() + 26);
                                sb4.append("Unsupported pssh version: ");
                                sb4.append(i12);
                                t82.m56035c("PsshAtomUtil", sb4.toString());
                            } else {
                                UUID uuid = new UUID(rq2Var.m55260d(), rq2Var.m55260d());
                                if (i12 == 1) {
                                    int iM55264h = rq2Var.m55264h();
                                    uuidArr = new UUID[iM55264h];
                                    int i13 = 0;
                                    while (i13 < iM55264h) {
                                        UUID[] uuidArr2 = uuidArr;
                                        int i14 = i13;
                                        uuidArr2[i14] = new UUID(rq2Var.m55260d(), rq2Var.m55260d());
                                        i13 = i14 + 1;
                                        i11 = i11;
                                        uuidArr = uuidArr2;
                                    }
                                } else {
                                    uuidArr = null;
                                }
                                i10 = i11;
                                int iM55264h2 = rq2Var.m55264h();
                                int iM55234C2 = rq2Var.m55234C();
                                if (iM55264h2 != iM55234C2) {
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(iM55264h2).length() + 49 + String.valueOf(iM55234C2).length());
                                    sb5.append("Atom data size (");
                                    sb5.append(iM55264h2);
                                    sb5.append(") does not match the bytes left: ");
                                    sb5.append(iM55234C2);
                                    t82.m56035c("PsshAtomUtil", sb5.toString());
                                    c9410rc = null;
                                } else {
                                    byte[] bArr2 = new byte[iM55264h2];
                                    rq2Var.m55243L(bArr2, 0, iM55264h2);
                                    c9410rc = new C9410rc(uuid, i12, bArr2, uuidArr);
                                }
                            }
                        }
                    }
                    i10 = i11;
                    c9410rc = null;
                }
                UUID uuid2 = c9410rc == null ? null : c9410rc.f55539a;
                if (uuid2 == null) {
                    t82.m56035c("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new zzp(uuid2, null, "video/mp4", bArrM55239H));
                }
                i11 = i10 + 1;
            } else {
                i10 = i11;
            }
            i11 = i10 + 1;
        }
        if (arrayList == null) {
            return null;
        }
        return new zzq(arrayList);
    }

    /* JADX INFO: renamed from: n */
    public static final C9596wb m48157n(SparseArray sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return (C9596wb) sparseArray.valueAt(0);
        }
        C9596wb c9596wb = (C9596wb) sparseArray.get(i10);
        c9596wb.getClass();
        return c9596wb;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        SparseArray sparseArray = this.f45858d;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C8851cc) sparseArray.valueAt(i10)).m47717c();
        }
        this.f45867m.clear();
        this.f45877w = 0;
        this.f45868n.m48223d();
        this.f45878x = j11;
        this.f45866l.clear();
        this.f45854M = -1L;
        m48152g();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m48158b(long j10, rq2 rq2Var) {
        C9291o5.m53731a(j10, rq2Var, this.f45850I);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        InterfaceC9071i7 interfaceC9071i7M56920a = C9559vc.m56920a(interfaceC8845c6);
        this.f45870p = interfaceC9071i7M56920a != null ? m94.m52736s(interfaceC9071i7M56920a) : m94.m52735r();
        return interfaceC9071i7M56920a == null;
    }

    /* JADX WARN: Code duplicated, block: B:397:0x091b  */
    /* JADX WARN: Code duplicated, block: B:399:0x0924 A[LOOP:1: B:398:0x0922->B:399:0x0924, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:402:0x0937  */
    /* JADX WARN: Code duplicated, block: B:403:0x0944  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:499:0x0a64 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:503:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
        boolean z10;
        C8851cc c8851cc;
        char c10;
        int iMo49522d;
        int iM49611c;
        int iM47723i;
        int i10;
        int i11;
        SparseArray sparseArray;
        long j10;
        long jM55256Y;
        long j11;
        long jM52702W;
        long jM55256Y2;
        String str;
        String str2;
        long j12;
        int i12;
        int i13;
        long j13;
        long j14;
        SparseArray sparseArray2;
        int size;
        int i14;
        while (true) {
            int i15 = this.f45871q;
            char c11 = 2;
            int i16 = 8;
            z10 = false;
            if (i15 == 0) {
                if (this.f45874t == 0) {
                    rq2 rq2Var = this.f45865k;
                    if (!interfaceC8845c6.mo47652Z0(rq2Var.m55239H(), 0, 8, true)) {
                        long j15 = this.f45853L;
                        if (j15 == -1) {
                            this.f45868n.m48224e();
                            return -1;
                        }
                        c8810b7.f44327a = j15;
                        this.f45853L = -1L;
                        this.f45848G.mo46053z(this.f45869o.m54591b());
                        this.f45852K = true;
                        return 1;
                    }
                    this.f45874t = 8;
                    rq2Var.m55238G(0);
                    this.f45873s = rq2Var.m55256Y();
                    this.f45872r = rq2Var.m55258b();
                }
                long j16 = this.f45873s;
                if (j16 == 1) {
                    rq2 rq2Var2 = this.f45865k;
                    interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 8, 8);
                    this.f45874t += 8;
                    this.f45873s = rq2Var2.m55266j();
                } else if (j16 == 0) {
                    long jMo47645P0 = interfaceC8845c6.mo47645P0();
                    if (jMo47645P0 == -1) {
                        ArrayDeque arrayDeque = this.f45866l;
                        jMo47645P0 = !arrayDeque.isEmpty() ? ((nm3) arrayDeque.peek()).f53419b : -1L;
                    }
                    if (jMo47645P0 != -1) {
                        this.f45873s = (jMo47645P0 - interfaceC8845c6.mo47644O0()) + ((long) this.f45874t);
                    }
                }
                long j17 = this.f45873s;
                int i17 = this.f45874t;
                long j18 = i17;
                if (j17 < j18) {
                    if (this.f45872r != 1718773093 || i17 != 8) {
                        throw C8896dj.m48238c("Atom size less than header length (unsupported).");
                    }
                    this.f45873s = j18;
                    j17 = j18;
                }
                if (this.f45853L != -1) {
                    if (this.f45872r == 1936286840) {
                        rq2 rq2Var3 = this.f45863i;
                        rq2Var3.m55279z((int) j17);
                        System.arraycopy(this.f45865k.m55239H(), 0, rq2Var3.m55239H(), 0, 8);
                        interfaceC8845c6.mo47650X0(rq2Var3.m55239H(), 8, (int) (this.f45873s - ((long) this.f45874t)));
                        this.f45869o.m54590a((C9328p5) m48155k(new on3(1936286840, rq2Var3).f53983b, interfaceC8845c6.mo47643M0()).second);
                    } else {
                        interfaceC8845c6.mo47648V0((int) (j17 - j18), true);
                    }
                    m48152g();
                } else {
                    long jMo47644O0 = interfaceC8845c6.mo47644O0() - j18;
                    int i18 = this.f45872r;
                    if (!(i18 == 1836019558 || i18 == 1835295092) || this.f45851J) {
                        if (this.f45872r == 1836019558) {
                            sparseArray2 = this.f45858d;
                            size = sparseArray2.size();
                            for (i14 = 0; i14 < size; i14++) {
                                C9708zc c9708zc = ((C8851cc) sparseArray2.valueAt(i14)).f45236b;
                                c9708zc.f60983c = jMo47644O0;
                                c9708zc.f60982b = jMo47644O0;
                            }
                        }
                        i13 = this.f45872r;
                        if (i13 == 1835295092) {
                            this.f45842A = null;
                            this.f45876v = jMo47644O0 + this.f45873s;
                            this.f45871q = 2;
                        } else if (i13 != 1836019574) {
                            long jMo47644O1 = interfaceC8845c6.mo47644O0();
                            j13 = this.f45873s;
                            long j19 = jMo47644O1 + j13;
                            if (j13 != this.f45874t) {
                                rq2 rq2Var4 = this.f45863i;
                                rq2Var4.m55279z(8);
                                interfaceC8845c6.mo47651Y0(rq2Var4.m55239H(), 0, 8);
                                C9558vb.m56900e(rq2Var4);
                                interfaceC8845c6.mo47654c(rq2Var4.m55237F());
                                interfaceC8845c6.mo47642K0();
                            }
                            j14 = j19 - 8;
                            this.f45866l.push(new nm3(this.f45872r, j14));
                            if (this.f45873s == this.f45874t) {
                                m48159h(j14);
                            } else {
                                m48152g();
                            }
                        } else {
                            long jMo47644O2 = interfaceC8845c6.mo47644O0();
                            j13 = this.f45873s;
                            long j110 = jMo47644O2 + j13;
                            if (j13 != this.f45874t) {
                                rq2 rq2Var5 = this.f45863i;
                                rq2Var5.m55279z(8);
                                interfaceC8845c6.mo47651Y0(rq2Var5.m55239H(), 0, 8);
                                C9558vb.m56900e(rq2Var5);
                                interfaceC8845c6.mo47654c(rq2Var5.m55237F());
                                interfaceC8845c6.mo47642K0();
                            }
                            j14 = j110 - 8;
                            this.f45866l.push(new nm3(this.f45872r, j14));
                            if (this.f45873s == this.f45874t) {
                                m48159h(j14);
                            } else {
                                m48152g();
                            }
                        }
                    } else if (interfaceC8845c6.mo47645P0() == -1 || this.f45854M != -1 || (this.f45856b & 512) == 0) {
                        this.f45848G.mo46053z(new C8884d7(this.f45879y, jMo47644O0));
                        this.f45851J = true;
                        if (this.f45872r == 1836019558) {
                            sparseArray2 = this.f45858d;
                            size = sparseArray2.size();
                            while (i14 < size) {
                                C9708zc c9708zc2 = ((C8851cc) sparseArray2.valueAt(i14)).f45236b;
                                c9708zc2.f60983c = jMo47644O0;
                                c9708zc2.f60982b = jMo47644O0;
                            }
                        }
                        i13 = this.f45872r;
                        if (i13 == 1835295092) {
                            this.f45842A = null;
                            this.f45876v = jMo47644O0 + this.f45873s;
                            this.f45871q = 2;
                        } else if (i13 != 1836019574 || i13 == 1953653099 || i13 == 1835297121 || i13 == 1835626086 || i13 == 1937007212 || i13 == 1836019558 || i13 == 1953653094 || i13 == 1836475768 || i13 == 1701082227 || i13 == 1835365473) {
                            long jMo47644O3 = interfaceC8845c6.mo47644O0();
                            j13 = this.f45873s;
                            long j111 = jMo47644O3 + j13;
                            if (j13 != this.f45874t && i13 == 1835365473) {
                                rq2 rq2Var6 = this.f45863i;
                                rq2Var6.m55279z(8);
                                interfaceC8845c6.mo47651Y0(rq2Var6.m55239H(), 0, 8);
                                C9558vb.m56900e(rq2Var6);
                                interfaceC8845c6.mo47654c(rq2Var6.m55237F());
                                interfaceC8845c6.mo47642K0();
                            }
                            j14 = j111 - 8;
                            this.f45866l.push(new nm3(this.f45872r, j14));
                            if (this.f45873s == this.f45874t) {
                                m48159h(j14);
                            } else {
                                m48152g();
                            }
                        } else if (i13 == 1751411826 || i13 == 1835296868 || i13 == 1836476516 || i13 == 1936286840 || i13 == 1937011556 || i13 == 1937011827 || i13 == 1668576371 || i13 == 1937011555 || i13 == 1937011578 || i13 == 1937013298 || i13 == 1937007471 || i13 == 1668232756 || i13 == 1937011571 || i13 == 1952867444 || i13 == 1952868452 || i13 == 1953196132 || i13 == 1953654136 || i13 == 1953658222 || i13 == 1886614376 || i13 == 1935763834 || i13 == 1935763823 || i13 == 1936027235 || i13 == 1970628964 || i13 == 1935828848 || i13 == 1936158820 || i13 == 1701606260 || i13 == 1835362404 || i13 == 1701671783 || i13 == 1969517665 || i13 == 1801812339 || i13 == 1768715124) {
                            if (this.f45874t != 8) {
                                throw C8896dj.m48238c("Leaf atom defines extended atom size (unsupported).");
                            }
                            if (this.f45873s > 2147483647L) {
                                throw C8896dj.m48238c("Leaf atom with length > 2147483647 (unsupported).");
                            }
                            rq2 rq2Var7 = new rq2((int) this.f45873s);
                            System.arraycopy(this.f45865k.m55239H(), 0, rq2Var7.m55239H(), 0, 8);
                            this.f45875u = rq2Var7;
                            this.f45871q = 1;
                        } else {
                            if (this.f45873s > 2147483647L) {
                                throw C8896dj.m48238c("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            this.f45875u = null;
                            this.f45871q = 1;
                        }
                    } else {
                        this.f45854M = jMo47644O0;
                        c8810b7.f44327a = interfaceC8845c6.mo47645P0() - 16;
                        this.f45871q = 5;
                    }
                }
                if (this.f45871q == 5) {
                    return 1;
                }
            } else if (i15 != 1) {
                long j20 = Long.MAX_VALUE;
                if (i15 == 2) {
                    SparseArray sparseArray3 = this.f45858d;
                    int size2 = sparseArray3.size();
                    C8851cc c8851cc2 = null;
                    for (int i19 = 0; i19 < size2; i19++) {
                        C9708zc c9708zc3 = ((C8851cc) sparseArray3.valueAt(i19)).f45236b;
                        if (c9708zc3.f60995o) {
                            long j21 = c9708zc3.f60983c;
                            if (j21 < j20) {
                                c8851cc2 = (C8851cc) sparseArray3.valueAt(i19);
                                j20 = j21;
                            }
                        }
                    }
                    if (c8851cc2 == null) {
                        this.f45871q = 3;
                    } else {
                        int iMo47644O0 = (int) (j20 - interfaceC8845c6.mo47644O0());
                        if (iMo47644O0 < 0) {
                            throw C8896dj.m48237b("Offset to encryption data was negative.", null);
                        }
                        interfaceC8845c6.mo47654c(iMo47644O0);
                        C9708zc c9708zc4 = c8851cc2.f45236b;
                        rq2 rq2Var8 = c9708zc4.f60994n;
                        interfaceC8845c6.mo47650X0(rq2Var8.m55239H(), 0, rq2Var8.m55235D());
                        rq2Var8.m55238G(0);
                        c9708zc4.f60995o = false;
                    }
                } else if (i15 == 5) {
                    rq2 rq2Var9 = this.f45863i;
                    rq2Var9.m55279z(16);
                    if (interfaceC8845c6.mo47652Z0(rq2Var9.m55239H(), 0, 16, true)) {
                        rq2Var9.m55238G(0);
                        int iM55258b = rq2Var9.m55258b();
                        int iM55258b2 = rq2Var9.m55258b();
                        if (iM55258b == 16 && iM55258b2 == 1835430511) {
                            rq2Var9.m55241J(4);
                            long jM55256Y3 = rq2Var9.m55256Y();
                            long jMo47645P1 = interfaceC8845c6.mo47645P0() - jM55256Y3;
                            if (jM55256Y3 <= 0 || jM55256Y3 > 2147483647L || jMo47645P1 < 0 || jMo47645P1 < this.f45854M) {
                                m48160m(new C8884d7(this.f45879y, this.f45854M), c8810b7);
                            } else {
                                c8810b7.f44327a = jMo47645P1;
                                this.f45871q = 6;
                            }
                        } else {
                            m48160m(new C8884d7(this.f45879y, this.f45854M), c8810b7);
                        }
                    } else {
                        m48160m(new C8884d7(this.f45879y, this.f45854M), c8810b7);
                    }
                    int i20 = this.f45871q;
                    if (i20 == 6 || i20 == 0) {
                        return 1;
                    }
                } else if (i15 != 6) {
                    c8851cc = this.f45842A;
                    if (c8851cc != null) {
                        c10 = 2;
                        break;
                    }
                    SparseArray sparseArray4 = this.f45858d;
                    int size3 = sparseArray4.size();
                    C8851cc c8851cc3 = null;
                    int i21 = 0;
                    while (i21 < size3) {
                        char c12 = c11;
                        C8851cc c8851cc4 = (C8851cc) sparseArray4.valueAt(i21);
                        if ((c8851cc4.m47729o() || c8851cc4.f45240f != c8851cc4.f45238d.f42695b) && (!c8851cc4.m47729o() || c8851cc4.f45242h != c8851cc4.f45236b.f60984d)) {
                            long jM47719e = c8851cc4.m47719e();
                            if (jM47719e < j20) {
                                c8851cc3 = c8851cc4;
                                j20 = jM47719e;
                            }
                        }
                        i21++;
                        c11 = c12;
                    }
                    c10 = c11;
                    if (c8851cc3 != null) {
                        int iM47719e = (int) (c8851cc3.m47719e() - interfaceC8845c6.mo47644O0());
                        if (iM47719e < 0) {
                            t82.m56035c("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iM47719e = 0;
                        }
                        interfaceC8845c6.mo47654c(iM47719e);
                        this.f45842A = c8851cc3;
                        c8851cc = c8851cc3;
                        break;
                    }
                    int iMo47644O1 = (int) (this.f45876v - interfaceC8845c6.mo47644O0());
                    if (iMo47644O1 < 0) {
                        throw C8896dj.m48237b("Offset to end of mdat was negative.", null);
                    }
                    interfaceC8845c6.mo47654c(iMo47644O1);
                    m48152g();
                } else {
                    int i22 = 2;
                    long jMo47645P2 = interfaceC8845c6.mo47645P0() - interfaceC8845c6.mo47644O0();
                    rq2 rq2Var10 = this.f45863i;
                    rq2Var10.m55279z(8);
                    if (interfaceC8845c6.mo47649W0(rq2Var10.m55239H(), 0, 8, true)) {
                        rq2Var10.m55238G(0);
                        int iM55258b3 = rq2Var10.m55258b();
                        if (rq2Var10.m55258b() != 1835430497) {
                            m48160m(new C8884d7(this.f45879y, this.f45854M), c8810b7);
                        } else {
                            int i23 = (int) jMo47645P2;
                            rq2 rq2Var11 = new rq2(i23);
                            interfaceC8845c6.mo47650X0(rq2Var11.m55239H(), 0, i23);
                            rq2Var11.m55238G(iM55258b3 == 1 ? 16 : 8);
                            SparseArray sparseArray5 = new SparseArray();
                            SparseArray sparseArray6 = new SparseArray();
                            while (rq2Var11.m55234C() >= i16) {
                                int iM55237F = rq2Var11.m55237F();
                                long jM55256Y4 = rq2Var11.m55256Y();
                                int iM55258b4 = rq2Var11.m55258b();
                                if (jM55256Y4 == 1) {
                                    if (rq2Var11.m55234C() < i16) {
                                        break;
                                    }
                                    jM55256Y4 = rq2Var11.m55260d();
                                } else if (jM55256Y4 == 0) {
                                    jM55256Y4 = ((long) rq2Var11.m55235D()) - ((long) iM55237F);
                                }
                                int i24 = jM55256Y4 == 1 ? 16 : i16;
                                if (jM55256Y4 < i24) {
                                    break;
                                }
                                long j22 = iM55237F;
                                int i25 = i24;
                                if (jM55256Y4 > ((long) rq2Var11.m55235D()) - j22) {
                                    break;
                                }
                                if (iM55258b4 != 1952871009) {
                                    sparseArray = sparseArray6;
                                    j10 = jM55256Y4;
                                } else if (jM55256Y4 < i25 + 16) {
                                    rq2Var11.m55238G((int) (j22 + jM55256Y4));
                                } else {
                                    int iM55258b5 = rq2Var11.m55258b();
                                    byte[] bArr = C9558vb.f58394a;
                                    int i26 = iM55258b5 >> 24;
                                    int iM55258b6 = rq2Var11.m55258b();
                                    C8851cc c8851cc5 = (C8851cc) this.f45858d.get(iM55258b6);
                                    if (c8851cc5 == null) {
                                        rq2Var11.m55238G((int) (j22 + jM55256Y4));
                                    } else {
                                        int i27 = i26 & 255;
                                        long j23 = c8851cc5.f45238d.f42694a.f59679c;
                                        int iM55258b7 = rq2Var11.m55258b();
                                        int i28 = iM55258b7 >> 4;
                                        int i29 = iM55258b7 >> 2;
                                        int i30 = iM55258b7 & 3;
                                        SparseArray sparseArray7 = sparseArray6;
                                        long jM55256Y5 = rq2Var11.m55256Y();
                                        int i31 = (i28 & 3) + 1;
                                        j10 = jM55256Y4;
                                        int i32 = (i29 & 3) + 1;
                                        int i33 = i30 + 1;
                                        if (((i27 == 1 ? 16L : 8L) + ((long) i31) + ((long) i32) + ((long) i33)) * jM55256Y5 > rq2Var11.m55234C()) {
                                            rq2Var11.m55238G((int) (j22 + j10));
                                            sparseArray6 = sparseArray7;
                                        } else {
                                            int i34 = (int) jM55256Y5;
                                            long[] jArr = new long[i34];
                                            long[] jArr2 = new long[i34];
                                            int i35 = 0;
                                            while (i35 < i34) {
                                                int i36 = i34;
                                                if (i27 == 1) {
                                                    jM55256Y = rq2Var11.m55266j();
                                                    i27 = 1;
                                                } else {
                                                    jM55256Y = rq2Var11.m55256Y();
                                                }
                                                long jM55266j = i27 == 1 ? rq2Var11.m55266j() : rq2Var11.m55256Y();
                                                rq2Var11.m55241J(i31 + i32 + i33);
                                                jArr[i35] = m93.m52702W(jM55256Y, 1000000L, j23, RoundingMode.DOWN);
                                                jArr2[i35] = jM55266j;
                                                i35++;
                                                i34 = i36;
                                                i27 = i27;
                                            }
                                            sparseArray5.put(iM55258b6, jArr);
                                            sparseArray = sparseArray7;
                                            sparseArray.put(iM55258b6, jArr2);
                                        }
                                        i16 = 8;
                                    }
                                }
                                rq2Var11.m55238G((int) (j22 + j10));
                                sparseArray6 = sparseArray;
                                i16 = 8;
                            }
                            SparseArray sparseArray8 = sparseArray6;
                            if (sparseArray5.size() == 0) {
                                m48160m(new C8884d7(this.f45879y, this.f45854M), c8810b7);
                            } else {
                                int iKeyAt = -1;
                                int i37 = -1;
                                int i38 = 0;
                                while (i38 < sparseArray5.size()) {
                                    int iKeyAt2 = sparseArray5.keyAt(i38);
                                    C8851cc c8851cc6 = (C8851cc) this.f45858d.get(iKeyAt2);
                                    if (c8851cc6 != null) {
                                        int i39 = c8851cc6.f45238d.f42694a.f59678b;
                                        if (iKeyAt != -1) {
                                            i11 = iKeyAt;
                                        } else if (i39 == i22) {
                                            iKeyAt = iKeyAt2;
                                        } else {
                                            i11 = -1;
                                        }
                                        if (i37 == -1) {
                                            i37 = i39 == 1 ? iKeyAt2 : -1;
                                        }
                                        iKeyAt = i11;
                                    }
                                    i38++;
                                    i22 = 2;
                                }
                                if (iKeyAt != -1) {
                                    i10 = iKeyAt;
                                } else if (i37 != -1) {
                                    i10 = i37;
                                } else {
                                    iKeyAt = sparseArray5.keyAt(0);
                                    i10 = iKeyAt;
                                }
                                m48160m(new C8815bc(sparseArray5, sparseArray8, this.f45879y, this.f45854M, i10, null), c8810b7);
                            }
                        }
                    } else {
                        m48160m(new C8884d7(this.f45879y, this.f45854M), c8810b7);
                    }
                    if (this.f45871q == 0) {
                        return 1;
                    }
                }
            } else {
                long j24 = this.f45873s - ((long) this.f45874t);
                rq2 rq2Var12 = this.f45875u;
                int i40 = (int) j24;
                if (rq2Var12 != null) {
                    interfaceC8845c6.mo47650X0(rq2Var12.m55239H(), 8, i40);
                    on3 on3Var = new on3(this.f45872r, rq2Var12);
                    ArrayDeque arrayDeque2 = this.f45866l;
                    if (arrayDeque2.isEmpty()) {
                        int i41 = on3Var.f54583a;
                        if (i41 == 1936286840) {
                            Pair pairM48155k = m48155k(on3Var.f53983b, interfaceC8845c6.mo47644O0());
                            C9366q5 c9366q5 = this.f45869o;
                            c9366q5.m54590a((C9328p5) pairM48155k.second);
                            this.f45880z = ((Long) pairM48155k.first).longValue();
                            if (this.f45852K) {
                                i12 = 1;
                            } else {
                                i12 = 1;
                                this.f45848G.mo46053z(c9366q5.m54592c() == 1 ? (InterfaceC8920e7) pairM48155k.second : c9366q5.m54591b());
                                this.f45851J = true;
                            }
                            if ((this.f45856b & 256) != 0 && !this.f45852K && c9366q5.m54592c() > i12) {
                                this.f45853L = interfaceC8845c6.mo47644O0();
                            }
                        } else if (i41 == 1701671783) {
                            rq2 rq2Var13 = on3Var.f53983b;
                            if (this.f45849H.length != 0) {
                                rq2Var13.m55238G(8);
                                int iM55258b8 = rq2Var13.m55258b();
                                byte[] bArr2 = C9558vb.f58394a;
                                int i42 = (iM55258b8 >> 24) & 255;
                                if (i42 == 0) {
                                    String strM55269m = rq2Var13.m55269m((char) 0);
                                    strM55269m.getClass();
                                    String strM55269m2 = rq2Var13.m55269m((char) 0);
                                    strM55269m2.getClass();
                                    long jM55256Y6 = rq2Var13.m55256Y();
                                    long jM55256Y7 = rq2Var13.m55256Y();
                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                    long jM52702W2 = m93.m52702W(jM55256Y7, 1000000L, jM55256Y6, roundingMode);
                                    long j25 = this.f45880z;
                                    long j26 = j25 != -9223372036854775807L ? j25 + jM52702W2 : -9223372036854775807L;
                                    long jM52702W3 = m93.m52702W(rq2Var13.m55256Y(), 1000L, jM55256Y6, roundingMode);
                                    long j27 = j26;
                                    j11 = jM52702W2;
                                    jM52702W = j27;
                                    jM55256Y2 = rq2Var13.m55256Y();
                                    str = strM55269m;
                                    str2 = strM55269m2;
                                    j12 = jM52702W3;
                                } else if (i42 != 1) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(i42).length() + 35);
                                    sb2.append("Skipping unsupported emsg version: ");
                                    sb2.append(i42);
                                    t82.m56035c("FragmentedMp4Extractor", sb2.toString());
                                } else {
                                    long jM55256Y8 = rq2Var13.m55256Y();
                                    long jM55266j2 = rq2Var13.m55266j();
                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                    jM52702W = m93.m52702W(jM55266j2, 1000000L, jM55256Y8, roundingMode2);
                                    long jM52702W4 = m93.m52702W(rq2Var13.m55256Y(), 1000L, jM55256Y8, roundingMode2);
                                    long jM55256Y9 = rq2Var13.m55256Y();
                                    String strM55269m3 = rq2Var13.m55269m((char) 0);
                                    strM55269m3.getClass();
                                    String strM55269m4 = rq2Var13.m55269m((char) 0);
                                    strM55269m4.getClass();
                                    jM55256Y2 = jM55256Y9;
                                    str = strM55269m3;
                                    str2 = strM55269m4;
                                    j12 = jM52702W4;
                                    j11 = -9223372036854775807L;
                                }
                                byte[] bArr3 = new byte[rq2Var13.m55234C()];
                                rq2Var13.m55243L(bArr3, 0, rq2Var13.m55234C());
                                rq2 rq2Var14 = new rq2(this.f45864j.m50652a(new C9035h9(str, str2, j12, jM55256Y2, bArr3)));
                                int iM55234C = rq2Var14.m55234C();
                                for (InterfaceC9293o7 interfaceC9293o7 : this.f45849H) {
                                    rq2Var14.m55238G(0);
                                    interfaceC9293o7.mo49521a(rq2Var14, iM55234C);
                                }
                                ArrayDeque arrayDeque3 = this.f45867m;
                                if (jM52702W == -9223372036854775807L) {
                                    arrayDeque3.addLast(new C8777ac(j11, true, iM55234C));
                                    this.f45877w += iM55234C;
                                } else if (arrayDeque3.isEmpty()) {
                                    for (InterfaceC9293o7 interfaceC9293o8 : this.f45849H) {
                                        interfaceC9293o8.mo47479e(jM52702W, 1, iM55234C, 0, null);
                                    }
                                } else {
                                    arrayDeque3.addLast(new C8777ac(jM52702W, false, iM55234C));
                                    this.f45877w += iM55234C;
                                }
                            }
                        }
                    } else {
                        ((nm3) arrayDeque2.peek()).m53517b(on3Var);
                    }
                } else {
                    interfaceC8845c6.mo47654c(i40);
                }
                m48159h(interfaceC8845c6.mo47644O0());
            }
        }
        if (this.f45871q == 3) {
            this.f45843B = c8851cc.m47720f();
            String str3 = c8851cc.f45238d.f42694a.f59683g.f52281p;
            this.f45846E = !(!Objects.equals(str3, "video/avc") ? !Objects.equals(str3, "video/hevc") || (this.f45856b & 128) == 0 : (this.f45856b & 64) == 0);
            if (c8851cc.f45240f < c8851cc.f45243i) {
                interfaceC8845c6.mo47654c(this.f45843B);
                C9671yc c9671ycM47724j = c8851cc.m47724j();
                if (c9671ycM47724j != null) {
                    C9708zc c9708zc5 = c8851cc.f45236b;
                    rq2 rq2Var15 = c9708zc5.f60994n;
                    int i43 = c9671ycM47724j.f60187d;
                    if (i43 != 0) {
                        rq2Var15.m55241J(i43);
                    }
                    if (c9708zc5.m58614b(c8851cc.f45240f)) {
                        rq2Var15.m55241J(rq2Var15.m55250S() * 6);
                    }
                }
                if (!c8851cc.m47722h()) {
                    this.f45842A = null;
                }
                this.f45871q = 3;
                return 0;
            }
            if (c8851cc.f45238d.f42694a.f59684h == 1) {
                this.f45843B -= 8;
                interfaceC8845c6.mo47654c(8);
            }
            boolean zEquals = "audio/ac4".equals(c8851cc.f45238d.f42694a.f59683g.f52281p);
            int i44 = this.f45843B;
            if (zEquals) {
                this.f45844C = c8851cc.m47723i(i44, 7);
                int i45 = this.f45843B;
                rq2 rq2Var16 = this.f45863i;
                C8882d5.m48057c(i45, rq2Var16);
                c8851cc.f45235a.mo49521a(rq2Var16, 7);
                iM47723i = this.f45844C + 7;
                this.f45844C = iM47723i;
            } else {
                iM47723i = c8851cc.m47723i(i44, 0);
                this.f45844C = iM47723i;
            }
            this.f45843B += iM47723i;
            this.f45871q = 4;
            this.f45845D = 0;
        }
        C9634xc c9634xc = c8851cc.f45238d.f42694a;
        InterfaceC9293o7 interfaceC9293o9 = c8851cc.f45235a;
        long jM47718d = c8851cc.m47718d();
        int i46 = c9634xc.f59687k;
        if (i46 == 0) {
            lv5 lv5VarM47725k = c8851cc.m47725k();
            if (lv5VarM47725k != null && C8771a6.m46028a(c9634xc.f59683g.f52281p)) {
                c8851cc.m47728n(C8771a6.m46036i(interfaceC8845c6, this.f45843B, c8851cc.m47727m()));
                gt5 gt5VarM52485a = c8851cc.m47727m().m52485a();
                gt5VarM52485a.m50030y0(lv5VarM47725k.f52285t);
                interfaceC9293o9.mo47478b(gt5VarM52485a.m50013q());
                c8851cc.m47726l(null);
            }
            while (true) {
                int i47 = this.f45844C;
                int i48 = this.f45843B;
                if (i47 >= i48) {
                    break;
                }
                this.f45844C += interfaceC9293o9.mo49522d(interfaceC8845c6, i48 - i47, false);
            }
        } else {
            rq2 rq2Var17 = this.f45860f;
            byte[] bArrM55239H = rq2Var17.m55239H();
            bArrM55239H[0] = 0;
            bArrM55239H[1] = 0;
            bArrM55239H[c10] = 0;
            int i49 = 4 - i46;
            while (this.f45844C < this.f45843B) {
                int i50 = this.f45845D;
                if (i50 == 0) {
                    if (this.f45850I.length > 0 || !this.f45846E) {
                        iM49611c = g54.m49611c(c9634xc.f59683g);
                        if (i46 + iM49611c > this.f45843B - this.f45844C) {
                            iM49611c = z10 ? 1 : 0;
                        }
                    } else {
                        iM49611c = z10 ? 1 : 0;
                    }
                    interfaceC8845c6.mo47650X0(bArrM55239H, i49, i46 + iM49611c);
                    rq2Var17.m55238G(z10 ? 1 : 0);
                    int iM55258b9 = rq2Var17.m55258b();
                    if (iM55258b9 < 0) {
                        throw C8896dj.m48237b("Invalid NAL length", null);
                    }
                    this.f45845D = iM55258b9 - iM49611c;
                    rq2 rq2Var18 = this.f45859e;
                    rq2Var18.m55238G(z10 ? 1 : 0);
                    interfaceC9293o9.mo49521a(rq2Var18, 4);
                    this.f45844C += 4;
                    this.f45843B += i49;
                    this.f45847F = (this.f45850I.length <= 0 || iM49611c <= 0 || !g54.m49610b(c9634xc.f59683g, bArrM55239H, 4)) ? z10 ? 1 : 0 : true;
                    interfaceC9293o9.mo49521a(rq2Var17, iM49611c);
                    this.f45844C += iM49611c;
                    if (iM49611c > 0 && !this.f45846E && g54.m49612d(bArrM55239H, 4, iM49611c, c9634xc.f59683g)) {
                        this.f45846E = true;
                    }
                } else {
                    if (this.f45847F) {
                        rq2 rq2Var19 = this.f45861g;
                        rq2Var19.m55279z(i50);
                        interfaceC8845c6.mo47650X0(rq2Var19.m55239H(), z10 ? 1 : 0, this.f45845D);
                        interfaceC9293o9.mo49521a(rq2Var19, this.f45845D);
                        iMo49522d = this.f45845D;
                        int iM49609a = g54.m49609a(rq2Var19.m55239H(), rq2Var19.m55235D());
                        rq2Var19.m55238G(z10 ? 1 : 0);
                        rq2Var19.m55236E(iM49609a);
                        int i51 = c9634xc.f59683g.f52283r;
                        dh4 dh4Var = this.f45868n;
                        if (i51 == -1) {
                            if (dh4Var.m48221b() != 0) {
                                dh4Var.m48220a(0);
                            }
                        } else if (dh4Var.m48221b() != i51) {
                            dh4Var.m48220a(i51);
                        }
                        dh4 dh4Var2 = this.f45868n;
                        dh4Var2.m48222c(jM47718d, rq2Var19);
                        if ((c8851cc.m47721g() & 4) != 0) {
                            dh4Var2.m48224e();
                        }
                    } else {
                        iMo49522d = interfaceC9293o9.mo49522d(interfaceC8845c6, i50, z10);
                    }
                    this.f45844C += iMo49522d;
                    this.f45845D -= iMo49522d;
                    z10 = false;
                }
            }
        }
        int iM47721g = c8851cc.m47721g();
        if (!this.f45846E) {
            iM47721g |= 67108864;
        }
        int i52 = iM47721g;
        C9671yc c9671ycM47724j2 = c8851cc.m47724j();
        interfaceC9293o9.mo47479e(jM47718d, i52, this.f45843B, 0, c9671ycM47724j2 != null ? c9671ycM47724j2.f60186c : null);
        while (true) {
            ArrayDeque arrayDeque4 = this.f45867m;
            if (arrayDeque4.isEmpty()) {
                break;
            }
            C8777ac c8777ac = (C8777ac) arrayDeque4.removeFirst();
            int i53 = this.f45877w;
            int i54 = c8777ac.f42683c;
            this.f45877w = i53 - i54;
            long j28 = c8777ac.f42681a;
            if (c8777ac.f42682b) {
                j28 += jM47718d;
            }
            long j29 = j28;
            for (InterfaceC9293o7 interfaceC9293o10 : this.f45849H) {
                interfaceC9293o10.mo47479e(j29, 1, i54, this.f45877w, null);
            }
        }
        if (!c8851cc.m47722h()) {
            this.f45842A = null;
        }
        this.f45871q = 3;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        int i10;
        int i11 = this.f45856b;
        if ((i11 & 32) == 0) {
            interfaceC8919e6 = new C8853ce(interfaceC8919e6, this.f45855a);
        }
        this.f45848G = interfaceC8919e6;
        m48152g();
        InterfaceC9293o7[] interfaceC9293o7Arr = new InterfaceC9293o7[2];
        this.f45849H = interfaceC9293o7Arr;
        int i12 = 100;
        int i13 = 0;
        if ((i11 & 4) != 0) {
            interfaceC9293o7Arr[0] = this.f45848G.mo46052y(100, 5);
            i10 = 1;
            i12 = 101;
        } else {
            i10 = 0;
        }
        InterfaceC9293o7[] interfaceC9293o7Arr2 = (InterfaceC9293o7[]) m93.m52681B(this.f45849H, i10);
        this.f45849H = interfaceC9293o7Arr2;
        for (InterfaceC9293o7 interfaceC9293o7 : interfaceC9293o7Arr2) {
            interfaceC9293o7.mo47478b(f45841O);
        }
        List list = this.f45857c;
        this.f45850I = new InterfaceC9293o7[list.size()];
        while (i13 < this.f45850I.length) {
            InterfaceC9293o7 interfaceC9293o7Mo46052y = this.f45848G.mo46052y(i12, 3);
            interfaceC9293o7Mo46052y.mo47478b((lv5) list.get(i13));
            this.f45850I[i13] = interfaceC9293o7Mo46052y;
            i13++;
            i12++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:155:0x040e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0423 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0425  */
    /* JADX WARN: Code duplicated, block: B:160:0x0430  */
    /* JADX WARN: Code duplicated, block: B:163:0x0439  */
    /* JADX WARN: Code duplicated, block: B:164:0x0440  */
    /* JADX WARN: Code duplicated, block: B:167:0x044b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0450  */
    /* JADX WARN: Code duplicated, block: B:169:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0454  */
    /* JADX WARN: Code duplicated, block: B:171:0x0458  */
    /* JADX WARN: Code duplicated, block: B:172:0x045a A[PHI: r31
      0x045a: PHI (r31v6 int) = (r5v54 int), (r31v7 int) binds: [B:168:0x0450, B:171:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:174:0x045d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0468  */
    /* JADX WARN: Code duplicated, block: B:179:0x0481  */
    /* JADX WARN: Code duplicated, block: B:180:0x0490  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ab  */
    /* JADX INFO: renamed from: h */
    public final void m48159h(long j10) throws C8896dj {
        C9524ue c9524ue;
        int i10;
        SparseArray sparseArray;
        int i11;
        int i12;
        int i13;
        byte[] bArr;
        int i14;
        boolean z10;
        int i15;
        int i16;
        C8851cc c8851cc;
        int i17;
        C8851cc c8851cc2;
        int[] iArr;
        long[] jArr;
        boolean[] zArr;
        boolean z11;
        int i18;
        long j11;
        long j12;
        int i19;
        int iM55258b;
        int iM55258b2;
        int iM55258b3;
        int iM55258b4;
        int i20;
        long jM52702W;
        C8851cc c8851cc3;
        boolean z12;
        dd4 dd4Var;
        int i21;
        while (true) {
            ArrayDeque arrayDeque = this.f45866l;
            if (arrayDeque.isEmpty() || ((nm3) arrayDeque.peek()).f53419b != j10) {
                break;
            }
            nm3 nm3Var = (nm3) arrayDeque.pop();
            int i22 = nm3Var.f54583a;
            int i23 = 12;
            int i24 = 8;
            int i25 = 0;
            if (i22 == 1836019574) {
                zzq zzqVarM48156l = m48156l(nm3Var.f53420c);
                nm3 nm3VarM53520e = nm3Var.m53520e(1836475768);
                nm3VarM53520e.getClass();
                SparseArray sparseArray2 = new SparseArray();
                List list = nm3VarM53520e.f53420c;
                int size = list.size();
                int i26 = 0;
                long jM55256Y = -9223372036854775807L;
                while (i26 < size) {
                    on3 on3Var = (on3) list.get(i26);
                    int i27 = on3Var.f54583a;
                    if (i27 == 1953654136) {
                        rq2 rq2Var = on3Var.f53983b;
                        rq2Var.m55238G(i23);
                        Pair pairCreate = Pair.create(Integer.valueOf(rq2Var.m55258b()), new C9596wb(rq2Var.m55258b() - 1, rq2Var.m55258b(), rq2Var.m55258b(), rq2Var.m55258b()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (C9596wb) pairCreate.second);
                    } else if (i27 == 1835362404) {
                        rq2 rq2Var2 = on3Var.f53983b;
                        rq2Var2.m55238G(8);
                        int iM55258b5 = rq2Var2.m55258b();
                        byte[] bArr2 = C9558vb.f58394a;
                        jM55256Y = ((iM55258b5 >> 24) & 255) == 0 ? rq2Var2.m55256Y() : rq2Var2.m55266j();
                    }
                    i26++;
                    i23 = 12;
                }
                nm3 nm3VarM53520e2 = nm3Var.m53520e(1835365473);
                C9524ue c9524ueM56899d = nm3VarM53520e2 != null ? C9558vb.m56899d(nm3VarM53520e2) : null;
                C9516u6 c9516u6 = new C9516u6();
                on3 on3VarM53519d = nm3Var.m53519d(1969517665);
                if (on3VarM53519d != null) {
                    C9524ue c9524ueM56897b = C9558vb.m56897b(on3VarM53519d, false);
                    c9516u6.m56423a(c9524ueM56897b);
                    c9524ue = c9524ueM56897b;
                } else {
                    c9524ue = null;
                }
                on3 on3VarM53519d2 = nm3Var.m53519d(1836476516);
                on3VarM53519d2.getClass();
                C9524ue c9524ue2 = new C9524ue(-9223372036854775807L, C9558vb.m56898c(on3VarM53519d2.f53983b));
                List listM56896a = C9558vb.m56896a(nm3Var, c9516u6, jM55256Y, zzqVarM48156l, (this.f45856b & 16) != 0, false, new x54() { // from class: com.google.android.gms.internal.ads.xb
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        C9634xc c9634xc = (C9634xc) obj;
                        if (c9634xc == null) {
                            return null;
                        }
                        return c9634xc;
                    }
                }, false);
                int size2 = listM56896a.size();
                SparseArray sparseArray3 = this.f45858d;
                if (sparseArray3.size() == 0) {
                    String strM49687a = C9001gc.m49687a(listM56896a);
                    while (i25 < size2) {
                        C8778ad c8778ad = (C8778ad) listM56896a.get(i25);
                        C9634xc c9634xc = c8778ad.f42694a;
                        if (c9634xc.f59689m) {
                            InterfaceC8919e6 interfaceC8919e6 = this.f45848G;
                            int i28 = c9634xc.f59678b;
                            InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(i25, i28);
                            int i29 = size2;
                            long j13 = c9634xc.f59681e;
                            interfaceC9293o7Mo46052y.mo53749c(j13);
                            lv5 lv5Var = c9634xc.f59683g;
                            i10 = i29;
                            gt5 gt5VarM52485a = lv5Var.m52485a();
                            gt5VarM52485a.m50020t0(strM49687a);
                            C8963fc.m49170b(i28, c9516u6, gt5VarM52485a);
                            C8963fc.m49169a(i28, c9524ueM56899d, gt5VarM52485a, lv5Var.f52277l, c9524ue, c9524ue2);
                            int i30 = c9634xc.f59677a;
                            C8851cc c8851cc4 = new C8851cc(interfaceC9293o7Mo46052y, c8778ad, m48157n(sparseArray2, i30), gt5VarM52485a.m50013q());
                            sparseArray = sparseArray3;
                            sparseArray.put(i30, c8851cc4);
                            this.f45879y = Math.max(this.f45879y, j13);
                        } else {
                            i10 = size2;
                            sparseArray = sparseArray3;
                        }
                        i25++;
                        sparseArray3 = sparseArray;
                        size2 = i10;
                        c9516u6 = c9516u6;
                    }
                    this.f45848G.mo46051w();
                } else {
                    int i31 = 0;
                    for (int i32 = 0; i32 < size2; i32++) {
                        if (((C8778ad) listM56896a.get(i32)).f42694a.f59689m) {
                            i31++;
                        }
                    }
                    g64.m49637h(sparseArray3.size() == i31);
                    while (i25 < size2) {
                        C8778ad c8778ad2 = (C8778ad) listM56896a.get(i25);
                        C9634xc c9634xc2 = c8778ad2.f42694a;
                        if (c9634xc2.f59689m) {
                            int i33 = c9634xc2.f59677a;
                            ((C8851cc) sparseArray3.get(i33)).m47715a(c8778ad2, m48157n(sparseArray2, i33));
                        }
                        i25++;
                    }
                }
            } else {
                int i34 = 16;
                if (i22 == 1836019558) {
                    SparseArray sparseArray4 = this.f45858d;
                    int i35 = this.f45856b;
                    byte[] bArr3 = this.f45862h;
                    List list2 = nm3Var.f53421d;
                    int size3 = list2.size();
                    int i36 = 0;
                    while (i36 < size3) {
                        nm3 nm3Var2 = (nm3) list2.get(i36);
                        if (nm3Var2.f54583a == 1953653094) {
                            on3 on3VarM53519d3 = nm3Var2.m53519d(1952868452);
                            on3VarM53519d3.getClass();
                            rq2 rq2Var3 = on3VarM53519d3.f53983b;
                            rq2Var3.m55238G(i24);
                            int iM55258b6 = rq2Var3.m55258b();
                            byte[] bArr4 = C9558vb.f58394a;
                            C8851cc c8851cc5 = (C8851cc) sparseArray4.get(rq2Var3.m55258b());
                            if (c8851cc5 == null) {
                                c8851cc5 = null;
                            } else {
                                if ((iM55258b6 & 1) != 0) {
                                    long jM55266j = rq2Var3.m55266j();
                                    C9708zc c9708zc = c8851cc5.f45236b;
                                    c9708zc.f60982b = jM55266j;
                                    c9708zc.f60983c = jM55266j;
                                }
                                C9596wb c9596wb = c8851cc5.f45239e;
                                c8851cc5.f45236b.f60981a = new C9596wb((iM55258b6 & 2) != 0 ? rq2Var3.m55258b() - 1 : c9596wb.f58991a, (iM55258b6 & 8) != 0 ? rq2Var3.m55258b() : c9596wb.f58992b, (iM55258b6 & 16) != 0 ? rq2Var3.m55258b() : c9596wb.f58993c, (iM55258b6 & 32) != 0 ? rq2Var3.m55258b() : c9596wb.f58994d);
                            }
                            if (c8851cc5 == null) {
                                i11 = 8;
                                i12 = 0;
                            } else {
                                C9708zc c9708zc2 = c8851cc5.f45236b;
                                long j14 = c9708zc2.f60996p;
                                boolean z13 = c9708zc2.f60997q;
                                c8851cc5.m47717c();
                                c8851cc5.m47730p(true);
                                on3 on3VarM53519d4 = nm3Var2.m53519d(1952867444);
                                if (on3VarM53519d4 == null || (i35 & 2) != 0) {
                                    c9708zc2.f60996p = j14;
                                    c9708zc2.f60997q = z13;
                                } else {
                                    rq2 rq2Var4 = on3VarM53519d4.f53983b;
                                    rq2Var4.m55238G(8);
                                    c9708zc2.f60996p = ((rq2Var4.m55258b() >> 24) & 255) == 1 ? rq2Var4.m55266j() : rq2Var4.m55256Y();
                                    c9708zc2.f60997q = true;
                                }
                                List list3 = nm3Var2.f53420c;
                                int size4 = list3.size();
                                i35 = i35;
                                int i37 = 0;
                                int i38 = 0;
                                int i39 = 0;
                                while (true) {
                                    i13 = 1953658222;
                                    if (i37 >= size4) {
                                        break;
                                    }
                                    List list4 = list2;
                                    on3 on3Var2 = (on3) list3.get(i37);
                                    int i40 = size3;
                                    if (on3Var2.f54583a == 1953658222) {
                                        rq2 rq2Var5 = on3Var2.f53983b;
                                        rq2Var5.m55238G(12);
                                        int iM55264h = rq2Var5.m55264h();
                                        if (iM55264h > 0) {
                                            i39 += iM55264h;
                                            i38++;
                                        }
                                    }
                                    i37++;
                                    size3 = i40;
                                    list2 = list4;
                                }
                                list2 = list2;
                                size3 = size3;
                                c8851cc5.f45242h = 0;
                                c8851cc5.f45241g = 0;
                                c8851cc5.f45240f = 0;
                                c9708zc2.f60984d = i38;
                                c9708zc2.f60985e = i39;
                                if (c9708zc2.f60987g.length < i38) {
                                    c9708zc2.f60986f = new long[i38];
                                    c9708zc2.f60987g = new int[i38];
                                }
                                if (c9708zc2.f60988h.length < i39) {
                                    int i41 = (i39 * 125) / 100;
                                    c9708zc2.f60988h = new int[i41];
                                    c9708zc2.f60989i = new long[i41];
                                    c9708zc2.f60990j = new boolean[i41];
                                    c9708zc2.f60992l = new boolean[i41];
                                }
                                int i42 = 0;
                                int i43 = 0;
                                int i44 = 0;
                                while (true) {
                                    long jM48187c = 0;
                                    if (i42 >= size4) {
                                        break;
                                    }
                                    on3 on3Var3 = (on3) list3.get(i42);
                                    if (on3Var3.f54583a == i13) {
                                        int i45 = i43 + 1;
                                        rq2 rq2Var6 = on3Var3.f53983b;
                                        rq2Var6.m55238G(8);
                                        int iM55258b7 = rq2Var6.m55258b();
                                        C9634xc c9634xc3 = c8851cc5.f45238d.f42694a;
                                        int i46 = i43;
                                        C9596wb c9596wb2 = c9708zc2.f60981a;
                                        String str = m93.f52494a;
                                        c9708zc2.f60987g[i46] = rq2Var6.m55264h();
                                        long[] jArr2 = c9708zc2.f60986f;
                                        int i47 = i44;
                                        long j15 = c9708zc2.f60982b;
                                        jArr2[i46] = j15;
                                        if ((iM55258b7 & 1) != 0) {
                                            jArr2[i46] = j15 + ((long) rq2Var6.m55258b());
                                        }
                                        boolean z14 = (iM55258b7 & 4) != 0;
                                        int i48 = c9596wb2.f58994d;
                                        int iM55258b8 = z14 ? rq2Var6.m55258b() : i48;
                                        boolean z15 = z14;
                                        int i49 = iM55258b7 & 256;
                                        int i50 = iM55258b7 & 512;
                                        int i51 = iM55258b7 & 1024;
                                        int i52 = iM55258b7 & 2048;
                                        dd4 dd4Var2 = c9634xc3.f59685i;
                                        if (dd4Var2 != null) {
                                            i17 = i51;
                                            i16 = size4;
                                            if (dd4Var2.m48186b() == 1 && (dd4Var = c9634xc3.f59686j) != null) {
                                                if (dd4Var2.m48187c(0) == 0) {
                                                    nm3Var = nm3Var;
                                                    c8851cc2 = c8851cc5;
                                                } else {
                                                    long jM48187c2 = dd4Var2.m48187c(0);
                                                    long j16 = c9634xc3.f59680d;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long jM52702W2 = m93.m52702W(jM48187c2, 1000000L, j16, roundingMode);
                                                    c8851cc2 = c8851cc5;
                                                    nm3Var = nm3Var;
                                                    i21 = jM52702W2 + m93.m52702W(dd4Var.m48187c(0), 1000000L, c9634xc3.f59679c, roundingMode) >= c9634xc3.f59681e ? 0 : 0;
                                                }
                                                jM48187c = dd4Var.m48187c(i21);
                                            }
                                            iArr = c9708zc2.f60988h;
                                            jArr = c9708zc2.f60989i;
                                            zArr = c9708zc2.f60990j;
                                            if (c9634xc3.f59678b == 2 || (i35 & 1) == 0) {
                                                z11 = false;
                                            } else {
                                                z11 = true;
                                            }
                                            i18 = i47 + c9708zc2.f60987g[i46];
                                            j11 = c9634xc3.f59679c;
                                            j12 = c9708zc2.f60996p;
                                            i19 = i47;
                                            while (i19 < i18) {
                                                if (i49 != 0) {
                                                    iM55258b = rq2Var6.m55258b();
                                                } else {
                                                    iM55258b = c9596wb2.f58992b;
                                                }
                                                m48153i(iM55258b);
                                                if (i50 != 0) {
                                                    iM55258b2 = rq2Var6.m55258b();
                                                } else {
                                                    iM55258b2 = c9596wb2.f58993c;
                                                }
                                                m48153i(iM55258b2);
                                                if (i17 != 0) {
                                                    iM55258b3 = rq2Var6.m55258b();
                                                } else if (i19 != 0) {
                                                    iM55258b3 = i48;
                                                } else if (z15) {
                                                    iM55258b3 = iM55258b8;
                                                    i19 = 0;
                                                } else {
                                                    i19 = 0;
                                                    iM55258b3 = i48;
                                                }
                                                if (i52 != 0) {
                                                    iM55258b4 = rq2Var6.m55258b();
                                                } else {
                                                    iM55258b4 = 0;
                                                }
                                                i20 = iM55258b3;
                                                jM52702W = m93.m52702W((((long) iM55258b4) + j12) - jM48187c, 1000000L, j11, RoundingMode.DOWN);
                                                jArr[i19] = jM52702W;
                                                if (c9708zc2.f60997q) {
                                                    c8851cc3 = c8851cc2;
                                                } else {
                                                    c8851cc3 = c8851cc2;
                                                    jArr[i19] = jM52702W + c8851cc3.f45238d.f42702i;
                                                }
                                                iArr[i19] = iM55258b2;
                                                if (((i20 >> 16) & 1) != 0) {
                                                    z12 = false;
                                                } else if (z11) {
                                                    z12 = true;
                                                } else if (i19 == 0) {
                                                    z12 = true;
                                                    i19 = 0;
                                                } else {
                                                    z12 = false;
                                                }
                                                zArr[i19] = z12;
                                                j12 += (long) iM55258b;
                                                i19++;
                                                z11 = z11;
                                                i18 = i18;
                                                zArr = zArr;
                                                c8851cc2 = c8851cc3;
                                                c9596wb2 = c9596wb2;
                                            }
                                            c8851cc = c8851cc2;
                                            c9708zc2.f60996p = j12;
                                            i15 = i45;
                                            i44 = i18;
                                        } else {
                                            i17 = i51;
                                            i16 = size4;
                                        }
                                        c8851cc2 = c8851cc5;
                                        iArr = c9708zc2.f60988h;
                                        jArr = c9708zc2.f60989i;
                                        zArr = c9708zc2.f60990j;
                                        if (c9634xc3.f59678b == 2) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        i18 = i47 + c9708zc2.f60987g[i46];
                                        j11 = c9634xc3.f59679c;
                                        j12 = c9708zc2.f60996p;
                                        i19 = i47;
                                        while (i19 < i18) {
                                            if (i49 != 0) {
                                                iM55258b = rq2Var6.m55258b();
                                            } else {
                                                iM55258b = c9596wb2.f58992b;
                                            }
                                            m48153i(iM55258b);
                                            if (i50 != 0) {
                                                iM55258b2 = rq2Var6.m55258b();
                                            } else {
                                                iM55258b2 = c9596wb2.f58993c;
                                            }
                                            m48153i(iM55258b2);
                                            if (i17 != 0) {
                                                iM55258b3 = rq2Var6.m55258b();
                                            } else if (i19 != 0) {
                                                iM55258b3 = i48;
                                            } else if (z15) {
                                                iM55258b3 = iM55258b8;
                                                i19 = 0;
                                            } else {
                                                i19 = 0;
                                                iM55258b3 = i48;
                                            }
                                            if (i52 != 0) {
                                                iM55258b4 = rq2Var6.m55258b();
                                            } else {
                                                iM55258b4 = 0;
                                            }
                                            i20 = iM55258b3;
                                            jM52702W = m93.m52702W((((long) iM55258b4) + j12) - jM48187c, 1000000L, j11, RoundingMode.DOWN);
                                            jArr[i19] = jM52702W;
                                            if (c9708zc2.f60997q) {
                                                c8851cc3 = c8851cc2;
                                                jArr[i19] = jM52702W + c8851cc3.f45238d.f42702i;
                                            } else {
                                                c8851cc3 = c8851cc2;
                                            }
                                            iArr[i19] = iM55258b2;
                                            if (((i20 >> 16) & 1) != 0) {
                                                z12 = false;
                                            } else if (z11) {
                                                z12 = true;
                                            } else if (i19 == 0) {
                                                z12 = true;
                                                i19 = 0;
                                            } else {
                                                z12 = false;
                                            }
                                            zArr[i19] = z12;
                                            j12 += (long) iM55258b;
                                            i19++;
                                            z11 = z11;
                                            i18 = i18;
                                            zArr = zArr;
                                            c8851cc2 = c8851cc3;
                                            c9596wb2 = c9596wb2;
                                        }
                                        c8851cc = c8851cc2;
                                        c9708zc2.f60996p = j12;
                                        i15 = i45;
                                        i44 = i18;
                                    } else {
                                        nm3Var = nm3Var;
                                        i15 = i43;
                                        i16 = size4;
                                        c8851cc = c8851cc5;
                                    }
                                    i42++;
                                    c8851cc5 = c8851cc;
                                    i43 = i15;
                                    i36 = i36;
                                    size4 = i16;
                                    nm3Var = nm3Var;
                                    i13 = 1953658222;
                                }
                                nm3Var = nm3Var;
                                i36 = i36;
                                C9634xc c9634xc4 = c8851cc5.f45238d.f42694a;
                                C9596wb c9596wb3 = c9708zc2.f60981a;
                                c9596wb3.getClass();
                                C9671yc c9671ycM57801a = c9634xc4.m57801a(c9596wb3.f58991a);
                                on3 on3VarM53519d5 = nm3Var2.m53519d(1935763834);
                                if (on3VarM53519d5 != null) {
                                    c9671ycM57801a.getClass();
                                    int i53 = c9671ycM57801a.f60187d;
                                    rq2 rq2Var7 = on3VarM53519d5.f53983b;
                                    rq2Var7.m55238G(8);
                                    if ((rq2Var7.m55258b() & 1) == 1) {
                                        rq2Var7.m55241J(8);
                                    }
                                    int iM55249R = rq2Var7.m55249R();
                                    int iM55264h2 = rq2Var7.m55264h();
                                    int i54 = c9708zc2.f60985e;
                                    if (iM55264h2 > i54) {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM55264h2).length() + 56 + String.valueOf(i54).length());
                                        sb2.append("Saiz sample count ");
                                        sb2.append(iM55264h2);
                                        sb2.append(" is greater than fragment sample count");
                                        sb2.append(i54);
                                        throw C8896dj.m48237b(sb2.toString(), null);
                                    }
                                    if (iM55249R == 0) {
                                        boolean[] zArr2 = c9708zc2.f60992l;
                                        i14 = 0;
                                        for (int i55 = 0; i55 < iM55264h2; i55++) {
                                            int iM55249R2 = rq2Var7.m55249R();
                                            i14 += iM55249R2;
                                            zArr2[i55] = iM55249R2 > i53;
                                        }
                                        z10 = false;
                                    } else {
                                        i14 = iM55249R * iM55264h2;
                                        z10 = false;
                                        Arrays.fill(c9708zc2.f60992l, 0, iM55264h2, iM55249R > i53);
                                    }
                                    Arrays.fill(c9708zc2.f60992l, iM55264h2, c9708zc2.f60985e, z10);
                                    if (i14 > 0) {
                                        c9708zc2.m58613a(i14);
                                    }
                                }
                                on3 on3VarM53519d6 = nm3Var2.m53519d(1935763823);
                                if (on3VarM53519d6 != null) {
                                    rq2 rq2Var8 = on3VarM53519d6.f53983b;
                                    rq2Var8.m55238G(8);
                                    int iM55258b9 = rq2Var8.m55258b();
                                    if ((iM55258b9 & 1) == 1) {
                                        rq2Var8.m55241J(8);
                                    }
                                    int iM55264h3 = rq2Var8.m55264h();
                                    if (iM55264h3 != 1) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(iM55264h3).length() + 29);
                                        sb3.append("Unexpected saio entry count: ");
                                        sb3.append(iM55264h3);
                                        throw C8896dj.m48237b(sb3.toString(), null);
                                    }
                                    c9708zc2.f60983c += ((iM55258b9 >> 24) & 255) == 0 ? rq2Var8.m55256Y() : rq2Var8.m55266j();
                                }
                                on3 on3VarM53519d7 = nm3Var2.m53519d(1936027235);
                                if (on3VarM53519d7 != null) {
                                    m48154j(on3VarM53519d7.f53983b, 0, c9708zc2);
                                }
                                String str2 = c9671ycM57801a != null ? c9671ycM57801a.f60185b : null;
                                rq2 rq2Var9 = null;
                                rq2 rq2Var10 = null;
                                for (int i56 = 0; i56 < list3.size(); i56++) {
                                    on3 on3Var4 = (on3) list3.get(i56);
                                    rq2 rq2Var11 = on3Var4.f53983b;
                                    int i57 = on3Var4.f54583a;
                                    if (i57 == 1935828848) {
                                        rq2Var11.m55238G(12);
                                        if (rq2Var11.m55258b() == 1936025959) {
                                            rq2Var9 = rq2Var11;
                                        }
                                    } else if (i57 == 1936158820) {
                                        rq2Var11.m55238G(12);
                                        if (rq2Var11.m55258b() == 1936025959) {
                                            rq2Var10 = rq2Var11;
                                        }
                                    }
                                }
                                if (rq2Var9 != null && rq2Var10 != null) {
                                    rq2Var9.m55238G(8);
                                    int iM55258b10 = rq2Var9.m55258b() >> 24;
                                    rq2Var9.m55241J(4);
                                    if ((iM55258b10 & 255) == 1) {
                                        rq2Var9.m55241J(4);
                                    }
                                    if (rq2Var9.m55258b() != 1) {
                                        throw C8896dj.m48238c("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    rq2Var10.m55238G(8);
                                    int iM55258b11 = rq2Var10.m55258b() >> 24;
                                    rq2Var10.m55241J(4);
                                    int i58 = iM55258b11 & 255;
                                    long jM55256Y2 = i58 > 0 ? rq2Var10.m55256Y() : 0L;
                                    if (i58 >= 2) {
                                        rq2Var10.m55241J(4);
                                    }
                                    if (rq2Var10.m55256Y() != 1) {
                                        throw C8896dj.m48238c("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    if (i58 > 0 && jM55256Y2 == 0) {
                                        rq2Var10.m55241J(4);
                                    }
                                    rq2Var10.m55241J(1);
                                    int iM55249R3 = rq2Var10.m55249R();
                                    int i59 = (iM55249R3 & 240) >> 4;
                                    int i60 = iM55249R3 & 15;
                                    if (rq2Var10.m55249R() == 1) {
                                        int iM55249R4 = rq2Var10.m55249R();
                                        int i61 = i34;
                                        byte[] bArr5 = new byte[i61];
                                        rq2Var10.m55243L(bArr5, 0, i61);
                                        if (iM55249R4 == 0) {
                                            int iM55249R5 = rq2Var10.m55249R();
                                            byte[] bArr6 = new byte[iM55249R5];
                                            rq2Var10.m55243L(bArr6, 0, iM55249R5);
                                            bArr = bArr6;
                                        } else {
                                            bArr = null;
                                        }
                                        c9708zc2.f60991k = true;
                                        c9708zc2.f60993m = new C9671yc(true, str2, iM55249R4, bArr5, i59, i60, bArr);
                                    }
                                }
                                int size5 = list3.size();
                                for (int i62 = 0; i62 < size5; i62++) {
                                    on3 on3Var5 = (on3) list3.get(i62);
                                    if (on3Var5.f54583a == 1970628964) {
                                        rq2 rq2Var12 = on3Var5.f53983b;
                                        rq2Var12.m55238G(8);
                                        rq2Var12.m55243L(bArr3, 0, 16);
                                        if (Arrays.equals(bArr3, f45840N)) {
                                            m48154j(rq2Var12, 16, c9708zc2);
                                        }
                                    }
                                }
                                i11 = 8;
                                i12 = 0;
                                i34 = 16;
                            }
                            i24 = i11;
                            i25 = i12;
                            i34 = i34;
                            size3 = size3;
                            list2 = list2;
                            nm3Var = nm3Var;
                            i36++;
                            i35 = i35;
                        } else {
                            i11 = i24;
                            i12 = i25;
                        }
                        i24 = i11;
                        i25 = i12;
                        i34 = i34;
                        size3 = size3;
                        list2 = list2;
                        nm3Var = nm3Var;
                        i36++;
                        i35 = i35;
                    }
                    int i63 = i25;
                    zzq zzqVarM48156l2 = m48156l(nm3Var.f53420c);
                    if (zzqVarM48156l2 != null) {
                        int size6 = sparseArray4.size();
                        for (int i64 = i63; i64 < size6; i64++) {
                            ((C8851cc) sparseArray4.valueAt(i64)).m47716b(zzqVarM48156l2);
                        }
                    }
                    if (this.f45878x != -9223372036854775807L) {
                        int size7 = sparseArray4.size();
                        for (int i65 = i63; i65 < size7; i65++) {
                            C8851cc c8851cc6 = (C8851cc) sparseArray4.valueAt(i65);
                            long j17 = this.f45878x;
                            int i66 = c8851cc6.f45240f;
                            while (true) {
                                C9708zc c9708zc3 = c8851cc6.f45236b;
                                if (i66 >= c9708zc3.f60985e || c9708zc3.f60989i[i66] > j17) {
                                    break;
                                }
                                if (c9708zc3.f60990j[i66]) {
                                    c8851cc6.f45243i = i66;
                                }
                                i66++;
                            }
                        }
                        this.f45878x = -9223372036854775807L;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((nm3) arrayDeque.peek()).m53518c(nm3Var);
                }
            }
        }
        m48152g();
    }

    /* JADX INFO: renamed from: m */
    public final void m48160m(InterfaceC8920e7 interfaceC8920e7, C8810b7 c8810b7) {
        this.f45848G.mo46053z(interfaceC8920e7);
        this.f45851J = true;
        c8810b7.f44327a = this.f45854M;
        m48152g();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ List mo46842p() {
        return this.f45870p;
    }
}
