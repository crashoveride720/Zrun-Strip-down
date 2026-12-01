package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.og */
/* JADX INFO: loaded from: classes4.dex */
public final class C9302og implements InterfaceC9227mg {

    /* JADX INFO: renamed from: r */
    public static final double[] f53858r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    public String f53859a;

    /* JADX INFO: renamed from: b */
    public InterfaceC9293o7 f53860b;

    /* JADX INFO: renamed from: c */
    public final C9007gi f53861c;

    /* JADX INFO: renamed from: d */
    public final String f53862d;

    /* JADX INFO: renamed from: e */
    public final rq2 f53863e;

    /* JADX INFO: renamed from: f */
    public final C8930eh f53864f;

    /* JADX INFO: renamed from: g */
    public final boolean[] f53865g = new boolean[4];

    /* JADX INFO: renamed from: h */
    public final C9265ng f53866h = new C9265ng(128);

    /* JADX INFO: renamed from: i */
    public long f53867i;

    /* JADX INFO: renamed from: j */
    public boolean f53868j;

    /* JADX INFO: renamed from: k */
    public boolean f53869k;

    /* JADX INFO: renamed from: l */
    public long f53870l;

    /* JADX INFO: renamed from: m */
    public long f53871m;

    /* JADX INFO: renamed from: n */
    public long f53872n;

    /* JADX INFO: renamed from: o */
    public long f53873o;

    /* JADX INFO: renamed from: p */
    public boolean f53874p;

    /* JADX INFO: renamed from: q */
    public boolean f53875q;

    public C9302og(C9007gi c9007gi, String str) {
        rq2 rq2Var;
        this.f53861c = c9007gi;
        this.f53862d = str;
        if (c9007gi != null) {
            this.f53864f = new C8930eh(178, 128);
            rq2Var = new rq2();
        } else {
            rq2Var = null;
            this.f53864f = null;
        }
        this.f53863e = rq2Var;
        this.f53871m = -9223372036854775807L;
        this.f53873o = -9223372036854775807L;
    }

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
    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: M0 */
    public final void mo51791M0() {
        InterfaceC9293o7 interfaceC9293o7 = this.f53860b;
        interfaceC9293o7.getClass();
        long j10 = this.f53873o;
        if (j10 != -9223372036854775807L) {
            boolean z10 = this.f53874p;
            interfaceC9293o7.mo47479e(j10, z10 ? 1 : 0, (int) (this.f53867i - this.f53872n), 0, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:41:0x0131  */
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
    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        long j10;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        int i12;
        float f10;
        int i13;
        long j11;
        double d10;
        int i14;
        int i15;
        this.f53860b.getClass();
        int iM55237F = rq2Var.m55237F();
        int iM55235D = rq2Var.m55235D();
        byte[] bArrM55239H = rq2Var.m55239H();
        this.f53867i += (long) rq2Var.m55234C();
        this.f53860b.mo49521a(rq2Var, rq2Var.m55234C());
        while (true) {
            int iM49617i = g54.m49617i(bArrM55239H, iM55237F, iM55235D, this.f53865g);
            if (iM49617i == iM55235D) {
                break;
            }
            int i16 = iM49617i + 3;
            int i17 = rq2Var.m55239H()[i16] & 255;
            int i18 = iM49617i - iM55237F;
            if (!this.f53869k) {
                if (i18 > 0) {
                    this.f53866h.m53456c(bArrM55239H, iM55237F, iM49617i);
                }
                int i19 = i18 < 0 ? -i18 : 0;
                C9265ng c9265ng = this.f53866h;
                if (c9265ng.m53455b(i17, i19)) {
                    String str = this.f53859a;
                    str.getClass();
                    String str2 = this.f53862d;
                    byte[] bArrCopyOf = Arrays.copyOf(c9265ng.f53326d, c9265ng.f53324b);
                    int i20 = bArrCopyOf[4] & 255;
                    byte b10 = bArrCopyOf[5];
                    int i21 = bArrCopyOf[6] & 255;
                    int i22 = (i20 << 4) | ((b10 & 255) >> 4);
                    int i23 = (bArrCopyOf[7] & 240) >> 4;
                    int i24 = ((b10 & 15) << 8) | i21;
                    if (i23 == 2) {
                        i11 = i24 * 4;
                        i12 = i22 * 3;
                    } else if (i23 != 3) {
                        if (i23 != 4) {
                            f10 = 1.0f;
                        } else {
                            i11 = i24 * UMErrorCode.E_UM_BE_EMPTY_URL_PATH;
                            i12 = i22 * 100;
                        }
                        gt5 gt5Var = new gt5();
                        gt5Var.m49949A(str);
                        gt5Var.m50020t0(str2);
                        gt5Var.m50022u0("video/mpeg2");
                        gt5Var.m49952B0(i22);
                        gt5Var.m49954C0(i24);
                        gt5Var.m49985c(f10);
                        gt5Var.m50028x0(Collections.singletonList(bArrCopyOf));
                        lv5 lv5VarM50013q = gt5Var.m50013q();
                        i13 = (bArrCopyOf[7] & 15) - 1;
                        j11 = 0;
                        if (i13 >= 0 && i13 < 8) {
                            d10 = f53858r[i13];
                            byte b11 = bArrCopyOf[c9265ng.f53325c + 9];
                            i14 = (b11 & CommandCode.COMMAND_REQ_BIND) >> 5;
                            i15 = b11 & BTConstants.NOTIFY_TYPE_OTHER;
                            if (i14 != i15) {
                                d10 *= (((double) i14) + 1.0d) / ((double) (i15 + 1));
                            }
                            j11 = (long) (1000000.0d / d10);
                        }
                        Pair pairCreate = Pair.create(lv5VarM50013q, Long.valueOf(j11));
                        this.f53860b.mo47478b((lv5) pairCreate.first);
                        this.f53870l = ((Long) pairCreate.second).longValue();
                        this.f53869k = true;
                    } else {
                        i11 = i24 * 16;
                        i12 = i22 * 9;
                    }
                    f10 = i11 / i12;
                    gt5 gt5Var2 = new gt5();
                    gt5Var2.m49949A(str);
                    gt5Var2.m50020t0(str2);
                    gt5Var2.m50022u0("video/mpeg2");
                    gt5Var2.m49952B0(i22);
                    gt5Var2.m49954C0(i24);
                    gt5Var2.m49985c(f10);
                    gt5Var2.m50028x0(Collections.singletonList(bArrCopyOf));
                    lv5 lv5VarM50013q2 = gt5Var2.m50013q();
                    i13 = (bArrCopyOf[7] & 15) - 1;
                    j11 = 0;
                    if (i13 >= 0) {
                        d10 = f53858r[i13];
                        byte b12 = bArrCopyOf[c9265ng.f53325c + 9];
                        i14 = (b12 & CommandCode.COMMAND_REQ_BIND) >> 5;
                        i15 = b12 & BTConstants.NOTIFY_TYPE_OTHER;
                        if (i14 != i15) {
                            d10 *= (((double) i14) + 1.0d) / ((double) (i15 + 1));
                        }
                        j11 = (long) (1000000.0d / d10);
                    }
                    Pair pairCreate2 = Pair.create(lv5VarM50013q2, Long.valueOf(j11));
                    this.f53860b.mo47478b((lv5) pairCreate2.first);
                    this.f53870l = ((Long) pairCreate2.second).longValue();
                    this.f53869k = true;
                }
            }
            C8930eh c8930eh = this.f53864f;
            if (c8930eh != null) {
                if (i18 > 0) {
                    c8930eh.m48728d(bArrM55239H, iM55237F, iM49617i);
                    i10 = 0;
                } else {
                    i10 = -i18;
                }
                if (c8930eh.m48729e(i10)) {
                    int iM49609a = g54.m49609a(c8930eh.f46948d, c8930eh.f46949e);
                    rq2 rq2Var2 = this.f53863e;
                    String str3 = m93.f52494a;
                    rq2Var2.m55232A(c8930eh.f46948d, iM49609a);
                    this.f53861c.m49727b(this.f53873o, rq2Var2);
                }
                if (i17 == 178) {
                    if (rq2Var.m55239H()[iM49617i + 2] == 1) {
                        c8930eh.m48727c(178);
                    }
                    i17 = 178;
                }
            }
            if (i17 == 0 || i17 == 179) {
                int i25 = iM55235D - iM49617i;
                if (this.f53875q && this.f53869k) {
                    j10 = -9223372036854775807L;
                    long j12 = this.f53873o;
                    if (j12 != -9223372036854775807L) {
                        j10 = -9223372036854775807L;
                        this.f53860b.mo47479e(j12, this.f53874p ? 1 : 0, ((int) (this.f53867i - this.f53872n)) - i25, i25, null);
                    }
                } else {
                    j10 = -9223372036854775807L;
                }
                if (!this.f53868j || this.f53875q) {
                    this.f53872n = this.f53867i - ((long) i25);
                    long j13 = this.f53871m;
                    if (j13 == j10) {
                        long j14 = this.f53873o;
                        j13 = j14 != j10 ? j14 + this.f53870l : j10;
                    }
                    this.f53873o = j13;
                    z10 = false;
                    this.f53874p = false;
                    this.f53871m = j10;
                    z11 = true;
                    this.f53868j = true;
                } else {
                    z11 = true;
                    z10 = false;
                }
                this.f53875q = i17 == 0 ? z11 : z10;
            } else if (i17 == 184) {
                this.f53874p = true;
            }
            iM55237F = i16;
            iM55235D = iM55235D;
        }
        if (!this.f53869k) {
            this.f53866h.m53456c(bArrM55239H, iM55237F, iM55235D);
        }
        C8930eh c8930eh2 = this.f53864f;
        if (c8930eh2 != null) {
            c8930eh2.m48728d(bArrM55239H, iM55237F, iM55235D);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f53871m = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f53859a = c8857ci.m47789c();
        this.f53860b = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 2);
        C9007gi c9007gi = this.f53861c;
        if (c9007gi != null) {
            c9007gi.m49726a(interfaceC8919e6, c8857ci);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        g54.m49618j(this.f53865g);
        this.f53866h.m53454a();
        C8930eh c8930eh = this.f53864f;
        if (c8930eh != null) {
            c8930eh.m48725a();
        }
        this.f53867i = 0L;
        this.f53868j = false;
        this.f53871m = -9223372036854775807L;
        this.f53873o = -9223372036854775807L;
    }
}
