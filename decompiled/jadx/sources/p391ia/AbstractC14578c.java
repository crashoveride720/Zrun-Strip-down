package p391ia;

import kotlin.jvm.internal.C15509j;
import p328fa.C13634a;

/* JADX INFO: renamed from: ia.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14578c {

    /* JADX INFO: renamed from: a */
    public long f79782a;

    /* JADX INFO: renamed from: b */
    public long f79783b;

    /* JADX INFO: renamed from: c */
    public long f79784c;

    public /* synthetic */ AbstractC14578c(long j10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? 500L : j10);
    }

    /* JADX INFO: renamed from: a */
    public final long m75891a() {
        return this.f79783b;
    }

    /* JADX INFO: renamed from: b */
    public final long m75892b() {
        return this.f79782a;
    }

    /* JADX INFO: renamed from: c */
    public final long m75893c() {
        return this.f79784c;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo67912d(C13634a c13634a);

    /* JADX INFO: renamed from: e */
    public final void m75894e(long j10) {
        this.f79783b = j10;
    }

    /* JADX INFO: renamed from: f */
    public final void m75895f(long j10) {
        this.f79784c = j10;
    }

    public AbstractC14578c(long j10) {
        this.f79782a = j10;
    }

    public AbstractC14578c() {
        this(0L, 1, null);
    }
}
