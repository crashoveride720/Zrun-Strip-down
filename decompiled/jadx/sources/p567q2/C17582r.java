package p567q2;

import androidx.media3.common.C1072a;
import p631t2.C18598a;

/* JADX INFO: renamed from: q2.r */
/* JADX INFO: loaded from: classes.dex */
public class C17582r {

    /* JADX INFO: renamed from: a */
    public final C1072a f89704a;

    /* JADX INFO: renamed from: b */
    public final long f89705b;

    public C17582r(C1072a c1072a, long j10) {
        C18598a.m90013b(c1072a.f4677E != null, "format colorInfo must be set");
        C18598a.m90013b(c1072a.f4711v > 0, "format width must be positive, but is: " + c1072a.f4711v);
        C18598a.m90013b(c1072a.f4712w > 0, "format height must be positive, but is: " + c1072a.f4712w);
        this.f89704a = c1072a;
        this.f89705b = j10;
    }
}
