package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dy */
/* JADX INFO: loaded from: classes4.dex */
public final class C8910dy implements Comparator {
    public C8910dy(C8947ey c8947ey) {
        Objects.requireNonNull(c8947ey);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C9431rx c9431rx = (C9431rx) obj;
        C9431rx c9431rx2 = (C9431rx) obj2;
        if (c9431rx.m55329b() < c9431rx2.m55329b()) {
            return -1;
        }
        if (c9431rx.m55329b() > c9431rx2.m55329b()) {
            return 1;
        }
        if (c9431rx.m55328a() < c9431rx2.m55328a()) {
            return -1;
        }
        if (c9431rx.m55328a() > c9431rx2.m55328a()) {
            return 1;
        }
        float fM55331d = (c9431rx.m55331d() - c9431rx.m55329b()) * (c9431rx.m55330c() - c9431rx.m55328a());
        float fM55331d2 = (c9431rx2.m55331d() - c9431rx2.m55329b()) * (c9431rx2.m55330c() - c9431rx2.m55328a());
        if (fM55331d > fM55331d2) {
            return -1;
        }
        return fM55331d < fM55331d2 ? 1 : 0;
    }
}
