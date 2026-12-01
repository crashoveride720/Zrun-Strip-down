package p284df;

import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.internal.C10257a;

/* JADX INFO: renamed from: df.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C13075e {

    /* JADX INFO: renamed from: a */
    public static final C8623a.g<C10257a> f73726a;

    /* JADX INFO: renamed from: b */
    public static final C8623a.g<C10257a> f73727b;

    /* JADX INFO: renamed from: c */
    public static final C8623a.a<C10257a, C13071a> f73728c;

    /* JADX INFO: renamed from: d */
    public static final C8623a.a<C10257a, C13074d> f73729d;

    /* JADX INFO: renamed from: e */
    public static final Scope f73730e;

    /* JADX INFO: renamed from: f */
    public static final Scope f73731f;

    /* JADX INFO: renamed from: g */
    public static final C8623a<C13071a> f73732g;

    /* JADX INFO: renamed from: h */
    public static final C8623a<C13074d> f73733h;

    static {
        C8623a.g<C10257a> gVar = new C8623a.g<>();
        f73726a = gVar;
        C8623a.g<C10257a> gVar2 = new C8623a.g<>();
        f73727b = gVar2;
        C13072b c13072b = new C13072b();
        f73728c = c13072b;
        C13073c c13073c = new C13073c();
        f73729d = c13073c;
        f73730e = new Scope("profile");
        f73731f = new Scope("email");
        f73732g = new C8623a<>("SignIn.API", c13072b, gVar);
        f73733h = new C8623a<>("SignIn.INTERNAL_API", c13073c, gVar2);
    }
}
