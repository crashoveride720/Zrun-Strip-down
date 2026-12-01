package p618s2;

import android.os.Bundle;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18344f {

    /* JADX INFO: renamed from: c */
    public static final String f93661c = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: d */
    public static final String f93662d = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: a */
    public final String f93663a;

    /* JADX INFO: renamed from: b */
    public final int f93664b;

    public C18344f(String str, int i10) {
        this.f93663a = str;
        this.f93664b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C18344f m89029a(Bundle bundle) {
        return new C18344f((String) C18598a.m90016e(bundle.getString(f93661c)), bundle.getInt(f93662d));
    }

    /* JADX INFO: renamed from: b */
    public Bundle m89030b() {
        Bundle bundle = new Bundle();
        bundle.putString(f93661c, this.f93663a);
        bundle.putInt(f93662d, this.f93664b);
        return bundle;
    }
}
