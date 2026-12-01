package p022b0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: b0.e2 */
/* JADX INFO: loaded from: classes.dex */
public class C1361e2 {

    /* JADX INFO: renamed from: a */
    public final boolean f6288a;

    /* JADX INFO: renamed from: b */
    public final Set<Class<? extends InterfaceC1356d2>> f6289b;

    /* JADX INFO: renamed from: c */
    public final Set<Class<? extends InterfaceC1356d2>> f6290c;

    /* JADX INFO: renamed from: b0.e2$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f6291a = true;

        /* JADX INFO: renamed from: b */
        public Set<Class<? extends InterfaceC1356d2>> f6292b;

        /* JADX INFO: renamed from: c */
        public Set<Class<? extends InterfaceC1356d2>> f6293c;

        /* JADX INFO: renamed from: a */
        public C1361e2 m7269a() {
            return new C1361e2(this.f6291a, this.f6292b, this.f6293c);
        }

        /* JADX INFO: renamed from: b */
        public b m7270b(Set<Class<? extends InterfaceC1356d2>> set) {
            this.f6293c = new HashSet(set);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m7271c(Set<Class<? extends InterfaceC1356d2>> set) {
            this.f6292b = new HashSet(set);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m7272d(boolean z10) {
            this.f6291a = z10;
            return this;
        }
    }

    public C1361e2(boolean z10, Set<Class<? extends InterfaceC1356d2>> set, Set<Class<? extends InterfaceC1356d2>> set2) {
        this.f6288a = z10;
        this.f6289b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f6290c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }

    /* JADX INFO: renamed from: b */
    public static C1361e2 m7267b() {
        return new b().m7272d(true).m7269a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m7268a(Class<? extends InterfaceC1356d2> cls, boolean z10) {
        if (this.f6289b.contains(cls)) {
            return true;
        }
        return !this.f6290c.contains(cls) && this.f6288a && z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1361e2)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1361e2 c1361e2 = (C1361e2) obj;
        return this.f6288a == c1361e2.f6288a && Objects.equals(this.f6289b, c1361e2.f6289b) && Objects.equals(this.f6290c, c1361e2.f6290c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f6288a), this.f6289b, this.f6290c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f6288a + ", forceEnabledQuirks=" + this.f6289b + ", forceDisabledQuirks=" + this.f6290c + '}';
    }
}
