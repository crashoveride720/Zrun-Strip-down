package p275d5;

import kotlin.jvm.internal.C15526s;
import p614rp.C18248r0;

/* JADX INFO: renamed from: d5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12996a {

    /* JADX INFO: renamed from: a */
    public final String f73468a;

    /* JADX INFO: renamed from: b */
    public final boolean f73469b;

    /* JADX INFO: renamed from: d5.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f73470a = "";

        /* JADX INFO: renamed from: b */
        public boolean f73471b = true;

        /* JADX INFO: renamed from: a */
        public final C12996a m70128a() {
            if (this.f73470a.length() > 0) {
                return new C12996a(this.f73470a, this.f73471b);
            }
            C18248r0.m88772a("adsSdkName must be set");
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final a m70129b(String str) {
            str.getClass();
            this.f73470a = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m70130c(boolean z10) {
            this.f73471b = z10;
            return this;
        }
    }

    public C12996a(String str, boolean z10) {
        str.getClass();
        this.f73468a = str;
        this.f73469b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m70126a() {
        return this.f73468a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m70127b() {
        return this.f73469b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12996a)) {
            return false;
        }
        C12996a c12996a = (C12996a) obj;
        return C15526s.m79938b(this.f73468a, c12996a.f73468a) && this.f73469b == c12996a.f73469b;
    }

    public int hashCode() {
        return (this.f73468a.hashCode() * 31) + Boolean.hashCode(this.f73469b);
    }

    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.f73468a + ", shouldRecordObservation=" + this.f73469b;
    }
}
