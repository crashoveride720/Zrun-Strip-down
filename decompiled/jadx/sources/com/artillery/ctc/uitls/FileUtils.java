package com.artillery.ctc.uitls;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.qix.library.command.CommandCode;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import p278d8.AbstractC13032i;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class FileUtils {
    private static final String LINE_SEP = System.getProperty("line.separator");

    /* JADX INFO: renamed from: com.artillery.ctc.uitls.FileUtils$a */
    public class C2720a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.uitls.FileUtils$b */
    public class C2721b implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isFile();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.uitls.FileUtils$c */
    public class C2722c implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.uitls.FileUtils$d */
    public interface InterfaceC2723d {
        /* JADX INFO: renamed from: a */
        boolean m11714a(File file, File file2);
    }

    private FileUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean copy(File file, File file2, InterfaceC2723d interfaceC2723d) {
        if (file == null) {
            return false;
        }
        return file.isDirectory() ? copyDir(file, file2, interfaceC2723d) : copyFile(file, file2, interfaceC2723d);
    }

    private static boolean copyDir(File file, File file2, InterfaceC2723d interfaceC2723d) {
        return copyOrMoveDir(file, file2, interfaceC2723d, false);
    }

    private static boolean copyFile(File file, File file2, InterfaceC2723d interfaceC2723d) {
        return copyOrMoveFile(file, file2, interfaceC2723d, false);
    }

    private static boolean copyOrMoveDir(File file, File file2, InterfaceC2723d interfaceC2723d, boolean z10) {
        if (file != null && file2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file.getPath());
            String str = File.separator;
            sb2.append(str);
            String string = sb2.toString();
            String str2 = file2.getPath() + str;
            if (str2.contains(string) || !file.exists() || !file.isDirectory() || !createOrExistsDir(file2)) {
                return false;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file3 : fileArrListFiles) {
                    File file4 = new File(str2 + file3.getName());
                    if (file3.isFile()) {
                        if (!copyOrMoveFile(file3, file4, interfaceC2723d, z10)) {
                            return false;
                        }
                    } else if (file3.isDirectory() && !copyOrMoveDir(file3, file4, interfaceC2723d, z10)) {
                        return false;
                    }
                }
            }
            return !z10 || deleteDir(file);
        }
        return false;
    }

    private static boolean copyOrMoveFile(File file, File file2, InterfaceC2723d interfaceC2723d, boolean z10) {
        if (file != null && file2 != null && !file.equals(file2) && file.exists() && file.isFile()) {
            if (file2.exists()) {
                if (interfaceC2723d != null && !interfaceC2723d.m11714a(file, file2)) {
                    return true;
                }
                if (!file2.delete()) {
                    return false;
                }
            }
            if (!createOrExistsDir(file2.getParentFile())) {
                return false;
            }
            try {
                return FileIOUtils.writeFileFromIS(file2.getAbsolutePath(), new FileInputStream(file)) && (!z10 || deleteFile(file));
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static boolean createFileByDeleteOldFile(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean createOrExistsDir(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isDirectory();
        }
        return file.mkdirs();
    }

    public static boolean createOrExistsFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean delete(File file) {
        if (file == null) {
            return false;
        }
        return file.isDirectory() ? deleteDir(file) : deleteFile(file);
    }

    public static boolean deleteAllInDir(File file) {
        return deleteFilesInDirWithFilter(file, new C2720a());
    }

    private static boolean deleteDir(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !deleteDir(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private static boolean deleteFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile() && file.delete();
        }
        return true;
    }

    public static boolean deleteFilesInDir(File file) {
        return deleteFilesInDirWithFilter(file, new C2721b());
    }

    public static boolean deleteFilesInDirWithFilter(File file, FileFilter fileFilter) {
        if (file == null || fileFilter == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (fileFilter.accept(file2)) {
                    if (file2.isFile()) {
                        if (!file2.delete()) {
                            return false;
                        }
                    } else if (file2.isDirectory() && !deleteDir(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private static long getDirLength(File file) {
        long dirLength = 0;
        if (!isDir(file)) {
            return 0L;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                dirLength += file2.isDirectory() ? getDirLength(file2) : file2.length();
            }
        }
        return dirLength;
    }

    public static String getDirName(String str) {
        int iLastIndexOf;
        return (StringUtils.isSpace(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? "" : str.substring(0, iLastIndexOf + 1);
    }

    private static String getDirSize(File file) {
        long dirLength = getDirLength(file);
        return dirLength == -1 ? "" : ConvertUtils.byte2FitMemorySize(dirLength);
    }

    public static File getFileByPath(String str) {
        if (StringUtils.isSpace(str)) {
            return null;
        }
        return new File(str);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x004f A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static String getFileCharsetSimple(File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        if (file == 0) {
            return "";
        }
        if (isUtf8((File) file)) {
            return "UTF-8";
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream((File) file));
                    try {
                        int i10 = (bufferedInputStream.read() << 8) + bufferedInputStream.read();
                        bufferedInputStream.close();
                        file = i10;
                    } catch (IOException e10) {
                        e = e10;
                        bufferedInputStream2 = bufferedInputStream;
                        e.printStackTrace();
                        file = 0;
                        file = 0;
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        if (file != 65279) {
                            return "UTF-16BE";
                        }
                        if (file != 65534) {
                            return "GBK";
                        }
                        return "Unicode";
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            } catch (IOException e13) {
                e = e13;
            }
            if (file != 65279) {
                return "UTF-16BE";
            }
            if (file != 65534) {
                return "GBK";
            }
            return "Unicode";
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = bufferedInputStream2;
        }
    }

    public static String getFileExtension(String str) {
        if (StringUtils.isSpace(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || str.lastIndexOf(File.separator) >= iLastIndexOf) ? "" : str.substring(iLastIndexOf + 1);
    }

    public static long getFileLastModified(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    public static long getFileLength(String str) {
        if (str.matches("[a-zA-z]+://[^\\s]*")) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                httpsURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    return httpsURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        return getFileLength(getFileByPath(str));
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x005c -> B:49:0x005f). Please report as a decompilation issue!!! */
    public static int getFileLines(File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        int i10 = 1;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        byte[] bArr = new byte[1024];
                        if (!LINE_SEP.endsWith("\n")) {
                            while (true) {
                                int i11 = bufferedInputStream.read(bArr, 0, 1024);
                                if (i11 == -1) {
                                    break;
                                }
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if (bArr[i12] == 13) {
                                        i10++;
                                    }
                                }
                            }
                        } else {
                            while (true) {
                                int i13 = bufferedInputStream.read(bArr, 0, 1024);
                                if (i13 == -1) {
                                    break;
                                }
                                for (int i14 = 0; i14 < i13; i14++) {
                                    if (bArr[i14] == 10) {
                                        i10++;
                                    }
                                }
                            }
                        }
                        bufferedInputStream.close();
                        return i10;
                    } catch (IOException e10) {
                        e = e10;
                        bufferedInputStream2 = bufferedInputStream;
                        e.printStackTrace();
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        return 1;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = bufferedInputStream2;
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] getFileMD5(File file) throws Throwable {
        DigestInputStream digestInputStream;
        DigestInputStream digestInputStream2 = null;
        if (file == null) {
            return null;
        }
        try {
            digestInputStream = new DigestInputStream(new FileInputStream(file), MessageDigest.getInstance("MD5"));
            try {
                while (digestInputStream.read(new byte[RouteGuideParams.EnlargeMapHideType.HIDE_FRONT]) > 0) {
                }
                byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                try {
                    digestInputStream.close();
                    return bArrDigest;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return bArrDigest;
                }
            } catch (IOException e11) {
                e = e11;
                try {
                    e.printStackTrace();
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    digestInputStream2 = digestInputStream;
                    digestInputStream = digestInputStream2;
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (NoSuchAlgorithmException e14) {
                e = e14;
                e.printStackTrace();
                if (digestInputStream != null) {
                    digestInputStream.close();
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                if (digestInputStream != null) {
                    digestInputStream.close();
                }
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            digestInputStream = null;
            e.printStackTrace();
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            return null;
        } catch (NoSuchAlgorithmException e16) {
            e = e16;
            digestInputStream = null;
            e.printStackTrace();
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            digestInputStream = digestInputStream2;
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            throw th;
        }
    }

    public static String getFileMD5ToString(String str) {
        return getFileMD5ToString(StringUtils.isSpace(str) ? null : new File(str));
    }

    public static String getFileName(String str) {
        if (StringUtils.isSpace(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(File.separator);
        return iLastIndexOf == -1 ? str : str.substring(iLastIndexOf + 1);
    }

    public static String getFileNameNoExtension(String str) {
        if (StringUtils.isSpace(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        int iLastIndexOf2 = str.lastIndexOf(File.separator);
        if (iLastIndexOf2 == -1) {
            return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
        }
        return (iLastIndexOf == -1 || iLastIndexOf2 > iLastIndexOf) ? str.substring(iLastIndexOf2 + 1) : str.substring(iLastIndexOf2 + 1, iLastIndexOf);
    }

    private static String getFileSize(File file) {
        long fileLength = getFileLength(file);
        return fileLength == -1 ? "" : ConvertUtils.byte2FitMemorySize(fileLength);
    }

    public static long getFsAvailableSize(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    public static long getFsTotalSize(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    public static long getLength(File file) {
        if (file == null) {
            return 0L;
        }
        return file.isDirectory() ? getDirLength(file) : getFileLength(file);
    }

    public static String getSize(File file) {
        if (file == null) {
            return "";
        }
        return file.isDirectory() ? getDirSize(file) : getFileSize(file);
    }

    public static boolean isDir(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    public static boolean isFile(File file) {
        return file != null && file.exists() && file.isFile();
    }

    public static boolean isFileExists(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return true;
        }
        return isFileExists(file.getAbsolutePath());
    }

    private static boolean isFileExistsApi29(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = AbstractC13032i.m70189a().getContentResolver().openAssetFileDescriptor(Uri.parse(str), "r");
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

    private static int isUtf8(byte[] bArr) {
        if (bArr.length > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return 100;
        }
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int length2 = 0;
        while (i10 < length) {
            byte b10 = bArr[i10];
            if (b10 == -1 || (b10 & (-2)) == -2) {
                return 0;
            }
            if (length2 == 0) {
                if ((b10 & 127) == b10 && b10 != 0) {
                    i11++;
                } else if ((b10 & CommandCode.COMMAND_REQ_UPDATE) == -64) {
                    int i13 = length2;
                    for (int i14 = 0; i14 < 8; i14++) {
                        byte b11 = (byte) (128 >> i14);
                        if ((bArr[i10] & b11) != b11) {
                            break;
                        }
                        i13 = i14;
                    }
                    i12++;
                    length2 = i13;
                }
                i10++;
            } else {
                if (bArr.length - i10 <= length2) {
                    length2 = bArr.length - i10;
                }
                boolean z10 = false;
                for (int i15 = 0; i15 < length2; i15++) {
                    byte b12 = bArr[i10 + i15];
                    if ((b12 & (-128)) != -128) {
                        if ((b12 & 127) == b12 && bArr[i10] != 0) {
                            i11++;
                        }
                        z10 = true;
                    }
                }
                if (z10) {
                    i12--;
                    i10++;
                } else {
                    i12 += length2;
                    i10 += length2;
                }
                length2 = 0;
            }
        }
        if (i11 == length) {
            return 100;
        }
        return (int) (((i12 + i11) / length) * 100.0f);
    }

    public static List<File> listFilesInDir(String str, Comparator<File> comparator) {
        return listFilesInDir(getFileByPath(str), false, comparator);
    }

    public static List<File> listFilesInDirWithFilter(File file, FileFilter fileFilter, boolean z10, Comparator<File> comparator) {
        List<File> listListFilesInDirWithFilterInner = listFilesInDirWithFilterInner(file, fileFilter, z10);
        if (comparator != null) {
            Collections.sort(listListFilesInDirWithFilterInner, comparator);
        }
        return listListFilesInDirWithFilterInner;
    }

    private static List<File> listFilesInDirWithFilterInner(File file, FileFilter fileFilter, boolean z10) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        if (isDir(file) && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z10 && file2.isDirectory()) {
                    arrayList.addAll(listFilesInDirWithFilterInner(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    public static boolean move(File file, File file2, InterfaceC2723d interfaceC2723d) {
        if (file == null) {
            return false;
        }
        return file.isDirectory() ? moveDir(file, file2, interfaceC2723d) : moveFile(file, file2, interfaceC2723d);
    }

    public static boolean moveDir(File file, File file2, InterfaceC2723d interfaceC2723d) {
        return copyOrMoveDir(file, file2, interfaceC2723d, true);
    }

    public static boolean moveFile(File file, File file2, InterfaceC2723d interfaceC2723d) {
        return copyOrMoveFile(file, file2, interfaceC2723d, true);
    }

    public static void notifySystemToScan(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.parse("file://" + file.getAbsolutePath()));
        AbstractC13032i.m70189a().sendBroadcast(intent);
    }

    public static boolean rename(File file, String str) {
        if (file == null || !file.exists() || StringUtils.isSpace(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    public static boolean deleteAllInDir(String str) {
        return deleteAllInDir(getFileByPath(str));
    }

    public static boolean deleteFilesInDir(String str) {
        return deleteFilesInDir(getFileByPath(str));
    }

    public static long getFileLastModified(String str) {
        return getFileLastModified(getFileByPath(str));
    }

    public static List<File> listFilesInDir(File file) {
        return listFilesInDir(file, (Comparator<File>) null);
    }

    public static List<File> listFilesInDirWithFilter(File file, FileFilter fileFilter) {
        return listFilesInDirWithFilter(file, fileFilter, false, (Comparator<File>) null);
    }

    public static List<File> listFilesInDir(String str) {
        return listFilesInDir(str, (Comparator<File>) null);
    }

    public static List<File> listFilesInDirWithFilter(String str, FileFilter fileFilter, Comparator<File> comparator) {
        return listFilesInDirWithFilter(getFileByPath(str), fileFilter, comparator);
    }

    public static List<File> listFilesInDir(File file, Comparator<File> comparator) {
        return listFilesInDir(file, false, comparator);
    }

    public static List<File> listFilesInDirWithFilter(File file, FileFilter fileFilter, Comparator<File> comparator) {
        return listFilesInDirWithFilter(file, fileFilter, false, comparator);
    }

    public static List<File> listFilesInDir(String str, boolean z10) {
        return listFilesInDir(getFileByPath(str), z10);
    }

    public static List<File> listFilesInDirWithFilter(String str, FileFilter fileFilter, boolean z10) {
        return listFilesInDirWithFilter(getFileByPath(str), fileFilter, z10);
    }

    public static List<File> listFilesInDir(File file, boolean z10) {
        return listFilesInDir(file, z10, (Comparator<File>) null);
    }

    public static List<File> listFilesInDirWithFilter(File file, FileFilter fileFilter, boolean z10) {
        return listFilesInDirWithFilter(file, fileFilter, z10, (Comparator<File>) null);
    }

    public static List<File> listFilesInDir(String str, boolean z10, Comparator<File> comparator) {
        return listFilesInDir(getFileByPath(str), z10, comparator);
    }

    public static List<File> listFilesInDirWithFilter(String str, FileFilter fileFilter, boolean z10, Comparator<File> comparator) {
        return listFilesInDirWithFilter(getFileByPath(str), fileFilter, z10, comparator);
    }

    public static List<File> listFilesInDir(File file, boolean z10, Comparator<File> comparator) {
        return listFilesInDirWithFilter(file, new C2722c(), z10, comparator);
    }

    public static List<File> listFilesInDirWithFilter(String str, FileFilter fileFilter) {
        return listFilesInDirWithFilter(getFileByPath(str), fileFilter);
    }

    public static boolean isDir(String str) {
        return isDir(getFileByPath(str));
    }

    public static boolean isFile(String str) {
        return isFile(getFileByPath(str));
    }

    public static String getFileMD5ToString(File file) {
        return ConvertUtils.bytes2HexString(getFileMD5(file));
    }

    public static boolean copy(String str, String str2, InterfaceC2723d interfaceC2723d) {
        return copy(getFileByPath(str), getFileByPath(str2), interfaceC2723d);
    }

    public static boolean delete(String str) {
        return delete(getFileByPath(str));
    }

    public static boolean move(String str, String str2, InterfaceC2723d interfaceC2723d) {
        return move(getFileByPath(str), getFileByPath(str2), interfaceC2723d);
    }

    public static boolean copy(File file, File file2) {
        return copy(file, file2, (InterfaceC2723d) null);
    }

    public static long getLength(String str) {
        return getLength(getFileByPath(str));
    }

    public static String getSize(String str) {
        return getSize(getFileByPath(str));
    }

    public static boolean isFileExists(String str) {
        File fileByPath = getFileByPath(str);
        if (fileByPath == null) {
            return false;
        }
        if (fileByPath.exists()) {
            return true;
        }
        return isFileExistsApi29(str);
    }

    public static boolean move(File file, File file2) {
        return move(file, file2, (InterfaceC2723d) null);
    }

    public static boolean copy(String str, String str2) {
        return copy(getFileByPath(str), getFileByPath(str2), (InterfaceC2723d) null);
    }

    public static boolean move(String str, String str2) {
        return move(getFileByPath(str), getFileByPath(str2), (InterfaceC2723d) null);
    }

    public static boolean createOrExistsDir(String str) {
        return createOrExistsDir(getFileByPath(str));
    }

    public static String getFileName(File file) {
        if (file == null) {
            return "";
        }
        return getFileName(file.getAbsolutePath());
    }

    public static String getDirName(File file) {
        if (file == null) {
            return "";
        }
        return getDirName(file.getAbsolutePath());
    }

    public static String getFileExtension(File file) {
        if (file == null) {
            return "";
        }
        return getFileExtension(file.getPath());
    }

    public static boolean createOrExistsFile(String str) {
        return createOrExistsFile(getFileByPath(str));
    }

    public static boolean createFileByDeleteOldFile(String str) {
        return createFileByDeleteOldFile(getFileByPath(str));
    }

    public static void notifySystemToScan(String str) {
        notifySystemToScan(getFileByPath(str));
    }

    public static String getFileNameNoExtension(File file) {
        if (file == null) {
            return "";
        }
        return getFileNameNoExtension(file.getPath());
    }

    private static long getFileLength(File file) {
        if (isFile(file)) {
            return file.length();
        }
        return -1L;
    }

    public static boolean deleteFilesInDirWithFilter(String str, FileFilter fileFilter) {
        return deleteFilesInDirWithFilter(getFileByPath(str), fileFilter);
    }

    public static boolean rename(String str, String str2) {
        return rename(getFileByPath(str), str2);
    }

    public static byte[] getFileMD5(String str) {
        return getFileMD5(getFileByPath(str));
    }

    public static String getFileCharsetSimple(String str) {
        return getFileCharsetSimple(getFileByPath(str));
    }

    public static int getFileLines(String str) {
        return getFileLines(getFileByPath(str));
    }

    public static boolean isUtf8(File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        if (file == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                byte[] bArr = new byte[24];
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    int i10 = bufferedInputStream.read(bArr);
                    if (i10 != -1) {
                        byte[] bArr2 = new byte[i10];
                        System.arraycopy(bArr, 0, bArr2, 0, i10);
                        boolean z10 = isUtf8(bArr2) == 100;
                        try {
                            bufferedInputStream.close();
                            return z10;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return z10;
                        }
                    }
                    try {
                        bufferedInputStream.close();
                        return false;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return false;
                    }
                } catch (IOException e12) {
                    e = e12;
                    bufferedInputStream2 = bufferedInputStream;
                    e.printStackTrace();
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (IOException e15) {
            e = e15;
        }
    }

    public static boolean isUtf8(String str) {
        return isUtf8(getFileByPath(str));
    }
}
