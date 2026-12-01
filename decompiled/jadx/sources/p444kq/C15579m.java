package p444kq;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.Constants;
import com.jieli.component.audio.AudioConfig;
import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import okhttp3.Call;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import p316eq.C13447c;
import p339fq.C13798c;
import p423jq.C15115a;
import p614rp.C18231j;
import p614rp.InterfaceC18235l;
import p687vo.C19605c;
import p767yp.C20929b;
import p767yp.C20930c;
import p792zp.C21381b;

/* JADX INFO: renamed from: kq.m */
/* JADX INFO: loaded from: classes6.dex */
public class C15579m {

    /* JADX INFO: renamed from: a */
    public static boolean f83440a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f83441b = false;

    /* JADX INFO: renamed from: c */
    public static int f83442c = -1;

    /* JADX INFO: renamed from: a */
    public static boolean m80047a(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || str.equalsIgnoreCase("identity") || str.equalsIgnoreCase(Constants.CP_GZIP)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static String m80048b(List<Cookie> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                sb2.append("; ");
            }
            Cookie cookie = list.get(i10);
            sb2.append(cookie.name());
            sb2.append('=');
            sb2.append(cookie.value());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m80049c(String str, int i10) {
        if (i10 < 0) {
            return str;
        }
        try {
            JSONTokener jSONTokener = new JSONTokener(str);
            if (str.startsWith("[")) {
                JSONArray jSONArray = new JSONArray(jSONTokener);
                if (!jSONTokener.more()) {
                    return new C15576j(i10).m80038q(jSONArray).toString();
                }
            } else {
                if (!str.startsWith("{")) {
                    return str;
                }
                JSONObject jSONObject = new JSONObject(jSONTokener);
                if (!jSONTokener.more()) {
                    return new C15576j(i10).m80039r(jSONObject).toString();
                }
            }
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Charset m80050d(RequestBody requestBody) {
        MediaType mediaTypeContentType = requestBody.contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(C19605c.f98122b) : C19605c.f98122b;
    }

    /* JADX INFO: renamed from: e */
    public static Charset m80051e(ResponseBody responseBody) {
        MediaType mediaTypeContentType = responseBody.contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(C19605c.f98122b) : C19605c.f98122b;
    }

    /* JADX INFO: renamed from: f */
    public static String m80052f(HttpUrl httpUrl) {
        String strHost;
        if (httpUrl.host().contains(SystemInfoUtil.COLON)) {
            strHost = "[" + httpUrl.host() + "]";
        } else {
            strHost = httpUrl.host();
        }
        return strHost + SystemInfoUtil.COLON + httpUrl.port();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m80053g() {
        return f83440a;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m80054h(C18231j c18231j) {
        try {
            C18231j c18231j2 = new C18231j();
            c18231j.m88651m(c18231j2, 0L, c18231j.size() < 64 ? c18231j.size() : 64L);
            for (int i10 = 0; i10 < 16 && !c18231j2.mo88618M0(); i10++) {
                int iM88657q0 = c18231j2.m88657q0();
                if (Character.isISOControl(iM88657q0) && !Character.isWhitespace(iM88657q0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m80055i() {
        return f83441b;
    }

    /* JADX INFO: renamed from: j */
    public static void m80056j(Request request, CookieJar cookieJar) {
        if (f83440a) {
            try {
                Request.Builder builderNewBuilder = request.newBuilder();
                StringBuilder sb2 = new StringBuilder("<------ rxhttp/3.3.4 ");
                sb2.append(C21381b.m99595d());
                sb2.append(" request start ------>\n");
                sb2.append(request.method());
                sb2.append(" ");
                sb2.append(request.url());
                RequestBody requestBodyBody = request.body();
                if (requestBodyBody != null) {
                    MediaType mediaTypeContentType = requestBodyBody.contentType();
                    if (mediaTypeContentType != null) {
                        builderNewBuilder.header("Content-Type", mediaTypeContentType.toString());
                    }
                    long jContentLength = requestBodyBody.contentLength();
                    if (jContentLength != -1) {
                        builderNewBuilder.header("Content-Length", String.valueOf(jContentLength));
                        builderNewBuilder.removeHeader("Transfer-Encoding");
                    } else {
                        builderNewBuilder.header("Transfer-Encoding", "chunked");
                        builderNewBuilder.removeHeader("Content-Length");
                    }
                }
                if (request.header("Host") == null) {
                    builderNewBuilder.header("Host", m80052f(request.url()));
                }
                if (request.header("Connection") == null) {
                    builderNewBuilder.header("Connection", "Keep-Alive");
                }
                if (request.header("Accept-Encoding") == null && request.header(JNISearchConst.JNI_RANGE) == null) {
                    builderNewBuilder.header("Accept-Encoding", Constants.CP_GZIP);
                }
                List<Cookie> listLoadForRequest = cookieJar.loadForRequest(request.url());
                if (!listLoadForRequest.isEmpty()) {
                    builderNewBuilder.header("Cookie", m80048b(listLoadForRequest));
                }
                if (request.header("User-Agent") == null) {
                    builderNewBuilder.header("User-Agent", C21381b.m99595d());
                }
                sb2.append("\n");
                sb2.append(m80062p(builderNewBuilder.build().headers()));
                if (requestBodyBody != null) {
                    sb2.append("\n");
                    if (m80047a(request.headers())) {
                        sb2.append("(binary ");
                        sb2.append(requestBodyBody.contentLength());
                        sb2.append("-byte encoded body omitted)");
                    } else {
                        sb2.append(m80049c(m80063q(requestBodyBody), f83442c));
                    }
                }
                C20929b.m98085b().mo98087d("RxHttp", sb2.toString());
            } catch (Throwable th2) {
                C20929b.m98085b().mo98088e("RxHttp", new C13798c("Request start log printing failed", th2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00cb A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:5:0x000f, B:9:0x0026, B:12:0x0032, B:21:0x007c, B:23:0x00cb, B:25:0x00dd, B:16:0x004c, B:18:0x0052, B:19:0x0068), top: B:29:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00db  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x00cb, please report this as an issue */
    /* JADX INFO: renamed from: k */
    public static void m80057k(Response response, C15578l c15578l) {
        String str;
        long jM80046a;
        String str2;
        if (f83440a) {
            try {
                ResponseBody responseBodyBody = response.body();
                Request request = response.request();
                long jM80046a2 = c15578l.m80046a();
                if (!m80061o(response) || responseBodyBody == null) {
                    str = "No Response Body";
                } else {
                    if (!m80047a(response.headers())) {
                        if (m80060n(responseBodyBody)) {
                            String strM80049c = m80049c(m80064r(response), f83442c);
                            jM80046a = c15578l.m80046a() - jM80046a2;
                            str = strM80049c;
                        } else {
                            str = "(binary " + responseBodyBody.contentLength() + "-byte non-text body omitted)";
                        }
                        StringBuilder sb2 = new StringBuilder("<------ rxhttp/3.3.4 ");
                        sb2.append(C21381b.m99595d());
                        sb2.append(" request end ------>\n");
                        sb2.append(request.method());
                        sb2.append(" ");
                        sb2.append(request.url());
                        sb2.append("\n\n");
                        sb2.append(response.protocol());
                        sb2.append(" ");
                        sb2.append(response.code());
                        sb2.append(" ");
                        sb2.append(response.message());
                        sb2.append(" ");
                        sb2.append(jM80046a2);
                        sb2.append("ms");
                        if (jM80046a > 0) {
                            str2 = " " + jM80046a + "ms";
                        } else {
                            str2 = "";
                        }
                        sb2.append(str2);
                        sb2.append("\n");
                        sb2.append(m80062p(response.headers()));
                        sb2.append("\n");
                        sb2.append(str);
                        C20929b.m98085b().mo98089f("RxHttp", sb2.toString());
                    }
                    str = "(binary " + responseBodyBody.contentLength() + "-byte encoded body omitted)";
                }
                jM80046a = 0;
                StringBuilder sb3 = new StringBuilder("<------ rxhttp/3.3.4 ");
                sb3.append(C21381b.m99595d());
                sb3.append(" request end ------>\n");
                sb3.append(request.method());
                sb3.append(" ");
                sb3.append(request.url());
                sb3.append("\n\n");
                sb3.append(response.protocol());
                sb3.append(" ");
                sb3.append(response.code());
                sb3.append(" ");
                sb3.append(response.message());
                sb3.append(" ");
                sb3.append(jM80046a2);
                sb3.append("ms");
                if (jM80046a > 0) {
                    str2 = " " + jM80046a + "ms";
                } else {
                    str2 = "";
                }
                sb3.append(str2);
                sb3.append("\n");
                sb3.append(m80062p(response.headers()));
                sb3.append("\n");
                sb3.append(str);
                C20929b.m98085b().mo98089f("RxHttp", sb3.toString());
            } catch (Throwable th2) {
                C20929b.m98085b().mo98088e("RxHttp", new C13798c("Request end log printing failed", th2));
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m80058l(Call call, Throwable th2) {
        if (f83440a) {
            if (call != null) {
                th2 = new C13798c(call.request(), th2);
            }
            C20929b.m98085b().mo98088e("RxHttp", th2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m80059m(MultipartBody multipartBody) {
        long jContentLength;
        byte[] bArr = {58, CommandCode.COMMAND_SET_REAL_SYNCH};
        byte[] bArr2 = {13, 10};
        byte[] bArr3 = {CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA};
        C18231j c18231j = new C18231j();
        for (MultipartBody.Part part : multipartBody.parts()) {
            Headers headers = part.headers();
            RequestBody requestBodyBody = part.body();
            c18231j.write(bArr3).mo88620O(multipartBody.boundary()).write(bArr2);
            if (headers != null) {
                int size = headers.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c18231j.mo88620O(headers.name(i10)).write(bArr).mo88620O(headers.value(i10)).write(bArr2);
                }
            }
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                c18231j.mo88620O("Content-Type: ").mo88620O(mediaTypeContentType.toString()).write(bArr2);
            }
            try {
                jContentLength = requestBodyBody.contentLength();
            } catch (IOException e10) {
                e10.printStackTrace();
                jContentLength = -1;
            }
            c18231j.mo88620O("Content-Length: ").mo88661u0(jContentLength).write(bArr2);
            if (requestBodyBody instanceof MultipartBody) {
                c18231j.write(bArr2).mo88620O(m80059m((MultipartBody) requestBodyBody));
            } else if (requestBodyBody instanceof C13447c) {
                c18231j.mo88620O("(binary " + jContentLength + "-byte file body omitted)");
            } else if (m80066t() && requestBodyBody.isDuplex()) {
                c18231j.mo88620O("(binary " + jContentLength + "-byte duplex body omitted)");
            } else if (m80066t() && requestBodyBody.isOneShot()) {
                c18231j.mo88620O("(binary " + jContentLength + "-byte one-shot body omitted)");
            } else if (jContentLength > 1024) {
                c18231j.mo88620O("(binary " + jContentLength + "-byte body omitted)");
            } else {
                try {
                    requestBodyBody.writeTo(c18231j);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            if (jContentLength > 0) {
                c18231j.write(bArr2);
            }
            c18231j.write(bArr2);
        }
        c18231j.write(bArr3).mo88620O(multipartBody.boundary()).write(bArr3);
        return c18231j.mo88626X0(m80050d(multipartBody));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m80060n(ResponseBody responseBody) {
        MediaType mediaTypeContentType = responseBody.contentType();
        if (mediaTypeContentType != null) {
            String strType = mediaTypeContentType.type();
            String strSubtype = mediaTypeContentType.subtype();
            if (strType.equalsIgnoreCase(TextBundle.TEXT_ENTRY) || strSubtype.equalsIgnoreCase(BodyData.TYPE_JSON) || strSubtype.equalsIgnoreCase("xml")) {
                return true;
            }
            if (strType.equalsIgnoreCase("image") || strType.equalsIgnoreCase(AudioConfig.DIR_AUDIO) || strType.equalsIgnoreCase("video") || strSubtype.equalsIgnoreCase("zip")) {
                return false;
            }
        }
        return (mediaTypeContentType == null || mediaTypeContentType.charset() == null || responseBody.contentLength() >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m80061o(Response response) {
        return m80067u() ? HttpHeaders.promisesBody(response) : HttpHeaders.hasBody(response);
    }

    /* JADX INFO: renamed from: p */
    public static String m80062p(Headers headers) {
        StringBuilder sb2 = new StringBuilder();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(headers.name(i10));
            sb2.append(": ");
            sb2.append(headers.value(i10));
            sb2.append("\n");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: q */
    public static String m80063q(RequestBody requestBody) throws IOException {
        long jContentLength;
        if (requestBody instanceof C15115a) {
            requestBody = ((C15115a) requestBody).m78180a();
        }
        if (requestBody instanceof MultipartBody) {
            return m80059m((MultipartBody) requestBody);
        }
        try {
            jContentLength = requestBody.contentLength();
        } catch (IOException e10) {
            e10.printStackTrace();
            jContentLength = -1;
        }
        if (requestBody instanceof C13447c) {
            return "(binary " + jContentLength + "-byte file body omitted)";
        }
        if (m80066t() && requestBody.isDuplex()) {
            return "(binary " + jContentLength + "-byte duplex body omitted)";
        }
        if (m80066t() && requestBody.isOneShot()) {
            return "(binary " + jContentLength + "-byte one-shot body omitted)";
        }
        C18231j c18231j = new C18231j();
        requestBody.writeTo(c18231j);
        if (m80054h(c18231j)) {
            return c18231j.mo88626X0(m80050d(requestBody));
        }
        return "(binary " + requestBody.contentLength() + "-byte body omitted)";
    }

    /* JADX INFO: renamed from: r */
    public static String m80064r(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        boolean zM99596e = C21381b.m99596e(response);
        InterfaceC18235l interfaceC18235lSource = responseBodyBody.source();
        interfaceC18235lSource.mo88625X(Long.MAX_VALUE);
        C18231j c18231jMo88665x = interfaceC18235lSource.mo88665x();
        if (m80054h(c18231jMo88665x)) {
            String strMo88626X0 = c18231jMo88665x.clone().mo88626X0(m80051e(responseBodyBody));
            return zM99596e ? C20930c.m98100i(strMo88626X0) : strMo88626X0;
        }
        return "(binary " + c18231jMo88665x.size() + "-byte body omitted)";
    }

    /* JADX INFO: renamed from: s */
    public static void m80065s(boolean z10, boolean z11, int i10) {
        f83440a = z10;
        f83441b = z11;
        f83442c = i10;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m80066t() {
        return C21381b.m99597f("3.14.0") >= 0;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m80067u() {
        return C21381b.m99597f("4.0.0") >= 0;
    }
}
