package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;
import p566q1.C17541k;

/* JADX INFO: renamed from: androidx.appcompat.app.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0525t {
    /* JADX INFO: renamed from: a */
    public static C17541k m2021a(C17541k c17541k, C17541k c17541k2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < c17541k.m85589f() + c17541k2.m85589f()) {
            Locale localeM85587c = i10 < c17541k.m85589f() ? c17541k.m85587c(i10) : c17541k2.m85587c(i10 - c17541k.m85589f());
            if (localeM85587c != null) {
                linkedHashSet.add(localeM85587c);
            }
            i10++;
        }
        return C17541k.m85583a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: renamed from: b */
    public static C17541k m2022b(C17541k c17541k, C17541k c17541k2) {
        return (c17541k == null || c17541k.m85588e()) ? C17541k.m85585d() : m2021a(c17541k, c17541k2);
    }
}
