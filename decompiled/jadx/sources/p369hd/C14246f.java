package p369hd;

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
import cd.C2168a;
import cd.C2170c;
import cd.C2171d;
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
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p614rp.C18246q0;
import p614rp.C18248r0;
import p755yc.C20609b;

/* JADX INFO: renamed from: hd.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C14246f {

    /* JADX INFO: renamed from: a */
    public static final Pattern f78730a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f78731b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    public static final Map<String, Integer> f78732c;

    /* JADX INFO: renamed from: d */
    public static final Map<String, Integer> f78733d;

    /* JADX INFO: renamed from: hd.f$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final Comparator<b> f78734c = new Comparator() { // from class: hd.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C14246f.b) obj).f78735a.f78738b, ((C14246f.b) obj2).f78735a.f78738b);
            }
        };

        /* JADX INFO: renamed from: a */
        public final c f78735a;

        /* JADX INFO: renamed from: b */
        public final int f78736b;

        public b(c cVar, int i10) {
            this.f78735a = cVar;
            this.f78736b = i10;
        }
    }

    /* JADX INFO: renamed from: hd.f$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f78737a;

        /* JADX INFO: renamed from: b */
        public final int f78738b;

        /* JADX INFO: renamed from: c */
        public final String f78739c;

        /* JADX INFO: renamed from: d */
        public final Set<String> f78740d;

        public c(String str, int i10, String str2, Set<String> set) {
            this.f78738b = i10;
            this.f78737a = str;
            this.f78739c = str2;
            this.f78740d = set;
        }

        /* JADX INFO: renamed from: a */
        public static c m74953a(String str, int i10) {
            String str2;
            String strTrim = str.trim();
            C15678a.m80389a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM80586F0 = C15703m0.m80586F0(strTrim, "\\.");
            String str3 = strArrM80586F0[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrM80586F0.length; i11++) {
                hashSet.add(strArrM80586F0[i11]);
            }
            return new c(str3, i10, str2, hashSet);
        }

        /* JADX INFO: renamed from: b */
        public static c m74954b() {
            return new c("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* JADX INFO: renamed from: hd.f$d */
    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a */
        public final int f78741a;

        /* JADX INFO: renamed from: b */
        public final C14244d f78742b;

        public d(int i10, C14244d c14244d) {
            this.f78741a = i10;
            this.f78742b = c14244d;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f78741a, dVar.f78741a);
        }
    }

    /* JADX INFO: renamed from: hd.f$e */
    public static final class e {

        /* JADX INFO: renamed from: c */
        public CharSequence f78745c;

        /* JADX INFO: renamed from: a */
        public long f78743a = 0;

        /* JADX INFO: renamed from: b */
        public long f78744b = 0;

        /* JADX INFO: renamed from: d */
        public int f78746d = 2;

        /* JADX INFO: renamed from: e */
        public float f78747e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f78748f = 1;

        /* JADX INFO: renamed from: g */
        public int f78749g = 0;

        /* JADX INFO: renamed from: h */
        public float f78750h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f78751i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f78752j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f78753k = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b */
        public static float m74956b(float f10, int i10) {
            if (f10 != -3.4028235E38f && i10 == 0 && (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f)) {
                return 1.0f;
            }
            if (f10 != -3.4028235E38f) {
                return f10;
            }
            return i10 == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: c */
        public static Layout.Alignment m74957c(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            StringBuilder sb2 = new StringBuilder(34);
                            sb2.append("Unknown textAlignment: ");
                            sb2.append(i10);
                            C15710s.m80717i("WebvttCueParser", sb2.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: d */
        public static float m74958d(int i10, float f10) {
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
        public static float m74959e(int i10) {
            if (i10 != 4) {
                return i10 != 5 ? 0.5f : 1.0f;
            }
            return LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: f */
        public static int m74960f(int i10) {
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
        public C14245e m74961a() {
            return new C14245e(m74962g().m97160a(), this.f78743a, this.f78744b);
        }

        /* JADX INFO: renamed from: g */
        public C20609b.b m74962g() {
            float fM74959e = this.f78750h;
            if (fM74959e == -3.4028235E38f) {
                fM74959e = m74959e(this.f78746d);
            }
            int iM74960f = this.f78751i;
            if (iM74960f == Integer.MIN_VALUE) {
                iM74960f = m74960f(this.f78746d);
            }
            C20609b.b bVarM97177r = new C20609b.b().m97175p(m74957c(this.f78746d)).m97167h(m74956b(this.f78747e, this.f78748f), this.f78748f).m97168i(this.f78749g).m97170k(fM74959e).m97171l(iM74960f).m97173n(Math.min(this.f78752j, m74958d(iM74960f, fM74959e))).m97177r(this.f78753k);
            CharSequence charSequence = this.f78745c;
            if (charSequence != null) {
                bVarM97177r.m97174o(charSequence);
            }
            return bVarM97177r;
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
        f78732c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f78733d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    public static void m74926a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i10, int i11) {
        for (String str : set) {
            Map<String, Integer> map = f78732c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i10, i11, 33);
            } else {
                Map<String, Integer> map2 = f78733d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i10, i11, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m74927b(String str, SpannableStringBuilder spannableStringBuilder) {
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
                StringBuilder sb2 = new StringBuilder(str.length() + 33);
                sb2.append("ignoring unsupported entity: '&");
                sb2.append(str);
                sb2.append(";'");
                C15710s.m80717i("WebvttCueParser", sb2.toString());
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m74928c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List<b> list, List<C14244d> list2) {
        int iM74934i = m74934i(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f78734c);
        int i10 = cVar.f78738b;
        int length = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("rt".equals(((b) arrayList.get(i11)).f78735a.f78737a)) {
                b bVar = (b) arrayList.get(i11);
                int iM74932g = m74932g(m74934i(list2, str, bVar.f78735a), iM74934i, 1);
                int i12 = bVar.f78735a.f78738b - length;
                int i13 = bVar.f78736b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                spannableStringBuilder.delete(i12, i13);
                spannableStringBuilder.setSpan(new C2170c(charSequenceSubSequence.toString(), iM74932g), i10, i12, 33);
                length += charSequenceSubSequence.length();
                i10 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m74929d(String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<C14244d> list2) {
        int i10 = cVar.f78738b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.f78737a;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                break;
            case "c":
                m74926a(spannableStringBuilder, cVar.f78740d, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "ruby":
                m74928c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listM74933h = m74933h(list2, str, cVar);
        for (int i11 = 0; i11 < listM74933h.size(); i11++) {
            m74930e(spannableStringBuilder, listM74933h.get(i11).f78742b, i10, length);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m74930e(SpannableStringBuilder spannableStringBuilder, C14244d c14244d, int i10, int i11) {
        if (c14244d == null) {
            return;
        }
        if (c14244d.m74908i() != -1) {
            C2171d.m9226a(spannableStringBuilder, new StyleSpan(c14244d.m74908i()), i10, i11, 33);
        }
        if (c14244d.m74911l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (c14244d.m74912m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (c14244d.m74910k()) {
            C2171d.m9226a(spannableStringBuilder, new ForegroundColorSpan(c14244d.m74902c()), i10, i11, 33);
        }
        if (c14244d.m74909j()) {
            C2171d.m9226a(spannableStringBuilder, new BackgroundColorSpan(c14244d.m74900a()), i10, i11, 33);
        }
        if (c14244d.m74903d() != null) {
            C2171d.m9226a(spannableStringBuilder, new TypefaceSpan(c14244d.m74903d()), i10, i11, 33);
        }
        int iM74905f = c14244d.m74905f();
        if (iM74905f == 1) {
            C2171d.m9226a(spannableStringBuilder, new AbsoluteSizeSpan((int) c14244d.m74904e(), true), i10, i11, 33);
        } else if (iM74905f == 2) {
            C2171d.m9226a(spannableStringBuilder, new RelativeSizeSpan(c14244d.m74904e()), i10, i11, 33);
        } else if (iM74905f == 3) {
            C2171d.m9226a(spannableStringBuilder, new RelativeSizeSpan(c14244d.m74904e() / 100.0f), i10, i11, 33);
        }
        if (c14244d.m74901b()) {
            spannableStringBuilder.setSpan(new C2168a(), i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m74931f(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m74932g(int i10, int i11, int i12) {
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

    /* JADX INFO: renamed from: h */
    public static List<d> m74933h(List<C14244d> list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C14244d c14244d = list.get(i10);
            int iM74907h = c14244d.m74907h(str, cVar.f78737a, cVar.f78740d, cVar.f78739c);
            if (iM74907h > 0) {
                arrayList.add(new d(iM74907h, c14244d));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static int m74934i(List<C14244d> list, String str, c cVar) {
        List<d> listM74933h = m74933h(list, str, cVar);
        for (int i10 = 0; i10 < listM74933h.size(); i10++) {
            C14244d c14244d = listM74933h.get(i10).f78742b;
            if (c14244d.m74906g() != -1) {
                return c14244d.m74906g();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public static String m74935j(String str) {
        String strTrim = str.trim();
        C15678a.m80389a(!strTrim.isEmpty());
        return C15703m0.m80588G0(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: k */
    public static boolean m74936k(String str) {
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

    /* JADX INFO: renamed from: l */
    public static C20609b m74937l(CharSequence charSequence) {
        e eVar = new e();
        eVar.f78745c = charSequence;
        return eVar.m74962g().m97160a();
    }

    /* JADX INFO: renamed from: m */
    public static C14245e m74938m(String str, Matcher matcher, C15681b0 c15681b0, List<C14244d> list) {
        e eVar = new e();
        try {
            eVar.f78743a = C14249i.m74967c((String) C15678a.m80393e(matcher.group(1)));
            eVar.f78744b = C14249i.m74967c((String) C15678a.m80393e(matcher.group(2)));
            m74941p((String) C15678a.m80393e(matcher.group(3)), eVar);
            StringBuilder sb2 = new StringBuilder();
            String strM80451p = c15681b0.m80451p();
            while (!TextUtils.isEmpty(strM80451p)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strM80451p.trim());
                strM80451p = c15681b0.m80451p();
            }
            eVar.f78745c = m74942q(str, sb2.toString(), list);
            return eVar.m74961a();
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            C15710s.m80717i("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static C14245e m74939n(C15681b0 c15681b0, List<C14244d> list) {
        String strM80451p = c15681b0.m80451p();
        if (strM80451p == null) {
            return null;
        }
        Pattern pattern = f78730a;
        Matcher matcher = pattern.matcher(strM80451p);
        if (matcher.matches()) {
            return m74938m(null, matcher, c15681b0, list);
        }
        String strM80451p2 = c15681b0.m80451p();
        if (strM80451p2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM80451p2);
        if (matcher2.matches()) {
            return m74938m(strM80451p.trim(), matcher2, c15681b0, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static C20609b.b m74940o(String str) {
        e eVar = new e();
        m74941p(str, eVar);
        return eVar.m74962g();
    }

    /* JADX INFO: renamed from: p */
    public static void m74941p(String str, e eVar) {
        Matcher matcher = f78731b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C15678a.m80393e(matcher.group(1));
            String str3 = (String) C15678a.m80393e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m74944s(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f78746d = m74947v(str3);
                } else if ("position".equals(str2)) {
                    m74946u(str3, eVar);
                } else if (MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE.equals(str2)) {
                    eVar.f78752j = C14249i.m74966b(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f78753k = m74948w(str3);
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(str2);
                    sb2.append(SystemInfoUtil.COLON);
                    sb2.append(str3);
                    C15710s.m80717i("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                C15710s.m80717i("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static SpannedString m74942q(String str, String str2, List<C14244d> list) {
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
                    m74927b(str2.substring(i10, iIndexOf), spannableStringBuilder);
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
                int iM74931f = i10 + 1;
                if (iM74931f < str2.length()) {
                    boolean z10 = str2.charAt(iM74931f) == '/';
                    iM74931f = m74931f(str2, iM74931f);
                    int i11 = iM74931f - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iM74931f - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM74935j = m74935j(strSubstring);
                        if (m74936k(strM74935j)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    m74929d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f78737a.equals(strM74935j)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(c.m74953a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iM74931f;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m74929d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m74929d(str, c.m74954b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: r */
    public static int m74943r(String str) {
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
                C15710s.m80717i("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m74944s(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f78749g = m74943r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f78747e = C14249i.m74966b(str);
            eVar.f78748f = 0;
        } else {
            eVar.f78747e = Integer.parseInt(str);
            eVar.f78748f = 1;
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m74945t(String str) {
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
                C15710s.m80717i("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m74946u(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f78751i = m74945t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f78750h = C14249i.m74966b(str);
    }

    /* JADX INFO: renamed from: v */
    public static int m74947v(String str) {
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
                C15710s.m80717i("WebvttCueParser", str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m74948w(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        C15710s.m80717i("WebvttCueParser", str.length() != 0 ? "Invalid 'vertical' value: ".concat(str) : new String("Invalid 'vertical' value: "));
        return Integer.MIN_VALUE;
    }
}
