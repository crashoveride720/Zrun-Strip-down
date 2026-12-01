package p438kd;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: kd.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15293a0 extends AbstractC15302f {

    /* JADX INFO: renamed from: e */
    public RandomAccessFile f82690e;

    /* JADX INFO: renamed from: f */
    public Uri f82691f;

    /* JADX INFO: renamed from: g */
    public long f82692g;

    /* JADX INFO: renamed from: h */
    public boolean f82693h;

    /* JADX INFO: renamed from: kd.a0$a */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static boolean m79140b(Throwable th2) {
            return (th2 instanceof ErrnoException) && ((ErrnoException) th2).errno == OsConstants.EACCES;
        }
    }

    public C15293a0() {
        super(false);
    }

    /* JADX INFO: renamed from: r */
    public static RandomAccessFile m79137r(Uri uri) throws b {
        int i10 = UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND;
        try {
            return new RandomAccessFile((String) C15678a.m80393e(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
            }
            if (C15703m0.f83822a < 21 || !a.m79140b(e10.getCause())) {
                i10 = 2005;
            }
            throw new b(e10, i10);
        } catch (SecurityException e11) {
            throw new b(e11, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND);
        } catch (RuntimeException e12) {
            throw new b(e12, 2000);
        }
    }

    @Override // p438kd.InterfaceC15317n
    public void close() throws b {
        this.f82691f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f82690e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f82690e = null;
                if (this.f82693h) {
                    this.f82693h = false;
                    m79198o();
                }
            } catch (IOException e10) {
                throw new b(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f82690e = null;
            if (this.f82693h) {
                this.f82693h = false;
                m79198o();
            }
            throw th2;
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f82691f;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws b {
        Uri uri = c15321r.f82795a;
        this.f82691f = uri;
        m79199p(c15321r);
        RandomAccessFile randomAccessFileM79137r = m79137r(uri);
        this.f82690e = randomAccessFileM79137r;
        try {
            randomAccessFileM79137r.seek(c15321r.f82801g);
            long length = c15321r.f82802h;
            if (length == -1) {
                length = this.f82690e.length() - c15321r.f82801g;
            }
            this.f82692g = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.f82693h = true;
            m79200q(c15321r);
            return this.f82692g;
        } catch (IOException e10) {
            throw new b(e10, 2000);
        }
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws b {
        if (i11 == 0) {
            return 0;
        }
        if (this.f82692g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) C15703m0.m80634j(this.f82690e)).read(bArr, i10, (int) Math.min(this.f82692g, i11));
            if (i12 > 0) {
                this.f82692g -= (long) i12;
                m79197n(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new b(e10, 2000);
        }
    }

    /* JADX INFO: renamed from: kd.a0$b */
    public static class b extends C15318o {
        public b(Throwable th2, int i10) {
            super(th2, i10);
        }

        public b(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }
    }
}
