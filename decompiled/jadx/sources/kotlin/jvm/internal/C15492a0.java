package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C15492a0 implements InterfaceC15503g {

    /* JADX INFO: renamed from: a */
    public final Class<?> f83321a;

    /* JADX INFO: renamed from: b */
    public final String f83322b;

    public C15492a0(Class<?> cls, String str) {
        cls.getClass();
        str.getClass();
        this.f83321a = cls;
        this.f83322b = str;
    }

    @Override // kotlin.jvm.internal.InterfaceC15503g
    /* JADX INFO: renamed from: a */
    public Class<?> mo79877a() {
        return this.f83321a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C15492a0) && C15526s.m79938b(mo79877a(), ((C15492a0) obj).mo79877a());
    }

    public int hashCode() {
        return mo79877a().hashCode();
    }

    public String toString() {
        return mo79877a() + " (Kotlin reflection is not available)";
    }
}
