package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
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
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class li5 extends mp4 {

    /* JADX INFO: renamed from: e */
    public final Context f52015e;

    /* JADX INFO: renamed from: f */
    public z15 f52016f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f52017g;

    /* JADX INFO: renamed from: h */
    public InputStream f52018h;

    /* JADX INFO: renamed from: i */
    public long f52019i;

    /* JADX INFO: renamed from: j */
    public boolean f52020j;

    public li5(Context context) {
        super(false);
        this.f52015e = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: h */
    public static AssetFileDescriptor m52302h(Context context, z15 z15Var) throws ki5 {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = z15Var.f60662a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                int size = pathSegments.size();
                StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 61);
                sb2.append("rawresource:// URI must have exactly one path element, found ");
                sb2.append(size);
                throw new ki5(sb2.toString());
            }
            identifier = m52303i(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                String scheme = uriNormalizeScheme.getScheme();
                StringBuilder sb3 = new StringBuilder(String.valueOf(scheme).length() + 62);
                sb3.append("Unsupported URI scheme (");
                sb3.append(scheme);
                sb3.append("). Only android.resource is supported.");
                throw new ki5(sb3.toString(), null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith(WatchConstant.FAT_FS_ROOT)) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new ki5("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (path.matches("\\d+")) {
                identifier = m52303i(path);
            } else {
                StringBuilder sb4 = new StringBuilder(packageName.length() + 1 + path.length());
                sb4.append(packageName);
                sb4.append(SystemInfoUtil.COLON);
                sb4.append(path);
                identifier = resourcesForApplication.getIdentifier(sb4.toString(), "raw", null);
                if (identifier == 0) {
                    throw new ki5("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new ki5("Resource is compressed: ".concat(String.valueOf(uriNormalizeScheme)), null, 2000);
        } catch (Resources.NotFoundException e11) {
            throw new ki5(null, e11, 2005);
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m52303i(String str) throws ki5 {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new ki5("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws ki5 {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f52019i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new ki5(null, e10, 2000);
            }
        }
        InputStream inputStream = this.f52018h;
        String str = m93.f52494a;
        int i12 = inputStream.read(bArr, i10, i11);
        long j11 = this.f52019i;
        if (i12 == -1) {
            if (j11 == -1) {
                return -1;
            }
            throw new ki5("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        if (j11 != -1) {
            this.f52019i = j11 - ((long) i12);
        }
        m53063f(i12);
        return i12;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws ki5 {
        long size;
        this.f52016f = z15Var;
        m53061d(z15Var);
        AssetFileDescriptor assetFileDescriptorM52302h = m52302h(this.f52015e, z15Var);
        this.f52017g = assetFileDescriptorM52302h;
        long length = assetFileDescriptorM52302h.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f52017g.getFileDescriptor());
        this.f52018h = fileInputStream;
        if (length != -1) {
            try {
                if (z15Var.f60666e > length) {
                    throw new ki5(null, null, 2008);
                }
            } catch (ki5 e10) {
                throw e10;
            } catch (IOException e11) {
                throw new ki5(null, e11, 2000);
            }
        }
        long startOffset = this.f52017g.getStartOffset();
        long j10 = z15Var.f60666e;
        long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
        if (jSkip != j10) {
            throw new ki5(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f52019i = -1L;
                size = -1;
            } else {
                size = channel.size() - channel.position();
                this.f52019i = size;
                if (size < 0) {
                    throw new ki5(null, null, 2008);
                }
            }
        } else {
            size = length - jSkip;
            this.f52019i = size;
            if (size < 0) {
                throw new vy4(2008);
            }
        }
        long j11 = z15Var.f60667f;
        if (j11 != -1) {
            this.f52019i = size == -1 ? j11 : Math.min(size, j11);
        }
        this.f52020j = true;
        m53062e(z15Var);
        return j11 != -1 ? j11 : this.f52019i;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws ki5 {
        this.f52016f = null;
        try {
            try {
                try {
                    InputStream inputStream = this.f52018h;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    this.f52018h = null;
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f52017g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f52017g = null;
                        if (this.f52020j) {
                            this.f52020j = false;
                            m53064g();
                        }
                    } catch (IOException e10) {
                        throw new ki5(null, e10, 2000);
                    }
                } catch (IOException e11) {
                    throw new ki5(null, e11, 2000);
                }
            } catch (Throwable th2) {
                this.f52018h = null;
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f52017g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f52017g = null;
                    if (this.f52020j) {
                        this.f52020j = false;
                        m53064g();
                    }
                    throw th2;
                } catch (IOException e12) {
                    throw new ki5(null, e12, 2000);
                }
            }
        } catch (Throwable th3) {
            this.f52017g = null;
            if (this.f52020j) {
                this.f52020j = false;
                m53064g();
            }
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        z15 z15Var = this.f52016f;
        if (z15Var != null) {
            return z15Var.f60662a;
        }
        return null;
    }
}
