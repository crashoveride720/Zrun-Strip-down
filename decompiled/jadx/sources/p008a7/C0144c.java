package p008a7;

import java.io.IOException;
import no.InterfaceC16567l;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: a7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0144c implements Callback, InterfaceC16567l<Throwable, C20221e0> {

    /* JADX INFO: renamed from: a */
    public final Call f585a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20867l<Response> f586b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0144c(Call call, InterfaceC20867l<? super Response> interfaceC20867l) {
        this.f585a = call;
        this.f586b = interfaceC20867l;
    }

    /* JADX INFO: renamed from: b */
    public void m723b(Throwable th2) {
        try {
            this.f585a.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
        m723b(th2);
        return C20221e0.f100007a;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        if (call.isCanceled()) {
            return;
        }
        InterfaceC20867l<Response> interfaceC20867l = this.f586b;
        C20233o.a aVar = C20233o.f100018b;
        interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(iOException)));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        this.f586b.resumeWith(C20233o.m95611b(response));
    }
}
