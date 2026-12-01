package p301e8;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.m */
/* JADX INFO: loaded from: classes.dex */
public final class C13306m {

    /* JADX INFO: renamed from: a */
    @SerializedName("w")
    private final String f74952a;

    /* JADX INFO: renamed from: b */
    @SerializedName("wp")
    private final String f74953b;

    /* JADX INFO: renamed from: c */
    @SerializedName("rl")
    private final Integer f74954c;

    /* JADX INFO: renamed from: d */
    @SerializedName("lg")
    private final String f74955d;

    /* JADX INFO: renamed from: a */
    public final String m71573a() {
        return this.f74955d;
    }

    /* JADX INFO: renamed from: b */
    public final String m71574b() {
        return this.f74952a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13306m)) {
            return false;
        }
        C13306m c13306m = (C13306m) obj;
        return C15526s.m79938b(this.f74952a, c13306m.f74952a) && C15526s.m79938b(this.f74953b, c13306m.f74953b) && C15526s.m79938b(this.f74954c, c13306m.f74954c) && C15526s.m79938b(this.f74955d, c13306m.f74955d);
    }

    public int hashCode() {
        int iHashCode = ((this.f74952a.hashCode() * 31) + this.f74953b.hashCode()) * 31;
        Integer num = this.f74954c;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.f74955d.hashCode();
    }

    public String toString() {
        return "SmartCwData(word=" + this.f74952a + ", wordType=" + this.f74953b + ", role=" + this.f74954c + ", language=" + this.f74955d + ')';
    }
}
