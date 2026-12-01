package p721x5;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p667up.C19142a;

/* JADX INFO: renamed from: x5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20051a implements InterfaceC20055e {

    /* JADX INFO: renamed from: c */
    public static final Set<AbstractC20051a> f99542c = new HashSet();

    /* JADX INFO: renamed from: a */
    public final String f99543a;

    /* JADX INFO: renamed from: b */
    public final String f99544b;

    /* JADX INFO: renamed from: x5.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final Set<String> f99545a = new HashSet(Arrays.asList(C20067q.m95177c().mo95166a()));
    }

    /* JADX INFO: renamed from: x5.a$b */
    public static class b extends AbstractC20051a {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: x5.a$c */
    public static class c extends AbstractC20051a {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: x5.a$d */
    public static class d extends AbstractC20051a {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: x5.a$e */
    public static class e extends AbstractC20051a {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: x5.a$f */
    public static class f extends AbstractC20051a {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: renamed from: x5.a$g */
    public static class g extends AbstractC20051a {
        public g(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: renamed from: x5.a$h */
    public static class h extends AbstractC20051a {
        public h(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: renamed from: x5.a$i */
    public static class i extends AbstractC20051a {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: b */
        public final boolean mo95161b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public AbstractC20051a(String str, String str2) {
        this.f99543a = str;
        this.f99544b = str2;
        f99542c.add(this);
    }

    /* JADX INFO: renamed from: d */
    public static Set<AbstractC20051a> m95159d() {
        return Collections.unmodifiableSet(f99542c);
    }

    @Override // p721x5.InterfaceC20055e
    /* JADX INFO: renamed from: a */
    public String mo95160a() {
        return this.f99543a;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo95161b();

    /* JADX INFO: renamed from: c */
    public boolean mo95162c() {
        return C19142a.m92621b(a.f99545a, this.f99544b);
    }

    @Override // p721x5.InterfaceC20055e
    public boolean isSupported() {
        return mo95161b() || mo95162c();
    }
}
