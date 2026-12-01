package p782ze;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: ze.p */
/* JADX INFO: loaded from: classes4.dex */
public class HandlerC21239p extends Handler {

    /* JADX INFO: renamed from: a */
    public final Looper f102971a;

    public HandlerC21239p(Looper looper) {
        super(looper);
        this.f102971a = Looper.getMainLooper();
    }

    public HandlerC21239p(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f102971a = Looper.getMainLooper();
    }
}
