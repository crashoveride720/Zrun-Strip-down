package p551p4;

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
import p618s2.C18339a;
import p631t2.C18598a;

/* JADX INFO: renamed from: p4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C17385c {

    /* JADX INFO: renamed from: a */
    public final String f88795a;

    /* JADX INFO: renamed from: b */
    public final String f88796b;

    /* JADX INFO: renamed from: c */
    public final boolean f88797c;

    /* JADX INFO: renamed from: d */
    public final long f88798d;

    /* JADX INFO: renamed from: e */
    public final long f88799e;

    /* JADX INFO: renamed from: f */
    public final C17389g f88800f;

    /* JADX INFO: renamed from: g */
    public final String[] f88801g;

    /* JADX INFO: renamed from: h */
    public final String f88802h;

    /* JADX INFO: renamed from: i */
    public final String f88803i;

    /* JADX INFO: renamed from: j */
    public final C17385c f88804j;

    /* JADX INFO: renamed from: k */
    public final HashMap<String, Integer> f88805k;

    /* JADX INFO: renamed from: l */
    public final HashMap<String, Integer> f88806l;

    /* JADX INFO: renamed from: m */
    public List<C17385c> f88807m;

    public C17385c(String str, String str2, long j10, long j11, C17389g c17389g, String[] strArr, String str3, String str4, C17385c c17385c) {
        this.f88795a = str;
        this.f88796b = str2;
        this.f88803i = str4;
        this.f88800f = c17389g;
        this.f88801g = strArr;
        this.f88797c = str2 != null;
        this.f88798d = j10;
        this.f88799e = j11;
        this.f88802h = (String) C18598a.m90016e(str3);
        this.f88804j = c17385c;
        this.f88805k = new HashMap<>();
        this.f88806l = new HashMap<>();
    }

    /* JADX INFO: renamed from: c */
    public static C17385c m84989c(String str, long j10, long j11, C17389g c17389g, String[] strArr, String str2, String str3, C17385c c17385c) {
        return new C17385c(str, null, j10, j11, c17389g, strArr, str2, str3, c17385c);
    }

    /* JADX INFO: renamed from: d */
    public static C17385c m84990d(String str) {
        return new C17385c(null, C17388f.m85021b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m84991e(SpannableStringBuilder spannableStringBuilder) {
        for (C17383a c17383a : (C17383a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C17383a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c17383a), spannableStringBuilder.getSpanEnd(c17383a), "");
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
    public static SpannableStringBuilder m84992k(String str, Map<String, C18339a.b> map) {
        if (!map.containsKey(str)) {
            C18339a.b bVar = new C18339a.b();
            bVar.m89019o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) C18598a.m90016e(map.get(str).m89009e());
    }

    /* JADX INFO: renamed from: a */
    public void m84993a(C17385c c17385c) {
        if (this.f88807m == null) {
            this.f88807m = new ArrayList();
        }
        this.f88807m.add(c17385c);
    }

    /* JADX INFO: renamed from: b */
    public final void m84994b(Map<String, C17389g> map, C18339a.b bVar, int i10, int i11, int i12) {
        C17389g c17389gM85025f = C17388f.m85025f(this.f88800f, this.f88801g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.m89009e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.m89019o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (c17389gM85025f != null) {
            C17388f.m85020a(spannableStringBuilder2, i10, i11, c17389gM85025f, this.f88804j, map, i12);
            if ("p".equals(this.f88795a)) {
                if (c17389gM85025f.m85053m() != Float.MAX_VALUE) {
                    bVar.m89017m((c17389gM85025f.m85053m() * (-90.0f)) / 100.0f);
                }
                if (c17389gM85025f.m85055o() != null) {
                    bVar.m89020p(c17389gM85025f.m85055o());
                }
                if (c17389gM85025f.m85049i() != null) {
                    bVar.m89014j(c17389gM85025f.m85049i());
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public C17385c m84995f(int i10) {
        List<C17385c> list = this.f88807m;
        if (list != null) {
            return list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: g */
    public int m84996g() {
        List<C17385c> list = this.f88807m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: h */
    public List<C18339a> m84997h(long j10, Map<String, C17389g> map, Map<String, C17387e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m85002n(j10, this.f88802h, arrayList);
        TreeMap treeMap = new TreeMap();
        m85004p(j10, false, this.f88802h, treeMap);
        m85003o(j10, map, map2, this.f88802h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C17387e c17387e = (C17387e) C18598a.m90016e(map2.get(pair.first));
                arrayList2.add(new C18339a.b().m89010f(bitmapDecodeByteArray).m89015k(c17387e.f88823b).m89016l(0).m89012h(c17387e.f88824c, 0).m89013i(c17387e.f88826e).m89018n(c17387e.f88827f).m89011g(c17387e.f88828g).m89022r(c17387e.f88831j).m89005a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C17387e c17387e2 = (C17387e) C18598a.m90016e(map2.get(entry.getKey()));
            C18339a.b bVar = (C18339a.b) entry.getValue();
            m84991e((SpannableStringBuilder) C18598a.m90016e(bVar.m89009e()));
            bVar.m89012h(c17387e2.f88824c, c17387e2.f88825d);
            bVar.m89013i(c17387e2.f88826e);
            bVar.m89015k(c17387e2.f88823b);
            bVar.m89018n(c17387e2.f88827f);
            bVar.m89021q(c17387e2.f88830i, c17387e2.f88829h);
            bVar.m89022r(c17387e2.f88831j);
            arrayList2.add(bVar.m89005a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: i */
    public final void m84998i(TreeSet<Long> treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f88795a);
        boolean zEquals2 = "div".equals(this.f88795a);
        if (z10 || zEquals || (zEquals2 && this.f88803i != null)) {
            long j10 = this.f88798d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f88799e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f88807m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f88807m.size(); i10++) {
            this.f88807m.get(i10).m84998i(treeSet, z10 || zEquals);
        }
    }

    /* JADX INFO: renamed from: j */
    public long[] m84999j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        m84998i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: l */
    public String[] m85000l() {
        return this.f88801g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85001m(long j10) {
        long j11 = this.f88798d;
        if (j11 == -9223372036854775807L && this.f88799e == -9223372036854775807L) {
            return true;
        }
        if (j11 <= j10 && this.f88799e == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.f88799e) {
            return j11 <= j10 && j10 < this.f88799e;
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m85002n(long j10, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f88802h)) {
            str = this.f88802h;
        }
        if (m85001m(j10) && "div".equals(this.f88795a) && this.f88803i != null) {
            list.add(new Pair<>(str, this.f88803i));
            return;
        }
        for (int i10 = 0; i10 < m84996g(); i10++) {
            m84995f(i10).m85002n(j10, str, list);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m85003o(long j10, Map<String, C17389g> map, Map<String, C17387e> map2, String str, Map<String, C18339a.b> map3) {
        if (m85001m(j10)) {
            String str2 = "".equals(this.f88802h) ? str : this.f88802h;
            Iterator<Map.Entry<String, Integer>> it = this.f88806l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f88805k.containsKey(key) ? this.f88805k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    m84994b(map, (C18339a.b) C18598a.m90016e(map3.get(key)), iIntValue, iIntValue2, ((C17387e) C18598a.m90016e(map2.get(str2))).f88831j);
                }
            }
            for (int i10 = 0; i10 < m84996g(); i10++) {
                m84995f(i10).m85003o(j10, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m85004p(long j10, boolean z10, String str, Map<String, C18339a.b> map) {
        this.f88805k.clear();
        this.f88806l.clear();
        if ("metadata".equals(this.f88795a)) {
            return;
        }
        if (!"".equals(this.f88802h)) {
            str = this.f88802h;
        }
        String str2 = str;
        if (this.f88797c && z10) {
            m84992k(str2, map).append((CharSequence) C18598a.m90016e(this.f88796b));
            return;
        }
        if ("br".equals(this.f88795a) && z10) {
            m84992k(str2, map).append('\n');
            return;
        }
        if (m85001m(j10)) {
            for (Map.Entry<String, C18339a.b> entry : map.entrySet()) {
                this.f88805k.put(entry.getKey(), Integer.valueOf(((CharSequence) C18598a.m90016e(entry.getValue().m89009e())).length()));
            }
            boolean zEquals = "p".equals(this.f88795a);
            int i10 = 0;
            while (i10 < m84996g()) {
                m84995f(i10).m85004p(j10, z10 || zEquals, str2, map);
                i10++;
                j10 = j10;
                map = map;
            }
            Map<String, C18339a.b> map2 = map;
            if (zEquals) {
                C17388f.m85022c(m84992k(str2, map2));
            }
            for (Map.Entry<String, C18339a.b> entry2 : map2.entrySet()) {
                this.f88806l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C18598a.m90016e(entry2.getValue().m89009e())).length()));
            }
        }
    }
}
