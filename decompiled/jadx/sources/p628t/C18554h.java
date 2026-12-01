package p628t;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p630t1.C18595i;
import p742y.C20286d0;

/* JADX INFO: renamed from: t.h */
/* JADX INFO: loaded from: classes.dex */
public class C18554h implements C18553g.a {

    /* JADX INFO: renamed from: a */
    public final DynamicRangeProfiles f94348a;

    public C18554h(Object obj) {
        this.f94348a = (DynamicRangeProfiles) obj;
    }

    /* JADX INFO: renamed from: e */
    public static Set<C20286d0> m89938e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(m89939f(it.next().longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: f */
    public static C20286d0 m89939f(long j10) {
        return (C20286d0) C18595i.m90008h(C18550d.m89927b(j10), "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    @Override // p628t.C18553g.a
    /* JADX INFO: renamed from: a */
    public DynamicRangeProfiles mo89935a() {
        return this.f94348a;
    }

    @Override // p628t.C18553g.a
    /* JADX INFO: renamed from: b */
    public Set<C20286d0> mo89936b(C20286d0 c20286d0) {
        Long lM89940d = m89940d(c20286d0);
        C18595i.m90002b(lM89940d != null, "DynamicRange is not supported: " + c20286d0);
        return m89938e(this.f94348a.getProfileCaptureRequestConstraints(lM89940d.longValue()));
    }

    @Override // p628t.C18553g.a
    /* JADX INFO: renamed from: c */
    public Set<C20286d0> mo89937c() {
        return m89938e(this.f94348a.getSupportedProfiles());
    }

    /* JADX INFO: renamed from: d */
    public final Long m89940d(C20286d0 c20286d0) {
        return C18550d.m89926a(c20286d0, this.f94348a);
    }
}
