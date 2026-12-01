package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11759a0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.re */
/* JADX INFO: loaded from: classes4.dex */
public final class C9412re implements InterfaceC8817be {

    /* JADX INFO: renamed from: g */
    public static final Pattern f55567g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a */
    public final boolean f55568a;

    /* JADX INFO: renamed from: b */
    public final C9375qe f55569b;

    /* JADX INFO: renamed from: d */
    public Map f55571d;

    /* JADX INFO: renamed from: e */
    public float f55572e = -3.4028235E38f;

    /* JADX INFO: renamed from: f */
    public float f55573f = -3.4028235E38f;

    /* JADX INFO: renamed from: c */
    public final rq2 f55570c = new rq2();

    public C9412re(List list) {
        if (list == null || list.isEmpty()) {
            this.f55568a = false;
            this.f55569b = null;
            return;
        }
        this.f55568a = true;
        String strM52689J = m93.m52689J((byte[]) list.get(0));
        g64.m49630a(strM52689J.startsWith("Format:"));
        C9375qe c9375qeM54673a = C9375qe.m54673a(strM52689J);
        c9375qeM54673a.getClass();
        this.f55569b = c9375qeM54673a;
        m55103b(new rq2((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: c */
    public static long m55100c(String str) {
        Matcher matcher = f55567g.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = m93.f52494a;
        long j10 = Long.parseLong(strGroup) * 3600000000L;
        long j11 = Long.parseLong(matcher.group(2)) * 60000000;
        return j10 + j11 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX INFO: renamed from: d */
    public static float m55101d(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: e */
    public static int m55102e(long j10, List list, List list2) {
        int i10;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i10 - 1)));
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x030e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        C9375qe c9375qeM54673a;
        C9375qe c9375qe;
        int i12;
        Layout.Alignment alignment;
        int i13;
        int i14;
        int i15;
        Integer num;
        int i16;
        C9412re c9412re = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rq2 rq2Var = c9412re.f55570c;
        rq2Var.m55232A(bArr, i10 + i11);
        rq2Var.m55238G(i10);
        Charset charsetM55274r = rq2Var.m55274r();
        if (charsetM55274r == null) {
            charsetM55274r = StandardCharsets.UTF_8;
        }
        if (c9412re.f55568a) {
            c9375qeM54673a = c9412re.f55569b;
        } else {
            c9412re.m55103b(rq2Var, charsetM55274r);
            c9375qeM54673a = null;
        }
        while (true) {
            String strM55270n = rq2Var.m55270n(charsetM55274r);
            if (strM55270n == null) {
                int i17 = 0;
                while (i17 < arrayList.size()) {
                    List list = (List) arrayList.get(i17);
                    if (list.isEmpty()) {
                        if (i17 == 0) {
                            i17 = 0;
                            if (i17 != arrayList.size() - 1) {
                                C11759a0.m64510a();
                                return;
                            } else {
                                long jLongValue = ((Long) arrayList2.get(i17)).longValue();
                                ev1Var.mo48188a(new C9448sd(list, jLongValue, ((Long) arrayList2.get(i17 + 1)).longValue() - jLongValue));
                            }
                        }
                    } else if (i17 != arrayList.size() - 1) {
                        C11759a0.m64510a();
                        return;
                    } else {
                        long jLongValue2 = ((Long) arrayList2.get(i17)).longValue();
                        ev1Var.mo48188a(new C9448sd(list, jLongValue2, ((Long) arrayList2.get(i17 + 1)).longValue() - jLongValue2));
                    }
                    i17++;
                }
                return;
            }
            if (strM55270n.startsWith("Format:")) {
                c9375qeM54673a = C9375qe.m54673a(strM55270n);
            } else {
                if (strM55270n.startsWith("Dialogue:")) {
                    if (c9375qeM54673a == null) {
                        t82.m56035c("SsaParser", "Skipping dialogue line before complete format: ".concat(strM55270n));
                    } else {
                        g64.m49630a(strM55270n.startsWith("Dialogue:"));
                        String strSubstring = strM55270n.substring(9);
                        int i18 = c9375qeM54673a.f54929f;
                        String[] strArrSplit = strSubstring.split(SystemInfoUtil.COMMA, i18);
                        if (strArrSplit.length != i18) {
                            t82.m56035c("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strM55270n));
                        } else {
                            int i19 = c9375qeM54673a.f54924a;
                            if (i19 != -1) {
                                try {
                                    i12 = Integer.parseInt(strArrSplit[i19].trim());
                                } catch (RuntimeException unused) {
                                    t82.m56035c("SsaParser", "Fail to parse layer: ".concat(String.valueOf(strArrSplit[c9375qeM54673a.f54924a])));
                                    i12 = 0;
                                }
                            } else {
                                i12 = 0;
                            }
                            long jM55100c = m55100c(strArrSplit[c9375qeM54673a.f54925b]);
                            if (jM55100c == -9223372036854775807L) {
                                t82.m56035c("SsaParser", "Skipping invalid timing: ".concat(strM55270n));
                            } else {
                                long jM55100c2 = m55100c(strArrSplit[c9375qeM54673a.f54926c]);
                                if (jM55100c2 == -9223372036854775807L || jM55100c2 <= jM55100c) {
                                    c9375qe = c9375qeM54673a;
                                    rq2Var = rq2Var;
                                    t82.m56035c("SsaParser", "Skipping invalid timing: ".concat(strM55270n));
                                } else {
                                    Map map = c9412re.f55571d;
                                    C9561ve c9561ve = (map == null || (i16 = c9375qeM54673a.f54927d) == -1) ? null : (C9561ve) map.get(strArrSplit[i16].trim());
                                    String str = strArrSplit[c9375qeM54673a.f54928e];
                                    C9487te c9487teM56111a = C9487te.m56111a(str);
                                    String strReplace = C9487te.m56112b(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f10 = c9412re.f55572e;
                                    float f11 = c9412re.f55573f;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    f71 f71Var = new f71();
                                    f71Var.m49071a(spannableString);
                                    f71Var.m49087q(i12);
                                    if (c9561ve != null) {
                                        Integer num2 = c9561ve.f58427c;
                                        c9375qe = c9375qeM54673a;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (c9561ve.f58434j == 3 && (num = c9561ve.f58428d) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f12 = c9561ve.f58429e;
                                        if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                                            f71Var.m49082l(f12 / f11, 1);
                                        }
                                        boolean z10 = c9561ve.f58430f;
                                        if (z10 && c9561ve.f58431g) {
                                            i14 = 0;
                                            i15 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i14 = 0;
                                            i15 = 33;
                                            if (z10) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (c9561ve.f58431g) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (c9561ve.f58432h) {
                                            spannableString.setSpan(new UnderlineSpan(), i14, spannableString.length(), i15);
                                        }
                                        if (c9561ve.f58433i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i14, spannableString.length(), i15);
                                        }
                                    } else {
                                        c9375qe = c9375qeM54673a;
                                        rq2Var = rq2Var;
                                        f10 = f10;
                                    }
                                    int i20 = c9487teM56111a.f56964a;
                                    if (i20 == -1) {
                                        i20 = c9561ve != null ? c9561ve.f58426b : -1;
                                    }
                                    switch (i20) {
                                        case 0:
                                        default:
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(i20).length() + 19);
                                            sb2.append("Unknown alignment: ");
                                            sb2.append(i20);
                                            t82.m56035c("SsaParser", sb2.toString());
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    f71Var.m49074d(alignment);
                                    int i21 = Integer.MIN_VALUE;
                                    switch (i20) {
                                        case 0:
                                        default:
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(i20).length() + 19);
                                            sb3.append("Unknown alignment: ");
                                            sb3.append(i20);
                                            t82.m56035c("SsaParser", sb3.toString());
                                        case -1:
                                            i13 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i13 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i13 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i13 = 2;
                                            break;
                                    }
                                    f71Var.m49080j(i13);
                                    switch (i20) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(i20).length() + 19);
                                            sb4.append("Unknown alignment: ");
                                            sb4.append(i20);
                                            t82.m56035c("SsaParser", sb4.toString());
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i21 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i21 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i21 = 0;
                                            break;
                                    }
                                    f71Var.m49077g(i21);
                                    PointF pointF = c9487teM56111a.f56965b;
                                    if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
                                        f71Var.m49079i(m55101d(f71Var.m49081k()));
                                        f71Var.m49076f(m55101d(f71Var.m49078h()), 0);
                                    } else {
                                        f71Var.m49079i(pointF.x / f10);
                                        f71Var.m49076f(pointF.y / f11, 0);
                                    }
                                    g81 g81VarM49088r = f71Var.m49088r();
                                    int iM55102e = m55102e(jM55100c2, arrayList2, arrayList);
                                    for (int iM55102e2 = m55102e(jM55100c, arrayList2, arrayList); iM55102e2 < iM55102e; iM55102e2++) {
                                        ((List) arrayList.get(iM55102e2)).add(g81VarM49088r);
                                    }
                                }
                            }
                        }
                    }
                    c9375qe = c9375qeM54673a;
                    rq2Var = rq2Var;
                } else {
                    c9375qe = c9375qeM54673a;
                    rq2Var = rq2Var;
                }
                c9412re = this;
                charsetM55274r = charsetM55274r;
                c9375qeM54673a = c9375qe;
                rq2Var = rq2Var;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public final void m55103b(rq2 rq2Var, Charset charset) {
        while (true) {
            String strM55270n = rq2Var.m55270n(charset);
            if (strM55270n == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM55270n)) {
                while (true) {
                    String strM55270n2 = rq2Var.m55270n(charset);
                    if (strM55270n2 == null || (rq2Var.m55234C() != 0 && rq2Var.m55246O(charset) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strM55270n2.split(SystemInfoUtil.COLON);
                    if (strArrSplit.length == 2) {
                        String strM53735a = o54.m53735a(strArrSplit[0].trim());
                        switch (strM53735a.hashCode()) {
                            case 1879649548:
                                if (strM53735a.equals("playresx")) {
                                    this.f55572e = Float.parseFloat(strArrSplit[1].trim());
                                }
                                break;
                            case 1879649549:
                                if (strM53735a.equals("playresy")) {
                                    try {
                                        this.f55573f = Float.parseFloat(strArrSplit[1].trim());
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                break;
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM55270n)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C9449se c9449seM55621a = null;
                while (true) {
                    String strM55270n3 = rq2Var.m55270n(charset);
                    if (strM55270n3 != null && (rq2Var.m55234C() == 0 || rq2Var.m55246O(charset) != 91)) {
                        if (strM55270n3.startsWith("Format:")) {
                            c9449seM55621a = C9449se.m55621a(strM55270n3);
                        } else if (strM55270n3.startsWith("Style:")) {
                            if (c9449seM55621a == null) {
                                t82.m56035c("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strM55270n3));
                            } else {
                                C9561ve c9561veM56946a = C9561ve.m56946a(strM55270n3, c9449seM55621a);
                                if (c9561veM56946a != null) {
                                    linkedHashMap.put(c9561veM56946a.f58425a, c9561veM56946a);
                                }
                            }
                        }
                    }
                }
                this.f55571d = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strM55270n)) {
                t82.m56034b("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM55270n)) {
                return;
            }
        }
    }
}
