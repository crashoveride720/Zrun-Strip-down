package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class x94 extends s94 {
    /* JADX INFO: renamed from: b */
    public final x94 m57775b(Object obj, Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        if (obj == null) {
            Iterator it = listAsList.iterator();
            StringBuilder sb2 = new StringBuilder("[");
            boolean z10 = true;
            while (it.hasNext()) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append(it.next());
                z10 = false;
            }
            sb2.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb2.toString()));
        }
        Iterator it2 = listAsList.iterator();
        if (it2.hasNext()) {
            g94 g94VarM57294D = (g94) m55600a().get(obj);
            if (g94VarM57294D == null) {
                g94VarM57294D = w94.m57294D(listAsList instanceof Set ? Math.max(4, ((Set) listAsList).size()) : 4);
                m55600a().put(obj, g94VarM57294D);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                g84.m49657a(obj, next);
                g94VarM57294D.mo49662a(next);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final z94 m57776c() {
        Map map = this.f56317a;
        if (map == null) {
            return z84.f60861h;
        }
        n84<Map.Entry> n84Var = new n84((s84) map, null);
        if (n84Var.isEmpty()) {
            return z84.f60861h;
        }
        o94 o94Var = new o94(n84Var.f53188a.size());
        int size = 0;
        for (Map.Entry entry : n84Var) {
            Object key = entry.getKey();
            w94 w94VarM57307y = w94.m57307y(((v94) entry.getValue()).m56892i());
            if (!w94VarM57307y.isEmpty()) {
                o94Var.m53767a(key, w94VarM57307y);
                size += w94VarM57307y.size();
            }
        }
        return new z94(o94Var.m53769c(), size, null);
    }
}
