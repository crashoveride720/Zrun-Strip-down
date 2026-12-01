package p677v8;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p365h9.C14197l;

/* JADX INFO: renamed from: v8.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C19264t {

    /* JADX INFO: renamed from: e */
    public static final boolean f97288e;

    /* JADX INFO: renamed from: f */
    public static final boolean f97289f;

    /* JADX INFO: renamed from: g */
    public static final File f97290g;

    /* JADX INFO: renamed from: h */
    public static volatile C19264t f97291h;

    /* JADX INFO: renamed from: b */
    public int f97293b;

    /* JADX INFO: renamed from: c */
    public boolean f97294c = true;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f97295d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final int f97292a = 20000;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f97288e = i10 < 29;
        f97289f = i10 >= 28;
        f97290g = new File("/proc/self/fd");
    }

    /* JADX INFO: renamed from: b */
    public static C19264t m92998b() {
        if (f97291h == null) {
            synchronized (C19264t.class) {
                try {
                    if (f97291h == null) {
                        f97291h = new C19264t();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f97291h;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m92999e() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m93000a() {
        return f97288e && !this.f97295d.get();
    }

    /* JADX INFO: renamed from: c */
    public final int m93001c() {
        if (m92999e()) {
            return 500;
        }
        return this.f97292a;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m93002d() {
        try {
            boolean z10 = true;
            int i10 = this.f97293b + 1;
            this.f97293b = i10;
            if (i10 >= 50) {
                this.f97293b = 0;
                int length = f97290g.list().length;
                long jM93001c = m93001c();
                if (length >= jM93001c) {
                    z10 = false;
                }
                this.f97294c = z10;
                if (!z10 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM93001c);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f97294c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m93003f(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!f97289f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m93000a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if (i10 < 0 || i11 < 0) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        }
        if (m93002d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: g */
    public boolean m93004g(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zM93003f = m93003f(i10, i11, z10, z11);
        if (zM93003f) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM93003f;
    }

    /* JADX INFO: renamed from: h */
    public void m93005h() {
        C14197l.m74659b();
        this.f97295d.set(true);
    }
}
