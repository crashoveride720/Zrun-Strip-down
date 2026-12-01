package p366ha;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p280da.C13048a;
import p435ka.C15271a;
import p765yn.C20771a0;
import p765yn.C20796n;

/* JADX INFO: renamed from: ha.a */
/* JADX INFO: loaded from: classes3.dex */
public class C14198a implements Interceptor {

    /* JADX INFO: renamed from: a */
    public boolean f78324a;

    /* JADX INFO: renamed from: b */
    public long f78325b;

    /* JADX INFO: renamed from: c */
    public long f78326c;

    /* JADX INFO: renamed from: ha.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<MultipartBody.Part, CharSequence> {

        /* JADX INFO: renamed from: f */
        public static final a f78327f = new a();

        public a() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MultipartBody.Part part) {
            part.getClass();
            return C13048a.m70235b(part) + '=' + C13048a.m70241h(part);
        }
    }

    public /* synthetic */ C14198a(boolean z10, long j10, long j11, int i10, C15509j c15509j) {
        this(z10, (i10 & 2) != 0 ? PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : j10, (i10 & 4) != 0 ? PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED : j11);
    }

    /* JADX INFO: renamed from: a */
    public String m74683a(Request request) {
        request.getClass();
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody == null) {
            return null;
        }
        MediaType mediaTypeContentType = requestBodyBody.contentType();
        if (requestBodyBody instanceof MultipartBody) {
            return C20771a0.m97542h0(((MultipartBody) requestBodyBody).parts(), "&", null, null, 0, null, a.f78327f, 30, null);
        }
        if (requestBodyBody instanceof FormBody) {
            return C13048a.m70236c(requestBodyBody, this.f78325b).m88724L();
        }
        if (C20796n.m97661C(new String[]{"plain", BodyData.TYPE_JSON, "xml", "html"}, mediaTypeContentType != null ? mediaTypeContentType.subtype() : null)) {
            return C13048a.m70236c(requestBodyBody, this.f78325b).m88724L();
        }
        return mediaTypeContentType + " does not support output logs";
    }

    /* JADX INFO: renamed from: b */
    public String m74684b(Response response) {
        response.getClass();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            return null;
        }
        MediaType mediaTypeContentType = responseBodyBody.contentType();
        if (C20796n.m97661C(new String[]{"plain", BodyData.TYPE_JSON, "xml", "html"}, mediaTypeContentType != null ? mediaTypeContentType.subtype() : null)) {
            return C13048a.m70237d(responseBodyBody, this.f78326c).m88724L();
        }
        return mediaTypeContentType + " does not support output logs";
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        chain.getClass();
        Request request = chain.request();
        if (!this.f78324a) {
            return chain.proceed(request);
        }
        String strM79029b = C15271a.m79029b();
        C15271a.m79031g(strM79029b, request.url().toString(), request.method(), request.headers().toMultimap(), m74683a(request));
        try {
            Response responseProceed = chain.proceed(request);
            C15271a.m79032h(strM79029b, System.currentTimeMillis(), responseProceed.code(), responseProceed.headers().toMultimap(), m74684b(responseProceed));
            return responseProceed;
        } catch (Exception e10) {
            C15271a.m79030f(strM79029b, System.currentTimeMillis(), -1, null, "Review LogCat for details, occurred exception: ".concat(e10.getClass().getSimpleName()));
            throw e10;
        }
    }

    public C14198a(boolean z10, long j10, long j11) {
        this.f78324a = z10;
        this.f78325b = j10;
        this.f78326c = j11;
    }
}
