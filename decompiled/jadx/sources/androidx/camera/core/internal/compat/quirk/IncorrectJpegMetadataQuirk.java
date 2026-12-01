package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.InterfaceC0667d;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f2915a = new HashSet(Arrays.asList("A24"));

    /* JADX INFO: renamed from: e */
    public static boolean m3125e() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f2915a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3126g() {
        return m3125e();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3127c(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255)) + 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final int m3128d(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public byte[] m3129f(InterfaceC0667d interfaceC0667d) {
        int iM3128d = 0;
        ByteBuffer byteBufferMo163q = interfaceC0667d.mo162z0()[0].mo163q();
        byte[] bArr = new byte[byteBufferMo163q.capacity()];
        byteBufferMo163q.rewind();
        byteBufferMo163q.get(bArr);
        return (m3127c(bArr) || (iM3128d = m3128d(bArr)) != -1) ? Arrays.copyOfRange(bArr, iM3128d, byteBufferMo163q.limit()) : bArr;
    }
}
