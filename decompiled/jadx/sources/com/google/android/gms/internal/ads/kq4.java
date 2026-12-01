package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class kq4 implements ah4 {

    /* JADX INFO: renamed from: a */
    public final Map f51537a;

    static {
        new jq4().m51463a();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m51892a() {
        return this.f51537a.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kq4) {
            return this.f51537a.equals(((kq4) obj).f51537a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f51537a.hashCode();
    }

    public final String toString() {
        return this.f51537a.toString();
    }
}
