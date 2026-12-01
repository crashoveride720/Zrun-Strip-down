package jo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import no.InterfaceC16567l;
import p614rp.C18248r0;
import p687vo.C19605c;
import p739xn.C20221e0;
import p765yn.C20792l;

/* JADX INFO: renamed from: jo.l */
/* JADX INFO: loaded from: classes5.dex */
public class C15108l extends C15106j {
    /* JADX INFO: renamed from: d */
    public static final void m78112d(File file, String str, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        str.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            m78126r(fileOutputStream, str, charset);
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m78113e(File file, String str, Charset charset, int i10, Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        if ((i10 & 2) != 0) {
            charset = C19605c.f98122b;
        }
        m78112d(file, str, charset);
    }

    /* JADX INFO: renamed from: f */
    public static final ByteBuffer m78114f(int i10, CharsetEncoder charsetEncoder) {
        charsetEncoder.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10 * ((int) Math.ceil(charsetEncoder.maxBytesPerChar())));
        byteBufferAllocate.getClass();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: g */
    public static final void m78115g(File file, Charset charset, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        charset.getClass();
        interfaceC16567l.getClass();
        C15113q.m78140c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), interfaceC16567l);
    }

    /* JADX INFO: renamed from: h */
    public static final CharsetEncoder m78116h(Charset charset) {
        charset.getClass();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m78117i(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i10 = (int) length;
            byte[] bArrM97617d = new byte[i10];
            int i11 = i10;
            int i12 = 0;
            while (i11 > 0) {
                int i13 = fileInputStream.read(bArrM97617d, i12, i11);
                if (i13 < 0) {
                    break;
                }
                i11 -= i13;
                i12 += i13;
            }
            if (i11 > 0) {
                bArrM97617d = Arrays.copyOf(bArrM97617d, i12);
            } else {
                int i14 = fileInputStream.read();
                if (i14 != -1) {
                    C15101e c15101e = new C15101e(8193);
                    c15101e.write(i14);
                    C15098b.m78091b(fileInputStream, c15101e, 0, 2, null);
                    int size = c15101e.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    bArrM97617d = C20792l.m97617d(c15101e.m78096g(), Arrays.copyOf(bArrM97617d, size), i10, 0, c15101e.size());
                }
            }
            C15099c.m78093a(fileInputStream, null);
            return bArrM97617d;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(fileInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final List<String> m78118j(File file, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        charset.getClass();
        final ArrayList arrayList = new ArrayList();
        m78115g(file, charset, new InterfaceC16567l() { // from class: jo.k
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C15108l.m78120l(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ List m78119k(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = C19605c.f98122b;
        }
        return m78118j(file, charset);
    }

    /* JADX INFO: renamed from: l */
    public static final C20221e0 m78120l(ArrayList arrayList, String str) {
        str.getClass();
        arrayList.add(str);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static final String m78121m(File file, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM78142e = C15113q.m78142e(inputStreamReader);
            C15099c.m78093a(inputStreamReader, null);
            return strM78142e;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(inputStreamReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ String m78122n(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = C19605c.f98122b;
        }
        return m78121m(file, charset);
    }

    /* JADX INFO: renamed from: o */
    public static void m78123o(File file, byte[] bArr) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        bArr.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m78124p(File file, String str, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        str.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m78126r(fileOutputStream, str, charset);
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m78125q(File file, String str, Charset charset, int i10, Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        if ((i10 & 2) != 0) {
            charset = C19605c.f98122b;
        }
        m78124p(file, str, charset);
    }

    /* JADX INFO: renamed from: r */
    public static final void m78126r(OutputStream outputStream, String str, Charset charset) throws IOException {
        outputStream.getClass();
        str.getClass();
        charset.getClass();
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderM78116h = m78116h(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        charsetEncoderM78116h.getClass();
        ByteBuffer byteBufferM78114f = m78114f(8192, charsetEncoderM78116h);
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            int iMin = Math.min(8192 - i11, str.length() - i10);
            int i12 = i10 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            cArrArray.getClass();
            str.getChars(i10, i12, cArrArray, i11);
            charBufferAllocate.limit(iMin + i11);
            i11 = 1;
            if (!charsetEncoderM78116h.encode(charBufferAllocate, byteBufferM78114f, i12 == str.length()).isUnderflow()) {
                C18248r0.m88772a("Check failed.");
                return;
            }
            outputStream.write(byteBufferM78114f.array(), 0, byteBufferM78114f.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i11 = 0;
            }
            charBufferAllocate.clear();
            byteBufferM78114f.clear();
            i10 = i12;
        }
    }
}
