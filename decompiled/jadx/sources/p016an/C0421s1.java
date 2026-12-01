package p016an;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: an.s1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0421s1 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final String f1545a;

    public /* synthetic */ C0421s1(String str, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str);
    }

    /* JADX INFO: renamed from: a */
    public final String m1532a() {
        return this.f1545a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0421s1) && C15526s.m79938b(this.f1545a, ((C0421s1) obj).f1545a);
    }

    public int hashCode() {
        return this.f1545a.hashCode();
    }

    public String toString() {
        return "MenstrualCardItem(statusText=" + this.f1545a + ")";
    }

    public C0421s1(String str) {
        str.getClass();
        this.f1545a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0421s1() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
