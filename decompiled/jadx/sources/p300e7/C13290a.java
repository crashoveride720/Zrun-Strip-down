package p300e7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15512k0;
import p045c7.C2144i;
import p348g7.C13873b;

/* JADX INFO: renamed from: e7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13290a extends AbstractC13292c {

    /* JADX INFO: renamed from: a */
    public final String f74901a = String.valueOf(C15512k0.m79893b(C13290a.class).mo79883g());

    @Override // p300e7.AbstractC13292c
    /* JADX INFO: renamed from: a */
    public String mo71556a() {
        return this.f74901a;
    }

    @Override // p300e7.AbstractC13292c
    /* JADX INFO: renamed from: b */
    public Object mo71557b(Bitmap bitmap, C2144i c2144i, InterfaceC2014e<? super Bitmap> interfaceC2014e) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, C13873b.m73615c(bitmap));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintM71559a = C13293d.m71559a(bitmap, iMin, iMin);
        float f10 = iMin / 2.0f;
        canvas.drawCircle(f10, f10, f10, paintM71559a);
        return bitmapCreateBitmap;
    }
}
