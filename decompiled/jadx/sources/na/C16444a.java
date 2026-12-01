package na;

import com.drake.net.exception.DownloadFileException;
import java.io.File;
import java.net.SocketException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import ma.C15939f;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import p328fa.C13634a;
import p391ia.AbstractC14578c;
import p601ra.C18026a;
import p614rp.C18219e0;
import p614rp.C18222f0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p765yn.C20771a0;
import pa.C17439h;

/* JADX INFO: renamed from: na.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C16444a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.String] */
    /* JADX INFO: renamed from: a */
    public static final File m82707a(Response response) throws DownloadFileException {
        String strM93898b1;
        ?? file;
        InterfaceC18235l interfaceC18235lSource;
        String strHeader$default;
        response.getClass();
        C15510j0 c15510j0 = new C15510j0();
        c15510j0.f83335a = C15939f.m81429c(response.request());
        File file2 = new File((String) c15510j0.f83335a);
        C15510j0 c15510j1 = new C15510j0();
        if (file2.isDirectory()) {
            String strM82709c = m82709c(response);
            strM93898b1 = strM82709c;
            file = new File((String) c15510j0.f83335a, strM82709c);
        } else {
            T t10 = c15510j0.f83335a;
            char c10 = File.separatorChar;
            c15510j0.f83335a = C19614g0.m93914j1((String) t10, c10, null, 2, null);
            strM93898b1 = C19614g0.m93898b1((String) t10, c10, null, 2, null);
            file = file2;
        }
        c15510j1.f83335a = file;
        try {
            if (file.exists()) {
                if (C15939f.m81432f(response.request()) && (strHeader$default = Response.header$default(response, "Content-MD5", null, 2, null)) != null && C15526s.m79938b(C18026a.m87896a((File) c15510j1.f83335a, true), strHeader$default)) {
                    C17439h c17439h = (C17439h) response.request().tag(C17439h.class);
                    if (c17439h != null && !c17439h.isEmpty()) {
                        long length = ((File) c15510j1.f83335a).length();
                        C13634a c13634a = new C13634a();
                        c13634a.m72709c(length);
                        c13634a.m72713g(length);
                        c13634a.m72711e(length);
                        c13634a.m72710d(true);
                        Iterator<AbstractC14578c> it = c17439h.iterator();
                        while (it.hasNext()) {
                            it.next().mo67912d(c13634a);
                        }
                    }
                    return (File) c15510j1.f83335a;
                }
                if (C15939f.m81428b(response.request()) && C15526s.m79938b(((File) c15510j1.f83335a).getName(), strM93898b1)) {
                    c15510j1.f83335a = m82708b(c15510j1, c15510j0, C15110n.m78134y((File) c15510j1.f83335a), C15110n.m78133x((File) c15510j1.f83335a), 1L);
                }
            }
            if (C15939f.m81433g(response.request())) {
                c15510j1.f83335a = new File((String) c15510j0.f83335a, ((File) c15510j1.f83335a).getName() + ".downloading");
            }
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody != null && (interfaceC18235lSource = responseBodyBody.source()) != null) {
                if (!((File) c15510j1.f83335a).exists()) {
                    ((File) c15510j1.f83335a).createNewFile();
                }
                InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(C18222f0.m88581h((File) c15510j1.f83335a, false, 1, null));
                try {
                    interfaceC18233kM88560c.mo88658r0(interfaceC18235lSource);
                    Util.closeQuietly(interfaceC18235lSource);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(interfaceC18233kM88560c, null);
                    if (!C15939f.m81433g(response.request())) {
                        return (File) c15510j1.f83335a;
                    }
                    File file3 = new File((String) c15510j0.f83335a, strM93898b1);
                    ((File) c15510j1.f83335a).renameTo(file3);
                    return file3;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(interfaceC18233kM88560c, th2);
                        throw th3;
                    }
                }
            }
            return null;
        } catch (SocketException e10) {
            if (C15939f.m81433g(response.request())) {
                ((File) c15510j1.f83335a).delete();
            }
            CancellationException cancellationException = new CancellationException(e10.toString());
            cancellationException.initCause(e10);
            throw cancellationException;
        } catch (Exception e11) {
            throw new DownloadFileException(response, null, e11, null, 10, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.io.File] */
    /* JADX INFO: renamed from: b */
    public static final File m82708b(C15510j0<File> c15510j0, C15510j0<String> c15510j1, String str, String str2, long j10) {
        ?? file = new File(c15510j1.f83335a, str + "_(" + j10 + ')' + str2);
        c15510j0.f83335a = file;
        return file.exists() ? m82708b(c15510j0, c15510j1, str, str2, j10 + 1) : c15510j0.f83335a;
    }

    /* JADX INFO: renamed from: c */
    public static final String m82709c(Response response) {
        response.getClass();
        String strM81430d = C15939f.m81430d(response.request());
        if (strM81430d == null || C19614g0.m93923o0(strM81430d)) {
            strM81430d = null;
        }
        if (strM81430d != null) {
            return strM81430d;
        }
        String strHeader$default = Response.header$default(response, "Content-Disposition", null, 2, null);
        if (strHeader$default != null) {
            String strM93888W0 = C19614g0.m93888W0(strHeader$default, "filename=", "");
            if (C19614g0.m93923o0(strM93888W0)) {
                strM93888W0 = null;
            }
            if (strM93888W0 != null) {
                return strM93888W0;
            }
            String strM93888W1 = C19614g0.m93888W0(strHeader$default, "filename*=", "");
            char[] charArray = "UTF-8''".toCharArray();
            charArray.getClass();
            String strM93924o1 = C19614g0.m93924o1(strM93888W1, Arrays.copyOf(charArray, charArray.length));
            if (C19614g0.m93923o0(strM93924o1)) {
                strM93924o1 = null;
            }
            if (strM93924o1 != null) {
                return strM93924o1;
            }
        }
        String strM93908g1 = C19614g0.m93908g1((String) C20771a0.m97544j0(response.request().url().pathSegments()), "?", null, 2, null);
        if (C19614g0.m93923o0(strM93908g1)) {
            return "unknown_" + System.currentTimeMillis();
        }
        if (C15939f.m81431e(response.request())) {
            try {
                strM93908g1 = URLDecoder.decode(strM93908g1, "UTF8");
            } catch (Exception unused) {
            }
        }
        strM93908g1.getClass();
        return strM93908g1;
    }
}
