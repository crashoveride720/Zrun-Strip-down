package p680vd;

import ae.C0186f;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.ak0;
import com.google.android.gms.internal.ads.l90;
import com.google.android.gms.internal.ads.n90;
import com.google.android.gms.internal.ads.qn0;
import java.util.Random;

/* JADX INFO: renamed from: vd.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C19466x {

    /* JADX INFO: renamed from: g */
    public static final C19466x f97904g = new C19466x();

    /* JADX INFO: renamed from: a */
    public final C0186f f97905a;

    /* JADX INFO: renamed from: b */
    public final C19454v f97906b;

    /* JADX INFO: renamed from: c */
    public boolean f97907c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f97908d;

    /* JADX INFO: renamed from: e */
    public final Random f97909e;

    /* JADX INFO: renamed from: f */
    public final String f97910f;

    public C19466x() {
        C0186f c0186f = new C0186f();
        C19454v c19454v = new C19454v(new C19435r4(), new C19423p4(), new C19464w3(), new l90(), new qn0(), new ak0(), new n90(), new C19441s4());
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(0, ModuleDescriptor.MODULE_VERSION, true);
        Random random = new Random();
        String strM863u = C0186f.m863u();
        this.f97905a = c0186f;
        this.f97906b = c19454v;
        this.f97907c = false;
        this.f97908d = versionInfoParcel;
        this.f97909e = random;
        this.f97910f = strM863u;
    }

    /* JADX INFO: renamed from: a */
    public static C0186f m93622a() {
        return f97904g.f97905a;
    }

    /* JADX INFO: renamed from: b */
    public static C19454v m93623b() {
        return f97904g.f97906b;
    }

    /* JADX INFO: renamed from: c */
    public static void m93624c() {
        f97904g.f97907c = false;
    }

    /* JADX INFO: renamed from: d */
    public static void m93625d() {
        f97904g.f97907c = true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m93626e() {
        return f97904g.f97907c;
    }

    /* JADX INFO: renamed from: f */
    public static String m93627f() {
        return f97904g.f97910f;
    }

    /* JADX INFO: renamed from: g */
    public static VersionInfoParcel m93628g() {
        return f97904g.f97908d;
    }

    /* JADX INFO: renamed from: h */
    public static Random m93629h() {
        return f97904g.f97909e;
    }
}
