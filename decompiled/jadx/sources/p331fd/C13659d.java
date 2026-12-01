package p331fd;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p456ld.C15678a;
import p755yc.C20609b;

/* JADX INFO: renamed from: fd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C13659d {

    /* JADX INFO: renamed from: a */
    public final String f76398a;

    /* JADX INFO: renamed from: b */
    public final String f76399b;

    /* JADX INFO: renamed from: c */
    public final boolean f76400c;

    /* JADX INFO: renamed from: d */
    public final long f76401d;

    /* JADX INFO: renamed from: e */
    public final long f76402e;

    /* JADX INFO: renamed from: f */
    public final C13662g f76403f;

    /* JADX INFO: renamed from: g */
    public final String[] f76404g;

    /* JADX INFO: renamed from: h */
    public final String f76405h;

    /* JADX INFO: renamed from: i */
    public final String f76406i;

    /* JADX INFO: renamed from: j */
    public final C13659d f76407j;

    /* JADX INFO: renamed from: k */
    public final HashMap<String, Integer> f76408k;

    /* JADX INFO: renamed from: l */
    public final HashMap<String, Integer> f76409l;

    /* JADX INFO: renamed from: m */
    public List<C13659d> f76410m;

    public C13659d(String str, String str2, long j10, long j11, C13662g c13662g, String[] strArr, String str3, String str4, C13659d c13659d) {
        this.f76398a = str;
        this.f76399b = str2;
        this.f76406i = str4;
        this.f76403f = c13662g;
        this.f76404g = strArr;
        this.f76400c = str2 != null;
        this.f76401d = j10;
        this.f76402e = j11;
        this.f76405h = (String) C15678a.m80393e(str3);
        this.f76407j = c13659d;
        this.f76408k = new HashMap<>();
        this.f76409l = new HashMap<>();
    }

    /* JADX INFO: renamed from: c */
    public static C13659d m72892c(String str, long j10, long j11, C13662g c13662g, String[] strArr, String str2, String str3, C13659d c13659d) {
        return new C13659d(str, null, j10, j11, c13662g, strArr, str2, str3, c13659d);
    }

    /* JADX INFO: renamed from: d */
    public static C13659d m72893d(String str) {
        return new C13659d(null, C13661f.m72909b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m72894e(SpannableStringBuilder spannableStringBuilder) {
        for (C13656a c13656a : (C13656a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C13656a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c13656a), spannableStringBuilder.getSpanEnd(c13656a), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* JADX INFO: renamed from: k */
    public static SpannableStringBuilder m72895k(String str, Map<String, C20609b.b> map) {
        if (!map.containsKey(str)) {
            C20609b.b bVar = new C20609b.b();
            bVar.m97174o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) C15678a.m80393e(map.get(str).m97164e());
    }

    /* JADX INFO: renamed from: a */
    public void m72896a(C13659d c13659d) {
        if (this.f76410m == null) {
            this.f76410m = new ArrayList();
        }
        this.f76410m.add(c13659d);
    }

    /* JADX INFO: renamed from: b */
    public final void m72897b(Map<String, C13662g> map, C20609b.b bVar, int i10, int i11, int i12) {
        C13662g c13662gM72913f = C13661f.m72913f(this.f76403f, this.f76404g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.m97164e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.m97174o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (c13662gM72913f != null) {
            C13661f.m72908a(spannableStringBuilder2, i10, i11, c13662gM72913f, this.f76407j, map, i12);
            if ("p".equals(this.f76398a)) {
                if (c13662gM72913f.m72935k() != Float.MAX_VALUE) {
                    bVar.m97172m((c13662gM72913f.m72935k() * (-90.0f)) / 100.0f);
                }
                if (c13662gM72913f.m72937m() != null) {
                    bVar.m97175p(c13662gM72913f.m72937m());
                }
                if (c13662gM72913f.m72932h() != null) {
                    bVar.m97169j(c13662gM72913f.m72932h());
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public C13659d m72898f(int i10) {
        List<C13659d> list = this.f76410m;
        if (list != null) {
            return list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: g */
    public int m72899g() {
        List<C13659d> list = this.f76410m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: h */
    public List<C20609b> m72900h(long j10, Map<String, C13662g> map, Map<String, C13660e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m72905n(j10, this.f76405h, arrayList);
        TreeMap treeMap = new TreeMap();
        m72907p(j10, false, this.f76405h, treeMap);
        m72906o(j10, map, map2, this.f76405h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C13660e c13660e = (C13660e) C15678a.m80393e(map2.get(pair.first));
                arrayList2.add(new C20609b.b().m97165f(bitmapDecodeByteArray).m97170k(c13660e.f76412b).m97171l(0).m97167h(c13660e.f76413c, 0).m97168i(c13660e.f76415e).m97173n(c13660e.f76416f).m97166g(c13660e.f76417g).m97177r(c13660e.f76420j).m97160a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C13660e c13660e2 = (C13660e) C15678a.m80393e(map2.get(entry.getKey()));
            C20609b.b bVar = (C20609b.b) entry.getValue();
            m72894e((SpannableStringBuilder) C15678a.m80393e(bVar.m97164e()));
            bVar.m97167h(c13660e2.f76413c, c13660e2.f76414d);
            bVar.m97168i(c13660e2.f76415e);
            bVar.m97170k(c13660e2.f76412b);
            bVar.m97173n(c13660e2.f76416f);
            bVar.m97176q(c13660e2.f76419i, c13660e2.f76418h);
            bVar.m97177r(c13660e2.f76420j);
            arrayList2.add(bVar.m97160a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: i */
    public final void m72901i(TreeSet<Long> treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f76398a);
        boolean zEquals2 = "div".equals(this.f76398a);
        if (z10 || zEquals || (zEquals2 && this.f76406i != null)) {
            long j10 = this.f76401d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f76402e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f76410m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f76410m.size(); i10++) {
            this.f76410m.get(i10).m72901i(treeSet, z10 || zEquals);
        }
    }

    /* JADX INFO: renamed from: j */
    public long[] m72902j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        m72901i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: l */
    public String[] m72903l() {
        return this.f76404g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m72904m(long j10) {
        long j11 = this.f76401d;
        if (j11 == -9223372036854775807L && this.f76402e == -9223372036854775807L) {
            return true;
        }
        if (j11 <= j10 && this.f76402e == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.f76402e) {
            return j11 <= j10 && j10 < this.f76402e;
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m72905n(long j10, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f76405h)) {
            str = this.f76405h;
        }
        if (m72904m(j10) && "div".equals(this.f76398a) && this.f76406i != null) {
            list.add(new Pair<>(str, this.f76406i));
            return;
        }
        for (int i10 = 0; i10 < m72899g(); i10++) {
            m72898f(i10).m72905n(j10, str, list);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m72906o(long j10, Map<String, C13662g> map, Map<String, C13660e> map2, String str, Map<String, C20609b.b> map3) {
        if (m72904m(j10)) {
            String str2 = "".equals(this.f76405h) ? str : this.f76405h;
            Iterator<Map.Entry<String, Integer>> it = this.f76409l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f76408k.containsKey(key) ? this.f76408k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    m72897b(map, (C20609b.b) C15678a.m80393e(map3.get(key)), iIntValue, iIntValue2, ((C13660e) C15678a.m80393e(map2.get(str2))).f76420j);
                }
            }
            for (int i10 = 0; i10 < m72899g(); i10++) {
                m72898f(i10).m72906o(j10, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m72907p(long j10, boolean z10, String str, Map<String, C20609b.b> map) {
        this.f76408k.clear();
        this.f76409l.clear();
        if ("metadata".equals(this.f76398a)) {
            return;
        }
        if (!"".equals(this.f76405h)) {
            str = this.f76405h;
        }
        String str2 = str;
        if (this.f76400c && z10) {
            m72895k(str2, map).append((CharSequence) C15678a.m80393e(this.f76399b));
            return;
        }
        if ("br".equals(this.f76398a) && z10) {
            m72895k(str2, map).append('\n');
            return;
        }
        if (m72904m(j10)) {
            for (Map.Entry<String, C20609b.b> entry : map.entrySet()) {
                this.f76408k.put(entry.getKey(), Integer.valueOf(((CharSequence) C15678a.m80393e(entry.getValue().m97164e())).length()));
            }
            boolean zEquals = "p".equals(this.f76398a);
            int i10 = 0;
            while (i10 < m72899g()) {
                m72898f(i10).m72907p(j10, z10 || zEquals, str2, map);
                i10++;
                j10 = j10;
                map = map;
            }
            Map<String, C20609b.b> map2 = map;
            if (zEquals) {
                C13661f.m72910c(m72895k(str2, map2));
            }
            for (Map.Entry<String, C20609b.b> entry2 : map2.entrySet()) {
                this.f76409l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C15678a.m80393e(entry2.getValue().m97164e())).length()));
            }
        }
    }
}
