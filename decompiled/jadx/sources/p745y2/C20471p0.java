package p745y2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.C1072a;
import java.io.IOException;
import p321f3.InterfaceC13505c0;
import p567q2.C17557e0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: y2.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20471p0 extends C17557e0 {

    /* JADX INFO: renamed from: j */
    public final int f100844j;

    /* JADX INFO: renamed from: k */
    public final String f100845k;

    /* JADX INFO: renamed from: l */
    public final int f100846l;

    /* JADX INFO: renamed from: m */
    public final C1072a f100847m;

    /* JADX INFO: renamed from: n */
    public final int f100848n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC13505c0.b f100849o;

    /* JADX INFO: renamed from: p */
    public final boolean f100850p;

    public C20471p0(String str, Throwable th2, int i10, int i11, String str2, int i12, C1072a c1072a, int i13, InterfaceC13505c0.b bVar, long j10, boolean z10) {
        super(str, th2, i10, Bundle.EMPTY, j10);
        C18598a.m90012a(!z10 || i11 == 1);
        C18598a.m90012a(th2 != null || i11 == 3);
        this.f100844j = i11;
        this.f100845k = str2;
        this.f100846l = i12;
        this.f100847m = c1072a;
        this.f100848n = i13;
        this.f100849o = bVar;
        this.f100850p = z10;
    }

    /* JADX INFO: renamed from: d */
    public static C20471p0 m96540d(Throwable th2, String str, int i10, C1072a c1072a, int i11, InterfaceC13505c0.b bVar, boolean z10, int i12) {
        if (c1072a == null) {
            i11 = 4;
        }
        return new C20471p0(1, th2, null, i12, str, i10, c1072a, i11, bVar, z10);
    }

    /* JADX INFO: renamed from: e */
    public static C20471p0 m96541e(IOException iOException, int i10) {
        return new C20471p0(0, iOException, i10);
    }

    /* JADX INFO: renamed from: f */
    public static C20471p0 m96542f(RuntimeException runtimeException, int i10) {
        return new C20471p0(2, runtimeException, i10);
    }

    /* JADX INFO: renamed from: g */
    public static String m96543g(int i10, String str, String str2, int i11, C1072a c1072a, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 != 1) {
            str3 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i11 + ", format=" + c1072a + ", format_supported=" + C18643w0.m90394W(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX INFO: renamed from: c */
    public C20471p0 m96544c(InterfaceC13505c0.b bVar) {
        return new C20471p0((String) C18643w0.m90423h(getMessage()), getCause(), this.f89436a, this.f100844j, this.f100845k, this.f100846l, this.f100847m, this.f100848n, bVar, this.f89437b, this.f100850p);
    }

    public C20471p0(int i10, Throwable th2, String str, int i11, String str2, int i12, C1072a c1072a, int i13, InterfaceC13505c0.b bVar, boolean z10) {
        this(m96543g(i10, str, str2, i12, c1072a, i13), th2, i11, i10, str2, i12, c1072a, i13, bVar, SystemClock.elapsedRealtime(), z10);
    }

    public C20471p0(int i10, Throwable th2, int i11) {
        this(i10, th2, null, i11, null, -1, null, 4, null, false);
    }
}
