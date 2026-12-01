package p438kd;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p456ld.C15703m0;

/* JADX INFO: renamed from: kd.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C15312k extends AbstractC15302f {

    /* JADX INFO: renamed from: e */
    public final ContentResolver f82769e;

    /* JADX INFO: renamed from: f */
    public Uri f82770f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f82771g;

    /* JADX INFO: renamed from: h */
    public FileInputStream f82772h;

    /* JADX INFO: renamed from: i */
    public long f82773i;

    /* JADX INFO: renamed from: j */
    public boolean f82774j;

    /* JADX INFO: renamed from: kd.k$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m79216a(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", C15304g.m79201a().addSupportedVideoMimeType("video/hevc").addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }

    /* JADX INFO: renamed from: kd.k$b */
    public static class b extends C15318o {
        public b(IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public C15312k(Context context) {
        super(false);
        this.f82769e = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p438kd.InterfaceC15317n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws b {
        this.f82770f = null;
        try {
            FileInputStream fileInputStream = this.f82772h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f82772h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f82771g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f82771g = null;
                    if (this.f82774j) {
                        this.f82774j = false;
                        m79198o();
                    }
                } catch (IOException e10) {
                    throw new b(e10, 2000);
                }
            } catch (Throwable th2) {
                this.f82771g = null;
                if (this.f82774j) {
                    this.f82774j = false;
                    m79198o();
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new b(e11, 2000);
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f82770f;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws b {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = c15321r.f82795a;
            this.f82770f = uri;
            m79199p(c15321r);
            if ("content".equals(c15321r.f82795a.getScheme())) {
                Bundle bundle = new Bundle();
                if (C15703m0.f83822a >= 31) {
                    a.m79216a(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = this.f82769e.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f82769e.openAssetFileDescriptor(uri, "r");
            }
            this.f82771g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                sb2.append("Could not open file descriptor for: ");
                sb2.append(strValueOf);
                throw new b(new IOException(sb2.toString()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f82772h = fileInputStream;
            if (length != -1 && c15321r.f82801g > length) {
                throw new b(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(c15321r.f82801g + startOffset) - startOffset;
            if (jSkip != c15321r.f82801g) {
                throw new b(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f82773i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f82773i = jPosition;
                    if (jPosition < 0) {
                        throw new b(null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f82773i = j10;
                if (j10 < 0) {
                    throw new b(null, 2008);
                }
            }
            long jMin = c15321r.f82802h;
            if (jMin != -1) {
                long j11 = this.f82773i;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f82773i = jMin;
            }
            this.f82774j = true;
            m79200q(c15321r);
            long j12 = c15321r.f82802h;
            return j12 != -1 ? j12 : this.f82773i;
        } catch (b e10) {
            throw e10;
        } catch (IOException e11) {
            throw new b(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws b {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f82773i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new b(e10, 2000);
            }
        }
        int i12 = ((FileInputStream) C15703m0.m80634j(this.f82772h)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f82773i;
        if (j11 != -1) {
            this.f82773i = j11 - ((long) i12);
        }
        m79197n(i12);
        return i12;
    }
}
