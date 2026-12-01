package p280da;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import no.InterfaceC16556a;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p391ia.AbstractC14578c;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.InterfaceC18235l;
import p687vo.C19626o;
import p687vo.InterfaceC19621k;
import p739xn.C20221e0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: da.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13048a {
    /* JADX INFO: renamed from: a */
    public static final String m70234a(MultipartBody.Part part) {
        String str;
        InterfaceC19621k interfaceC19621kM93970d;
        List<String> listMo93945b;
        part.getClass();
        Headers headers = part.headers();
        if (headers == null || (str = headers.get("Content-Disposition")) == null || (interfaceC19621kM93970d = C19626o.m93970d(new C19626o(";\\sfilename=\"(.+?)\""), str, 0, 2, null)) == null || (listMo93945b = interfaceC19621kM93970d.mo93945b()) == null) {
            return null;
        }
        return (String) C20771a0.m97535a0(listMo93945b, 1);
    }

    /* JADX INFO: renamed from: b */
    public static final String m70235b(MultipartBody.Part part) {
        String str;
        InterfaceC19621k interfaceC19621kM93970d;
        List<String> listMo93945b;
        part.getClass();
        Headers headers = part.headers();
        if (headers == null || (str = headers.get("Content-Disposition")) == null || (interfaceC19621kM93970d = C19626o.m93970d(new C19626o(";\\sname=\"(.+?)\""), str, 0, 2, null)) == null || (listMo93945b = interfaceC19621kM93970d.mo93945b()) == null) {
            return null;
        }
        return (String) C20771a0.m97535a0(listMo93945b, 1);
    }

    /* JADX INFO: renamed from: c */
    public static final C18241o m70236c(RequestBody requestBody, long j10) throws IOException {
        requestBody.getClass();
        C18231j c18231j = new C18231j();
        requestBody.writeTo(c18231j);
        return c18231j.mo88603B0(j10 < 0 ? c18231j.size() : Math.min(c18231j.size(), j10));
    }

    /* JADX INFO: renamed from: d */
    public static final C18241o m70237d(ResponseBody responseBody, long j10) throws IOException {
        responseBody.getClass();
        InterfaceC18235l interfaceC18235lPeek = responseBody.source().peek();
        interfaceC18235lPeek.mo88625X(j10);
        return interfaceC18235lPeek.mo88603B0(j10 < 0 ? interfaceC18235lPeek.mo88656q().size() : Math.min(j10, interfaceC18235lPeek.mo88656q().size()));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C18241o m70238e(RequestBody requestBody, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return m70236c(requestBody, j10);
    }

    /* JADX INFO: renamed from: f */
    public static final C13049b m70239f(RequestBody requestBody, ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue) {
        requestBody.getClass();
        return new C13049b(requestBody, concurrentLinkedQueue);
    }

    /* JADX INFO: renamed from: g */
    public static final C13050c m70240g(ResponseBody responseBody, ConcurrentLinkedQueue<AbstractC14578c> concurrentLinkedQueue, InterfaceC16556a<C20221e0> interfaceC16556a) {
        responseBody.getClass();
        return new C13050c(responseBody, concurrentLinkedQueue, interfaceC16556a);
    }

    /* JADX INFO: renamed from: h */
    public static final String m70241h(MultipartBody.Part part) {
        part.getClass();
        String strM70234a = m70234a(part);
        return strM70234a == null ? m70238e(part.body(), 0L, 1, null).m88724L() : strM70234a;
    }
}
