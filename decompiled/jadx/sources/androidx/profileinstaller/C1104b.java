package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import p298e5.C13272b;
import p298e5.C13273c;
import p298e5.C13279i;
import p298e5.C13280j;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.profileinstaller.b */
/* JADX INFO: loaded from: classes.dex */
public class C1104b {

    /* JADX INFO: renamed from: a */
    public final AssetManager f5027a;

    /* JADX INFO: renamed from: b */
    public final Executor f5028b;

    /* JADX INFO: renamed from: c */
    public final C1105c.c f5029c;

    /* JADX INFO: renamed from: e */
    public final File f5031e;

    /* JADX INFO: renamed from: f */
    public final String f5032f;

    /* JADX INFO: renamed from: g */
    public final String f5033g;

    /* JADX INFO: renamed from: h */
    public final String f5034h;

    /* JADX INFO: renamed from: j */
    public C13272b[] f5036j;

    /* JADX INFO: renamed from: k */
    public byte[] f5037k;

    /* JADX INFO: renamed from: i */
    public boolean f5035i = false;

    /* JADX INFO: renamed from: d */
    public final byte[] f5030d = m5798d();

    public C1104b(AssetManager assetManager, Executor executor, C1105c.c cVar, String str, String str2, String str3, File file) {
        this.f5027a = assetManager;
        this.f5028b = executor;
        this.f5029c = cVar;
        this.f5032f = str;
        this.f5033g = str2;
        this.f5034h = str3;
        this.f5031e = file;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m5798d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return C13280j.f74884a;
        }
        switch (i10) {
            case 26:
                return C13280j.f74887d;
            case 27:
                return C13280j.f74886c;
            case 28:
            case 29:
            case 30:
                return C13280j.f74885b;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5799j() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* JADX INFO: renamed from: b */
    public final C1104b m5800b(C13272b[] c13272bArr, byte[] bArr) {
        try {
            InputStream inputStreamM5804g = m5804g(this.f5027a, this.f5034h);
            if (inputStreamM5804g == null) {
                if (inputStreamM5804g != null) {
                    inputStreamM5804g.close();
                }
                return null;
            }
            try {
                this.f5036j = C13279i.m71532r(inputStreamM5804g, C13279i.m71530p(inputStreamM5804g, C13279i.f74883b), bArr, c13272bArr);
                inputStreamM5804g.close();
                return this;
            } catch (Throwable th2) {
                try {
                    inputStreamM5804g.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException e10) {
            this.f5029c.mo5784a(9, e10);
        } catch (IOException e11) {
            this.f5029c.mo5784a(7, e11);
        } catch (IllegalStateException e12) {
            this.f5036j = null;
            this.f5029c.mo5784a(8, e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5801c() {
        if (this.f5035i) {
            return;
        }
        C18248r0.m88772a("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    }

    /* JADX INFO: renamed from: e */
    public boolean m5802e() {
        if (this.f5030d == null) {
            m5807k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        boolean zExists = this.f5031e.exists();
        File file = this.f5031e;
        if (!zExists) {
            try {
                if (!file.createNewFile()) {
                    m5807k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                m5807k(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            m5807k(4, null);
            return false;
        }
        this.f5035i = true;
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final InputStream m5803f(AssetManager assetManager) {
        try {
            return m5804g(assetManager, this.f5033g);
        } catch (FileNotFoundException e10) {
            this.f5029c.mo5784a(6, e10);
            return null;
        } catch (IOException e11) {
            this.f5029c.mo5784a(7, e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final InputStream m5804g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f5029c.mo5785b(5, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public C1104b m5805h() {
        C1104b c1104bM5800b;
        m5801c();
        if (this.f5030d != null) {
            InputStream inputStreamM5803f = m5803f(this.f5027a);
            if (inputStreamM5803f != null) {
                this.f5036j = m5806i(inputStreamM5803f);
            }
            C13272b[] c13272bArr = this.f5036j;
            if (c13272bArr != null && m5799j() && (c1104bM5800b = m5800b(c13272bArr, this.f5030d)) != null) {
                return c1104bM5800b;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C13272b[] m5806i(InputStream inputStream) {
        try {
            try {
                try {
                    C13272b[] c13272bArrM71538x = C13279i.m71538x(inputStream, C13279i.m71530p(inputStream, C13279i.f74882a), this.f5032f);
                    try {
                        inputStream.close();
                        return c13272bArrM71538x;
                    } catch (IOException e10) {
                        this.f5029c.mo5784a(7, e10);
                        return c13272bArrM71538x;
                    }
                } catch (IllegalStateException e11) {
                    this.f5029c.mo5784a(8, e11);
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        this.f5029c.mo5784a(7, e12);
                    }
                    return null;
                }
            } catch (IOException e13) {
                this.f5029c.mo5784a(7, e13);
                inputStream.close();
                return null;
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f5029c.mo5784a(7, e14);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5807k(final int i10, final Object obj) {
        this.f5028b.execute(new Runnable() { // from class: e5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f74856a.f5029c.mo5784a(i10, obj);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public C1104b m5808l() {
        C13272b[] c13272bArr = this.f5036j;
        byte[] bArr = this.f5030d;
        if (c13272bArr != null && bArr != null) {
            m5801c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    C13279i.m71503F(byteArrayOutputStream, bArr);
                    if (!C13279i.m71500C(byteArrayOutputStream, bArr, c13272bArr)) {
                        this.f5029c.mo5784a(5, null);
                        this.f5036j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f5037k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f5036j = null;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                this.f5029c.mo5784a(7, e10);
            } catch (IllegalStateException e11) {
                this.f5029c.mo5784a(8, e11);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public boolean m5809m() {
        byte[] bArr = this.f5037k;
        if (bArr == null) {
            return false;
        }
        m5801c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f5031e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                C13273c.m71489l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                m5807k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f5037k = null;
                                this.f5036j = null;
                                return true;
                            } catch (Throwable th2) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                }
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                    throw th8;
                }
            } catch (FileNotFoundException e10) {
                m5807k(6, e10);
                this.f5037k = null;
                this.f5036j = null;
                return false;
            } catch (IOException e11) {
                m5807k(7, e11);
                this.f5037k = null;
                this.f5036j = null;
                return false;
            }
        } catch (Throwable th10) {
            this.f5037k = null;
            this.f5036j = null;
            throw th10;
        }
    }
}
