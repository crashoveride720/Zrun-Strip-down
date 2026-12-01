package p618s2;

import android.os.Bundle;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C18347i {

    /* JADX INFO: renamed from: b */
    public static final String f93671b = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: a */
    public final String f93672a;

    public C18347i(String str) {
        this.f93672a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C18347i m89036a(Bundle bundle) {
        return new C18347i((String) C18598a.m90016e(bundle.getString(f93671b)));
    }

    /* JADX INFO: renamed from: b */
    public Bundle m89037b() {
        Bundle bundle = new Bundle();
        bundle.putString(f93671b, this.f93672a);
        return bundle;
    }
}
