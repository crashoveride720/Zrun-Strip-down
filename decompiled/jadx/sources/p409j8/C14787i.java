package p409j8;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import com.blankj.utilcode.util.C8196h;
import com.blankj.utilcode.util.C8198j;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: j8.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C14787i {

    /* JADX INFO: renamed from: a */
    public static final String f80535a = System.getProperty("line.separator");

    /* JADX INFO: renamed from: j8.i$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76637a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isDirectory();
        }
        return file.mkdirs();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76638b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m76637a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m76639c(String str) {
        return m76638b(m76640d(str));
    }

    /* JADX INFO: renamed from: d */
    public static File m76640d(String str) {
        if (C8198j.m43536z(str)) {
            return null;
        }
        return new File(str);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m76641e(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m76642f(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return true;
        }
        return m76643g(file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m76643g(String str) {
        File fileM76640d = m76640d(str);
        if (fileM76640d == null) {
            return false;
        }
        if (fileM76640d.exists()) {
            return true;
        }
        return m76644h(str);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m76644h(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = C8196h.m43469a().getContentResolver().openAssetFileDescriptor(Uri.parse(str), "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    return false;
                }
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return true;
                } catch (IOException unused) {
                    return true;
                }
            } catch (FileNotFoundException unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static List<File> m76645i(File file, boolean z10, Comparator<File> comparator) {
        return m76648l(file, new a(), z10, comparator);
    }

    /* JADX INFO: renamed from: j */
    public static List<File> m76646j(String str) {
        return m76647k(str, null);
    }

    /* JADX INFO: renamed from: k */
    public static List<File> m76647k(String str, Comparator<File> comparator) {
        return m76645i(m76640d(str), false, comparator);
    }

    /* JADX INFO: renamed from: l */
    public static List<File> m76648l(File file, FileFilter fileFilter, boolean z10, Comparator<File> comparator) {
        List<File> listM76649m = m76649m(file, fileFilter, z10);
        if (comparator != null) {
            Collections.sort(listM76649m, comparator);
        }
        return listM76649m;
    }

    /* JADX INFO: renamed from: m */
    public static List<File> m76649m(File file, FileFilter fileFilter, boolean z10) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        if (m76641e(file) && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z10 && file2.isDirectory()) {
                    arrayList.addAll(m76649m(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }
}
