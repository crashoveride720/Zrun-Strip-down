package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8669c<T extends IInterface> {

    /* JADX INFO: renamed from: A */
    public boolean f42269A;

    /* JADX INFO: renamed from: B */
    public volatile zzj f42270B;

    /* JADX INFO: renamed from: C */
    public AtomicInteger f42271C;

    /* JADX INFO: renamed from: a */
    public int f42272a;

    /* JADX INFO: renamed from: b */
    public long f42273b;

    /* JADX INFO: renamed from: c */
    public long f42274c;

    /* JADX INFO: renamed from: d */
    public int f42275d;

    /* JADX INFO: renamed from: e */
    public long f42276e;

    /* JADX INFO: renamed from: f */
    public volatile String f42277f;

    /* JADX INFO: renamed from: g */
    public C8668b1 f42278g;

    /* JADX INFO: renamed from: h */
    public final Context f42279h;

    /* JADX INFO: renamed from: i */
    public final Looper f42280i;

    /* JADX INFO: renamed from: j */
    public final AbstractC8678f f42281j;

    /* JADX INFO: renamed from: k */
    public final C8648d f42282k;

    /* JADX INFO: renamed from: l */
    public final Handler f42283l;

    /* JADX INFO: renamed from: m */
    public final Object f42284m;

    /* JADX INFO: renamed from: n */
    public final Object f42285n;

    /* JADX INFO: renamed from: o */
    public InterfaceC8686i f42286o;

    /* JADX INFO: renamed from: p */
    public c f42287p;

    /* JADX INFO: renamed from: q */
    public IInterface f42288q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f42289r;

    /* JADX INFO: renamed from: s */
    public ServiceConnectionC8701p0 f42290s;

    /* JADX INFO: renamed from: t */
    public int f42291t;

    /* JADX INFO: renamed from: u */
    public final a f42292u;

    /* JADX INFO: renamed from: v */
    public final b f42293v;

    /* JADX INFO: renamed from: w */
    public final int f42294w;

    /* JADX INFO: renamed from: x */
    public final String f42295x;

    /* JADX INFO: renamed from: y */
    public volatile String f42296y;

    /* JADX INFO: renamed from: z */
    public ConnectionResult f42297z;

    /* JADX INFO: renamed from: E */
    public static final Feature[] f42268E = new Feature[0];

    /* JADX INFO: renamed from: D */
    public static final String[] f42267D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$a */
    public interface a {
        /* JADX INFO: renamed from: P */
        void mo45744P(Bundle bundle);

        /* JADX INFO: renamed from: X */
        void mo45745X(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$b */
    public interface b {
        /* JADX INFO: renamed from: z0 */
        void mo45746z0(ConnectionResult connectionResult);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo45747a(ConnectionResult connectionResult);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$d */
    public class d implements c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC8669c f42298a;

        public d(AbstractC8669c abstractC8669c) {
            Objects.requireNonNull(abstractC8669c);
            this.f42298a = abstractC8669c;
        }

        @Override // com.google.android.gms.common.internal.AbstractC8669c.c
        /* JADX INFO: renamed from: a */
        public final void mo45747a(ConnectionResult connectionResult) {
            boolean zIsSuccess = connectionResult.isSuccess();
            AbstractC8669c abstractC8669c = this.f42298a;
            if (zIsSuccess) {
                abstractC8669c.m45724f(null, abstractC8669c.mo45741x());
            } else if (abstractC8669c.m45716Z() != null) {
                abstractC8669c.m45716Z().mo45746z0(connectionResult);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo45748a();
    }

    public AbstractC8669c(Context context, Looper looper, AbstractC8678f abstractC8678f, C8648d c8648d, int i10, a aVar, b bVar, String str) {
        this.f42277f = null;
        this.f42284m = new Object();
        this.f42285n = new Object();
        this.f42289r = new ArrayList();
        this.f42291t = 1;
        this.f42297z = null;
        this.f42269A = false;
        this.f42270B = null;
        this.f42271C = new AtomicInteger(0);
        C8690k.m45798j(context, "Context must not be null");
        this.f42279h = context;
        C8690k.m45798j(looper, "Looper must not be null");
        this.f42280i = looper;
        C8690k.m45798j(abstractC8678f, "Supervisor must not be null");
        this.f42281j = abstractC8678f;
        C8690k.m45798j(c8648d, "API availability must not be null");
        this.f42282k = c8648d;
        this.f42283l = new HandlerC8695m0(this, looper);
        this.f42294w = i10;
        this.f42292u = aVar;
        this.f42293v = bVar;
        this.f42295x = str;
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo45691A();

    /* JADX INFO: renamed from: B */
    public String m45692B() {
        return "com.google.android.gms";
    }

    /* JADX INFO: renamed from: C */
    public ConnectionTelemetryConfiguration m45693C() {
        zzj zzjVar = this.f42270B;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.zzd;
    }

    /* JADX INFO: renamed from: D */
    public boolean mo45694D() {
        return mo45726i() >= 211700000;
    }

    /* JADX INFO: renamed from: E */
    public boolean m45695E() {
        return this.f42270B != null;
    }

    /* JADX INFO: renamed from: F */
    public void m45696F(T t10) {
        this.f42274c = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: G */
    public void m45697G(ConnectionResult connectionResult) {
        this.f42275d = connectionResult.getErrorCode();
        this.f42276e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: H */
    public void m45698H(int i10) {
        this.f42272a = i10;
        this.f42273b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: I */
    public void m45699I(int i10, IBinder iBinder, Bundle bundle, int i11) {
        C8703q0 c8703q0 = new C8703q0(this, i10, iBinder, bundle);
        Handler handler = this.f42283l;
        handler.sendMessage(handler.obtainMessage(1, i11, -1, c8703q0));
    }

    /* JADX INFO: renamed from: J */
    public boolean m45700J() {
        return false;
    }

    /* JADX INFO: renamed from: K */
    public void m45701K(String str) {
        this.f42296y = str;
    }

    /* JADX INFO: renamed from: L */
    public void m45702L(int i10) {
        int i11 = this.f42271C.get();
        Handler handler = this.f42283l;
        handler.sendMessage(handler.obtainMessage(6, i11, i10));
    }

    /* JADX INFO: renamed from: M */
    public void m45703M(c cVar, int i10, PendingIntent pendingIntent) {
        C8690k.m45798j(cVar, "Connection progress callbacks cannot be null.");
        this.f42287p = cVar;
        int i11 = this.f42271C.get();
        Handler handler = this.f42283l;
        handler.sendMessage(handler.obtainMessage(3, i11, i10, pendingIntent));
    }

    /* JADX INFO: renamed from: N */
    public boolean mo45704N() {
        return false;
    }

    /* JADX INFO: renamed from: O */
    public final String m45705O() {
        String str = this.f42295x;
        return str == null ? this.f42279h.getClass().getName() : str;
    }

    /* JADX INFO: renamed from: P */
    public final void m45706P(int i10, Bundle bundle, int i11) {
        C8705r0 c8705r0 = new C8705r0(this, i10, bundle);
        Handler handler = this.f42283l;
        handler.sendMessage(handler.obtainMessage(7, i11, -1, c8705r0));
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m45707Q(zzj zzjVar) {
        this.f42270B = zzjVar;
        if (mo45704N()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.zzd;
            C8692l.m45803b().m45805c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.zza());
        }
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m45708R(int i10, IInterface iInterface) {
        m45723d0(i10, null);
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ boolean m45709S(int i10, int i11, IInterface iInterface) {
        synchronized (this.f42284m) {
            try {
                if (this.f42291t != i10) {
                    return false;
                }
                m45723d0(i11, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ void m45710T(int i10) {
        int i11;
        int i12;
        synchronized (this.f42284m) {
            i11 = this.f42291t;
        }
        if (i11 == 3) {
            this.f42269A = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = this.f42283l;
        handler.sendMessage(handler.obtainMessage(i12, this.f42271C.get(), 16));
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ boolean m45711U() {
        if (this.f42269A || TextUtils.isEmpty(mo45743z()) || TextUtils.isEmpty(m45740w())) {
            return false;
        }
        try {
            Class.forName(mo45743z());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ Object m45712V() {
        return this.f42285n;
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m45713W(InterfaceC8686i interfaceC8686i) {
        this.f42286o = interfaceC8686i;
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ ArrayList m45714X() {
        return this.f42289r;
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ a m45715Y() {
        return this.f42292u;
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ b m45716Z() {
        return this.f42293v;
    }

    /* JADX INFO: renamed from: a */
    public String m45717a() {
        C8668b1 c8668b1;
        if (isConnected() && (c8668b1 = this.f42278g) != null) {
            return c8668b1.m45689b();
        }
        C3552j.m15396a("Failed to connect when checking package");
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ ConnectionResult m45718a0() {
        return this.f42297z;
    }

    /* JADX INFO: renamed from: b */
    public void m45719b(c cVar) {
        C8690k.m45798j(cVar, "Connection progress callbacks cannot be null.");
        this.f42287p = cVar;
        m45723d0(2, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ void m45720b0(ConnectionResult connectionResult) {
        this.f42297z = connectionResult;
    }

    /* JADX INFO: renamed from: c */
    public boolean m45721c() {
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ boolean m45722c0() {
        return this.f42269A;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo45609d() {
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m45723d0(int i10, IInterface iInterface) {
        C8668b1 c8668b1;
        C8690k.m45789a((i10 == 4) == (iInterface != null));
        synchronized (this.f42284m) {
            try {
                this.f42291t = i10;
                this.f42288q = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    ServiceConnectionC8701p0 serviceConnectionC8701p0 = this.f42290s;
                    if (serviceConnectionC8701p0 != null) {
                        AbstractC8678f abstractC8678f = this.f42281j;
                        String strM45688a = this.f42278g.m45688a();
                        C8690k.m45797i(strM45688a);
                        abstractC8678f.m45773d(strM45688a, this.f42278g.m45689b(), 4225, serviceConnectionC8701p0, m45705O(), this.f42278g.m45690c());
                        this.f42290s = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    ServiceConnectionC8701p0 serviceConnectionC8701p1 = this.f42290s;
                    if (serviceConnectionC8701p1 != null && (c8668b1 = this.f42278g) != null) {
                        String strM45688a2 = c8668b1.m45688a();
                        String strM45689b = c8668b1.m45689b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strM45688a2).length() + 70 + String.valueOf(strM45689b).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(strM45688a2);
                        sb2.append(" on ");
                        sb2.append(strM45689b);
                        Log.e("GmsClient", sb2.toString());
                        AbstractC8678f abstractC8678f2 = this.f42281j;
                        String strM45688a3 = this.f42278g.m45688a();
                        C8690k.m45797i(strM45688a3);
                        abstractC8678f2.m45773d(strM45688a3, this.f42278g.m45689b(), 4225, serviceConnectionC8701p1, m45705O(), this.f42278g.m45690c());
                        this.f42271C.incrementAndGet();
                    }
                    ServiceConnectionC8701p0 serviceConnectionC8701p2 = new ServiceConnectionC8701p0(this, this.f42271C.get());
                    this.f42290s = serviceConnectionC8701p2;
                    C8668b1 c8668b2 = (this.f42291t != 3 || m45740w() == null) ? new C8668b1(m45692B(), mo45691A(), false, 4225, mo45694D()) : new C8668b1(m45737t().getPackageName(), m45740w(), true, 4225, false);
                    this.f42278g = c8668b2;
                    if (c8668b2.m45690c() && mo45726i() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f42278g.m45688a())));
                    }
                    AbstractC8678f abstractC8678f3 = this.f42281j;
                    String strM45688a4 = this.f42278g.m45688a();
                    C8690k.m45797i(strM45688a4);
                    ConnectionResult connectionResultMo45772c = abstractC8678f3.mo45772c(new C8715w0(strM45688a4, this.f42278g.m45689b(), 4225, this.f42278g.m45690c()), serviceConnectionC8701p2, m45705O(), mo45735r());
                    if (!connectionResultMo45772c.isSuccess()) {
                        String strM45688a5 = this.f42278g.m45688a();
                        String strM45689b2 = this.f42278g.m45689b();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strM45688a5).length() + 34 + String.valueOf(strM45689b2).length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(strM45688a5);
                        sb3.append(" on ");
                        sb3.append(strM45689b2);
                        Log.w("GmsClient", sb3.toString());
                        int errorCode = connectionResultMo45772c.getErrorCode() == -1 ? 16 : connectionResultMo45772c.getErrorCode();
                        if (connectionResultMo45772c.getResolution() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", connectionResultMo45772c.getResolution());
                        }
                        m45706P(errorCode, bundle, this.f42271C.get());
                    }
                } else if (i10 == 4) {
                    C8690k.m45797i(iInterface);
                    m45696F(iInterface);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void disconnect() {
        this.f42271C.incrementAndGet();
        ArrayList arrayList = this.f42289r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC8697n0) arrayList.get(i10)).m45813d();
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f42285n) {
            this.f42286o = null;
        }
        m45723d0(1, null);
    }

    /* JADX INFO: renamed from: f */
    public void m45724f(InterfaceC8681g interfaceC8681g, Set<Scope> set) {
        Bundle bundleMo45739v = mo45739v();
        String str = this.f42296y;
        int i10 = this.f42294w;
        int i11 = C8648d.f42250a;
        Scope[] scopeArr = GetServiceRequest.zza;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.zzb;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i10, i11, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.zzf = this.f42279h.getPackageName();
        getServiceRequest.zzi = bundleMo45739v;
        if (set != null) {
            getServiceRequest.zzh = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo45609d()) {
            Account accountMo45733p = mo45733p();
            if (accountMo45733p == null) {
                accountMo45733p = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.zzj = accountMo45733p;
            if (interfaceC8681g != null) {
                getServiceRequest.zzg = interfaceC8681g.asBinder();
            }
        } else if (m45700J()) {
            getServiceRequest.zzj = mo45733p();
        }
        getServiceRequest.zzk = f42268E;
        getServiceRequest.zzl = mo45734q();
        if (mo45704N()) {
            getServiceRequest.zzo = true;
        }
        try {
            synchronized (this.f42285n) {
                try {
                    InterfaceC8686i interfaceC8686i = this.f42286o;
                    if (interfaceC8686i != null) {
                        interfaceC8686i.mo45779c4(new BinderC8699o0(this, this.f42271C.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            m45702L(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m45699I(8, null, null, this.f42271C.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m45699I(8, null, null, this.f42271C.get());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m45725g(e eVar) {
        eVar.mo45748a();
    }

    /* JADX INFO: renamed from: i */
    public int mo45726i() {
        return C8648d.f42250a;
    }

    public boolean isConnected() {
        boolean z10;
        synchronized (this.f42284m) {
            z10 = this.f42291t == 4;
        }
        return z10;
    }

    public boolean isConnecting() {
        boolean z10;
        synchronized (this.f42284m) {
            int i10 = this.f42291t;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public final Feature[] m45727j() {
        zzj zzjVar = this.f42270B;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.zzb;
    }

    /* JADX INFO: renamed from: k */
    public String m45728k() {
        return this.f42277f;
    }

    /* JADX INFO: renamed from: l */
    public void m45729l() {
        int iMo45649h = this.f42282k.mo45649h(this.f42279h, mo45726i());
        if (iMo45649h == 0) {
            m45719b(new d(this));
        } else {
            m45723d0(1, null);
            m45703M(new d(this), iMo45649h, null);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m45730m() {
        if (isConnected()) {
            return;
        }
        C18248r0.m88772a("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    /* JADX INFO: renamed from: n */
    public abstract T mo45731n(IBinder iBinder);

    /* JADX INFO: renamed from: o */
    public boolean m45732o() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public Account mo45733p() {
        return null;
    }

    /* JADX INFO: renamed from: q */
    public Feature[] mo45734q() {
        return f42268E;
    }

    /* JADX INFO: renamed from: r */
    public Executor mo45735r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public Bundle m45736s() {
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final Context m45737t() {
        return this.f42279h;
    }

    /* JADX INFO: renamed from: u */
    public int m45738u() {
        return this.f42294w;
    }

    /* JADX INFO: renamed from: v */
    public Bundle mo45739v() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: w */
    public String m45740w() {
        return null;
    }

    /* JADX INFO: renamed from: x */
    public Set<Scope> mo45741x() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: y */
    public final T m45742y() throws DeadObjectException {
        T t10;
        synchronized (this.f42284m) {
            try {
                if (this.f42291t == 5) {
                    throw new DeadObjectException();
                }
                m45730m();
                t10 = (T) this.f42288q;
                C8690k.m45798j(t10, "Client is connected but service is null");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: z */
    public abstract String mo45743z();

    public void disconnect(String str) {
        this.f42277f = str;
        disconnect();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC8669c(Context context, Looper looper, int i10, a aVar, b bVar, String str) {
        AbstractC8678f abstractC8678fM45770a = AbstractC8678f.m45770a(context);
        C8648d c8648dM45663f = C8648d.m45663f();
        C8690k.m45797i(aVar);
        C8690k.m45797i(bVar);
        this(context, looper, abstractC8678fM45770a, c8648dM45663f, i10, aVar, bVar, str);
    }
}
