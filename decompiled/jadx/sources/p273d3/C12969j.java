package p273d3;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import java.io.IOException;
import p416jg.InterfaceC14897t;
import p567q2.C17549a0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: d3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12969j implements InterfaceC12983q.b {

    /* JADX INFO: renamed from: b */
    public final Context f73417b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14897t<HandlerThread> f73418c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14897t<HandlerThread> f73419d;

    /* JADX INFO: renamed from: e */
    public int f73420e;

    /* JADX INFO: renamed from: f */
    public boolean f73421f;

    @Deprecated
    public C12969j() {
        this.f73420e = 0;
        this.f73421f = false;
        this.f73417b = null;
        this.f73418c = null;
        this.f73419d = null;
    }

    @Override // p273d3.InterfaceC12983q.b
    /* JADX INFO: renamed from: b */
    public InterfaceC12983q mo69978b(InterfaceC12983q.a aVar) throws IOException {
        InterfaceC14897t<HandlerThread> interfaceC14897t;
        int i10 = this.f73420e;
        if (i10 != 1 && (i10 != 0 || !m70028c())) {
            return new C12984q0.b().mo69978b(aVar);
        }
        int iM85621j = C17549a0.m85621j(aVar.f73441c.f4704o);
        C18642w.m90342g("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + C18643w0.m90437n0(iM85621j));
        InterfaceC14897t<HandlerThread> interfaceC14897t2 = this.f73418c;
        C12955c.b bVar = (interfaceC14897t2 == null || (interfaceC14897t = this.f73419d) == null) ? new C12955c.b(iM85621j) : new C12955c.b(interfaceC14897t2, interfaceC14897t);
        bVar.m69980f(this.f73421f);
        return bVar.mo69978b(aVar);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m70028c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f73417b;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    public C12969j(Context context) {
        this(context, null, null);
    }

    public C12969j(Context context, InterfaceC14897t<HandlerThread> interfaceC14897t, InterfaceC14897t<HandlerThread> interfaceC14897t2) {
        this.f73417b = context;
        this.f73420e = 0;
        this.f73421f = false;
        this.f73418c = interfaceC14897t;
        this.f73419d = interfaceC14897t2;
    }
}
