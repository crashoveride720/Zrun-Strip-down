package p301e8;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13295b {

    /* JADX INFO: renamed from: a */
    public final C13298e f74926a;

    public /* synthetic */ C13295b(C13298e c13298e, C13299f c13299f, C13296c c13296c, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? new C13298e(null, null, null, 7, null) : c13298e, (i10 & 2) != 0 ? null : c13299f, (i10 & 4) != 0 ? null : c13296c);
    }

    /* JADX INFO: renamed from: a */
    public final C13298e m71566a() {
        return this.f74926a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13295b) && C15526s.m79938b(this.f74926a, ((C13295b) obj).f74926a) && C15526s.m79938b(null, null) && C15526s.m79938b(null, null);
    }

    public int hashCode() {
        C13298e c13298e = this.f74926a;
        return (c13298e == null ? 0 : c13298e.hashCode()) * 961;
    }

    public String toString() {
        return "SimultaneousInterpretationBody(parameter=" + this.f74926a + ", payload=null, header=null)";
    }

    public C13295b(C13298e c13298e, C13299f c13299f, C13296c c13296c) {
        this.f74926a = c13298e;
    }
}
