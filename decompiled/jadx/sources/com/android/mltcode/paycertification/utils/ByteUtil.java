package com.android.mltcode.paycertification.utils;

import android.text.TextUtils;
import androidx.annotation.Keep;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class ByteUtil {
    public static final ByteOrder CPU_ENDIAN;
    public static final ByteOrder DEFAULT_ORDER;

    static {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        DEFAULT_ORDER = byteOrder;
        if (!"little".equals(System.getProperty("sun.cpu.endian"))) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        CPU_ENDIAN = byteOrder;
    }

    public static int byteToUnsignedInt(byte b10) {
        return b10 & 255;
    }

    public static double bytesToDouble(byte[] bArr, ByteOrder byteOrder) {
        return Double.longBitsToDouble(bytesToLong(bArr, byteOrder));
    }

    public static float bytesToFloat(byte[] bArr, ByteOrder byteOrder) {
        return Float.intBitsToFloat(bytesToInt(bArr, byteOrder));
    }

    public static int bytesToInt(byte[] bArr, int i10, ByteOrder byteOrder) {
        int i11;
        byte b10;
        if (ByteOrder.LITTLE_ENDIAN == byteOrder) {
            i11 = (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
            b10 = bArr[i10 + 3];
        } else {
            i11 = (bArr[i10 + 3] & 255) | ((bArr[i10 + 2] & 255) << 8) | ((bArr[i10 + 1] & 255) << 16);
            b10 = bArr[i10];
        }
        return ((b10 & 255) << 24) | i11;
    }

    public static long bytesToLong(byte[] bArr, int i10, ByteOrder byteOrder) {
        long j10 = 0;
        if (ByteOrder.LITTLE_ENDIAN == byteOrder) {
            for (int i11 = 7; i11 >= 0; i11--) {
                j10 = (j10 << 8) | ((long) (bArr[i11 + i10] & 255));
            }
            return j10;
        }
        for (int i12 = 0; i12 < 8; i12++) {
            j10 = (j10 << 8) | ((long) (bArr[i12 + i10] & 255));
        }
        return j10;
    }

    public static <T extends Number> T bytesToNumber(byte[] bArr, Class<T> cls, ByteOrder byteOrder) throws IllegalArgumentException {
        if (Byte.class == cls) {
            return Byte.valueOf(bArr[0]);
        }
        if (Short.class == cls) {
            return Short.valueOf(bytesToShort(bArr, byteOrder));
        }
        if (Integer.class == cls) {
            return Integer.valueOf(bytesToInt(bArr, byteOrder));
        }
        if (AtomicInteger.class == cls) {
            return new AtomicInteger(bytesToInt(bArr, byteOrder));
        }
        if (Long.class == cls) {
            return Long.valueOf(bytesToLong(bArr, byteOrder));
        }
        if (AtomicLong.class == cls) {
            return new AtomicLong(bytesToLong(bArr, byteOrder));
        }
        if (LongAdder.class == cls) {
            LongAdder longAdder = new LongAdder();
            longAdder.add(bytesToLong(bArr, byteOrder));
            return longAdder;
        }
        if (Float.class == cls) {
            return Float.valueOf(bytesToFloat(bArr, byteOrder));
        }
        if (Double.class == cls) {
            return Double.valueOf(bytesToDouble(bArr, byteOrder));
        }
        if (DoubleAdder.class == cls) {
            DoubleAdder doubleAdder = new DoubleAdder();
            doubleAdder.add(bytesToDouble(bArr, byteOrder));
            return doubleAdder;
        }
        if (BigDecimal.class == cls) {
            return toBigDecimal(Double.valueOf(bytesToDouble(bArr, byteOrder)));
        }
        if (BigInteger.class == cls) {
            return BigInteger.valueOf(bytesToLong(bArr, byteOrder));
        }
        if (Number.class == cls) {
            return Double.valueOf(bytesToDouble(bArr, byteOrder));
        }
        C16412h0.m82600a("Unsupported Number type: ".concat(cls.getName()));
        return null;
    }

    public static short bytesToShort(byte[] bArr, ByteOrder byteOrder) {
        int i10;
        byte b10;
        if (ByteOrder.LITTLE_ENDIAN == byteOrder) {
            i10 = bArr[0] & 255;
            b10 = bArr[1];
        } else {
            i10 = bArr[1] & 255;
            b10 = bArr[0];
        }
        return (short) (((b10 & 255) << 8) | i10);
    }

    public static byte[] doubleToBytes(double d10, ByteOrder byteOrder) {
        return longToBytes(Double.doubleToLongBits(d10), byteOrder);
    }

    public static byte[] floatToBytes(float f10, ByteOrder byteOrder) {
        return intToBytes(Float.floatToIntBits(f10), byteOrder);
    }

    public static byte intToByte(int i10) {
        return (byte) i10;
    }

    public static byte[] intToBytes(int i10, ByteOrder byteOrder) {
        return ByteOrder.LITTLE_ENDIAN == byteOrder ? new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)} : new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    public static byte[] longToBytes(long j10, ByteOrder byteOrder) {
        byte[] bArr = new byte[8];
        if (ByteOrder.LITTLE_ENDIAN == byteOrder) {
            for (int i10 = 0; i10 < 8; i10++) {
                bArr[i10] = (byte) (j10 & 255);
                j10 >>= 8;
            }
        } else {
            for (int i11 = 7; i11 >= 0; i11--) {
                bArr[i11] = (byte) (j10 & 255);
                j10 >>= 8;
            }
        }
        return bArr;
    }

    public static byte[] numberToBytes(Number number, ByteOrder byteOrder) {
        if (number instanceof Byte) {
            return new byte[]{number.byteValue()};
        }
        if (number instanceof Double) {
            return doubleToBytes(((Double) number).doubleValue(), byteOrder);
        }
        if (number instanceof Long) {
            return longToBytes(((Long) number).longValue(), byteOrder);
        }
        if (number instanceof Integer) {
            return intToBytes(((Integer) number).intValue(), byteOrder);
        }
        if (number instanceof Short) {
            return shortToBytes(((Short) number).shortValue(), byteOrder);
        }
        return number instanceof Float ? floatToBytes(((Float) number).floatValue(), byteOrder) : doubleToBytes(number.doubleValue(), byteOrder);
    }

    public static Number parseNumber(String str) throws NumberFormatException {
        try {
            NumberFormat numberFormat = NumberFormat.getInstance();
            if (numberFormat instanceof DecimalFormat) {
                ((DecimalFormat) numberFormat).setParseBigDecimal(true);
            }
            return numberFormat.parse(str);
        } catch (ParseException e10) {
            NumberFormatException numberFormatException = new NumberFormatException(e10.getMessage());
            numberFormatException.initCause(e10);
            throw numberFormatException;
        }
    }

    public static byte[] shortToBytes(short s10, ByteOrder byteOrder) {
        byte[] bArr = new byte[2];
        if (ByteOrder.LITTLE_ENDIAN == byteOrder) {
            bArr[0] = (byte) (s10 & 255);
            bArr[1] = (byte) ((s10 >> 8) & 255);
            return bArr;
        }
        bArr[1] = (byte) (s10 & 255);
        bArr[0] = (byte) ((s10 >> 8) & 255);
        return bArr;
    }

    public static BigDecimal toBigDecimal(Number number) {
        if (number == null) {
            return BigDecimal.ZERO;
        }
        if (number instanceof BigDecimal) {
            return (BigDecimal) number;
        }
        if (number instanceof Long) {
            return new BigDecimal(((Long) number).longValue());
        }
        if (number instanceof Integer) {
            return new BigDecimal(((Integer) number).intValue());
        }
        return number instanceof BigInteger ? new BigDecimal((BigInteger) number) : toBigDecimal(number.toString());
    }

    public static double bytesToDouble(byte[] bArr) {
        return bytesToDouble(bArr, DEFAULT_ORDER);
    }

    public static double bytesToFloat(byte[] bArr) {
        return bytesToFloat(bArr, DEFAULT_ORDER);
    }

    public static byte[] doubleToBytes(double d10) {
        return doubleToBytes(d10, DEFAULT_ORDER);
    }

    public static byte[] floatToBytes(float f10) {
        return floatToBytes(f10, DEFAULT_ORDER);
    }

    public static short bytesToShort(byte[] bArr) {
        return bytesToShort(bArr, DEFAULT_ORDER);
    }

    public static byte[] shortToBytes(short s10) {
        return shortToBytes(s10, DEFAULT_ORDER);
    }

    public static byte[] longToBytes(long j10) {
        return longToBytes(j10, DEFAULT_ORDER);
    }

    public static long bytesToLong(byte[] bArr, ByteOrder byteOrder) {
        return bytesToLong(bArr, 0, byteOrder);
    }

    public static long bytesToLong(byte[] bArr) {
        return bytesToLong(bArr, DEFAULT_ORDER);
    }

    public static int bytesToInt(byte[] bArr, ByteOrder byteOrder) {
        return bytesToInt(bArr, 0, byteOrder);
    }

    public static int bytesToInt(byte[] bArr) {
        return bytesToInt(bArr, DEFAULT_ORDER);
    }

    public static BigDecimal toBigDecimal(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigDecimal.ZERO;
        }
        try {
            Number number = parseNumber(str);
            if (number instanceof BigDecimal) {
                return (BigDecimal) number;
            }
            return new BigDecimal(number.toString());
        } catch (Exception unused) {
            return new BigDecimal(str);
        }
    }

    public static byte[] intToBytes(int i10) {
        return intToBytes(i10, DEFAULT_ORDER);
    }

    public static byte[] numberToBytes(Number number) {
        return numberToBytes(number, DEFAULT_ORDER);
    }
}
