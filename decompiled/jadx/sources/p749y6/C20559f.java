package p749y6;

import android.content.Context;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import kotlin.jvm.internal.C15526s;
import p402j1.C14715a;

/* JADX INFO: renamed from: y6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C20559f {
    /* JADX INFO: renamed from: a */
    public static final void m96976a() {
        if (C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
            throw new NetworkOnMainThreadException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m96977b(Context context, String str) {
        return C14715a.m76420a(context, str) == 0;
    }
}
