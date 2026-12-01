package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class wq4 {

    /* JADX INFO: renamed from: b */
    public static final wq4 f59241b = new wq4();

    /* JADX INFO: renamed from: a */
    public final Map f59242a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static wq4 m57531a() {
        return f59241b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m57532b(String str, yh4 yh4Var) throws GeneralSecurityException {
        try {
            Map map = this.f59242a;
            if (!map.containsKey(str)) {
                map.put(str, yh4Var);
                return;
            }
            if (((yh4) map.get(str)).equals(yh4Var)) {
                return;
            }
            String strValueOf = String.valueOf(map.get(str));
            String strValueOf2 = String.valueOf(yh4Var);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 45 + strValueOf.length() + 17 + strValueOf2.length());
            sb2.append("Parameters object with name ");
            sb2.append(str);
            sb2.append(" already exists (");
            sb2.append(strValueOf);
            sb2.append("), cannot insert ");
            sb2.append(strValueOf2);
            throw new GeneralSecurityException(sb2.toString());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized yh4 m57533c(String str) throws GeneralSecurityException {
        Map map;
        map = this.f59242a;
        if (!map.containsKey("AES128_GCM")) {
            throw new GeneralSecurityException("Name AES128_GCM does not exist");
        }
        return (yh4) map.get("AES128_GCM");
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m57534d(Map map) throws GeneralSecurityException {
        for (Map.Entry entry : map.entrySet()) {
            m57532b((String) entry.getKey(), (yh4) entry.getValue());
        }
    }
}
