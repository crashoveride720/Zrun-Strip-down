package p352gj;

import android.util.Log;

/* JADX INFO: renamed from: gj.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C14010e {

    /* JADX INFO: renamed from: a */
    public static final b f77524a;

    /* JADX INFO: renamed from: b */
    public static volatile b f77525b;

    /* JADX INFO: renamed from: gj.e$a */
    public class a implements b {
        @Override // p352gj.C14010e.b
        /* JADX INFO: renamed from: d */
        public void mo73948d(String str, String str2) {
            Log.d(str, str2);
        }

        @Override // p352gj.C14010e.b
        /* JADX INFO: renamed from: e */
        public void mo73949e(String str, String str2) {
            Log.e(str, str2);
        }

        @Override // p352gj.C14010e.b
        /* JADX INFO: renamed from: i */
        public void mo73950i(String str, String str2) {
            Log.i(str, str2);
        }

        @Override // p352gj.C14010e.b
        /* JADX INFO: renamed from: w */
        public void mo73951w(String str, String str2) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: gj.e$b */
    public interface b {
        /* JADX INFO: renamed from: d */
        void mo73948d(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo73949e(String str, String str2);

        /* JADX INFO: renamed from: i */
        void mo73950i(String str, String str2);

        /* JADX INFO: renamed from: w */
        void mo73951w(String str, String str2);
    }

    static {
        a aVar = new a();
        f77524a = aVar;
        f77525b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m73944a(String str, String str2) {
        f77525b.mo73948d(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m73945b(String str, String str2) {
        f77525b.mo73949e(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m73946c(String str, String str2) {
        f77525b.mo73950i(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m73947d(String str, String str2) {
        f77525b.mo73951w(str, str2);
    }
}
