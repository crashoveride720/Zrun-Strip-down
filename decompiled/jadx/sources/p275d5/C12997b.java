package p275d5;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: d5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12997b {

    /* JADX INFO: renamed from: a */
    public final List<C12998c> f73472a;

    public C12997b(List<C12998c> list) {
        list.getClass();
        this.f73472a = list;
    }

    /* JADX INFO: renamed from: a */
    public final List<C12998c> m70131a() {
        return this.f73472a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12997b)) {
            return false;
        }
        C12997b c12997b = (C12997b) obj;
        if (this.f73472a.size() != c12997b.f73472a.size()) {
            return false;
        }
        return C15526s.m79938b(new HashSet(this.f73472a), new HashSet(c12997b.f73472a));
    }

    public int hashCode() {
        return Objects.hash(this.f73472a);
    }

    public String toString() {
        return "Topics=" + this.f73472a;
    }
}
