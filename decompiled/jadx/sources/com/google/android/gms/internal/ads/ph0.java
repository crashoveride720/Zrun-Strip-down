package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Parcelable;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.client.zzfw;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p049ce.InterfaceC2188p;
import p332fe.C13666c;
import p515od.C16769v;
import p604rd.C18095d;

/* JADX INFO: loaded from: classes4.dex */
public final class ph0 implements InterfaceC2188p {

    /* JADX INFO: renamed from: a */
    public final Date f54481a;

    /* JADX INFO: renamed from: b */
    public final int f54482b;

    /* JADX INFO: renamed from: c */
    public final Set f54483c;

    /* JADX INFO: renamed from: d */
    public final boolean f54484d;

    /* JADX INFO: renamed from: e */
    public final Location f54485e;

    /* JADX INFO: renamed from: f */
    public final int f54486f;

    /* JADX INFO: renamed from: g */
    public final zzbmv f54487g;

    /* JADX INFO: renamed from: i */
    public final boolean f54489i;

    /* JADX INFO: renamed from: h */
    public final List f54488h = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final Map f54490j = new HashMap();

    public ph0(Date date, int i10, Set set, Location location, boolean z10, int i11, zzbmv zzbmvVar, List list, boolean z11, int i12, String str) {
        this.f54481a = date;
        this.f54482b = i10;
        this.f54483c = set;
        this.f54485e = location;
        this.f54484d = z10;
        this.f54486f = i11;
        this.f54487g = zzbmvVar;
        this.f54489i = z11;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.startsWith("custom:")) {
                    String[] strArrSplit = str2.split(SystemInfoUtil.COLON, 3);
                    if (strArrSplit.length == 3) {
                        String str3 = strArrSplit[2];
                        if (SpeechSynthesizer.PARAM_OPEN_UPLOG.equals(str3)) {
                            this.f54490j.put(strArrSplit[1], Boolean.TRUE);
                        } else if (SpeechSynthesizer.PARAM_CLOSE_UPLOG.equals(str3)) {
                            this.f54490j.put(strArrSplit[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.f54488h.add(str2);
                }
            }
        }
    }

    @Override // p049ce.InterfaceC2177e
    /* JADX INFO: renamed from: a */
    public final int mo9228a() {
        return this.f54486f;
    }

    @Override // p049ce.InterfaceC2177e
    @Deprecated
    /* JADX INFO: renamed from: b */
    public final boolean mo9229b() {
        return this.f54489i;
    }

    @Override // p049ce.InterfaceC2177e
    /* JADX INFO: renamed from: c */
    public final boolean mo9230c() {
        return this.f54484d;
    }

    @Override // p049ce.InterfaceC2177e
    /* JADX INFO: renamed from: d */
    public final Set<String> mo9231d() {
        return this.f54483c;
    }

    @Override // p049ce.InterfaceC2188p
    /* JADX INFO: renamed from: k */
    public final boolean mo9251k() {
        return this.f54488h.contains("3");
    }

    @Override // p049ce.InterfaceC2188p
    /* JADX INFO: renamed from: p */
    public final Map mo9252p() {
        return this.f54490j;
    }

    @Override // p049ce.InterfaceC2188p
    /* JADX INFO: renamed from: q */
    public final C13666c mo9253q() {
        return zzbmv.zza(this.f54487g);
    }

    @Override // p049ce.InterfaceC2188p
    /* JADX INFO: renamed from: r */
    public final C18095d mo9254r() {
        Parcelable.Creator<zzbmv> creator = zzbmv.CREATOR;
        C18095d.a aVar = new C18095d.a();
        zzbmv zzbmvVar = this.f54487g;
        if (zzbmvVar == null) {
            return aVar.m88256a();
        }
        int i10 = zzbmvVar.zza;
        if (i10 == 2) {
            aVar.m88257b(zzbmvVar.zze);
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    aVar.m88260e(zzbmvVar.zzg);
                    aVar.m88259d(zzbmvVar.zzh);
                }
            }
            zzfw zzfwVar = zzbmvVar.zzf;
            if (zzfwVar != null) {
                aVar.m88263h(new C16769v(zzfwVar));
            }
            aVar.m88257b(zzbmvVar.zze);
        }
        aVar.m88262g(zzbmvVar.zzb);
        aVar.m88258c(zzbmvVar.zzc);
        aVar.m88261f(zzbmvVar.zzd);
        return aVar.m88256a();
    }

    @Override // p049ce.InterfaceC2188p
    /* JADX INFO: renamed from: s */
    public final boolean mo9255s() {
        return this.f54488h.contains("6");
    }
}
