package com.baidu.p057b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import com.baidu.p057b.p060c.p061a.C3545c;
import com.baidu.p057b.p060c.p061a.C3549g;
import com.baidu.p057b.p065d.C3570a;
import com.baidu.p057b.p067f.C3579c;
import com.hjq.permissions.Permission;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.b.g */
/* JADX INFO: loaded from: classes.dex */
public class C3580g {

    /* JADX INFO: renamed from: a */
    private Context f16443a;

    /* JADX INFO: renamed from: b */
    private C3542c f16444b;

    public C3580g(Context context, C3542c c3542c) {
        this.f16443a = context;
        this.f16444b = c3542c;
    }

    /* JADX INFO: renamed from: a */
    private C3576f m15489a(Context context) {
        List<C3534b> listM15365b = this.f16444b.m15365b(context);
        C3576f c3576fM15476b = null;
        if (listM15365b != null) {
            File filesDir = context.getFilesDir();
            String name = "files";
            if (!"files".equals(filesDir.getName())) {
                Log.e("CuidV266Manager", "fetal error:: app files dir name is unexpectedly :: " + filesDir.getAbsolutePath());
                name = filesDir.getName();
            }
            for (C3534b c3534b : listM15365b) {
                if (!c3534b.f16292d) {
                    File file = new File(new File(c3534b.f16289a.dataDir, name), "libcuid.so");
                    if (file.exists() && (c3576fM15476b = C3576f.m15476b(C3579c.m15485a(file))) != null) {
                        break;
                    }
                }
            }
        }
        return c3576fM15476b;
    }

    /* JADX INFO: renamed from: b */
    private boolean m15491b(String str) {
        return this.f16443a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* JADX INFO: renamed from: c */
    private String m15492c(String str) {
        try {
            return Settings.System.getString(this.f16443a.getContentResolver(), str);
        } catch (Exception e10) {
            C3579c.m15487a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private String m15493d(String str) {
        return "0";
    }

    /* JADX INFO: renamed from: e */
    private C3576f m15494e(String str) {
        String str2;
        String str3 = "";
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\r\n");
            }
            bufferedReader.close();
            byte[] bArrM15392a = C3549g.m15392a();
            String[] strArrSplit = new String(C3545c.m15376a(bArrM15392a, bArrM15392a, C3570a.m15451a(sb2.toString().getBytes()))).split("=");
            if (strArrSplit == null || strArrSplit.length != 2) {
                str2 = "";
            } else {
                str2 = strArrSplit[0];
                try {
                    str3 = strArrSplit[1];
                } catch (FileNotFoundException | IOException | Exception unused) {
                }
            }
        } catch (FileNotFoundException | IOException | Exception unused2) {
        }
        return C3576f.m15473a(str3, str2);
    }

    /* JADX INFO: renamed from: b */
    private C3576f m15490b() {
        return C3576f.m15473a(m15492c("com.baidu.deviceid"), m15492c("bd_setting_i"));
    }

    /* JADX INFO: renamed from: a */
    private C3576f m15488a() {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (file.exists()) {
            return C3576f.m15476b(C3579c.m15485a(file));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C3576f m15495a(String str) {
        boolean z10;
        C3576f c3576fM15489a = m15489a(this.f16443a);
        if (c3576fM15489a == null) {
            c3576fM15489a = C3576f.m15476b(m15492c("com.baidu.deviceid.v2"));
        }
        boolean zM15491b = m15491b(Permission.READ_EXTERNAL_STORAGE);
        if (c3576fM15489a == null && zM15491b) {
            c3576fM15489a = m15488a();
        }
        if (c3576fM15489a == null) {
            c3576fM15489a = m15490b();
        }
        if (c3576fM15489a == null && zM15491b) {
            c3576fM15489a = m15494e(m15493d(""));
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            m15493d("");
        }
        if (c3576fM15489a != null) {
            c3576fM15489a.m15482c();
        }
        return c3576fM15489a;
    }
}
