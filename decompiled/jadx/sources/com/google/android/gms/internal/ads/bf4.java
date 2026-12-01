package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bf4 implements Comparable {

    /* JADX INFO: renamed from: b */
    public long f44440b = -9223372036854775807L;

    /* JADX INFO: renamed from: a */
    public final List f44439a = new ArrayList();

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f44440b, ((bf4) obj).f44440b);
    }
}
