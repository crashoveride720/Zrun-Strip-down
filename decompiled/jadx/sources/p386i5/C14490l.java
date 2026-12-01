package p386i5;

import android.content.Context;
import android.util.Log;
import androidx.room.C1188c;
import androidx.room.InterfaceC1190d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.C15526s;
import p406j5.C14758b;
import p406j5.C14761e;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p552p5.C17391a;
import p614rp.C18248r0;
import p627sp.C18540n;
import p739xn.C20221e0;

/* JADX INFO: renamed from: i5.l */
/* JADX INFO: loaded from: classes.dex */
public final class C14490l implements InterfaceC15908d, InterfaceC1190d {

    /* JADX INFO: renamed from: a */
    public final Context f79627a;

    /* JADX INFO: renamed from: b */
    public final String f79628b;

    /* JADX INFO: renamed from: c */
    public final File f79629c;

    /* JADX INFO: renamed from: d */
    public final Callable<InputStream> f79630d;

    /* JADX INFO: renamed from: e */
    public final int f79631e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC15908d f79632f;

    /* JADX INFO: renamed from: g */
    public C1188c f79633g;

    /* JADX INFO: renamed from: h */
    public boolean f79634h;

    public C14490l(Context context, String str, File file, Callable<InputStream> callable, int i10, InterfaceC15908d interfaceC15908d) {
        context.getClass();
        interfaceC15908d.getClass();
        this.f79627a = context;
        this.f79628b = str;
        this.f79629c = file;
        this.f79630d = callable;
        this.f79631e = i10;
        this.f79632f = interfaceC15908d;
    }

    @Override // p474m5.InterfaceC15908d
    /* JADX INFO: renamed from: V0 */
    public InterfaceC15907c mo75780V0() {
        if (!this.f79634h) {
            m75816j(true);
            this.f79634h = true;
        }
        return mo6478g().mo75780V0();
    }

    /* JADX INFO: renamed from: c */
    public final void m75813c(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f79628b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f79627a.getAssets().open(this.f79628b));
            readableByteChannelNewChannel.getClass();
        } else if (this.f79629c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f79629c).getChannel();
            readableByteChannelNewChannel.getClass();
        } else {
            Callable<InputStream> callable = this.f79630d;
            if (callable == null) {
                C18248r0.m88772a("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
                return;
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel(callable.call());
                readableByteChannelNewChannel.getClass();
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f79627a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        channel.getClass();
        C14761e.m76530a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            C18540n.m89903a("Failed to create directories for ", file.getAbsolutePath());
            return;
        }
        m75814d(fileCreateTempFile, z10);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    @Override // p474m5.InterfaceC15908d, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        mo6478g().close();
        this.f79634h = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m75814d(File file, boolean z10) {
        C1188c c1188c = this.f79633g;
        if (c1188c == null) {
            C15526s.m79949m("databaseConfiguration");
            c1188c = null;
        }
        c1188c.getClass();
    }

    /* JADX INFO: renamed from: e */
    public final void m75815e(C1188c c1188c) {
        c1188c.getClass();
        this.f79633g = c1188c;
    }

    @Override // androidx.room.InterfaceC1190d
    /* JADX INFO: renamed from: g */
    public InterfaceC15908d mo6478g() {
        return this.f79632f;
    }

    @Override // p474m5.InterfaceC15908d
    public String getDatabaseName() {
        return mo6478g().getDatabaseName();
    }

    /* JADX INFO: renamed from: j */
    public final void m75816j(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            C18248r0.m88772a("Required value was null.");
            return;
        }
        File databasePath = this.f79627a.getDatabasePath(databaseName);
        C1188c c1188c = this.f79633g;
        C1188c c1188c2 = null;
        if (c1188c == null) {
            C15526s.m79949m("databaseConfiguration");
            c1188c = null;
        }
        C17391a c17391a = new C17391a(databaseName, this.f79627a.getFilesDir(), c1188c.f5522v);
        try {
            C17391a.m85068c(c17391a, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    m75813c(databasePath, z10);
                    c17391a.m85070d();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                int iM76512h = C14758b.m76512h(databasePath);
                if (iM76512h == this.f79631e) {
                    c17391a.m85070d();
                    return;
                }
                C1188c c1188c3 = this.f79633g;
                if (c1188c3 == null) {
                    C15526s.m79949m("databaseConfiguration");
                    c1188c3 = null;
                }
                if (c1188c3.f5504d.m6469d(iM76512h, this.f79631e) != null) {
                    c17391a.m85070d();
                    return;
                }
                C1188c c1188c4 = this.f79633g;
                if (c1188c4 == null) {
                    C15526s.m79949m("databaseConfiguration");
                } else {
                    c1188c2 = c1188c4;
                }
                if (c1188c2.m6445f(iM76512h, this.f79631e)) {
                    c17391a.m85070d();
                    return;
                }
                if (this.f79627a.deleteDatabase(databaseName)) {
                    try {
                        m75813c(databasePath, z10);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                c17391a.m85070d();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
                c17391a.m85070d();
                return;
            }
        } catch (Throwable th2) {
            c17391a.m85070d();
            throw th2;
        }
        c17391a.m85070d();
        throw th2;
    }

    @Override // p474m5.InterfaceC15908d
    public void setWriteAheadLoggingEnabled(boolean z10) {
        mo6478g().setWriteAheadLoggingEnabled(z10);
    }
}
