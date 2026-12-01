package p301e8;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.l */
/* JADX INFO: loaded from: classes.dex */
public final class C13305l {

    /* JADX INFO: renamed from: a */
    @SerializedName("st")
    private final C13308o f74951a;

    /* JADX INFO: renamed from: a */
    public final C13308o m71572a() {
        return this.f74951a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13305l) && C15526s.m79938b(this.f74951a, ((C13305l) obj).f74951a);
    }

    public int hashCode() {
        return this.f74951a.hashCode();
    }

    public String toString() {
        return "SmartCnData(st=" + this.f74951a + ')';
    }
}
