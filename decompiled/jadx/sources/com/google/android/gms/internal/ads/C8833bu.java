package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.umeng.analytics.pro.C11791bd;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bu */
/* JADX INFO: loaded from: classes4.dex */
public final class C8833bu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: k */
    public static final C8870cv f44729k = new C8870cv();

    /* JADX INFO: renamed from: h */
    public final C9235mo f44730h;

    /* JADX INFO: renamed from: i */
    public final Context f44731i;

    /* JADX INFO: renamed from: j */
    public final C8866cr f44732j;

    public C8833bu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, Context context, C8937eo c8937eo, C9235mo c9235mo, C8866cr c8866cr) {
        super(c9203lt, "5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", c9497to, i10, 27);
        this.f44731i = context;
        this.f44730h = c9235mo;
        this.f44732j = c8866cr;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        C9573vq c9573vqM47362c;
        C9573vq c9573vq;
        Context context = this.f44731i;
        AtomicReference atomicReferenceM47954a = f44729k.m47954a(context.getPackageName());
        synchronized (atomicReferenceM47954a) {
            try {
                C9573vq c9573vq2 = (C9573vq) atomicReferenceM47954a.get();
                if (c9573vq2 == null || C9315ot.m53997c(c9573vq2.f58718b) || c9573vq2.f58718b.equals("E") || c9573vq2.f58718b.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                    char[] cArr = C9315ot.f54043a;
                    if (this.f44732j != null) {
                        c9573vqM47362c = m47362c();
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(!this.f44730h.m53037f0());
                        Boolean bool = (Boolean) C19327a0.m93451c().m58502d(b40.f44227y3);
                        String strM47361b = ((Boolean) C19327a0.m93451c().m58502d(b40.f44209x3)).booleanValue() ? m47361b() : null;
                        if (bool.booleanValue()) {
                            C9203lt c9203lt = this.f44740a;
                            if (c9203lt.m52450i() && C9315ot.m53997c(strM47361b)) {
                                try {
                                    if (c9203lt.m52454m() != null) {
                                        c9203lt.m52454m().get();
                                    }
                                    C9572vp c9572vpM52453l = c9203lt.m52453l();
                                    strM47361b = (c9572vpM52453l == null || !c9572vpM52453l.m57099g1()) ? null : c9572vpM52453l.m57101h1();
                                } catch (InterruptedException | ExecutionException unused) {
                                }
                            }
                        }
                        C9573vq c9573vq3 = new C9573vq((String) this.f44744e.invoke(null, context, boolValueOf, strM47361b));
                        String str = c9573vq3.f58718b;
                        if (!C9315ot.m53997c(str)) {
                            str.equals("E");
                        }
                        c9573vqM47362c = c9573vq3;
                    }
                    atomicReferenceM47954a.set(c9573vqM47362c);
                }
                c9573vq = (C9573vq) atomicReferenceM47954a.get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C9497to c9497to = this.f44743d;
        synchronized (c9497to) {
            if (c9573vq != null) {
                try {
                    c9497to.m56219B0(c9573vq.f58718b);
                    c9497to.m56231H0(c9573vq.f58719c);
                    c9497to.m56229G0(c9573vq.f58720d);
                    c9497to.m56222D(c9573vq.f58721e);
                    c9497to.m56224E(c9573vq.f58722f);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m47361b() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byte[] bArrM53996b = C9315ot.m53996b((String) C19327a0.m93451c().m58502d(b40.f44245z3));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM53996b)));
            if (!Build.TYPE.equals(C11791bd.f66940m)) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(C9315ot.m53996b((String) C19327a0.m93451c().m58502d(b40.f43352A3)))));
            }
            Context context = this.f44731i;
            return C8944ev.m48877a(context, context.getPackageName(), arrayList, this.f44740a.m52445d());
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final C9573vq m47362c() throws IllegalAccessException, InvocationTargetException {
        String str;
        s30 s30Var = b40.f43575N3;
        int iM53038g0 = (((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue() <= 0 || ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue() >= this.f44730h.m53038g0()) ? this.f44730h.m53038g0() : ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue();
        C9573vq c9573vq = new C9573vq((String) this.f44744e.invoke(null, this.f44731i, Boolean.FALSE, ""));
        C8866cr c8866cr = this.f44732j;
        if (c8866cr == null || c8866cr.m47899a() == null) {
            str = "E";
        } else {
            try {
                str = (String) c8866cr.m47899a().get(iM53038g0, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = "E";
            }
        }
        c9573vq.f58718b = str;
        return c9573vq;
    }
}
