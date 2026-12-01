package p283dd;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p416jg.C14880c;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p755yc.AbstractC20612e;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: dd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13060a extends AbstractC20612e {

    /* JADX INFO: renamed from: t */
    public static final Pattern f73673t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: o */
    public final boolean f73674o;

    /* JADX INFO: renamed from: p */
    public final C13061b f73675p;

    /* JADX INFO: renamed from: q */
    public Map<String, C13062c> f73676q;

    /* JADX INFO: renamed from: r */
    public float f73677r;

    /* JADX INFO: renamed from: s */
    public float f73678s;

    public C13060a(List<byte[]> list) {
        super("SsaDecoder");
        this.f73677r = -3.4028235E38f;
        this.f73678s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f73674o = false;
            this.f73675p = null;
            return;
        }
        this.f73674o = true;
        String strM80575A = C15703m0.m80575A(list.get(0));
        C15678a.m80389a(strM80575A.startsWith("Format:"));
        this.f73675p = (C13061b) C15678a.m80393e(C13061b.m70341a(strM80575A));
        m70339G(new C15681b0(list.get(1)));
    }

    /* JADX INFO: renamed from: B */
    public static int m70329B(long j10, List<Long> list, List<List<C20609b>> list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (list.get(size).longValue() == j10) {
                return size;
            }
            if (list.get(size).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList(list2.get(i10 - 1)));
        return i10;
    }

    /* JADX INFO: renamed from: C */
    public static float m70330C(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: D */
    public static C20609b m70331D(String str, C13062c c13062c, C13062c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        C20609b.b bVarM97174o = new C20609b.b().m97174o(spannableString);
        if (c13062c != null) {
            if (c13062c.f73686c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c13062c.f73686c.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = c13062c.f73687d;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                bVarM97174o.m97176q(f12 / f11, 1);
            }
            boolean z10 = c13062c.f73688e;
            if (z10 && c13062c.f73689f) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (c13062c.f73689f) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (c13062c.f73690g) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (c13062c.f73691h) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = bVar.f73705a;
        if (i10 == -1) {
            i10 = c13062c != null ? c13062c.f73685b : -1;
        }
        bVarM97174o.m97175p(m70336M(i10)).m97171l(m70335L(i10)).m97168i(m70334K(i10));
        PointF pointF = bVar.f73706b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            bVarM97174o.m97170k(m70330C(bVarM97174o.m97163d()));
            bVarM97174o.m97167h(m70330C(bVarM97174o.m97162c()), 0);
        } else {
            bVarM97174o.m97170k(pointF.x / f10);
            bVarM97174o.m97167h(bVar.f73706b.y / f11, 0);
        }
        return bVarM97174o.m97160a();
    }

    /* JADX INFO: renamed from: I */
    public static Map<String, C13062c> m70332I(C15681b0 c15681b0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C13062c.a aVarM70349a = null;
        while (true) {
            String strM80451p = c15681b0.m80451p();
            if (strM80451p == null || (c15681b0.m80436a() != 0 && c15681b0.m80443h() == 91)) {
                break;
            }
            if (strM80451p.startsWith("Format:")) {
                aVarM70349a = C13062c.a.m70349a(strM80451p);
            } else if (strM80451p.startsWith("Style:")) {
                if (aVarM70349a == null) {
                    C15710s.m80717i("SsaDecoder", strM80451p.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strM80451p) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    C13062c c13062cM70343b = C13062c.m70343b(strM80451p, aVarM70349a);
                    if (c13062cM70343b != null) {
                        linkedHashMap.put(c13062cM70343b.f73684a, c13062cM70343b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: J */
    public static long m70333J(String str) {
        Matcher matcher = f73673t.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) C15703m0.m80634j(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) C15703m0.m80634j(matcher.group(2))) * 60000000) + (Long.parseLong((String) C15703m0.m80634j(matcher.group(3))) * 1000000) + (Long.parseLong((String) C15703m0.m80634j(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: K */
    public static int m70334K(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(i10);
                C15710s.m80717i("SsaDecoder", sb2.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    /* JADX INFO: renamed from: L */
    public static int m70335L(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(i10);
                C15710s.m80717i("SsaDecoder", sb2.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    /* JADX INFO: renamed from: M */
    public static Layout.Alignment m70336M(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(i10);
                C15710s.m80717i("SsaDecoder", sb2.toString());
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m70337E(String str, C13061b c13061b, List<List<C20609b>> list, List<Long> list2) {
        int i10;
        C15678a.m80389a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(SystemInfoUtil.COMMA, c13061b.f73683e);
        if (strArrSplit.length != c13061b.f73683e) {
            C15710s.m80717i("SsaDecoder", str.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(str) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long jM70333J = m70333J(strArrSplit[c13061b.f73679a]);
        if (jM70333J == -9223372036854775807L) {
            C15710s.m80717i("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        long jM70333J2 = m70333J(strArrSplit[c13061b.f73680b]);
        if (jM70333J2 == -9223372036854775807L) {
            C15710s.m80717i("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        Map<String, C13062c> map = this.f73676q;
        C13062c c13062c = (map == null || (i10 = c13061b.f73681c) == -1) ? null : map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[c13061b.f73682d];
        C20609b c20609bM70331D = m70331D(C13062c.b.m70353d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c13062c, C13062c.b.m70351b(str2), this.f73677r, this.f73678s);
        int iM70329B = m70329B(jM70333J2, list2, list);
        for (int iM70329B2 = m70329B(jM70333J, list2, list); iM70329B2 < iM70329B; iM70329B2++) {
            list.get(iM70329B2).add(c20609bM70331D);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m70338F(C15681b0 c15681b0, List<List<C20609b>> list, List<Long> list2) {
        C13061b c13061bM70341a = this.f73674o ? this.f73675p : null;
        while (true) {
            String strM80451p = c15681b0.m80451p();
            if (strM80451p == null) {
                return;
            }
            if (strM80451p.startsWith("Format:")) {
                c13061bM70341a = C13061b.m70341a(strM80451p);
            } else if (strM80451p.startsWith("Dialogue:")) {
                if (c13061bM70341a == null) {
                    C15710s.m80717i("SsaDecoder", strM80451p.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strM80451p) : new String("Skipping dialogue line before complete format: "));
                } else {
                    m70337E(strM80451p, c13061bM70341a, list, list2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m70339G(C15681b0 c15681b0) {
        while (true) {
            String strM80451p = c15681b0.m80451p();
            if (strM80451p == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM80451p)) {
                m70340H(c15681b0);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM80451p)) {
                this.f73676q = m70332I(c15681b0);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM80451p)) {
                C15710s.m80714f("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM80451p)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m70340H(C15681b0 c15681b0) {
        while (true) {
            String strM80451p = c15681b0.m80451p();
            if (strM80451p == null) {
                return;
            }
            if (c15681b0.m80436a() != 0 && c15681b0.m80443h() == 91) {
                return;
            }
            String[] strArrSplit = strM80451p.split(SystemInfoUtil.COLON);
            if (strArrSplit.length == 2) {
                String strM77251e = C14880c.m77251e(strArrSplit[0].trim());
                strM77251e.getClass();
                if (strM77251e.equals("playresx")) {
                    this.f73677r = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM77251e.equals("playresy")) {
                    try {
                        this.f73678s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C15681b0 c15681b0 = new C15681b0(bArr, i10);
        if (!this.f73674o) {
            m70339G(c15681b0);
        }
        m70338F(c15681b0, arrayList, arrayList2);
        return new C13063d(arrayList, arrayList2);
    }
}
