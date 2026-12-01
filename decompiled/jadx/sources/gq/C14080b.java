package gq;

import aq.C1333c;
import aq.EnumC1331a;
import aq.InterfaceC1334d;
import java.io.IOException;
import no.InterfaceC16556a;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import p339fq.C13796a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p767yp.C20930c;
import p792zp.C21381b;

/* JADX INFO: renamed from: gq.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C14080b implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final C1333c f77687a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f77688b;

    public C14080b(C1333c c1333c) {
        c1333c.getClass();
        this.f77687a = c1333c;
        this.f77688b = C20228j.m95603a(new InterfaceC16556a() { // from class: gq.a
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C14080b.m74063a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1334d m74063a() {
        return C20930c.m98092a();
    }

    /* JADX INFO: renamed from: b */
    public final Response m74064b(Request request) throws IOException {
        EnumC1331a enumC1331a = EnumC1331a.ONLY_CACHE;
        if (!m74065c(enumC1331a, EnumC1331a.READ_CACHE_FAILED_REQUEST_NETWORK)) {
            return null;
        }
        Response responseM74067e = m74067e(request, this.f77687a.m7160c());
        if (responseM74067e != null) {
            return responseM74067e;
        }
        if (m74065c(enumC1331a)) {
            throw new C13796a("Cache read failed");
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m74065c(EnumC1331a... enumC1331aArr) {
        EnumC1331a enumC1331aM7159b = this.f77687a.m7159b();
        for (EnumC1331a enumC1331a : enumC1331aArr) {
            if (enumC1331a == enumC1331aM7159b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC1334d m74066d() {
        Object value = this.f77688b.getValue();
        value.getClass();
        return (InterfaceC1334d) value;
    }

    /* JADX INFO: renamed from: e */
    public final Response m74067e(Request request, long j10) throws IOException {
        Response responseM7164b = m74066d().m7164b(request, this.f77687a.m7158a());
        if (responseM7164b == null) {
            return null;
        }
        long jM99598g = C21381b.m99598g(responseM7164b);
        if (j10 == Long.MAX_VALUE || System.currentTimeMillis() - jM99598g <= j10) {
            return responseM7164b;
        }
        return null;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Request request = chain.request();
        Response responseM74064b = m74064b(request);
        if (responseM74064b != null) {
            return responseM74064b;
        }
        try {
            Response responseProceed = chain.proceed(request);
            if (m74065c(EnumC1331a.ONLY_NETWORK)) {
                return responseProceed;
            }
            Response responseM7163a = m74066d().m7163a(responseProceed, this.f77687a.m7158a());
            responseM7163a.getClass();
            return responseM7163a;
        } catch (Throwable th2) {
            Response responseM74067e = m74065c(EnumC1331a.REQUEST_NETWORK_FAILED_READ_CACHE) ? m74067e(request, this.f77687a.m7160c()) : null;
            if (responseM74067e != null) {
                return responseM74067e;
            }
            throw th2;
        }
    }
}
