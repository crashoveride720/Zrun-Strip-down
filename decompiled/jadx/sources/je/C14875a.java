package je;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import p515od.C16771x;
import p515od.EnumC16748c;
import p680vd.InterfaceC19360f1;

/* JADX INFO: renamed from: je.a */
/* JADX INFO: loaded from: classes3.dex */
public class C14875a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19360f1 f81005a;

    /* JADX INFO: renamed from: b */
    public final EnumC16748c f81006b;

    /* JADX INFO: renamed from: c */
    public final Context f81007c;

    public C14875a(Context context, EnumC16748c enumC16748c) {
        this.f81005a = C16771x.m83950a(context);
        this.f81007c = context.getApplicationContext();
        this.f81006b = enumC16748c;
    }

    /* JADX INFO: renamed from: a */
    public final void m77175a() {
        try {
            this.f81005a.mo53415c0(this.f81006b.m83872b());
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }
}
