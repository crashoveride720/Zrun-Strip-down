package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.we */
/* JADX INFO: loaded from: classes4.dex */
public final class C9599we implements InterfaceC8817be {

    /* JADX INFO: renamed from: d */
    public static final Pattern f59047d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e */
    public static final Pattern f59048e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a */
    public final StringBuilder f59049a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public final ArrayList f59050b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final rq2 f59051c = new rq2();

    /* JADX INFO: renamed from: b */
    public static float m57366b(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        C18246q0.m88765a();
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: c */
    public static long m57367c(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i10 + 2);
        strGroup2.getClass();
        long j11 = j10 + (Long.parseLong(strGroup2) * 60000);
        String strGroup3 = matcher.group(i10 + 3);
        strGroup3.getClass();
        long j12 = j11 + (Long.parseLong(strGroup3) * 1000);
        String strGroup4 = matcher.group(i10 + 4);
        if (strGroup4 != null) {
            j12 += Long.parseLong(strGroup4);
        }
        return j12 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        rq2 rq2Var;
        String str;
        g81 g81VarM49088r;
        C9599we c9599we = this;
        rq2 rq2Var2 = c9599we.f59051c;
        rq2Var2.m55232A(bArr, i10 + i11);
        rq2Var2.m55238G(i10);
        Charset charsetM55274r = rq2Var2.m55274r();
        if (charsetM55274r == null) {
            charsetM55274r = StandardCharsets.UTF_8;
        }
        while (true) {
            String strM55270n = rq2Var2.m55270n(charsetM55274r);
            if (strM55270n == null) {
                return;
            }
            if (strM55270n.isEmpty()) {
                rq2Var = rq2Var2;
            } else {
                try {
                    Integer.parseInt(strM55270n);
                    rq2 rq2Var3 = c9599we.f59051c;
                    String strM55270n2 = rq2Var3.m55270n(charsetM55274r);
                    if (strM55270n2 == null) {
                        t82.m56035c("SubripParser", "Unexpected end");
                        return;
                    }
                    Matcher matcher = f59047d.matcher(strM55270n2);
                    if (matcher.matches()) {
                        long jM57367c = m57367c(matcher, 1);
                        long jM57367c2 = m57367c(matcher, 6);
                        StringBuilder sb2 = c9599we.f59049a;
                        int i12 = 0;
                        sb2.setLength(0);
                        ArrayList arrayList = c9599we.f59050b;
                        arrayList.clear();
                        String strM55270n3 = rq2Var3.m55270n(charsetM55274r);
                        while (!TextUtils.isEmpty(strM55270n3)) {
                            if (sb2.length() > 0) {
                                sb2.append("<br>");
                            }
                            String strTrim = strM55270n3.trim();
                            StringBuilder sb3 = new StringBuilder(strTrim);
                            Matcher matcher2 = f59048e.matcher(strTrim);
                            int i13 = i12;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList.add(strGroup);
                                int iStart = matcher2.start() - i13;
                                int length = strGroup.length();
                                sb3.replace(iStart, iStart + length, "");
                                i13 += length;
                                rq2Var2 = rq2Var2;
                            }
                            sb2.append(sb3.toString());
                            strM55270n3 = rq2Var3.m55270n(charsetM55274r);
                            i12 = 0;
                        }
                        rq2Var = rq2Var2;
                        Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                        int i14 = 0;
                        while (true) {
                            if (i14 < arrayList.size()) {
                                str = (String) arrayList.get(i14);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i14++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        f71 f71Var = new f71();
                        f71Var.m49071a(spannedFromHtml);
                        if (str == null) {
                            g81VarM49088r = f71Var.m49088r();
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (!str.equals("{\\an1}")) {
                                        f71Var.m49080j(1);
                                    } else {
                                        f71Var.m49080j(0);
                                    }
                                    break;
                                case -685620648:
                                    if (!str.equals("{\\an3}")) {
                                        f71Var.m49080j(1);
                                    } else {
                                        f71Var.m49080j(2);
                                    }
                                    break;
                                case -685620617:
                                    if (!str.equals("{\\an4}")) {
                                        f71Var.m49080j(1);
                                    } else {
                                        f71Var.m49080j(0);
                                    }
                                    break;
                                case -685620555:
                                    if (!str.equals("{\\an6}")) {
                                        f71Var.m49080j(1);
                                    } else {
                                        f71Var.m49080j(2);
                                    }
                                    break;
                                case -685620524:
                                    if (!str.equals("{\\an7}")) {
                                        f71Var.m49080j(1);
                                    } else {
                                        f71Var.m49080j(0);
                                    }
                                    break;
                                case -685620462:
                                    if (!str.equals("{\\an9}")) {
                                        f71Var.m49080j(1);
                                    } else {
                                        f71Var.m49080j(2);
                                    }
                                    break;
                                default:
                                    f71Var.m49080j(1);
                                    break;
                            }
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (!str.equals("{\\an1}")) {
                                        f71Var.m49077g(1);
                                    } else {
                                        f71Var.m49077g(2);
                                    }
                                    break;
                                case -685620679:
                                    if (!str.equals("{\\an2}")) {
                                        f71Var.m49077g(1);
                                    } else {
                                        f71Var.m49077g(2);
                                    }
                                    break;
                                case -685620648:
                                    if (!str.equals("{\\an3}")) {
                                        f71Var.m49077g(1);
                                    } else {
                                        f71Var.m49077g(2);
                                    }
                                    break;
                                case -685620524:
                                    if (!str.equals("{\\an7}")) {
                                        f71Var.m49077g(1);
                                    } else {
                                        f71Var.m49077g(0);
                                    }
                                    break;
                                case -685620493:
                                    if (!str.equals("{\\an8}")) {
                                        f71Var.m49077g(1);
                                    } else {
                                        f71Var.m49077g(0);
                                    }
                                    break;
                                case -685620462:
                                    if (!str.equals("{\\an9}")) {
                                        f71Var.m49077g(1);
                                    } else {
                                        f71Var.m49077g(0);
                                    }
                                    break;
                                default:
                                    f71Var.m49077g(1);
                                    break;
                            }
                            f71Var.m49079i(m57366b(f71Var.m49081k()));
                            f71Var.m49076f(m57366b(f71Var.m49078h()), 0);
                            g81VarM49088r = f71Var.m49088r();
                        }
                        ev1Var.mo48188a(new C9448sd(m94.m52736s(g81VarM49088r), jM57367c, jM57367c2 - jM57367c));
                    } else {
                        rq2Var = rq2Var2;
                        t82.m56035c("SubripParser", "Skipping invalid timing: ".concat(strM55270n2));
                    }
                } catch (NumberFormatException unused) {
                    rq2Var = rq2Var2;
                    t82.m56035c("SubripParser", "Skipping invalid index: ".concat(strM55270n));
                }
            }
            c9599we = this;
            rq2Var2 = rq2Var;
        }
    }
}
