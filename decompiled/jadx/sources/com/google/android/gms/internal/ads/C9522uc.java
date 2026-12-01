package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9522uc {

    /* JADX INFO: renamed from: d */
    public static final w64 f57877d = w64.m57262a(u54.m56421d(':'));

    /* JADX INFO: renamed from: e */
    public static final w64 f57878e = w64.m57262a(u54.m56421d('*'));

    /* JADX INFO: renamed from: a */
    public final List f57879a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f57880b = 0;

    /* JADX INFO: renamed from: c */
    public int f57881c;

    /* JADX INFO: renamed from: a */
    public final void m56511a() {
        this.f57879a.clear();
        this.f57880b = 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public final int m56512b(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7, List list) throws IOException {
        char c10;
        int i10;
        ArrayList arrayList;
        List listM57268g;
        int i11;
        List listM57268g2;
        int i12 = this.f57880b;
        if (i12 == 0) {
            long jMo47645P0 = interfaceC8845c6.mo47645P0();
            c8810b7.f44327a = (jMo47645P0 == -1 || jMo47645P0 < 8) ? 0L : jMo47645P0 - 8;
            this.f57880b = 1;
            return 1;
        }
        int i13 = 8;
        if (i12 != 1) {
            short s10 = 2192;
            short s11 = 2819;
            short s12 = 2816;
            short s13 = 2820;
            short s14 = 2817;
            if (i12 != 2) {
                long jMo47644O0 = interfaceC8845c6.mo47644O0();
                int iMo47645P0 = (int) ((interfaceC8845c6.mo47645P0() - interfaceC8845c6.mo47644O0()) - ((long) this.f57881c));
                rq2 rq2Var = new rq2(iMo47645P0);
                interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, iMo47645P0);
                int i14 = 0;
                while (true) {
                    List list2 = this.f57879a;
                    if (i14 < list2.size()) {
                        C9485tc c9485tc = (C9485tc) list2.get(i14);
                        rq2Var.m55238G((int) (c9485tc.f56939a - jMo47644O0));
                        rq2Var.m55241J(4);
                        int iM55259c = rq2Var.m55259c();
                        Charset charset = StandardCharsets.UTF_8;
                        String strM55267k = rq2Var.m55267k(iM55259c, charset);
                        switch (strM55267k.hashCode()) {
                            case -1711564334:
                                if (!strM55267k.equals("SlowMotion_Data")) {
                                    throw C8896dj.m48237b("Invalid SEF name", null);
                                }
                                c10 = 2192;
                                i10 = c9485tc.f56940b - (iM55259c + 8);
                                if (c10 == 2192) {
                                    arrayList = new ArrayList();
                                    listM57268g = f57878e.m57268g(rq2Var.m55267k(i10, charset));
                                    for (i11 = 0; i11 < listM57268g.size(); i11++) {
                                        listM57268g2 = f57877d.m57268g((CharSequence) listM57268g.get(i11));
                                        if (listM57268g2.size() != 3) {
                                            throw C8896dj.m48237b(null, null);
                                        }
                                        try {
                                            arrayList.add(new C8887da(Long.parseLong((String) listM57268g2.get(0)), Long.parseLong((String) listM57268g2.get(1)), 1 << (Integer.parseInt((String) listM57268g2.get(2)) - 1)));
                                        } catch (NumberFormatException e10) {
                                            throw C8896dj.m48237b(null, e10);
                                        }
                                    }
                                    list.add(new C8923ea(arrayList));
                                } else if (c10 == 2816 && c10 != 2817 && c10 != 2819 && c10 != 2820) {
                                    C11759a0.m64510a();
                                    return 0;
                                }
                                i14++;
                                break;
                                break;
                            case -1332107749:
                                if (!strM55267k.equals("Super_SlowMotion_Edit_Data")) {
                                    throw C8896dj.m48237b("Invalid SEF name", null);
                                }
                                c10 = 2819;
                                i10 = c9485tc.f56940b - (iM55259c + 8);
                                if (c10 == 2192) {
                                    arrayList = new ArrayList();
                                    listM57268g = f57878e.m57268g(rq2Var.m55267k(i10, charset));
                                    while (i11 < listM57268g.size()) {
                                        listM57268g2 = f57877d.m57268g((CharSequence) listM57268g.get(i11));
                                        if (listM57268g2.size() != 3) {
                                            throw C8896dj.m48237b(null, null);
                                        }
                                        arrayList.add(new C8887da(Long.parseLong((String) listM57268g2.get(0)), Long.parseLong((String) listM57268g2.get(1)), 1 << (Integer.parseInt((String) listM57268g2.get(2)) - 1)));
                                    }
                                    list.add(new C8923ea(arrayList));
                                } else if (c10 == 2816) {
                                }
                                i14++;
                                break;
                                break;
                            case -1251387154:
                                if (!strM55267k.equals("Super_SlowMotion_Data")) {
                                    throw C8896dj.m48237b("Invalid SEF name", null);
                                }
                                c10 = 2816;
                                i10 = c9485tc.f56940b - (iM55259c + 8);
                                if (c10 == 2192) {
                                    arrayList = new ArrayList();
                                    listM57268g = f57878e.m57268g(rq2Var.m55267k(i10, charset));
                                    while (i11 < listM57268g.size()) {
                                        listM57268g2 = f57877d.m57268g((CharSequence) listM57268g.get(i11));
                                        if (listM57268g2.size() != 3) {
                                            throw C8896dj.m48237b(null, null);
                                        }
                                        arrayList.add(new C8887da(Long.parseLong((String) listM57268g2.get(0)), Long.parseLong((String) listM57268g2.get(1)), 1 << (Integer.parseInt((String) listM57268g2.get(2)) - 1)));
                                    }
                                    list.add(new C8923ea(arrayList));
                                } else if (c10 == 2816) {
                                }
                                i14++;
                                break;
                                break;
                            case -830665521:
                                if (!strM55267k.equals("Super_SlowMotion_Deflickering_On")) {
                                    throw C8896dj.m48237b("Invalid SEF name", null);
                                }
                                c10 = 2820;
                                i10 = c9485tc.f56940b - (iM55259c + 8);
                                if (c10 == 2192) {
                                    arrayList = new ArrayList();
                                    listM57268g = f57878e.m57268g(rq2Var.m55267k(i10, charset));
                                    while (i11 < listM57268g.size()) {
                                        listM57268g2 = f57877d.m57268g((CharSequence) listM57268g.get(i11));
                                        if (listM57268g2.size() != 3) {
                                            throw C8896dj.m48237b(null, null);
                                        }
                                        arrayList.add(new C8887da(Long.parseLong((String) listM57268g2.get(0)), Long.parseLong((String) listM57268g2.get(1)), 1 << (Integer.parseInt((String) listM57268g2.get(2)) - 1)));
                                    }
                                    list.add(new C8923ea(arrayList));
                                } else if (c10 == 2816) {
                                }
                                i14++;
                                break;
                                break;
                            case 1760745220:
                                if (!strM55267k.equals("Super_SlowMotion_BGM")) {
                                    throw C8896dj.m48237b("Invalid SEF name", null);
                                }
                                c10 = 2817;
                                i10 = c9485tc.f56940b - (iM55259c + 8);
                                if (c10 == 2192) {
                                    arrayList = new ArrayList();
                                    listM57268g = f57878e.m57268g(rq2Var.m55267k(i10, charset));
                                    while (i11 < listM57268g.size()) {
                                        listM57268g2 = f57877d.m57268g((CharSequence) listM57268g.get(i11));
                                        if (listM57268g2.size() != 3) {
                                            throw C8896dj.m48237b(null, null);
                                        }
                                        arrayList.add(new C8887da(Long.parseLong((String) listM57268g2.get(0)), Long.parseLong((String) listM57268g2.get(1)), 1 << (Integer.parseInt((String) listM57268g2.get(2)) - 1)));
                                    }
                                    list.add(new C8923ea(arrayList));
                                } else if (c10 == 2816) {
                                }
                                i14++;
                                break;
                                break;
                            default:
                                throw C8896dj.m48237b("Invalid SEF name", null);
                        }
                    } else {
                        c8810b7.f44327a = 0L;
                    }
                }
            } else {
                long jMo47645P1 = interfaceC8845c6.mo47645P0();
                int i15 = this.f57881c - 20;
                rq2 rq2Var2 = new rq2(i15);
                interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 0, i15);
                int i16 = 0;
                while (i16 < i15 / 12) {
                    rq2Var2.m55241J(2);
                    short sM55253V = rq2Var2.m55253V();
                    if (sM55253V == s10 || sM55253V == s12 || sM55253V == s14 || sM55253V == s11 || sM55253V == s13) {
                        this.f57879a.add(new C9485tc(sM55253V, (jMo47645P1 - ((long) this.f57881c)) - ((long) rq2Var2.m55259c()), rq2Var2.m55259c()));
                    } else {
                        rq2Var2.m55241J(i13);
                    }
                    i16++;
                    i13 = 8;
                    s10 = 2192;
                    s11 = 2819;
                    s12 = 2816;
                    s13 = 2820;
                    s14 = 2817;
                }
                List list3 = this.f57879a;
                if (list3.isEmpty()) {
                    c8810b7.f44327a = 0L;
                } else {
                    this.f57880b = 3;
                    c8810b7.f44327a = ((C9485tc) list3.get(0)).f56939a;
                }
            }
        } else {
            rq2 rq2Var3 = new rq2(8);
            interfaceC8845c6.mo47650X0(rq2Var3.m55239H(), 0, 8);
            this.f57881c = rq2Var3.m55259c() + 8;
            if (rq2Var3.m55258b() != 1397048916) {
                c8810b7.f44327a = 0L;
            } else {
                c8810b7.f44327a = interfaceC8845c6.mo47644O0() - ((long) (this.f57881c - 12));
                this.f57880b = 2;
            }
        }
        return 1;
    }
}
