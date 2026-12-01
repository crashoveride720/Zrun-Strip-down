package p357h1;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p039c1.AbstractC2085b;
import p039c1.C2086c;
import p039c1.C2087d;
import p342g1.AbstractC13809c;
import p342g1.AbstractC13810d;
import p342g1.AbstractC13812f;
import p342g1.C13807a;
import p342g1.C13811e;

/* JADX INFO: renamed from: h1.m */
/* JADX INFO: loaded from: classes.dex */
public class C14099m {

    /* JADX INFO: renamed from: B */
    public HashMap<String, AbstractC13812f> f77831B;

    /* JADX INFO: renamed from: C */
    public HashMap<String, AbstractC13810d> f77832C;

    /* JADX INFO: renamed from: D */
    public HashMap<String, AbstractC13809c> f77833D;

    /* JADX INFO: renamed from: E */
    public C14097k[] f77834E;

    /* JADX INFO: renamed from: F */
    public int f77835F;

    /* JADX INFO: renamed from: G */
    public int f77836G;

    /* JADX INFO: renamed from: H */
    public View f77837H;

    /* JADX INFO: renamed from: I */
    public int f77838I;

    /* JADX INFO: renamed from: J */
    public float f77839J;

    /* JADX INFO: renamed from: K */
    public Interpolator f77840K;

    /* JADX INFO: renamed from: L */
    public boolean f77841L;

    /* JADX INFO: renamed from: b */
    public View f77843b;

    /* JADX INFO: renamed from: c */
    public int f77844c;

    /* JADX INFO: renamed from: e */
    public String f77846e;

    /* JADX INFO: renamed from: k */
    public AbstractC2085b[] f77852k;

    /* JADX INFO: renamed from: l */
    public AbstractC2085b f77853l;

    /* JADX INFO: renamed from: p */
    public float f77857p;

    /* JADX INFO: renamed from: q */
    public float f77858q;

    /* JADX INFO: renamed from: r */
    public int[] f77859r;

    /* JADX INFO: renamed from: s */
    public double[] f77860s;

    /* JADX INFO: renamed from: t */
    public double[] f77861t;

    /* JADX INFO: renamed from: u */
    public String[] f77862u;

    /* JADX INFO: renamed from: v */
    public int[] f77863v;

    /* JADX INFO: renamed from: a */
    public Rect f77842a = new Rect();

    /* JADX INFO: renamed from: d */
    public boolean f77845d = false;

    /* JADX INFO: renamed from: f */
    public int f77847f = -1;

    /* JADX INFO: renamed from: g */
    public C14102p f77848g = new C14102p();

    /* JADX INFO: renamed from: h */
    public C14102p f77849h = new C14102p();

    /* JADX INFO: renamed from: i */
    public C14098l f77850i = new C14098l();

    /* JADX INFO: renamed from: j */
    public C14098l f77851j = new C14098l();

    /* JADX INFO: renamed from: m */
    public float f77854m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f77855n = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: o */
    public float f77856o = 1.0f;

    /* JADX INFO: renamed from: w */
    public int f77864w = 4;

    /* JADX INFO: renamed from: x */
    public float[] f77865x = new float[4];

    /* JADX INFO: renamed from: y */
    public ArrayList<C14102p> f77866y = new ArrayList<>();

    /* JADX INFO: renamed from: z */
    public float[] f77867z = new float[1];

    /* JADX INFO: renamed from: A */
    public ArrayList<AbstractC14090d> f77830A = new ArrayList<>();

    /* JADX INFO: renamed from: h1.m$a */
    public class a implements Interpolator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2086c f77868a;

        public a(C2086c c2086c) {
            this.f77868a = c2086c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f77868a.mo8977a(f10);
        }
    }

    public C14099m(View view) {
        int i10 = AbstractC14090d.f77698f;
        this.f77835F = i10;
        this.f77836G = i10;
        this.f77837H = null;
        this.f77838I = i10;
        this.f77839J = Float.NaN;
        this.f77840K = null;
        this.f77841L = false;
        m74238E(view);
    }

    /* JADX INFO: renamed from: p */
    public static Interpolator m74233p(Context context, int i10, String str, int i11) {
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, i11);
        }
        if (i10 == -1) {
            return new a(C2086c.m8976c(str));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    /* JADX INFO: renamed from: A */
    public void m74234A(int i10) {
        this.f77835F = i10;
    }

    /* JADX INFO: renamed from: B */
    public void m74235B(View view) {
        C14102p c14102p = this.f77848g;
        c14102p.f77876c = LlmConfig.TEMPERATURE_MIN;
        c14102p.f77877d = LlmConfig.TEMPERATURE_MIN;
        c14102p.m74290u(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f77850i.m74232m(view);
    }

    /* JADX INFO: renamed from: C */
    public void m74236C(Rect rect, C0724d c0724d, int i10, int i11) {
        C14099m c14099m;
        Rect rect2;
        int i12 = c0724d.f3461e;
        if (i12 != 0) {
            c14099m = this;
            rect2 = rect;
            c14099m.m74263x(rect2, this.f77842a, i12, i10, i11);
        } else {
            c14099m = this;
            rect2 = rect;
        }
        C14102p c14102p = c14099m.f77848g;
        c14102p.f77876c = LlmConfig.TEMPERATURE_MIN;
        c14102p.f77877d = LlmConfig.TEMPERATURE_MIN;
        m74261v(c14102p);
        c14099m.f77848g.m74290u(rect2.left, rect2.top, rect2.width(), rect2.height());
        C0724d.a aVarM3620z = c0724d.m3620z(c14099m.f77844c);
        c14099m.f77848g.m74274a(aVarM3620z);
        c14099m.f77854m = aVarM3620z.f3468d.f3562g;
        c14099m.f77850i.m74231l(rect2, c0724d, i12, c14099m.f77844c);
        c14099m.f77836G = aVarM3620z.f3470f.f3584i;
        C0724d.c cVar = aVarM3620z.f3468d;
        c14099m.f77838I = cVar.f3566k;
        c14099m.f77839J = cVar.f3565j;
        Context context = c14099m.f77843b.getContext();
        C0724d.c cVar2 = aVarM3620z.f3468d;
        c14099m.f77840K = m74233p(context, cVar2.f3568m, cVar2.f3567l, cVar2.f3569n);
    }

    /* JADX INFO: renamed from: D */
    public void m74237D(C13811e c13811e, View view, int i10, int i11, int i12) {
        C14102p c14102p = this.f77848g;
        c14102p.f77876c = LlmConfig.TEMPERATURE_MIN;
        c14102p.f77877d = LlmConfig.TEMPERATURE_MIN;
        Rect rect = new Rect();
        if (i10 == 1) {
            int i13 = c13811e.f76771b + c13811e.f76773d;
            rect.left = ((c13811e.f76772c + c13811e.f76774e) - c13811e.m73285b()) / 2;
            rect.top = i11 - ((i13 + c13811e.m73284a()) / 2);
            rect.right = rect.left + c13811e.m73285b();
            rect.bottom = rect.top + c13811e.m73284a();
        } else if (i10 == 2) {
            int i14 = c13811e.f76771b + c13811e.f76773d;
            rect.left = i12 - (((c13811e.f76772c + c13811e.f76774e) + c13811e.m73285b()) / 2);
            rect.top = (i14 - c13811e.m73284a()) / 2;
            rect.right = rect.left + c13811e.m73285b();
            rect.bottom = rect.top + c13811e.m73284a();
        }
        this.f77848g.m74290u(rect.left, rect.top, rect.width(), rect.height());
        this.f77850i.m74230h(rect, view, i10, c13811e.f76770a);
    }

    /* JADX INFO: renamed from: E */
    public void m74238E(View view) {
        this.f77843b = view;
        this.f77844c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C0718b) {
            this.f77846e = ((ConstraintLayout.C0718b) layoutParams).m3528a();
        }
    }

    /* JADX INFO: renamed from: F */
    public void m74239F(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        String[] strArr;
        C0721a c0721a;
        AbstractC13812f abstractC13812fM73287h;
        C0721a c0721a2;
        Integer num;
        AbstractC13810d abstractC13810dM73280f;
        C0721a c0721a3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i12 = this.f77835F;
        if (i12 != AbstractC14090d.f77698f) {
            this.f77848g.f77884k = i12;
        }
        this.f77850i.m74228f(this.f77851j, hashSet2);
        ArrayList<AbstractC14090d> arrayList2 = this.f77830A;
        if (arrayList2 != null) {
            arrayList = null;
            for (AbstractC14090d abstractC14090d : arrayList2) {
                if (abstractC14090d instanceof C14094h) {
                    C14094h c14094h = (C14094h) abstractC14090d;
                    m74259t(new C14102p(i10, i11, c14094h, this.f77848g, this.f77849h));
                    int i13 = c14094h.f77758g;
                    if (i13 != AbstractC14090d.f77698f) {
                        this.f77847f = i13;
                    }
                } else if (abstractC14090d instanceof C14092f) {
                    abstractC14090d.mo74085d(hashSet3);
                } else if (abstractC14090d instanceof C14096j) {
                    abstractC14090d.mo74085d(hashSet);
                } else if (abstractC14090d instanceof C14097k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((C14097k) abstractC14090d);
                } else {
                    abstractC14090d.mo74088g(map);
                    abstractC14090d.mo74085d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        int i14 = 0;
        if (arrayList != null) {
            this.f77834E = (C14097k[]) arrayList.toArray(new C14097k[0]);
        }
        char c10 = 1;
        if (!hashSet2.isEmpty()) {
            this.f77832C = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(SystemInfoUtil.COMMA)[1];
                    for (AbstractC14090d abstractC14090d2 : this.f77830A) {
                        HashMap<String, C0721a> map2 = abstractC14090d2.f77703e;
                        if (map2 != null && (c0721a3 = map2.get(str2)) != null) {
                            sparseArray.append(abstractC14090d2.f77699a, c0721a3);
                        }
                    }
                    abstractC13810dM73280f = AbstractC13810d.m73279e(str, sparseArray);
                } else {
                    abstractC13810dM73280f = AbstractC13810d.m73280f(str);
                }
                if (abstractC13810dM73280f != null) {
                    abstractC13810dM73280f.m9009c(str);
                    this.f77832C.put(str, abstractC13810dM73280f);
                }
            }
            ArrayList<AbstractC14090d> arrayList3 = this.f77830A;
            if (arrayList3 != null) {
                for (AbstractC14090d abstractC14090d3 : arrayList3) {
                    if (abstractC14090d3 instanceof C14091e) {
                        abstractC14090d3.mo74082a(this.f77832C);
                    }
                }
            }
            this.f77850i.m74223a(this.f77832C, 0);
            this.f77851j.m74223a(this.f77832C, 100);
            for (String str3 : this.f77832C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                AbstractC13810d abstractC13810d = this.f77832C.get(str3);
                if (abstractC13810d != null) {
                    abstractC13810d.mo9010d(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f77831B == null) {
                this.f77831B = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.f77831B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(SystemInfoUtil.COMMA)[1];
                        for (AbstractC14090d abstractC14090d4 : this.f77830A) {
                            HashMap<String, C0721a> map3 = abstractC14090d4.f77703e;
                            if (map3 != null && (c0721a2 = map3.get(str5)) != null) {
                                sparseArray2.append(abstractC14090d4.f77699a, c0721a2);
                            }
                        }
                        abstractC13812fM73287h = AbstractC13812f.m73286g(str4, sparseArray2);
                    } else {
                        abstractC13812fM73287h = AbstractC13812f.m73287h(str4, j10);
                    }
                    if (abstractC13812fM73287h != null) {
                        abstractC13812fM73287h.m9026d(str4);
                        this.f77831B.put(str4, abstractC13812fM73287h);
                    }
                }
            }
            ArrayList<AbstractC14090d> arrayList4 = this.f77830A;
            if (arrayList4 != null) {
                for (AbstractC14090d abstractC14090d5 : arrayList4) {
                    if (abstractC14090d5 instanceof C14096j) {
                        ((C14096j) abstractC14090d5).m74204Q(this.f77831B);
                    }
                }
            }
            for (String str6 : this.f77831B.keySet()) {
                this.f77831B.get(str6).mo9027e(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.f77866y.size();
        int i15 = size + 2;
        C14102p[] c14102pArr = new C14102p[i15];
        c14102pArr[0] = this.f77848g;
        c14102pArr[size + 1] = this.f77849h;
        if (this.f77866y.size() > 0 && this.f77847f == -1) {
            this.f77847f = 0;
        }
        Iterator<C14102p> it = this.f77866y.iterator();
        int i16 = 1;
        while (it.hasNext()) {
            c14102pArr[i16] = it.next();
            i16++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f77849h.f77888o.keySet()) {
            if (this.f77848g.f77888o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f77862u = strArr2;
        this.f77863v = new int[strArr2.length];
        int i17 = 0;
        while (true) {
            strArr = this.f77862u;
            if (i17 >= strArr.length) {
                break;
            }
            String str8 = strArr[i17];
            this.f77863v[i17] = 0;
            for (int i18 = 0; i18 < i15; i18++) {
                if (c14102pArr[i18].f77888o.containsKey(str8) && (c0721a = c14102pArr[i18].f77888o.get(str8)) != null) {
                    int[] iArr = this.f77863v;
                    iArr[i17] = iArr[i17] + c0721a.m3546h();
                    break;
                }
            }
            i17++;
        }
        boolean z10 = c14102pArr[0].f77884k != AbstractC14090d.f77698f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i19 = 1; i19 < i15; i19++) {
            c14102pArr[i19].m74277d(c14102pArr[i19 - 1], zArr, this.f77862u, z10);
        }
        int i20 = 0;
        for (int i21 = 1; i21 < length; i21++) {
            if (zArr[i21]) {
                i20++;
            }
        }
        this.f77859r = new int[i20];
        int i22 = 2;
        int iMax = Math.max(2, i20);
        this.f77860s = new double[iMax];
        this.f77861t = new double[iMax];
        int i23 = 0;
        for (int i24 = 1; i24 < length; i24++) {
            if (zArr[i24]) {
                this.f77859r[i23] = i24;
                i23++;
            }
        }
        int[] iArr2 = {i15, this.f77859r.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i15];
        for (int i25 = 0; i25 < i15; i25++) {
            c14102pArr[i25].m74278e(dArr[i25], this.f77859r);
            dArr2[i25] = c14102pArr[i25].f77876c;
        }
        int i26 = 0;
        while (true) {
            int[] iArr3 = this.f77859r;
            if (i26 >= iArr3.length) {
                break;
            }
            if (iArr3[i26] < C14102p.f77873t.length) {
                String str9 = C14102p.f77873t[this.f77859r[i26]] + " [";
                for (int i27 = 0; i27 < i15; i27++) {
                    str9 = str9 + dArr[i27][i26];
                }
            }
            i26++;
        }
        this.f77852k = new AbstractC2085b[this.f77862u.length + 1];
        int i28 = 0;
        while (true) {
            String[] strArr3 = this.f77862u;
            if (i28 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i28];
            int i29 = i14;
            int i30 = i29;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i29 < i15) {
                char c11 = c10;
                if (c14102pArr[i29].m74284n(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i15];
                        int[] iArr4 = new int[i22];
                        iArr4[c11] = c14102pArr[i29].m74282l(str10);
                        iArr4[i14] = i15;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    }
                    C14102p c14102p = c14102pArr[i29];
                    dArr3[i30] = c14102p.f77876c;
                    c14102p.m74281h(str10, dArr4[i30], 0);
                    i30++;
                }
                i29++;
                c10 = c11;
                c14102pArr = c14102pArr;
                i22 = 2;
                i14 = 0;
            }
            i28++;
            this.f77852k[i28] = AbstractC2085b.m8974a(this.f77847f, Arrays.copyOf(dArr3, i30), (double[][]) Arrays.copyOf(dArr4, i30));
            c10 = c10;
            c14102pArr = c14102pArr;
            i22 = 2;
            i14 = 0;
        }
        C14102p[] c14102pArr2 = c14102pArr;
        char c12 = c10;
        this.f77852k[0] = AbstractC2085b.m8974a(this.f77847f, dArr2, dArr);
        if (c14102pArr2[0].f77884k != AbstractC14090d.f77698f) {
            int[] iArr5 = new int[i15];
            double[] dArr5 = new double[i15];
            int[] iArr6 = new int[2];
            iArr6[c12] = 2;
            iArr6[0] = i15;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i31 = 0; i31 < i15; i31++) {
                C14102p c14102p2 = c14102pArr2[i31];
                iArr5[i31] = c14102p2.f77884k;
                dArr5[i31] = c14102p2.f77876c;
                double[] dArr7 = dArr6[i31];
                dArr7[0] = c14102p2.f77878e;
                dArr7[c12] = c14102p2.f77879f;
            }
            this.f77853l = AbstractC2085b.m8975b(iArr5, dArr5, dArr6);
        }
        this.f77833D = new HashMap<>();
        if (this.f77830A != null) {
            float fM74257r = Float.NaN;
            for (String str11 : hashSet3) {
                AbstractC13809c abstractC13809cM73276h = AbstractC13809c.m73276h(str11);
                if (abstractC13809cM73276h != null) {
                    if (abstractC13809cM73276h.m8989g() && Float.isNaN(fM74257r)) {
                        fM74257r = m74257r();
                    }
                    abstractC13809cM73276h.m8987e(str11);
                    this.f77833D.put(str11, abstractC13809cM73276h);
                }
            }
            for (AbstractC14090d abstractC14090d6 : this.f77830A) {
                if (abstractC14090d6 instanceof C14092f) {
                    ((C14092f) abstractC14090d6).m74160U(this.f77833D);
                }
            }
            Iterator<AbstractC13809c> it2 = this.f77833D.values().iterator();
            while (it2.hasNext()) {
                it2.next().m8988f(fM74257r);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public void m74240G(C14099m c14099m) {
        this.f77848g.m74293x(c14099m, c14099m.f77848g);
        this.f77849h.m74293x(c14099m, c14099m.f77849h);
    }

    /* JADX INFO: renamed from: a */
    public void m74241a(AbstractC14090d abstractC14090d) {
        this.f77830A.add(abstractC14090d);
    }

    /* JADX INFO: renamed from: b */
    public void m74242b(ArrayList<AbstractC14090d> arrayList) {
        this.f77830A.addAll(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public int m74243c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrMo8962g = this.f77852k[0].mo8962g();
        if (iArr != null) {
            Iterator<C14102p> it = this.f77866y.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                iArr[i10] = it.next().f77889p;
                i10++;
            }
        }
        int i11 = 0;
        for (int i12 = 0; i12 < dArrMo8962g.length; i12++) {
            this.f77852k[0].mo8959d(dArrMo8962g[i12], this.f77860s);
            this.f77848g.m74279f(dArrMo8962g[i12], this.f77859r, this.f77860s, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    /* JADX INFO: renamed from: d */
    public void m74244d(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap<String, AbstractC13810d> map = this.f77832C;
        AbstractC13810d abstractC13810d = map == null ? null : map.get("translationX");
        HashMap<String, AbstractC13810d> map2 = this.f77832C;
        AbstractC13810d abstractC13810d2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, AbstractC13809c> map3 = this.f77833D;
        AbstractC13809c abstractC13809c = map3 == null ? null : map3.get("translationX");
        HashMap<String, AbstractC13809c> map4 = this.f77833D;
        AbstractC13809c abstractC13809c2 = map4 != null ? map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.f77856o;
            float f13 = LlmConfig.TEMPERATURE_MIN;
            if (f12 != f10) {
                float f14 = this.f77855n;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dMo8977a = fMin;
            C2086c c2086c = this.f77848g.f77874a;
            float f15 = Float.NaN;
            for (C14102p c14102p : this.f77866y) {
                C2086c c2086c2 = c14102p.f77874a;
                if (c2086c2 != null) {
                    float f16 = c14102p.f77876c;
                    if (f16 < fMin) {
                        f13 = f16;
                        c2086c = c2086c2;
                    } else if (Float.isNaN(f15)) {
                        f15 = c14102p.f77876c;
                    }
                }
            }
            if (c2086c != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                float f17 = f15 - f13;
                dMo8977a = (((float) c2086c.mo8977a((fMin - f13) / f17)) * f17) + f13;
            }
            this.f77852k[0].mo8959d(dMo8977a, this.f77860s);
            AbstractC2085b abstractC2085b = this.f77853l;
            if (abstractC2085b != null) {
                double[] dArr = this.f77860s;
                if (dArr.length > 0) {
                    abstractC2085b.mo8959d(dMo8977a, dArr);
                }
            }
            int i13 = i12 * 2;
            this.f77848g.m74279f(dMo8977a, this.f77859r, this.f77860s, fArr, i13);
            if (abstractC13809c != null) {
                fArr[i13] = fArr[i13] + abstractC13809c.m8983a(fMin);
            } else if (abstractC13810d != null) {
                fArr[i13] = fArr[i13] + abstractC13810d.m9007a(fMin);
            }
            if (abstractC13809c2 != null) {
                int i14 = i13 + 1;
                fArr[i14] = fArr[i14] + abstractC13809c2.m8983a(fMin);
            } else if (abstractC13810d2 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + abstractC13810d2.m9007a(fMin);
            }
            i12++;
            i11 = i10;
            f10 = 1.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m74245e(float f10, float[] fArr, int i10) {
        this.f77852k[0].mo8959d(m74247g(f10, null), this.f77860s);
        this.f77848g.m74283m(this.f77859r, this.f77860s, fArr, i10);
    }

    /* JADX INFO: renamed from: f */
    public void m74246f(boolean z10) {
        if (!"button".equals(C14087a.m74077d(this.f77843b)) || this.f77834E == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            C14097k[] c14097kArr = this.f77834E;
            if (i10 >= c14097kArr.length) {
                return;
            }
            c14097kArr[i10].m74218u(z10 ? -100.0f : 100.0f, this.f77843b);
            i10++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final float m74247g(float f10, float[] fArr) {
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f77856o;
            if (f12 != 1.0d) {
                float f13 = this.f77855n;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        C2086c c2086c = this.f77848g.f77874a;
        float f14 = Float.NaN;
        for (C14102p c14102p : this.f77866y) {
            C2086c c2086c2 = c14102p.f77874a;
            if (c2086c2 != null) {
                float f15 = c14102p.f77876c;
                if (f15 < f10) {
                    c2086c = c2086c2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = c14102p.f77876c;
                }
            }
        }
        if (c2086c != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) c2086c.mo8977a(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) c2086c.mo8978b(d10);
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: h */
    public int m74248h() {
        return this.f77848g.f77885l;
    }

    /* JADX INFO: renamed from: i */
    public void m74249i(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f77852k[0].mo8959d(d10, dArr);
        this.f77852k[0].mo8961f(d10, dArr2);
        Arrays.fill(fArr2, LlmConfig.TEMPERATURE_MIN);
        this.f77848g.m74280g(d10, this.f77859r, dArr, fArr, dArr2, fArr2);
    }

    /* JADX INFO: renamed from: j */
    public float m74250j() {
        return this.f77857p;
    }

    /* JADX INFO: renamed from: k */
    public float m74251k() {
        return this.f77858q;
    }

    /* JADX INFO: renamed from: l */
    public void m74252l(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float fM74247g = m74247g(f10, this.f77867z);
        AbstractC2085b[] abstractC2085bArr = this.f77852k;
        int i10 = 0;
        if (abstractC2085bArr == null) {
            C14102p c14102p = this.f77849h;
            float f13 = c14102p.f77878e;
            C14102p c14102p2 = this.f77848g;
            float f14 = f13 - c14102p2.f77878e;
            float f15 = c14102p.f77879f - c14102p2.f77879f;
            float f16 = (c14102p.f77880g - c14102p2.f77880g) + f14;
            float f17 = (c14102p.f77881h - c14102p2.f77881h) + f15;
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            return;
        }
        double d10 = fM74247g;
        abstractC2085bArr[0].mo8961f(d10, this.f77861t);
        this.f77852k[0].mo8959d(d10, this.f77860s);
        float f18 = this.f77867z[0];
        while (true) {
            dArr = this.f77861t;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        AbstractC2085b abstractC2085b = this.f77853l;
        if (abstractC2085b == null) {
            this.f77848g.m74291v(f11, f12, fArr, this.f77859r, dArr, this.f77860s);
            return;
        }
        double[] dArr2 = this.f77860s;
        if (dArr2.length > 0) {
            abstractC2085b.mo8959d(d10, dArr2);
            this.f77853l.mo8961f(d10, this.f77861t);
            this.f77848g.m74291v(f11, f12, fArr, this.f77859r, this.f77861t, this.f77860s);
        }
    }

    /* JADX INFO: renamed from: m */
    public int m74253m() {
        int iMax = this.f77848g.f77875b;
        Iterator<C14102p> it = this.f77866y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f77875b);
        }
        return Math.max(iMax, this.f77849h.f77875b);
    }

    /* JADX INFO: renamed from: n */
    public float m74254n() {
        return this.f77849h.f77878e;
    }

    /* JADX INFO: renamed from: o */
    public float m74255o() {
        return this.f77849h.f77879f;
    }

    /* JADX INFO: renamed from: q */
    public C14102p m74256q(int i10) {
        return this.f77866y.get(i10);
    }

    /* JADX INFO: renamed from: r */
    public final float m74257r() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = LlmConfig.TEMPERATURE_MIN;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dMo8977a = f11;
            C2086c c2086c = this.f77848g.f77874a;
            float f12 = Float.NaN;
            float f13 = LlmConfig.TEMPERATURE_MIN;
            for (C14102p c14102p : this.f77866y) {
                C2086c c2086c2 = c14102p.f77874a;
                if (c2086c2 != null) {
                    float f14 = c14102p.f77876c;
                    if (f14 < f11) {
                        c2086c = c2086c2;
                        f13 = f14;
                    } else if (Float.isNaN(f12)) {
                        f12 = c14102p.f77876c;
                    }
                }
            }
            if (c2086c != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f15 = f12 - f13;
                dMo8977a = (((float) c2086c.mo8977a((f11 - f13) / f15)) * f15) + f13;
            }
            double d12 = dMo8977a;
            this.f77852k[0].mo8959d(d12, this.f77860s);
            int i11 = i10;
            this.f77848g.m74279f(d12, this.f77859r, this.f77860s, fArr, 0);
            if (i11 > 0) {
                fHypot += (float) Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0]));
            }
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i11 + 1;
        }
        return fHypot;
    }

    /* JADX INFO: renamed from: s */
    public View m74258s() {
        return this.f77843b;
    }

    /* JADX INFO: renamed from: t */
    public final void m74259t(C14102p c14102p) {
        int iBinarySearch = Collections.binarySearch(this.f77866y, c14102p);
        if (iBinarySearch == 0) {
            Log.e("MotionController", " KeyPath position \"" + c14102p.f77877d + "\" outside of range");
        }
        this.f77866y.add((-iBinarySearch) - 1, c14102p);
    }

    public String toString() {
        return " start: x: " + this.f77848g.f77878e + " y: " + this.f77848g.f77879f + " end: x: " + this.f77849h.f77878e + " y: " + this.f77849h.f77879f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m74260u(View view, float f10, long j10, C2087d c2087d) {
        AbstractC13812f.d dVar;
        boolean zM73291j;
        View view2;
        View view3;
        float f11;
        double d10;
        View view4 = view;
        float fM74247g = m74247g(f10, null);
        int i10 = this.f77838I;
        if (i10 != AbstractC14090d.f77698f) {
            float f12 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fM74247g / f12)) * f12;
            float f13 = (fM74247g % f12) / f12;
            if (!Float.isNaN(this.f77839J)) {
                f13 = (f13 + this.f77839J) % 1.0f;
            }
            Interpolator interpolator = this.f77840K;
            fM74247g = ((interpolator != null ? interpolator.getInterpolation(f13) : ((double) f13) > 0.5d ? 1.0f : LlmConfig.TEMPERATURE_MIN) * f12) + fFloor;
        }
        HashMap<String, AbstractC13810d> map = this.f77832C;
        if (map != null) {
            Iterator<AbstractC13810d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().mo73281g(view4, fM74247g);
            }
        }
        HashMap<String, AbstractC13812f> map2 = this.f77831B;
        if (map2 != null) {
            AbstractC13812f.d dVar2 = null;
            boolean zMo73289i = false;
            for (AbstractC13812f abstractC13812f : map2.values()) {
                if (abstractC13812f instanceof AbstractC13812f.d) {
                    dVar2 = (AbstractC13812f.d) abstractC13812f;
                } else {
                    zMo73289i |= abstractC13812f.mo73289i(view4, fM74247g, j10, c2087d);
                    view4 = view;
                }
            }
            zM73291j = zMo73289i;
            dVar = dVar2;
        } else {
            dVar = null;
            zM73291j = false;
        }
        AbstractC2085b[] abstractC2085bArr = this.f77852k;
        if (abstractC2085bArr != null) {
            double d11 = fM74247g;
            abstractC2085bArr[0].mo8959d(d11, this.f77860s);
            this.f77852k[0].mo8961f(d11, this.f77861t);
            AbstractC2085b abstractC2085b = this.f77853l;
            if (abstractC2085b != null) {
                double[] dArr = this.f77860s;
                if (dArr.length > 0) {
                    abstractC2085b.mo8959d(d11, dArr);
                    this.f77853l.mo8961f(d11, this.f77861t);
                }
            }
            if (this.f77841L) {
                view3 = view;
                f11 = LlmConfig.TEMPERATURE_MIN;
                d10 = d11;
            } else {
                C14102p c14102p = this.f77848g;
                int[] iArr = this.f77859r;
                double[] dArr2 = this.f77860s;
                double[] dArr3 = this.f77861t;
                boolean z10 = this.f77845d;
                float f14 = fM74247g;
                d10 = d11;
                f11 = LlmConfig.TEMPERATURE_MIN;
                c14102p.m74292w(f14, view, iArr, dArr2, dArr3, null, z10);
                fM74247g = f14;
                view3 = view;
                this.f77845d = false;
            }
            if (this.f77836G != AbstractC14090d.f77698f) {
                if (this.f77837H == null) {
                    this.f77837H = ((View) view3.getParent()).findViewById(this.f77836G);
                }
                View view5 = this.f77837H;
                if (view5 != null) {
                    float top = (view5.getTop() + this.f77837H.getBottom()) / 2.0f;
                    float left = (this.f77837H.getLeft() + this.f77837H.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap<String, AbstractC13810d> map3 = this.f77832C;
            if (map3 != null) {
                for (AbstractC13810d abstractC13810d : map3.values()) {
                    if (abstractC13810d instanceof AbstractC13810d.d) {
                        double[] dArr4 = this.f77861t;
                        if (dArr4.length > 1) {
                            ((AbstractC13810d.d) abstractC13810d).m73283h(view3, fM74247g, dArr4[0], dArr4[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar != null) {
                double[] dArr5 = this.f77861t;
                view2 = view;
                float f15 = fM74247g;
                fM74247g = f15;
                zM73291j |= dVar.m73291j(view2, c2087d, f15, j10, dArr5[0], dArr5[1]);
            } else {
                view2 = view;
            }
            int i11 = 1;
            while (true) {
                AbstractC2085b[] abstractC2085bArr2 = this.f77852k;
                if (i11 >= abstractC2085bArr2.length) {
                    break;
                }
                abstractC2085bArr2[i11].mo8960e(d10, this.f77865x);
                C13807a.m73272b(this.f77848g.f77888o.get(this.f77862u[i11 - 1]), view2, this.f77865x);
                i11++;
            }
            C14098l c14098l = this.f77850i;
            if (c14098l.f77805b == 0) {
                if (fM74247g <= f11) {
                    view2.setVisibility(c14098l.f77806c);
                } else {
                    C14098l c14098l2 = this.f77851j;
                    if (fM74247g >= 1065353216) {
                        view2.setVisibility(c14098l2.f77806c);
                    } else if (c14098l2.f77806c != c14098l.f77806c) {
                        view2.setVisibility(0);
                    }
                }
            }
            if (this.f77834E != null) {
                int i12 = 0;
                while (true) {
                    C14097k[] c14097kArr = this.f77834E;
                    if (i12 >= c14097kArr.length) {
                        break;
                    }
                    c14097kArr[i12].m74218u(fM74247g, view2);
                    i12++;
                }
            }
        } else {
            view2 = view;
            C14102p c14102p2 = this.f77848g;
            float f16 = c14102p2.f77878e;
            C14102p c14102p3 = this.f77849h;
            float f17 = f16 + ((c14102p3.f77878e - f16) * fM74247g);
            float f18 = c14102p2.f77879f;
            float f19 = f18 + ((c14102p3.f77879f - f18) * fM74247g);
            float f20 = c14102p2.f77880g;
            float f21 = c14102p3.f77880g;
            float f22 = c14102p2.f77881h;
            float f23 = c14102p3.f77881h;
            float f24 = f17 + 0.5f;
            int i13 = (int) f24;
            float f25 = f19 + 0.5f;
            int i14 = (int) f25;
            int i15 = (int) (f24 + ((f21 - f20) * fM74247g) + f20);
            int i16 = (int) (f25 + ((f23 - f22) * fM74247g) + f22);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (f21 != f20 || f23 != f22 || this.f77845d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(i18, MemoryConstants.f12967GB));
                this.f77845d = false;
            }
            view2.layout(i13, i14, i15, i16);
        }
        HashMap<String, AbstractC13809c> map4 = this.f77833D;
        if (map4 != null) {
            for (AbstractC13809c abstractC13809c : map4.values()) {
                if (abstractC13809c instanceof AbstractC13809c.d) {
                    double[] dArr6 = this.f77861t;
                    ((AbstractC13809c.d) abstractC13809c).m73278j(view2, fM74247g, dArr6[0], dArr6[1]);
                } else {
                    abstractC13809c.mo73277i(view2, fM74247g);
                }
            }
        }
        return zM73291j;
    }

    /* JADX INFO: renamed from: v */
    public final void m74261v(C14102p c14102p) {
        c14102p.m74290u((int) this.f77843b.getX(), (int) this.f77843b.getY(), this.f77843b.getWidth(), this.f77843b.getHeight());
    }

    /* JADX INFO: renamed from: w */
    public void m74262w() {
        this.f77845d = true;
    }

    /* JADX INFO: renamed from: x */
    public void m74263x(Rect rect, Rect rect2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i12 - ((i13 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 2) {
            int i14 = rect.left + rect.right;
            rect2.left = i11 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i14 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 3) {
            int i15 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i15 / 2);
            rect2.top = i12 - ((i15 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = rect.left + rect.right;
        rect2.left = i11 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i16 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    /* JADX INFO: renamed from: y */
    public void m74264y(View view) {
        C14102p c14102p = this.f77848g;
        c14102p.f77876c = LlmConfig.TEMPERATURE_MIN;
        c14102p.f77877d = LlmConfig.TEMPERATURE_MIN;
        this.f77841L = true;
        c14102p.m74290u(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f77849h.m74290u(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f77850i.m74232m(view);
        this.f77851j.m74232m(view);
    }

    /* JADX INFO: renamed from: z */
    public void m74265z(Rect rect, C0724d c0724d, int i10, int i11) {
        C14099m c14099m;
        int i12 = c0724d.f3461e;
        if (i12 != 0) {
            c14099m = this;
            c14099m.m74263x(rect, this.f77842a, i12, i10, i11);
            rect = c14099m.f77842a;
        } else {
            c14099m = this;
        }
        C14102p c14102p = c14099m.f77849h;
        c14102p.f77876c = 1.0f;
        c14102p.f77877d = 1.0f;
        m74261v(c14102p);
        c14099m.f77849h.m74290u(rect.left, rect.top, rect.width(), rect.height());
        c14099m.f77849h.m74274a(c0724d.m3620z(c14099m.f77844c));
        c14099m.f77851j.m74231l(rect, c0724d, i12, c14099m.f77844c);
    }
}
