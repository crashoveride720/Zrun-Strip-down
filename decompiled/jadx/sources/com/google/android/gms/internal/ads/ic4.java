package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ic4 extends jc4 {

    /* JADX INFO: renamed from: d */
    public final ec4 f49836d;

    /* JADX INFO: renamed from: e */
    public final Character f49837e;

    /* JADX INFO: renamed from: f */
    public volatile jc4 f49838f;

    public ic4(ec4 ec4Var, Character ch2) {
        this.f49836d = ec4Var;
        boolean z10 = true;
        if (ch2 != null && ec4Var.m48655e('=')) {
            z10 = false;
        }
        g64.m49635f(z10, "Padding character %s was already in alphabet", ch2);
        this.f49837e = ch2;
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: a */
    public void mo49181a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        g64.m49643n(0, i11, bArr.length);
        while (i12 < i11) {
            int i13 = this.f49836d.f46876f;
            m50674n(appendable, bArr, i12, Math.min(i13, i11 - i12));
            i12 += i13;
        }
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: b */
    public int mo49182b(byte[] bArr, CharSequence charSequence) throws hc4 {
        int i10;
        CharSequence charSequenceMo50671e = mo50671e(charSequence);
        int length = charSequenceMo50671e.length();
        ec4 ec4Var = this.f49836d;
        if (!ec4Var.m48652b(length)) {
            int length2 = charSequenceMo50671e.length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 21);
            sb2.append("Invalid input length ");
            sb2.append(length2);
            throw new hc4(sb2.toString());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequenceMo50671e.length()) {
            long jM48653c = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i10 = ec4Var.f46875e;
                if (i13 >= i10) {
                    break;
                }
                jM48653c <<= ec4Var.f46874d;
                if (i11 + i13 < charSequenceMo50671e.length()) {
                    jM48653c |= (long) ec4Var.m48653c(charSequenceMo50671e.charAt(i14 + i11));
                    i14++;
                }
                i13++;
            }
            int i15 = ec4Var.f46876f;
            int i16 = i14 * ec4Var.f46874d;
            int i17 = (i15 - 1) * 8;
            while (i17 >= (i15 * 8) - i16) {
                bArr[i12] = (byte) ((jM48653c >>> i17) & 255);
                i17 -= 8;
                i12++;
            }
            i11 += i10;
        }
        return i12;
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: c */
    public final int mo50669c(int i10) {
        ec4 ec4Var = this.f49836d;
        return ec4Var.f46875e * xc4.m57814b(i10, ec4Var.f46876f, RoundingMode.CEILING);
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: d */
    public final int mo50670d(int i10) {
        return (int) (((((long) this.f49836d.f46874d) * ((long) i10)) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: e */
    public final CharSequence mo50671e(CharSequence charSequence) {
        charSequence.getClass();
        if (this.f49837e == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ic4) {
            ic4 ic4Var = (ic4) obj;
            if (this.f49836d.equals(ic4Var.f49836d) && Objects.equals(this.f49837e, ic4Var.f49837e)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: f */
    public final jc4 mo50672f() {
        return this.f49837e == null ? this : mo49183m(this.f49836d, null);
    }

    @Override // com.google.android.gms.internal.ads.jc4
    /* JADX INFO: renamed from: g */
    public final jc4 mo50673g() {
        jc4 jc4VarMo49183m = this.f49838f;
        if (jc4VarMo49183m == null) {
            ec4 ec4Var = this.f49836d;
            ec4 ec4VarM48654d = ec4Var.m48654d();
            jc4VarMo49183m = ec4VarM48654d == ec4Var ? this : mo49183m(ec4VarM48654d, this.f49837e);
            this.f49838f = jc4VarMo49183m;
        }
        return jc4VarMo49183m;
    }

    public final int hashCode() {
        Character ch2 = this.f49837e;
        return Objects.hashCode(ch2) ^ this.f49836d.hashCode();
    }

    /* JADX INFO: renamed from: m */
    public jc4 mo49183m(ec4 ec4Var, Character ch2) {
        return new ic4(ec4Var, ch2);
    }

    /* JADX INFO: renamed from: n */
    public final void m50674n(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        g64.m49643n(i10, i10 + i11, bArr.length);
        ec4 ec4Var = this.f49836d;
        int i12 = ec4Var.f46876f;
        int i13 = 0;
        g64.m49630a(i11 <= i12);
        long j10 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            j10 = (j10 | ((long) (bArr[i10 + i14] & 255))) << 8;
        }
        int i15 = (i11 + 1) * 8;
        int i16 = ec4Var.f46874d;
        while (i13 < i11 * 8) {
            appendable.append(ec4Var.m48651a(ec4Var.f46873c & ((int) (j10 >>> ((i15 - i16) - i13)))));
            i13 += i16;
        }
        if (this.f49837e != null) {
            while (i13 < i12 * 8) {
                appendable.append('=');
                i13 += i16;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        ec4 ec4Var = this.f49836d;
        sb2.append(ec4Var);
        if (8 % ec4Var.f46874d != 0) {
            Character ch2 = this.f49837e;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public ic4(String str, String str2, Character ch2) {
        this(new ec4(str, str2.toCharArray()), ch2);
    }
}
