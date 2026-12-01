package p775z6;

import no.InterfaceC16556a;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import p008a7.C0142a;
import p722x6.C20083m;
import p722x6.InterfaceC20079i;

/* JADX INFO: renamed from: z6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C21084b {
    /* JADX INFO: renamed from: a */
    public static InterfaceC20079i m98498a() {
        return m98499b(new OkHttpClient());
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20079i m98499b(Call.Factory factory) {
        return C0142a.m714b(C0142a.m715c(factory));
    }

    /* JADX INFO: renamed from: c */
    public static final C20083m.a m98500c() {
        return new C20083m.a(new InterfaceC16556a() { // from class: z6.a
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C21084b.m98498a();
            }
        }, null, null, 6, null);
    }
}
