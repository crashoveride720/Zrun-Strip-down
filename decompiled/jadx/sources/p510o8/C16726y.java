package p510o8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: o8.y */
/* JADX INFO: loaded from: classes3.dex */
public class C16726y {

    /* JADX INFO: renamed from: a */
    public boolean f86902a;

    /* JADX INFO: renamed from: b */
    public final Handler f86903b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: o8.y$a */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC16723v) message.obj).mo83702a();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m83734a(InterfaceC16723v<?> interfaceC16723v, boolean z10) {
        try {
            if (this.f86902a || z10) {
                this.f86903b.obtainMessage(1, interfaceC16723v).sendToTarget();
            } else {
                this.f86902a = true;
                interfaceC16723v.mo83702a();
                this.f86902a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
