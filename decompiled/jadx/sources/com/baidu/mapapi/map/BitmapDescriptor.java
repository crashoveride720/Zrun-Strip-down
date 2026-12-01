package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class BitmapDescriptor {

    /* JADX INFO: renamed from: a */
    Bitmap f18297a;

    /* JADX INFO: renamed from: b */
    private Bundle f18298b;

    public BitmapDescriptor(Bitmap bitmap) {
        if (bitmap != null) {
            this.f18297a = m16738a(bitmap, bitmap.getWidth(), bitmap.getHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    public Bundle m16739a() {
        MessageDigest messageDigest;
        if (this.f18297a == null) {
            C18248r0.m88772a("BDMapSDKException: the bitmap has been recycled! you can not use it again");
            return null;
        }
        if (this.f18298b == null) {
            Bundle bundle = new Bundle();
            bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageWidth, this.f18297a.getWidth());
            bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageHeight, this.f18297a.getHeight());
            byte[] bArrM16740b = m16740b();
            bundle.putByteArray("image_data", bArrM16740b);
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                messageDigest = null;
            }
            if (messageDigest != null) {
                messageDigest.update(bArrM16740b, 0, bArrM16740b.length);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder("");
                for (byte b10 : bArrDigest) {
                    sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
                }
                bundle.putString("image_hashcode", sb2.toString());
            }
            this.f18298b = bundle;
        }
        return this.f18298b;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m16740b() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f18297a.getWidth() * this.f18297a.getHeight() * 4);
        this.f18297a.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public void clearCache() {
        Bundle bundle = this.f18298b;
        if (bundle != null) {
            bundle.clear();
            this.f18298b = null;
        }
    }

    public Bitmap getBitmap() {
        return this.f18297a;
    }

    public void recycle() {
        Bitmap bitmap = this.f18297a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f18297a.recycle();
        this.f18297a = null;
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m16738a(Bitmap bitmap, int i10, int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, paint);
        return bitmapCreateBitmap;
    }
}
