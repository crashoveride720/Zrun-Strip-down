package com.google.android.gms.internal.ads;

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

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9041hf implements InterfaceC8817be {

    /* JADX INFO: renamed from: a */
    public final rq2 f49231a = new rq2();

    /* JADX INFO: renamed from: b */
    public final boolean f49232b;

    /* JADX INFO: renamed from: c */
    public final int f49233c;

    /* JADX INFO: renamed from: d */
    public final int f49234d;

    /* JADX INFO: renamed from: e */
    public final String f49235e;

    /* JADX INFO: renamed from: f */
    public final float f49236f;

    /* JADX INFO: renamed from: g */
    public final int f49237g;

    public C9041hf(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f49233c = 0;
            this.f49234d = -1;
            this.f49235e = "sans-serif";
            this.f49232b = false;
            this.f49236f = 0.85f;
            this.f49237g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f49233c = bArr[24];
        this.f49234d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f49235e = true == "Serif".equals(m93.m52690K(bArr, 43, bArr.length + (-43))) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f49237g = i10;
        boolean z10 = (bArr[0] & CommandCode.COMMAND_SET_REAL_SYNCH) != 0;
        this.f49232b = z10;
        if (z10) {
            this.f49236f = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.95f));
        } else {
            this.f49236f = 0.85f;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m50322b(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            int i16 = i10 & 1;
            int i17 = i10 & 2;
            boolean z10 = true;
            if (i16 != 0) {
                if (i17 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                    z10 = false;
                }
            } else if (i17 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            } else {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            } else {
                if (i16 != 0 || z10) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m50323c(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        String strM55267k;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        rq2 rq2Var = this.f49231a;
        rq2Var.m55232A(bArr, i10 + i11);
        rq2Var.m55238G(i10);
        int i17 = 1;
        int i18 = 0;
        int i19 = 2;
        g64.m49630a(rq2Var.m55234C() >= 2);
        int iM55250S = rq2Var.m55250S();
        if (iM55250S == 0) {
            strM55267k = "";
        } else {
            int iM55237F = rq2Var.m55237F();
            Charset charsetM55274r = rq2Var.m55274r();
            int iM55237F2 = rq2Var.m55237F() - iM55237F;
            if (charsetM55274r == null) {
                charsetM55274r = StandardCharsets.UTF_8;
            }
            strM55267k = rq2Var.m55267k(iM55250S - iM55237F2, charsetM55274r);
        }
        if (strM55267k.isEmpty()) {
            ev1Var.mo48188a(new C9448sd(m94.m52735r(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM55267k);
        int i20 = this.f49233c;
        m50322b(spannableStringBuilder, i20, 0, 0, spannableStringBuilder.length(), 16711680);
        int i21 = i20;
        int i22 = this.f49234d;
        m50323c(spannableStringBuilder, i22, -1, 0, spannableStringBuilder.length(), 16711680);
        int i23 = i22;
        String str = this.f49235e;
        int length = spannableStringBuilder.length();
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fMax = this.f49236f;
        while (rq2Var.m55234C() >= 8) {
            int iM55237F3 = rq2Var.m55237F();
            int iM55258b = rq2Var.m55258b();
            int iM55258b2 = rq2Var.m55258b();
            if (iM55258b2 == 1937013100) {
                g64.m49630a(rq2Var.m55234C() >= i19 ? i17 : i18);
                int iM55250S2 = rq2Var.m55250S();
                int i24 = i18;
                while (i24 < iM55250S2) {
                    g64.m49630a(rq2Var.m55234C() >= 12 ? i17 : i18);
                    int iM55250S3 = rq2Var.m55250S();
                    int iM55250S4 = rq2Var.m55250S();
                    rq2Var.m55241J(i19);
                    int i25 = iM55250S2;
                    int iM55249R = rq2Var.m55249R();
                    rq2Var.m55241J(i17);
                    int iM55258b3 = rq2Var.m55258b();
                    int i26 = i19;
                    if (iM55250S4 > spannableStringBuilder.length()) {
                        int length2 = spannableStringBuilder.length();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM55250S4).length() + 44 + String.valueOf(length2).length() + 2);
                        sb2.append("Truncating styl end (");
                        sb2.append(iM55250S4);
                        sb2.append(") to cueText.length() (");
                        sb2.append(length2);
                        sb2.append(").");
                        t82.m56035c("Tx3gParser", sb2.toString());
                        iM55250S4 = spannableStringBuilder.length();
                    }
                    if (iM55250S3 >= iM55250S4) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iM55250S3).length() + 36 + String.valueOf(iM55250S4).length() + 2);
                        sb3.append("Ignoring styl with start (");
                        sb3.append(iM55250S3);
                        sb3.append(") >= end (");
                        sb3.append(iM55250S4);
                        sb3.append(").");
                        t82.m56035c("Tx3gParser", sb3.toString());
                        i15 = i21;
                        i16 = i23;
                    } else {
                        int i27 = i21;
                        m50322b(spannableStringBuilder, iM55249R, i27, iM55250S3, iM55250S4, 0);
                        i15 = i27;
                        i16 = i23;
                        m50323c(spannableStringBuilder, iM55258b3, i16, iM55250S3, iM55250S4, 0);
                    }
                    i19 = i26;
                    iM55250S2 = i25;
                    i21 = i15;
                    i23 = i16;
                    i17 = 1;
                    i24++;
                    i18 = 0;
                }
                i12 = i21;
                i13 = i23;
                i14 = i19;
            } else {
                i12 = i21;
                int i28 = i19;
                i13 = i23;
                if (iM55258b2 == 1952608120 && this.f49232b) {
                    i14 = i28;
                    g64.m49630a(rq2Var.m55234C() >= i14);
                    float fM55250S = rq2Var.m55250S();
                    int i29 = this.f49237g;
                    String str2 = m93.f52494a;
                    fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(fM55250S / i29, 0.95f));
                } else {
                    i14 = i28;
                }
            }
            rq2Var.m55238G(iM55237F3 + iM55258b);
            i21 = i12;
            i19 = i14;
            i23 = i13;
            i17 = 1;
            i18 = 0;
        }
        f71 f71Var = new f71();
        f71Var.m49071a(spannableStringBuilder);
        f71Var.m49076f(fMax, 0);
        f71Var.m49077g(0);
        ev1Var.mo48188a(new C9448sd(m94.m52736s(f71Var.m49088r()), -9223372036854775807L, -9223372036854775807L));
    }
}
