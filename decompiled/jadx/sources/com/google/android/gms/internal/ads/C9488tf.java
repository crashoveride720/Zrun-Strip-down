package com.google.android.gms.internal.ads;

import android.text.Layout;
import com.zijun.voicelib.llm.LlmConfig;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9488tf {

    /* JADX INFO: renamed from: c */
    public CharSequence f56972c;

    /* JADX INFO: renamed from: a */
    public long f56970a = 0;

    /* JADX INFO: renamed from: b */
    public long f56971b = 0;

    /* JADX INFO: renamed from: d */
    public int f56973d = 2;

    /* JADX INFO: renamed from: e */
    public float f56974e = -3.4028235E38f;

    /* JADX INFO: renamed from: f */
    public int f56975f = 1;

    /* JADX INFO: renamed from: g */
    public int f56976g = 0;

    /* JADX INFO: renamed from: h */
    public float f56977h = -3.4028235E38f;

    /* JADX INFO: renamed from: i */
    public int f56978i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j */
    public float f56979j = 1.0f;

    /* JADX INFO: renamed from: k */
    public int f56980k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX INFO: renamed from: a */
    public final f71 m56123a() {
        Layout.Alignment alignment;
        float f10 = this.f56977h;
        float f11 = -3.4028235E38f;
        if (f10 == -3.4028235E38f) {
            int i10 = this.f56973d;
            if (i10 != 4) {
                f10 = i10 != 5 ? 0.5f : 1.0f;
            } else {
                f10 = 0.0f;
            }
        }
        int i11 = this.f56978i;
        if (i11 == Integer.MIN_VALUE) {
            int i12 = this.f56973d;
            if (i12 == 1) {
                i11 = 0;
            } else if (i12 == 3) {
                i11 = 2;
            } else if (i12 == 4) {
                i11 = 0;
            } else if (i12 != 5) {
                i11 = 1;
            } else {
                i11 = 2;
            }
        }
        f71 f71Var = new f71();
        int i13 = this.f56973d;
        if (i13 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i13 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i13 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i13 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i13 != 5) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 23);
            sb2.append("Unknown textAlignment: ");
            sb2.append(i13);
            t82.m56035c("WebvttCueParser", sb2.toString());
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        f71Var.m49074d(alignment);
        float f12 = this.f56974e;
        int i14 = this.f56975f;
        if (f12 != -3.4028235E38f && i14 == 0 && (f12 < LlmConfig.TEMPERATURE_MIN || f12 > 1.0f)) {
            f11 = 1.0f;
        } else if (f12 != -3.4028235E38f) {
            f11 = f12;
        } else if (i14 == 0) {
            f11 = 1.0f;
        }
        f71Var.m49076f(f11, i14);
        f71Var.m49077g(this.f56976g);
        f71Var.m49079i(f10);
        f71Var.m49080j(i11);
        float f13 = this.f56979j;
        if (i11 == 0) {
            f10 = 1.0f - f10;
        } else if (i11 != 1) {
            if (i11 != 2) {
                C18248r0.m88772a(String.valueOf(i11));
                return null;
            }
        } else if (f10 <= 0.5f) {
            f10 += f10;
        } else {
            float f14 = 1.0f - f10;
            f10 = f14 + f14;
        }
        f71Var.m49083m(Math.min(f13, f10));
        f71Var.m49085o(this.f56980k);
        CharSequence charSequence = this.f56972c;
        if (charSequence != null) {
            f71Var.m49071a(charSequence);
        }
        return f71Var;
    }
}
