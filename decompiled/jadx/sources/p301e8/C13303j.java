package p301e8;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13303j {

    /* JADX INFO: renamed from: a */
    @SerializedName("seg_id")
    private final int f74945a;

    /* JADX INFO: renamed from: b */
    @SerializedName("cn")
    private final C13305l f74946b;

    /* JADX INFO: renamed from: c */
    @SerializedName("ls")
    private final boolean f74947c;

    /* JADX INFO: renamed from: a */
    public final C13305l m71570a() {
        return this.f74946b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13303j)) {
            return false;
        }
        C13303j c13303j = (C13303j) obj;
        return this.f74945a == c13303j.f74945a && C15526s.m79938b(this.f74946b, c13303j.f74946b) && this.f74947c == c13303j.f74947c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f74945a) * 31) + this.f74946b.hashCode()) * 31;
        boolean z10 = this.f74947c;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "SmartAsrData(segId=" + this.f74945a + ", cn=" + this.f74946b + ", isFinal=" + this.f74947c + ')';
    }
}
