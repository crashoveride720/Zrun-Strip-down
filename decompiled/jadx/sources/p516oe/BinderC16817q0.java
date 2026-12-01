package p516oe;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8628f;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C8672d;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.BinderC10259c;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;
import p284df.C13071a;
import p284df.C13075e;
import p284df.InterfaceC13076f;

/* JADX INFO: renamed from: oe.q0 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC16817q0 extends BinderC10259c implements AbstractC8628f.a, AbstractC8628f.b {

    /* JADX INFO: renamed from: h */
    public static final C8623a.a<? extends InterfaceC13076f, C13071a> f87177h = C13075e.f73728c;

    /* JADX INFO: renamed from: a */
    public final Context f87178a;

    /* JADX INFO: renamed from: b */
    public final Handler f87179b;

    /* JADX INFO: renamed from: c */
    public final C8623a.a<? extends InterfaceC13076f, C13071a> f87180c;

    /* JADX INFO: renamed from: d */
    public final Set<Scope> f87181d;

    /* JADX INFO: renamed from: e */
    public final C8672d f87182e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13076f f87183f;

    /* JADX INFO: renamed from: g */
    public InterfaceC16815p0 f87184g;

    public BinderC16817q0(Context context, Handler handler, C8672d c8672d) {
        C8623a.a<? extends InterfaceC13076f, C13071a> aVar = f87177h;
        this.f87178a = context;
        this.f87179b = handler;
        this.f87182e = (C8672d) C8690k.m45798j(c8672d, "ClientSettings must not be null");
        this.f87181d = c8672d.m45754e();
        this.f87180c = aVar;
    }

    /* JADX INFO: renamed from: b2 */
    public static /* bridge */ /* synthetic */ void m84120b2(BinderC16817q0 binderC16817q0, zak zakVar) {
        ConnectionResult connectionResultZaa = zakVar.zaa();
        if (connectionResultZaa.isSuccess()) {
            zav zavVar = (zav) C8690k.m45797i(zakVar.zab());
            ConnectionResult connectionResultZaa2 = zavVar.zaa();
            if (!connectionResultZaa2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZaa2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                binderC16817q0.f87184g.mo84065c(connectionResultZaa2);
                binderC16817q0.f87183f.disconnect();
                return;
            }
            binderC16817q0.f87184g.mo84064b(zavVar.zab(), binderC16817q0.f87181d);
        } else {
            binderC16817q0.f87184g.mo84065c(connectionResultZaa);
        }
        binderC16817q0.f87183f.disconnect();
    }

    @Override // p516oe.InterfaceC16783d
    /* JADX INFO: renamed from: P */
    public final void mo83981P(Bundle bundle) {
        this.f87183f.mo59505h(this);
    }

    @Override // p516oe.InterfaceC16783d
    /* JADX INFO: renamed from: X */
    public final void mo83982X(int i10) {
        this.f87183f.disconnect();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.a$f, df.f] */
    /* JADX INFO: renamed from: o2 */
    public final void m84121o2(InterfaceC16815p0 interfaceC16815p0) {
        InterfaceC13076f interfaceC13076f = this.f87183f;
        if (interfaceC13076f != null) {
            interfaceC13076f.disconnect();
        }
        this.f87182e.m45758i(Integer.valueOf(System.identityHashCode(this)));
        C8623a.a<? extends InterfaceC13076f, C13071a> aVar = this.f87180c;
        Context context = this.f87178a;
        Looper looper = this.f87179b.getLooper();
        C8672d c8672d = this.f87182e;
        this.f87183f = aVar.mo45603a(context, looper, c8672d, c8672d.m45755f(), this, this);
        this.f87184g = interfaceC16815p0;
        Set<Scope> set = this.f87181d;
        if (set == null || set.isEmpty()) {
            this.f87179b.post(new RunnableC16811n0(this));
        } else {
            this.f87183f.zab();
        }
    }

    @Override // com.google.android.gms.signin.internal.InterfaceC10261e
    /* JADX INFO: renamed from: r1 */
    public final void mo59507r1(zak zakVar) {
        this.f87179b.post(new RunnableC16813o0(this, zakVar));
    }

    /* JADX INFO: renamed from: v3 */
    public final void m84122v3() {
        InterfaceC13076f interfaceC13076f = this.f87183f;
        if (interfaceC13076f != null) {
            interfaceC13076f.disconnect();
        }
    }

    @Override // p516oe.InterfaceC16804k
    /* JADX INFO: renamed from: z0 */
    public final void mo84002z0(ConnectionResult connectionResult) {
        this.f87184g.mo84065c(connectionResult);
    }
}
