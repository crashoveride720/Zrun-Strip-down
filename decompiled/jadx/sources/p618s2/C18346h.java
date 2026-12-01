package p618s2;

import android.os.Bundle;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C18346h {

    /* JADX INFO: renamed from: d */
    public static final String f93665d = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: e */
    public static final String f93666e = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: f */
    public static final String f93667f = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: a */
    public int f93668a;

    /* JADX INFO: renamed from: b */
    public int f93669b;

    /* JADX INFO: renamed from: c */
    public final int f93670c;

    public C18346h(int i10, int i11, int i12) {
        this.f93668a = i10;
        this.f93669b = i11;
        this.f93670c = i12;
    }

    /* JADX INFO: renamed from: a */
    public static C18346h m89034a(Bundle bundle) {
        return new C18346h(bundle.getInt(f93665d), bundle.getInt(f93666e), bundle.getInt(f93667f));
    }

    /* JADX INFO: renamed from: b */
    public Bundle m89035b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f93665d, this.f93668a);
        bundle.putInt(f93666e, this.f93669b);
        bundle.putInt(f93667f, this.f93670c);
        return bundle;
    }
}
