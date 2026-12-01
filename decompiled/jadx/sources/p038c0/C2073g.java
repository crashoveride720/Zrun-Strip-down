package p038c0;

import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: c0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2073g {

    /* JADX INFO: renamed from: e */
    public static final Charset f9508e = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: f */
    public static final String[] f9509f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: g */
    public static final int[] f9510g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: h */
    public static final byte[] f9511h = {CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    public final int f9512a;

    /* JADX INFO: renamed from: b */
    public final int f9513b;

    /* JADX INFO: renamed from: c */
    public final long f9514c;

    /* JADX INFO: renamed from: d */
    public final byte[] f9515d;

    public C2073g(int i10, int i11, long j10, byte[] bArr) {
        this.f9512a = i10;
        this.f9513b = i11;
        this.f9514c = j10;
        this.f9515d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C2073g m8889a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new C2073g(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f9508e);
        return new C2073g(1, bytes.length, bytes);
    }

    /* JADX INFO: renamed from: b */
    public static C2073g m8890b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f9510g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d10 : dArr) {
            byteBufferWrap.putDouble(d10);
        }
        return new C2073g(12, dArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: c */
    public static C2073g m8891c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f9510g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putInt(i10);
        }
        return new C2073g(9, iArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: d */
    public static C2073g m8892d(C2077k[] c2077kArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f9510g[10] * c2077kArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C2077k c2077k : c2077kArr) {
            byteBufferWrap.putInt((int) c2077k.m8925b());
            byteBufferWrap.putInt((int) c2077k.m8924a());
        }
        return new C2073g(10, c2077kArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: e */
    public static C2073g m8893e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f9508e);
        return new C2073g(2, bytes.length, bytes);
    }

    /* JADX INFO: renamed from: f */
    public static C2073g m8894f(long j10, ByteOrder byteOrder) {
        return m8895g(new long[]{j10}, byteOrder);
    }

    /* JADX INFO: renamed from: g */
    public static C2073g m8895g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f9510g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j10 : jArr) {
            byteBufferWrap.putInt((int) j10);
        }
        return new C2073g(4, jArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: h */
    public static C2073g m8896h(C2077k[] c2077kArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f9510g[5] * c2077kArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C2077k c2077k : c2077kArr) {
            byteBufferWrap.putInt((int) c2077k.m8925b());
            byteBufferWrap.putInt((int) c2077k.m8924a());
        }
        return new C2073g(5, c2077kArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: i */
    public static C2073g m8897i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f9510g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putShort((short) i10);
        }
        return new C2073g(3, iArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: j */
    public int m8898j() {
        return f9510g[this.f9512a] * this.f9513b;
    }

    public String toString() {
        return "(" + f9509f[this.f9512a] + ", data length:" + this.f9515d.length + ")";
    }

    public C2073g(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1L, bArr);
    }
}
