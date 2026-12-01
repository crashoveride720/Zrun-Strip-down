package p573q8;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: q8.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C17642f extends C17640d {

    /* JADX INFO: renamed from: q8.f$a */
    public class a implements C17640d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f90176a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f90177b;

        public a(Context context, String str) {
            this.f90176a = context;
            this.f90177b = str;
        }

        @Override // p573q8.C17640d.a
        /* JADX INFO: renamed from: a */
        public File mo86144a() {
            File cacheDir = this.f90176a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f90177b != null ? new File(cacheDir, this.f90177b) : cacheDir;
        }
    }

    public C17642f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C17642f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
