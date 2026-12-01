package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ze */
/* JADX INFO: loaded from: classes4.dex */
public final class C9710ze {

    /* JADX INFO: renamed from: a */
    public final String f61024a;

    /* JADX INFO: renamed from: b */
    public final String f61025b;

    /* JADX INFO: renamed from: c */
    public final boolean f61026c;

    /* JADX INFO: renamed from: d */
    public final long f61027d;

    /* JADX INFO: renamed from: e */
    public final long f61028e;

    /* JADX INFO: renamed from: f */
    public final C8966ff f61029f;

    /* JADX INFO: renamed from: g */
    public final String[] f61030g;

    /* JADX INFO: renamed from: h */
    public final String f61031h;

    /* JADX INFO: renamed from: i */
    public final String f61032i;

    /* JADX INFO: renamed from: j */
    public final C9710ze f61033j;

    /* JADX INFO: renamed from: k */
    public final HashMap f61034k;

    /* JADX INFO: renamed from: l */
    public final HashMap f61035l;

    /* JADX INFO: renamed from: m */
    public List f61036m;

    public C9710ze(String str, String str2, long j10, long j11, C8966ff c8966ff, String[] strArr, String str3, String str4, C9710ze c9710ze) {
        this.f61024a = str;
        this.f61025b = str2;
        this.f61032i = str4;
        this.f61029f = c8966ff;
        this.f61030g = strArr;
        this.f61026c = str2 != null;
        this.f61027d = j10;
        this.f61028e = j11;
        str3.getClass();
        this.f61031h = str3;
        this.f61033j = c9710ze;
        this.f61034k = new HashMap();
        this.f61035l = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C9710ze m58665a(String str) {
        return new C9710ze(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: b */
    public static C9710ze m58666b(String str, long j10, long j11, C8966ff c8966ff, String[] strArr, String str2, String str3, C9710ze c9710ze) {
        return new C9710ze(str, null, j10, j11, c8966ff, strArr, str2, str3, c9710ze);
    }

    /* JADX INFO: renamed from: l */
    public static SpannableStringBuilder m58667l(String str, Map map) {
        if (!map.containsKey(str)) {
            f71 f71Var = new f71();
            f71Var.m49071a(new SpannableStringBuilder());
            map.put(str, f71Var);
        }
        CharSequence charSequenceM49072b = ((f71) map.get(str)).m49072b();
        charSequenceM49072b.getClass();
        return (SpannableStringBuilder) charSequenceM49072b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m58668c(long j10) {
        long j11 = this.f61027d;
        if (j11 == -9223372036854775807L) {
            if (this.f61028e == -9223372036854775807L) {
                return true;
            }
            j11 = -9223372036854775807L;
        }
        if (j11 <= j10 && this.f61028e == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.f61028e) {
            return j11 <= j10 && j10 < this.f61028e;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m58669d(C9710ze c9710ze) {
        if (this.f61036m == null) {
            this.f61036m = new ArrayList();
        }
        this.f61036m.add(c9710ze);
    }

    /* JADX INFO: renamed from: e */
    public final C9710ze m58670e(int i10) {
        List list = this.f61036m;
        if (list != null) {
            return (C9710ze) list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: f */
    public final int m58671f() {
        List list = this.f61036m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: g */
    public final long[] m58672g() {
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        m58674i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = ((Long) it.next()).longValue();
            i10++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: h */
    public final List m58673h(long j10, Map map, Map map2, Map map3) {
        List arrayList = new ArrayList();
        String str = this.f61031h;
        m58675j(j10, str, arrayList);
        TreeMap treeMap = new TreeMap();
        m58676k(j10, false, str, treeMap);
        m58677m(j10, map, map2, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            String str2 = (String) map3.get(pair.second);
            if (str2 != null) {
                byte[] bArrDecode = Base64.decode(str2, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C8892df c8892df = (C8892df) map2.get(pair.first);
                c8892df.getClass();
                f71 f71Var = new f71();
                f71Var.m49073c(bitmapDecodeByteArray);
                f71Var.m49079i(c8892df.f45915b);
                f71Var.m49080j(0);
                f71Var.m49076f(c8892df.f45916c, 0);
                f71Var.m49077g(c8892df.f45918e);
                f71Var.m49083m(c8892df.f45919f);
                f71Var.m49084n(c8892df.f45920g);
                f71Var.m49085o(c8892df.f45923j);
                arrayList2.add(f71Var.m49088r());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C8892df c8892df2 = (C8892df) map2.get(entry.getKey());
            c8892df2.getClass();
            f71 f71Var2 = (f71) entry.getValue();
            CharSequence charSequenceM49072b = f71Var2.m49072b();
            charSequenceM49072b.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequenceM49072b;
            for (C9636xe c9636xe : (C9636xe[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C9636xe.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c9636xe), spannableStringBuilder.getSpanEnd(c9636xe), (CharSequence) "");
            }
            int i11 = 0;
            while (i11 < spannableStringBuilder.length()) {
                int i12 = i11 + 1;
                if (spannableStringBuilder.charAt(i11) == ' ') {
                    int i13 = i12;
                    while (i13 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i13) == ' ') {
                        i13++;
                    }
                    int i14 = i13 - i12;
                    if (i14 > 0) {
                        spannableStringBuilder.delete(i11, i14 + i11);
                    }
                }
                i11 = i12;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i15 = 0;
            while (i15 < spannableStringBuilder.length() - 1) {
                int i16 = i15 + 1;
                if (spannableStringBuilder.charAt(i15) == '\n' && spannableStringBuilder.charAt(i16) == ' ') {
                    spannableStringBuilder.delete(i16, i15 + 2);
                }
                i15 = i16;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i17 = 0;
            while (i17 < spannableStringBuilder.length() - 1) {
                int i18 = i17 + 1;
                if (spannableStringBuilder.charAt(i17) == ' ' && spannableStringBuilder.charAt(i18) == '\n') {
                    spannableStringBuilder.delete(i17, i18);
                }
                i17 = i18;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            f71Var2.m49076f(c8892df2.f45916c, c8892df2.f45917d);
            f71Var2.m49077g(c8892df2.f45918e);
            f71Var2.m49079i(c8892df2.f45915b);
            f71Var2.m49083m(c8892df2.f45919f);
            f71Var2.m49082l(c8892df2.f45922i, c8892df2.f45921h);
            f71Var2.m49085o(c8892df2.f45923j);
            arrayList2.add(f71Var2.m49088r());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: i */
    public final void m58674i(TreeSet treeSet, boolean z10) {
        String str = this.f61024a;
        boolean zEquals = "p".equals(str);
        if (z10 || zEquals || ("div".equals(str) && this.f61032i != null)) {
            long j10 = this.f61027d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f61028e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f61036m != null) {
            for (int i10 = 0; i10 < this.f61036m.size(); i10++) {
                C9710ze c9710ze = (C9710ze) this.f61036m.get(i10);
                boolean z11 = true;
                if (!z10 && !zEquals) {
                    z11 = false;
                }
                c9710ze.m58674i(treeSet, z11);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m58675j(long j10, String str, List list) {
        String str2;
        String str3 = this.f61031h;
        boolean zEquals = "".equals(str3);
        boolean zM58668c = m58668c(j10);
        if (true != zEquals) {
            str = str3;
        }
        if (zM58668c && "div".equals(this.f61024a) && (str2 = this.f61032i) != null) {
            list.add(new Pair(str, str2));
            return;
        }
        for (int i10 = 0; i10 < m58671f(); i10++) {
            m58670e(i10).m58675j(j10, str, list);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m58676k(long j10, boolean z10, String str, Map map) {
        HashMap map2 = this.f61034k;
        map2.clear();
        HashMap map3 = this.f61035l;
        map3.clear();
        String str2 = this.f61024a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f61031h;
        String str4 = true != "".equals(str3) ? str3 : str;
        if (this.f61026c && z10) {
            SpannableStringBuilder spannableStringBuilderM58667l = m58667l(str4, map);
            String str5 = this.f61025b;
            str5.getClass();
            spannableStringBuilderM58667l.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z10) {
            m58667l(str4, map).append('\n');
            return;
        }
        if (m58668c(j10)) {
            for (Map.Entry entry : map.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequenceM49072b = ((f71) entry.getValue()).m49072b();
                charSequenceM49072b.getClass();
                map2.put(str6, Integer.valueOf(charSequenceM49072b.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i10 = 0; i10 < m58671f(); i10++) {
                m58670e(i10).m58676k(j10, z10 || zEquals, str4, map);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderM58667l2 = m58667l(str4, map);
                int length = spannableStringBuilderM58667l2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderM58667l2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderM58667l2.charAt(length) != '\n') {
                    spannableStringBuilderM58667l2.append('\n');
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequenceM49072b2 = ((f71) entry2.getValue()).m49072b();
                charSequenceM49072b2.getClass();
                map3.put(str7, Integer.valueOf(charSequenceM49072b2.length()));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m58677m(long j10, Map map, Map map2, String str, Map map3) {
        C9710ze c9710ze;
        C8966ff c8966ffM48718a;
        int i10;
        boolean z10;
        int i11;
        Map map4 = map;
        if (m58668c(j10)) {
            String str2 = this.f61031h;
            String str3 = true != "".equals(str2) ? str2 : str;
            Iterator it = this.f61035l.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str4 = (String) entry.getKey();
                HashMap map5 = this.f61034k;
                int iIntValue = map5.containsKey(str4) ? ((Integer) map5.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    f71 f71Var = (f71) map3.get(str4);
                    f71Var.getClass();
                    C8892df c8892df = (C8892df) map2.get(str3);
                    c8892df.getClass();
                    int i12 = c8892df.f45923j;
                    C8966ff c8966ffM48718a2 = C8928ef.m48718a(this.f61029f, this.f61030g, map4);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) f71Var.m49072b();
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        f71Var.m49071a(spannableStringBuilder);
                    }
                    if (c8966ffM48718a2 != null) {
                        C9710ze c9710ze2 = this.f61033j;
                        if (c8966ffM48718a2.m49241q() != -1) {
                            spannableStringBuilder.setSpan(new StyleSpan(c8966ffM48718a2.m49241q()), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49242r()) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49244t()) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49210B()) {
                            oe1.m53823a(spannableStringBuilder, new ForegroundColorSpan(c8966ffM48718a2.m49250z()), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49213E()) {
                            oe1.m53823a(spannableStringBuilder, new BackgroundColorSpan(c8966ffM48718a2.m49211C()), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49248x() != null) {
                            oe1.m53823a(spannableStringBuilder, new TypefaceSpan(c8966ffM48718a2.m49248x()), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49229e() != null) {
                            C9673ye c9673yeM49229e = c8966ffM48718a2.m49229e();
                            c9673yeM49229e.getClass();
                            int i13 = c9673yeM49229e.f60202a;
                            if (i13 == -1) {
                                i13 = (i12 == 2 || i12 == 1) ? 3 : 1;
                                i11 = 1;
                            } else {
                                i11 = c9673yeM49229e.f60203b;
                            }
                            int i14 = c9673yeM49229e.f60204c;
                            if (i14 == -2) {
                                i14 = 1;
                            }
                            oe1.m53823a(spannableStringBuilder, new pf1(i13, i11, i14), iIntValue, iIntValue2, 33);
                        }
                        int iM49220L = c8966ffM48718a2.m49220L();
                        if (iM49220L == 2) {
                            while (true) {
                                if (c9710ze2 == null) {
                                    c9710ze2 = null;
                                    break;
                                }
                                C8966ff c8966ffM48718a3 = C8928ef.m48718a(c9710ze2.f61029f, c9710ze2.f61030g, map4);
                                if (c8966ffM48718a3 != null && c8966ffM48718a3.m49220L() == 1) {
                                    break;
                                } else {
                                    c9710ze2 = c9710ze2.f61033j;
                                }
                            }
                            if (c9710ze2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(c9710ze2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        c9710ze = null;
                                        break;
                                    }
                                    C9710ze c9710ze3 = (C9710ze) arrayDeque.pop();
                                    C8966ff c8966ffM48718a4 = C8928ef.m48718a(c9710ze3.f61029f, c9710ze3.f61030g, map4);
                                    if (c8966ffM48718a4 != null && c8966ffM48718a4.m49220L() == 3) {
                                        c9710ze = c9710ze3;
                                        break;
                                    }
                                    for (int iM58671f = c9710ze3.m58671f() - 1; iM58671f >= 0; iM58671f--) {
                                        arrayDeque.push(c9710ze3.m58670e(iM58671f));
                                    }
                                }
                                if (c9710ze != null) {
                                    if (c9710ze.m58671f() != 1 || c9710ze.m58670e(0).f61025b == null) {
                                        t82.m56034b("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = c9710ze.m58670e(0).f61025b;
                                        String str6 = m93.f52494a;
                                        C8966ff c8966ffM48718a5 = C8928ef.m48718a(c9710ze.f61029f, c9710ze.f61030g, map4);
                                        int iM49222N = c8966ffM48718a5 != null ? c8966ffM48718a5.m49222N() : -1;
                                        if (iM49222N == -1 && (c8966ffM48718a = C8928ef.m48718a(c9710ze2.f61029f, c9710ze2.f61030g, map4)) != null) {
                                            iM49222N = c8966ffM48718a.m49222N();
                                        }
                                        spannableStringBuilder.setSpan(new nd1(str5, iM49222N), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (iM49220L == 3 || iM49220L == 4) {
                            spannableStringBuilder.setSpan(new C9636xe(), iIntValue, iIntValue2, 33);
                        }
                        if (c8966ffM48718a2.m49227c()) {
                            i10 = 33;
                            oe1.m53823a(spannableStringBuilder, new mc1(), iIntValue, iIntValue2, 33);
                        } else {
                            i10 = 33;
                        }
                        int iM49233i = c8966ffM48718a2.m49233i();
                        if (iM49233i != 1) {
                            if (iM49233i == 2) {
                                oe1.m53823a(spannableStringBuilder, new RelativeSizeSpan(c8966ffM48718a2.m49234j()), iIntValue, iIntValue2, i10);
                            } else if (iM49233i == 3) {
                                oe1.m53824b(spannableStringBuilder, c8966ffM48718a2.m49234j() / 100.0f, iIntValue, iIntValue2, i10);
                            }
                            z10 = true;
                        } else {
                            z10 = true;
                            oe1.m53823a(spannableStringBuilder, new AbsoluteSizeSpan((int) c8966ffM48718a2.m49234j(), true), iIntValue, iIntValue2, i10);
                        }
                        if ("p".equals(this.f61024a)) {
                            if (c8966ffM48718a2.m49215G() != Float.MAX_VALUE) {
                                f71Var.m49086p((c8966ffM48718a2.m49215G() * (-90.0f)) / 100.0f);
                            }
                            if (c8966ffM48718a2.m49223O() != null) {
                                f71Var.m49074d(c8966ffM48718a2.m49223O());
                            }
                            if (c8966ffM48718a2.m49225a() != null) {
                                f71Var.m49075e(c8966ffM48718a2.m49225a());
                            }
                        }
                        it = it;
                    }
                }
            }
            int i15 = 0;
            while (i15 < m58671f()) {
                m58670e(i15).m58677m(j10, map4, map2, str3, map3);
                i15++;
                map4 = map;
            }
        }
    }
}
