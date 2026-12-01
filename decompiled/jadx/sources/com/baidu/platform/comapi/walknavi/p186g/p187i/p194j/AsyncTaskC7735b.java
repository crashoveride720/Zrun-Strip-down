package com.baidu.platform.comapi.walknavi.p186g.p187i.p194j;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.platform.comapi.walknavi.p186g.p187i.C7718b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7742c;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7745f;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7749j;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.j.b */
/* JADX INFO: loaded from: classes3.dex */
public class AsyncTaskC7735b extends AsyncTask<String, Integer, String> {

    /* JADX INFO: renamed from: a */
    private String f37508a;

    /* JADX INFO: renamed from: b */
    private int f37509b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7734a<String> f37510c;

    /* JADX INFO: renamed from: d */
    private boolean f37511d = false;

    /* JADX INFO: renamed from: e */
    private boolean f37512e;

    /* JADX INFO: renamed from: f */
    private String f37513f;

    public AsyncTaskC7735b(String str, int i10, boolean z10, InterfaceC7734a<String> interfaceC7734a) {
        this.f37508a = str;
        this.f37509b = i10;
        this.f37510c = interfaceC7734a;
        this.f37512e = z10;
    }

    /* JADX INFO: renamed from: b */
    private boolean m41403b(String str) {
        return (str == null || str.length() <= 0 || str.contains("../")) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    private String m41404d(String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        ZipFile zipFile;
        BufferedInputStream bufferedInputStream2;
        ZipFile zipFile2 = null;
        BufferedInputStream bufferedInputStream3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (str.length() <= 4) {
            return null;
        }
        String strSubstring = str.substring(0, str.length() - 4);
        File file2 = new File(strSubstring);
        String strM41444a = C7749j.m41444a(str);
        try {
            try {
                try {
                    if (!this.f37512e) {
                        if (m41401a(strM41444a, file2)) {
                            if (file2.exists()) {
                                C7745f.m41425a(file2);
                            }
                        }
                        return strSubstring;
                    }
                    if (file2.exists()) {
                        C7745f.m41425a(file2);
                    }
                    zipFile.close();
                } catch (IOException unused) {
                }
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                bufferedInputStream2 = null;
                bufferedOutputStream = null;
                while (enumerationEntries.hasMoreElements()) {
                    try {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (!zipEntryNextElement.isDirectory()) {
                            if (!m41403b(zipEntryNextElement.getName())) {
                                try {
                                    zipFile.close();
                                } catch (IOException unused2) {
                                }
                                if (bufferedInputStream2 != null) {
                                    try {
                                        bufferedInputStream2.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException unused4) {
                                    }
                                }
                                return null;
                            }
                            File file3 = new File(file2, zipEntryNextElement.getName());
                            if (!m41402a(file3.getCanonicalPath(), strSubstring)) {
                                try {
                                    zipFile.close();
                                } catch (IOException unused5) {
                                }
                                if (bufferedInputStream2 != null) {
                                    try {
                                        bufferedInputStream2.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException unused7) {
                                    }
                                }
                                return null;
                            }
                            if (!file3.getParentFile().exists()) {
                                C7740a.m41416a("file path = " + file3.getAbsolutePath() + ", parent path = " + file3.getParentFile().getAbsolutePath());
                                file3.getParentFile().mkdirs();
                            }
                            if (!file3.exists()) {
                                file3.createNewFile();
                            }
                            byte[] bArr = new byte[8192];
                            bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement), 8192);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file3), 8192);
                                while (true) {
                                    try {
                                        int i10 = bufferedInputStream.read(bArr, 0, 8192);
                                        if (i10 == -1) {
                                            break;
                                        }
                                        bufferedOutputStream2.write(bArr, 0, i10);
                                    } catch (ZipException unused8) {
                                        bufferedOutputStream = bufferedOutputStream2;
                                        if (zipFile != null) {
                                            try {
                                                zipFile.close();
                                            } catch (IOException unused9) {
                                            }
                                        }
                                        if (bufferedInputStream != null) {
                                            try {
                                                bufferedInputStream.close();
                                            } catch (IOException unused10) {
                                            }
                                        }
                                        if (bufferedOutputStream != null) {
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (IOException unused11) {
                                            }
                                        }
                                        return null;
                                    } catch (IOException unused12) {
                                        bufferedOutputStream = bufferedOutputStream2;
                                        if (zipFile != null) {
                                            try {
                                                zipFile.close();
                                            } catch (IOException unused13) {
                                            }
                                        }
                                        if (bufferedInputStream != null) {
                                            try {
                                                bufferedInputStream.close();
                                            } catch (IOException unused14) {
                                            }
                                        }
                                        if (bufferedOutputStream != null) {
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (IOException unused15) {
                                            }
                                        }
                                        return null;
                                    } catch (Exception unused16) {
                                        bufferedOutputStream = bufferedOutputStream2;
                                        if (zipFile != null) {
                                            try {
                                                zipFile.close();
                                            } catch (IOException unused17) {
                                            }
                                        }
                                        if (bufferedInputStream != null) {
                                            try {
                                                bufferedInputStream.close();
                                            } catch (IOException unused18) {
                                            }
                                        }
                                        if (bufferedOutputStream != null) {
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (IOException unused19) {
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        zipFile2 = zipFile;
                                        bufferedOutputStream = bufferedOutputStream2;
                                        if (zipFile2 != null) {
                                            try {
                                                zipFile2.close();
                                            } catch (IOException unused20) {
                                            }
                                        }
                                        if (bufferedInputStream != null) {
                                            try {
                                                bufferedInputStream.close();
                                            } catch (IOException unused21) {
                                            }
                                        }
                                        if (bufferedOutputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            bufferedOutputStream.close();
                                            throw th;
                                        } catch (IOException unused22) {
                                            throw th;
                                        }
                                    }
                                }
                                bufferedOutputStream2.flush();
                                bufferedOutputStream = bufferedOutputStream2;
                                bufferedInputStream2 = bufferedInputStream;
                            } catch (ZipException unused23) {
                            } catch (IOException unused24) {
                            } catch (Exception unused25) {
                            } catch (Throwable th3) {
                                th = th3;
                                zipFile2 = zipFile;
                                if (zipFile2 != null) {
                                    zipFile2.close();
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (bufferedOutputStream == null) {
                                    throw th;
                                }
                                bufferedOutputStream.close();
                                throw th;
                            }
                        }
                    } catch (ZipException unused26) {
                        bufferedInputStream = bufferedInputStream2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        return null;
                    } catch (IOException unused27) {
                        bufferedInputStream = bufferedInputStream2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        return null;
                    } catch (Exception unused28) {
                        bufferedInputStream = bufferedInputStream2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        return null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedInputStream3 = bufferedInputStream2;
                        bufferedInputStream = bufferedInputStream3;
                        zipFile2 = zipFile;
                        if (zipFile2 != null) {
                            zipFile2.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (bufferedOutputStream == null) {
                            throw th;
                        }
                        bufferedOutputStream.close();
                        throw th;
                    }
                }
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused29) {
                    }
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused30) {
                    }
                }
                if (!this.f37512e) {
                    C7745f.m41429b(strM41444a, ".successUnzip.txt");
                }
                return strSubstring;
            } catch (ZipException unused31) {
                bufferedInputStream2 = null;
                bufferedOutputStream = null;
            } catch (IOException unused32) {
                bufferedInputStream2 = null;
                bufferedOutputStream = null;
            } catch (Exception unused33) {
                bufferedInputStream2 = null;
                bufferedOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedOutputStream = null;
            }
            zipFile = new ZipFile(file);
        } catch (ZipException unused34) {
            zipFile = null;
            bufferedOutputStream = null;
            bufferedInputStream = null;
        } catch (IOException unused35) {
            zipFile = null;
            bufferedOutputStream = null;
            bufferedInputStream = null;
        } catch (Exception unused36) {
            zipFile = null;
            bufferedOutputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            bufferedOutputStream = null;
            bufferedInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01b6 A[Catch: IOException -> 0x01b9, TRY_LEAVE, TryCatch #0 {IOException -> 0x01b9, blocks: (B:78:0x01b1, B:80:0x01b6), top: B:98:0x01b1 }] */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(String... strArr) throws Throwable {
        RandomAccessFile randomAccessFile;
        BufferedInputStream bufferedInputStream = null;
        if (strArr != null && strArr.length > 0) {
            String str = strArr[0];
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.f37513f = str;
            String strM41423a = C7745f.m41423a(this.f37508a, this.f37509b);
            if (TextUtils.isEmpty(strM41423a)) {
                return null;
            }
            File file = new File(strM41423a);
            if (!file.exists() || !file.isDirectory()) {
                file.mkdirs();
            }
            String str2 = strM41423a + File.separator + (C7749j.m41444a(str) + OTAManager.OTA_ZIP_SUFFIX);
            File file2 = new File(str2);
            if (file2.exists()) {
                try {
                    new ZipFile(str2);
                    if (C7718b.f37437a) {
                        return m41404d(str2);
                    }
                    InterfaceC7734a<String> interfaceC7734a = this.f37510c;
                    if (interfaceC7734a == null) {
                        return SpeechSynthesizer.PARAM_CLOSE_UPLOG;
                    }
                    interfaceC7734a.mo41303a(false, m41400a(str));
                    return SpeechSynthesizer.PARAM_CLOSE_UPLOG;
                } catch (Exception unused) {
                    file2.delete();
                    if (!C7718b.f37437a) {
                        InterfaceC7734a<String> interfaceC7734a2 = this.f37510c;
                        if (interfaceC7734a2 != null) {
                            interfaceC7734a2.mo41303a(true, m41400a(str));
                        }
                        return SpeechSynthesizer.PARAM_OPEN_UPLOG;
                    }
                }
            } else {
                if (!C7718b.f37437a) {
                    InterfaceC7734a<String> interfaceC7734a3 = this.f37510c;
                    if (interfaceC7734a3 != null) {
                        interfaceC7734a3.mo41303a(true, m41400a(str));
                    }
                    return SpeechSynthesizer.PARAM_OPEN_UPLOG;
                }
                if (C7742c.m41420a(file2.getParentFile())) {
                    try {
                        file2.createNewFile();
                    } catch (IOException unused2) {
                        C7740a.m41416a("create zip file error!");
                        return null;
                    }
                } else {
                    C7740a.m41416a("create file error!");
                }
            }
            int iM41400a = m41400a(str);
            C7740a.m41416a("download length = " + iM41400a);
            try {
                if (iM41400a == 0) {
                    return null;
                }
                try {
                    URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                    uRLConnectionOpenConnection.setConnectTimeout(10000);
                    uRLConnectionOpenConnection.setRequestProperty(JNISearchConst.JNI_RANGE, "bytes=0-" + iM41400a);
                    randomAccessFile = new RandomAccessFile(str2, "rw");
                    try {
                        randomAccessFile.seek(0L);
                        byte[] bArr = new byte[8192];
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(uRLConnectionOpenConnection.getInputStream(), 8192);
                        int i10 = 0;
                        while (true) {
                            try {
                                int i11 = bufferedInputStream2.read(bArr, 0, 8192);
                                if (i11 == -1) {
                                    bufferedInputStream2.close();
                                    randomAccessFile.close();
                                    break;
                                }
                                C7740a.m41416a("one while read start n =" + i11);
                                randomAccessFile.write(bArr, 0, i11);
                                i10 += i11;
                                int i12 = (int) ((((float) i10) * 100.0f) / ((float) iM41400a));
                                C7740a.m41416a("percentProgress = " + i12);
                                publishProgress(Integer.valueOf(i12));
                                while (this.f37511d) {
                                    C7740a.m41416a("mIsPause = " + this.f37511d);
                                    try {
                                        Thread.currentThread();
                                        Thread.sleep(500L);
                                    } catch (InterruptedException unused3) {
                                    }
                                }
                                if (isCancelled()) {
                                    C7740a.m41416a("cancelled");
                                    try {
                                        bufferedInputStream2.close();
                                        randomAccessFile.close();
                                    } catch (IOException unused4) {
                                    }
                                    return null;
                                }
                                C7740a.m41416a("one while read end count = " + i10);
                            } catch (IOException unused5) {
                                bufferedInputStream = bufferedInputStream2;
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = bufferedInputStream2;
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                        if (randomAccessFile != null) {
                                            randomAccessFile.close();
                                        }
                                    } catch (IOException unused6) {
                                        throw th;
                                    }
                                } else if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                throw th;
                            }
                        }
                    } catch (IOException unused7) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException unused8) {
                    randomAccessFile = null;
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = null;
                }
                return m41404d(str2);
            } catch (IOException unused9) {
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        InterfaceC7734a<String> interfaceC7734a;
        if (TextUtils.isEmpty(str)) {
            InterfaceC7734a<String> interfaceC7734a2 = this.f37510c;
            if (interfaceC7734a2 != null) {
                interfaceC7734a2.mo41302a("download error!");
                return;
            }
            return;
        }
        if (SpeechSynthesizer.PARAM_OPEN_UPLOG.equalsIgnoreCase(str) || SpeechSynthesizer.PARAM_CLOSE_UPLOG.equalsIgnoreCase(str) || (interfaceC7734a = this.f37510c) == null) {
            return;
        }
        interfaceC7734a.mo41301a(100);
        this.f37510c.onResponse(str);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
        super.onProgressUpdate(numArr);
        InterfaceC7734a<String> interfaceC7734a = this.f37510c;
        if (interfaceC7734a != null) {
            interfaceC7734a.mo41301a(numArr[0].intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private int m41400a(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(10000);
            return uRLConnectionOpenConnection.getContentLength();
        } catch (MalformedURLException | IOException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m41402a(String str, String str2) {
        return str != null && str.length() > 0 && str2 != null && str2.length() > 0 && str.startsWith(str2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m41401a(String str, File file) {
        String[] list;
        return (file.exists() && file.isDirectory() && (list = file.list()) != null && list.length != 0 && C7745f.m41426a(str, ".successUnzip.txt")) ? false : true;
    }
}
