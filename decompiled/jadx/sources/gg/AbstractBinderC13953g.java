package gg;

import android.os.IBinder;
import android.os.IInterface;
import bf.BinderC1590b;

/* JADX INFO: renamed from: gg.g */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC13953g extends BinderC1590b implements InterfaceC13954h {
    /* JADX INFO: renamed from: X */
    public static InterfaceC13954h m73786X(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHsdpService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC13954h ? (InterfaceC13954h) iInterfaceQueryLocalInterface : new C13952f(iBinder);
    }
}
