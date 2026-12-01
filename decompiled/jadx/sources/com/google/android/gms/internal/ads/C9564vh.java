package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9564vh implements InterfaceC9266nh {

    /* JADX INFO: renamed from: a */
    public final gl2 f58478a;

    /* JADX INFO: renamed from: b */
    public final SparseArray f58479b;

    /* JADX INFO: renamed from: c */
    public final SparseIntArray f58480c;

    /* JADX INFO: renamed from: d */
    public final int f58481d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9639xh f58482e;

    public C9564vh(C9639xh c9639xh, int i10) {
        Objects.requireNonNull(c9639xh);
        this.f58482e = c9639xh;
        this.f58478a = new gl2(new byte[5], 5);
        this.f58479b = new SparseArray();
        this.f58480c = new SparseIntArray();
        this.f58481d = i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9266nh
    /* JADX INFO: renamed from: b */
    public final void mo49262b(k63 k63Var, InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9266nh
    /* JADX INFO: renamed from: c */
    public final void mo49263c(rq2 rq2Var) {
        int i10;
        if (rq2Var.m55249R() != 2) {
            return;
        }
        C9639xh c9639xh = this.f58482e;
        k63 k63Var = (k63) c9639xh.m57850b().get(0);
        if ((rq2Var.m55249R() & 128) != 0) {
            rq2Var.m55241J(1);
            int iM55250S = rq2Var.m55250S();
            int i11 = 3;
            rq2Var.m55241J(3);
            gl2 gl2Var = this.f58478a;
            rq2Var.m55242K(gl2Var, 2);
            gl2Var.m49764h(3);
            int i12 = 13;
            c9639xh.m57859o(gl2Var.m49766j(13));
            rq2Var.m55242K(gl2Var, 2);
            int i13 = 4;
            gl2Var.m49764h(4);
            int i14 = 12;
            rq2Var.m55241J(gl2Var.m49766j(12));
            SparseArray sparseArray = this.f58479b;
            sparseArray.clear();
            SparseIntArray sparseIntArray = this.f58480c;
            sparseIntArray.clear();
            int iM55234C = rq2Var.m55234C();
            while (iM55234C > 0) {
                int i15 = 5;
                rq2Var.m55242K(gl2Var, 5);
                int iM49766j = gl2Var.m49766j(8);
                gl2Var.m49764h(i11);
                int iM49766j2 = gl2Var.m49766j(i12);
                gl2Var.m49764h(i13);
                int iM49766j3 = gl2Var.m49766j(i14);
                int iM55237F = rq2Var.m55237F();
                int i16 = iM55237F + iM49766j3;
                String str = null;
                ArrayList arrayList = null;
                int i17 = -1;
                int iM55249R = 0;
                while (rq2Var.m55237F() < i16) {
                    int iM55249R2 = rq2Var.m55249R();
                    int iM55237F2 = rq2Var.m55237F() + rq2Var.m55249R();
                    if (iM55237F2 > i16) {
                        break;
                    }
                    if (iM55249R2 == i15) {
                        long jM55256Y = rq2Var.m55256Y();
                        if (jM55256Y == 1094921523) {
                            c9639xh = c9639xh;
                            i17 = 129;
                        } else if (jM55256Y == 1161904947) {
                            c9639xh = c9639xh;
                            gl2Var = gl2Var;
                            iM55234C = iM55234C;
                            i17 = 135;
                            iM55237F2 = iM55237F2;
                        } else if (jM55256Y == 1094921524) {
                            c9639xh = c9639xh;
                            i17 = 172;
                        } else if (jM55256Y == 1212503619) {
                            i10 = 36;
                            i17 = i10;
                        }
                    } else if (iM55249R2 == 106) {
                        c9639xh = c9639xh;
                        i17 = 129;
                    } else if (iM55249R2 == 122) {
                        c9639xh = c9639xh;
                        gl2Var = gl2Var;
                        iM55234C = iM55234C;
                        i17 = 135;
                        iM55237F2 = iM55237F2;
                    } else {
                        if (iM55249R2 == 127) {
                            int iM55249R3 = rq2Var.m55249R();
                            if (iM55249R3 == 21) {
                                c9639xh = c9639xh;
                                i17 = 172;
                            } else if (iM55249R3 == 14) {
                                i10 = 136;
                            } else if (iM55249R3 == 33) {
                                i10 = 139;
                            }
                        } else if (iM55249R2 == 123) {
                            i10 = 138;
                        } else if (iM55249R2 == 10) {
                            String strTrim = rq2Var.m55267k(3, StandardCharsets.UTF_8).trim();
                            iM55249R = rq2Var.m55249R();
                            str = strTrim;
                        } else if (iM55249R2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (rq2Var.m55237F() < iM55237F2) {
                                int i18 = iM55237F2;
                                String strTrim2 = rq2Var.m55267k(3, StandardCharsets.UTF_8).trim();
                                int iM55249R4 = rq2Var.m55249R();
                                int i19 = iM55234C;
                                byte[] bArr = new byte[4];
                                rq2Var.m55243L(bArr, 0, 4);
                                arrayList2.add(new C9713zh(strTrim2, iM55249R4, bArr));
                                iM55234C = i19;
                                iM55237F2 = i18;
                                gl2Var = gl2Var;
                                c9639xh = c9639xh;
                            }
                            c9639xh = c9639xh;
                            iM55237F2 = iM55237F2;
                            gl2Var = gl2Var;
                            iM55234C = iM55234C;
                            arrayList = arrayList2;
                            i17 = 89;
                        } else {
                            c9639xh = c9639xh;
                            iM55237F2 = iM55237F2;
                            gl2Var = gl2Var;
                            iM55234C = iM55234C;
                            if (iM55249R2 == 111) {
                                i17 = 257;
                            }
                        }
                        i17 = i10;
                    }
                    rq2Var.m55241J(iM55237F2 - rq2Var.m55237F());
                    iM55234C = iM55234C;
                    gl2Var = gl2Var;
                    c9639xh = c9639xh;
                    i15 = 5;
                }
                C9639xh c9639xh2 = c9639xh;
                gl2 gl2Var2 = gl2Var;
                int i20 = iM55234C;
                rq2Var.m55238G(i16);
                C8783ai c8783ai = new C8783ai(i17, str, iM55249R, arrayList, Arrays.copyOfRange(rq2Var.m55239H(), iM55237F, i16));
                if (iM49766j == 6 || iM49766j == 5) {
                    iM49766j = c8783ai.f42771a;
                }
                iM55234C = i20 - (iM49766j3 + 5);
                if (!c9639xh2.m57853i().get(iM49766j2)) {
                    InterfaceC8895di interfaceC8895diMo46997a = c9639xh2.m57851g().mo46997a(iM49766j, c8783ai);
                    sparseIntArray.put(iM49766j2, iM49766j2);
                    sparseArray.put(iM49766j2, interfaceC8895diMo46997a);
                }
                i13 = 4;
                gl2Var = gl2Var2;
                c9639xh = c9639xh2;
                i11 = 3;
                i12 = 13;
                i14 = 12;
            }
            C9639xh c9639xh3 = c9639xh;
            int size = sparseIntArray.size();
            for (int i21 = 0; i21 < size; i21++) {
                int iKeyAt = sparseIntArray.keyAt(i21);
                int iValueAt = sparseIntArray.valueAt(i21);
                c9639xh3.m57853i().put(iKeyAt, true);
                c9639xh3.m57854j().put(iValueAt, true);
                InterfaceC8895di interfaceC8895di = (InterfaceC8895di) sparseArray.valueAt(i21);
                if (interfaceC8895di != null) {
                    interfaceC8895di.mo48231b(k63Var, c9639xh3.m57855k(), new C8857ci(iM55250S, iKeyAt, 8192));
                    c9639xh3.m57852h().put(iValueAt, interfaceC8895di);
                }
            }
            c9639xh3.m57852h().remove(this.f58481d);
            c9639xh3.m57857m(0);
            if (c9639xh3.m57856l() == 0) {
                c9639xh3.m57855k().mo46051w();
                c9639xh3.m57858n(true);
            }
        }
    }
}
