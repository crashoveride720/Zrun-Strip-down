package p628t;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: renamed from: t.j */
/* JADX INFO: loaded from: classes.dex */
public final class C18556j {

    /* JADX INFO: renamed from: a */
    public final c f94351a;

    /* JADX INFO: renamed from: t.j$a */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        public final InputConfiguration f94352a;

        public a(Object obj) {
            this.f94352a = (InputConfiguration) obj;
        }

        @Override // p628t.C18556j.c
        /* JADX INFO: renamed from: a */
        public Object mo89943a() {
            return this.f94352a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f94352a, ((c) obj).mo89943a());
            }
            return false;
        }

        public int hashCode() {
            return this.f94352a.hashCode();
        }

        public String toString() {
            return this.f94352a.toString();
        }
    }

    /* JADX INFO: renamed from: t.j$b */
    public static final class b extends a {
        public b(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: renamed from: t.j$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        Object mo89943a();
    }

    public C18556j(c cVar) {
        this.f94351a = cVar;
    }

    /* JADX INFO: renamed from: b */
    public static C18556j m89941b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new C18556j(new b(obj)) : new C18556j(new a(obj));
    }

    /* JADX INFO: renamed from: a */
    public Object m89942a() {
        return this.f94351a.mo89943a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18556j) {
            return this.f94351a.equals(((C18556j) obj).f94351a);
        }
        return false;
    }

    public int hashCode() {
        return this.f94351a.hashCode();
    }

    public String toString() {
        return this.f94351a.toString();
    }
}
