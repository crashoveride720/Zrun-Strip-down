package p748y5;

import androidx.work.C1285b;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: renamed from: y5.r */
/* JADX INFO: loaded from: classes.dex */
public final class C20550r {

    /* JADX INFO: renamed from: a */
    public UUID f101195a;

    /* JADX INFO: renamed from: b */
    public a f101196b;

    /* JADX INFO: renamed from: c */
    public C1285b f101197c;

    /* JADX INFO: renamed from: d */
    public Set<String> f101198d;

    /* JADX INFO: renamed from: e */
    public C1285b f101199e;

    /* JADX INFO: renamed from: f */
    public int f101200f;

    /* JADX INFO: renamed from: y5.r$a */
    public enum a {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        /* JADX INFO: renamed from: a */
        public boolean m96952a() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public C20550r(UUID uuid, a aVar, C1285b c1285b, List<String> list, C1285b c1285b2, int i10) {
        this.f101195a = uuid;
        this.f101196b = aVar;
        this.f101197c = c1285b;
        this.f101198d = new HashSet(list);
        this.f101199e = c1285b2;
        this.f101200f = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20550r.class != obj.getClass()) {
            return false;
        }
        C20550r c20550r = (C20550r) obj;
        if (this.f101200f == c20550r.f101200f && this.f101195a.equals(c20550r.f101195a) && this.f101196b == c20550r.f101196b && this.f101197c.equals(c20550r.f101197c) && this.f101198d.equals(c20550r.f101198d)) {
            return this.f101199e.equals(c20550r.f101199e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f101195a.hashCode() * 31) + this.f101196b.hashCode()) * 31) + this.f101197c.hashCode()) * 31) + this.f101198d.hashCode()) * 31) + this.f101199e.hashCode()) * 31) + this.f101200f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f101195a + "', mState=" + this.f101196b + ", mOutputData=" + this.f101197c + ", mTags=" + this.f101198d + ", mProgress=" + this.f101199e + '}';
    }
}
