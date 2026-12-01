package p730xe;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC8675e;
import com.google.android.gms.common.internal.C8672d;
import ne.C16468f;
import p516oe.InterfaceC16783d;
import p516oe.InterfaceC16804k;

/* JADX INFO: renamed from: xe.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C20139d extends AbstractC8675e<C20142g> {
    public C20139d(Context context, Looper looper, C8672d c8672d, InterfaceC16783d interfaceC16783d, InterfaceC16804k interfaceC16804k) {
        super(context, looper, 300, c8672d, interfaceC16783d, interfaceC16804k);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: A */
    public final String mo45691A() {
        return "com.google.android.gms.appset.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: D */
    public final boolean mo45694D() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: N */
    public final boolean mo45704N() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: i */
    public final int mo45726i() {
        return 212800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ IInterface mo45731n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return iInterfaceQueryLocalInterface instanceof C20142g ? (C20142g) iInterfaceQueryLocalInterface : new C20142g(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: q */
    public final Feature[] mo45734q() {
        return C16468f.f85944b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: z */
    public final String mo45743z() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }
}
