package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.TextUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.ar.ki */
/* JADX INFO: loaded from: classes.dex */
public class C3267ki {
    /* JADX INFO: renamed from: i */
    public static Bitmap m14470i(Context context, String str) {
        Bitmap bitmapDecodeStream = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                inputStreamOpen.close();
                return bitmapDecodeStream;
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        return bitmapDecodeStream;
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i10) {
        float f10;
        Bitmap bitmapCreateBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f11 = width / 2.0f;
        float f12 = height / 2.0f;
        matrix.setRotate(i10, f11, f12);
        float f13 = LlmConfig.TEMPERATURE_MIN;
        if (i10 != 90 && i10 != 270) {
            f10 = 0.0f;
        } else if (width > height) {
            float f14 = f12 - f11;
            f10 = LlmConfig.TEMPERATURE_MIN - f14;
            f13 = f14;
        } else {
            f10 = f11 - f12;
            f13 = LlmConfig.TEMPERATURE_MIN - f10;
        }
        matrix.postTranslate(f13, f10);
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), Bitmap.Config.ARGB_8888);
        } catch (Exception e10) {
            e10.printStackTrace();
            bitmapCreateBitmap = null;
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, new Paint());
        return bitmapCreateBitmap;
    }
}
