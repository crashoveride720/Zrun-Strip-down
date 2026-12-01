package p301e8;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.n */
/* JADX INFO: loaded from: classes.dex */
public final class C13307n {

    /* JADX INFO: renamed from: a */
    @SerializedName("ws")
    private final List<C13309p> f74956a;

    /* JADX INFO: renamed from: a */
    public final List<C13309p> m71575a() {
        return this.f74956a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13307n) && C15526s.m79938b(this.f74956a, ((C13307n) obj).f74956a);
    }

    public int hashCode() {
        return this.f74956a.hashCode();
    }

    public String toString() {
        return "SmartRtData(wsList=" + this.f74956a + ')';
    }
}
