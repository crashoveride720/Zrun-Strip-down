package p515od;

import ae.C0195o;
import android.os.RemoteException;
import p680vd.BinderC19399l4;
import p680vd.InterfaceC19475y2;

/* JADX INFO: renamed from: od.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C16768u {

    /* JADX INFO: renamed from: a */
    public final Object f87057a = new Object();

    /* JADX INFO: renamed from: b */
    public InterfaceC19475y2 f87058b;

    /* JADX INFO: renamed from: c */
    public a f87059c;

    /* JADX INFO: renamed from: od.u$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public void mo58824a() {
        }

        /* JADX INFO: renamed from: b */
        public void m83938b(boolean z10) {
        }

        /* JADX INFO: renamed from: c */
        public void mo58825c() {
        }

        /* JADX INFO: renamed from: d */
        public void m83939d() {
        }

        /* JADX INFO: renamed from: e */
        public void mo58826e() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83935a(a aVar) {
        BinderC19399l4 binderC19399l4;
        synchronized (this.f87057a) {
            this.f87059c = aVar;
            InterfaceC19475y2 interfaceC19475y2 = this.f87058b;
            if (interfaceC19475y2 == null) {
                return;
            }
            if (aVar == null) {
                binderC19399l4 = null;
            } else {
                try {
                    binderC19399l4 = new BinderC19399l4(aVar);
                } catch (RemoteException e10) {
                    C0195o.m905d("Unable to call setVideoLifecycleCallbacks on video controller.", e10);
                }
            }
            interfaceC19475y2.mo46983W2(binderC19399l4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83936b(InterfaceC19475y2 interfaceC19475y2) {
        synchronized (this.f87057a) {
            try {
                this.f87058b = interfaceC19475y2;
                a aVar = this.f87059c;
                if (aVar != null) {
                    m83935a(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19475y2 m83937c() {
        InterfaceC19475y2 interfaceC19475y2;
        synchronized (this.f87057a) {
            interfaceC19475y2 = this.f87058b;
        }
        return interfaceC19475y2;
    }
}
