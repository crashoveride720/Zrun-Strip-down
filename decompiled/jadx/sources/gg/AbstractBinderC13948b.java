package gg;

import android.os.IBinder;
import android.os.IInterface;
import bf.BinderC1590b;

/* JADX INFO: renamed from: gg.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC13948b extends BinderC1590b implements InterfaceC13949c {
    /* JADX INFO: renamed from: X */
    public static InterfaceC13949c m73781X(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHpoaService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC13949c ? (InterfaceC13949c) iInterfaceQueryLocalInterface : new C13947a(iBinder);
    }
}
