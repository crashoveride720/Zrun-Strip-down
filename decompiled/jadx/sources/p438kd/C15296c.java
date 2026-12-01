package p438kd;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: kd.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C15296c extends AbstractC15302f {

    /* JADX INFO: renamed from: e */
    public final AssetManager f82703e;

    /* JADX INFO: renamed from: f */
    public Uri f82704f;

    /* JADX INFO: renamed from: g */
    public InputStream f82705g;

    /* JADX INFO: renamed from: h */
    public long f82706h;

    /* JADX INFO: renamed from: i */
    public boolean f82707i;

    /* JADX INFO: renamed from: kd.c$a */
    public static final class a extends C15318o {
        public a(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public C15296c(Context context) {
        super(false);
        this.f82703e = context.getAssets();
    }

    @Override // p438kd.InterfaceC15317n
    public void close() throws a {
        this.f82704f = null;
        try {
            try {
                InputStream inputStream = this.f82705g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f82705g = null;
                if (this.f82707i) {
                    this.f82707i = false;
                    m79198o();
                }
            } catch (IOException e10) {
                throw new a(e10, 2000);
            }
        } catch (Throwable th2) {
            this.f82705g = null;
            if (this.f82707i) {
                this.f82707i = false;
                m79198o();
            }
            throw th2;
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f82704f;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws a {
        try {
            Uri uri = c15321r.f82795a;
            this.f82704f = uri;
            String strSubstring = (String) C15678a.m80393e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(WatchConstant.FAT_FS_ROOT)) {
                strSubstring = strSubstring.substring(1);
            }
            m79199p(c15321r);
            InputStream inputStreamOpen = this.f82703e.open(strSubstring, 1);
            this.f82705g = inputStreamOpen;
            if (inputStreamOpen.skip(c15321r.f82801g) < c15321r.f82801g) {
                throw new a(null, 2008);
            }
            long j10 = c15321r.f82802h;
            if (j10 != -1) {
                this.f82706h = j10;
            } else {
                long jAvailable = this.f82705g.available();
                this.f82706h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f82706h = -1L;
                }
            }
            this.f82707i = true;
            m79200q(c15321r);
            return this.f82706h;
        } catch (a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new a(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f82706h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new a(e10, 2000);
            }
        }
        int i12 = ((InputStream) C15703m0.m80634j(this.f82705g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f82706h;
        if (j11 != -1) {
            this.f82706h = j11 - ((long) i12);
        }
        m79197n(i12);
        return i12;
    }
}
