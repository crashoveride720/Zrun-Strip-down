package p730xe;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.appset.zza;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.common.api.AbstractC8627e;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.C8624b;
import com.google.android.gms.common.api.Status;
import ne.C16465c;
import ne.C16468f;
import ne.InterfaceC16464b;
import p306ef.AbstractC13350i;
import p306ef.C13351j;
import p306ef.C13353l;
import p516oe.AbstractC16810n;
import p516oe.InterfaceC16806l;

/* JADX INFO: renamed from: xe.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C20151p extends AbstractC8627e<C8623a.d.c> implements InterfaceC16464b {

    /* JADX INFO: renamed from: m */
    public static final C8623a.g<C20139d> f99765m;

    /* JADX INFO: renamed from: n */
    public static final C8623a.a<C20139d, C8623a.d.c> f99766n;

    /* JADX INFO: renamed from: o */
    public static final C8623a<C8623a.d.c> f99767o;

    /* JADX INFO: renamed from: k */
    public final Context f99768k;

    /* JADX INFO: renamed from: l */
    public final C8648d f99769l;

    static {
        C8623a.g<C20139d> gVar = new C8623a.g<>();
        f99765m = gVar;
        C20149n c20149n = new C20149n();
        f99766n = c20149n;
        f99767o = new C8623a<>("AppSet.API", c20149n, gVar);
    }

    public C20151p(Context context, C8648d c8648d) {
        super(context, f99767o, C8623a.d.f42207k1, AbstractC8627e.a.f42220c);
        this.f99768k = context;
        this.f99769l = c8648d;
    }

    @Override // ne.InterfaceC16464b
    /* JADX INFO: renamed from: b */
    public final AbstractC13350i<C16465c> mo82765b() {
        return this.f99769l.mo45649h(this.f99768k, 212800000) == 0 ? m45621e(AbstractC16810n.m84101a().m84110d(C16468f.f85943a).m84108b(new InterfaceC16806l() { // from class: xe.m
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p516oe.InterfaceC16806l
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((C20142g) ((C20139d) obj).m45742y()).m95344z0(new zza(null, null), new BinderC20150o(this.f99763a, (C13351j) obj2));
            }
        }).m84109c(false).m84111e(27601).m84107a()) : C13353l.m71782b(new C8624b(new Status(17)));
    }
}
