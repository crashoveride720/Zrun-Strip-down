package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class vg3 {

    /* JADX INFO: renamed from: c */
    public static final Map f58474c = new HashMap();

    /* JADX INFO: renamed from: d */
    public static volatile vg3 f58475d;

    /* JADX INFO: renamed from: a */
    public final Context f58476a;

    /* JADX INFO: renamed from: b */
    public volatile List f58477b;

    public vg3(Context context) {
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        this.f58476a = applicationContext;
        f58474c.put("FireTVFOSDAT", ch3.m47779a(applicationContext));
    }

    /* JADX INFO: renamed from: a */
    public static vg3 m56966a(Context context) {
        if (f58475d == null) {
            synchronized (vg3.class) {
                try {
                    if (f58475d == null) {
                        f58475d = new vg3(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f58475d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56967b() {
        return m56969d().size() > 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56968c(String str) {
        ch3 ch3Var = (ch3) f58474c.get(str);
        if (ch3Var != null) {
            return ch3Var.m47780b();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final List m56969d() {
        ug3 ug3VarM57401a;
        if (this.f58477b != null) {
            return this.f58477b;
        }
        synchronized (this) {
            if (this.f58477b != null) {
                return this.f58477b;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : f58474c.entrySet()) {
                    if (((ch3) entry.getValue()).m47780b() && (ug3VarM57401a = wg3.m57401a((String) entry.getKey(), this.f58476a)) != null) {
                        arrayList.add(ug3VarM57401a);
                    }
                }
                this.f58477b = arrayList;
                return this.f58477b;
            } catch (Exception e10) {
                pi3.m54286a("Error getting supported attestation mechanisms", e10);
                this.f58477b = new ArrayList();
                return this.f58477b;
            }
        }
    }
}
