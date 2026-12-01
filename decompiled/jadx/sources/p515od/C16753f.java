package p515od;

import ae.C0182b;
import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import com.google.android.gms.internal.ads.ig0;
import com.google.android.gms.internal.ads.q90;
import com.google.android.gms.internal.ads.r90;
import com.google.android.gms.internal.ads.rj0;
import com.google.android.gms.internal.ads.zzbmv;
import p332fe.C13666c;
import p604rd.C18095d;
import p604rd.InterfaceC18100i;
import p604rd.InterfaceC18101j;
import p604rd.InterfaceC18103l;
import p680vd.BinderC19411n4;
import p680vd.BinderC19482z3;
import p680vd.C19327a0;
import p680vd.C19356e3;
import p680vd.C19465w4;
import p680vd.C19466x;
import p680vd.InterfaceC19407n0;
import p680vd.InterfaceC19425q0;

/* JADX INFO: renamed from: od.f */
/* JADX INFO: loaded from: classes3.dex */
public class C16753f {

    /* JADX INFO: renamed from: a */
    public final C19465w4 f87002a;

    /* JADX INFO: renamed from: b */
    public final Context f87003b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19407n0 f87004c;

    /* JADX INFO: renamed from: od.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Context f87005a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC19425q0 f87006b;

        public a(Context context, String str) {
            Context context2 = (Context) C8690k.m45798j(context, "context cannot be null");
            InterfaceC19425q0 interfaceC19425q0M93598c = C19466x.m93623b().m93598c(context, str, new ig0());
            this.f87005a = context2;
            this.f87006b = interfaceC19425q0M93598c;
        }

        /* JADX INFO: renamed from: a */
        public C16753f m83877a() {
            try {
                return new C16753f(this.f87005a, this.f87006b.mo57009i(), C19465w4.f97903a);
            } catch (RemoteException e10) {
                C0195o.m905d("Failed to build AdLoader.", e10);
                return new C16753f(this.f87005a, new BinderC19482z3().m93634a6(), C19465w4.f97903a);
            }
        }

        /* JADX INFO: renamed from: b */
        public a m83878b(NativeAd.InterfaceC8608c interfaceC8608c) {
            try {
                this.f87006b.mo57001Q1(new rj0(interfaceC8608c));
                return this;
            } catch (RemoteException e10) {
                C0195o.m908g("Failed to add google native ad listener", e10);
                return this;
            }
        }

        /* JADX INFO: renamed from: c */
        public a m83879c(AbstractC16750d abstractC16750d) {
            try {
                this.f87006b.mo57000D5(new BinderC19411n4(abstractC16750d));
                return this;
            } catch (RemoteException e10) {
                C0195o.m908g("Failed to set AdListener.", e10);
                return this;
            }
        }

        /* JADX INFO: renamed from: d */
        public a m83880d(C13666c c13666c) {
            try {
                this.f87006b.mo57004Y4(new zzbmv(4, c13666c.m72957e(), -1, c13666c.m72956d(), c13666c.m72953a(), c13666c.m72955c() != null ? new zzfw(c13666c.m72955c()) : null, c13666c.m72958f(), c13666c.m72954b(), c13666c.m72959g(), c13666c.m72960h(), c13666c.m72961i() - 1));
                return this;
            } catch (RemoteException e10) {
                C0195o.m908g("Failed to specify native ad options", e10);
                return this;
            }
        }

        @Deprecated
        /* JADX INFO: renamed from: e */
        public final a m83881e(InterfaceC18103l interfaceC18103l) {
            try {
                this.f87006b.mo57001Q1(new r90(interfaceC18103l));
                return this;
            } catch (RemoteException e10) {
                C0195o.m908g("Failed to add google native ad listener", e10);
                return this;
            }
        }

        @Deprecated
        /* JADX INFO: renamed from: f */
        public final a m83882f(String str, InterfaceC18101j interfaceC18101j, InterfaceC18100i interfaceC18100i) {
            q90 q90Var = new q90(interfaceC18101j, interfaceC18100i);
            try {
                this.f87006b.mo57006d2(str, q90Var.m54632a(), q90Var.m54633b());
                return this;
            } catch (RemoteException e10) {
                C0195o.m908g("Failed to add custom template ad listener", e10);
                return this;
            }
        }

        @Deprecated
        /* JADX INFO: renamed from: g */
        public final a m83883g(C18095d c18095d) {
            try {
                this.f87006b.mo57004Y4(new zzbmv(c18095d));
                return this;
            } catch (RemoteException e10) {
                C0195o.m908g("Failed to specify native ad options", e10);
                return this;
            }
        }
    }

    public C16753f(Context context, InterfaceC19407n0 interfaceC19407n0, C19465w4 c19465w4) {
        this.f87003b = context;
        this.f87004c = interfaceC19407n0;
        this.f87002a = c19465w4;
    }

    /* JADX INFO: renamed from: a */
    public void m83874a(C16754g c16754g) {
        m83876c(c16754g.f87007a);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m83875b(C19356e3 c19356e3) {
        try {
            this.f87004c.mo57481l4(this.f87002a.m93621a(this.f87003b, c19356e3));
        } catch (RemoteException e10) {
            C0195o.m905d("Failed to load ad.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m83876c(final C19356e3 c19356e3) {
        Context context = this.f87003b;
        b40.m46816a(context);
        if (((Boolean) c60.f45144c.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: od.w
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f87066a.m83875b(c19356e3);
                    }
                });
                return;
            }
        }
        try {
            this.f87004c.mo57481l4(this.f87002a.m93621a(context, c19356e3));
        } catch (RemoteException e10) {
            C0195o.m905d("Failed to load ad.", e10);
        }
    }
}
