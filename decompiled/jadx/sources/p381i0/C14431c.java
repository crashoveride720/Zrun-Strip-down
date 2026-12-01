package p381i0;

import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import p356h0.C14085b;

/* JADX INFO: renamed from: i0.c */
/* JADX INFO: loaded from: classes.dex */
public class C14431c {

    /* JADX INFO: renamed from: a */
    public final LargeJpegImageQuirk f79255a = (LargeJpegImageQuirk) C14085b.m74071b(LargeJpegImageQuirk.class);

    /* JADX INFO: renamed from: a */
    public static int m75366a(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            int i11 = i10 + 2;
            int i12 = ((bArr[i11] & 255) << 8) | (bArr[i10 + 3] & 255);
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                while (true) {
                    int i13 = i11 + 2;
                    if (i13 > bArr.length) {
                        return -1;
                    }
                    if (bArr[i11] == -1 && bArr[i11 + 1] == -39) {
                        return i13;
                    }
                    i11++;
                }
            } else {
                i10 += i12 + 2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m75367b(byte[] bArr) {
        LargeJpegImageQuirk largeJpegImageQuirk = this.f79255a;
        if (largeJpegImageQuirk == null || !largeJpegImageQuirk.m3134g(bArr)) {
            return bArr.length;
        }
        int iM75366a = m75366a(bArr);
        return iM75366a != -1 ? iM75366a : bArr.length;
    }
}
