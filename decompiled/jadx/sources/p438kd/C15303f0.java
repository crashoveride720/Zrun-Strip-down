package p438kd;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: kd.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15303f0 extends AbstractC15302f {

    /* JADX INFO: renamed from: e */
    public final Resources f82746e;

    /* JADX INFO: renamed from: f */
    public final String f82747f;

    /* JADX INFO: renamed from: g */
    public Uri f82748g;

    /* JADX INFO: renamed from: h */
    public AssetFileDescriptor f82749h;

    /* JADX INFO: renamed from: i */
    public InputStream f82750i;

    /* JADX INFO: renamed from: j */
    public long f82751j;

    /* JADX INFO: renamed from: k */
    public boolean f82752k;

    /* JADX INFO: renamed from: kd.f0$a */
    public static class a extends C15318o {
        public a(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }
    }

    public C15303f0(Context context) {
        super(false);
        this.f82746e = context.getResources();
        this.f82747f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i10) {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("rawresource:///");
        sb2.append(i10);
        return Uri.parse(sb2.toString());
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p438kd.InterfaceC15317n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws a {
        this.f82748g = null;
        try {
            InputStream inputStream = this.f82750i;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f82750i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f82749h;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f82749h = null;
                    if (this.f82752k) {
                        this.f82752k = false;
                        m79198o();
                    }
                } catch (IOException e10) {
                    throw new a(null, e10, 2000);
                }
            } catch (Throwable th2) {
                this.f82749h = null;
                if (this.f82752k) {
                    this.f82752k = false;
                    m79198o();
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new a(null, e11, 2000);
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f82748g;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws a {
        int identifier;
        Uri uri = c15321r.f82795a;
        this.f82748g = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) C15678a.m80393e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) C15678a.m80393e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) C15678a.m80393e(uri.getPath());
            if (strSubstring.startsWith(WatchConstant.FAT_FS_ROOT)) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            String strConcat = TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(SystemInfoUtil.COLON);
            identifier = this.f82746e.getIdentifier(strSubstring.length() != 0 ? strConcat.concat(strSubstring) : new String(strConcat), "raw", this.f82747f);
            if (identifier == 0) {
                throw new a("Resource not found.", null, 2005);
            }
        }
        m79199p(c15321r);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f82746e.openRawResourceFd(identifier);
            this.f82749h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 24);
                sb2.append("Resource is compressed: ");
                sb2.append(strValueOf);
                throw new a(sb2.toString(), null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f82750i = fileInputStream;
            if (length != -1) {
                try {
                    if (c15321r.f82801g > length) {
                        throw new a(null, null, 2008);
                    }
                } catch (a e10) {
                    throw e10;
                } catch (IOException e11) {
                    throw new a(null, e11, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(c15321r.f82801g + startOffset) - startOffset;
            if (jSkip != c15321r.f82801g) {
                throw new a(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f82751j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f82751j = size;
                    if (size < 0) {
                        throw new a(null, null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f82751j = j10;
                if (j10 < 0) {
                    throw new C15318o(2008);
                }
            }
            long jMin = c15321r.f82802h;
            if (jMin != -1) {
                long j11 = this.f82751j;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f82751j = jMin;
            }
            this.f82752k = true;
            m79200q(c15321r);
            long j12 = c15321r.f82802h;
            return j12 != -1 ? j12 : this.f82751j;
        } catch (Resources.NotFoundException e12) {
            throw new a(null, e12, 2005);
        }
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f82751j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new a(null, e10, 2000);
            }
        }
        int i12 = ((InputStream) C15703m0.m80634j(this.f82750i)).read(bArr, i10, i11);
        long j11 = this.f82751j;
        if (i12 == -1) {
            if (j11 == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        if (j11 != -1) {
            this.f82751j = j11 - ((long) i12);
        }
        m79197n(i12);
        return i12;
    }
}
