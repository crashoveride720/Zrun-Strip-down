package p781zd;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.ads.tm3;
import p657ud.C19070s;

/* JADX INFO: renamed from: zd.n1 */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC21187n1 extends tm3 {
    public HandlerC21187n1(Looper looper) {
        super(looper);
    }

    @Override // com.google.android.gms.internal.ads.tm3
    /* JADX INFO: renamed from: a */
    public final void mo56182a(Message message) {
        try {
            super.mo56182a(message);
        } catch (Throwable th2) {
            C19070s.m92441g();
            C21148d2.m98838p(C19070s.m92446l().m57520u(), th2);
            throw th2;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e10) {
            C19070s.m92446l().m57511l(e10, "AdMobHandler.handleMessage");
        }
    }
}
