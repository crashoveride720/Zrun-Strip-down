package com.baidu.p055ar.content;

import android.content.Context;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.C3273ko;
import com.baidu.p055ar.C3282kx;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class ARResourceManager {

    /* JADX INFO: renamed from: nX */
    private static String f14538nX = File.separator;

    /* JADX INFO: renamed from: nY */
    private String f14539nY;

    public ARResourceManager(Context context) {
        File file = new File(C3271km.m14494o(context), "sticker");
        if (!file.exists()) {
            file.mkdir();
        }
        this.f14539nY = file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: W */
    private String m13351W(String str) {
        return this.f14539nY.concat(f14538nX).concat(str);
    }

    /* JADX INFO: renamed from: g */
    private void m13352g(String str, String str2) throws Throwable {
        File file = new File(str2);
        File file2 = new File(str);
        File file3 = new File(file + File.separator + "succeed.txt");
        if (file3.exists()) {
            file3.delete();
        }
        if (!C3282kx.m14556cr(file2.getAbsolutePath())) {
            return;
        }
        C3271km.m14483d(file);
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                    C3264kf.m14458b("ARResourceManager", "unzip start");
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (!zipEntryNextElement.getName().contains("../") && !zipEntryNextElement.isDirectory()) {
                            File file4 = new File(str2, zipEntryNextElement.getName());
                            if (!file4.getParentFile().exists()) {
                                file4.getParentFile().mkdirs();
                            }
                            C3264kf.m14458b("ARResourceManager", "file path =" + file4.getAbsolutePath() + ", parent path = " + file4.getParentFile().getAbsolutePath() + ", exists:" + file4.exists());
                            try {
                                try {
                                    InputStream inputStream = zipFile2.getInputStream(zipEntryNextElement);
                                    try {
                                        C3273ko.m14500a(inputStream, file4);
                                        C3273ko.closeQuietly(inputStream);
                                    } catch (IOException e10) {
                                        e = e10;
                                        zipFile = inputStream;
                                        e.printStackTrace();
                                        C3273ko.closeQuietly(zipFile);
                                        C3282kx.m14553a(zipFile2);
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        zipFile = inputStream;
                                        C3273ko.closeQuietly(zipFile);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (IOException e11) {
                                e = e11;
                            }
                        }
                    }
                    C3282kx.m14553a(zipFile2);
                    try {
                        C3264kf.m14458b("ARResourceManager", "unzip end");
                        file3.createNewFile();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                } catch (ZipException e13) {
                    e = e13;
                    zipFile = zipFile2;
                    e.printStackTrace();
                    C3264kf.m14458b("ARResourceManager", "unzip break !!!" + e.getMessage());
                    C3282kx.m14553a(zipFile);
                } catch (Throwable th4) {
                    th = th4;
                    zipFile = zipFile2;
                    C3282kx.m14553a(zipFile);
                    throw th;
                }
            } catch (ZipException e14) {
                e = e14;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public String getCaseDirPath(String str) {
        return m13351W(String.format("bar_%s", str));
    }

    public String getCaseMainZipFile(ARResourceInfo aRResourceInfo) {
        return getCaseDirPath(aRResourceInfo.arKey) + String.format("/temp/main_%s.zip", aRResourceInfo.versionCode);
    }

    public String getCaseResourceDirPath(ARResourceInfo aRResourceInfo) {
        return getCaseDirPath(aRResourceInfo.arKey) + "/ar";
    }

    public boolean hasValidResource(ARResourceInfo aRResourceInfo, int i10) {
        String caseMainZipFile = getCaseMainZipFile(aRResourceInfo);
        File file = new File(caseMainZipFile);
        return file.exists() && file.length() == ((long) i10) && C3282kx.m14556cr(caseMainZipFile);
    }

    public String unzipResource(ARResourceInfo aRResourceInfo) throws Throwable {
        String caseMainZipFile = getCaseMainZipFile(aRResourceInfo);
        String caseDirPath = getCaseDirPath(aRResourceInfo.arKey);
        m13352g(caseMainZipFile, caseDirPath);
        return caseDirPath;
    }

    public String unzipStepRes(String str, String str2) throws Throwable {
        String caseDirPath = getCaseDirPath(str2);
        m13352g(str, caseDirPath);
        return caseDirPath;
    }

    public ARResourceManager(String str) {
        this.f14539nY = str;
    }
}
