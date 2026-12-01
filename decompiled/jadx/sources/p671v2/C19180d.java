package p671v2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C19180d extends AbstractC19177b {

    /* JADX INFO: renamed from: e */
    public final ContentResolver f96998e;

    /* JADX INFO: renamed from: f */
    public Uri f96999f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f97000g;

    /* JADX INFO: renamed from: h */
    public FileInputStream f97001h;

    /* JADX INFO: renamed from: i */
    public long f97002i;

    /* JADX INFO: renamed from: j */
    public boolean f97003j;

    /* JADX INFO: renamed from: v2.d$a */
    public static class a extends C19186j {
        public a(IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public C19180d(Context context) {
        super(false);
        this.f96998e = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p671v2.InterfaceC19182f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws a {
        this.f96999f = null;
        try {
            FileInputStream fileInputStream = this.f97001h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f97001h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f97000g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f97000g = null;
                    if (this.f97003j) {
                        this.f97003j = false;
                        m92675p();
                    }
                } catch (IOException e10) {
                    throw new a(e10, 2000);
                }
            } catch (Throwable th2) {
                this.f97000g = null;
                if (this.f97003j) {
                    this.f97003j = false;
                    m92675p();
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new a(e11, 2000);
        }
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        return this.f96999f;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws a {
        int i10;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uriNormalizeScheme = c19189m.f97022a.normalizeScheme();
                this.f96999f = uriNormalizeScheme;
                m92676q(c19189m);
                if (Objects.equals(uriNormalizeScheme.getScheme(), "content")) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = this.f96998e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = this.f96998e.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f97000g = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i10 = 2000;
                    try {
                        throw new a(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e10) {
                        e = e10;
                        throw new a(e, e instanceof FileNotFoundException ? 2005 : i10);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f97001h = fileInputStream;
                if (length != -1 && c19189m.f97028g > length) {
                    throw new a(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(c19189m.f97028g + startOffset) - startOffset;
                if (jSkip != c19189m.f97028g) {
                    throw new a(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f97002i = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f97002i = jPosition;
                        if (jPosition < 0) {
                            throw new a(null, 2008);
                        }
                    }
                } else {
                    long j10 = length - jSkip;
                    this.f97002i = j10;
                    if (j10 < 0) {
                        throw new a(null, 2008);
                    }
                }
                long jMin = c19189m.f97029h;
                if (jMin != -1) {
                    long j11 = this.f97002i;
                    if (j11 != -1) {
                        jMin = Math.min(j11, jMin);
                    }
                    this.f97002i = jMin;
                }
                this.f97003j = true;
                m92677r(c19189m);
                long j12 = c19189m.f97029h;
                return j12 != -1 ? j12 : this.f97002i;
            } catch (IOException e11) {
                e = e11;
                i10 = 2000;
            }
        } catch (a e12) {
            throw e12;
        }
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f97002i;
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
        int i12 = ((FileInputStream) C18643w0.m90423h(this.f97001h)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f97002i;
        if (j11 != -1) {
            this.f97002i = j11 - ((long) i12);
        }
        m92674o(i12);
        return i12;
    }
}
