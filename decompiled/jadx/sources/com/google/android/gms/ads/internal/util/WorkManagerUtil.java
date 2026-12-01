package com.google.android.gms.ads.internal.util;

import ae.C0195o;
import android.content.Context;
import androidx.work.C1284a;
import androidx.work.C1285b;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p748y5.AbstractC20551s;
import p748y5.C20534b;
import p748y5.C20544l;
import p748y5.EnumC20543k;
import p781zd.AbstractBinderC21189o0;

/* JADX INFO: loaded from: classes3.dex */
public class WorkManagerUtil extends AbstractBinderC21189o0 {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    /* JADX INFO: renamed from: a6 */
    private static void m45569a6(Context context) {
        try {
            AbstractC20551s.m96954e(context.getApplicationContext(), new C1284a.b().m6831a());
        } catch (IllegalStateException unused) {
        }
    }

    @Override // p781zd.InterfaceC21192p0
    public final boolean zze(InterfaceC19071a interfaceC19071a, String str, String str2) {
        return zzg(interfaceC19071a, new zza(str, str2, ""));
    }

    @Override // p781zd.InterfaceC21192p0
    public final void zzf(InterfaceC19071a interfaceC19071a) {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        m45569a6(context);
        try {
            AbstractC20551s abstractC20551sM96953d = AbstractC20551s.m96953d(context);
            abstractC20551sM96953d.mo96955a("offline_ping_sender_work");
            abstractC20551sM96953d.m96957c(new C20544l.a(OfflinePingSender.class).m96963e(new C20534b.a().m96923b(EnumC20543k.CONNECTED).m96922a()).m96961a("offline_ping_sender_work").m96962b());
        } catch (IllegalStateException e10) {
            C0195o.m908g("Failed to instantiate WorkManager.", e10);
        }
    }

    @Override // p781zd.InterfaceC21192p0
    public final boolean zzg(InterfaceC19071a interfaceC19071a, zza zzaVar) throws Throwable {
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        m45569a6(context);
        C20534b c20534bM96922a = new C20534b.a().m96923b(EnumC20543k.CONNECTED).m96922a();
        try {
            AbstractC20551s.m96953d(context).m96957c(new C20544l.a(OfflineNotificationPoster.class).m96963e(c20534bM96922a).m96964f(new C1285b.a().m6847d("uri", zzaVar.zza).m6847d("gws_query_id", zzaVar.zzb).m6847d("image_url", zzaVar.zzc).m6844a()).m96961a("offline_notification_work").m96962b());
            return true;
        } catch (IllegalStateException e10) {
            C0195o.m908g("Failed to instantiate WorkManager.", e10);
            return false;
        }
    }
}
