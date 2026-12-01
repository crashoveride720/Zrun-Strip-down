package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class wc0 implements InterfaceC9641xj {

    /* JADX INFO: renamed from: a */
    public volatile lc0 f59015a;

    /* JADX INFO: renamed from: b */
    public final Context f59016b;

    public wc0(Context context) {
        this.f59016b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.InterfaceC9641xj
    /* JADX INFO: renamed from: a */
    public final C8785ak mo56613a(AbstractC8971fk abstractC8971fk) throws C9306ok {
        Parcelable.Creator<zzbsg> creator = zzbsg.CREATOR;
        Map mapMo49314o = abstractC8971fk.mo49314o();
        int size = mapMo49314o.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i10 = 0;
        for (Map.Entry entry : mapMo49314o.entrySet()) {
            strArr[i10] = (String) entry.getKey();
            strArr2[i10] = (String) entry.getValue();
            i10++;
        }
        zzbsg zzbsgVar = new zzbsg(abstractC8971fk.m49308g(), strArr, strArr2);
        long jMo89627a = C19070s.m92449o().mo89627a();
        try {
            qq0 qq0Var = new qq0();
            this.f59015a = new lc0(this.f59016b, C19070s.m92457w().m98966a(), new uc0(this, qq0Var), new vc0(this, qq0Var));
            this.f59015a.m45729l();
            sc0 sc0Var = new sc0(this, zzbsgVar);
            tf4 tf4Var = kq0.f51517a;
            InterfaceFutureC16850n interfaceFutureC16850nM51326i = jf4.m51326i(jf4.m51327j(qq0Var, sc0Var, tf4Var), ((Integer) C19327a0.m93451c().m58502d(b40.f43475H5)).intValue(), TimeUnit.MILLISECONDS, kq0.f51520d);
            interfaceFutureC16850nM51326i.mo245e(new tc0(this), tf4Var);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) interfaceFutureC16850nM51326i.get();
            long jMo89627a2 = C19070s.m92449o().mo89627a() - jMo89627a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo89627a2).length() + 32);
            sb2.append("Http assets remote cache took ");
            sb2.append(jMo89627a2);
            sb2.append("ms");
            C21183m1.m98902k(sb2.toString());
            zzbsi zzbsiVar = (zzbsi) new zzccf(parcelFileDescriptor).zza(zzbsi.CREATOR);
            if (zzbsiVar == null) {
                return null;
            }
            if (zzbsiVar.zza) {
                throw new C9306ok(zzbsiVar.zzb);
            }
            String[] strArr3 = zzbsiVar.zze;
            String[] strArr4 = zzbsiVar.zzf;
            if (strArr3.length != strArr4.length) {
                return null;
            }
            HashMap map = new HashMap();
            for (int i11 = 0; i11 < strArr3.length; i11++) {
                map.put(strArr3[i11], strArr4[i11]);
            }
            return new C8785ak(zzbsiVar.zzc, zzbsiVar.zzd, map, zzbsiVar.zzg, zzbsiVar.zzh);
        } catch (InterruptedException | ExecutionException unused) {
            long jMo89627a3 = C19070s.m92449o().mo89627a() - jMo89627a;
            StringBuilder sb3 = new StringBuilder(String.valueOf(jMo89627a3).length() + 32);
            sb3.append("Http assets remote cache took ");
            sb3.append(jMo89627a3);
            sb3.append("ms");
            C21183m1.m98902k(sb3.toString());
            return null;
        } catch (Throwable th2) {
            long jMo89627a4 = C19070s.m92449o().mo89627a() - jMo89627a;
            StringBuilder sb4 = new StringBuilder(String.valueOf(jMo89627a4).length() + 32);
            sb4.append("Http assets remote cache took ");
            sb4.append(jMo89627a4);
            sb4.append("ms");
            C21183m1.m98902k(sb4.toString());
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m57351b() {
        if (this.f59015a == null) {
            return;
        }
        this.f59015a.disconnect();
        Binder.flushPendingCommands();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lc0 m57352c() {
        return this.f59015a;
    }
}
