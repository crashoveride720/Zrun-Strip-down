package p004a3;

import p614rp.C18248r0;

/* JADX INFO: renamed from: a3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0092k {

    /* JADX INFO: renamed from: d */
    public static final C0092k f297d = new b().m416d();

    /* JADX INFO: renamed from: a */
    public final boolean f298a;

    /* JADX INFO: renamed from: b */
    public final boolean f299b;

    /* JADX INFO: renamed from: c */
    public final boolean f300c;

    /* JADX INFO: renamed from: a3.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public boolean f301a;

        /* JADX INFO: renamed from: b */
        public boolean f302b;

        /* JADX INFO: renamed from: c */
        public boolean f303c;

        /* JADX INFO: renamed from: d */
        public C0092k m416d() {
            if (this.f301a || !(this.f302b || this.f303c)) {
                return new C0092k(this);
            }
            C18248r0.m88772a("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }

        /* JADX INFO: renamed from: e */
        public b m417e(boolean z10) {
            this.f301a = z10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m418f(boolean z10) {
            this.f302b = z10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m419g(boolean z10) {
            this.f303c = z10;
            return this;
        }
    }

    public C0092k(b bVar) {
        this.f298a = bVar.f301a;
        this.f299b = bVar.f302b;
        this.f300c = bVar.f303c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0092k.class == obj.getClass()) {
            C0092k c0092k = (C0092k) obj;
            if (this.f298a == c0092k.f298a && this.f299b == c0092k.f299b && this.f300c == c0092k.f300c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f298a ? 1 : 0) << 2) + ((this.f299b ? 1 : 0) << 1) + (this.f300c ? 1 : 0);
    }
}
