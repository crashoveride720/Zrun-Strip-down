package p501o;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import p037c.InterfaceC2066b;
import p614rp.C18248r0;

/* JADX INFO: renamed from: o.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceConnectionC16620e implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public Context f86421a;

    /* JADX INFO: renamed from: o.e$a */
    public class a extends C16618c {
        public a(InterfaceC2066b interfaceC2066b, ComponentName componentName, Context context) {
            super(interfaceC2066b, componentName, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo46827a(ComponentName componentName, C16618c c16618c);

    /* JADX INFO: renamed from: b */
    public void m83294b(Context context) {
        this.f86421a = context;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f86421a != null) {
            mo46827a(componentName, new a(InterfaceC2066b.a.m8828P(iBinder), componentName, this.f86421a));
        } else {
            C18248r0.m88772a("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
    }
}
