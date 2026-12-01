package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p515od.C16756i;

/* JADX INFO: loaded from: classes4.dex */
public final class z53 {
    /* JADX INFO: renamed from: a */
    public static zzr m58525a(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a53 a53Var = (a53) it.next();
            if (a53Var.f42588c) {
                arrayList.add(C16756i.f87015q);
            } else {
                arrayList.add(new C16756i(a53Var.f42586a, a53Var.f42587b));
            }
        }
        return new zzr(context, (C16756i[]) arrayList.toArray(new C16756i[arrayList.size()]));
    }

    /* JADX INFO: renamed from: b */
    public static a53 m58526b(zzr zzrVar) {
        return zzrVar.zzi ? new a53(-3, 0, true) : new a53(zzrVar.zze, zzrVar.zzb, false);
    }
}
