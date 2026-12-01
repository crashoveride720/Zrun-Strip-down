package p372hg;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.hsdp.service.C10550d;
import com.google.android.play.core.hsdp.service.InterfaceC10560n;

/* JADX INFO: renamed from: hg.s0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C14353s0 {

    /* JADX INFO: renamed from: a */
    public static InterfaceC10560n f79023a;

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC10560n m75119a(Intent intent, Context context) {
        try {
            if (f79023a == null) {
                C10550d c10550d = new C10550d(intent, context.getApplicationContext());
                c10550d.m61616k();
                f79023a = c10550d;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f79023a;
    }
}
