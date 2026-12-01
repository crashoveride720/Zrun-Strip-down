package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.l0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9173l0 extends AbstractC9398r0 implements jn5 {

    /* JADX INFO: renamed from: k */
    public static final hb4 f51741k = hb4.m50299c(new Comparator() { // from class: com.google.android.gms.internal.ads.t
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            Integer num2 = (Integer) obj;
            hb4 hb4Var = C9173l0.f51741k;
            if (num2.intValue() == -1) {
                return num.intValue() == -1 ? 0 : -1;
            }
            if (num.intValue() == -1) {
                return 1;
            }
            return num2.intValue() - num.intValue();
        }
    });

    /* JADX INFO: renamed from: c */
    public final Context f51742c;

    /* JADX INFO: renamed from: d */
    public C9658y f51743d;

    /* JADX INFO: renamed from: e */
    public C9658y f51744e;

    /* JADX INFO: renamed from: f */
    public volatile Thread f51745f;

    /* JADX INFO: renamed from: g */
    public C8841c2 f51746g;

    /* JADX INFO: renamed from: h */
    public ja1 f51747h;

    /* JADX INFO: renamed from: i */
    public Boolean f51748i;

    /* JADX INFO: renamed from: j */
    public final C8949f f51749j;

    public C9173l0(Context context) {
        C8949f c8949f = new C8949f(10000, ErrorCode.ERROR_IVW_ENGINE_UNINI, ErrorCode.ERROR_IVW_ENGINE_UNINI, 0.7f);
        C9658y c9658y = C9658y.f60004a0;
        this.f51742c = context != null ? context.getApplicationContext() : null;
        this.f51749j = c8949f;
        if (c9658y == null) {
            C9621x c9621x = new C9621x(c9658y, null);
            c9621x.m57663G(c9658y);
            c9658y = new C9658y(c9621x, null);
        }
        this.f51743d = c9658y;
        this.f51744e = c9658y;
        this.f51747h = ja1.f50690b;
        if (c9658y.f60015T && context == null) {
            t82.m56035c("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m52083A(C9361q0 c9361q0, l50 l50Var, C9211m0[] c9211m0Arr) {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < 2; i10++) {
            m52084B(c9361q0.m54503b(i10), l50Var, map);
        }
        m52084B(c9361q0.m54506e(), l50Var, map);
        for (int i11 = 0; i11 < 2; i11++) {
            if (((C9729zx) map.get(Integer.valueOf(c9361q0.m54502a(i11)))) != null) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m52084B(n06 n06Var, l50 l50Var, Map map) {
        for (int i10 = 0; i10 < n06Var.f53060a; i10++) {
            if (((C9729zx) l50Var.f51833H.get(n06Var.m53225a(i10))) != null) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m52085C(C9361q0 c9361q0, C9658y c9658y, C9211m0[] c9211m0Arr) {
        for (int i10 = 0; i10 < 2; i10++) {
            n06 n06VarM54503b = c9361q0.m54503b(i10);
            if (c9658y.m58044b(i10, n06VarM54503b)) {
                if (c9658y.m58045c(i10, n06VarM54503b) != null) {
                    throw null;
                }
                c9211m0Arr[i10] = null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m52086m(C9361q0 c9361q0, C9658y c9658y, C9211m0[] c9211m0Arr) {
        for (int i10 = 0; i10 < 2; i10++) {
            int iM54502a = c9361q0.m54502a(i10);
            if (c9658y.m58043a(i10) || c9658y.f51834I.contains(Integer.valueOf(iM54502a))) {
                c9211m0Arr[i10] = null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static Pair m52087n(C9211m0[] c9211m0Arr, int i10) {
        for (int i11 = 0; i11 < 2; i11++) {
            C9211m0 c9211m0 = c9211m0Arr[i11];
            if (c9211m0 != null && c9211m0.f52346a.f60525c == i10) {
                return Pair.create(c9211m0, Integer.valueOf(i11));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final Pair m52088o(int i10, C9361q0 c9361q0, int[][][] iArr, InterfaceC8802b0 interfaceC8802b0, Comparator comparator) {
        RandomAccess randomAccessM52736s;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 2; i11++) {
            if (i10 == c9361q0.m54502a(i11)) {
                n06 n06VarM54503b = c9361q0.m54503b(i11);
                for (int i12 = 0; i12 < n06VarM54503b.f53060a; i12++) {
                    C9691yw c9691ywM53225a = n06VarM54503b.m53225a(i12);
                    List listMo46750a = interfaceC8802b0.mo46750a(i11, c9691ywM53225a, iArr[i11][i12]);
                    int i13 = c9691ywM53225a.f60523a;
                    boolean[] zArr = new boolean[i13];
                    int i14 = 0;
                    while (i14 < i13) {
                        int i15 = i14 + 1;
                        AbstractC8876d0 abstractC8876d0 = (AbstractC8876d0) listMo46750a.get(i14);
                        int iMo45883k = abstractC8876d0.mo45883k();
                        if (!zArr[i14] && iMo45883k != 0) {
                            if (iMo45883k == 1) {
                                randomAccessM52736s = m94.m52736s(abstractC8876d0);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(abstractC8876d0);
                                for (int i16 = i15; i16 < i13; i16++) {
                                    AbstractC8876d0 abstractC8876d1 = (AbstractC8876d0) listMo46750a.get(i16);
                                    if (abstractC8876d1.mo45883k() == 2 && abstractC8876d0.mo45881a(abstractC8876d1)) {
                                        arrayList2.add(abstractC8876d1);
                                        zArr[i16] = true;
                                    }
                                }
                                randomAccessM52736s = arrayList2;
                            }
                            arrayList.add(randomAccessM52736s);
                        }
                        i14 = i15;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((AbstractC8876d0) list.get(i17)).f45635c;
        }
        AbstractC8876d0 abstractC8876d2 = (AbstractC8876d0) list.get(0);
        return Pair.create(new C9211m0(abstractC8876d2.f45634b, iArr2, 0), Integer.valueOf(abstractC8876d2.f45633a));
    }

    /* JADX INFO: renamed from: r */
    public static String m52089r(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: s */
    public static int m52090s(lv5 lv5Var, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(lv5Var.f52269d)) {
            return 4;
        }
        String strM52089r = m52089r(str);
        String strM52089r2 = m52089r(lv5Var.f52269d);
        if (strM52089r2 == null || strM52089r == null) {
            return (z10 && strM52089r2 == null) ? 1 : 0;
        }
        if (strM52089r2.startsWith(strM52089r) || strM52089r.startsWith(strM52089r2)) {
            return 3;
        }
        String str2 = m93.f52494a;
        return strM52089r2.split("-", 2)[0].equals(strM52089r.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ int m52091v(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ int m52092w(lv5 lv5Var, m94 m94Var) {
        for (int i10 = 0; i10 < m94Var.size(); i10++) {
            int i11 = 0;
            while (true) {
                List list = lv5Var.f52268c;
                if (i11 < list.size()) {
                    if (((ox5) list.get(i11)).f54110b.equals(m94Var.get(i10))) {
                        return i10;
                    }
                    i11++;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: y */
    public static final C9211m0 m52094y(int i10, n06 n06Var, int[][] iArr, C9658y c9658y) throws lj5 {
        int i11 = c9658y.f51857w.f50606a;
        int i12 = 0;
        C9691yw c9691yw = null;
        C9583w c9583w = null;
        for (int i13 = 0; i13 < n06Var.f53060a; i13++) {
            C9691yw c9691ywM53225a = n06Var.m53225a(i13);
            int[] iArr2 = iArr[i13];
            for (int i14 = 0; i14 < c9691ywM53225a.f60523a; i14++) {
                if (kn5.m51867r(iArr2[i14], c9658y.f60016U)) {
                    C9583w c9583w2 = new C9583w(c9691ywM53225a.m58391a(i14), iArr2[i14]);
                    if (c9583w == null || c9583w2.compareTo(c9583w) > 0) {
                        c9691yw = c9691ywM53225a;
                        i12 = i14;
                        c9583w = c9583w2;
                    }
                }
            }
        }
        if (c9691yw == null) {
            return null;
        }
        return new C9211m0(c9691yw, new int[]{i12}, 0);
    }

    @Override // com.google.android.gms.internal.ads.jn5
    /* JADX INFO: renamed from: a */
    public final void mo51441a(in5 in5Var) {
        boolean z10 = this.f51744e.f60019X;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: b */
    public final void mo52095b(InterfaceC9472t0 interfaceC9472t0, InterfaceC8914e1 interfaceC8914e1) {
        super.mo52095b(interfaceC9472t0, interfaceC8914e1);
        this.f51744e = this.f51743d;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: c */
    public final void mo52096c(l50 l50Var) {
        if (l50Var == null) {
            return;
        }
        if (l50Var instanceof C9658y) {
            this.f51744e = (C9658y) l50Var;
            return;
        }
        C9621x c9621x = new C9621x(this.f51744e, null);
        c9621x.m57663G(l50Var);
        this.f51744e = new C9658y(c9621x, null);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: d */
    public final void mo52097d() {
        C8841c2 c8841c2;
        if (this.f51745f != null) {
            g64.m49638i(Thread.currentThread().equals(this.f51745f), "DefaultTrackSelector is accessed on the wrong thread.");
        }
        if (Build.VERSION.SDK_INT >= 32 && (c8841c2 = this.f51746g) != null) {
            c8841c2.m47561g();
            this.f51746g = null;
        }
        super.mo52097d();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: e */
    public final boolean mo52098e() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: f */
    public final void mo52099f(ja1 ja1Var) {
        if (this.f51747h.equals(ja1Var)) {
            return;
        }
        this.f51747h = ja1Var;
        m52104t();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: g */
    public final jn5 mo52100g() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9398r0
    /* JADX INFO: renamed from: l */
    public final Pair mo52101l(C9361q0 c9361q0, int[][][] iArr, final int[] iArr2, iy5 iy5Var, AbstractC9653xv abstractC9653xv) throws lj5 {
        final String str;
        int i10;
        int[] iArr3;
        int length;
        int i11;
        final String languageTag;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        final Point point;
        Pair pairM52088o;
        Context context2;
        final boolean z10;
        Context context3;
        this.f51745f = Thread.currentThread();
        if (this.f51748i == null && (context3 = this.f51742c) != null) {
            this.f51748i = Boolean.valueOf(m93.m52723r(context3));
        }
        if (this.f51744e.f60015T && Build.VERSION.SDK_INT >= 32 && this.f51746g == null) {
            this.f51746g = new C8841c2(this.f51742c, new Runnable() { // from class: com.google.android.gms.internal.ads.u
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f57479a.m52104t();
                }
            }, this.f51748i);
        }
        C9211m0[] c9211m0Arr = new C9211m0[2];
        m52083A(c9361q0, this.f51744e, c9211m0Arr);
        m52085C(c9361q0, this.f51744e, c9211m0Arr);
        m52086m(c9361q0, this.f51744e, c9211m0Arr);
        final C9658y c9658y = this.f51744e;
        Pair pairM52087n = m52087n(c9211m0Arr, 1);
        if (pairM52087n == null) {
            int i12 = 0;
            while (true) {
                if (i12 >= 2) {
                    z10 = false;
                    break;
                }
                if (c9361q0.m54502a(i12) == 2 && c9361q0.m54503b(i12).f53060a > 0) {
                    z10 = true;
                    break;
                }
                i12++;
            }
            pairM52087n = m52088o(1, c9361q0, iArr, new InterfaceC8802b0() { // from class: com.google.android.gms.internal.ads.p
                @Override // com.google.android.gms.internal.ads.InterfaceC8802b0
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List mo46750a(int i13, C9691yw c9691yw, int[] iArr4) {
                    final C9173l0 c9173l0 = this.f54146a;
                    final C9658y c9658y2 = c9658y;
                    i64 i64Var = new i64() { // from class: com.google.android.gms.internal.ads.s
                        @Override // com.google.android.gms.internal.ads.i64
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ boolean mo48098a(Object obj) {
                            return c9173l0.m52105u(c9658y2, (lv5) obj);
                        }
                    };
                    int i14 = iArr2[i13];
                    dc4 dc4Var = m94.f52503b;
                    i94 i94Var = new i94();
                    for (int i15 = 0; i15 < c9691yw.f60523a; i15++) {
                        i94Var.m50653g(new C9098j(i13, c9691yw, i15, c9658y2, iArr4[i15], z10, i64Var, i14));
                    }
                    return i94Var.m50656j();
                }
            }, new Comparator() { // from class: com.google.android.gms.internal.ads.k
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj, Object obj2) {
                    return ((C9098j) Collections.max((List) obj)).m51038b((C9098j) Collections.max((List) obj2));
                }
            });
            if (pairM52087n != null) {
                c9211m0Arr[((Integer) pairM52087n.second).intValue()] = (C9211m0) pairM52087n.first;
            }
        }
        if (pairM52087n == null) {
            str = null;
        } else {
            Object obj = pairM52087n.first;
            str = ((C9211m0) obj).f52346a.m58391a(((C9211m0) obj).f52347b[0]).f52269d;
        }
        Pair pairM52087n2 = m52087n(c9211m0Arr, 2);
        Pair pairM52087n3 = m52087n(c9211m0Arr, 4);
        if (pairM52087n2 == null && pairM52087n3 == null) {
            int i13 = c9658y.f51857w.f50606a;
            if (!c9658y.f51845k || (context2 = this.f51742c) == null) {
                i10 = 0;
                point = null;
            } else {
                String str2 = m93.f52494a;
                DisplayManager displayManager = (DisplayManager) context2.getSystemService("display");
                Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                if (display == null) {
                    WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                    windowManager.getClass();
                    display = windowManager.getDefaultDisplay();
                }
                if (display.getDisplayId() == 0 && m93.m52723r(context2)) {
                    String strM52728w = Build.VERSION.SDK_INT < 28 ? m93.m52728w("sys.display-size") : m93.m52728w("vendor.display-size");
                    if (TextUtils.isEmpty(strM52728w)) {
                        i10 = 0;
                    } else {
                        try {
                            i10 = 0;
                            try {
                                String[] strArrSplit = strM52728w.trim().split("x", -1);
                                if (strArrSplit.length == 2) {
                                    int i14 = Integer.parseInt(strArrSplit[0]);
                                    int i15 = Integer.parseInt(strArrSplit[1]);
                                    if (i14 > 0 && i15 > 0) {
                                        point = new Point(i14, i15);
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        } catch (NumberFormatException unused2) {
                            i10 = 0;
                        }
                        t82.m56037e("Util", "Invalid display size: ".concat(String.valueOf(strM52728w)));
                    }
                    if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context2.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        point = new Point(3840, 2160);
                    }
                } else {
                    i10 = 0;
                }
                point = new Point();
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            }
            Pair pairM52088o2 = m52088o(2, c9361q0, iArr, new InterfaceC8802b0() { // from class: com.google.android.gms.internal.ads.o
                /* JADX WARN: Code duplicated, block: B:29:0x004d  */
                @Override // com.google.android.gms.internal.ads.InterfaceC8802b0
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List mo46750a(int i16, C9691yw c9691yw, int[] iArr4) {
                    int i17;
                    int i18;
                    int i19;
                    int i20;
                    int i21;
                    int i22;
                    Point point2;
                    C9691yw c9691yw2 = c9691yw;
                    hb4 hb4Var = C9173l0.f51741k;
                    Point point3 = point;
                    int i23 = iArr2[i16];
                    C9658y c9658y2 = c9658y;
                    int i24 = point3 != null ? point3.x : c9658y2.f51843i;
                    int i25 = point3 != null ? point3.y : c9658y2.f51844j;
                    boolean z11 = c9658y2.f51846l;
                    if (i24 == Integer.MAX_VALUE) {
                        i17 = -1;
                        i18 = Integer.MAX_VALUE;
                    } else if (i25 == Integer.MAX_VALUE) {
                        i18 = Integer.MAX_VALUE;
                        i17 = -1;
                    } else {
                        int i26 = Integer.MAX_VALUE;
                        for (int i27 = 0; i27 < c9691yw2.f60523a; i27++) {
                            lv5 lv5VarM58391a = c9691yw2.m58391a(i27);
                            int i28 = lv5VarM58391a.f52288w;
                            if (i28 > 0 && (i20 = lv5VarM58391a.f52289x) > 0) {
                                if (!z11) {
                                    i21 = i25;
                                    i22 = i24;
                                } else if ((i28 > i20) != (i24 > i25)) {
                                    i22 = i25;
                                    i21 = i24;
                                } else {
                                    i21 = i25;
                                    i22 = i24;
                                }
                                int i29 = i28 * i21;
                                int i30 = i20 * i22;
                                if (i29 >= i30) {
                                    String str3 = m93.f52494a;
                                    point2 = new Point(i22, ((i30 + i28) - 1) / i28);
                                } else {
                                    String str4 = m93.f52494a;
                                    point2 = new Point(((i29 + i20) - 1) / i20, i21);
                                }
                                int i31 = i28 * i20;
                                if (i28 >= ((int) (point2.x * 0.98f)) && i20 >= ((int) (point2.y * 0.98f)) && i31 < i26) {
                                    i26 = i31;
                                }
                            }
                        }
                        i17 = -1;
                        i18 = i26;
                    }
                    dc4 dc4Var = m94.f52503b;
                    i94 i94Var = new i94();
                    int i32 = 0;
                    while (i32 < c9691yw2.f60523a) {
                        int iM52487c = c9691yw2.m58391a(i32).m52487c();
                        if (i18 != Integer.MAX_VALUE) {
                            i19 = i17;
                            boolean z12 = iM52487c != i19 && iM52487c <= i18;
                            i94Var.m50653g(new C9136k0(i16, c9691yw2, i32, c9658y2, iArr4[i32], str, i23, z12));
                            i32++;
                            c9691yw2 = c9691yw;
                            i17 = i19;
                        } else {
                            i19 = i17;
                        }
                        i94Var.m50653g(new C9136k0(i16, c9691yw2, i32, c9658y2, iArr4[i32], str, i23, z12));
                        i32++;
                        c9691yw2 = c9691yw;
                        i17 = i19;
                    }
                    return i94Var.m50656j();
                }
            }, new Comparator() { // from class: com.google.android.gms.internal.ads.n
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj2, Object obj3) {
                    List list = (List) obj3;
                    List list2 = (List) obj2;
                    return y84.m58160f().mo57282a((C9136k0) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.j0
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(Object obj4, Object obj5) {
                            return C9136k0.m51563h((C9136k0) obj4, (C9136k0) obj5);
                        }
                    }), (C9136k0) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.e0
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(Object obj4, Object obj5) {
                            return C9136k0.m51563h((C9136k0) obj4, (C9136k0) obj5);
                        }
                    }), new Comparator() { // from class: com.google.android.gms.internal.ads.f0
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(Object obj4, Object obj5) {
                            return C9136k0.m51563h((C9136k0) obj4, (C9136k0) obj5);
                        }
                    }).mo57283b(list2.size(), list.size()).mo57282a((C9136k0) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.g0
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(Object obj4, Object obj5) {
                            return C9136k0.m51564l((C9136k0) obj4, (C9136k0) obj5);
                        }
                    }), (C9136k0) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.h0
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(Object obj4, Object obj5) {
                            return C9136k0.m51564l((C9136k0) obj4, (C9136k0) obj5);
                        }
                    }), new Comparator() { // from class: com.google.android.gms.internal.ads.i0
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(Object obj4, Object obj5) {
                            return C9136k0.m51564l((C9136k0) obj4, (C9136k0) obj5);
                        }
                    }).mo57286e();
                }
            });
            if (pairM52088o2 == null) {
                int i16 = c9658y.f51857w.f50606a;
                pairM52088o = m52088o(4, c9361q0, iArr, new InterfaceC8802b0() { // from class: com.google.android.gms.internal.ads.r
                    @Override // com.google.android.gms.internal.ads.InterfaceC8802b0
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ List mo46750a(int i17, C9691yw c9691yw, int[] iArr4) {
                        hb4 hb4Var = C9173l0.f51741k;
                        dc4 dc4Var = m94.f52503b;
                        i94 i94Var = new i94();
                        for (int i18 = 0; i18 < c9691yw.f60523a; i18++) {
                            i94Var.m50653g(new C9546v(i17, c9691yw, i18, c9658y, iArr4[i18]));
                        }
                        return i94Var.m50656j();
                    }
                }, new Comparator() { // from class: com.google.android.gms.internal.ads.l
                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(Object obj2, Object obj3) {
                        return ((C9546v) ((List) obj2).get(0)).compareTo((C9546v) ((List) obj3).get(0));
                    }
                });
            } else {
                pairM52088o = null;
            }
            if (pairM52088o != null) {
                c9211m0Arr[((Integer) pairM52088o.second).intValue()] = (C9211m0) pairM52088o.first;
            } else if (pairM52088o2 != null) {
                c9211m0Arr[((Integer) pairM52088o2.second).intValue()] = (C9211m0) pairM52088o2.first;
            }
        } else {
            i10 = 0;
        }
        if (m52087n(c9211m0Arr, 3) == null) {
            int i17 = c9658y.f51857w.f50606a;
            if (!c9658y.f51827B || (context = this.f51742c) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                languageTag = null;
            } else {
                String str3 = m93.f52494a;
                languageTag = locale.toLanguageTag();
            }
            Pair pairM52088o3 = m52088o(3, c9361q0, iArr, new InterfaceC8802b0() { // from class: com.google.android.gms.internal.ads.q
                @Override // com.google.android.gms.internal.ads.InterfaceC8802b0
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List mo46750a(int i18, C9691yw c9691yw, int[] iArr4) {
                    hb4 hb4Var = C9173l0.f51741k;
                    dc4 dc4Var = m94.f52503b;
                    i94 i94Var = new i94();
                    for (int i19 = 0; i19 < c9691yw.f60523a; i19++) {
                        i94Var.m50653g(new C8765a0(i18, c9691yw, i19, c9658y, iArr4[i19], str, languageTag));
                    }
                    return i94Var.m50656j();
                }
            }, new Comparator() { // from class: com.google.android.gms.internal.ads.m
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj2, Object obj3) {
                    return ((C8765a0) ((List) obj2).get(0)).m45882b((C8765a0) ((List) obj3).get(0));
                }
            });
            if (pairM52088o3 != null) {
                c9211m0Arr[((Integer) pairM52088o3.second).intValue()] = (C9211m0) pairM52088o3.first;
            }
        }
        int i18 = c9658y.f51857w.f50606a;
        v94 v94Var = new v94();
        for (int i19 = i10; i19 < 2; i19++) {
            C9211m0 c9211m0 = c9211m0Arr[i19];
            if (c9211m0 != null && !c9658y.m58043a(i19)) {
                w94 w94Var = c9658y.f51834I;
                C9691yw c9691yw = c9211m0.f52346a;
                if (!w94Var.contains(Integer.valueOf(c9691yw.f60525c))) {
                    v94Var.m56890g(c9691yw.f60524b);
                    int i20 = i10;
                    while (true) {
                        int[] iArr4 = c9211m0.f52347b;
                        if (i20 < iArr4.length) {
                            String str4 = c9691yw.m58391a(iArr4[i20]).f52279n;
                            if (str4 != null) {
                                v94Var.m56890g(str4);
                            }
                            i20++;
                        }
                    }
                }
            }
        }
        w94 w94VarM56892i = v94Var.m56892i();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i21 = i10; i21 < 2; i21++) {
            if (c9361q0.m54502a(i21) == 5) {
                n06 n06VarM54503b = c9361q0.m54503b(i21);
                for (int i22 = i10; i22 < n06VarM54503b.f53060a; i22++) {
                    C9691yw c9691ywM53225a = n06VarM54503b.m53225a(i22);
                    arrayList.add(c9691ywM53225a);
                    int[] iArr5 = (int[]) iArr[i21][i22].clone();
                    for (int i23 = i10; i23 < iArr5.length; i23++) {
                        String str5 = c9691ywM53225a.m58391a(i23).f52279n;
                        if (str5 != null && !w94VarM56892i.contains(str5)) {
                            iArr5[i23] = 128;
                        }
                    }
                    arrayList2.add(iArr5);
                }
            }
        }
        int i24 = 128;
        C9691yw[] c9691ywArr = new C9691yw[arrayList.size()];
        m93.m52682C(arrayList, c9691ywArr);
        n06 n06Var = new n06(c9691ywArr);
        int[][] iArr6 = new int[arrayList2.size()][];
        m93.m52682C(arrayList2, iArr6);
        int i25 = i10;
        while (i25 < 2) {
            if (c9361q0.m54502a(i25) == 5) {
                C9211m0 c9211m0M52094y = m52094y(5, n06Var, iArr6, c9658y);
                c9211m0Arr[i25] = c9211m0M52094y;
                if (c9211m0M52094y == null) {
                    break;
                }
                i11 = i24;
                Arrays.fill(iArr6[n06Var.m53226b(c9211m0M52094y.f52346a)], i11);
            } else {
                i11 = i24;
            }
            i25++;
            i24 = i11;
        }
        for (int i26 = i10; i26 < 2; i26++) {
            int iM54502a = c9361q0.m54502a(i26);
            if (iM54502a != 2 && iM54502a != 1) {
                if (iM54502a != 3 && iM54502a != 4 && iM54502a != 5 && c9211m0Arr[i26] == null) {
                    c9211m0Arr[i26] = m52094y(iM54502a, c9361q0.m54503b(i26), iArr[i26], c9658y);
                }
            }
        }
        m52083A(c9361q0, this.f51744e, c9211m0Arr);
        m52085C(c9361q0, this.f51744e, c9211m0Arr);
        m52086m(c9361q0, this.f51744e, c9211m0Arr);
        C8949f c8949f = this.f51749j;
        InterfaceC8914e1 interfaceC8914e1M56386k = m56386k();
        m94 m94VarM49526a = C8987g.m49526a(c9211m0Arr);
        InterfaceC9248n0[] interfaceC9248n0Arr = new InterfaceC9248n0[2];
        for (int i27 = i10; i27 < 2; i27++) {
            C9211m0 c9211m1 = c9211m0Arr[i27];
            if (c9211m1 != null && (length = (iArr3 = c9211m1.f52347b).length) != 0) {
                C9691yw c9691yw2 = c9211m1.f52346a;
                interfaceC9248n0Arr[i27] = length == 1 ? new C9286o0(c9691yw2, iArr3[i10], 0, 0, null) : c8949f.m48999a(c9691yw2, iArr3, 0, interfaceC8914e1M56386k, (m94) m94VarM49526a.get(i27));
            }
        }
        ln5[] ln5VarArr = new ln5[2];
        for (int i28 = i10; i28 < 2; i28++) {
            ln5VarArr[i28] = (this.f51744e.m58043a(i28) || this.f51744e.f51834I.contains(Integer.valueOf(c9361q0.m54502a(i28))) || (c9361q0.m54502a(i28) != -2 && interfaceC9248n0Arr[i28] == null)) ? null : ln5.f52093b;
        }
        C9658y c9658y2 = this.f51744e;
        boolean z11 = c9658y2.f60017V;
        int i29 = c9658y2.f51857w.f50606a;
        return Pair.create(ln5VarArr, interfaceC9248n0Arr);
    }

    /* JADX INFO: renamed from: p */
    public final C9658y m52102p() {
        return this.f51743d;
    }

    /* JADX INFO: renamed from: q */
    public final void m52103q(C9621x c9621x) {
        C9658y c9658y = new C9658y(c9621x, null);
        boolean zEquals = this.f51743d.equals(c9658y);
        this.f51743d = c9658y;
        if (zEquals) {
            return;
        }
        if (c9658y.f60015T && this.f51742c == null) {
            t82.m56035c("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        m56385j(c9658y);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: u */
    public final /* synthetic */ boolean m52105u(C9658y c9658y, lv5 lv5Var) {
        Boolean bool;
        int i10;
        C8841c2 c8841c2;
        C8841c2 c8841c3;
        if (!c9658y.f60015T || (((bool = this.f51748i) != null && bool.booleanValue()) || (i10 = lv5Var.f52256I) == -1 || i10 <= 2)) {
            return true;
        }
        String str = lv5Var.f52281p;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        if (Build.VERSION.SDK_INT >= 32 || (c8841c3 = this.f51746g) == null || !c8841c3.m47556b()) {
                            return true;
                        }
                    }
                    break;
                case 187078296:
                    if (str.equals("audio/ac3")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            break;
                        }
                        return true;
                    }
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            break;
                        }
                        return true;
                    }
                    break;
                case 1504578661:
                    if (str.equals("audio/eac3")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            break;
                        }
                        return true;
                    }
                    break;
            }
        }
        return Build.VERSION.SDK_INT >= 32 && (c8841c2 = this.f51746g) != null && c8841c2.m47556b() && c8841c2.m47557c() && this.f51746g.m47558d() && this.f51746g.m47559e(this.f51747h, lv5Var);
    }

    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final void m52104t() {
        C8841c2 c8841c2;
        if (!this.f51744e.f60015T || Build.VERSION.SDK_INT < 32 || (c8841c2 = this.f51746g) == null || !c8841c2.m47556b()) {
            return;
        }
        m56385j(null);
    }
}
