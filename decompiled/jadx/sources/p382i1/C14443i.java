package p382i1;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: renamed from: i1.i */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C14443i {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static IBinder m75416a(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static void m75417b(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
