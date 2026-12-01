package com.baidu.p057b.p066e;

import android.content.Context;
import com.baidu.p057b.p060c.p062b.C3557c;
import com.baidu.p057b.p067f.C3579c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.b.e.a */
/* JADX INFO: loaded from: classes.dex */
public class C3575a {

    /* JADX INFO: renamed from: a */
    private Context f16428a;

    /* JADX INFO: renamed from: b */
    private a f16429b;

    public C3575a(Context context) {
        this.f16428a = context;
        m15462c().mkdirs();
    }

    /* JADX INFO: renamed from: a */
    public static String m15459a(File file, String str, String str2, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        m15460a(file);
        File file2 = new File(file, str);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 <= 0) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, i10);
                    }
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    if (z10) {
                        byteArray = new C3557c().m15415b(byteArray);
                    }
                    String str3 = new String(byteArray, str2);
                    C3579c.m15486a(fileInputStream);
                    C3579c.m15486a(byteArrayOutputStream2);
                    return str3;
                } catch (Exception unused) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C3579c.m15486a(fileInputStream);
                    C3579c.m15486a(byteArrayOutputStream);
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C3579c.m15486a(fileInputStream);
                    C3579c.m15486a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
                fileInputStream = null;
            } catch (Throwable th3) {
                fileInputStream = null;
                byteArrayOutputStream = byteArrayOutputStream2;
                th = th3;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private File m15462c() {
        return new File(m15463a(), ".cesium");
    }

    /* JADX INFO: renamed from: b */
    public synchronized a m15464b() {
        try {
            if (this.f16429b == null) {
                this.f16429b = new a(".cesium", null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f16429b;
    }

    /* JADX INFO: renamed from: com.baidu.b.e.a$a */
    public final class a {

        /* JADX INFO: renamed from: b */
        private File f16431b;

        /* JADX INFO: renamed from: c */
        private String f16432c;

        /* JADX INFO: renamed from: d */
        private a f16433d;

        /* JADX INFO: renamed from: e */
        private boolean f16434e = true;

        public a(File file) {
            this.f16431b = file;
            this.f16432c = file.getName();
        }

        /* JADX INFO: renamed from: a */
        public a m15465a(File file) {
            if (this.f16434e) {
                C18248r0.m88772a("isolate session is not support");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            a aVarM15472d = this;
            do {
                arrayList.add(aVarM15472d.m15471c());
                aVarM15472d = aVarM15472d.m15472d();
            } while (aVarM15472d != null);
            int size = arrayList.size() - 1;
            while (size >= 0) {
                File file2 = new File(file, (String) arrayList.get(size));
                size--;
                file = file2;
            }
            return C3575a.this.new a(file);
        }

        /* JADX INFO: renamed from: b */
        public File m15470b() {
            File file = this.f16431b;
            if (file != null) {
                return file;
            }
            File file2 = this.f16433d == null ? new File(C3575a.this.m15463a(), this.f16432c) : new File(this.f16433d.m15470b(), this.f16432c);
            this.f16431b = file2;
            return file2;
        }

        /* JADX INFO: renamed from: c */
        public String m15471c() {
            return this.f16432c;
        }

        /* JADX INFO: renamed from: d */
        public a m15472d() {
            return this.f16433d;
        }

        public a(String str, a aVar) {
            this.f16432c = str;
            this.f16433d = aVar;
        }

        /* JADX INFO: renamed from: a */
        public a m15466a(String str) {
            return C3575a.this.new a(str, this);
        }

        /* JADX INFO: renamed from: a */
        public String m15467a(String str, boolean z10) throws Throwable {
            return C3575a.m15459a(m15470b(), str, "UTF-8", z10);
        }

        /* JADX INFO: renamed from: a */
        public void m15468a() {
            m15470b().mkdirs();
        }

        /* JADX INFO: renamed from: a */
        public boolean m15469a(String str, String str2, boolean z10) {
            return C3575a.m15461a(m15470b(), str, str2, "UTF-8", z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public File m15463a() {
        return new File(this.f16428a.getApplicationInfo().dataDir);
    }

    /* JADX INFO: renamed from: a */
    public static void m15460a(File file) {
        file.mkdirs();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15461a(File file, String str, String str2, String str3, boolean z10) {
        m15460a(file);
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                if (z10) {
                    fileOutputStream2.write(new C3557c().m15414a(str2.getBytes()));
                } else {
                    fileOutputStream2.write(str2.getBytes(str3));
                }
                C3579c.m15486a(fileOutputStream2);
                return true;
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                C3579c.m15486a(fileOutputStream);
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                C3579c.m15486a(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
