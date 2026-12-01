package cn;

import cm.EnumC2246c0;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: cn.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C2482v {

    /* JADX INFO: renamed from: a */
    public final int f11652a;

    /* JADX INFO: renamed from: b */
    public final int f11653b;

    /* JADX INFO: renamed from: c */
    public final EnumC2246c0 f11654c;

    /* JADX INFO: renamed from: d */
    public final int f11655d;

    public C2482v(int i10, int i11, EnumC2246c0 enumC2246c0, int i12) {
        enumC2246c0.getClass();
        this.f11652a = i10;
        this.f11653b = i11;
        this.f11654c = enumC2246c0;
        this.f11655d = i12;
    }

    /* JADX INFO: renamed from: a */
    public final int m10572a() {
        return this.f11655d;
    }

    /* JADX INFO: renamed from: b */
    public final int m10573b() {
        return this.f11652a;
    }

    /* JADX INFO: renamed from: c */
    public final int m10574c() {
        return this.f11653b;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC2246c0 m10575d() {
        return this.f11654c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2482v)) {
            return false;
        }
        C2482v c2482v = (C2482v) obj;
        return this.f11652a == c2482v.f11652a && this.f11653b == c2482v.f11653b && this.f11654c == c2482v.f11654c && this.f11655d == c2482v.f11655d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f11652a) * 31) + Integer.hashCode(this.f11653b)) * 31) + this.f11654c.hashCode()) * 31) + Integer.hashCode(this.f11655d);
    }

    public String toString() {
        return "BadgeFunctionItem(iconRes=" + this.f11652a + ", titleRes=" + this.f11653b + ", type=" + this.f11654c + ", chatType=" + this.f11655d + ")";
    }

    public /* synthetic */ C2482v(int i10, int i11, EnumC2246c0 enumC2246c0, int i12, int i13, C15509j c15509j) {
        this(i10, i11, enumC2246c0, (i13 & 8) != 0 ? -1 : i12);
    }
}
