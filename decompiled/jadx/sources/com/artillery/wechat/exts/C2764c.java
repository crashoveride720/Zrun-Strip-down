package com.artillery.wechat.exts;

import android.content.Context;
import android.os.Environment;
import ao.C1301a;
import com.artillery.wechat.exts.C2764c;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import jo.C15099c;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p409j8.C14792n;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.exts.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2764c {

    /* JADX INFO: renamed from: a */
    public static final C2764c f13126a = new C2764c();

    /* JADX INFO: renamed from: b */
    public static final SimpleDateFormat f13127b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());

    /* JADX INFO: renamed from: c */
    public static final SimpleDateFormat f13128c = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    /* JADX INFO: renamed from: d */
    public static final ExecutorService f13129d = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: h8.d
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return C2764c.m11971a(runnable);
        }
    });

    /* JADX INFO: renamed from: com.artillery.wechat.exts.c$a */
    public enum a {
        DEBUG,
        INFO,
        WARN,
        ERROR;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f13135f = C13782b.m73170a(m11985a());
    }

    /* JADX INFO: renamed from: com.artillery.wechat.exts.c$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C1301a.m6936a(((File) obj).getName(), ((File) obj2).getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m11972a(a aVar, String str, String str2) throws IllegalAccessException, InvocationTargetException {
        String str3;
        try {
            PrintWriter printWriter = new PrintWriter(new FileWriter(f13126a.m11981b(), true));
            try {
                SimpleDateFormat simpleDateFormat = f13127b;
                synchronized (simpleDateFormat) {
                    str3 = simpleDateFormat.format(new Date());
                }
                printWriter.println("[" + str3 + "] [" + aVar.name() + "] [" + str + "] " + str2);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(printWriter, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(printWriter, th2);
                    throw th3;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m11975d(File file) {
        String name = file.getName();
        name.getClass();
        if (C19606c0.m93828U(name, "log_", false, 2, null)) {
            String name2 = file.getName();
            name2.getClass();
            if (C19606c0.m93814G(name2, ".txt", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final File m11981b() {
        String str;
        File fileM11976a = m11976a();
        fileM11976a.getClass();
        if (!fileM11976a.exists()) {
            fileM11976a.mkdirs();
        }
        SimpleDateFormat simpleDateFormat = f13128c;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(new Date());
        }
        return new File(fileM11976a, "log_" + str + ".txt");
    }

    /* JADX INFO: renamed from: c */
    public final List m11984c(File file) {
        if (file == null) {
            return C20803r.m97725l();
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: h8.f
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return C2764c.m11975d(file2);
            }
        });
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                }
            }
            List listM97555u0 = C20771a0.m97555u0(arrayList, new b());
            if (listM97555u0 != null) {
                return listM97555u0;
            }
        }
        return C20803r.m97725l();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m11974b(File file) {
        String name = file.getName();
        name.getClass();
        if (C19606c0.m93828U(name, "log_", false, 2, null)) {
            String name2 = file.getName();
            name2.getClass();
            if (C19606c0.m93814G(name2, ".txt", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final void m11973b(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: c */
    public final List m11983c(Context context) {
        context.getClass();
        return m11984c(m11982b(context));
    }

    /* JADX INFO: renamed from: b */
    public final File m11982b(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (C15526s.m79938b("mounted", Environment.getExternalStorageState()) && externalCacheDir != null) {
            return new File(externalCacheDir, "app_logs");
        }
        return new File(context.getFilesDir(), "app_logs");
    }

    /* JADX INFO: renamed from: a */
    public final void m11979a(final String str, final String str2, final a aVar) {
        str.getClass();
        str2.getClass();
        aVar.getClass();
        f13129d.execute(new Runnable() { // from class: h8.b
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, InvocationTargetException {
                C2764c.m11972a(aVar, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static final Thread m11971a(Runnable runnable) {
        Thread thread = new Thread(runnable, "wechat-sdk-log");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: a */
    public final void m11980a(final InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        f13129d.execute(new Runnable() { // from class: h8.c
            @Override // java.lang.Runnable
            public final void run() {
                C2764c.m11973b(interfaceC16556a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m11977a(Context context) {
        context.getClass();
        m11978a(m11982b(context));
    }

    /* JADX INFO: renamed from: a */
    public final void m11978a(File file) {
        File[] fileArrListFiles;
        Date date;
        if (file == null || (fileArrListFiles = file.listFiles(new FileFilter() { // from class: h8.e
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return C2764c.m11974b(file2);
            }
        })) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - 259200000;
        for (File file2 : fileArrListFiles) {
            try {
                String name = file2.getName();
                name.getClass();
                String strSubstring = name.substring(4, name.length() - 4);
                SimpleDateFormat simpleDateFormat = f13128c;
                synchronized (simpleDateFormat) {
                    try {
                        date = simpleDateFormat.parse(strSubstring);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (date == null) {
                    date = new Date(0L);
                }
                if (date.getTime() < jCurrentTimeMillis) {
                    file2.delete();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m11976a() {
        if (C15526s.m79938b("mounted", Environment.getExternalStorageState())) {
            return new File(C14792n.m76671g(C14792n.m76666b(), "app_logs"));
        }
        return new File(C14792n.m76671g(C14792n.m76669e(), "app_logs"));
    }
}
