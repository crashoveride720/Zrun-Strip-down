package bf;

import android.os.Process;
import android.util.Log;

/* JADX INFO: renamed from: bf.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C1592d {

    /* JADX INFO: renamed from: a */
    public final String f7263a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat("PhoneskyVerificationUtils");

    public C1592d(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final int m8285a(String str, Object... objArr) {
        if (!Log.isLoggable("PlayCore", 5)) {
            return 0;
        }
        return Log.w("PlayCore", this.f7263a + " : " + str);
    }
}
