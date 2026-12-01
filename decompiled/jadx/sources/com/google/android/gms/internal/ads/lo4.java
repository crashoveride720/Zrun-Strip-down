package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class lo4 extends mp4 {

    /* JADX INFO: renamed from: e */
    public final AssetManager f52115e;

    /* JADX INFO: renamed from: f */
    public Uri f52116f;

    /* JADX INFO: renamed from: g */
    public InputStream f52117g;

    /* JADX INFO: renamed from: h */
    public long f52118h;

    /* JADX INFO: renamed from: i */
    public boolean f52119i;

    public lo4(Context context) {
        super(false);
        this.f52115e = context.getAssets();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws kn4 {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f52118h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new kn4(e10, 2000);
            }
        }
        InputStream inputStream = this.f52117g;
        String str = m93.f52494a;
        int i12 = inputStream.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f52118h;
        if (j11 != -1) {
            this.f52118h = j11 - ((long) i12);
        }
        m53063f(i12);
        return i12;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws kn4 {
        try {
            Uri uri = z15Var.f60662a;
            this.f52116f = uri;
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(WatchConstant.FAT_FS_ROOT)) {
                path = path.substring(1);
            }
            m53061d(z15Var);
            InputStream inputStreamOpen = this.f52115e.open(path, 1);
            this.f52117g = inputStreamOpen;
            long j10 = z15Var.f60666e;
            if (inputStreamOpen.skip(j10) < j10) {
                throw new kn4(null, 2008);
            }
            long j11 = z15Var.f60667f;
            if (j11 != -1) {
                this.f52118h = j11;
            } else {
                long jAvailable = this.f52117g.available();
                this.f52118h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f52118h = -1L;
                }
            }
            this.f52119i = true;
            m53062e(z15Var);
            return this.f52118h;
        } catch (kn4 e10) {
            throw e10;
        } catch (IOException e11) {
            throw new kn4(e11, true != (e11 instanceof FileNotFoundException) ? 2000 : 2005);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws kn4 {
        this.f52116f = null;
        try {
            try {
                InputStream inputStream = this.f52117g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f52117g = null;
                if (this.f52119i) {
                    this.f52119i = false;
                    m53064g();
                }
            } catch (IOException e10) {
                throw new kn4(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f52117g = null;
            if (this.f52119i) {
                this.f52119i = false;
                m53064g();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f52116f;
    }
}
