package gd;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.qix.library.command.CommandCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p416jg.C14882e;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p755yc.AbstractC20612e;
import p755yc.C20609b;
import p755yc.C20615h;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: gd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13941a extends AbstractC20612e {

    /* JADX INFO: renamed from: o */
    public final C15681b0 f77337o;

    /* JADX INFO: renamed from: p */
    public final boolean f77338p;

    /* JADX INFO: renamed from: q */
    public final int f77339q;

    /* JADX INFO: renamed from: r */
    public final int f77340r;

    /* JADX INFO: renamed from: s */
    public final String f77341s;

    /* JADX INFO: renamed from: t */
    public final float f77342t;

    /* JADX INFO: renamed from: u */
    public final int f77343u;

    public C13941a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.f77337o = new C15681b0();
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f77339q = 0;
            this.f77340r = -1;
            this.f77341s = "sans-serif";
            this.f77338p = false;
            this.f77342t = 0.85f;
            this.f77343u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f77339q = bArr[24];
        this.f77340r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f77341s = "Serif".equals(C15703m0.m80577B(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f77343u = i10;
        boolean z10 = (bArr[0] & CommandCode.COMMAND_SET_REAL_SYNCH) != 0;
        this.f77338p = z10;
        if (z10) {
            this.f77342t = C15703m0.m80644o(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, LlmConfig.TEMPERATURE_MIN, 0.95f);
        } else {
            this.f77342t = 0.85f;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m73760C(boolean z10) throws C20615h {
        if (!z10) {
            throw new C20615h("Unexpected subtitle format.");
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m73761D(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m73762E(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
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

    /* JADX INFO: renamed from: F */
    public static void m73763F(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    /* JADX INFO: renamed from: G */
    public static String m73764G(C15681b0 c15681b0) throws C20615h {
        char cM80442g;
        m73760C(c15681b0.m80436a() >= 2);
        int iM80428J = c15681b0.m80428J();
        if (iM80428J == 0) {
            return "";
        }
        return (c15681b0.m80436a() < 2 || !((cM80442g = c15681b0.m80442g()) == 65279 || cM80442g == 65534)) ? c15681b0.m80420B(iM80428J, C14882e.f81050c) : c15681b0.m80420B(iM80428J, C14882e.f81053f);
    }

    /* JADX INFO: renamed from: B */
    public final void m73765B(C15681b0 c15681b0, SpannableStringBuilder spannableStringBuilder) throws C20615h {
        m73760C(c15681b0.m80436a() >= 12);
        int iM80428J = c15681b0.m80428J();
        int iM80428J2 = c15681b0.m80428J();
        c15681b0.m80435Q(2);
        int iM80422D = c15681b0.m80422D();
        c15681b0.m80435Q(1);
        int iM80449n = c15681b0.m80449n();
        if (iM80428J2 > spannableStringBuilder.length()) {
            int length = spannableStringBuilder.length();
            StringBuilder sb2 = new StringBuilder(68);
            sb2.append("Truncating styl end (");
            sb2.append(iM80428J2);
            sb2.append(") to cueText.length() (");
            sb2.append(length);
            sb2.append(").");
            C15710s.m80717i("Tx3gDecoder", sb2.toString());
            iM80428J2 = spannableStringBuilder.length();
        }
        int i10 = iM80428J2;
        if (iM80428J < i10) {
            m73762E(spannableStringBuilder, iM80422D, this.f77339q, iM80428J, i10, 0);
            m73761D(spannableStringBuilder, iM80449n, this.f77340r, iM80428J, i10, 0);
            return;
        }
        StringBuilder sb3 = new StringBuilder(60);
        sb3.append("Ignoring styl with start (");
        sb3.append(iM80428J);
        sb3.append(") >= end (");
        sb3.append(i10);
        sb3.append(").");
        C15710s.m80717i("Tx3gDecoder", sb3.toString());
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) throws C20615h {
        this.f77337o.m80432N(bArr, i10);
        String strM73764G = m73764G(this.f77337o);
        if (strM73764G.isEmpty()) {
            return C13942b.f77344b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM73764G);
        m73762E(spannableStringBuilder, this.f77339q, 0, 0, spannableStringBuilder.length(), 16711680);
        m73761D(spannableStringBuilder, this.f77340r, -1, 0, spannableStringBuilder.length(), 16711680);
        m73763F(spannableStringBuilder, this.f77341s, 0, spannableStringBuilder.length());
        float fM80644o = this.f77342t;
        while (this.f77337o.m80436a() >= 8) {
            int iM80440e = this.f77337o.m80440e();
            int iM80449n = this.f77337o.m80449n();
            int iM80449n2 = this.f77337o.m80449n();
            if (iM80449n2 == 1937013100) {
                m73760C(this.f77337o.m80436a() >= 2);
                int iM80428J = this.f77337o.m80428J();
                for (int i11 = 0; i11 < iM80428J; i11++) {
                    m73765B(this.f77337o, spannableStringBuilder);
                }
            } else if (iM80449n2 == 1952608120 && this.f77338p) {
                m73760C(this.f77337o.m80436a() >= 2);
                fM80644o = C15703m0.m80644o(this.f77337o.m80428J() / this.f77343u, LlmConfig.TEMPERATURE_MIN, 0.95f);
            }
            this.f77337o.m80434P(iM80440e + iM80449n);
        }
        return new C13942b(new C20609b.b().m97174o(spannableStringBuilder).m97167h(fM80644o, 0).m97168i(0).m97160a());
    }
}
