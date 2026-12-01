package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p490n6.C16412h0;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.C21182m0;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class xu1 {

    /* JADX INFO: renamed from: a */
    public final C21182m0 f59890a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18466e f59891b;

    /* JADX INFO: renamed from: c */
    public final Executor f59892c;

    public xu1(C21182m0 c21182m0, InterfaceC18466e interfaceC18466e, Executor executor) {
        this.f59890a = c21182m0;
        this.f59891b = interfaceC18466e;
        this.f59892c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m57977a(final String str, final double d10, final boolean z10) {
        return (((Boolean) C19327a0.m93451c().m58502d(b40.f44123s7)).booleanValue() && str != null && str.startsWith("data:")) ? jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.vu1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f58761a.m57979c(str, d10, z10);
            }
        }, this.f59892c) : jf4.m51328k(this.f59890a.m98900a(str), new x54() { // from class: com.google.android.gms.internal.ads.wu1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f59368a.m57978b(d10, z10, (C8785ak) obj);
            }
        }, this.f59892c);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap m57978b(double d10, boolean z10, C8785ak c8785ak) {
        return m57980d(c8785ak.f42807b, d10, z10);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bitmap m57979c(String str, double d10, boolean z10) {
        int iIndexOf = str.indexOf(SystemInfoUtil.COMMA);
        if (iIndexOf == -1) {
            C16412h0.m82600a("Bad data URL: no ',' found for base64 data");
            return null;
        }
        if (!str.substring(0, iIndexOf).endsWith(";base64")) {
            C16412h0.m82600a("Bad data URL: only base64 is supported");
            return null;
        }
        int iIndexOf2 = str.indexOf(SystemInfoUtil.COLON);
        int iIndexOf3 = str.indexOf(";");
        if (iIndexOf2 != -1 && str.substring(iIndexOf2 + 1, iIndexOf3).startsWith("image/")) {
            return m57980d(Base64.decode(str.substring(iIndexOf + 1), 0), d10, z10);
        }
        C16412h0.m82600a("Bad data URL: only image media is supported");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Bitmap m57980d(byte[] bArr, double d10, boolean z10) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (d10 * 160.0d);
        if (!z10) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44087q7)).booleanValue()) {
            options.inJustDecodeBounds = true;
            m57981e(bArr, options);
            options.inJustDecodeBounds = false;
            int i10 = options.outWidth * options.outHeight;
            if (i10 > 0) {
                options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i10 - 1) / ((Integer) C19327a0.m93451c().m58502d(b40.f44105r7)).intValue())) / 2);
            }
        }
        return m57981e(bArr, options);
    }

    /* JADX INFO: renamed from: e */
    public final Bitmap m57981e(byte[] bArr, BitmapFactory.Options options) {
        InterfaceC18466e interfaceC18466e = this.f59891b;
        long jMo89627a = interfaceC18466e.mo89627a();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        long jMo89627a2 = interfaceC18466e.mo89627a();
        if (bitmapDecodeByteArray != null) {
            long j10 = jMo89627a2 - jMo89627a;
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            int allocationByteCount = bitmapDecodeByteArray.getAllocationByteCount();
            boolean z10 = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sb2 = new StringBuilder(String.valueOf(width).length() + 20 + String.valueOf(height).length() + 8 + String.valueOf(allocationByteCount).length() + 7 + String.valueOf(j10).length() + 15 + String.valueOf(z10).length());
            sb2.append("Decoded image w: ");
            sb2.append(width);
            sb2.append(" h:");
            sb2.append(height);
            sb2.append(" bytes: ");
            sb2.append(allocationByteCount);
            sb2.append(" time: ");
            sb2.append(j10);
            sb2.append(" on ui thread: ");
            sb2.append(z10);
            C21183m1.m98902k(sb2.toString());
        }
        return bitmapDecodeByteArray;
    }
}
