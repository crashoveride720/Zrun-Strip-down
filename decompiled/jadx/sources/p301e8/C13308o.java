package p301e8;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.o */
/* JADX INFO: loaded from: classes.dex */
public final class C13308o {

    /* JADX INFO: renamed from: a */
    @SerializedName("rt")
    private final List<C13307n> f74957a;

    /* JADX INFO: renamed from: b */
    @SerializedName("bg")
    private final int f74958b;

    /* JADX INFO: renamed from: c */
    @SerializedName("type")
    private final String f74959c;

    /* JADX INFO: renamed from: d */
    @SerializedName("ed")
    private final int f74960d;

    /* JADX INFO: renamed from: a */
    public final String m71576a() {
        return this.f74959c;
    }

    /* JADX INFO: renamed from: b */
    public final List<C13307n> m71577b() {
        return this.f74957a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13308o)) {
            return false;
        }
        C13308o c13308o = (C13308o) obj;
        return C15526s.m79938b(this.f74957a, c13308o.f74957a) && this.f74958b == c13308o.f74958b && C15526s.m79938b(this.f74959c, c13308o.f74959c) && this.f74960d == c13308o.f74960d;
    }

    public int hashCode() {
        return (((((this.f74957a.hashCode() * 31) + Integer.hashCode(this.f74958b)) * 31) + this.f74959c.hashCode()) * 31) + Integer.hashCode(this.f74960d);
    }

    public String toString() {
        return "SmartStData(rtList=" + this.f74957a + ", beginTime=" + this.f74958b + ", resultType=" + this.f74959c + ", endTime=" + this.f74960d + ')';
    }
}
