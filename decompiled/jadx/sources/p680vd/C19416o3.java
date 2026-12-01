package p680vd;

import ae.C0182b;
import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import com.google.android.gms.internal.ads.fd0;
import com.google.android.gms.internal.ads.gd0;
import com.google.android.gms.internal.ads.ig0;
import com.google.android.gms.internal.ads.zzbst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import p490n6.C16412h0;
import p515od.C16765r;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import td.EnumC18876a;
import td.InterfaceC18877b;
import td.InterfaceC18878c;

/* JADX INFO: renamed from: vd.o3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19416o3 {

    /* JADX INFO: renamed from: l */
    public static final Set f97847l = new HashSet(Arrays.asList(EnumC16748c.APP_OPEN_AD, EnumC16748c.INTERSTITIAL, EnumC16748c.REWARDED));

    /* JADX INFO: renamed from: m */
    public static C19416o3 f97848m;

    /* JADX INFO: renamed from: a */
    public C19386j3 f97849a;

    /* JADX INFO: renamed from: b */
    public C19440s3 f97850b;

    /* JADX INFO: renamed from: c */
    public C19380i3 f97851c;

    /* JADX INFO: renamed from: j */
    public InterfaceC19462w1 f97858j;

    /* JADX INFO: renamed from: d */
    public final Object f97852d = new Object();

    /* JADX INFO: renamed from: e */
    public final Object f97853e = new Object();

    /* JADX INFO: renamed from: g */
    public boolean f97855g = false;

    /* JADX INFO: renamed from: h */
    public boolean f97856h = false;

    /* JADX INFO: renamed from: i */
    public final Object f97857i = new Object();

    /* JADX INFO: renamed from: k */
    public C16765r f97859k = new C16765r.a().m83926a();

    /* JADX INFO: renamed from: f */
    public final ArrayList f97854f = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static InterfaceC18877b m93562a(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzbst zzbstVar = (zzbst) it.next();
            map.put(zzbstVar.zza, new fd0(zzbstVar.zzb ? EnumC18876a.READY : EnumC18876a.NOT_READY, zzbstVar.zzd, zzbstVar.zzc));
        }
        return new gd0(map);
    }

    /* JADX INFO: renamed from: e */
    public static C19416o3 m93563e() {
        C19416o3 c19416o3;
        synchronized (C19416o3.class) {
            try {
                if (f97848m == null) {
                    f97848m = new C19416o3();
                }
                c19416o3 = f97848m;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c19416o3;
    }

    /* JADX INFO: renamed from: b */
    public final void m93565b(C16765r c16765r) {
        InterfaceC19462w1 interfaceC19462w1 = this.f97858j;
        if (interfaceC19462w1 == null) {
            return;
        }
        try {
            interfaceC19462w1.mo57214O2(new zzfr(c16765r));
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to set request configuration parcel.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m93566c(Context context) {
        if (this.f97858j == null) {
            this.f97858j = (InterfaceC19462w1) new C19436s(C19466x.m93623b(), context).m93616d(context, false);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m93567d(String str) {
        InterfaceC19462w1 interfaceC19462w1 = this.f97858j;
        if (interfaceC19462w1 == null) {
            return;
        }
        try {
            interfaceC19462w1.mo57225i();
            this.f97858j.mo57220b5(null, BinderC19072b.m92462n1(null));
        } catch (RemoteException e10) {
            C0195o.m908g("MobileAdsSettingManager initialization failed", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a2 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m93568f(Context context, String str, InterfaceC18878c interfaceC18878c) {
        synchronized (this.f97852d) {
            try {
                if (this.f97855g) {
                    if (interfaceC18878c != null) {
                        this.f97854f.add(interfaceC18878c);
                    }
                    return;
                }
                if (this.f97856h) {
                    if (interfaceC18878c != null) {
                        interfaceC18878c.mo9332a(m93570h());
                    }
                    return;
                }
                this.f97855g = true;
                if (interfaceC18878c != null) {
                    this.f97854f.add(interfaceC18878c);
                }
                if (context == null) {
                    C16412h0.m82600a("Context cannot be null.");
                    return;
                }
                synchronized (this.f97857i) {
                    byte[] bArr = null;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    try {
                        try {
                            m93566c(context);
                            InterfaceC19462w1 interfaceC19462w1 = this.f97858j;
                            if (interfaceC19462w1 != null) {
                                interfaceC19462w1.mo57217X5(new BinderC19410n3(this, bArr));
                                this.f97858j.mo57223g2(new ig0());
                            }
                            if (this.f97859k.m83922c() != -1 || this.f97859k.m83923d() != -1) {
                                m93565b(this.f97859k);
                            }
                        } catch (RemoteException e10) {
                            C0195o.m908g("MobileAdsSettingManager initialization failed", e10);
                        }
                        b40.m46816a(context);
                        if (((Boolean) c60.f45142a.m53280e()).booleanValue()) {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43771Yc)).booleanValue()) {
                                C0195o.m902a("Initializing on bg thread");
                                ThreadPoolExecutor threadPoolExecutor = C0182b.f757a;
                                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                                threadPoolExecutor.execute(new Runnable(objArr3) { // from class: vd.m3
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f97839a.m93573k(null);
                                    }
                                });
                            } else if (((Boolean) c60.f45143b.m53280e()).booleanValue()) {
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43771Yc)).booleanValue()) {
                                    ExecutorService executorService = C0182b.f758b;
                                    final Object[] objArr4 = objArr == true ? 1 : 0;
                                    executorService.execute(new Runnable(objArr4) { // from class: vd.k3
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f97826a.m93574l(null);
                                        }
                                    });
                                } else {
                                    C0195o.m902a("Initializing on calling thread");
                                    m93567d(null);
                                }
                            } else {
                                C0195o.m902a("Initializing on calling thread");
                                m93567d(null);
                            }
                        } else if (((Boolean) c60.f45143b.m53280e()).booleanValue()) {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43771Yc)).booleanValue()) {
                                ExecutorService executorService2 = C0182b.f758b;
                                final String objArr5 = objArr == true ? 1 : 0;
                                executorService2.execute(new Runnable(objArr5) { // from class: vd.k3
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f97826a.m93574l(null);
                                    }
                                });
                            } else {
                                C0195o.m902a("Initializing on calling thread");
                                m93567d(null);
                            }
                        } else {
                            C0195o.m902a("Initializing on calling thread");
                            m93567d(null);
                        }
                        this.f97849a = new C19386j3(context);
                        this.f97850b = new C19440s3(context);
                        this.f97851c = new C19380i3(context);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m93569g() {
        synchronized (this.f97852d) {
            this.f97856h = false;
            this.f97855g = false;
            this.f97854f.clear();
        }
        synchronized (this.f97857i) {
            try {
                InterfaceC19462w1 interfaceC19462w1 = this.f97858j;
                if (interfaceC19462w1 != null) {
                    interfaceC19462w1.mo57229w();
                }
            } catch (RemoteException e10) {
                C0195o.m905d("Unable to stop the SDK.", e10);
            }
            this.f97858j = null;
            C19386j3 c19386j3 = this.f97849a;
            if (c19386j3 != null) {
                c19386j3.m77175a();
                this.f97849a = null;
            }
            C19440s3 c19440s3 = this.f97850b;
            if (c19440s3 != null) {
                c19440s3.m77175a();
                this.f97850b = null;
            }
            C19380i3 c19380i3 = this.f97851c;
            if (c19380i3 != null) {
                c19380i3.m77175a();
                this.f97851c = null;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC18877b m93570h() {
        synchronized (this.f97857i) {
            C8690k.m45800l(this.f97858j != null, "MobileAds.initialize() must be called prior to getting initialization status.");
            InterfaceC19462w1 interfaceC19462w1 = this.f97858j;
            if (interfaceC19462w1 == null) {
                return new InterfaceC18877b() { // from class: vd.l3
                };
            }
            try {
                return m93562a(interfaceC19462w1.mo57212N0());
            } catch (RemoteException unused) {
                C0195o.m904c("Unable to get Initialization status.");
                return new InterfaceC18877b() { // from class: vd.l3
                };
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final C16765r m93571i() {
        return this.f97859k;
    }

    /* JADX INFO: renamed from: j */
    public final void m93572j(String str) {
        synchronized (this.f97857i) {
            C8690k.m45800l(this.f97858j != null, "MobileAds.initialize() must be called prior to setting the plugin.");
            InterfaceC19462w1 interfaceC19462w1 = this.f97858j;
            if (interfaceC19462w1 == null) {
                return;
            }
            try {
                interfaceC19462w1.mo57215Q(str);
            } catch (RemoteException e10) {
                C0195o.m905d("Unable to set plugin.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m93573k(String str) {
        synchronized (this.f97857i) {
            m93567d(null);
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m93574l(String str) {
        synchronized (this.f97857i) {
            m93567d(null);
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object m93575n() {
        return this.f97852d;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ArrayList m93576o() {
        return this.f97854f;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m93577p(boolean z10) {
        this.f97855g = false;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m93578q(boolean z10) {
        this.f97856h = true;
    }
}
