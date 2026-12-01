package p640tb;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15682c;
import p456ld.C15703m0;
import p603rc.C18080q;

/* JADX INFO: renamed from: tb.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C18835r extends C18818n2 {

    /* JADX INFO: renamed from: k */
    public static final InterfaceC18790i.a<C18835r> f95701k = new InterfaceC18790i.a() { // from class: tb.q
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18835r.m91512e(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    public final int f95702d;

    /* JADX INFO: renamed from: e */
    public final String f95703e;

    /* JADX INFO: renamed from: f */
    public final int f95704f;

    /* JADX INFO: renamed from: g */
    public final C18822o1 f95705g;

    /* JADX INFO: renamed from: h */
    public final int f95706h;

    /* JADX INFO: renamed from: i */
    public final C18080q f95707i;

    /* JADX INFO: renamed from: j */
    public final boolean f95708j;

    public C18835r(Bundle bundle) {
        super(bundle);
        this.f95702d = bundle.getInt(C18818n2.m91408d(1001), 2);
        this.f95703e = bundle.getString(C18818n2.m91408d(1002));
        this.f95704f = bundle.getInt(C18818n2.m91408d(1003), -1);
        this.f95705g = (C18822o1) C15682c.m80466e(C18822o1.f95596H, bundle.getBundle(C18818n2.m91408d(1004)));
        this.f95706h = bundle.getInt(C18818n2.m91408d(1005), 4);
        this.f95708j = bundle.getBoolean(C18818n2.m91408d(1006), false);
        this.f95707i = null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C18835r m91512e(Bundle bundle) {
        return new C18835r(bundle);
    }

    /* JADX INFO: renamed from: g */
    public static C18835r m91513g(Throwable th2, String str, int i10, C18822o1 c18822o1, int i11, boolean z10, int i12) {
        if (c18822o1 == null) {
            i11 = 4;
        }
        return new C18835r(1, th2, null, i12, str, i10, c18822o1, i11, z10);
    }

    /* JADX INFO: renamed from: h */
    public static C18835r m91514h(IOException iOException, int i10) {
        return new C18835r(0, iOException, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public static C18835r m91515i(RuntimeException runtimeException) {
        return m91516j(runtimeException, 1000);
    }

    /* JADX INFO: renamed from: j */
    public static C18835r m91516j(RuntimeException runtimeException, int i10) {
        return new C18835r(2, runtimeException, i10);
    }

    /* JADX INFO: renamed from: k */
    public static String m91517k(int i10, String str, String str2, int i11, C18822o1 c18822o1, int i12) {
        String string;
        if (i10 == 0) {
            string = "Source error";
        } else if (i10 != 1) {
            string = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String strValueOf = String.valueOf(c18822o1);
            String strM80607R = C15703m0.m80607R(i12);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 53 + strValueOf.length() + String.valueOf(strM80607R).length());
            sb2.append(str2);
            sb2.append(" error, index=");
            sb2.append(i11);
            sb2.append(", format=");
            sb2.append(strValueOf);
            sb2.append(", format_supported=");
            sb2.append(strM80607R);
            string = sb2.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return string;
        }
        StringBuilder sb3 = new StringBuilder(string.length() + 2 + String.valueOf(str).length());
        sb3.append(string);
        sb3.append(": ");
        sb3.append(str);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: f */
    public C18835r m91518f(C18080q c18080q) {
        return new C18835r((String) C15703m0.m80634j(getMessage()), getCause(), this.f95591a, this.f95702d, this.f95703e, this.f95704f, this.f95705g, this.f95706h, c18080q, this.f95592b, this.f95708j);
    }

    public C18835r(int i10, Throwable th2, String str, int i11, String str2, int i12, C18822o1 c18822o1, int i13, boolean z10) {
        this(m91517k(i10, str, str2, i12, c18822o1, i13), th2, i11, i10, str2, i12, c18822o1, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    public C18835r(int i10, Throwable th2, int i11) {
        this(i10, th2, null, i11, null, -1, null, 4, false);
    }

    public C18835r(String str, Throwable th2, int i10, int i11, String str2, int i12, C18822o1 c18822o1, int i13, C18080q c18080q, long j10, boolean z10) {
        super(str, th2, i10, j10);
        C15678a.m80389a(!z10 || i11 == 1);
        C15678a.m80389a(th2 != null || i11 == 3);
        this.f95702d = i11;
        this.f95703e = str2;
        this.f95704f = i12;
        this.f95705g = c18822o1;
        this.f95706h = i13;
        this.f95707i = c18080q;
        this.f95708j = z10;
    }
}
