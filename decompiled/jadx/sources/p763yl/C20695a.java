package p763yl;

import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: yl.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C20695a {

    /* JADX INFO: renamed from: a */
    public final String f101606a;

    /* JADX INFO: renamed from: b */
    public final List<C20698d> f101607b;

    /* JADX INFO: renamed from: c */
    public final String f101608c;

    public C20695a(String str, List<C20698d> list, String str2) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.f101606a = str;
        this.f101607b = list;
        this.f101608c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m97300a() {
        return this.f101606a;
    }

    /* JADX INFO: renamed from: b */
    public final List<C20698d> m97301b() {
        return this.f101607b;
    }

    /* JADX INFO: renamed from: c */
    public final String m97302c() {
        return this.f101608c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20695a)) {
            return false;
        }
        C20695a c20695a = (C20695a) obj;
        return C15526s.m79938b(this.f101606a, c20695a.f101606a) && C15526s.m79938b(this.f101607b, c20695a.f101607b) && C15526s.m79938b(this.f101608c, c20695a.f101608c);
    }

    public int hashCode() {
        return (((this.f101606a.hashCode() * 31) + this.f101607b.hashCode()) * 31) + this.f101608c.hashCode();
    }

    public String toString() {
        return "ImportedTrack(name=" + this.f101606a + ", points=" + this.f101607b + ", sourceFormat=" + this.f101608c + ")";
    }
}
