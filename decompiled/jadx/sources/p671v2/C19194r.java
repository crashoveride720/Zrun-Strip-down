package p671v2;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C19194r extends AbstractC19177b {

    /* JADX INFO: renamed from: e */
    public RandomAccessFile f97083e;

    /* JADX INFO: renamed from: f */
    public Uri f97084f;

    /* JADX INFO: renamed from: g */
    public long f97085g;

    /* JADX INFO: renamed from: h */
    public boolean f97086h;

    public C19194r() {
        super(false);
    }

    /* JADX INFO: renamed from: s */
    public static RandomAccessFile m92726s(Uri uri) throws a {
        int i10 = UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND;
        try {
            return new RandomAccessFile((String) C18598a.m90016e(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new a(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
            }
            if (!(e10.getCause() instanceof ErrnoException) || ((ErrnoException) e10.getCause()).errno != OsConstants.EACCES) {
                i10 = 2005;
            }
            throw new a(e10, i10);
        } catch (SecurityException e11) {
            throw new a(e11, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND);
        } catch (RuntimeException e12) {
            throw new a(e12, 2000);
        }
    }

    @Override // p671v2.InterfaceC19182f
    public void close() throws a {
        this.f97084f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f97083e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f97083e = null;
                if (this.f97086h) {
                    this.f97086h = false;
                    m92675p();
                }
            } catch (IOException e10) {
                throw new a(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f97083e = null;
            if (this.f97086h) {
                this.f97086h = false;
                m92675p();
            }
            throw th2;
        }
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        return this.f97084f;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws a {
        Uri uri = c19189m.f97022a;
        this.f97084f = uri;
        m92676q(c19189m);
        RandomAccessFile randomAccessFileM92726s = m92726s(uri);
        this.f97083e = randomAccessFileM92726s;
        try {
            randomAccessFileM92726s.seek(c19189m.f97028g);
            long length = c19189m.f97029h;
            if (length == -1) {
                length = this.f97083e.length() - c19189m.f97028g;
            }
            this.f97085g = length;
            if (length < 0) {
                throw new a(null, null, 2008);
            }
            this.f97086h = true;
            m92677r(c19189m);
            return this.f97085g;
        } catch (IOException e10) {
            throw new a(e10, 2000);
        }
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f97085g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) C18643w0.m90423h(this.f97083e)).read(bArr, i10, (int) Math.min(this.f97085g, i11));
            if (i12 > 0) {
                this.f97085g -= (long) i12;
                m92674o(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new a(e10, 2000);
        }
    }

    /* JADX INFO: renamed from: v2.r$a */
    public static class a extends C19186j {
        public a(Throwable th2, int i10) {
            super(th2, i10);
        }

        public a(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }
    }
}
