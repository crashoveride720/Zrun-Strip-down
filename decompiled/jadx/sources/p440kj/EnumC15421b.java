package p440kj;

/* JADX INFO: renamed from: kj.b */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC15421b {
    None(0, false, false, false, false, false),
    PullDownToRefresh(1, true, false, false, false, false),
    PullUpToLoad(2, true, false, false, false, false),
    PullDownCanceled(1, false, false, false, false, false),
    PullUpCanceled(2, false, false, false, false, false),
    ReleaseToRefresh(1, true, false, false, false, true),
    ReleaseToLoad(2, true, false, false, false, true),
    ReleaseToTwoLevel(1, true, false, false, true, true),
    TwoLevelReleased(1, false, false, false, true, false),
    RefreshReleased(1, false, false, false, false, false),
    LoadReleased(2, false, false, false, false, false),
    Refreshing(1, false, true, false, false, false),
    Loading(2, false, true, false, false, false),
    TwoLevel(1, false, true, false, true, false),
    RefreshFinish(1, false, false, true, false, false),
    LoadFinish(2, false, false, true, false, false),
    TwoLevelFinish(1, false, false, true, true, false);


    /* JADX INFO: renamed from: a */
    public final boolean f83212a;

    /* JADX INFO: renamed from: b */
    public final boolean f83213b;

    /* JADX INFO: renamed from: c */
    public final boolean f83214c;

    /* JADX INFO: renamed from: d */
    public final boolean f83215d;

    /* JADX INFO: renamed from: e */
    public final boolean f83216e;

    /* JADX INFO: renamed from: f */
    public final boolean f83217f;

    /* JADX INFO: renamed from: g */
    public final boolean f83218g;

    EnumC15421b(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f83212a = i10 == 1;
        this.f83213b = i10 == 2;
        this.f83215d = z10;
        this.f83216e = z11;
        this.f83217f = z12;
        this.f83214c = z13;
        this.f83218g = z14;
    }

    /* JADX INFO: renamed from: a */
    public EnumC15421b m79823a() {
        return (!this.f83212a || this.f83214c) ? this : values()[ordinal() + 1];
    }

    /* JADX INFO: renamed from: b */
    public EnumC15421b m79824b() {
        return (!this.f83213b || this.f83214c) ? this : values()[ordinal() - 1];
    }
}
