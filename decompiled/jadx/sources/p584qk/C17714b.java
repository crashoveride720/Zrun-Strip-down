package p584qk;

import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.jvm.internal.C15518n0;
import no.InterfaceC16567l;
import p765yn.C20792l;
import p765yn.C20796n;
import pk.C17468a;
import pk.EnumC17470c;
import pk.EnumC17471d;

/* JADX INFO: renamed from: qk.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C17714b {

    /* JADX INFO: renamed from: a */
    public static final C17714b f90455a = new C17714b();

    /* JADX INFO: renamed from: a */
    public static CharSequence m86371a(byte b10) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m86372b(byte[] bArr) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        while (i13 < bArr.length && (i10 = i13 + 1) < bArr.length && (i11 = bArr[i13] & 255) != 0 && (i12 = i10 + i11) <= bArr.length) {
            if (bArr[i10] == -1) {
                return C20792l.m97624k(bArr, i13 + 2, i12);
            }
            i13 += i11 + 1;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final String m86373c(byte[] bArr) {
        return bArr.length != 6 ? "Invalid MAC length" : C20796n.m97684Z(bArr, SystemInfoUtil.COLON, null, null, 0, null, new InterfaceC16567l() { // from class: qk.a
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C17714b.m86371a(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: d */
    public final C17468a m86374d(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 10) {
            return new C17468a(false, 0, 0, null, null, 0, null, 0, bArr2, "Custom data too short. Expected at least 10 bytes, got " + bArr.length, 254, null);
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        return new C17468a(true, i11, i10, EnumC17470c.f89074c.m85419a((byte) i11), EnumC17471d.f89081c.m85423a(i10), (i10 << 8) | i11, m86373c(C20792l.m97624k(bArr, 2, 8)), ByteBuffer.wrap(bArr, 8, 2).order(ByteOrder.LITTLE_ENDIAN).getShort() & 65535, bArr2, null, 512, null);
    }

    /* JADX INFO: renamed from: e */
    public final C17468a m86375e(byte[] bArr) {
        bArr.getClass();
        if (bArr.length == 0) {
            return new C17468a(false, 0, 0, null, null, 0, null, 0, null, "Raw bytes is empty", 510, null);
        }
        try {
            byte[] bArrM86372b = m86372b(bArr);
            return bArrM86372b == null ? new C17468a(false, 0, 0, null, null, 0, null, 0, bArr, "No 0xFF custom advertisement data found", 254, null) : m86374d(bArrM86372b, bArr);
        } catch (Exception e10) {
            Log.e("BleAdvertisementParser", "Error parsing advertisement data", e10);
            return new C17468a(false, 0, 0, null, null, 0, null, 0, bArr, "Parse error: " + e10.getMessage(), 254, null);
        }
    }
}
