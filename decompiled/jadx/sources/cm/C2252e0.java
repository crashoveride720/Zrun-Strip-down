package cm;

import androidx.databinding.C0886a;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2252e0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public final EnumC2289r f10089a;

    /* JADX INFO: renamed from: b */
    public final int f10090b;

    /* JADX INFO: renamed from: c */
    public final String f10091c;

    /* JADX INFO: renamed from: d */
    public int f10092d;

    /* JADX INFO: renamed from: e */
    public int f10093e;

    /* JADX INFO: renamed from: f */
    public float f10094f;

    /* JADX INFO: renamed from: a */
    public final int m9398a() {
        return this.f10090b;
    }

    /* JADX INFO: renamed from: b */
    public final String m9399b() {
        return this.f10091c;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC2289r m9400e() {
        return this.f10089a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2252e0)) {
            return false;
        }
        C2252e0 c2252e0 = (C2252e0) obj;
        return this.f10089a == c2252e0.f10089a && this.f10090b == c2252e0.f10090b && C15526s.m79938b(this.f10091c, c2252e0.f10091c) && this.f10092d == c2252e0.f10092d && this.f10093e == c2252e0.f10093e && Float.compare(this.f10094f, c2252e0.f10094f) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m9401f() {
        return this.f10092d;
    }

    /* JADX INFO: renamed from: g */
    public final int m9402g() {
        return this.f10093e;
    }

    /* JADX INFO: renamed from: h */
    public final float m9403h() {
        return this.f10094f;
    }

    public int hashCode() {
        return (((((((((this.f10089a.hashCode() * 31) + Integer.hashCode(this.f10090b)) * 31) + this.f10091c.hashCode()) * 31) + Integer.hashCode(this.f10092d)) * 31) + Integer.hashCode(this.f10093e)) * 31) + Float.hashCode(this.f10094f);
    }

    public String toString() {
        return "HomeGeneralModel(type=" + this.f10089a + ", icon=" + this.f10090b + ", title=" + this.f10091c + ", value1=" + this.f10092d + ", value2=" + this.f10093e + ", value3=" + this.f10094f + ")";
    }
}
