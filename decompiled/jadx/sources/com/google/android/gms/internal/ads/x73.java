package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class x73 {

    /* JADX INFO: renamed from: a */
    public final HashMap f59629a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final w73 m57749a(o73 o73Var, Context context, f73 f73Var, c83 c83Var) {
        HashMap map = this.f59629a;
        w73 w73Var = (w73) map.get(o73Var);
        if (w73Var != null) {
            return w73Var;
        }
        k73 k73Var = new k73(zzfof.zza(o73Var, context));
        w73 w73Var2 = new w73(k73Var, new f83(k73Var, f73Var, c83Var));
        map.put(o73Var, w73Var2);
        return w73Var2;
    }
}
