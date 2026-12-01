package p745y2;

import java.util.Objects;
import p321f3.InterfaceC13505c0;
import p631t2.C18598a;

/* JADX INFO: renamed from: y2.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20390b3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13505c0.b f100475a;

    /* JADX INFO: renamed from: b */
    public final long f100476b;

    /* JADX INFO: renamed from: c */
    public final long f100477c;

    /* JADX INFO: renamed from: d */
    public final long f100478d;

    /* JADX INFO: renamed from: e */
    public final long f100479e;

    /* JADX INFO: renamed from: f */
    public final boolean f100480f;

    /* JADX INFO: renamed from: g */
    public final boolean f100481g;

    /* JADX INFO: renamed from: h */
    public final boolean f100482h;

    /* JADX INFO: renamed from: i */
    public final boolean f100483i;

    /* JADX INFO: renamed from: j */
    public final boolean f100484j;

    public C20390b3(InterfaceC13505c0.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        C18598a.m90012a(!z14 || z12);
        C18598a.m90012a(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        C18598a.m90012a(z15);
        this.f100475a = bVar;
        this.f100476b = j10;
        this.f100477c = j11;
        this.f100478d = j12;
        this.f100479e = j13;
        this.f100480f = z10;
        this.f100481g = z11;
        this.f100482h = z12;
        this.f100483i = z13;
        this.f100484j = z14;
    }

    /* JADX INFO: renamed from: a */
    public C20390b3 m96203a(long j10) {
        return j10 == this.f100477c ? this : new C20390b3(this.f100475a, this.f100476b, j10, this.f100478d, this.f100479e, this.f100480f, this.f100481g, this.f100482h, this.f100483i, this.f100484j);
    }

    /* JADX INFO: renamed from: b */
    public C20390b3 m96204b(long j10) {
        return j10 == this.f100476b ? this : new C20390b3(this.f100475a, j10, this.f100477c, this.f100478d, this.f100479e, this.f100480f, this.f100481g, this.f100482h, this.f100483i, this.f100484j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20390b3.class == obj.getClass()) {
            C20390b3 c20390b3 = (C20390b3) obj;
            if (this.f100476b == c20390b3.f100476b && this.f100477c == c20390b3.f100477c && this.f100478d == c20390b3.f100478d && this.f100479e == c20390b3.f100479e && this.f100480f == c20390b3.f100480f && this.f100481g == c20390b3.f100481g && this.f100482h == c20390b3.f100482h && this.f100483i == c20390b3.f100483i && this.f100484j == c20390b3.f100484j && Objects.equals(this.f100475a, c20390b3.f100475a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f100475a.hashCode()) * 31) + ((int) this.f100476b)) * 31) + ((int) this.f100477c)) * 31) + ((int) this.f100478d)) * 31) + ((int) this.f100479e)) * 31) + (this.f100480f ? 1 : 0)) * 31) + (this.f100481g ? 1 : 0)) * 31) + (this.f100482h ? 1 : 0)) * 31) + (this.f100483i ? 1 : 0)) * 31) + (this.f100484j ? 1 : 0);
    }
}
