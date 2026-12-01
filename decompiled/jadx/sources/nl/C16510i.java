package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C16510i {

    /* JADX INFO: renamed from: a */
    public final int f86100a;

    /* JADX INFO: renamed from: b */
    public String f86101b;

    /* JADX INFO: renamed from: c */
    public String f86102c;

    public C16510i(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f86100a = i10;
        this.f86101b = str;
        this.f86102c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final int m82992a() {
        return this.f86100a;
    }

    /* JADX INFO: renamed from: b */
    public final String m82993b() {
        return this.f86101b;
    }

    /* JADX INFO: renamed from: c */
    public final String m82994c() {
        return this.f86102c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16510i)) {
            return false;
        }
        C16510i c16510i = (C16510i) obj;
        return this.f86100a == c16510i.f86100a && C15526s.m79938b(this.f86101b, c16510i.f86101b) && C15526s.m79938b(this.f86102c, c16510i.f86102c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f86100a) * 31) + this.f86101b.hashCode()) * 31) + this.f86102c.hashCode();
    }

    public String toString() {
        return "ContactEntity(id=" + this.f86100a + ", name=" + this.f86101b + ", phone=" + this.f86102c + ")";
    }

    public /* synthetic */ C16510i(int i10, String str, String str2, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, str, str2);
    }
}
