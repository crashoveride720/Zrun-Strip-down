package iq;

import java.io.IOException;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p316eq.C13446b;
import p316eq.C13449e;
import p792zp.C21381b;

/* JADX INFO: renamed from: iq.a */
/* JADX INFO: loaded from: classes6.dex */
public class C14697a<T> implements InterfaceC14698b<C13449e<T>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14698b<T> f80232a;

    public C14697a(InterfaceC14698b<T> interfaceC14698b) {
        this.f80232a = interfaceC14698b;
    }

    @Override // iq.InterfaceC14698b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13449e<T> mo76348a(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new C13446b(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        if (!responseBuild.isSuccessful()) {
            try {
                return C13449e.m71987a(C21381b.m99592a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        int iCode = responseBuild.code();
        if (iCode != 204 && iCode != 205) {
            return C13449e.m71988b(this.f80232a.mo76348a(response), responseBuild);
        }
        responseBodyBody.close();
        return C13449e.m71988b(null, responseBuild);
    }
}
