package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import de.InterfaceC13064a;
import p049ce.AbstractC2173a;
import p049ce.InterfaceC2178f;

/* JADX INFO: loaded from: classes4.dex */
public final class ig0 extends lg0 {
    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: F */
    public final boolean mo50731F(String str) throws RemoteException {
        try {
            return AbstractC2173a.class.isAssignableFrom(Class.forName(str, false, ig0.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 104);
            sb2.append("Could not load custom event implementation class as Adapter: ");
            sb2.append(str);
            sb2.append(", assuming old custom event implementation.");
            C0195o.m907f(sb2.toString());
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: S */
    public final ji0 mo50732S(String str) throws RemoteException {
        try {
            return new wi0((RtbAdapter) Class.forName(str, false, ni0.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (Throwable unused) {
            hg0.m50331a();
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: h */
    public final pg0 mo50733h(String str) throws RemoteException {
        try {
            try {
                Class<?> cls = Class.forName(str, false, ig0.class.getClassLoader());
                if (InterfaceC2178f.class.isAssignableFrom(cls)) {
                    return new mh0((InterfaceC2178f) cls.getDeclaredConstructor(null).newInstance(null));
                }
                if (AbstractC2173a.class.isAssignableFrom(cls)) {
                    return new mh0((AbstractC2173a) cls.getDeclaredConstructor(null).newInstance(null));
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 64);
                sb2.append("Could not instantiate mediation adapter: ");
                sb2.append(str);
                sb2.append(" (not a valid adapter).");
                C0195o.m907f(sb2.toString());
                throw new RemoteException();
            } catch (Throwable unused) {
                C0195o.m902a("Reflection failed, retrying using direct instantiation");
                if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                    return new mh0(new AdMobAdapter());
                }
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    return new mh0(new CustomEventAdapter());
                }
                hg0.m50331a();
                return null;
            }
        } catch (Throwable th2) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
            sb3.append("Could not instantiate mediation adapter: ");
            sb3.append(str);
            sb3.append(". ");
            C0195o.m908g(sb3.toString(), th2);
            hg0.m50331a();
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: o */
    public final boolean mo50734o(String str) throws RemoteException {
        try {
            return InterfaceC13064a.class.isAssignableFrom(Class.forName(str, false, ig0.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 88);
            sb2.append("Could not load custom event implementation class: ");
            sb2.append(str);
            sb2.append(", trying Adapter implementation class.");
            C0195o.m907f(sb2.toString());
            return false;
        }
    }
}
