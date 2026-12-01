package cm;

import android.support.v4.media.session.PlaybackStateCompat;
import ao.C1301a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;
import p687vo.C19606c0;
import p765yn.C20771a0;
import p765yn.C20804s;

/* JADX INFO: renamed from: cm.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2279n0 {

    /* JADX INFO: renamed from: f */
    public static final a f10224f = new a(null);

    /* JADX INFO: renamed from: a */
    public final File f10225a;

    /* JADX INFO: renamed from: b */
    public final String f10226b;

    /* JADX INFO: renamed from: c */
    public final long f10227c;

    /* JADX INFO: renamed from: d */
    public final long f10228d;

    /* JADX INFO: renamed from: e */
    public final EnumC2282o0 f10229e;

    /* JADX INFO: renamed from: cm.n0$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10230a;

        static {
            int[] iArr = new int[EnumC2282o0.values().length];
            try {
                iArr[EnumC2282o0.CRASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2282o0.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10230a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2279n0(File file, String str, long j10, long j11, EnumC2282o0 enumC2282o0, int i10, C15509j c15509j) {
        String name;
        EnumC2282o0 enumC2282o0M9527b;
        if ((i10 & 2) != 0) {
            name = file.getName();
            name.getClass();
        } else {
            name = str;
        }
        long length = (i10 & 4) != 0 ? file.length() : j10;
        long jLastModified = (i10 & 8) != 0 ? file.lastModified() : j11;
        if ((i10 & 16) != 0) {
            a aVar = f10224f;
            String name2 = file.getName();
            name2.getClass();
            enumC2282o0M9527b = aVar.m9527b(name2);
        } else {
            enumC2282o0M9527b = enumC2282o0;
        }
        this(file, name, length, jLastModified, enumC2282o0M9527b);
    }

    /* JADX INFO: renamed from: a */
    public final File m9519a() {
        return this.f10225a;
    }

    /* JADX INFO: renamed from: b */
    public final String m9520b() {
        long j10 = this.f10227c;
        if (j10 < 1024) {
            return j10 + "B";
        }
        if (j10 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return (j10 / ((long) 1024)) + "KB";
        }
        long j11 = 1024;
        return ((j10 / j11) / j11) + "MB";
    }

    /* JADX INFO: renamed from: c */
    public final String m9521c() {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(this.f10228d));
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: d */
    public final long m9522d() {
        return this.f10228d;
    }

    /* JADX INFO: renamed from: e */
    public final String m9523e() {
        return this.f10226b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2279n0)) {
            return false;
        }
        C2279n0 c2279n0 = (C2279n0) obj;
        return C15526s.m79938b(this.f10225a, c2279n0.f10225a) && C15526s.m79938b(this.f10226b, c2279n0.f10226b) && this.f10227c == c2279n0.f10227c && this.f10228d == c2279n0.f10228d && this.f10229e == c2279n0.f10229e;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC2282o0 m9524f() {
        return this.f10229e;
    }

    /* JADX INFO: renamed from: g */
    public final String m9525g() {
        int i10 = b.f10230a[this.f10229e.ordinal()];
        if (i10 == 1) {
            return "崩溃日志";
        }
        if (i10 == 2) {
            return "普通日志";
        }
        C16666h.m83504a();
        return null;
    }

    public int hashCode() {
        return (((((((this.f10225a.hashCode() * 31) + this.f10226b.hashCode()) * 31) + Long.hashCode(this.f10227c)) * 31) + Long.hashCode(this.f10228d)) * 31) + this.f10229e.hashCode();
    }

    public String toString() {
        return "LogFileInfo(file=" + this.f10225a + ", name=" + this.f10226b + ", size=" + this.f10227c + ", lastModified=" + this.f10228d + ", type=" + this.f10229e + ")";
    }

    /* JADX INFO: renamed from: cm.n0$a */
    public static final class a {

        /* JADX INFO: renamed from: cm.n0$a$a, reason: collision with other inner class name */
        public static final class C21458a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return C1301a.m6936a(Long.valueOf(((C2279n0) t11).m9522d()), Long.valueOf(((C2279n0) t10).m9522d()));
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final EnumC2282o0 m9527b(String str) {
            if (C19606c0.m93828U(str, "crash_", false, 2, null)) {
                return EnumC2282o0.CRASH;
            }
            if (!C19606c0.m93828U(str, "app_", false, 2, null) && C19606c0.m93828U(str, "log_", false, 2, null)) {
                return EnumC2282o0.NORMAL;
            }
            return EnumC2282o0.NORMAL;
        }

        /* JADX INFO: renamed from: c */
        public final List<C2279n0> m9528c(List<? extends File> list) {
            list.getClass();
            List<? extends File> list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new C2279n0((File) it.next(), null, 0L, 0L, null, 30, null));
            }
            return C20771a0.m97555u0(arrayList, new C21458a());
        }

        public a() {
        }
    }

    public C2279n0(File file, String str, long j10, long j11, EnumC2282o0 enumC2282o0) {
        file.getClass();
        str.getClass();
        enumC2282o0.getClass();
        this.f10225a = file;
        this.f10226b = str;
        this.f10227c = j10;
        this.f10228d = j11;
        this.f10229e = enumC2282o0;
    }
}
