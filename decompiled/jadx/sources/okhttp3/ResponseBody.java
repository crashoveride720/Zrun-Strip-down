package okhttp3;

import com.baidu.p055ar.C2923a0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16567l;
import okhttp3.internal.Util;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.InterfaceC18235l;
import p687vo.C19605c;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ResponseBody implements Closeable {
    public static final Companion Companion = new Companion(null);
    private Reader reader;

    public static final class BomAwareReader extends Reader {
        private final Charset charset;
        private boolean closed;
        private Reader delegate;
        private final InterfaceC18235l source;

        public BomAwareReader(InterfaceC18235l interfaceC18235l, Charset charset) {
            interfaceC18235l.getClass();
            charset.getClass();
            this.source = interfaceC18235l;
            this.charset = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C20221e0 c20221e0;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader != null) {
                reader.close();
                c20221e0 = C20221e0.f100007a;
            } else {
                c20221e0 = null;
            }
            if (c20221e0 == null) {
                this.source.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) throws IOException {
            cArr.getClass();
            if (this.closed) {
                C2923a0.m12816a("Stream closed");
                return 0;
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.mo88662u1(), Util.readBomAsCharset(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i10, i11);
        }
    }

    private final Charset charset() {
        Charset charset;
        MediaType mediaTypeContentType = contentType();
        return (mediaTypeContentType == null || (charset = mediaTypeContentType.charset(C19605c.f98122b)) == null) ? C19605c.f98122b : charset;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(InterfaceC16567l<? super InterfaceC18235l, ? extends T> interfaceC16567l, InterfaceC16567l<? super T, Integer> interfaceC16567l2) throws IllegalAccessException, IOException, InvocationTargetException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        InterfaceC18235l interfaceC18235lSource = source();
        try {
            T tInvoke = interfaceC16567l.invoke(interfaceC18235lSource);
            C15523q.m79929b(1);
            C15099c.m78093a(interfaceC18235lSource, null);
            C15523q.m79928a(1);
            int iIntValue = interfaceC16567l2.invoke(tInvoke).intValue();
            if (jContentLength == -1 || jContentLength == iIntValue) {
                return tInvoke;
            }
            C16880d.m84290a(jContentLength, iIntValue);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15523q.m79929b(1);
                C15099c.m78093a(interfaceC18235lSource, th2);
                C15523q.m79928a(1);
                throw th3;
            }
        }
    }

    public static final ResponseBody create(String str, MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    public final InputStream byteStream() {
        return source().mo88662u1();
    }

    public final C18241o byteString() throws IllegalAccessException, IOException, InvocationTargetException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        InterfaceC18235l interfaceC18235lSource = source();
        try {
            C18241o c18241oMo88633c1 = interfaceC18235lSource.mo88633c1();
            C15099c.m78093a(interfaceC18235lSource, null);
            int iM88719F = c18241oMo88633c1.m88719F();
            if (jContentLength == -1 || jContentLength == iM88719F) {
                return c18241oMo88633c1;
            }
            C16880d.m84290a(jContentLength, iM88719F);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(interfaceC18235lSource, th2);
                throw th3;
            }
        }
    }

    public final byte[] bytes() throws IllegalAccessException, IOException, InvocationTargetException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        InterfaceC18235l interfaceC18235lSource = source();
        try {
            byte[] bArrMo88617K0 = interfaceC18235lSource.mo88617K0();
            C15099c.m78093a(interfaceC18235lSource, null);
            int length = bArrMo88617K0.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrMo88617K0;
            }
            C16880d.m84290a(jContentLength, length);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(interfaceC18235lSource, th2);
                throw th3;
            }
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
        this.reader = bomAwareReader;
        return bomAwareReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract InterfaceC18235l source();

    public final String string() throws IllegalAccessException, IOException, InvocationTargetException {
        InterfaceC18235l interfaceC18235lSource = source();
        try {
            String strMo88626X0 = interfaceC18235lSource.mo88626X0(Util.readBomAsCharset(interfaceC18235lSource, charset()));
            C15099c.m78093a(interfaceC18235lSource, null);
            return strMo88626X0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(interfaceC18235lSource, th2);
                throw th3;
            }
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, InterfaceC18235l interfaceC18235l, MediaType mediaType, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mediaType = null;
            }
            if ((i10 & 2) != 0) {
                j10 = -1;
            }
            return companion.create(interfaceC18235l, mediaType, j10);
        }

        public final ResponseBody create(String str, MediaType mediaType) {
            str.getClass();
            Charset charset = C19605c.f98122b;
            if (mediaType != null) {
                Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
                if (charsetCharset$default == null) {
                    mediaType = MediaType.Companion.parse(mediaType + "; charset=utf-8");
                } else {
                    charset = charsetCharset$default;
                }
            }
            C18231j c18231jM88605C1 = new C18231j().m88605C1(str, charset);
            return create(c18231jM88605C1, mediaType, c18231jM88605C1.size());
        }

        private Companion() {
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(bArr, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, C18241o c18241o, MediaType mediaType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(c18241o, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, String str, MediaType mediaType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        public final ResponseBody create(byte[] bArr, MediaType mediaType) {
            bArr.getClass();
            return create(new C18231j().write(bArr), mediaType, bArr.length);
        }

        public final ResponseBody create(C18241o c18241o, MediaType mediaType) {
            c18241o.getClass();
            return create(new C18231j().mo88627Y(c18241o), mediaType, c18241o.m88719F());
        }

        public final ResponseBody create(final InterfaceC18235l interfaceC18235l, final MediaType mediaType, final long j10) {
            interfaceC18235l.getClass();
            return new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
                @Override // okhttp3.ResponseBody
                public long contentLength() {
                    return j10;
                }

                @Override // okhttp3.ResponseBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.ResponseBody
                public InterfaceC18235l source() {
                    return interfaceC18235l;
                }
            };
        }

        public final ResponseBody create(MediaType mediaType, String str) {
            str.getClass();
            return create(str, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, byte[] bArr) {
            bArr.getClass();
            return create(bArr, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, C18241o c18241o) {
            c18241o.getClass();
            return create(c18241o, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, long j10, InterfaceC18235l interfaceC18235l) {
            interfaceC18235l.getClass();
            return create(interfaceC18235l, mediaType, j10);
        }
    }

    public static final ResponseBody create(MediaType mediaType, long j10, InterfaceC18235l interfaceC18235l) {
        return Companion.create(mediaType, j10, interfaceC18235l);
    }

    public static final ResponseBody create(MediaType mediaType, String str) {
        return Companion.create(mediaType, str);
    }

    public static final ResponseBody create(MediaType mediaType, C18241o c18241o) {
        return Companion.create(mediaType, c18241o);
    }

    public static final ResponseBody create(MediaType mediaType, byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    public static final ResponseBody create(InterfaceC18235l interfaceC18235l, MediaType mediaType, long j10) {
        return Companion.create(interfaceC18235l, mediaType, j10);
    }

    public static final ResponseBody create(C18241o c18241o, MediaType mediaType) {
        return Companion.create(c18241o, mediaType);
    }

    public static final ResponseBody create(byte[] bArr, MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }
}
