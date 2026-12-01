package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class xy5 implements gy5, fy5 {

    /* JADX INFO: renamed from: a */
    public final gy5[] f59971a;

    /* JADX INFO: renamed from: b */
    public final boolean[] f59972b;

    /* JADX INFO: renamed from: f */
    public fy5 f59976f;

    /* JADX INFO: renamed from: g */
    public n06 f59977g;

    /* JADX INFO: renamed from: d */
    public final ArrayList f59974d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HashMap f59975e = new HashMap();

    /* JADX INFO: renamed from: i */
    public f06 f59979i = new rx5(m94.m52735r(), m94.m52735r());

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap f59973c = new IdentityHashMap();

    /* JADX INFO: renamed from: h */
    public gy5[] f59978h = new gy5[0];

    public xy5(sx5 sx5Var, long[] jArr, gy5... gy5VarArr) {
        this.f59971a = gy5VarArr;
        this.f59972b = new boolean[gy5VarArr.length];
        for (int i10 = 0; i10 < gy5VarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f59972b[i10] = true;
                this.f59971a[i10] = new k06(gy5VarArr[i10], j10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: M0 */
    public final void mo46702M0() throws IOException {
        int i10 = 0;
        while (true) {
            gy5[] gy5VarArr = this.f59971a;
            if (i10 >= gy5VarArr.length) {
                return;
            }
            gy5VarArr[i10].mo46702M0();
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: O0 */
    public final n06 mo46703O0() {
        n06 n06Var = this.f59977g;
        n06Var.getClass();
        return n06Var;
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: a */
    public final void mo46704a(long j10) {
        this.f59979i.mo46704a(j10);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: b */
    public final void mo46705b(long j10, boolean z10) {
        for (gy5 gy5Var : this.f59978h) {
            gy5Var.mo46705b(j10, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: c */
    public final boolean mo46706c(hm5 hm5Var) {
        ArrayList arrayList = this.f59974d;
        if (arrayList.isEmpty()) {
            return this.f59979i.mo46706c(hm5Var);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((gy5) arrayList.get(i10)).mo46706c(hm5Var);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: d */
    public final void mo46707d(fy5 fy5Var, long j10) {
        this.f59976f = fy5Var;
        ArrayList arrayList = this.f59974d;
        gy5[] gy5VarArr = this.f59971a;
        Collections.addAll(arrayList, gy5VarArr);
        for (gy5 gy5Var : gy5VarArr) {
            gy5Var.mo46707d(this, j10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final gy5 m58020e(int i10) {
        boolean z10 = this.f59972b[i10];
        gy5[] gy5VarArr = this.f59971a;
        return z10 ? ((k06) gy5VarArr[i10]).m51577e() : gy5VarArr[i10];
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: f */
    public final long mo46709f() {
        long j10 = -9223372036854775807L;
        for (gy5 gy5Var : this.f59978h) {
            long jMo46709f = gy5Var.mo46709f();
            if (jMo46709f == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && gy5Var.mo46711h(j10) != j10) {
                    C18248r0.m88772a("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j10 == -9223372036854775807L) {
                for (gy5 gy5Var2 : this.f59978h) {
                    if (gy5Var2 == gy5Var) {
                        break;
                    }
                    if (gy5Var2.mo46711h(jMo46709f) != jMo46709f) {
                        C18248r0.m88772a("Unexpected child seekToUs result.");
                        return 0L;
                    }
                }
                j10 = jMo46709f;
            } else if (jMo46709f != j10) {
                C18248r0.m88772a("Conflicting discontinuities.");
                return 0L;
            }
        }
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: h */
    public final long mo46711h(long j10) {
        long jMo46711h = this.f59978h[0].mo46711h(j10);
        int i10 = 1;
        while (true) {
            gy5[] gy5VarArr = this.f59978h;
            if (i10 >= gy5VarArr.length) {
                return jMo46711h;
            }
            if (gy5VarArr[i10].mo46711h(jMo46711h) != jMo46711h) {
                C18248r0.m88772a("Unexpected child seekToUs result.");
                return 0L;
            }
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: i */
    public final boolean mo46712i() {
        return this.f59979i.mo46712i();
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: j */
    public final long mo46713j(long j10, qn5 qn5Var) {
        gy5[] gy5VarArr = this.f59978h;
        return (gy5VarArr.length > 0 ? gy5VarArr[0] : this.f59971a[0]).mo46713j(j10, qn5Var);
    }

    @Override // com.google.android.gms.internal.ads.fy5
    /* JADX INFO: renamed from: k */
    public final void mo46714k(gy5 gy5Var) {
        ArrayList arrayList = this.f59974d;
        arrayList.remove(gy5Var);
        if (arrayList.isEmpty()) {
            gy5[] gy5VarArr = this.f59971a;
            int i10 = 0;
            for (gy5 gy5Var2 : gy5VarArr) {
                i10 += gy5Var2.mo46703O0().f53060a;
            }
            C9691yw[] c9691ywArr = new C9691yw[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < gy5VarArr.length; i12++) {
                n06 n06VarMo46703O0 = gy5VarArr[i12].mo46703O0();
                int i13 = n06VarMo46703O0.f53060a;
                int i14 = 0;
                while (i14 < i13) {
                    C9691yw c9691ywM53225a = n06VarMo46703O0.m53225a(i14);
                    int i15 = c9691ywM53225a.f60523a;
                    lv5[] lv5VarArr = new lv5[i15];
                    int i16 = 0;
                    while (i16 < i15) {
                        lv5 lv5VarM58391a = c9691ywM53225a.m58391a(i16);
                        gt5 gt5VarM52485a = lv5VarM58391a.m52485a();
                        String str = lv5VarM58391a.f52266a;
                        if (str == null) {
                            str = "";
                        }
                        gy5[] gy5VarArr2 = gy5VarArr;
                        int i17 = i11;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 1 + str.length());
                        sb2.append(i12);
                        sb2.append(SystemInfoUtil.COLON);
                        sb2.append(str);
                        gt5VarM52485a.m49949A(sb2.toString());
                        String str2 = lv5VarM58391a.f52279n;
                        if (str2 != null) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i12).length() + 1 + str2.length());
                            sb3.append(i12);
                            sb3.append(SystemInfoUtil.COLON);
                            sb3.append(str2);
                            gt5VarM52485a.m50018s0(sb3.toString());
                        }
                        lv5VarArr[i16] = gt5VarM52485a.m50013q();
                        i16++;
                        gy5VarArr = gy5VarArr2;
                        i11 = i17;
                    }
                    gy5[] gy5VarArr3 = gy5VarArr;
                    int i18 = i11;
                    String str3 = c9691ywM53225a.f60524b;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i12).length() + 1 + String.valueOf(str3).length());
                    sb4.append(i12);
                    sb4.append(SystemInfoUtil.COLON);
                    sb4.append(str3);
                    C9691yw c9691yw = new C9691yw(sb4.toString(), lv5VarArr);
                    this.f59975e.put(c9691yw, c9691ywM53225a);
                    i11 = i18 + 1;
                    c9691ywArr[i18] = c9691yw;
                    i14++;
                    gy5VarArr = gy5VarArr3;
                }
            }
            this.f59977g = new n06(c9691ywArr);
            fy5 fy5Var = this.f59976f;
            fy5Var.getClass();
            fy5Var.mo46714k(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: l */
    public final void mo46715l() {
        int i10 = 0;
        while (true) {
            gy5[] gy5VarArr = this.f59971a;
            if (i10 >= gy5VarArr.length) {
                return;
            }
            gy5VarArr[i10].mo46715l();
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: m */
    public final long mo46716m(InterfaceC9248n0[] interfaceC9248n0Arr, boolean[] zArr, d06[] d06VarArr, boolean[] zArr2, long j10) {
        int length;
        int length2 = interfaceC9248n0Arr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = interfaceC9248n0Arr.length;
            if (i11 >= length) {
                break;
            }
            d06 d06Var = d06VarArr[i11];
            Integer num = d06Var == null ? null : (Integer) this.f59973c.get(d06Var);
            iArr[i11] = num == null ? -1 : num.intValue();
            InterfaceC9248n0 interfaceC9248n0 = interfaceC9248n0Arr[i11];
            if (interfaceC9248n0 != null) {
                String str = interfaceC9248n0.mo50510k().f60524b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(SystemInfoUtil.COLON)));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        IdentityHashMap identityHashMap = this.f59973c;
        identityHashMap.clear();
        gy5[] gy5VarArr = this.f59971a;
        d06[] d06VarArr2 = new d06[length];
        d06[] d06VarArr3 = new d06[length];
        InterfaceC9248n0[] interfaceC9248n0Arr2 = new InterfaceC9248n0[length];
        ArrayList arrayList = new ArrayList(gy5VarArr.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < gy5VarArr.length) {
            int i13 = i10;
            while (i13 < interfaceC9248n0Arr.length) {
                d06VarArr3[i13] = iArr[i13] == i12 ? d06VarArr[i13] : null;
                if (iArr2[i13] == i12) {
                    InterfaceC9248n0 interfaceC9248n1 = interfaceC9248n0Arr[i13];
                    interfaceC9248n1.getClass();
                    C9691yw c9691yw = (C9691yw) this.f59975e.get(interfaceC9248n1.mo50510k());
                    c9691yw.getClass();
                    interfaceC9248n0Arr2[i13] = new wy5(interfaceC9248n1, c9691yw);
                } else {
                    interfaceC9248n0Arr2[i13] = null;
                }
                i13++;
                iArr2 = iArr2;
            }
            int[] iArr3 = iArr2;
            ArrayList arrayList2 = arrayList;
            int i14 = i12;
            long jMo46716m = gy5VarArr[i12].mo46716m(interfaceC9248n0Arr2, zArr, d06VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jMo46716m;
            } else if (jMo46716m != j11) {
                C18248r0.m88772a("Children enabled at different positions.");
                return 0L;
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < interfaceC9248n0Arr.length; i15++) {
                if (iArr3[i15] == i14) {
                    d06 d06Var2 = d06VarArr3[i15];
                    d06Var2.getClass();
                    d06VarArr2[i15] = d06Var2;
                    identityHashMap.put(d06Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    g64.m49637h(d06VarArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList2.add(gy5VarArr[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            iArr2 = iArr3;
            i10 = 0;
        }
        int i16 = i10;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(d06VarArr2, i16, d06VarArr, i16, length);
        this.f59978h = (gy5[]) arrayList3.toArray(new gy5[i16]);
        this.f59979i = new rx5(arrayList3, oa4.m53778c(arrayList3, new x54() { // from class: com.google.android.gms.internal.ads.vy5
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return ((gy5) obj).mo46703O0().m53227c();
            }
        }));
        return j11;
    }

    @Override // com.google.android.gms.internal.ads.e06
    /* JADX INFO: renamed from: n */
    public final /* bridge */ /* synthetic */ void mo46717n(f06 f06Var) {
        fy5 fy5Var = this.f59976f;
        fy5Var.getClass();
        fy5Var.mo46717n(this);
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: p */
    public final long mo46719p() {
        return this.f59979i.mo46719p();
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    public final long zzc() {
        return this.f59979i.zzc();
    }
}
