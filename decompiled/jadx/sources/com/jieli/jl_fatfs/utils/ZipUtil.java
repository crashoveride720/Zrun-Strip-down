package com.jieli.jl_fatfs.utils;

import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ZipUtil {

    /* JADX INFO: renamed from: a */
    public static final String f64825a = "ZipUtil";

    /* JADX INFO: renamed from: a */
    public static void m62383a(String str, String str2, ZipOutputStream zipOutputStream) throws Exception {
        if (zipOutputStream == null) {
            return;
        }
        File file = new File(str + str2);
        if (!file.isFile()) {
            String[] list = file.list();
            if (list != null) {
                if (list.length <= 0) {
                    zipOutputStream.putNextEntry(new ZipEntry(str2 + File.separator));
                    zipOutputStream.closeEntry();
                }
                for (String str3 : list) {
                    m62383a(str, str2 + File.separator + str3, zipOutputStream);
                }
                return;
            }
            return;
        }
        ZipEntry zipEntry = new ZipEntry(str2);
        FileInputStream fileInputStream = new FileInputStream(file);
        zipOutputStream.putNextEntry(zipEntry);
        byte[] bArr = new byte[4096];
        while (true) {
            int i10 = fileInputStream.read(bArr);
            if (i10 == -1) {
                zipOutputStream.closeEntry();
                return;
            }
            zipOutputStream.write(bArr, 0, i10);
        }
    }

    public static List<File> getFileList(String str, boolean z10, boolean z11) throws Exception {
        ArrayList arrayList = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                return arrayList;
            }
            String name = nextEntry.getName();
            if (nextEntry.isDirectory()) {
                File file = new File(name.substring(0, name.length() - 1));
                if (z10) {
                    arrayList.add(file);
                }
            } else {
                File file2 = new File(name);
                if (z11) {
                    arrayList.add(file2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa A[LOOP:1: B:43:0x00f3->B:45:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0101 A[EDGE_INSN: B:69:0x0101->B:46:0x0101 BREAK  A[LOOP:1: B:43:0x00f3->B:45:0x00fa], SYNTHETIC] */
    public static void unZipFolder(String str, String str2) throws Exception {
        String canonicalPath;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i10;
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                return;
            }
            String name = nextEntry.getName();
            if (name.contains("../")) {
                throw new SecurityException("unZipFolder : Invalid path.".concat(name));
            }
            if (nextEntry.isDirectory()) {
                String str3 = str2 + File.separator + name.substring(0, name.length() - 1);
                File file = new File(str3);
                if (file.exists()) {
                    if (!WatchFileUtil.deleteFile(str3)) {
                        JL_Log.m62984d(f64825a, "unZipFolder", "Failed to delete folder. ".concat(str3));
                    }
                } else if (!file.mkdirs()) {
                    JL_Log.m62984d(f64825a, "unZipFolder", "mkdirs failed.".concat(str3));
                }
                String canonicalPath2 = file.getCanonicalPath();
                if (!canonicalPath2.startsWith(str2)) {
                    throw new SecurityException("unZipFolder : mkdir failed.".concat(canonicalPath2));
                }
            } else {
                String str4 = str2 + File.separator + name;
                JL_Log.m62984d(f64825a, "unZipFolder", "path : ".concat(str4));
                File file2 = new File(str4);
                if (!file2.exists()) {
                    for (File parentFile = file2.getParentFile(); parentFile != null && (parentFile.exists() || parentFile.mkdirs()); parentFile = parentFile.getParentFile()) {
                    }
                    if (file2.createNewFile()) {
                        canonicalPath = file2.getCanonicalPath();
                        if (canonicalPath.startsWith(str2)) {
                            throw new SecurityException("unZipFolder : create file failed.".concat(canonicalPath));
                        }
                        fileOutputStream = new FileOutputStream(file2);
                        bArr = new byte[1024];
                        while (true) {
                            i10 = zipInputStream.read(bArr);
                            if (i10 != -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i10);
                            fileOutputStream.flush();
                        }
                        fileOutputStream.close();
                    } else {
                        continue;
                    }
                } else if (!file2.delete() || file2.createNewFile()) {
                    canonicalPath = file2.getCanonicalPath();
                    if (canonicalPath.startsWith(str2)) {
                        throw new SecurityException("unZipFolder : create file failed.".concat(canonicalPath));
                    }
                    fileOutputStream = new FileOutputStream(file2);
                    bArr = new byte[1024];
                    while (true) {
                        i10 = zipInputStream.read(bArr);
                        if (i10 != -1) {
                            break;
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i10);
                            fileOutputStream.flush();
                        }
                    }
                    fileOutputStream.close();
                }
            }
        }
    }

    public static InputStream upZip(String str, String str2) throws Exception {
        ZipFile zipFile = new ZipFile(str);
        return zipFile.getInputStream(zipFile.getEntry(str2));
    }

    public static void zipFolder(String str, String str2) throws Exception {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
        File file = new File(str);
        m62383a(file.getParent() + File.separator, file.getName(), zipOutputStream);
        zipOutputStream.finish();
        zipOutputStream.close();
    }

    public static void unZipFolder(String str, String str2, String str3) throws Exception {
        File file = new File(str2, str3);
        if (file.exists()) {
            WatchFileUtil.deleteFile(file.getPath());
        }
        if (file.mkdirs()) {
            str2 = file.getPath();
        }
        unZipFolder(str, str2);
    }
}
