package p515od;

/* JADX INFO: renamed from: od.c */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC16748c {
    BANNER(0),
    INTERSTITIAL(1),
    REWARDED(2),
    REWARDED_INTERSTITIAL(3),
    NATIVE(4),
    APP_OPEN_AD(6);


    /* JADX INFO: renamed from: a */
    public final int f86998a;

    EnumC16748c(int i10) {
        this.f86998a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC16748c m83871a(int i10) {
        for (EnumC16748c enumC16748c : values()) {
            if (enumC16748c.m83872b() == i10) {
                return enumC16748c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m83872b() {
        return this.f86998a;
    }
}
