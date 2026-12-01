package p748y5;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: y5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C20535c {

    /* JADX INFO: renamed from: a */
    public final Set<a> f101167a = new HashSet();

    /* JADX INFO: renamed from: y5.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Uri f101168a;

        /* JADX INFO: renamed from: b */
        public final boolean f101169b;

        public a(Uri uri, boolean z10) {
            this.f101168a = uri;
            this.f101169b = z10;
        }

        /* JADX INFO: renamed from: a */
        public Uri m96927a() {
            return this.f101168a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m96928b() {
            return this.f101169b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f101169b == aVar.f101169b && this.f101168a.equals(aVar.f101168a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f101168a.hashCode() * 31) + (this.f101169b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96924a(Uri uri, boolean z10) {
        this.f101167a.add(new a(uri, z10));
    }

    /* JADX INFO: renamed from: b */
    public Set<a> m96925b() {
        return this.f101167a;
    }

    /* JADX INFO: renamed from: c */
    public int m96926c() {
        return this.f101167a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20535c.class != obj.getClass()) {
            return false;
        }
        return this.f101167a.equals(((C20535c) obj).f101167a);
    }

    public int hashCode() {
        return this.f101167a.hashCode();
    }
}
