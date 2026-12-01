package p578qe;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.AbstractC8627e;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.internal.C8698o;
import com.google.android.gms.common.internal.InterfaceC8696n;
import com.google.android.gms.common.internal.TelemetryData;
import p306ef.AbstractC13350i;
import p306ef.C13351j;
import p516oe.AbstractC16810n;
import p516oe.InterfaceC16806l;
import ye.C20661d;

/* JADX INFO: renamed from: qe.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C17659d extends AbstractC8627e<C8698o> implements InterfaceC8696n {

    /* JADX INFO: renamed from: k */
    public static final C8623a.g<C17660e> f90262k;

    /* JADX INFO: renamed from: l */
    public static final C8623a.a<C17660e, C8698o> f90263l;

    /* JADX INFO: renamed from: m */
    public static final C8623a<C8698o> f90264m;

    static {
        C8623a.g<C17660e> gVar = new C8623a.g<>();
        f90262k = gVar;
        C17658c c17658c = new C17658c();
        f90263l = c17658c;
        f90264m = new C8623a<>("ClientTelemetry.API", c17658c, gVar);
    }

    public C17659d(Context context, C8698o c8698o) {
        super(context, f90264m, c8698o, AbstractC8627e.a.f42220c);
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8696n
    /* JADX INFO: renamed from: a */
    public final AbstractC13350i<Void> mo45810a(final TelemetryData telemetryData) {
        AbstractC16810n.a aVarM84101a = AbstractC16810n.m84101a();
        aVarM84101a.m84110d(C20661d.f101530a);
        aVarM84101a.m84109c(false);
        aVarM84101a.m84108b(new InterfaceC16806l() { // from class: qe.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p516oe.InterfaceC16806l
            public final void accept(Object obj, Object obj2) throws RemoteException {
                TelemetryData telemetryData2 = telemetryData;
                C8623a.g<C17660e> gVar = C17659d.f90262k;
                ((C17656a) ((C17660e) obj).m45742y()).m86204n1(telemetryData2);
                ((C13351j) obj2).m71778c(null);
            }
        });
        return m45620d(aVarM84101a.m84107a());
    }
}
