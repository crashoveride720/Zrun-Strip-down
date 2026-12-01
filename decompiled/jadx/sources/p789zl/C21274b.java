package p789zl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import jo.C15098b;
import jo.C15099c;
import p467lq.C15836a;
import p687vo.C19605c;
import p687vo.C19606c0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: zl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C21274b {

    /* JADX INFO: renamed from: a */
    public static final C21274b f103085a = new C21274b();

    /* JADX INFO: renamed from: a */
    public final long m99154a(String str, int i10, int i11, int i12) {
        str.getClass();
        File file = new File(str);
        if (!file.exists()) {
            return 0L;
        }
        return (file.length() * 1000) / ((long) ((i10 * i11) * (i12 / 8)));
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m99155b(byte[] bArr, int i10, int i11, int i12) {
        if (i10 == i11) {
            return bArr;
        }
        int i13 = i12 / 8;
        int i14 = i10 * i13;
        int i15 = i11 * i13;
        int length = bArr.length / i14;
        byte[] bArr2 = new byte[length * i15];
        int i16 = 0;
        if (i10 == 1 && i11 == 2) {
            while (i16 < length) {
                int i17 = i16 * i14;
                int i18 = i16 * i15;
                System.arraycopy(bArr, i17, bArr2, i18, i13);
                System.arraycopy(bArr, i17, bArr2, i18 + i13, i13);
                i16++;
            }
        } else if (i10 == 2 && i11 == 1) {
            while (i16 < length) {
                int i19 = i16 * i14;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i19, i13);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                ByteBuffer.wrap(bArr2, i16 * i15, i13).order(byteOrder).putShort((short) ((byteBufferWrap.order(byteOrder).getShort() + ByteBuffer.wrap(bArr, i19 + i13, i13).order(byteOrder).getShort()) / 2));
                i16++;
            }
        }
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [byte[]] */
    /* JADX INFO: renamed from: c */
    public final String m99156c(String str, int i10, int i11, int i12, Integer num, Integer num2) {
        String strM93824Q;
        File fileM78092c;
        str.getClass();
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            C15836a.f84054a.m80962q("AudioConverter").mo80954b("PCM文件不存在: " + str, new Object[0]);
            return null;
        }
        int iIntValue = num != null ? num.intValue() : i10;
        int iIntValue2 = num2 != null ? num2.intValue() : i11;
        String str2 = "record_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date()) + ".wav";
        String parent = file.getParent();
        if (parent != null) {
            strM93824Q = parent + File.separator + str2;
        } else {
            strM93824Q = C19606c0.m93824Q(str, ".pcm", ".wav", false, 4, null);
        }
        File file2 = new File(strM93824Q);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                try {
                    fileM78092c = C15098b.m78092c(fileInputStream);
                    C15099c.m78093a(fileInputStream, null);
                    int i13 = iIntValue2;
                    int i14 = iIntValue;
                    m99159f(file2, m99157d(fileM78092c, i10, i11, i14, i13, i12), i14, i13, i12);
                    C15836a.f84054a.m80962q("AudioConverter").mo80953a("PCM转WAV成功: " + str + " -> " + strM93824Q + " (" + i10 + "Hz/" + i11 + "ch -> " + i14 + "Hz/" + i13 + "ch)", new Object[0]);
                    return strM93824Q;
                } catch (Throwable th2) {
                    fileM78092c = file2;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                e = e10;
                C15836a.f84054a.m80962q("AudioConverter").mo80955c(e, "PCM转WAV失败: " + str, new Object[0]);
                if (fileM78092c.exists()) {
                    fileM78092c.delete();
                }
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            fileM78092c = file2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m99157d(byte[] bArr, int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        if (i10 != i12) {
            i15 = i11;
            i16 = i14;
            bArr = m99158e(bArr, i10, i12, i15, i16);
            C15836a.f84054a.m80962q("AudioConverter").mo80953a("重采样: " + i10 + "Hz -> " + i12 + "Hz", new Object[0]);
        } else {
            i15 = i11;
            i16 = i14;
        }
        if (i15 == i13) {
            return bArr;
        }
        byte[] bArrM99155b = m99155b(bArr, i15, i13, i16);
        C15836a.f84054a.m80962q("AudioConverter").mo80953a("声道转换: " + i15 + "ch -> " + i13 + "ch", new Object[0]);
        return bArrM99155b;
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m99158e(byte[] bArr, int i10, int i11, int i12, int i13) {
        if (i10 == i11) {
            return bArr;
        }
        int i14 = i12 * (i13 / 8);
        int length = ((bArr.length / i14) * i11) / i10;
        byte[] bArr2 = new byte[length * i14];
        int i15 = 0;
        if (i10 == 16000 && i11 == 8000) {
            while (i15 < length) {
                System.arraycopy(bArr, i15 * 2 * i14, bArr2, i15 * i14, i14);
                i15++;
            }
        } else {
            double d10 = ((double) i10) / ((double) i11);
            while (i15 < length) {
                int i16 = ((int) (((double) i15) * d10)) * i14;
                int i17 = i15 * i14;
                if (i16 + i14 <= bArr.length) {
                    System.arraycopy(bArr, i16, bArr2, i17, i14);
                }
                i15++;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: f */
    public final void m99159f(File file, byte[] bArr, int i10, int i11, int i12) throws IllegalAccessException, IOException, InvocationTargetException {
        int i13 = i12 / 8;
        int i14 = i10 * i11 * i13;
        int i15 = i13 * i11;
        int length = bArr.length;
        int i16 = length + 36;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.setLength(0L);
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
            Charset charset = C19605c.f98122b;
            byte[] bytes = "RIFF".getBytes(charset);
            bytes.getClass();
            byteBufferOrder.put(bytes);
            byteBufferOrder.putInt(i16);
            byte[] bytes2 = "WAVE".getBytes(charset);
            bytes2.getClass();
            byteBufferOrder.put(bytes2);
            byte[] bytes3 = "fmt ".getBytes(charset);
            bytes3.getClass();
            byteBufferOrder.put(bytes3);
            byteBufferOrder.putInt(16);
            byteBufferOrder.putShort((short) 1);
            byteBufferOrder.putShort((short) i11);
            byteBufferOrder.putInt(i10);
            byteBufferOrder.putInt(i14);
            byteBufferOrder.putShort((short) i15);
            byteBufferOrder.putShort((short) i12);
            byte[] bytes4 = "data".getBytes(charset);
            bytes4.getClass();
            byteBufferOrder.put(bytes4);
            byteBufferOrder.putInt(length);
            randomAccessFile.write(byteBufferOrder.array());
            randomAccessFile.write(bArr);
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(randomAccessFile, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(randomAccessFile, th2);
                throw th3;
            }
        }
    }
}
