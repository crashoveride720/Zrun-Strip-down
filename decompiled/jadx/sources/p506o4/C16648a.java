package p506o4;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kg.AbstractC15407z;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p614rp.C18246q0;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: o4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16648a implements InterfaceC14753s {

    /* JADX INFO: renamed from: d */
    public static final Pattern f86539d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e */
    public static final Pattern f86540e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a */
    public final StringBuilder f86541a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> f86542b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final C18615i0 f86543c = new C18615i0();

    /* JADX INFO: renamed from: e */
    private Charset m83455e(C18615i0 c18615i0) {
        Charset charsetM90106V = c18615i0.m90106V();
        return charsetM90106V != null ? charsetM90106V : StandardCharsets.UTF_8;
    }

    /* JADX INFO: renamed from: f */
    public static float m83456f(int i10) {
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

    /* JADX INFO: renamed from: g */
    public static long m83457g(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) C18598a.m90016e(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) C18598a.m90016e(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        StringBuilder sb2;
        String str;
        this.f86543c.m90109Y(bArr, i10 + i11);
        this.f86543c.m90112a0(i10);
        Charset charsetM83455e = m83455e(this.f86543c);
        long j10 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f80382a == -9223372036854775807L || !bVar.f80383b) ? null : new ArrayList();
        while (true) {
            String strM90135x = this.f86543c.m90135x(charsetM83455e);
            if (strM90135x == null) {
                break;
            }
            if (!strM90135x.isEmpty()) {
                try {
                    Integer.parseInt(strM90135x);
                    String strM90135x2 = this.f86543c.m90135x(charsetM83455e);
                    if (strM90135x2 == null) {
                        C18642w.m90344i("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f86539d.matcher(strM90135x2);
                    if (matcher.matches()) {
                        long jM83457g = m83457g(matcher, 1);
                        long jM83457g2 = m83457g(matcher, 6);
                        int i12 = 0;
                        this.f86541a.setLength(0);
                        this.f86542b.clear();
                        String strM90135x3 = this.f86543c.m90135x(charsetM83455e);
                        while (true) {
                            boolean zIsEmpty = TextUtils.isEmpty(strM90135x3);
                            sb2 = this.f86541a;
                            if (zIsEmpty) {
                                break;
                            }
                            if (sb2.length() > 0) {
                                this.f86541a.append("<br>");
                            }
                            this.f86541a.append(m83459h(strM90135x3, this.f86542b));
                            strM90135x3 = this.f86543c.m90135x(charsetM83455e);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                        while (true) {
                            if (i12 >= this.f86542b.size()) {
                                str = null;
                                break;
                            }
                            str = this.f86542b.get(i12);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        long j11 = j10;
                        long j12 = bVar.f80382a;
                        if (j12 == j11 || jM83457g2 >= j12) {
                            interfaceC18624n.accept(new C14739e(AbstractC15407z.m79720D(m83458d(spannedFromHtml, str)), jM83457g, jM83457g2 - jM83457g));
                        } else if (arrayList != null) {
                            arrayList.add(new C14739e(AbstractC15407z.m79720D(m83458d(spannedFromHtml, str)), jM83457g, jM83457g2 - jM83457g));
                        }
                        j10 = j11;
                    } else {
                        C18642w.m90344i("SubripParser", "Skipping invalid timing: ".concat(strM90135x2));
                    }
                } catch (NumberFormatException unused) {
                    C18642w.m90344i("SubripParser", "Skipping invalid index: ".concat(strM90135x));
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC18624n.accept((C14739e) it.next());
            }
        }
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX INFO: renamed from: d */
    public final C18339a m83458d(Spanned spanned, String str) {
        C18339a.b bVarM89019o = new C18339a.b().m89019o(spanned);
        if (str == null) {
            return bVarM89019o.m89005a();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    bVarM89019o.m89016l(1);
                } else {
                    bVarM89019o.m89016l(0);
                }
                break;
            case -685620679:
                str.equals("{\\an2}");
                bVarM89019o.m89016l(1);
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    bVarM89019o.m89016l(1);
                } else {
                    bVarM89019o.m89016l(2);
                }
                break;
            case -685620617:
                if (!str.equals("{\\an4}")) {
                    bVarM89019o.m89016l(1);
                } else {
                    bVarM89019o.m89016l(0);
                }
                break;
            case -685620586:
                str.equals("{\\an5}");
                bVarM89019o.m89016l(1);
                break;
            case -685620555:
                if (!str.equals("{\\an6}")) {
                    bVarM89019o.m89016l(1);
                } else {
                    bVarM89019o.m89016l(2);
                }
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    bVarM89019o.m89016l(1);
                } else {
                    bVarM89019o.m89016l(0);
                }
                break;
            case -685620493:
                str.equals("{\\an8}");
                bVarM89019o.m89016l(1);
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    bVarM89019o.m89016l(1);
                } else {
                    bVarM89019o.m89016l(2);
                }
                break;
            default:
                bVarM89019o.m89016l(1);
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    bVarM89019o.m89013i(1);
                } else {
                    bVarM89019o.m89013i(2);
                }
                break;
            case -685620679:
                if (!str.equals("{\\an2}")) {
                    bVarM89019o.m89013i(1);
                } else {
                    bVarM89019o.m89013i(2);
                }
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    bVarM89019o.m89013i(1);
                } else {
                    bVarM89019o.m89013i(2);
                }
                break;
            case -685620617:
                str.equals("{\\an4}");
                bVarM89019o.m89013i(1);
                break;
            case -685620586:
                str.equals("{\\an5}");
                bVarM89019o.m89013i(1);
                break;
            case -685620555:
                str.equals("{\\an6}");
                bVarM89019o.m89013i(1);
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    bVarM89019o.m89013i(1);
                } else {
                    bVarM89019o.m89013i(0);
                }
                break;
            case -685620493:
                if (!str.equals("{\\an8}")) {
                    bVarM89019o.m89013i(1);
                } else {
                    bVarM89019o.m89013i(0);
                }
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    bVarM89019o.m89013i(1);
                } else {
                    bVarM89019o.m89013i(0);
                }
                break;
            default:
                bVarM89019o.m89013i(1);
                break;
        }
        return bVarM89019o.m89015k(m83456f(bVarM89019o.m89008d())).m89012h(m83456f(bVarM89019o.m89007c()), 0).m89005a();
    }

    /* JADX INFO: renamed from: h */
    public final String m83459h(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f86540e.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }
}
