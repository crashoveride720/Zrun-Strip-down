package p620s4;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p614rp.C18246q0;
import p614rp.C18248r0;
import p618s2.C18339a;
import p618s2.C18343e;
import p618s2.C18344f;
import p618s2.C18345g;
import p618s2.C18347i;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18358e {

    /* JADX INFO: renamed from: a */
    public static final Pattern f93729a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f93730b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    public static final Map<String, Integer> f93731c;

    /* JADX INFO: renamed from: d */
    public static final Map<String, Integer> f93732d;

    /* JADX INFO: renamed from: s4.e$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final Comparator<b> f93733c = new Comparator() { // from class: s4.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C18358e.b) obj).f93734a.f93737b, ((C18358e.b) obj2).f93734a.f93737b);
            }
        };

        /* JADX INFO: renamed from: a */
        public final c f93734a;

        /* JADX INFO: renamed from: b */
        public final int f93735b;

        public b(c cVar, int i10) {
            this.f93734a = cVar;
            this.f93735b = i10;
        }
    }

    /* JADX INFO: renamed from: s4.e$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f93736a;

        /* JADX INFO: renamed from: b */
        public final int f93737b;

        /* JADX INFO: renamed from: c */
        public final String f93738c;

        /* JADX INFO: renamed from: d */
        public final Set<String> f93739d;

        public c(String str, int i10, String str2, Set<String> set) {
            this.f93737b = i10;
            this.f93736a = str;
            this.f93738c = str2;
            this.f93739d = set;
        }

        /* JADX INFO: renamed from: a */
        public static c m89132a(String str, int i10) {
            String str2;
            String strTrim = str.trim();
            C18598a.m90012a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM90404a1 = C18643w0.m90404a1(strTrim, "\\.");
            String str3 = strArrM90404a1[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrM90404a1.length; i11++) {
                hashSet.add(strArrM90404a1[i11]);
            }
            return new c(str3, i10, str2, hashSet);
        }

        /* JADX INFO: renamed from: b */
        public static c m89133b() {
            return new c("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* JADX INFO: renamed from: s4.e$d */
    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a */
        public final int f93740a;

        /* JADX INFO: renamed from: b */
        public final C18356c f93741b;

        public d(int i10, C18356c c18356c) {
            this.f93740a = i10;
            this.f93741b = c18356c;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f93740a, dVar.f93740a);
        }
    }

    /* JADX INFO: renamed from: s4.e$e */
    public static final class e {

        /* JADX INFO: renamed from: c */
        public CharSequence f93744c;

        /* JADX INFO: renamed from: a */
        public long f93742a = 0;

        /* JADX INFO: renamed from: b */
        public long f93743b = 0;

        /* JADX INFO: renamed from: d */
        public int f93745d = 2;

        /* JADX INFO: renamed from: e */
        public float f93746e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f93747f = 1;

        /* JADX INFO: renamed from: g */
        public int f93748g = 0;

        /* JADX INFO: renamed from: h */
        public float f93749h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f93750i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f93751j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f93752k = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b */
        public static float m89135b(float f10, int i10) {
            if (f10 != -3.4028235E38f && i10 == 0 && (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f)) {
                return 1.0f;
            }
            if (f10 != -3.4028235E38f) {
                return f10;
            }
            return i10 == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: c */
        public static Layout.Alignment m89136c(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            C18642w.m90344i("WebvttCueParser", "Unknown textAlignment: " + i10);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: d */
        public static float m89137d(int i10, float f10) {
            if (i10 == 0) {
                return 1.0f - f10;
            }
            if (i10 == 1) {
                return f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            }
            if (i10 == 2) {
                return f10;
            }
            C18248r0.m88772a(String.valueOf(i10));
            return LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: e */
        public static float m89138e(int i10) {
            if (i10 != 4) {
                return i10 != 5 ? 0.5f : 1.0f;
            }
            return LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: f */
        public static int m89139f(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 3) {
                return 2;
            }
            if (i10 != 4) {
                return i10 != 5 ? 1 : 2;
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public C18357d m89140a() {
            return new C18357d(m89141g().m89005a(), this.f93742a, this.f93743b);
        }

        /* JADX INFO: renamed from: g */
        public C18339a.b m89141g() {
            float fM89138e = this.f93749h;
            if (fM89138e == -3.4028235E38f) {
                fM89138e = m89138e(this.f93745d);
            }
            int iM89139f = this.f93750i;
            if (iM89139f == Integer.MIN_VALUE) {
                iM89139f = m89139f(this.f93745d);
            }
            C18339a.b bVarM89022r = new C18339a.b().m89020p(m89136c(this.f93745d)).m89012h(m89135b(this.f93746e, this.f93747f), this.f93747f).m89013i(this.f93748g).m89015k(fM89138e).m89016l(iM89139f).m89018n(Math.min(this.f93751j, m89137d(iM89139f, fM89138e))).m89022r(this.f93752k);
            CharSequence charSequence = this.f93744c;
            if (charSequence != null) {
                bVarM89022r.m89019o(charSequence);
            }
            return bVarM89022r;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f93731c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f93732d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    public static void m89104a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i10, int i11) {
        for (String str : set) {
            Map<String, Integer> map = f93731c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i10, i11, 33);
            } else {
                Map<String, Integer> map2 = f93732d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i10, i11, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m89105b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                C18642w.m90344i("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m89106c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List<b> list, List<C18356c> list2) {
        int iM89113j = m89113j(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f93733c);
        int i10 = cVar.f93737b;
        int length = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("rt".equals(((b) arrayList.get(i11)).f93734a.f93736a)) {
                b bVar = (b) arrayList.get(i11);
                int iM89111h = m89111h(m89113j(list2, str, bVar.f93734a), iM89113j, 1);
                int i12 = bVar.f93734a.f93737b - length;
                int i13 = bVar.f93735b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                spannableStringBuilder.delete(i12, i13);
                spannableStringBuilder.setSpan(new C18344f(charSequenceSubSequence.toString(), iM89111h), i10, i12, 33);
                length += charSequenceSubSequence.length();
                i10 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m89107d(String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<C18356c> list2) {
        int i10 = cVar.f93737b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.f93736a;
        str2.getClass();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                break;
            case "c":
                m89104a(spannableStringBuilder, cVar.f93739d, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "v":
                m89109f(spannableStringBuilder, cVar.f93738c, i10, length);
                break;
            case "ruby":
                m89106c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listM89112i = m89112i(list2, str, cVar);
        for (int i11 = 0; i11 < listM89112i.size(); i11++) {
            m89108e(spannableStringBuilder, listM89112i.get(i11).f93741b, i10, length);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m89108e(SpannableStringBuilder spannableStringBuilder, C18356c c18356c, int i10, int i11) {
        if (c18356c == null) {
            return;
        }
        if (c18356c.m89086i() != -1) {
            C18345g.m89032b(spannableStringBuilder, new StyleSpan(c18356c.m89086i()), i10, i11, 33);
        }
        if (c18356c.m89089l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (c18356c.m89090m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (c18356c.m89088k()) {
            C18345g.m89032b(spannableStringBuilder, new ForegroundColorSpan(c18356c.m89080c()), i10, i11, 33);
        }
        if (c18356c.m89087j()) {
            C18345g.m89032b(spannableStringBuilder, new BackgroundColorSpan(c18356c.m89078a()), i10, i11, 33);
        }
        if (c18356c.m89081d() != null) {
            C18345g.m89032b(spannableStringBuilder, new TypefaceSpan(c18356c.m89081d()), i10, i11, 33);
        }
        int iM89083f = c18356c.m89083f();
        if (iM89083f == 1) {
            C18345g.m89032b(spannableStringBuilder, new AbsoluteSizeSpan((int) c18356c.m89082e(), true), i10, i11, 33);
        } else if (iM89083f == 2) {
            C18345g.m89032b(spannableStringBuilder, new RelativeSizeSpan(c18356c.m89082e()), i10, i11, 33);
        } else if (iM89083f == 3) {
            C18345g.m89032b(spannableStringBuilder, new RelativeSizeSpan(c18356c.m89082e() / 100.0f), i10, i11, 33);
        }
        if (c18356c.m89079b()) {
            spannableStringBuilder.setSpan(new C18343e(), i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m89109f(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        spannableStringBuilder.setSpan(new C18347i(str), i10, i11, 33);
    }

    /* JADX INFO: renamed from: g */
    public static int m89110g(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: h */
    public static int m89111h(int i10, int i11, int i12) {
        if (i10 != -1) {
            return i10;
        }
        if (i11 != -1) {
            return i11;
        }
        if (i12 != -1) {
            return i12;
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public static List<d> m89112i(List<C18356c> list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C18356c c18356c = list.get(i10);
            int iM89085h = c18356c.m89085h(str, cVar.f93736a, cVar.f93739d, cVar.f93738c);
            if (iM89085h > 0) {
                arrayList.add(new d(iM89085h, c18356c));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static int m89113j(List<C18356c> list, String str, c cVar) {
        List<d> listM89112i = m89112i(list, str, cVar);
        for (int i10 = 0; i10 < listM89112i.size(); i10++) {
            C18356c c18356c = listM89112i.get(i10).f93741b;
            if (c18356c.m89084g() != -1) {
                return c18356c.m89084g();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static String m89114k(String str) {
        String strTrim = str.trim();
        C18598a.m90012a(!strTrim.isEmpty());
        return C18643w0.m90407b1(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: l */
    public static boolean m89115l(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C18339a m89116m(CharSequence charSequence) {
        e eVar = new e();
        eVar.f93744c = charSequence;
        return eVar.m89141g().m89005a();
    }

    /* JADX INFO: renamed from: n */
    public static C18357d m89117n(String str, Matcher matcher, C18615i0 c18615i0, List<C18356c> list) {
        e eVar = new e();
        try {
            eVar.f93742a = C18361h.m89146c((String) C18598a.m90016e(matcher.group(1)));
            eVar.f93743b = C18361h.m89146c((String) C18598a.m90016e(matcher.group(2)));
            m89120q((String) C18598a.m90016e(matcher.group(3)), eVar);
            StringBuilder sb2 = new StringBuilder();
            String strM90134w = c18615i0.m90134w();
            while (!TextUtils.isEmpty(strM90134w)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strM90134w.trim());
                strM90134w = c18615i0.m90134w();
            }
            eVar.f93744c = m89121r(str, sb2.toString(), list);
            return eVar.m89140a();
        } catch (IllegalArgumentException unused) {
            C18642w.m90344i("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static C18357d m89118o(C18615i0 c18615i0, List<C18356c> list) {
        String strM90134w = c18615i0.m90134w();
        if (strM90134w == null) {
            return null;
        }
        Pattern pattern = f93729a;
        Matcher matcher = pattern.matcher(strM90134w);
        if (matcher.matches()) {
            return m89117n(null, matcher, c18615i0, list);
        }
        String strM90134w2 = c18615i0.m90134w();
        if (strM90134w2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM90134w2);
        if (matcher2.matches()) {
            return m89117n(strM90134w.trim(), matcher2, c18615i0, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static C18339a.b m89119p(String str) {
        e eVar = new e();
        m89120q(str, eVar);
        return eVar.m89141g();
    }

    /* JADX INFO: renamed from: q */
    public static void m89120q(String str, e eVar) {
        Matcher matcher = f93730b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C18598a.m90016e(matcher.group(1));
            String str3 = (String) C18598a.m90016e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m89123t(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f93745d = m89126w(str3);
                } else if ("position".equals(str2)) {
                    m89125v(str3, eVar);
                } else if (MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE.equals(str2)) {
                    eVar.f93751j = C18361h.m89145b(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f93752k = m89127x(str3);
                } else {
                    C18642w.m90344i("WebvttCueParser", "Unknown cue setting " + str2 + SystemInfoUtil.COLON + str3);
                }
            } catch (NumberFormatException unused) {
                C18642w.m90344i("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static SpannedString m89121r(String str, String str2, List<C18356c> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < str2.length()) {
            char cCharAt = str2.charAt(i10);
            if (cCharAt == '&') {
                i10++;
                int iIndexOf = str2.indexOf(59, i10);
                int iIndexOf2 = str2.indexOf(32, i10);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    m89105b(str2.substring(i10, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i10 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i10++;
            } else {
                int iM89110g = i10 + 1;
                if (iM89110g < str2.length()) {
                    boolean z10 = str2.charAt(iM89110g) == '/';
                    iM89110g = m89110g(str2, iM89110g);
                    int i11 = iM89110g - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iM89110g - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM89114k = m89114k(strSubstring);
                        if (m89115l(strM89114k)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    m89107d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f93736a.equals(strM89114k)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(c.m89132a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iM89110g;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m89107d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m89107d(str, c.m89133b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: s */
    public static int m89122s(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                C18642w.m90344i("WebvttCueParser", "Invalid anchor value: ".concat(str));
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m89123t(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f93748g = m89122s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f93746e = C18361h.m89145b(str);
            eVar.f93747f = 0;
        } else {
            eVar.f93746e = Integer.parseInt(str);
            eVar.f93747f = 1;
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m89124u(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                C18642w.m90344i("WebvttCueParser", "Invalid anchor value: ".concat(str));
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m89125v(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f93750i = m89124u(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f93749h = C18361h.m89145b(str);
    }

    /* JADX INFO: renamed from: w */
    public static int m89126w(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                C18642w.m90344i("WebvttCueParser", "Invalid alignment value: ".concat(str));
                return 2;
        }
    }

    /* JADX INFO: renamed from: x */
    public static int m89127x(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        C18642w.m90344i("WebvttCueParser", "Invalid 'vertical' value: ".concat(str));
        return Integer.MIN_VALUE;
    }
}
