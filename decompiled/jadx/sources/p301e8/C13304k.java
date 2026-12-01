package p301e8;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13304k {

    /* JADX INFO: renamed from: a */
    @SerializedName("msg_type")
    private final String f74948a;

    /* JADX INFO: renamed from: b */
    @SerializedName("res_type")
    private final String f74949b;

    /* JADX INFO: renamed from: c */
    @SerializedName("data")
    private final C13303j f74950c;

    /* JADX INFO: renamed from: a */
    public final C13303j m71571a() {
        return this.f74950c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13304k)) {
            return false;
        }
        C13304k c13304k = (C13304k) obj;
        return C15526s.m79938b(this.f74948a, c13304k.f74948a) && C15526s.m79938b(this.f74949b, c13304k.f74949b) && C15526s.m79938b(this.f74950c, c13304k.f74950c);
    }

    public int hashCode() {
        return (((this.f74948a.hashCode() * 31) + this.f74949b.hashCode()) * 31) + this.f74950c.hashCode();
    }

    public String toString() {
        return "SmartAsrResponse(msgType=" + this.f74948a + ", resType=" + this.f74949b + ", data=" + this.f74950c + ')';
    }
}
