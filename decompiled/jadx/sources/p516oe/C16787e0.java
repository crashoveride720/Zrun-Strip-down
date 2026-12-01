package p516oe;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.google.android.gms.common.internal.InterfaceC8681g;
import java.util.Set;

/* JADX INFO: renamed from: oe.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16787e0 implements AbstractC8669c.c, InterfaceC16815p0 {

    /* JADX INFO: renamed from: a */
    public final C8623a.f f87126a;

    /* JADX INFO: renamed from: b */
    public final C16777b<?> f87127b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8681g f87128c = null;

    /* JADX INFO: renamed from: d */
    public Set<Scope> f87129d = null;

    /* JADX INFO: renamed from: e */
    public boolean f87130e = false;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16786e f87131f;

    public C16787e0(C16786e c16786e, C8623a.f fVar, C16777b<?> c16777b) {
        this.f87131f = c16786e;
        this.f87126a = fVar;
        this.f87127b = c16777b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.c
    /* JADX INFO: renamed from: a */
    public final void mo45747a(ConnectionResult connectionResult) {
        this.f87131f.f87124p.post(new RunnableC16784d0(this, connectionResult));
    }

    @Override // p516oe.InterfaceC16815p0
    /* JADX INFO: renamed from: b */
    public final void mo84064b(InterfaceC8681g interfaceC8681g, Set<Scope> set) {
        if (interfaceC8681g == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            mo84065c(new ConnectionResult(4));
        } else {
            this.f87128c = interfaceC8681g;
            this.f87129d = set;
            m84066h();
        }
    }

    @Override // p516oe.InterfaceC16815p0
    /* JADX INFO: renamed from: c */
    public final void mo84065c(ConnectionResult connectionResult) {
        C16775a0 c16775a0 = (C16775a0) this.f87131f.f87120l.get(this.f87127b);
        if (c16775a0 != null) {
            c16775a0.m83974F(connectionResult);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m84066h() {
        InterfaceC8681g interfaceC8681g;
        if (!this.f87130e || (interfaceC8681g = this.f87128c) == null) {
            return;
        }
        this.f87126a.m45611f(interfaceC8681g, this.f87129d);
    }
}
