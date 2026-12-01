package p774z5;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: z5.h */
/* JADX INFO: loaded from: classes.dex */
public class C21080h {

    /* JADX INFO: renamed from: a */
    public static final String f102439a = AbstractC20542j.m96938f("WrkDbPathHelper");

    /* JADX INFO: renamed from: b */
    public static final String[] f102440b = {"-journal", "-shm", "-wal"};

    /* JADX INFO: renamed from: a */
    public static File m98454a(Context context) {
        return m98456c(context, "androidx.work.workdb");
    }

    /* JADX INFO: renamed from: b */
    public static File m98455b(Context context) {
        return context.getDatabasePath("androidx.work.workdb");
    }

    /* JADX INFO: renamed from: c */
    public static File m98456c(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    /* JADX INFO: renamed from: d */
    public static String m98457d() {
        return "androidx.work.workdb";
    }

    /* JADX INFO: renamed from: e */
    public static void m98458e(Context context) {
        if (m98455b(context).exists()) {
            AbstractC20542j.m96936c().mo96939a(f102439a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map<File, File> mapM98459f = m98459f(context);
            for (File file : mapM98459f.keySet()) {
                File file2 = mapM98459f.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        AbstractC20542j.m96936c().mo96943h(f102439a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    AbstractC20542j.m96936c().mo96939a(f102439a, file.renameTo(file2) ? String.format("Migrated %s to %s", file, file2) : String.format("Renaming %s to %s failed", file, file2), new Throwable[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static Map<File, File> m98459f(Context context) {
        HashMap map = new HashMap();
        File fileM98455b = m98455b(context);
        File fileM98454a = m98454a(context);
        map.put(fileM98455b, fileM98454a);
        for (String str : f102440b) {
            map.put(new File(fileM98455b.getPath() + str), new File(fileM98454a.getPath() + str));
        }
        return map;
    }
}
