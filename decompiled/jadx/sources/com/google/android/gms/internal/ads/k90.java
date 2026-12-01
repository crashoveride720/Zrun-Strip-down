package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import p515od.C16768u;
import p604rd.AbstractC18094c;
import p604rd.AbstractC18096e;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19349d2;
import p680vd.C19361f2;
import p680vd.InterfaceC19355e2;

/* JADX INFO: loaded from: classes4.dex */
public final class k90 extends AbstractC18096e {

    /* JADX INFO: renamed from: a */
    public final j90 f51240a;

    /* JADX INFO: renamed from: c */
    public final u70 f51242c;

    /* JADX INFO: renamed from: b */
    public final List f51241b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final C16768u f51243d = new C16768u();

    /* JADX INFO: renamed from: e */
    public final List f51244e = new ArrayList();

    public k90(j90 j90Var) {
        t70 r70Var;
        this.f51240a = j90Var;
        u70 u70Var = null;
        try {
            List listMo50253G0 = j90Var.mo50253G0();
            if (listMo50253G0 != null) {
                for (Object obj : listMo50253G0) {
                    if (obj instanceof IBinder) {
                        IBinder iBinder = (IBinder) obj;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        r70Var = iInterfaceQueryLocalInterface instanceof t70 ? (t70) iInterfaceQueryLocalInterface : new r70(iBinder);
                    } else {
                        r70Var = null;
                    }
                    if (r70Var != null) {
                        this.f51241b.add(new u70(r70Var));
                    }
                }
            }
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
        try {
            List listMo50265q = this.f51240a.mo50265q();
            if (listMo50265q != null) {
                for (Object obj2 : listMo50265q) {
                    InterfaceC19355e2 interfaceC19355e2M93479a6 = obj2 instanceof IBinder ? AbstractBinderC19349d2.m93479a6((IBinder) obj2) : null;
                    if (interfaceC19355e2M93479a6 != null) {
                        this.f51244e.add(new C19361f2(interfaceC19355e2M93479a6));
                    }
                }
            }
        } catch (RemoteException e11) {
            C0195o.m905d("", e11);
        }
        try {
            t70 t70VarMo50254H0 = this.f51240a.mo50254H0();
            if (t70VarMo50254H0 != null) {
                u70Var = new u70(t70VarMo50254H0);
            }
        } catch (RemoteException e12) {
            C0195o.m905d("", e12);
        }
        this.f51242c = u70Var;
        try {
            if (this.f51240a.mo50260N0() != null) {
                new n70(this.f51240a.mo50260N0());
            }
        } catch (RemoteException e13) {
            C0195o.m905d("", e13);
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: a */
    public final String mo51736a() {
        try {
            return this.f51240a.mo50263i();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: b */
    public final List mo51737b() {
        return this.f51241b;
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: c */
    public final String mo51738c() {
        try {
            return this.f51240a.mo50262e();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: d */
    public final AbstractC18094c mo51739d() {
        return this.f51242c;
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: e */
    public final String mo51740e() {
        try {
            return this.f51240a.mo50258L0();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: f */
    public final String mo51741f() {
        try {
            return this.f51240a.mo50255I0();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: g */
    public final Double mo51742g() {
        try {
            double dMo50256J0 = this.f51240a.mo50256J0();
            if (dMo50256J0 == -1.0d) {
                return null;
            }
            return Double.valueOf(dMo50256J0);
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: h */
    public final String mo51743h() {
        try {
            return this.f51240a.mo50257K0();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: i */
    public final String mo51744i() {
        try {
            return this.f51240a.mo50259M0();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: j */
    public final C16768u mo51745j() {
        try {
            j90 j90Var = this.f51240a;
            if (j90Var.mo50261O0() != null) {
                this.f51243d.m83936b(j90Var.mo50261O0());
            }
        } catch (RemoteException e10) {
            C0195o.m905d("Exception occurred while getting video controller", e10);
        }
        return this.f51243d;
    }

    @Override // p604rd.AbstractC18096e
    /* JADX INFO: renamed from: k */
    public final Object mo51746k() {
        try {
            InterfaceC19071a interfaceC19071aMo50267z = this.f51240a.mo50267z();
            if (interfaceC19071aMo50267z != null) {
                return BinderC19072b.m92463z0(interfaceC19071aMo50267z);
            }
            return null;
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }
}
