package nl;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C16513l {

    /* JADX INFO: renamed from: a */
    public final int f86122a;

    /* JADX INFO: renamed from: b */
    public final String f86123b;

    /* JADX INFO: renamed from: c */
    public final int f86124c;

    /* JADX INFO: renamed from: d */
    public final String f86125d;

    /* JADX INFO: renamed from: e */
    public final long f86126e;

    public C16513l(int i10, String str, int i11, String str2, long j10) {
        str.getClass();
        str2.getClass();
        this.f86122a = i10;
        this.f86123b = str;
        this.f86124c = i11;
        this.f86125d = str2;
        this.f86126e = j10;
    }

    /* JADX INFO: renamed from: a */
    public final int m83014a() {
        return this.f86122a;
    }

    /* JADX INFO: renamed from: b */
    public final long m83015b() {
        return this.f86126e;
    }

    /* JADX INFO: renamed from: c */
    public final String m83016c() {
        return this.f86123b;
    }

    /* JADX INFO: renamed from: d */
    public final int m83017d() {
        return this.f86124c;
    }

    /* JADX INFO: renamed from: e */
    public final String m83018e() {
        return this.f86125d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16513l)) {
            return false;
        }
        C16513l c16513l = (C16513l) obj;
        return this.f86122a == c16513l.f86122a && C15526s.m79938b(this.f86123b, c16513l.f86123b) && this.f86124c == c16513l.f86124c && C15526s.m79938b(this.f86125d, c16513l.f86125d) && this.f86126e == c16513l.f86126e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f86122a) * 31) + this.f86123b.hashCode()) * 31) + Integer.hashCode(this.f86124c)) * 31) + this.f86125d.hashCode()) * 31) + Long.hashCode(this.f86126e);
    }

    public String toString() {
        return "DeviceEntity(deviceType=" + this.f86122a + ", mac=" + this.f86123b + ", shapeType=" + this.f86124c + ", userId=" + this.f86125d + ", lastTime=" + this.f86126e + ")";
    }
}
