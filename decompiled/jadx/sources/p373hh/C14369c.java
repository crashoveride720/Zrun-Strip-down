package p373hh;

import p580qg.C17685t;

/* JADX INFO: renamed from: hh.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C14369c {

    /* JADX INFO: renamed from: a */
    public final int f79055a;

    /* JADX INFO: renamed from: b */
    public final int[] f79056b;

    /* JADX INFO: renamed from: c */
    public final C17685t[] f79057c;

    public C14369c(int i10, int[] iArr, int i11, int i12, int i13) {
        this.f79055a = i10;
        this.f79056b = iArr;
        float f10 = i11;
        float f11 = i13;
        this.f79057c = new C17685t[]{new C17685t(f10, f11), new C17685t(i12, f11)};
    }

    /* JADX INFO: renamed from: a */
    public C17685t[] m75137a() {
        return this.f79057c;
    }

    /* JADX INFO: renamed from: b */
    public int[] m75138b() {
        return this.f79056b;
    }

    /* JADX INFO: renamed from: c */
    public int m75139c() {
        return this.f79055a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C14369c) && this.f79055a == ((C14369c) obj).f79055a;
    }

    public int hashCode() {
        return this.f79055a;
    }
}
