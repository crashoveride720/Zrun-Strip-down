package com.baidu.platform.comapi.walknavi.p186g.p187i.p191h;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.npc.ArBridge;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7729a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7730b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7731c;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7732d;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7741b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7748i;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7726b {

    /* JADX INFO: renamed from: a */
    private final Context f37483a;

    /* JADX INFO: renamed from: b */
    private c f37484b;

    /* JADX INFO: renamed from: c */
    private b f37485c;

    /* JADX INFO: renamed from: d */
    private C7727c f37486d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b$a */
    public class a implements FileFilter {
        public a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".so");
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo41298a(boolean z10, boolean z11);

        void onDownloadProgress(int i10);
    }

    public C7726b(Context context) {
        this.f37483a = context;
        this.f37486d = new C7727c(context);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m41357a(File[] fileArr) {
        if (fileArr == null || fileArr.length != 1) {
            C7740a.m41416a("SoDownloader, The number of files is not 1");
            return false;
        }
        boolean z10 = false;
        for (File file : fileArr) {
            if ("libbaiduar.so".equals(file.getName())) {
                z10 = true;
            }
        }
        if (z10) {
            return true;
        }
        C7740a.m41416a("SoDownloader, Can not found libbaiduar.so");
        return false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m41363b(File[] fileArr) {
        if (!m41357a(fileArr)) {
            return false;
        }
        if (fileArr != null) {
            for (File file : fileArr) {
                if (!m41365c(file)) {
                    return false;
                }
            }
        }
        return m41361b();
    }

    /* JADX INFO: renamed from: c */
    public boolean m41368c() {
        File[] fileArrM41358a;
        if (m41361b()) {
            return true;
        }
        String strM41380c = this.f37486d.m41380c();
        if (TextUtils.isEmpty(strM41380c)) {
            return false;
        }
        File file = new File(m41359b(this.f37483a), strM41380c);
        if (!file.exists() || (fileArrM41358a = m41358a(new File(file, "res"))) == null || fileArrM41358a.length <= 0) {
            return false;
        }
        return m41363b(fileArrM41358a);
    }

    /* JADX INFO: renamed from: d */
    public boolean m41369d(String str) {
        if (TextUtils.isEmpty(str) || m41361b()) {
            return false;
        }
        if (!TextUtils.equals(this.f37486d.m41377a(), C7741b.m41419b())) {
            return true;
        }
        String strM41380c = this.f37486d.m41380c();
        return TextUtils.isEmpty(strM41380c) || !TextUtils.equals(strM41380c, m41364c(str));
    }

    /* JADX INFO: renamed from: e */
    public void m41370e(String str) {
        if (C7725a.m41347a(this.f37485c)) {
            return;
        }
        if (m41361b()) {
            m41355a(true, false);
            return;
        }
        if (!TextUtils.equals(this.f37486d.m41377a(), C7741b.m41419b())) {
            m41360b(str);
            return;
        }
        String strM41380c = this.f37486d.m41380c();
        String strM41364c = m41364c(str);
        if (!TextUtils.isEmpty(strM41380c) && TextUtils.equals(strM41380c, strM41364c)) {
            File file = new File(m41359b(this.f37483a), strM41380c);
            if (file.exists()) {
                File[] fileArrM41358a = m41358a(new File(file, "res"));
                if (fileArrM41358a != null && fileArrM41358a.length > 0) {
                    m41355a(m41363b(fileArrM41358a), false);
                    return;
                }
                this.f37486d.m41379b("");
            }
        }
        m41360b(str);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b$c */
    public class c extends Thread {

        /* JADX INFO: renamed from: a */
        private Context f37488a;

        /* JADX INFO: renamed from: b */
        private String f37489b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f37490c = false;

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b$c$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f37496a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C7728d f37497b;

            public b(boolean z10, C7728d c7728d) {
                this.f37496a = z10;
                this.f37497b = c7728d;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f37496a) {
                    C7726b.this.f37486d.m41378a(C7741b.m41419b());
                    C7726b.this.f37486d.m41379b(this.f37497b.f37500a);
                }
                if (c.this.m41373a()) {
                    return;
                }
                C7726b.this.m41355a(this.f37496a, true);
            }
        }

        public c(Context context, String str) {
            this.f37488a = context;
            this.f37489b = str;
        }

        /* JADX INFO: renamed from: a */
        private boolean m41372a(String str, File file) {
            return C7730b.m41387a(str, file, new a());
        }

        public void cancel() {
            this.f37490c = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            C7728d c7728d = new C7728d();
            String str = this.f37489b;
            c7728d.f37501b = str;
            c7728d.f37500a = C7726b.m41364c(str);
            String str2 = c7728d.f37501b;
            File file = new File(C7726b.m41359b(this.f37488a), c7728d.f37500a);
            File file2 = new File(file, "res.zip");
            C7729a.m41384c(file2);
            boolean zM41372a = m41372a(str2, file2);
            if (m41373a()) {
                C7729a.m41381a(file);
            } else if (zM41372a && C7732d.m41395a(file2, file) && C7726b.this.m41362b(new File(file, "res"))) {
                m41371a(true, c7728d);
            } else {
                m41371a(false, (C7728d) null);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m41373a() {
            return this.f37490c;
        }

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b$c$a */
        public class a implements C7731c.c {

            /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.b$c$a$a, reason: collision with other inner class name */
            public class RunnableC21543a implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ long f37493a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ long f37494b;

                public RunnableC21543a(long j10, long j11) {
                    this.f37493a = j10;
                    this.f37494b = j11;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C7726b.this.m41352a((int) ((this.f37493a * 100.0f) / this.f37494b));
                }
            }

            public a() {
            }

            @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7731c.d
            /* JADX INFO: renamed from: a */
            public void mo41374a(long j10, long j11) {
                C7748i.m41443a(new RunnableC21543a(j10, j11));
            }

            @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7731c.b
            /* JADX INFO: renamed from: a */
            public boolean mo41375a() {
                return c.this.m41373a();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m41371a(boolean z10, C7728d c7728d) {
            C7748i.m41443a(new b(z10, c7728d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m41362b(File file) {
        return m41363b(m41358a(file));
    }

    /* JADX INFO: renamed from: b */
    private void m41360b(String str) {
        m41366a();
        c cVar = new c(this.f37483a, str);
        this.f37484b = cVar;
        cVar.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static File m41359b(Context context) {
        File file = new File(context.getFilesDir(), "baiduarsolib");
        C7729a.m41384c(file);
        return file;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m41361b() {
        try {
            return ArBridge.libraryHasLoaded();
        } catch (Throwable th2) {
            C7740a.m41416a("hasLoad() error: " + th2.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41367a(b bVar) {
        this.f37485c = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41355a(boolean z10, boolean z11) {
        b bVar = this.f37485c;
        if (bVar != null) {
            bVar.mo41298a(z10, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41352a(int i10) {
        b bVar = this.f37485c;
        if (bVar != null) {
            bVar.onDownloadProgress(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private File[] m41358a(File file) {
        return file.listFiles(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m41366a() {
        c cVar = this.f37484b;
        if (cVar != null) {
            cVar.cancel();
            this.f37484b = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m41365c(File file) {
        try {
            if (!file.exists()) {
                return false;
            }
            String absolutePath = file.getAbsolutePath();
            if (!C7725a.m41348a(absolutePath)) {
                return true;
            }
            System.load(absolutePath);
            return true;
        } catch (Throwable th2) {
            C7740a.m41416a("loadSoFile error: " + th2.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static String m41364c(String str) {
        int iLastIndexOf = str.lastIndexOf(47) + 1;
        int iLastIndexOf2 = str.lastIndexOf(46);
        if (iLastIndexOf2 != -1) {
            return str.substring(iLastIndexOf, iLastIndexOf2);
        }
        return str.substring(iLastIndexOf);
    }
}
