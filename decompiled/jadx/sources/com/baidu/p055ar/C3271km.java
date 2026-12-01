package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.ar.km */
/* JADX INFO: loaded from: classes.dex */
public final class C3271km {

    /* JADX INFO: renamed from: Do */
    private static String f15567Do;

    /* JADX INFO: renamed from: a */
    public static boolean m14478a(File file, File file2, Boolean bool) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        Exception e10;
        if (file == null || !file.exists() || !file.isFile() || !file.canRead()) {
            return false;
        }
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        if (file2.exists() && bool.booleanValue()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    C3273ko.m14501a(fileInputStream, fileOutputStream2);
                    fileOutputStream2.flush();
                    C3273ko.closeQuietly(fileInputStream);
                    C3273ko.closeQuietly(fileOutputStream2);
                    return true;
                } catch (Exception e11) {
                    e10 = e11;
                    fileOutputStream = fileOutputStream2;
                    try {
                        e10.printStackTrace();
                        C3273ko.closeQuietly(fileInputStream);
                        C3273ko.closeQuietly(fileOutputStream);
                        return true;
                    } catch (Throwable th3) {
                        th2 = th3;
                        C3273ko.closeQuietly(fileInputStream);
                        C3273ko.closeQuietly(fileOutputStream);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    fileOutputStream = fileOutputStream2;
                    C3273ko.closeQuietly(fileInputStream);
                    C3273ko.closeQuietly(fileOutputStream);
                    throw th2;
                }
            } catch (Exception e12) {
                e10 = e12;
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (Exception e13) {
            e10 = e13;
            fileInputStream = null;
        } catch (Throwable th6) {
            th2 = th6;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14481b(final File file, final File file2, boolean z10) throws Throwable {
        if (file.exists()) {
            if (z10) {
                new AsyncTask<Void, Void, Void>() { // from class: com.baidu.ar.km.1
                    @Override // android.os.AsyncTask
                    public Void doInBackground(Void... voidArr) throws Throwable {
                        C3271km.m14481b(file, file2, false);
                        return null;
                    }
                }.execute(new Void[0]);
                return;
            }
            m14483d(file2);
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                if (file3.isFile()) {
                    m14478a(file3, new File(file2, file3.getName()), Boolean.TRUE);
                } else {
                    m14481b(file3, new File(file2, file3.getName()), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: cm */
    public static String m14482cm(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m14487h(new File(str));
    }

    /* JADX INFO: renamed from: d */
    public static void m14483d(File file) {
        if (!file.exists()) {
            file.mkdirs();
        } else if (file.isFile()) {
            file.delete();
            file.mkdirs();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m14484e(File file) {
        File parentFile;
        if (file == null || (parentFile = file.getParentFile()) == null || parentFile.exists()) {
            return;
        }
        parentFile.mkdirs();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m14485f(File file) {
        if (file != null && file.exists()) {
            return file.delete();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static FileOutputStream m14486g(File file) throws IOException {
        m14485f(file);
        m14484e(file);
        file.createNewFile();
        return new FileOutputStream(file);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static String m14487h(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (m14489j(file)) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        String strM14498a = C3273ko.m14498a(fileInputStream);
                        C3273ko.closeQuietly(fileInputStream);
                        try {
                            fileInputStream.close();
                            return strM14498a;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return strM14498a;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        e.printStackTrace();
                        C3273ko.closeQuietly(fileInputStream);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    C3273ko.closeQuietly(fileInputStream2);
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                C3273ko.closeQuietly(fileInputStream2);
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static ArrayList<File> m14488i(File file) {
        File[] fileArrListFiles = file.listFiles();
        ArrayList<File> arrayList = new ArrayList<>();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                } else {
                    m14488i(file2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m14489j(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* JADX INFO: renamed from: k */
    public static boolean m14490k(File file) {
        File file2 = new File(file, "succeed.txt");
        if (file2.exists()) {
            return file2.delete();
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m14491l(File file) {
        try {
            return new File(file, "succeed.txt").createNewFile();
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m14492m(File file) {
        return new File(file, "succeed.txt").exists();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m14493n(File file) {
        File[] fileArrListFiles;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return false;
        }
        boolean z10 = false;
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith("succeed.txt")) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: o */
    public static String m14494o(Context context) {
        String str = f15567Do;
        if (str != null) {
            return str;
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        f15567Do = externalFilesDir == null ? context.getFilesDir().getAbsolutePath() : externalFilesDir.getAbsolutePath();
        return f15567Do;
    }

    /* JADX INFO: renamed from: a */
    public static String m14475a(String str, Bitmap bitmap, int i10) throws Throwable {
        if (TextUtils.isEmpty(str) || bitmap == null) {
            return str;
        }
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdir();
        }
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            m14474a(bitmap, file, i10);
            return file.getPath();
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14476a(File file) {
        m14477a(file, true);
    }

    /* JADX INFO: renamed from: a */
    public static void m14477a(File file, boolean z10) {
        if (file == null || !file.isDirectory()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m14477a(file2, z10);
                } else {
                    file2.delete();
                }
            }
        }
        if (z10) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m14474a(Bitmap bitmap, File file, int i10) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i10, fileOutputStream2);
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return file;
                    } catch (Exception e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        }
                        return file;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14479a(File file, String str) {
        return new File(file, str).exists();
    }

    /* JADX INFO: renamed from: a */
    public static String[] m14480a(ArrayList<File> arrayList) {
        String[] strArr = new String[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            strArr[i10] = arrayList.get(i10).getPath();
        }
        return strArr;
    }
}
