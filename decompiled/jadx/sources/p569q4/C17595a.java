package p569q4;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.qix.library.command.CommandCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kg.AbstractC15407z;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: q4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17595a implements InterfaceC14753s {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f89979a = new C18615i0();

    /* JADX INFO: renamed from: b */
    public final boolean f89980b;

    /* JADX INFO: renamed from: c */
    public final int f89981c;

    /* JADX INFO: renamed from: d */
    public final int f89982d;

    /* JADX INFO: renamed from: e */
    public final String f89983e;

    /* JADX INFO: renamed from: f */
    public final float f89984f;

    /* JADX INFO: renamed from: g */
    public final int f89985g;

    public C17595a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f89981c = 0;
            this.f89982d = -1;
            this.f89983e = "sans-serif";
            this.f89980b = false;
            this.f89984f = 0.85f;
            this.f89985g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f89981c = bArr[24];
        this.f89982d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f89983e = "Serif".equals(C18643w0.m90362G(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f89985g = i10;
        boolean z10 = (bArr[0] & CommandCode.COMMAND_SET_REAL_SYNCH) != 0;
        this.f89980b = z10;
        if (z10) {
            this.f89984f = C18643w0.m90434m(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, LlmConfig.TEMPERATURE_MIN, 0.95f);
        } else {
            this.f89984f = 0.85f;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m85988e(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m85989f(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m85990g(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m85991h(C18615i0 c18615i0) {
        C18598a.m90012a(c18615i0.m90111a() >= 2);
        int iM90104T = c18615i0.m90104T();
        if (iM90104T == 0) {
            return "";
        }
        int iM90120g = c18615i0.m90120g();
        Charset charsetM90106V = c18615i0.m90106V();
        int iM90120g2 = iM90104T - (c18615i0.m90120g() - iM90120g);
        if (charsetM90106V == null) {
            charsetM90106V = StandardCharsets.UTF_8;
        }
        return c18615i0.m90094J(iM90120g2, charsetM90106V);
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        this.f89979a.m90109Y(bArr, i11 + i10);
        this.f89979a.m90112a0(i10);
        String strM85991h = m85991h(this.f89979a);
        if (strM85991h.isEmpty()) {
            interfaceC18624n.accept(new C14739e(AbstractC15407z.m79719C(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM85991h);
        m85989f(spannableStringBuilder, this.f89981c, 0, 0, spannableStringBuilder.length(), 16711680);
        m85988e(spannableStringBuilder, this.f89982d, -1, 0, spannableStringBuilder.length(), 16711680);
        m85990g(spannableStringBuilder, this.f89983e, 0, spannableStringBuilder.length());
        float fM90434m = this.f89984f;
        while (this.f89979a.m90111a() >= 8) {
            int iM90120g = this.f89979a.m90120g();
            int iM90132u = this.f89979a.m90132u();
            int iM90132u2 = this.f89979a.m90132u();
            if (iM90132u2 == 1937013100) {
                C18598a.m90012a(this.f89979a.m90111a() >= 2);
                int iM90104T = this.f89979a.m90104T();
                for (int i12 = 0; i12 < iM90104T; i12++) {
                    m85992d(this.f89979a, spannableStringBuilder);
                }
            } else if (iM90132u2 == 1952608120 && this.f89980b) {
                C18598a.m90012a(this.f89979a.m90111a() >= 2);
                fM90434m = C18643w0.m90434m(this.f89979a.m90104T() / this.f89985g, LlmConfig.TEMPERATURE_MIN, 0.95f);
            }
            this.f89979a.m90112a0(iM90120g + iM90132u);
        }
        interfaceC18624n.accept(new C14739e(AbstractC15407z.m79720D(new C18339a.b().m89019o(spannableStringBuilder).m89012h(fM90434m, 0).m89013i(0).m89005a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 2;
    }

    /* JADX INFO: renamed from: d */
    public final void m85992d(C18615i0 c18615i0, SpannableStringBuilder spannableStringBuilder) {
        C18598a.m90012a(c18615i0.m90111a() >= 12);
        int iM90104T = c18615i0.m90104T();
        int iM90104T2 = c18615i0.m90104T();
        c18615i0.m90114b0(2);
        int iM90096L = c18615i0.m90096L();
        c18615i0.m90114b0(1);
        int iM90132u = c18615i0.m90132u();
        if (iM90104T2 > spannableStringBuilder.length()) {
            C18642w.m90344i("Tx3gParser", "Truncating styl end (" + iM90104T2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM90104T2 = spannableStringBuilder.length();
        }
        int i10 = iM90104T2;
        if (iM90104T < i10) {
            m85989f(spannableStringBuilder, iM90096L, this.f89981c, iM90104T, i10, 0);
            m85988e(spannableStringBuilder, iM90132u, this.f89982d, iM90104T, i10, 0);
            return;
        }
        C18642w.m90344i("Tx3gParser", "Ignoring styl with start (" + iM90104T + ") >= end (" + i10 + ").");
    }
}
