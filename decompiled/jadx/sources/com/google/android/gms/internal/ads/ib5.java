package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public final class ib5 extends mp4 {

    /* JADX INFO: renamed from: e */
    public RandomAccessFile f49828e;

    /* JADX INFO: renamed from: f */
    public Uri f49829f;

    /* JADX INFO: renamed from: g */
    public long f49830g;

    /* JADX INFO: renamed from: h */
    public boolean f49831h;

    public ib5() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws ia5 {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f49830g;
        if (j10 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f49828e;
            String str = m93.f52494a;
            int i12 = randomAccessFile.read(bArr, i10, (int) Math.min(j10, i11));
            if (i12 > 0) {
                this.f49830g -= (long) i12;
                m53063f(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new ia5(e10, 2000);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws ia5 {
        Uri uri = z15Var.f60662a;
        this.f49829f = uri;
        m53061d(z15Var);
        int i10 = UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND;
        try {
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f49828e = randomAccessFile;
            try {
                long j10 = z15Var.f60666e;
                randomAccessFile.seek(j10);
                long length = z15Var.f60667f;
                if (length == -1) {
                    length = this.f49828e.length() - j10;
                }
                this.f49830g = length;
                if (length < 0) {
                    throw new ia5(null, null, 2008);
                }
                this.f49831h = true;
                m53062e(z15Var);
                return this.f49830g;
            } catch (IOException e10) {
                throw new ia5(e10, 2000);
            }
        } catch (FileNotFoundException e11) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new ia5(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e11, 1004);
            }
            if (!(e11.getCause() instanceof ErrnoException) || ((ErrnoException) e11.getCause()).errno != OsConstants.EACCES) {
                i10 = 2005;
            }
            throw new ia5(e11, i10);
        } catch (SecurityException e12) {
            throw new ia5(e12, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND);
        } catch (RuntimeException e13) {
            throw new ia5(e13, 2000);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws ia5 {
        this.f49829f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f49828e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f49828e = null;
                if (this.f49831h) {
                    this.f49831h = false;
                    m53064g();
                }
            } catch (IOException e10) {
                throw new ia5(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f49828e = null;
            if (this.f49831h) {
                this.f49831h = false;
                m53064g();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f49829f;
    }
}
