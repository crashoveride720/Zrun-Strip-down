package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ea */
/* JADX INFO: loaded from: classes4.dex */
public final class C8923ea implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final List f46842a;

    public C8923ea(List list) {
        this.f46842a = list;
        boolean z10 = false;
        if (!list.isEmpty()) {
            long j10 = ((C8887da) list.get(0)).f45783b;
            for (int i10 = 1; i10 < list.size(); i10++) {
                if (((C8887da) list.get(i10)).f45782a < j10) {
                    z10 = true;
                    break;
                }
                j10 = ((C8887da) list.get(i10)).f45783b;
            }
        }
        g64.m49630a(!z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8923ea.class != obj.getClass()) {
            return false;
        }
        return this.f46842a.equals(((C8923ea) obj).f46842a);
    }

    public final int hashCode() {
        return this.f46842a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.f46842a.toString());
    }
}
