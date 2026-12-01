package com.baidu.mshield.p088b.p092d;

import android.content.Context;
import android.os.Handler;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mshield.b.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4135a {

    /* JADX INFO: renamed from: a */
    public C4136b f20664a;

    /* JADX INFO: renamed from: b */
    public Context f20665b;

    public C4135a(Context context, Handler handler) {
        try {
            this.f20665b = context;
            this.f20664a = new C4136b(context, handler);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m17970a(String str, byte[] bArr) throws Throwable {
        if (str != null) {
            return !C4139a.m17997d(this.f20665b) ? "" : this.f20664a.m17975a(str, bArr);
        }
        C16412h0.m82600a("postToServerForm request null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m17969a() {
        return this.f20664a.m17972a();
    }
}
