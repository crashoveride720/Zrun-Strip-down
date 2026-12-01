package p552p5;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: p5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17391a {

    /* JADX INFO: renamed from: e */
    public static final a f88858e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final Map<String, Lock> f88859f = new HashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f88860a;

    /* JADX INFO: renamed from: b */
    public final File f88861b;

    /* JADX INFO: renamed from: c */
    public final Lock f88862c;

    /* JADX INFO: renamed from: d */
    public FileChannel f88863d;

    public C17391a(String str, File file, boolean z10) {
        File file2;
        str.getClass();
        this.f88860a = z10;
        if (file != null) {
            file2 = new File(file, str + ".lck");
        } else {
            file2 = null;
        }
        this.f88861b = file2;
        this.f88862c = f88858e.m85072b(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m85068c(C17391a c17391a, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = c17391a.f88860a;
        }
        c17391a.m85069b(z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m85069b(boolean z10) {
        this.f88862c.lock();
        if (z10) {
            try {
                File file = this.f88861b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f88861b).getChannel();
                channel.lock();
                this.f88863d = channel;
            } catch (IOException e10) {
                this.f88863d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m85070d() {
        try {
            FileChannel fileChannel = this.f88863d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f88862c.unlock();
    }

    /* JADX INFO: renamed from: p5.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final Lock m85072b(String str) {
            Lock lock;
            synchronized (C17391a.f88859f) {
                try {
                    Map map = C17391a.f88859f;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lock;
        }

        public a() {
        }
    }
}
