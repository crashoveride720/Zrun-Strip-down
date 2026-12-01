package p671v2;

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
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C19201y extends AbstractC19177b {

    /* JADX INFO: renamed from: e */
    public final Context f97098e;

    /* JADX INFO: renamed from: f */
    public C19189m f97099f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f97100g;

    /* JADX INFO: renamed from: h */
    public InputStream f97101h;

    /* JADX INFO: renamed from: i */
    public long f97102i;

    /* JADX INFO: renamed from: j */
    public boolean f97103j;

    public C19201y(Context context) {
        super(false);
        this.f97098e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    /* JADX INFO: renamed from: s */
    public static AssetFileDescriptor m92733s(Context context, C19189m c19189m) throws a {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = c19189m.f97022a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new a("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = m92734t(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) C18598a.m90016e(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith(WatchConstant.FAT_FS_ROOT)) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = m92734t(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + SystemInfoUtil.COLON + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new a("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new a("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e11) {
            throw new a(null, e11, 2005);
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m92734t(String str) throws a {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new a("Resource identifier must be an integer.", null, 1004);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p671v2.InterfaceC19182f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws a {
        this.f97099f = null;
        try {
            InputStream inputStream = this.f97101h;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f97101h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f97100g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f97100g = null;
                    if (this.f97103j) {
                        this.f97103j = false;
                        m92675p();
                    }
                } catch (IOException e10) {
                    throw new a(null, e10, 2000);
                }
            } catch (Throwable th2) {
                this.f97100g = null;
                if (this.f97103j) {
                    this.f97103j = false;
                    m92675p();
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new a(null, e11, 2000);
        }
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        C19189m c19189m = this.f97099f;
        if (c19189m != null) {
            return c19189m.f97022a;
        }
        return null;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws a {
        this.f97099f = c19189m;
        m92676q(c19189m);
        AssetFileDescriptor assetFileDescriptorM92733s = m92733s(this.f97098e, c19189m);
        this.f97100g = assetFileDescriptorM92733s;
        long length = assetFileDescriptorM92733s.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f97100g.getFileDescriptor());
        this.f97101h = fileInputStream;
        if (length != -1) {
            try {
                if (c19189m.f97028g > length) {
                    throw new a(null, null, 2008);
                }
            } catch (a e10) {
                throw e10;
            } catch (IOException e11) {
                throw new a(null, e11, 2000);
            }
        }
        long startOffset = this.f97100g.getStartOffset();
        long jSkip = fileInputStream.skip(c19189m.f97028g + startOffset) - startOffset;
        if (jSkip != c19189m.f97028g) {
            throw new a(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f97102i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f97102i = size;
                if (size < 0) {
                    throw new a(null, null, 2008);
                }
            }
        } else {
            long j10 = length - jSkip;
            this.f97102i = j10;
            if (j10 < 0) {
                throw new C19186j(2008);
            }
        }
        long jMin = c19189m.f97029h;
        if (jMin != -1) {
            long j11 = this.f97102i;
            if (j11 != -1) {
                jMin = Math.min(j11, jMin);
            }
            this.f97102i = jMin;
        }
        this.f97103j = true;
        m92677r(c19189m);
        long j12 = c19189m.f97029h;
        return j12 != -1 ? j12 : this.f97102i;
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f97102i;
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
        int i12 = ((InputStream) C18643w0.m90423h(this.f97101h)).read(bArr, i10, i11);
        long j11 = this.f97102i;
        if (i12 == -1) {
            if (j11 == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        if (j11 != -1) {
            this.f97102i = j11 - ((long) i12);
        }
        m92674o(i12);
        return i12;
    }

    /* JADX INFO: renamed from: v2.y$a */
    public static class a extends C19186j {
        @Deprecated
        public a(String str) {
            super(str, null, 2000);
        }

        public a(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }
    }
}
