package okhttp3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p058a.C3531m;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import jo.C15099c;
import kotlin.jvm.internal.C15493b;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15523q;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import okhttp3.C16877a;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Header;
import okhttp3.internal.p523io.FileSystem;
import p589qp.C17794a;
import p614rp.C18231j;
import p614rp.C18232j0;
import p614rp.C18241o;
import p614rp.C18248r0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18258w0;
import p614rp.InterfaceC18262y0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19626o;
import p739xn.C20220e;
import p739xn.C20221e0;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20796n;
import p765yn.C20803r;
import p765yn.C20804s;
import to.C18910f;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class Util {
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final Headers EMPTY_HEADERS = Headers.Companion.m84286of(new String[0]);
    public static final RequestBody EMPTY_REQUEST;
    public static final ResponseBody EMPTY_RESPONSE;
    private static final C18232j0 UNICODE_BOMS;
    public static final TimeZone UTC;
    private static final C19626o VERIFY_AS_IP_ADDRESS;
    public static final boolean assertionsEnabled;
    public static final String okHttpName;
    public static final String userAgent = "okhttp/4.12.0";

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, bArr, (MediaType) null, 1, (Object) null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        C18232j0.a aVar = C18232j0.f93344d;
        C18241o.a aVar2 = C18241o.f93358d;
        UNICODE_BOMS = aVar.m88686d(aVar2.m88746b("efbbbf"), aVar2.m88746b("feff"), aVar2.m88746b("fffe"), aVar2.m88746b("0000ffff"), aVar2.m88746b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        UTC = timeZone;
        VERIFY_AS_IP_ADDRESS = new C19626o("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        assertionsEnabled = false;
        okHttpName = C19614g0.m93870G0(C19614g0.m93869F0(OkHttpClient.class.getName(), "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: a */
    public static EventListener m84291a(EventListener eventListener, Call call) {
        eventListener.getClass();
        call.getClass();
        return eventListener;
    }

    public static final <E> void addIfAbsent(List<E> list, E e10) {
        list.getClass();
        if (list.contains(e10)) {
            return;
        }
        list.add(e10);
    }

    public static final long and(int i10, long j10) {
        return ((long) i10) & j10;
    }

    public static final EventListener.Factory asFactory(final EventListener eventListener) {
        eventListener.getClass();
        return new EventListener.Factory() { // from class: qp.b
            @Override // okhttp3.EventListener.Factory
            public final EventListener create(Call call) {
                return Util.m84291a(eventListener, call);
            }
        };
    }

    public static final void assertThreadDoesntHoldLock(Object obj) {
        obj.getClass();
        if (assertionsEnabled && Thread.holdsLock(obj)) {
            C16877a.m84287a(Thread.currentThread().getName(), " MUST NOT hold lock on ", obj);
        }
    }

    public static final void assertThreadHoldsLock(Object obj) {
        obj.getClass();
        if (!assertionsEnabled || Thread.holdsLock(obj)) {
            return;
        }
        C16877a.m84287a(Thread.currentThread().getName(), " MUST hold lock on ", obj);
    }

    /* JADX INFO: renamed from: b */
    public static Thread m84292b(String str, boolean z10, Runnable runnable) {
        str.getClass();
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z10);
        return thread;
    }

    public static final boolean canParseAsIpAddress(String str) {
        str.getClass();
        return VERIFY_AS_IP_ADDRESS.m93975g(str);
    }

    public static final boolean canReuseConnectionFor(HttpUrl httpUrl, HttpUrl httpUrl2) {
        httpUrl.getClass();
        httpUrl2.getClass();
        return C15526s.m79938b(httpUrl.host(), httpUrl2.host()) && httpUrl.port() == httpUrl2.port() && C15526s.m79938b(httpUrl.scheme(), httpUrl2.scheme());
    }

    public static final int checkDuration(String str, long j10, TimeUnit timeUnit) {
        str.getClass();
        if (j10 < 0) {
            throw new IllegalStateException((str + " < 0").toString());
        }
        if (timeUnit == null) {
            C18248r0.m88772a("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > 2147483647L) {
            C17794a.m87021a(str, " too large.");
            return 0;
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        C17794a.m87021a(str, " too small.");
        return 0;
    }

    public static final void checkOffsetAndCount(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void closeQuietly(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!C15526s.m79938b(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] concat(String[] strArr, String str) {
        strArr.getClass();
        str.getClass();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
        strArr2[C20796n.m97669K(strArr2)] = str;
        return strArr2;
    }

    public static final int delimiterOffset(String str, String str2, int i10, int i11) {
        str.getClass();
        str2.getClass();
        while (i10 < i11) {
            if (C19614g0.m93893Z(str2, str.charAt(i10), false, 2, null)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return delimiterOffset(str, str2, i10, i11);
    }

    public static final boolean discard(InterfaceC18262y0 interfaceC18262y0, int i10, TimeUnit timeUnit) {
        interfaceC18262y0.getClass();
        timeUnit.getClass();
        try {
            return skipAll(interfaceC18262y0, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final <T> List<T> filterList(Iterable<? extends T> iterable, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        iterable.getClass();
        interfaceC16567l.getClass();
        List<T> listM97725l = C20803r.m97725l();
        for (T t10 : iterable) {
            if (interfaceC16567l.invoke(t10).booleanValue()) {
                if (listM97725l.isEmpty()) {
                    listM97725l = new ArrayList<>();
                }
                C15520o0.m79914c(listM97725l).add(t10);
            }
        }
        return listM97725l;
    }

    public static final String format(String str, Object... objArr) {
        str.getClass();
        objArr.getClass();
        C15518n0 c15518n0 = C15518n0.f83341a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean hasIntersection(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        strArr.getClass();
        comparator.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itM79878a = C15493b.m79878a(strArr2);
                while (itM79878a.hasNext()) {
                    if (comparator.compare(str, (String) itM79878a.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long headersContentLength(Response response) {
        response.getClass();
        String str = response.headers().get("Content-Length");
        if (str != null) {
            return toLongOrDefault(str, -1L);
        }
        return -1L;
    }

    public static final void ignoreIoExceptions(InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        try {
            interfaceC16556a.invoke();
        } catch (IOException unused) {
        }
    }

    @SafeVarargs
    public static final <T> List<T> immutableListOf(T... tArr) {
        tArr.getClass();
        Object[] objArr = (Object[]) tArr.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(C20803r.m97728o(Arrays.copyOf(objArr, objArr.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int indexOf(String[] strArr, String str, Comparator<String> comparator) {
        strArr.getClass();
        str.getClass();
        comparator.getClass();
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], str) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(String str) {
        str.getClass();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (C15526s.m79939c(cCharAt, 31) <= 0 || C15526s.m79939c(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(String str, int i10, int i11) {
        str.getClass();
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i10, i11);
    }

    public static final int indexOfLastNonAsciiWhitespace(String str, int i10, int i11) {
        str.getClass();
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 != i10) {
                    i12--;
                }
            }
        }
        return i10;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i10, i11);
    }

    public static final int indexOfNonWhitespace(String str, int i10) {
        str.getClass();
        int length = str.length();
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return indexOfNonWhitespace(str, i10);
    }

    public static final String[] intersect(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        strArr.getClass();
        strArr2.getClass();
        comparator.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean isCivilized(FileSystem fileSystem, File file) throws IllegalAccessException, IOException, InvocationTargetException {
        fileSystem.getClass();
        file.getClass();
        InterfaceC18258w0 interfaceC18258w0Sink = fileSystem.sink(file);
        try {
            try {
                fileSystem.delete(file);
                C15099c.m78093a(interfaceC18258w0Sink, null);
                return true;
            } catch (IOException unused) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(interfaceC18258w0Sink, null);
                fileSystem.delete(file);
                return false;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(interfaceC18258w0Sink, th2);
                throw th3;
            }
        }
    }

    public static final boolean isHealthy(Socket socket, InterfaceC18235l interfaceC18235l) {
        socket.getClass();
        interfaceC18235l.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !interfaceC18235l.mo88618M0();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean isSensitiveHeader(String str) {
        str.getClass();
        return C19606c0.m93815H(str, "Authorization", true) || C19606c0.m93815H(str, "Cookie", true) || C19606c0.m93815H(str, "Proxy-Authorization", true) || C19606c0.m93815H(str, "Set-Cookie", true);
    }

    public static final void notify(Object obj) {
        obj.getClass();
        obj.notify();
    }

    public static final void notifyAll(Object obj) {
        obj.getClass();
        obj.notifyAll();
    }

    public static final int parseHexDigit(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final String peerName(Socket socket) {
        socket.getClass();
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        hostName.getClass();
        return hostName;
    }

    public static final Charset readBomAsCharset(InterfaceC18235l interfaceC18235l, Charset charset) throws IOException {
        interfaceC18235l.getClass();
        charset.getClass();
        int iMo88635d1 = interfaceC18235l.mo88635d1(UNICODE_BOMS);
        if (iMo88635d1 == -1) {
            return charset;
        }
        if (iMo88635d1 == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iMo88635d1 == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iMo88635d1 == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iMo88635d1 == 3) {
            return C19605c.f98121a.m93806a();
        }
        if (iMo88635d1 == 4) {
            return C19605c.f98121a.m93807b();
        }
        C3531m.m15300a();
        return null;
    }

    public static final <T> T readFieldOrNull(Object obj, Class<T> cls, String str) {
        Object fieldOrNull;
        obj.getClass();
        cls.getClass();
        str.getClass();
        Class<?> superclass = obj.getClass();
        while (true) {
            T tCast = null;
            if (C15526s.m79938b(superclass, Object.class)) {
                if (C15526s.m79938b(str, "delegate") || (fieldOrNull = readFieldOrNull(obj, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) readFieldOrNull(fieldOrNull, cls, str);
            }
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (cls.isInstance(obj2)) {
                    tCast = cls.cast(obj2);
                }
                return tCast;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                superclass.getClass();
            }
        }
    }

    public static final int readMedium(InterfaceC18235l interfaceC18235l) throws IOException {
        interfaceC18235l.getClass();
        return and(interfaceC18235l.readByte(), 255) | (and(interfaceC18235l.readByte(), 255) << 16) | (and(interfaceC18235l.readByte(), 255) << 8);
    }

    public static final boolean skipAll(InterfaceC18262y0 interfaceC18262y0, int i10, TimeUnit timeUnit) throws IOException {
        interfaceC18262y0.getClass();
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = interfaceC18262y0.timeout().hasDeadline() ? interfaceC18262y0.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        interfaceC18262y0.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            C18231j c18231j = new C18231j();
            while (interfaceC18262y0.read(c18231j, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                c18231j.m88639g();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC18262y0.timeout().clearDeadline();
                return true;
            }
            interfaceC18262y0.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC18262y0.timeout().clearDeadline();
                return false;
            }
            interfaceC18262y0.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return false;
        } catch (Throwable th2) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                interfaceC18262y0.timeout().clearDeadline();
            } else {
                interfaceC18262y0.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th2;
        }
    }

    public static final ThreadFactory threadFactory(final String str, final boolean z10) {
        str.getClass();
        return new ThreadFactory() { // from class: qp.c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Util.m84292b(str, z10, runnable);
            }
        };
    }

    public static final void threadName(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        str.getClass();
        interfaceC16556a.getClass();
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            interfaceC16556a.invoke();
        } finally {
            C15523q.m79929b(1);
            threadCurrentThread.setName(name);
            C15523q.m79928a(1);
        }
    }

    public static final List<Header> toHeaderList(Headers headers) {
        headers.getClass();
        C18910f c18910fM91904p = C18912h.m91904p(0, headers.size());
        ArrayList arrayList = new ArrayList(C20804s.m97735v(c18910fM91904p, 10));
        Iterator<Integer> it = c18910fM91904p.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC20787i0) it).nextInt();
            arrayList.add(new Header(headers.name(iNextInt), headers.value(iNextInt)));
        }
        return arrayList;
    }

    public static final Headers toHeaders(List<Header> list) {
        list.getClass();
        Headers.Builder builder = new Headers.Builder();
        for (Header header : list) {
            builder.addLenient$okhttp(header.component1().m88724L(), header.component2().m88724L());
        }
        return builder.build();
    }

    public static final String toHexString(long j10) {
        String hexString = Long.toHexString(j10);
        hexString.getClass();
        return hexString;
    }

    public static final String toHostHeader(HttpUrl httpUrl, boolean z10) {
        String strHost;
        httpUrl.getClass();
        if (C19614g0.m93895a0(httpUrl.host(), SystemInfoUtil.COLON, false, 2, null)) {
            strHost = "[" + httpUrl.host() + ']';
        } else {
            strHost = httpUrl.host();
        }
        if (!z10 && httpUrl.port() == HttpUrl.Companion.defaultPort(httpUrl.scheme())) {
            return strHost;
        }
        return strHost + ':' + httpUrl.port();
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl httpUrl, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return toHostHeader(httpUrl, z10);
    }

    public static final <T> List<T> toImmutableList(List<? extends T> list) {
        list.getClass();
        List<T> listUnmodifiableList = Collections.unmodifiableList(C20771a0.m97517F0(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final <K, V> Map<K, V> toImmutableMap(Map<K, ? extends V> map) {
        map.getClass();
        if (map.isEmpty()) {
            return C20795m0.m97642h();
        }
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public static final long toLongOrDefault(String str, long j10) {
        str.getClass();
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final int toNonNegativeInt(String str, int i10) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j10 < 0) {
                    return 0;
                }
                return (int) j10;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final String trimSubstring(String str, int i10, int i11) {
        str.getClass();
        int iIndexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i10, i11);
        return str.substring(iIndexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, iIndexOfFirstNonAsciiWhitespace, i11));
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return trimSubstring(str, i10, i11);
    }

    public static final void wait(Object obj) throws InterruptedException {
        obj.getClass();
        obj.wait();
    }

    public static final Throwable withSuppressed(Exception exc, List<? extends Exception> list) throws IllegalAccessException, InvocationTargetException {
        exc.getClass();
        list.getClass();
        Iterator<? extends Exception> it = list.iterator();
        while (it.hasNext()) {
            C20220e.m95598a(exc, it.next());
        }
        return exc;
    }

    public static final void writeMedium(InterfaceC18233k interfaceC18233k, int i10) throws IOException {
        interfaceC18233k.getClass();
        interfaceC18233k.writeByte((i10 >>> 16) & 255);
        interfaceC18233k.writeByte((i10 >>> 8) & 255);
        interfaceC18233k.writeByte(i10 & 255);
    }

    public static final int and(short s10, int i10) {
        return s10 & i10;
    }

    public static final int and(byte b10, int i10) {
        return b10 & i10;
    }

    public static final String toHexString(int i10) {
        String hexString = Integer.toHexString(i10);
        hexString.getClass();
        return hexString;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return delimiterOffset(str, c10, i10, i11);
    }

    public static final void closeQuietly(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void closeQuietly(ServerSocket serverSocket) {
        serverSocket.getClass();
        try {
            serverSocket.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final int delimiterOffset(String str, char c10, int i10, int i11) {
        str.getClass();
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int skipAll(C18231j c18231j, byte b10) throws EOFException {
        c18231j.getClass();
        int i10 = 0;
        while (!c18231j.mo88618M0() && c18231j.m88610F(0L) == b10) {
            i10++;
            c18231j.readByte();
        }
        return i10;
    }
}
