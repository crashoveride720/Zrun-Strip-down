package p301e8;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.p */
/* JADX INFO: loaded from: classes.dex */
public final class C13309p {

    /* JADX INFO: renamed from: a */
    @SerializedName("cw")
    private final List<C13306m> f74961a;

    /* JADX INFO: renamed from: b */
    @SerializedName("wb")
    private final int f74962b;

    /* JADX INFO: renamed from: c */
    @SerializedName("we")
    private final int f74963c;

    /* JADX INFO: renamed from: a */
    public final List<C13306m> m71578a() {
        return this.f74961a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13309p)) {
            return false;
        }
        C13309p c13309p = (C13309p) obj;
        return C15526s.m79938b(this.f74961a, c13309p.f74961a) && this.f74962b == c13309p.f74962b && this.f74963c == c13309p.f74963c;
    }

    public int hashCode() {
        return (((this.f74961a.hashCode() * 31) + Integer.hashCode(this.f74962b)) * 31) + Integer.hashCode(this.f74963c);
    }

    public String toString() {
        return "SmartWsData(cwList=" + this.f74961a + ", wordBeginTime=" + this.f74962b + ", wordEndTime=" + this.f74963c + ')';
    }
}
