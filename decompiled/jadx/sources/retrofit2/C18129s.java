package retrofit2;

import com.baidu.p055ar.C2968b0;
import com.baidu.p057b.p058a.C3531m;
import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import p614rp.C18231j;
import p614rp.InterfaceC18233k;

/* JADX INFO: renamed from: retrofit2.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18129s {

    /* JADX INFO: renamed from: l */
    public static final char[] f93139l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m */
    public static final Pattern f93140m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a */
    public final String f93141a;

    /* JADX INFO: renamed from: b */
    public final HttpUrl f93142b;

    /* JADX INFO: renamed from: c */
    public String f93143c;

    /* JADX INFO: renamed from: d */
    public HttpUrl.Builder f93144d;

    /* JADX INFO: renamed from: e */
    public final Request.Builder f93145e = new Request.Builder();

    /* JADX INFO: renamed from: f */
    public final Headers.Builder f93146f;

    /* JADX INFO: renamed from: g */
    public MediaType f93147g;

    /* JADX INFO: renamed from: h */
    public final boolean f93148h;

    /* JADX INFO: renamed from: i */
    public MultipartBody.Builder f93149i;

    /* JADX INFO: renamed from: j */
    public FormBody.Builder f93150j;

    /* JADX INFO: renamed from: k */
    public RequestBody f93151k;

    /* JADX INFO: renamed from: retrofit2.s$a */
    public static class a extends RequestBody {

        /* JADX INFO: renamed from: a */
        public final RequestBody f93152a;

        /* JADX INFO: renamed from: b */
        public final MediaType f93153b;

        public a(RequestBody requestBody, MediaType mediaType) {
            this.f93152a = requestBody;
            this.f93153b = mediaType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() throws IOException {
            return this.f93152a.contentLength();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f93153b;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(InterfaceC18233k interfaceC18233k) throws IOException {
            this.f93152a.writeTo(interfaceC18233k);
        }
    }

    public C18129s(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.f93141a = str;
        this.f93142b = httpUrl;
        this.f93143c = str2;
        this.f93147g = mediaType;
        this.f93148h = z10;
        if (headers != null) {
            this.f93146f = headers.newBuilder();
        } else {
            this.f93146f = new Headers.Builder();
        }
        if (z11) {
            this.f93150j = new FormBody.Builder();
        } else if (z12) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f93149i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m88359i(String str, boolean z10) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C18231j c18231j = new C18231j();
                c18231j.mo88624T(str, 0, iCharCount);
                m88360j(c18231j, str, iCharCount, length, z10);
                return c18231j.m88654p0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static void m88360j(C18231j c18231j, String str, int i10, int i11, boolean z10) throws EOFException {
        C18231j c18231j2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (c18231j2 == null) {
                        c18231j2 = new C18231j();
                    }
                    c18231j2.m88615H1(iCodePointAt);
                    while (!c18231j2.mo88618M0()) {
                        byte b10 = c18231j2.readByte();
                        c18231j.writeByte(37);
                        char[] cArr = f93139l;
                        c18231j.writeByte(cArr[((b10 & 255) >> 4) & 15]);
                        c18231j.writeByte(cArr[b10 & 15]);
                    }
                } else {
                    c18231j.m88615H1(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m88361a(String str, String str2, boolean z10) {
        FormBody.Builder builder = this.f93150j;
        if (z10) {
            builder.addEncoded(str, str2);
        } else {
            builder.add(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m88362b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f93146f.add(str, str2);
            return;
        }
        try {
            this.f93147g = MediaType.get(str2);
        } catch (IllegalArgumentException e10) {
            C18128r.m88358a("Malformed content type: ", str2, e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m88363c(Headers headers) {
        this.f93146f.addAll(headers);
    }

    /* JADX INFO: renamed from: d */
    public void m88364d(Headers headers, RequestBody requestBody) {
        this.f93149i.addPart(headers, requestBody);
    }

    /* JADX INFO: renamed from: e */
    public void m88365e(MultipartBody.Part part) {
        this.f93149i.addPart(part);
    }

    /* JADX INFO: renamed from: f */
    public void m88366f(String str, String str2, boolean z10) throws EOFException {
        if (this.f93143c == null) {
            C3531m.m15300a();
            return;
        }
        String strM88359i = m88359i(str2, z10);
        String strReplace = this.f93143c.replace("{" + str + "}", strM88359i);
        if (f93140m.matcher(strReplace).matches()) {
            C2968b0.m13077a("@Path parameters shouldn't perform path traversal ('.' or '..'): ", str2);
        } else {
            this.f93143c = strReplace;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m88367g(String str, String str2, boolean z10) {
        String str3 = this.f93143c;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.f93142b.newBuilder(str3);
            this.f93144d = builderNewBuilder;
            if (builderNewBuilder == null) {
                StringBuilder sb2 = new StringBuilder("Malformed URL. Base: ");
                sb2.append(this.f93142b);
                C18111b0.m88302a(sb2, ", Relative: ", this.f93143c);
                return;
            }
            this.f93143c = null;
        }
        HttpUrl.Builder builder = this.f93144d;
        if (z10) {
            builder.addEncodedQueryParameter(str, str2);
        } else {
            builder.addQueryParameter(str, str2);
        }
    }

    /* JADX INFO: renamed from: h */
    public <T> void m88368h(Class<T> cls, T t10) {
        this.f93145e.tag(cls, t10);
    }

    /* JADX INFO: renamed from: k */
    public Request.Builder m88369k() {
        HttpUrl httpUrlResolve;
        HttpUrl.Builder builder = this.f93144d;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = this.f93142b.resolve(this.f93143c);
            if (httpUrlResolve == null) {
                StringBuilder sb2 = new StringBuilder("Malformed URL. Base: ");
                sb2.append(this.f93142b);
                C18111b0.m88302a(sb2, ", Relative: ", this.f93143c);
                return null;
            }
        }
        RequestBody aVar = this.f93151k;
        if (aVar == null) {
            FormBody.Builder builder2 = this.f93150j;
            if (builder2 != null) {
                aVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.f93149i;
                if (builder3 != null) {
                    aVar = builder3.build();
                } else if (this.f93148h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f93147g;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new a(aVar, mediaType);
            } else {
                this.f93146f.add("Content-Type", mediaType.toString());
            }
        }
        return this.f93145e.url(httpUrlResolve).headers(this.f93146f.build()).method(this.f93141a, aVar);
    }

    /* JADX INFO: renamed from: l */
    public void m88370l(RequestBody requestBody) {
        this.f93151k = requestBody;
    }

    /* JADX INFO: renamed from: m */
    public void m88371m(Object obj) {
        this.f93143c = obj.toString();
    }
}
