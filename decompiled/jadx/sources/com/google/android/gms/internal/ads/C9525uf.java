package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9525uf {

    /* JADX INFO: renamed from: a */
    public static final Pattern f57920a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f57921b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    public static final Map f57922c;

    /* JADX INFO: renamed from: d */
    public static final Map f57923d;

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
        f57922c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f57923d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    public static C9301of m56570a(rq2 rq2Var, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String strM55270n = rq2Var.m55270n(charset);
        if (strM55270n != null) {
            Pattern pattern = f57920a;
            Matcher matcher = pattern.matcher(strM55270n);
            if (matcher.matches()) {
                return m56573d(null, matcher, rq2Var, list);
            }
            String strM55270n2 = rq2Var.m55270n(charset);
            if (strM55270n2 != null) {
                Matcher matcher2 = pattern.matcher(strM55270n2);
                if (matcher2.matches()) {
                    return m56573d(strM55270n.trim(), matcher2, rq2Var, list);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static f71 m56571b(String str) {
        C9488tf c9488tf = new C9488tf();
        m56574e(str, c9488tf);
        return c9488tf.m56123a();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX INFO: renamed from: c */
    public static SpannedString m56572c(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < str2.length()) {
            int length = i10 + 1;
            char cCharAt = str2.charAt(i10);
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, length);
                int iIndexOf2 = str2.indexOf(32, length);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(length, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    spannableStringBuilder.append(' ');
                                } else {
                                    StringBuilder sb2 = new StringBuilder(strSubstring.length() + 33);
                                    sb2.append("ignoring unsupported entity: '&");
                                    sb2.append(strSubstring);
                                    sb2.append(";'");
                                    t82.m56035c("WebvttCueParser", sb2.toString());
                                }
                            } else if (strSubstring.equals("amp")) {
                                spannableStringBuilder.append('&');
                            } else {
                                StringBuilder sb3 = new StringBuilder(strSubstring.length() + 33);
                                sb3.append("ignoring unsupported entity: '&");
                                sb3.append(strSubstring);
                                sb3.append(";'");
                                t82.m56035c("WebvttCueParser", sb3.toString());
                            }
                        } else if (strSubstring.equals("lt")) {
                            spannableStringBuilder.append('<');
                        } else {
                            StringBuilder sb4 = new StringBuilder(strSubstring.length() + 33);
                            sb4.append("ignoring unsupported entity: '&");
                            sb4.append(strSubstring);
                            sb4.append(";'");
                            t82.m56035c("WebvttCueParser", sb4.toString());
                        }
                    } else if (strSubstring.equals("gt")) {
                        spannableStringBuilder.append('>');
                    } else {
                        StringBuilder sb5 = new StringBuilder(strSubstring.length() + 33);
                        sb5.append("ignoring unsupported entity: '&");
                        sb5.append(strSubstring);
                        sb5.append(";'");
                        t82.m56035c("WebvttCueParser", sb5.toString());
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i10 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else if (length < str2.length()) {
                char cCharAt2 = str2.charAt(length);
                int iIndexOf3 = str2.indexOf(62, length);
                length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                int i11 = length - 2;
                boolean z10 = str2.charAt(i11) == '/';
                int i12 = i10 + (cCharAt2 == '/' ? 2 : 1);
                if (!z10) {
                    i11 = length - 1;
                }
                String strSubstring2 = str2.substring(i12, i11);
                if (!strSubstring2.trim().isEmpty()) {
                    String strTrim = strSubstring2.trim();
                    g64.m49630a(true ^ strTrim.isEmpty());
                    String str3 = m93.f52494a;
                    String str4 = strTrim.split("[ \\.]", 2)[0];
                    int iHashCode2 = str4.hashCode();
                    if (iHashCode2 == 98 ? str4.equals("b") : !(iHashCode2 == 99 ? !str4.equals(C11807bt.f67028aL) : iHashCode2 == 105 ? !str4.equals(C11807bt.f67025aI) : iHashCode2 == 3650 ? !str4.equals("rt") : iHashCode2 == 3314158 ? !str4.equals("lang") : iHashCode2 == 3511770 ? !str4.equals("ruby") : iHashCode2 == 117 ? !str4.equals(C11807bt.f67030aN) : iHashCode2 != 118 || !str4.equals(C11807bt.f67027aK))) {
                        if (cCharAt2 == '/') {
                            while (!arrayDeque.isEmpty()) {
                                C9413rf c9413rf = (C9413rf) arrayDeque.pop();
                                m56575f(str, c9413rf, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new C9376qf(c9413rf, spannableStringBuilder.length(), null));
                                }
                                if (c9413rf.f55579a.equals(str4)) {
                                    break;
                                }
                            }
                        } else if (!z10) {
                            arrayDeque.push(C9413rf.m55109a(strSubstring2, spannableStringBuilder.length()));
                        }
                    }
                }
            }
            i10 = length;
        }
        while (!arrayDeque.isEmpty()) {
            m56575f(str, (C9413rf) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m56575f(str, C9413rf.m55110b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: d */
    public static C9301of m56573d(String str, Matcher matcher, rq2 rq2Var, List list) {
        C9488tf c9488tf = new C9488tf();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            c9488tf.f56970a = C9637xf.m57820a(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            c9488tf.f56971b = C9637xf.m57820a(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            m56574e(strGroup3, c9488tf);
            StringBuilder sb2 = new StringBuilder();
            String strM55270n = rq2Var.m55270n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strM55270n)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strM55270n.trim());
                strM55270n = rq2Var.m55270n(StandardCharsets.UTF_8);
            }
            c9488tf.f56972c = m56572c(str, sb2.toString(), list);
            return new C9301of(c9488tf.m56123a().m49088r(), c9488tf.f56970a, c9488tf.f56971b);
        } catch (IllegalArgumentException unused) {
            t82.m56035c("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX INFO: renamed from: e */
    public static void m56574e(String str, C9488tf c9488tf) {
        int i10;
        int i11;
        int i12;
        int i13;
        Matcher matcher = f57921b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring) {
                            case "center":
                            case "middle":
                                i13 = 1;
                                break;
                            case "end":
                                i13 = 2;
                                break;
                            case "start":
                                i13 = 0;
                                break;
                            default:
                                t82.m56035c("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                i13 = Integer.MIN_VALUE;
                                break;
                        }
                        c9488tf.f56976g = i13;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        c9488tf.f56974e = C9637xf.m57821b(strGroup2);
                        c9488tf.f56975f = 0;
                    } else {
                        c9488tf.f56974e = Integer.parseInt(strGroup2);
                        c9488tf.f56975f = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            if (!strGroup2.equals("center")) {
                                t82.m56035c("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            }
                            i10 = 2;
                            break;
                        case "end":
                            i10 = 3;
                            break;
                        case "left":
                            i10 = 4;
                            break;
                        case "right":
                            i10 = 5;
                            break;
                        case "start":
                            i10 = 1;
                            break;
                        default:
                            t82.m56035c("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                    }
                    c9488tf.f56973d = i10;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2) {
                            case "line-left":
                                i12 = 0;
                                break;
                            case "center":
                                i12 = 1;
                                break;
                            case "line-right":
                                i12 = 2;
                                break;
                            case "middle":
                                i12 = 1;
                                break;
                            case "end":
                                i12 = 2;
                                break;
                            case "start":
                                i12 = 0;
                                break;
                            default:
                                t82.m56035c("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring2));
                                i12 = Integer.MIN_VALUE;
                                break;
                        }
                        c9488tf.f56978i = i12;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    c9488tf.f56977h = C9637xf.m57821b(strGroup2);
                } else if (MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE.equals(strGroup)) {
                    c9488tf.f56979j = C9637xf.m57821b(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            i11 = 1;
                        } else {
                            t82.m56035c("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i11 = Integer.MIN_VALUE;
                        }
                    } else if (strGroup2.equals("lr")) {
                        i11 = 2;
                    } else {
                        t82.m56035c("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                        i11 = Integer.MIN_VALUE;
                    }
                    c9488tf.f56980k = i11;
                } else {
                    StringBuilder sb2 = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(strGroup);
                    sb2.append(SystemInfoUtil.COLON);
                    sb2.append(strGroup2);
                    t82.m56035c("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                t82.m56035c("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m56575f(String str, C9413rf c9413rf, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i10 = c9413rf.f55580b;
        int length = spannableStringBuilder.length();
        String str2 = c9413rf.f55579a;
        int iHashCode = str2.hashCode();
        int i11 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode == 3511770) {
                        if (!str2.equals("ruby")) {
                            return;
                        }
                        int iM56576g = m56576g(list2, str, c9413rf);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, C9376qf.f54940c);
                        int i12 = i10;
                        int i13 = 0;
                        int length2 = 0;
                        while (i13 < arrayList.size()) {
                            if ("rt".equals(((C9376qf) arrayList.get(i13)).m54680c().f55579a)) {
                                C9376qf c9376qf = (C9376qf) arrayList.get(i13);
                                int iM56576g2 = m56576g(list2, str, c9376qf.m54680c());
                                if (iM56576g2 == i11) {
                                    iM56576g2 = iM56576g != i11 ? iM56576g : 1;
                                }
                                int i14 = c9376qf.m54680c().f55580b - length2;
                                int iM54681d = c9376qf.m54681d() - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i14, iM54681d);
                                spannableStringBuilder.delete(i14, iM54681d);
                                spannableStringBuilder.setSpan(new nd1(charSequenceSubSequence.toString(), iM56576g2), i12, i14, 33);
                                length2 += charSequenceSubSequence.length();
                                i12 = i14;
                            }
                            i13++;
                            i11 = -1;
                        }
                    } else if (iHashCode != 98) {
                        if (iHashCode == 99) {
                            if (!str2.equals(C11807bt.f67028aL)) {
                                return;
                            }
                            for (String str3 : c9413rf.f55582d) {
                                Map map = f57922c;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i10, length, 33);
                                } else {
                                    Map map2 = f57923d;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i10, length, 33);
                                    }
                                }
                            }
                        } else if (iHashCode != 117) {
                            if (iHashCode != 118 || !str2.equals(C11807bt.f67027aK)) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new qg1(c9413rf.f55581c), i10, length, 33);
                            }
                        } else if (!str2.equals(C11807bt.f67030aN)) {
                            return;
                        } else {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                        }
                    } else if (!str2.equals("b")) {
                        return;
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                    }
                } else if (!str2.equals("lang")) {
                    return;
                }
            } else if (!str2.equals(C11807bt.f67025aI)) {
                return;
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        List listM56577h = m56577h(list2, str, c9413rf);
        for (int i15 = 0; i15 < listM56577h.size(); i15++) {
            C9264nf c9264nf = ((C9450sf) listM56577h.get(i15)).f56407b;
            if (c9264nf != null) {
                if (c9264nf.m53433g() != -1) {
                    oe1.m53823a(spannableStringBuilder, new StyleSpan(c9264nf.m53433g()), i10, length, 33);
                }
                if (c9264nf.m53434h()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                }
                if (c9264nf.m53442p()) {
                    oe1.m53823a(spannableStringBuilder, new ForegroundColorSpan(c9264nf.m53440n()), i10, length, 33);
                }
                if (c9264nf.m53445s()) {
                    oe1.m53823a(spannableStringBuilder, new BackgroundColorSpan(c9264nf.m53443q()), i10, length, 33);
                }
                if (c9264nf.m53438l() != null) {
                    oe1.m53823a(spannableStringBuilder, new TypefaceSpan(c9264nf.m53438l()), i10, length, 33);
                }
                int iM53448v = c9264nf.m53448v();
                if (iM53448v == 1) {
                    oe1.m53823a(spannableStringBuilder, new AbsoluteSizeSpan((int) c9264nf.m53449w(), true), i10, length, 33);
                } else if (iM53448v == 2) {
                    oe1.m53823a(spannableStringBuilder, new RelativeSizeSpan(c9264nf.m53449w()), i10, length, 33);
                } else if (iM53448v == 3) {
                    oe1.m53823a(spannableStringBuilder, new RelativeSizeSpan(c9264nf.m53449w() / 100.0f), i10, length, 33);
                }
                if (c9264nf.m53427A()) {
                    spannableStringBuilder.setSpan(new mc1(), i10, length, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m56576g(List list, String str, C9413rf c9413rf) {
        List listM56577h = m56577h(list, str, c9413rf);
        for (int i10 = 0; i10 < listM56577h.size(); i10++) {
            C9264nf c9264nf = ((C9450sf) listM56577h.get(i10)).f56407b;
            if (c9264nf.m53451y() != -1) {
                return c9264nf.m53451y();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static List m56577h(List list, String str, C9413rf c9413rf) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C9264nf c9264nf = (C9264nf) list.get(i10);
            int iM53432f = c9264nf.m53432f(str, c9413rf.f55579a, c9413rf.f55582d, c9413rf.f55581c);
            if (iM53432f > 0) {
                arrayList.add(new C9450sf(iM53432f, c9264nf));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
