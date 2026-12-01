package p515od;

import android.content.Context;
import com.google.android.gms.internal.ads.ig0;
import p680vd.C19466x;
import p680vd.InterfaceC19360f1;

/* JADX INFO: renamed from: od.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C16771x {

    /* JADX INFO: renamed from: a */
    public static volatile InterfaceC19360f1 f87068a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC19360f1 m83950a(Context context) {
        if (f87068a == null) {
            synchronized (C16771x.class) {
                try {
                    if (f87068a == null) {
                        f87068a = C19466x.m93623b().m93599d(context, new ig0());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f87068a;
    }
}
