package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class kr4 {

    /* JADX INFO: renamed from: a */
    public final Map f51574a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final kr4 m51917a(a65 a65Var, Object obj) throws GeneralSecurityException {
        List list;
        if (a65Var.m46050d() != 0 && a65Var.m46050d() != 5) {
            C3558d.m15416a("PrefixMap only supports 0 and 5 byte prefixes");
            return null;
        }
        Map map = this.f51574a;
        if (map.containsKey(a65Var)) {
            list = (List) map.get(a65Var);
        } else {
            ArrayList arrayList = new ArrayList();
            map.put(a65Var, arrayList);
            list = arrayList;
        }
        list.add(obj);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final mr4 m51918b() {
        return new mr4(this.f51574a, null);
    }
}
