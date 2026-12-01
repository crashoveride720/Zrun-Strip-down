package com.baidu.xclient.gdid.p234b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.xclient.gdid.C8158a;
import com.baidu.xclient.gdid.C8164e;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.hjq.permissions.Permission;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.b.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8159a {

    /* JADX INFO: renamed from: a */
    public static String f39540a;

    /* JADX INFO: renamed from: a */
    public static String m43111a(Context context) {
        try {
            if (!TextUtils.isEmpty(f39540a)) {
                return f39540a;
            }
            String strM43113b = m43113b(context);
            f39540a = strM43113b;
            if (TextUtils.isEmpty(strM43113b)) {
                String strM43115c = m43115c(context);
                f39540a = strM43115c;
                if (TextUtils.isEmpty(strM43115c)) {
                    f39540a = C8164e.m43150e().m43212q();
                }
            }
            if (TextUtils.isEmpty(f39540a)) {
                String strM18016a = C4146e.m18016a(UUID.randomUUID().toString());
                f39540a = strM18016a;
                String str = new String(Base64.encode(C8158a.m43099a(strM18016a.getBytes("UTF-8"), C4142a.m18001a(16)), 10), "UTF-8");
                C8164e.m43150e().m43172c(str);
                m43112a(context, str);
                m43114b(context, str);
            } else {
                f39540a = new String(C8158a.m43103b(Base64.decode(f39540a, 10), C4142a.m18001a(16)), "UTF-8");
            }
            return f39540a;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            f39540a = "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m43114b(Context context, String str) {
        Throwable th2;
        FileChannel channel;
        FileOutputStream fileOutputStream;
        try {
            if (TextUtils.isEmpty(str) || context.checkPermission(Permission.WRITE_EXTERNAL_STORAGE, Process.myPid(), Process.myUid()) == -1) {
                return;
            }
            FileLock fileLockTryLock = null;
            try {
                try {
                    File fileM17986a = C4139a.m17986a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
                    if (fileM17986a != null) {
                        File parentFile = fileM17986a.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdir();
                        }
                        if (!fileM17986a.exists()) {
                            fileM17986a.createNewFile();
                        }
                        byte[] bytes = str.getBytes();
                        fileOutputStream = new FileOutputStream(fileM17986a);
                        try {
                            channel = fileOutputStream.getChannel();
                            try {
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                    fileOutputStream.write(bytes);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    C8173d.m43262a(th2);
                                    if (fileLockTryLock != null) {
                                        fileLockTryLock.release();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    if (fileLockTryLock != null) {
                                        try {
                                            fileLockTryLock.release();
                                        } catch (Throwable th5) {
                                            C8173d.m43262a(th5);
                                            throw th4;
                                        }
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            channel = null;
                        }
                    } else {
                        channel = null;
                        fileOutputStream = null;
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th7) {
                    C8173d.m43262a(th7);
                }
            } catch (Throwable th8) {
                th2 = th8;
                channel = null;
                fileOutputStream = null;
            }
        } catch (Throwable th9) {
            C8173d.m43262a(th9);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m43115c(Context context) {
        try {
            if (context.checkPermission(Permission.READ_EXTERNAL_STORAGE, Process.myPid(), Process.myUid()) == -1) {
                return "";
            }
            File fileM17986a = C4139a.m17986a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
            if (fileM17986a == null) {
                return null;
            }
            FileReader fileReader = new FileReader(fileM17986a);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    fileReader.close();
                    return sb2.toString();
                }
                sb2.append(line);
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m43112a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission(Permission.WRITE_SETTINGS, Process.myPid(), Process.myUid()) == 0) {
                C4139a.m17990a(context, "setting_gdidv", str);
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m43113b(Context context) {
        try {
            return C4139a.m17988a(context, "setting_gdidv", false);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }
}
