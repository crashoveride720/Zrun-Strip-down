package p488n4;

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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p416jg.C14880c;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: n4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C16383b implements InterfaceC14753s {

    /* JADX INFO: renamed from: g */
    public static final Pattern f85658g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a */
    public final boolean f85659a;

    /* JADX INFO: renamed from: b */
    public final C16382a f85660b;

    /* JADX INFO: renamed from: d */
    public Map<String, C16384c> f85662d;

    /* JADX INFO: renamed from: e */
    public float f85663e = -3.4028235E38f;

    /* JADX INFO: renamed from: f */
    public float f85664f = -3.4028235E38f;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f85661c = new C18615i0();

    public C16383b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f85659a = false;
            this.f85660b = null;
            return;
        }
        this.f85659a = true;
        String strM90360F = C18643w0.m90360F(list.get(0));
        C18598a.m90012a(strM90360F.startsWith("Format:"));
        this.f85660b = (C16382a) C18598a.m90016e(C16382a.m82503a(strM90360F));
        m82515j(new C18615i0(list.get(1)), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: d */
    public static int m82504d(long j10, List<Long> list, List<List<C18339a>> list2) {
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

    /* JADX INFO: renamed from: e */
    public static float m82505e(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: f */
    public static C18339a m82506f(String str, int i10, C16384c c16384c, C16384c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        C18339a.b bVarM89024t = new C18339a.b().m89019o(spannableString).m89024t(i10);
        if (c16384c != null) {
            if (c16384c.f85667c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c16384c.f85667c.intValue()), 0, spannableString.length(), 33);
            }
            if (c16384c.f85674j == 3 && c16384c.f85668d != null) {
                spannableString.setSpan(new BackgroundColorSpan(c16384c.f85668d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = c16384c.f85669e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                bVarM89024t.m89021q(f12 / f11, 1);
            }
            boolean z10 = c16384c.f85670f;
            if (z10 && c16384c.f85671g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (c16384c.f85671g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (c16384c.f85672h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (c16384c.f85673i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i11 = bVar.f85690a;
        if (i11 == -1) {
            i11 = c16384c != null ? c16384c.f85666b : -1;
        }
        bVarM89024t.m89020p(m82511p(i11)).m89016l(m82510o(i11)).m89013i(m82509n(i11));
        PointF pointF = bVar.f85691b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            bVarM89024t.m89015k(m82505e(bVarM89024t.m89008d()));
            bVarM89024t.m89012h(m82505e(bVarM89024t.m89007c()), 0);
        } else {
            bVarM89024t.m89015k(pointF.x / f10);
            bVarM89024t.m89012h(bVar.f85691b.y / f11, 0);
        }
        return bVarM89024t.m89005a();
    }

    /* JADX INFO: renamed from: l */
    public static Map<String, C16384c> m82507l(C18615i0 c18615i0, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C16384c.a aVarM82526a = null;
        while (true) {
            String strM90135x = c18615i0.m90135x(charset);
            if (strM90135x == null || (c18615i0.m90111a() != 0 && c18615i0.m90123l(charset) == 91)) {
                break;
            }
            if (strM90135x.startsWith("Format:")) {
                aVarM82526a = C16384c.a.m82526a(strM90135x);
            } else if (strM90135x.startsWith("Style:")) {
                if (aVarM82526a == null) {
                    C18642w.m90344i("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strM90135x));
                } else {
                    C16384c c16384cM82518b = C16384c.m82518b(strM90135x, aVarM82526a);
                    if (c16384cM82518b != null) {
                        linkedHashMap.put(c16384cM82518b.f85665a, c16384cM82518b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    public static long m82508m(String str) {
        Matcher matcher = f85658g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) C18643w0.m90423h(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) C18643w0.m90423h(matcher.group(2))) * 60000000) + (Long.parseLong((String) C18643w0.m90423h(matcher.group(3))) * 1000000) + (Long.parseLong((String) C18643w0.m90423h(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: n */
    public static int m82509n(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                C18642w.m90344i("SsaParser", "Unknown alignment: " + i10);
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

    /* JADX INFO: renamed from: o */
    public static int m82510o(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                C18642w.m90344i("SsaParser", "Unknown alignment: " + i10);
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

    /* JADX INFO: renamed from: p */
    public static Layout.Alignment m82511p(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                C18642w.m90344i("SsaParser", "Unknown alignment: " + i10);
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

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f85661c.m90109Y(bArr, i10 + i11);
        this.f85661c.m90112a0(i10);
        Charset charsetM82512g = m82512g(this.f85661c);
        if (!this.f85659a) {
            m82515j(this.f85661c, charsetM82512g);
        }
        m82514i(this.f85661c, arrayList, arrayList2, charsetM82512g);
        ArrayList arrayList3 = (bVar.f80382a == -9223372036854775807L || !bVar.f80383b) ? null : new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            List<C18339a> list = arrayList.get(i12);
            if (!list.isEmpty() || i12 == 0) {
                if (i12 == arrayList.size() - 1) {
                    C11759a0.m64510a();
                    return;
                }
                long jLongValue = arrayList2.get(i12).longValue();
                long jLongValue2 = arrayList2.get(i12 + 1).longValue();
                C14739e c14739e = new C14739e(list, jLongValue, jLongValue2 - jLongValue);
                long j10 = bVar.f80382a;
                if (j10 == -9223372036854775807L || jLongValue2 >= j10) {
                    interfaceC18624n.accept(c14739e);
                } else if (arrayList3 != null) {
                    arrayList3.add(c14739e);
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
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

    /* JADX INFO: renamed from: g */
    public final Charset m82512g(C18615i0 c18615i0) {
        Charset charsetM90106V = c18615i0.m90106V();
        return charsetM90106V != null ? charsetM90106V : StandardCharsets.UTF_8;
    }

    /* JADX INFO: renamed from: h */
    public final void m82513h(String str, C16382a c16382a, List<List<C18339a>> list, List<Long> list2) {
        int i10;
        int i11;
        C18598a.m90012a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(SystemInfoUtil.COMMA, c16382a.f85657f);
        if (strArrSplit.length != c16382a.f85657f) {
            C18642w.m90344i("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(str));
            return;
        }
        int i12 = c16382a.f85652a;
        if (i12 != -1) {
            try {
                i10 = Integer.parseInt(strArrSplit[i12].trim());
            } catch (RuntimeException unused) {
                C18642w.m90344i("SsaParser", "Fail to parse layer: " + strArrSplit[c16382a.f85652a]);
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        int i13 = i10;
        long jM82508m = m82508m(strArrSplit[c16382a.f85653b]);
        if (jM82508m == -9223372036854775807L) {
            C18642w.m90344i("SsaParser", "Skipping invalid timing: ".concat(str));
            return;
        }
        long jM82508m2 = m82508m(strArrSplit[c16382a.f85654c]);
        if (jM82508m2 == -9223372036854775807L || jM82508m2 <= jM82508m) {
            C18642w.m90344i("SsaParser", "Skipping invalid timing: ".concat(str));
            return;
        }
        Map<String, C16384c> map = this.f85662d;
        C16384c c16384c = (map == null || (i11 = c16382a.f85655d) == -1) ? null : map.get(strArrSplit[i11].trim());
        String str2 = strArrSplit[c16382a.f85656e];
        C18339a c18339aM82506f = m82506f(C16384c.b.m82530d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), i13, c16384c, C16384c.b.m82528b(str2), this.f85663e, this.f85664f);
        int iM82504d = m82504d(jM82508m2, list2, list);
        for (int iM82504d2 = m82504d(jM82508m, list2, list); iM82504d2 < iM82504d; iM82504d2++) {
            list.get(iM82504d2).add(c18339aM82506f);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m82514i(C18615i0 c18615i0, List<List<C18339a>> list, List<Long> list2, Charset charset) {
        C16382a c16382aM82503a = this.f85659a ? this.f85660b : null;
        while (true) {
            String strM90135x = c18615i0.m90135x(charset);
            if (strM90135x == null) {
                return;
            }
            if (strM90135x.startsWith("Format:")) {
                c16382aM82503a = C16382a.m82503a(strM90135x);
            } else if (strM90135x.startsWith("Dialogue:")) {
                if (c16382aM82503a == null) {
                    C18642w.m90344i("SsaParser", "Skipping dialogue line before complete format: ".concat(strM90135x));
                } else {
                    m82513h(strM90135x, c16382aM82503a, list, list2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m82515j(C18615i0 c18615i0, Charset charset) {
        while (true) {
            String strM90135x = c18615i0.m90135x(charset);
            if (strM90135x == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM90135x)) {
                m82516k(c18615i0, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM90135x)) {
                this.f85662d = m82507l(c18615i0, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM90135x)) {
                C18642w.m90342g("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM90135x)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m82516k(C18615i0 c18615i0, Charset charset) {
        while (true) {
            String strM90135x = c18615i0.m90135x(charset);
            if (strM90135x == null) {
                return;
            }
            if (c18615i0.m90111a() != 0 && c18615i0.m90123l(charset) == 91) {
                return;
            }
            String[] strArrSplit = strM90135x.split(SystemInfoUtil.COLON);
            if (strArrSplit.length == 2) {
                String strM77251e = C14880c.m77251e(strArrSplit[0].trim());
                strM77251e.getClass();
                if (strM77251e.equals("playresx")) {
                    this.f85663e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM77251e.equals("playresy")) {
                    try {
                        this.f85664f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }
}
