package p789zl;

import android.content.Context;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import ao.C1301a;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;
import p687vo.C19605c;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p765yn.C20796n;
import p765yn.C20803r;

/* JADX INFO: renamed from: zl.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C21319u extends C15836a.b {

    /* JADX INFO: renamed from: l */
    public static final a f103245l = new a(null);

    /* JADX INFO: renamed from: m */
    public static volatile C21319u f103246m;

    /* JADX INFO: renamed from: b */
    public final Context f103247b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f103248c;

    /* JADX INFO: renamed from: d */
    public final SimpleDateFormat f103249d;

    /* JADX INFO: renamed from: e */
    public final String f103250e;

    /* JADX INFO: renamed from: f */
    public volatile File f103251f;

    /* JADX INFO: renamed from: g */
    public final long f103252g;

    /* JADX INFO: renamed from: h */
    public final long f103253h;

    /* JADX INFO: renamed from: i */
    public final long f103254i;

    /* JADX INFO: renamed from: j */
    public volatile long f103255j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f103256k;

    /* JADX INFO: renamed from: zl.u$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(Long.valueOf(((File) t10).lastModified()), Long.valueOf(((File) t11).lastModified()));
        }
    }

    public C21319u(Context context) {
        this.f103247b = context;
        this.f103248c = Executors.newSingleThreadExecutor();
        this.f103249d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        this.f103250e = "FileLogTree";
        this.f103252g = 104857600L;
        this.f103253h = 99614720L;
        this.f103254i = 83886080L;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m99350p(File file) {
        if (file.isFile()) {
            String name = file.getName();
            name.getClass();
            if (C19606c0.m93814G(name, ".log", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m99351q(File file) {
        if (file.isFile()) {
            String name = file.getName();
            name.getClass();
            if (C19606c0.m93814G(name, ".log", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m99352r(File file) {
        if (file.isFile()) {
            String name = file.getName();
            name.getClass();
            if (C19606c0.m93814G(name, ".log", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static void m99353s(C21319u c21319u, int i10, String str, String str2, Throwable th2) {
        c21319u.m99358B();
        String strM99366x = c21319u.m99366x(i10, str, str2, th2);
        byte[] bytes = strM99366x.getBytes(C19605c.f98122b);
        bytes.getClass();
        int length = bytes.length;
        c21319u.m99364H(strM99366x);
        c21319u.f103255j += (long) length;
        if (c21319u.f103255j > c21319u.f103253h) {
            c21319u.m99367y();
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m99354t(File file) {
        if (file.isFile()) {
            String name = file.getName();
            name.getClass();
            if (C19606c0.m93814G(name, ".log", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m99357A() {
        try {
            synchronized (this) {
                try {
                    File file = new File(this.f103247b.getFilesDir(), "logs");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, "log_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date()) + ".log");
                    String strM99365w = m99365w();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bytes = strM99365w.getBytes(C19605c.f98122b);
                        bytes.getClass();
                        fileOutputStream.write(bytes);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        C15099c.m78093a(fileOutputStream, null);
                        this.f103251f = file2;
                        this.f103256k = false;
                        m99358B();
                        C15836a.f84054a.m80962q(this.f103250e).mo80953a("手动创建日志文件: " + file2.getName() + ", 当前总大小: " + m99359C(this.f103255j), new Object[0]);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f103250e).mo80955c(e10, "创建日志文件失败", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m99358B() {
        long length;
        if (this.f103256k) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f103256k) {
                    return;
                }
                try {
                    File file = new File(this.f103247b.getFilesDir(), "logs");
                    if (file.exists()) {
                        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: zl.q
                            @Override // java.io.FileFilter
                            public final boolean accept(File file2) {
                                return C21319u.m99350p(file2);
                            }
                        });
                        if (fileArrListFiles != null) {
                            length = 0;
                            for (File file2 : fileArrListFiles) {
                                length += file2.length();
                            }
                        } else {
                            length = 0;
                        }
                        this.f103255j = length;
                    } else {
                        this.f103255j = 0L;
                    }
                    this.f103256k = true;
                    C15836a.f84054a.m80962q(this.f103250e).mo80953a("初始化日志总大小: " + m99359C(this.f103255j) + " (" + this.f103255j + " bytes)", new Object[0]);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f103250e).mo80955c(e10, "初始化日志总大小失败", new Object[0]);
                    this.f103255j = 0L;
                    this.f103256k = true;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final String m99359C(long j10) {
        if (j10 < 1024) {
            return j10 + " B";
        }
        if (j10 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            return String.format("%.2f KB", Arrays.copyOf(new Object[]{Double.valueOf(j10 / 1024.0d)}, 1));
        }
        C15518n0 c15518n1 = C15518n0.f83341a;
        return String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(j10 / 1048576.0d)}, 1));
    }

    /* JADX INFO: renamed from: D */
    public final List<File> m99360D() {
        List<File> listM97695k0;
        File file = new File(this.f103247b.getFilesDir(), "logs");
        if (!file.exists()) {
            return C20803r.m97725l();
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: zl.r
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return C21319u.m99351q(file2);
            }
        });
        return (fileArrListFiles == null || (listM97695k0 = C20796n.m97695k0(fileArrListFiles)) == null) ? C20803r.m97725l() : listM97695k0;
    }

    /* JADX INFO: renamed from: E */
    public final File m99361E() {
        File file = this.f103251f;
        if (file != null) {
            return file;
        }
        synchronized (this) {
            try {
                File file2 = this.f103251f;
                if (file2 != null) {
                    return file2;
                }
                File file3 = new File(this.f103247b.getFilesDir(), "logs");
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                File file4 = new File(file3, "log_" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date()) + ".log");
                try {
                    String strM99365w = m99365w();
                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                    try {
                        byte[] bytes = strM99365w.getBytes(C19605c.f98122b);
                        bytes.getClass();
                        fileOutputStream.write(bytes);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        C15099c.m78093a(fileOutputStream, null);
                        C15836a.f84054a.m80962q(this.f103250e).mo80953a("自动创建日志文件: " + file4.getName(), new Object[0]);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f103250e).mo80955c(e10, "自动创建日志文件失败", new Object[0]);
                }
                this.f103251f = file4;
                this.f103256k = false;
                return file4;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final String m99362F() {
        m99358B();
        return m99359C(this.f103255j);
    }

    /* JADX INFO: renamed from: G */
    public final String m99363G(int i10) {
        if (i10 == 2) {
            return "VERBOSE";
        }
        if (i10 == 3) {
            return "DEBUG";
        }
        if (i10 == 4) {
            return "INFO";
        }
        if (i10 != 5) {
            return i10 != 6 ? "UNKNOWN" : "ERROR";
        }
        return "WARN";
    }

    /* JADX INFO: renamed from: H */
    public final void m99364H(String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(m99361E(), true);
            try {
                byte[] bytes = str.getBytes(C19605c.f98122b);
                bytes.getClass();
                fileOutputStream.write(bytes);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(fileOutputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.mo80955c(e10, "Failed to write log to file", new Object[0]);
        }
    }

    @Override // p467lq.C15836a.b
    /* JADX INFO: renamed from: k */
    public void mo80957k(final int i10, final String str, final String str2, final Throwable th2) {
        str2.getClass();
        if (C21275b0.f103086a.m99167a("log_to_file_enabled", false) && i10 != 2) {
            this.f103248c.execute(new Runnable() { // from class: zl.p
                @Override // java.lang.Runnable
                public final void run() {
                    C21319u.m99353s(this.f103231a, i10, str, str2, th2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w */
    public final String m99365w() {
        StringBuilder sb2 = new StringBuilder("=== LOG FILE ===\n");
        sb2.append("Created: " + this.f103249d.format(new Date()) + "\n");
        sb2.append("App Version: 2.9.9 (2026112019)\n");
        sb2.append("Device: " + Build.MODEL + "\n");
        sb2.append("Android: " + Build.VERSION.RELEASE + "\n");
        sb2.append("=================\n\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: x */
    public final String m99366x(int i10, String str, String str2, Throwable th2) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        String str3 = this.f103249d.format(new Date());
        String strM99363G = m99363G(i10);
        if (str == null) {
            str = "NO_TAG";
        }
        String str4 = String.format("[%s] %s/%s: %s", Arrays.copyOf(new Object[]{str3, strM99363G, str, str2}, 4));
        if (th2 == null) {
            return str4.concat("\n");
        }
        return str4 + "\n" + Log.getStackTraceString(th2) + "\n";
    }

    /* JADX INFO: renamed from: y */
    public final void m99367y() {
        File[] fileArrListFiles;
        List<File> listM97692h0;
        try {
            C15836a.f84054a.m80962q(this.f103250e).mo80953a("触发日志清理: 当前总大小 " + m99359C(this.f103255j) + ", 阈值 " + m99359C(this.f103253h), new Object[0]);
            File file = new File(this.f103247b.getFilesDir(), "logs");
            if (!file.exists() || (fileArrListFiles = file.listFiles(new FileFilter() { // from class: zl.s
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    return C21319u.m99354t(file2);
                }
            })) == null || (listM97692h0 = C20796n.m97692h0(fileArrListFiles, new b())) == null) {
                return;
            }
            long j10 = 0;
            if (listM97692h0.isEmpty()) {
                this.f103255j = 0L;
                return;
            }
            long length = this.f103255j;
            ArrayList<File> arrayList = new ArrayList();
            for (File file2 : listM97692h0) {
                if (length <= this.f103254i) {
                    break;
                }
                String absolutePath = file2.getAbsolutePath();
                File file3 = this.f103251f;
                if (!C15526s.m79938b(absolutePath, file3 != null ? file3.getAbsolutePath() : null)) {
                    arrayList.add(file2);
                    length -= file2.length();
                }
            }
            int i10 = 0;
            for (File file4 : arrayList) {
                long length2 = file4.length();
                if (file4.delete()) {
                    j10 += length2;
                    i10++;
                    C15836a.f84054a.m80962q(this.f103250e).mo80953a("删除旧日志: " + file4.getName() + " (" + m99359C(length2) + ")", new Object[0]);
                } else {
                    C15836a.f84054a.m80962q(this.f103250e).mo80954b("删除日志文件失败: " + file4.getName(), new Object[0]);
                }
            }
            this.f103255j -= j10;
            C15836a.f84054a.m80962q(this.f103250e).mo80956h("日志清理完成: 删除 " + i10 + " 个文件, 释放 " + m99359C(j10) + ", 剩余 " + m99359C(this.f103255j), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f103250e).mo80955c(e10, "日志清理异常", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m99368z() {
        int i10;
        boolean z10;
        try {
            synchronized (this) {
                this.f103251f = null;
                File file = new File(this.f103247b.getFilesDir(), "logs");
                if (!file.exists()) {
                    C15836a.f84054a.m80962q(this.f103250e).mo80953a("Log directory does not exist, nothing to clear", new Object[0]);
                    this.f103255j = 0L;
                    this.f103256k = true;
                    return true;
                }
                File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: zl.t
                    @Override // java.io.FileFilter
                    public final boolean accept(File file2) {
                        return C21319u.m99352r(file2);
                    }
                });
                if (fileArrListFiles != null) {
                    i10 = 0;
                    z10 = true;
                    for (File file2 : fileArrListFiles) {
                        if (file2.delete()) {
                            i10++;
                            C15836a.f84054a.m80962q(this.f103250e).mo80953a("Deleted log file: " + file2.getName(), new Object[0]);
                        } else {
                            C15836a.f84054a.m80962q(this.f103250e).mo80954b("Failed to delete log file: " + file2.getName(), new Object[0]);
                            z10 = false;
                        }
                    }
                } else {
                    i10 = 0;
                    z10 = true;
                }
                this.f103255j = 0L;
                this.f103256k = true;
                C15836a.f84054a.m80962q(this.f103250e).mo80956h("Clear all log files completed: deleted " + i10 + " files, success: " + z10, new Object[0]);
                return z10;
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f103250e).mo80955c(e10, "Error clearing all log files", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: zl.u$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C21319u m99369a(Context context) {
            C21319u c21319u;
            context.getClass();
            C21319u c21319u2 = C21319u.f103246m;
            if (c21319u2 != null) {
                return c21319u2;
            }
            synchronized (this) {
                c21319u = C21319u.f103246m;
                if (c21319u == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    c21319u = new C21319u(applicationContext, null);
                    C21319u.f103246m = c21319u;
                }
            }
            return c21319u;
        }

        public a() {
        }
    }

    public /* synthetic */ C21319u(Context context, C15509j c15509j) {
        this(context);
    }
}
