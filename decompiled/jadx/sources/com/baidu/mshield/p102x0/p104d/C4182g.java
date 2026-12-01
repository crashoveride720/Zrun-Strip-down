package com.baidu.mshield.p102x0.p104d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.p113l.C4200c;
import com.baidu.sec.privacy.p232f.C7973c;
import com.hjq.permissions.Permission;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4182g {

    /* JADX INFO: renamed from: a */
    public static String f20790a = "";

    /* JADX INFO: renamed from: b */
    public static String m18305b(Context context) {
        if (TextUtils.isEmpty(f20790a)) {
            f20790a = new C4182g().m18315f(context);
        }
        return f20790a;
    }

    /* JADX INFO: renamed from: a */
    public String m18306a(Context context) {
        String strM18303a = C4180e.m18303a(context);
        if (TextUtils.isEmpty("") && TextUtils.isEmpty(strM18303a)) {
            return "1|" + C4146e.m18016a(UUID.randomUUID().toString());
        }
        return "0|" + C4146e.m18016a("" + strM18303a);
    }

    /* JADX INFO: renamed from: c */
    public final void m18312c(Context context, String str) {
        Throwable th2;
        FileWriter fileWriter;
        try {
            try {
                if (Build.VERSION.SDK_INT > 28) {
                    return;
                }
                if (!C4139a.m17997d(context)) {
                    C4134a.m17965a("tryPutExternalStorageValue isCanRequestNetBackground=false");
                    return;
                }
                File fileM17986a = C4139a.m17986a(context, Environment.getExternalStorageDirectory() + File.separator + ".zp");
                File file = new File(fileM17986a, ".icosc");
                if (!fileM17986a.exists()) {
                    fileM17986a.mkdirs();
                } else if (!fileM17986a.isDirectory()) {
                    fileM17986a.delete();
                    fileM17986a.mkdirs();
                }
                fileWriter = new FileWriter(file, false);
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        C4179d.m18270a(th2);
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th4) {
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (Throwable th5) {
                                C4179d.m18270a(th5);
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                C4179d.m18270a(th6);
            }
        } catch (Throwable th7) {
            th2 = th7;
            fileWriter = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m18313d(Context context) {
        try {
            if (!m18308a(context, Permission.READ_EXTERNAL_STORAGE)) {
                return "";
            }
            if (!C7973c.m42774d(context)) {
                C4134a.m17965a("getNewUidBySdCard isCanRequestNetBackground=false");
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Environment.getExternalStorageDirectory());
            String str = File.separator;
            sb2.append(str);
            sb2.append(".zp");
            sb2.append(str);
            sb2.append(".icosc");
            File fileM17986a = C4139a.m17986a(context, sb2.toString());
            if (fileM17986a.exists()) {
                return m18307a(fileM17986a);
            }
            return "";
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public String m18314e(Context context) {
        try {
            return m18310b(context, "com.q.zi.i");
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX INFO: renamed from: f */
    public final String m18315f(Context context) {
        boolean z10;
        String strM18311c = m18311c(context);
        boolean z11 = false;
        if (TextUtils.isEmpty(strM18311c)) {
            strM18311c = m18314e(context);
            z10 = true;
            if (TextUtils.isEmpty(strM18311c)) {
                strM18311c = m18313d(context);
                if (TextUtils.isEmpty(strM18311c)) {
                    strM18311c = m18306a(context);
                    z11 = true;
                    z11 = true;
                } else {
                    z11 = false;
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            if (z11 || TextUtils.isEmpty(m18311c(context))) {
                new C4200c(context).m18421a(strM18311c);
            }
            if (z10 || TextUtils.isEmpty(m18314e(context))) {
                m18309a(context, "com.q.zi.i", strM18311c);
            }
            if (m18308a(context, Permission.WRITE_EXTERNAL_STORAGE) && (z11 || TextUtils.isEmpty(m18313d(context)))) {
                m18312c(context, strM18311c);
            }
            return strM18311c;
        }
        z10 = z11;
        if (z11) {
            new C4200c(context).m18421a(strM18311c);
        } else {
            new C4200c(context).m18421a(strM18311c);
        }
        if (z10) {
            m18309a(context, "com.q.zi.i", strM18311c);
        } else {
            m18309a(context, "com.q.zi.i", strM18311c);
        }
        if (m18308a(context, Permission.WRITE_EXTERNAL_STORAGE)) {
            m18312c(context, strM18311c);
        }
        return strM18311c;
    }

    /* JADX INFO: renamed from: b */
    public final String m18310b(Context context, String str) {
        try {
            return C4139a.m17996d(context, str);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m18307a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
            try {
                char[] cArr = new char[8192];
                CharArrayWriter charArrayWriter = new CharArrayWriter();
                while (true) {
                    int i10 = fileReader.read(cArr);
                    if (i10 > 0) {
                        charArrayWriter.write(cArr, 0, i10);
                    } else {
                        String string = charArrayWriter.toString();
                        try {
                            fileReader.close();
                            return string;
                        } catch (Throwable th2) {
                            C4179d.m18270a(th2);
                            return string;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    C4179d.m18270a(th);
                    return null;
                } finally {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable th4) {
                            C4179d.m18270a(th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileReader = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18308a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18309a(Context context, String str, String str2) {
        try {
            C4139a.m17990a(context, str, str2);
            return true;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18311c(Context context) {
        try {
            C4200c c4200c = new C4200c(context);
            String strM18424c = c4200c.m18424c();
            if (!TextUtils.isEmpty(strM18424c)) {
                return strM18424c;
            }
            String strM18422b = c4200c.m18422b();
            if (TextUtils.isEmpty(strM18422b)) {
                return "";
            }
            c4200c.m18423b(strM18422b);
            return strM18422b;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }
}
