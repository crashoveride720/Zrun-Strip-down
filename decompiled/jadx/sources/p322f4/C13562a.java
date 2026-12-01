package p322f4;

import p472m3.C15870f0;
import p472m3.C15875i;

/* JADX INFO: renamed from: f4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13562a extends C15875i implements InterfaceC13568g {

    /* JADX INFO: renamed from: h */
    public final long f75989h;

    /* JADX INFO: renamed from: i */
    public final int f75990i;

    /* JADX INFO: renamed from: j */
    public final int f75991j;

    /* JADX INFO: renamed from: k */
    public final boolean f75992k;

    /* JADX INFO: renamed from: l */
    public final long f75993l;

    public C13562a(long j10, long j11, int i10, int i11, boolean z10) {
        super(j10, j11, i10, i11, z10);
        long j12 = j10;
        this.f75989h = j11;
        this.f75990i = i10;
        this.f75991j = i11;
        this.f75992k = z10;
        this.f75993l = j12 == -1 ? -1L : j12;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: c */
    public long mo72622c() {
        return this.f75993l;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: e */
    public long mo72623e(long j10) {
        return m81216g(j10);
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: h */
    public long mo72624h() {
        return this.f75989h;
    }

    /* JADX INFO: renamed from: j */
    public C13562a m72625j(long j10) {
        return new C13562a(j10, this.f75989h, this.f75990i, this.f75991j, this.f75992k);
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: m */
    public int mo72626m() {
        return this.f75990i;
    }

    public C13562a(long j10, long j11, C15870f0.a aVar, boolean z10) {
        this(j10, j11, aVar.f84239f, aVar.f84236c, z10);
    }
}
