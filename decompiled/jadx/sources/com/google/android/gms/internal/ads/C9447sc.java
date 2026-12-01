package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9447sc {

    /* JADX INFO: renamed from: C */
    public static final C9447sc f56334C = new C9447sc(new C9409rb());

    /* JADX INFO: renamed from: A */
    public final Integer f56335A;

    /* JADX INFO: renamed from: B */
    public final m94 f56336B;

    /* JADX INFO: renamed from: a */
    public final CharSequence f56337a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f56338b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f56339c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f56340d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f56341e;

    /* JADX INFO: renamed from: f */
    public final byte[] f56342f;

    /* JADX INFO: renamed from: g */
    public final Integer f56343g;

    /* JADX INFO: renamed from: h */
    public final Integer f56344h;

    /* JADX INFO: renamed from: i */
    public final Integer f56345i;

    /* JADX INFO: renamed from: j */
    @Deprecated
    public final Integer f56346j;

    /* JADX INFO: renamed from: k */
    public final Boolean f56347k;

    /* JADX INFO: renamed from: l */
    @Deprecated
    public final Integer f56348l;

    /* JADX INFO: renamed from: m */
    public final Integer f56349m;

    /* JADX INFO: renamed from: n */
    public final Integer f56350n;

    /* JADX INFO: renamed from: o */
    public final Integer f56351o;

    /* JADX INFO: renamed from: p */
    public final Integer f56352p;

    /* JADX INFO: renamed from: q */
    public final Integer f56353q;

    /* JADX INFO: renamed from: r */
    public final Integer f56354r;

    /* JADX INFO: renamed from: s */
    public final CharSequence f56355s;

    /* JADX INFO: renamed from: t */
    public final CharSequence f56356t;

    /* JADX INFO: renamed from: u */
    public final CharSequence f56357u;

    /* JADX INFO: renamed from: v */
    public final CharSequence f56358v;

    /* JADX INFO: renamed from: w */
    public final Integer f56359w;

    /* JADX INFO: renamed from: x */
    public final Integer f56360x;

    /* JADX INFO: renamed from: y */
    public final CharSequence f56361y;

    /* JADX INFO: renamed from: z */
    public final CharSequence f56362z;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
        Integer.toString(35, 36);
        Integer.toString(1000, 36);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    public C9447sc(C9409rb c9409rb) {
        Boolean boolM55064i = c9409rb.m55064i();
        Integer numM55079x = c9409rb.m55079x();
        Integer numM55063h = c9409rb.m55063h();
        int i10 = 1;
        int i11 = 0;
        if (boolM55064i != null) {
            if (!boolM55064i.booleanValue()) {
                numM55063h = -1;
            } else if (numM55063h == null || numM55063h.intValue() == -1) {
                if (numM55079x != null) {
                    switch (numM55079x.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            break;
                        case 20:
                        default:
                            i10 = 0;
                            break;
                        case 21:
                            i10 = 2;
                            break;
                        case 22:
                            i10 = 3;
                            break;
                        case 23:
                            i10 = 4;
                            break;
                        case 24:
                            i10 = 5;
                            break;
                        case 25:
                            i10 = 6;
                            break;
                    }
                } else {
                    i10 = 0;
                }
                numM55063h = Integer.valueOf(i10);
            }
        } else if (numM55063h != null) {
            boolean z10 = numM55063h.intValue() != -1;
            boolM55064i = Boolean.valueOf(z10);
            if (z10 && numM55079x == null) {
                switch (numM55063h.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i11 = 21;
                        break;
                    case 3:
                        i11 = 22;
                        break;
                    case 4:
                        i11 = 23;
                        break;
                    case 5:
                        i11 = 24;
                        break;
                    case 6:
                        i11 = 25;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                numM55079x = Integer.valueOf(i11);
            }
        } else {
            numM55063h = null;
        }
        this.f56337a = c9409rb.m55054X();
        this.f56338b = c9409rb.m55055Y();
        this.f56339c = c9409rb.m55056a();
        this.f56340d = c9409rb.m55057b();
        this.f56341e = c9409rb.m55058c();
        this.f56342f = c9409rb.m55059d();
        this.f56343g = c9409rb.m55060e();
        this.f56344h = c9409rb.m55061f();
        this.f56345i = c9409rb.m55062g();
        this.f56346j = numM55063h;
        this.f56347k = boolM55064i;
        this.f56348l = c9409rb.m55065j();
        this.f56349m = c9409rb.m55065j();
        this.f56350n = c9409rb.m55066k();
        this.f56351o = c9409rb.m55067l();
        this.f56352p = c9409rb.m55068m();
        this.f56353q = c9409rb.m55069n();
        this.f56354r = c9409rb.m55070o();
        this.f56355s = c9409rb.m55071p();
        this.f56356t = c9409rb.m55072q();
        this.f56357u = c9409rb.m55073r();
        this.f56358v = c9409rb.m55074s();
        this.f56359w = c9409rb.m55075t();
        this.f56360x = c9409rb.m55076u();
        this.f56361y = c9409rb.m55077v();
        this.f56362z = c9409rb.m55078w();
        this.f56335A = numM55079x;
        this.f56336B = c9409rb.m55080y();
    }

    /* JADX INFO: renamed from: a */
    public final C9409rb m55615a() {
        return new C9409rb(this, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9447sc.class == obj.getClass()) {
            C9447sc c9447sc = (C9447sc) obj;
            if (TextUtils.equals(this.f56337a, c9447sc.f56337a) && TextUtils.equals(this.f56338b, c9447sc.f56338b) && TextUtils.equals(this.f56339c, c9447sc.f56339c) && TextUtils.equals(this.f56340d, c9447sc.f56340d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.f56341e, c9447sc.f56341e) && Arrays.equals(this.f56342f, c9447sc.f56342f) && Objects.equals(this.f56343g, c9447sc.f56343g) && Objects.equals(this.f56344h, c9447sc.f56344h) && Objects.equals(this.f56345i, c9447sc.f56345i) && Objects.equals(this.f56346j, c9447sc.f56346j) && Objects.equals(this.f56347k, c9447sc.f56347k) && Objects.equals(this.f56349m, c9447sc.f56349m) && Objects.equals(this.f56350n, c9447sc.f56350n) && Objects.equals(this.f56351o, c9447sc.f56351o) && Objects.equals(this.f56352p, c9447sc.f56352p) && Objects.equals(this.f56353q, c9447sc.f56353q) && Objects.equals(this.f56354r, c9447sc.f56354r) && TextUtils.equals(this.f56355s, c9447sc.f56355s) && TextUtils.equals(this.f56356t, c9447sc.f56356t) && TextUtils.equals(this.f56357u, c9447sc.f56357u) && TextUtils.equals(this.f56358v, c9447sc.f56358v) && Objects.equals(this.f56359w, c9447sc.f56359w) && Objects.equals(this.f56360x, c9447sc.f56360x) && TextUtils.equals(this.f56361y, c9447sc.f56361y) && TextUtils.equals(null, null) && TextUtils.equals(this.f56362z, c9447sc.f56362z) && Objects.equals(this.f56335A, c9447sc.f56335A) && Objects.equals(this.f56336B, c9447sc.f56336B)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f56337a, this.f56338b, this.f56339c, this.f56340d, null, null, this.f56341e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f56342f)), this.f56343g, null, this.f56344h, this.f56345i, this.f56346j, this.f56347k, null, this.f56349m, this.f56350n, this.f56351o, this.f56352p, this.f56353q, this.f56354r, this.f56355s, this.f56356t, this.f56357u, this.f56358v, this.f56359w, this.f56360x, this.f56361y, null, this.f56362z, this.f56335A, Boolean.TRUE, this.f56336B);
    }

    public /* synthetic */ C9447sc(C9409rb c9409rb, byte[] bArr) {
        this(c9409rb);
    }
}
