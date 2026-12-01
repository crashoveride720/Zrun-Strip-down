package p736xk;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;

/* JADX INFO: renamed from: xk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C20204c {

    /* JADX INFO: renamed from: d */
    public static final a f99965d = new a(null);

    /* JADX INFO: renamed from: a */
    public final long f99966a;

    /* JADX INFO: renamed from: b */
    public final long f99967b;

    /* JADX INFO: renamed from: c */
    public final long f99968c;

    public C20204c(long j10, long j11, long j12) {
        this.f99966a = j10;
        this.f99967b = j11;
        this.f99968c = j12;
    }

    /* JADX INFO: renamed from: a */
    public final String m95537a(long j10) {
        long j11 = 1000;
        long j12 = j10 / j11;
        long j13 = j10 % j11;
        long j14 = 3600;
        long j15 = j12 / j14;
        long j16 = 60;
        long j17 = (j12 % j14) / j16;
        long j18 = j12 % j16;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(j15), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j13)}, 4));
    }

    /* JADX INFO: renamed from: b */
    public final long m95538b() {
        return this.f99968c - this.f99967b;
    }

    /* JADX INFO: renamed from: c */
    public final long m95539c() {
        return this.f99968c;
    }

    /* JADX INFO: renamed from: d */
    public final String m95540d() {
        return m95537a(this.f99967b);
    }

    /* JADX INFO: renamed from: e */
    public final long m95541e() {
        return this.f99967b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20204c)) {
            return false;
        }
        C20204c c20204c = (C20204c) obj;
        return this.f99966a == c20204c.f99966a && this.f99967b == c20204c.f99967b && this.f99968c == c20204c.f99968c;
    }

    /* JADX INFO: renamed from: f */
    public final long m95542f() {
        return this.f99966a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m95543g() {
        long j10 = this.f99967b;
        long j11 = this.f99968c;
        return j10 < j11 && j11 <= this.f99966a && j10 >= 0 && m95538b() >= 1000;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f99966a) * 31) + Long.hashCode(this.f99967b)) * 31) + Long.hashCode(this.f99968c);
    }

    public String toString() {
        return "TimeRange(totalDuration=" + this.f99966a + ", startTime=" + this.f99967b + ", endTime=" + this.f99968c + ")";
    }

    /* JADX INFO: renamed from: xk.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
