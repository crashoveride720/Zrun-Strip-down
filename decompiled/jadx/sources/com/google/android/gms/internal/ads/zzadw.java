package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes4.dex */
public final class zzadw extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final HandlerThreadC8806b3 zzd;
    private boolean zze;

    public /* synthetic */ zzadw(HandlerThreadC8806b3 handlerThreadC8806b3, SurfaceTexture surfaceTexture, boolean z10, byte[] bArr) {
        super(surfaceTexture);
        this.zzd = handlerThreadC8806b3;
        this.zza = z10;
    }

    public static synchronized boolean zza(Context context) {
        int i10;
        if (!zzc) {
            try {
                if (iz1.m50985a(context)) {
                    i10 = iz1.m50986b() ? 1 : 2;
                } else {
                    i10 = 0;
                }
            } catch (hy1 e10) {
                t82.m56037e("PlaceholderSurface", "Failed to determine secure mode due to GL error: ".concat(String.valueOf(e10.getMessage())));
            }
            zzb = i10;
            zzc = true;
        }
        return zzb != 0;
    }

    public static zzadw zzb(Context context, boolean z10) {
        boolean z11 = true;
        if (z10 && !zza(context)) {
            z11 = false;
        }
        g64.m49637h(z11);
        return new HandlerThreadC8806b3().m46804a(z10 ? zzb : 0);
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        HandlerThreadC8806b3 handlerThreadC8806b3 = this.zzd;
        synchronized (handlerThreadC8806b3) {
            try {
                if (!this.zze) {
                    handlerThreadC8806b3.m46805b();
                    this.zze = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
