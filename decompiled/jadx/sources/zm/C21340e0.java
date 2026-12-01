package zm;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: zm.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21340e0 {

    /* JADX INFO: renamed from: a */
    public final boolean f103313a;

    /* JADX INFO: renamed from: b */
    public final boolean f103314b;

    /* JADX INFO: renamed from: c */
    public final int f103315c;

    /* JADX INFO: renamed from: d */
    public final int f103316d;

    /* JADX INFO: renamed from: e */
    public final int f103317e;

    /* JADX INFO: renamed from: f */
    public final int f103318f;

    /* JADX INFO: renamed from: g */
    public final int f103319g;

    /* JADX INFO: renamed from: h */
    public final int f103320h;

    /* JADX INFO: renamed from: i */
    public final int f103321i;

    /* JADX INFO: renamed from: j */
    public final int f103322j;

    /* JADX INFO: renamed from: k */
    public final int f103323k;

    public /* synthetic */ C21340e0(boolean z10, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, C15509j c15509j) {
        this((i19 & 1) != 0 ? false : z10, (i19 & 2) != 0 ? false : z11, (i19 & 4) != 0 ? 5 : i10, (i19 & 8) != 0 ? 28 : i11, (i19 & 16) != 0 ? 1970 : i12, (i19 & 32) != 0 ? 1 : i13, (i19 & 64) != 0 ? 1 : i14, (i19 & 128) != 0 ? 0 : i15, (i19 & 256) != 0 ? 0 : i16, (i19 & 512) != 0 ? 0 : i17, (i19 & 1024) != 0 ? 0 : i18);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C21340e0 m99448b(C21340e0 c21340e0, boolean z10, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            z10 = c21340e0.f103313a;
        }
        if ((i19 & 2) != 0) {
            z11 = c21340e0.f103314b;
        }
        if ((i19 & 4) != 0) {
            i10 = c21340e0.f103315c;
        }
        if ((i19 & 8) != 0) {
            i11 = c21340e0.f103316d;
        }
        if ((i19 & 16) != 0) {
            i12 = c21340e0.f103317e;
        }
        if ((i19 & 32) != 0) {
            i13 = c21340e0.f103318f;
        }
        if ((i19 & 64) != 0) {
            i14 = c21340e0.f103319g;
        }
        if ((i19 & 128) != 0) {
            i15 = c21340e0.f103320h;
        }
        if ((i19 & 256) != 0) {
            i16 = c21340e0.f103321i;
        }
        if ((i19 & 512) != 0) {
            i17 = c21340e0.f103322j;
        }
        if ((i19 & 1024) != 0) {
            i18 = c21340e0.f103323k;
        }
        int i20 = i17;
        int i21 = i18;
        int i22 = i15;
        int i23 = i16;
        int i24 = i13;
        int i25 = i14;
        int i26 = i12;
        int i27 = i10;
        return c21340e0.m99449a(z10, z11, i27, i11, i26, i24, i25, i22, i23, i20, i21);
    }

    /* JADX INFO: renamed from: a */
    public final C21340e0 m99449a(boolean z10, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        return new C21340e0(z10, z11, i10, i11, i12, i13, i14, i15, i16, i17, i18);
    }

    /* JADX INFO: renamed from: c */
    public final int m99450c() {
        return this.f103316d;
    }

    /* JADX INFO: renamed from: d */
    public final int m99451d() {
        return this.f103319g;
    }

    /* JADX INFO: renamed from: e */
    public final int m99452e() {
        return this.f103318f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21340e0)) {
            return false;
        }
        C21340e0 c21340e0 = (C21340e0) obj;
        return this.f103313a == c21340e0.f103313a && this.f103314b == c21340e0.f103314b && this.f103315c == c21340e0.f103315c && this.f103316d == c21340e0.f103316d && this.f103317e == c21340e0.f103317e && this.f103318f == c21340e0.f103318f && this.f103319g == c21340e0.f103319g && this.f103320h == c21340e0.f103320h && this.f103321i == c21340e0.f103321i && this.f103322j == c21340e0.f103322j && this.f103323k == c21340e0.f103323k;
    }

    /* JADX INFO: renamed from: f */
    public final int m99453f() {
        return this.f103317e;
    }

    /* JADX INFO: renamed from: g */
    public final int m99454g() {
        return this.f103321i;
    }

    /* JADX INFO: renamed from: h */
    public final int m99455h() {
        return this.f103315c;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.f103313a) * 31) + Boolean.hashCode(this.f103314b)) * 31) + Integer.hashCode(this.f103315c)) * 31) + Integer.hashCode(this.f103316d)) * 31) + Integer.hashCode(this.f103317e)) * 31) + Integer.hashCode(this.f103318f)) * 31) + Integer.hashCode(this.f103319g)) * 31) + Integer.hashCode(this.f103320h)) * 31) + Integer.hashCode(this.f103321i)) * 31) + Integer.hashCode(this.f103322j)) * 31) + Integer.hashCode(this.f103323k);
    }

    /* JADX INFO: renamed from: i */
    public final int m99456i() {
        return this.f103320h;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m99457j() {
        return this.f103313a;
    }

    /* JADX INFO: renamed from: k */
    public final int m99458k() {
        return this.f103322j;
    }

    /* JADX INFO: renamed from: l */
    public final int m99459l() {
        return this.f103323k;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m99460m() {
        return this.f103314b;
    }

    public String toString() {
        return "MenstruationSettingsState(periodSwitch=" + this.f103313a + ", reminderSwitch=" + this.f103314b + ", periodLength=" + this.f103315c + ", cycleLength=" + this.f103316d + ", lastYear=" + this.f103317e + ", lastMonth=" + this.f103318f + ", lastDay=" + this.f103319g + ", periodRemindDay=" + this.f103320h + ", ovulationRemindDay=" + this.f103321i + ", remindHour=" + this.f103322j + ", remindMinute=" + this.f103323k + ")";
    }

    public C21340e0(boolean z10, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f103313a = z10;
        this.f103314b = z11;
        this.f103315c = i10;
        this.f103316d = i11;
        this.f103317e = i12;
        this.f103318f = i13;
        this.f103319g = i14;
        this.f103320h = i15;
        this.f103321i = i16;
        this.f103322j = i17;
        this.f103323k = i18;
    }

    public C21340e0() {
        this(false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, null);
    }
}
