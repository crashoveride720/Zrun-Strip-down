package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p002a1.C0065d;

/* JADX INFO: renamed from: androidx.profileinstaller.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1106d {

    /* JADX INFO: renamed from: a */
    public static final C0065d<c> f5040a = C0065d.m271s();

    /* JADX INFO: renamed from: b */
    public static final Object f5041b = new Object();

    /* JADX INFO: renamed from: c */
    public static c f5042c = null;

    /* JADX INFO: renamed from: androidx.profileinstaller.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static PackageInfo m5824a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f5043a;

        /* JADX INFO: renamed from: b */
        public final int f5044b;

        /* JADX INFO: renamed from: c */
        public final long f5045c;

        /* JADX INFO: renamed from: d */
        public final long f5046d;

        public b(int i10, int i11, long j10, long j11) {
            this.f5043a = i10;
            this.f5044b = i11;
            this.f5045c = j10;
            this.f5046d = j11;
        }

        /* JADX INFO: renamed from: a */
        public static b m5825a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m5826b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f5043a);
                dataOutputStream.writeInt(this.f5044b);
                dataOutputStream.writeLong(this.f5045c);
                dataOutputStream.writeLong(this.f5046d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f5044b == bVar.f5044b && this.f5045c == bVar.f5045c && this.f5043a == bVar.f5043a && this.f5046d == bVar.f5046d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f5044b), Long.valueOf(this.f5045c), Integer.valueOf(this.f5043a), Long.valueOf(this.f5046d));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f5047a;

        /* JADX INFO: renamed from: b */
        public final boolean f5048b;

        /* JADX INFO: renamed from: c */
        public final boolean f5049c;

        /* JADX INFO: renamed from: d */
        public final boolean f5050d;

        public c(int i10, boolean z10, boolean z11, boolean z12) {
            this.f5047a = i10;
            this.f5049c = z11;
            this.f5048b = z10;
            this.f5050d = z12;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m5821a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.m5824a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static c m5822b(int i10, boolean z10, boolean z11, boolean z12) {
        c cVar = new c(i10, z10, z11, z12);
        f5042c = cVar;
        f5040a.mo250p(cVar);
        return f5042c;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX INFO: renamed from: c */
    public static c m5823c(Context context, boolean z10) {
        int i10;
        boolean z11;
        int i11;
        File file;
        boolean z12;
        File file2;
        long length;
        boolean z13;
        File file3;
        b bVarM5825a;
        b bVar;
        int i12;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        c cVar;
        if (!z10 && (cVar = f5042c) != null) {
            return cVar;
        }
        synchronized (f5041b) {
            if (z10) {
                i10 = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                assetFileDescriptorOpenFd.close();
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    long jM5821a = m5821a(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        bVarM5825a = b.m5825a(file3);
                    } else {
                        bVarM5825a = null;
                    }
                    if (bVarM5825a == null) {
                        if (!z11) {
                            i10 = 327680;
                        } else if (z12) {
                            i10 = 1;
                        } else if (z13) {
                            i10 = 2;
                        }
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10) {
                        i10 = 2;
                    }
                    if (bVarM5825a != null) {
                        i10 = 3;
                    }
                    int i13 = i10;
                    bVar = new b(1, i13, jM5821a, length);
                    if (bVarM5825a != null) {
                        bVar.m5826b(file3);
                    } else {
                        bVar.m5826b(file3);
                    }
                    return m5822b(i13, z12, z13, z11);
                }
                return m5822b(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT, false, false, z11);
            }
            c cVar2 = f5042c;
            if (cVar2 != null) {
                return cVar2;
            }
            i10 = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th2) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th2;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                z11 = false;
            }
            i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28 && i11 != 30) {
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length3 = file.length();
                if (file.exists() || length3 <= 0) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists() || length <= 0) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                try {
                    long jM5821a2 = m5821a(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            bVarM5825a = b.m5825a(file3);
                        } catch (IOException unused2) {
                            return m5822b(131072, z12, z13, z11);
                        }
                    } else {
                        bVarM5825a = null;
                    }
                    if (bVarM5825a == null && bVarM5825a.f5045c == jM5821a2 && (i12 = bVarM5825a.f5044b) != 2) {
                        i10 = i12;
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10 && z13 && i10 != 1) {
                        i10 = 2;
                    }
                    if (bVarM5825a != null && bVarM5825a.f5044b == 2 && i10 == 1 && length3 < bVarM5825a.f5046d) {
                        i10 = 3;
                    }
                    int i14 = i10;
                    bVar = new b(1, i14, jM5821a2, length);
                    if (bVarM5825a != null || !bVarM5825a.equals(bVar)) {
                        try {
                            bVar.m5826b(file3);
                        } catch (IOException unused3) {
                            i14 = 196608;
                        }
                    }
                    return m5822b(i14, z12, z13, z11);
                } catch (PackageManager.NameNotFoundException unused4) {
                    return m5822b(65536, z12, z13, z11);
                }
            }
            return m5822b(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT, false, false, z11);
            throw th;
        }
    }
}
