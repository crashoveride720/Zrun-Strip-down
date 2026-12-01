package com.google.android.gms.internal.ads;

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

/* JADX INFO: loaded from: classes4.dex */
public final class ru4 extends mp4 {

    /* JADX INFO: renamed from: e */
    public final ContentResolver f55821e;

    /* JADX INFO: renamed from: f */
    public Uri f55822f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f55823g;

    /* JADX INFO: renamed from: h */
    public FileInputStream f55824h;

    /* JADX INFO: renamed from: i */
    public long f55825i;

    /* JADX INFO: renamed from: j */
    public boolean f55826j;

    public ru4(Context context) {
        super(false);
        this.f55821e = context.getContentResolver();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws qt4 {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f55825i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new qt4(e10, 2000);
            }
        }
        FileInputStream fileInputStream = this.f55824h;
        String str = m93.f52494a;
        int i12 = fileInputStream.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f55825i;
        if (j11 != -1) {
            this.f55825i = j11 - ((long) i12);
        }
        m53063f(i12);
        return i12;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws qt4 {
        int i10;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        try {
            try {
                Uri uriNormalizeScheme = z15Var.f60662a.normalizeScheme();
                this.f55822f = uriNormalizeScheme;
                m53061d(z15Var);
                if (Objects.equals(uriNormalizeScheme.getScheme(), "content")) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = this.f55821e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = this.f55821e.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f55823g = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    String strValueOf = String.valueOf(uriNormalizeScheme);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                    sb2.append("Could not open file descriptor for: ");
                    sb2.append(strValueOf);
                    IOException iOException = new IOException(sb2.toString());
                    i10 = 2000;
                    try {
                        throw new qt4(iOException, 2000);
                    } catch (IOException e10) {
                        e = e10;
                        throw new qt4(e, true != (e instanceof FileNotFoundException) ? i10 : 2005);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f55824h = fileInputStream;
                if (length != -1 && z15Var.f60666e > length) {
                    throw new qt4(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long j10 = z15Var.f60666e;
                long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
                if (jSkip != j10) {
                    throw new qt4(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f55825i = -1L;
                        jPosition = -1;
                    } else {
                        jPosition = size - channel.position();
                        this.f55825i = jPosition;
                        if (jPosition < 0) {
                            throw new qt4(null, 2008);
                        }
                    }
                } else {
                    jPosition = length - jSkip;
                    this.f55825i = jPosition;
                    if (jPosition < 0) {
                        throw new qt4(null, 2008);
                    }
                }
                long j11 = z15Var.f60667f;
                if (j11 != -1) {
                    this.f55825i = jPosition == -1 ? j11 : Math.min(jPosition, j11);
                }
                this.f55826j = true;
                m53062e(z15Var);
                return j11 != -1 ? j11 : this.f55825i;
            } catch (IOException e11) {
                e = e11;
                i10 = 2000;
            }
        } catch (qt4 e12) {
            throw e12;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws qt4 {
        this.f55822f = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream = this.f55824h;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    this.f55824h = null;
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f55823g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f55823g = null;
                        if (this.f55826j) {
                            this.f55826j = false;
                            m53064g();
                        }
                    } catch (IOException e10) {
                        throw new qt4(e10, 2000);
                    }
                } catch (IOException e11) {
                    throw new qt4(e11, 2000);
                }
            } catch (Throwable th2) {
                this.f55824h = null;
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f55823g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f55823g = null;
                    if (this.f55826j) {
                        this.f55826j = false;
                        m53064g();
                    }
                    throw th2;
                } catch (IOException e12) {
                    throw new qt4(e12, 2000);
                }
            }
        } catch (Throwable th3) {
            this.f55823g = null;
            if (this.f55826j) {
                this.f55826j = false;
                m53064g();
            }
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f55822f;
    }
}
