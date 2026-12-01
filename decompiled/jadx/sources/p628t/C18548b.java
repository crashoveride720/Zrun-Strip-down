package p628t;

import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import p022b0.InterfaceC1420t0;
import p564q.C17527a;

/* JADX INFO: renamed from: t.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18548b {

    /* JADX INFO: renamed from: a */
    public static final C18548b f94344a = new C18548b();

    /* JADX INFO: renamed from: a */
    public static final void m89924a(C17527a.a aVar, InterfaceC1420t0.c cVar) {
        aVar.getClass();
        cVar.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            aVar.m85558g(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, cVar);
        }
    }
}
