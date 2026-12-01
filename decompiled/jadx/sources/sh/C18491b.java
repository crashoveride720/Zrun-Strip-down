package sh;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: sh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C18491b {

    /* JADX INFO: renamed from: a */
    public final byte[][] f94195a;

    /* JADX INFO: renamed from: b */
    public final int f94196b;

    /* JADX INFO: renamed from: c */
    public final int f94197c;

    public C18491b(int i10, int i11) {
        this.f94195a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f94196b = i10;
        this.f94197c = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m89692a(byte b10) {
        for (byte[] bArr : this.f94195a) {
            Arrays.fill(bArr, b10);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte m89693b(int i10, int i11) {
        return this.f94195a[i11][i10];
    }

    /* JADX INFO: renamed from: c */
    public byte[][] m89694c() {
        return this.f94195a;
    }

    /* JADX INFO: renamed from: d */
    public int m89695d() {
        return this.f94197c;
    }

    /* JADX INFO: renamed from: e */
    public int m89696e() {
        return this.f94196b;
    }

    /* JADX INFO: renamed from: f */
    public void m89697f(int i10, int i11, int i12) {
        this.f94195a[i11][i10] = (byte) i12;
    }

    /* JADX INFO: renamed from: g */
    public void m89698g(int i10, int i11, boolean z10) {
        this.f94195a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f94196b * 2 * this.f94197c) + 2);
        for (int i10 = 0; i10 < this.f94197c; i10++) {
            byte[] bArr = this.f94195a[i10];
            for (int i11 = 0; i11 < this.f94196b; i11++) {
                byte b10 = bArr[i11];
                if (b10 == 0) {
                    sb2.append(" 0");
                } else if (b10 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
