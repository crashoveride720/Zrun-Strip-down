package com.baidu.p233vi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class EnvDrawText {
    private static final String DEVICE_VIVOX3L = "vivo X3L";
    private static final int FONT_STYLE_BOLD = 1;
    private static final int FONT_STYLE_ITALIC = 2;
    private static final int FONT_STYLE_NORMAL = 0;
    private static Bitmap defaultFontBmp;
    public static SparseArray<C8157a> fontCache;
    private static Context mContext;
    private static String phonetype;

    private static synchronized int[] drawText(String str, int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, int i16) {
        int iPow;
        int desiredWidth;
        int i17;
        int i18;
        Paint.FontMetrics fontMetrics;
        int desiredWidth2;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            if (TextUtils.isEmpty(phonetype)) {
                phonetype = Build.MODEL;
            }
            String str2 = phonetype;
            int i19 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i11 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i10);
            textPaint.setShadowLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
            textPaint.setTypeface(getTypeface(i19));
            if (i15 != 0) {
                textPaint.setStrokeWidth(i15);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                desiredWidth = (int) (((double) Layout.getDesiredWidth(str, 0, str.length(), textPaint)) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
                iArr[0] = desiredWidth;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth = iPow2;
                } else {
                    iPow = iCeil;
                }
                if (desiredWidth == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i14 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i14);
                }
                if (i15 != 0) {
                    textPaint.setStrokeWidth(i15);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i13);
                    canvas.drawText(str, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - fontMetrics2.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i12);
                canvas.drawText(str, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - fontMetrics2.ascent, textPaint);
            } else {
                int i20 = iIndexOf + 1;
                int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
                int i21 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i20);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i20, iIndexOf2), textPaint)) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i20 = iIndexOf2 + 1;
                    i21++;
                }
                if (i20 != str.length() && (desiredWidth2 = (int) (((double) Layout.getDesiredWidth(str.substring(i20, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth2;
                }
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                int i22 = i21 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i22;
                if (iArr.length == 4) {
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i22) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    iPow = i22;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                } else {
                    desiredWidth = desiredWidth3;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i14 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i14);
                }
                textPaint.setTextAlign(getTextAlignedType(i16));
                if (i16 == 1) {
                    i18 = 0;
                    i17 = 0;
                } else if (i16 == 2) {
                    i17 = 0;
                    i18 = iArr[0];
                } else {
                    i17 = 0;
                    i18 = iArr[0] / 2;
                }
                int i23 = i17;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i23);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i23, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i24 = iIndexOf3 + 1;
                    if (i15 != 0) {
                        textPaint.setStrokeWidth(i15);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i13);
                        fontMetrics = fontMetrics3;
                        canvas.drawText(strSubstring, i18, (i17 * iCeil2) - fontMetrics.ascent, textPaint);
                    } else {
                        fontMetrics = fontMetrics3;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i12);
                    canvas.drawText(strSubstring, i18, (i17 * iCeil2) - fontMetrics.ascent, textPaint);
                    i17++;
                    i23 = i24;
                    fontMetrics3 = fontMetrics;
                }
                Paint.FontMetrics fontMetrics4 = fontMetrics3;
                if (i23 != str.length()) {
                    String strSubstring2 = str.substring(i23, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i15 != 0) {
                        textPaint.setStrokeWidth(i15);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i13);
                        canvas.drawText(strSubstring2, i18, (i17 * iCeil2) - fontMetrics4.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i12);
                    canvas.drawText(strSubstring2, i18, (i17 * iCeil2) - fontMetrics4.ascent, textPaint);
                }
            }
            Bitmap bitmap2 = bitmap;
            int[] iArr2 = new int[desiredWidth * iPow];
            if (bitmap2 != null) {
                bitmap2.copyPixelsToBuffer(IntBuffer.wrap(iArr2));
            }
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            return iArr2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Bitmap drawTextAlpha(String str, int i10, int i11, int i12) {
        Bitmap bitmapCreateBitmap;
        int desiredWidth;
        Bitmap bitmapCreateBitmap2;
        Canvas canvas = new Canvas();
        TextPaint textPaint = new TextPaint();
        if (TextUtils.isEmpty(phonetype)) {
            phonetype = Build.MODEL;
        }
        String str2 = phonetype;
        int i13 = 0;
        int i14 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i11 : 0;
        textPaint.reset();
        textPaint.setSubpixelText(false);
        textPaint.setAntiAlias(false);
        textPaint.setTextSize(i10);
        textPaint.setTypeface(getTypeface(i14));
        float f10 = (i12 * 1.3f) + 0.5f;
        int iIndexOf = str.indexOf(92, 0);
        if (iIndexOf == -1) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            int desiredWidth2 = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + f10);
            int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
            if (desiredWidth2 <= 0 || iCeil <= 0) {
                bitmapCreateBitmap2 = null;
            } else {
                bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth2, iCeil, Bitmap.Config.ALPHA_8);
                if (bitmapCreateBitmap2 == null) {
                    return bitmapCreateBitmap2;
                }
                bitmapCreateBitmap2.eraseColor(0);
                canvas.setBitmap(bitmapCreateBitmap2);
            }
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(str, f10 * 0.5f, LlmConfig.TEMPERATURE_MIN - fontMetrics.ascent, textPaint);
            return bitmapCreateBitmap2;
        }
        int i15 = iIndexOf + 1;
        int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
        int i16 = 2;
        while (true) {
            int iIndexOf2 = str.indexOf(92, i15);
            if (iIndexOf2 <= 0) {
                break;
            }
            int i17 = i16;
            int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i15, iIndexOf2), textPaint)) + 0.5d);
            if (desiredWidth4 > desiredWidth3) {
                desiredWidth3 = desiredWidth4;
            }
            i15 = iIndexOf2 + 1;
            i16 = i17 + 1;
        }
        int i18 = i16;
        if (i15 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i15, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
            desiredWidth3 = desiredWidth;
        }
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        int iCeil2 = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
        int i19 = desiredWidth3 + i12;
        int i20 = iCeil2 * i18;
        if (i19 <= 0 || i20 <= 0) {
            bitmapCreateBitmap = null;
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(i19, i20, Bitmap.Config.ALPHA_8);
            if (bitmapCreateBitmap == null) {
                return bitmapCreateBitmap;
            }
            bitmapCreateBitmap.eraseColor(0);
            canvas.setBitmap(bitmapCreateBitmap);
        }
        textPaint.setTextAlign(getTextAlignedType(3));
        float f11 = i19 - (f10 * 0.5f);
        int i21 = 0;
        while (true) {
            int iIndexOf3 = str.indexOf(92, i13);
            if (iIndexOf3 <= 0) {
                break;
            }
            String strSubstring = str.substring(i13, iIndexOf3);
            Layout.getDesiredWidth(strSubstring, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring, f11, (i21 * iCeil2) - fontMetrics2.ascent, textPaint);
            i21++;
            i13 = iIndexOf3 + 1;
        }
        if (i13 != str.length()) {
            String strSubstring2 = str.substring(i13, str.length());
            Layout.getDesiredWidth(strSubstring2, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring2, f11, (i21 * iCeil2) - fontMetrics2.ascent, textPaint);
        }
        return bitmapCreateBitmap;
    }

    private static synchronized Bitmap drawTextExt(String str, int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, int i16) {
        int iPow;
        int i17;
        int i18;
        Paint.FontMetrics fontMetrics;
        int desiredWidth;
        int i19;
        int i20;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            if (TextUtils.isEmpty(phonetype)) {
                phonetype = Build.MODEL;
            }
            String str2 = phonetype;
            int i21 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i11 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i10);
            textPaint.setShadowLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
            textPaint.setTypeface(getTypeface(i21));
            if (i15 != 0) {
                textPaint.setStrokeWidth(i15);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                int desiredWidth2 = (int) (((double) Layout.getDesiredWidth(str, 0, str.length(), textPaint)) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
                iArr[0] = desiredWidth2;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth2) / Math.log(2.0d)));
                    iCeil = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth2 = iPow2;
                }
                if (desiredWidth2 == 0 && iCeil == 0) {
                    i19 = 0;
                    i20 = 0;
                } else {
                    i19 = iCeil;
                    i20 = desiredWidth2;
                }
                if (iArr.length == 4) {
                    iArr[2] = i20;
                    iArr[3] = i19;
                }
                if (i20 > 0 && i19 > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i20, i19, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return bitmapCreateBitmap;
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i14 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i14);
                }
                if (i15 != 0) {
                    textPaint.setStrokeWidth(i15);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i13);
                    canvas.drawText(str, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - fontMetrics2.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i12);
                canvas.drawText(str, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - fontMetrics2.ascent, textPaint);
            } else {
                int i22 = iIndexOf + 1;
                int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
                int i23 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i22);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i22, iIndexOf2), textPaint)) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i22 = iIndexOf2 + 1;
                    i23++;
                }
                if (i22 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i22, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth;
                }
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                int i24 = i23 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i24;
                if (iArr.length == 4) {
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i24) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    iPow = i24;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth3 = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth3;
                    iArr[3] = iPow;
                }
                if (desiredWidth3 > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth3, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return bitmapCreateBitmap2;
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i14 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i14);
                }
                textPaint.setTextAlign(getTextAlignedType(i16));
                if (i16 == 1) {
                    i18 = 0;
                    i17 = 0;
                } else if (i16 == 2) {
                    i17 = 0;
                    i18 = iArr[0];
                } else {
                    i17 = 0;
                    i18 = iArr[0] / 2;
                }
                int i25 = i17;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i25);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i25, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i26 = iIndexOf3 + 1;
                    if (i15 != 0) {
                        textPaint.setStrokeWidth(i15);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i13);
                        fontMetrics = fontMetrics3;
                        canvas.drawText(strSubstring, i18, (i17 * iCeil2) - fontMetrics.ascent, textPaint);
                    } else {
                        fontMetrics = fontMetrics3;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i12);
                    canvas.drawText(strSubstring, i18, (i17 * iCeil2) - fontMetrics.ascent, textPaint);
                    i17++;
                    i25 = i26;
                    fontMetrics3 = fontMetrics;
                }
                Paint.FontMetrics fontMetrics4 = fontMetrics3;
                if (i25 != str.length()) {
                    String strSubstring2 = str.substring(i25, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i15 != 0) {
                        textPaint.setStrokeWidth(i15);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i13);
                        canvas.drawText(strSubstring2, i18, (i17 * iCeil2) - fontMetrics4.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i12);
                    canvas.drawText(strSubstring2, i18, (i17 * iCeil2) - fontMetrics4.ascent, textPaint);
                }
            }
            return bitmap;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Paint.Align getTextAlignedType(int i10) {
        if (1 == i10) {
            return Paint.Align.LEFT;
        }
        return 2 == i10 ? Paint.Align.RIGHT : Paint.Align.CENTER;
    }

    private static Bitmap getTextBitmap() {
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(false);
        paint.setTextSize(12.0f);
        paint.setTypeface(Typeface.DEFAULT);
        float fMeasureText = paint.measureText("!");
        float fDescent = paint.descent() - paint.ascent();
        if (fMeasureText <= LlmConfig.TEMPERATURE_MIN) {
            fMeasureText = 3.0f;
        }
        if (fDescent <= LlmConfig.TEMPERATURE_MIN) {
            fDescent = 15.0f;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(fMeasureText), (int) Math.ceil(fDescent), Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmapCreateBitmap);
        canvas.drawText("!", LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - paint.ascent(), paint);
        return bitmapCreateBitmap;
    }

    private static short[] getTextSize(String str, int i10, int i11) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(i10);
        textPaint.setTypeface(getTypeface(i11));
        short[] sArr = new short[length];
        int i12 = 0;
        while (i12 < length) {
            int i13 = i12 + 1;
            sArr[i12] = (short) (((double) Layout.getDesiredWidth(str, 0, i13, textPaint)) + 0.5d);
            i12 = i13;
        }
        return sArr;
    }

    private static float[] getTextSizeExt(String str, int i10, int i11) {
        if (str.length() == 0) {
            return null;
        }
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(true);
        paint.setTextSize(i10);
        paint.setTypeface(getTypeface(i11));
        return new float[]{paint.measureText(str), paint.descent() - paint.ascent()};
    }

    private static short[] getTextSizeWithHalo(String str, int i10, int i11, int i12) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(i10);
        textPaint.setTypeface(getTypeface(i11));
        if (i12 != 0) {
            textPaint.setStrokeWidth(i12);
            textPaint.setStrokeCap(Paint.Cap.ROUND);
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStyle(Paint.Style.STROKE);
        }
        short[] sArr = new short[length];
        int i13 = 0;
        while (i13 < length) {
            int i14 = i13 + 1;
            sArr[i13] = (short) (((double) Layout.getDesiredWidth(str, 0, i14, textPaint)) + 0.5d);
            i13 = i14;
        }
        return sArr;
    }

    private static Typeface getTypeface(int i10) {
        Typeface typeface = Typeface.DEFAULT;
        if (i10 != 1) {
            return i10 != 2 ? typeface : Typeface.create(typeface, 2);
        }
        return Typeface.DEFAULT_BOLD;
    }

    private static synchronized boolean isSystemFontChanged() {
        if (defaultFontBmp == null) {
            defaultFontBmp = getTextBitmap();
            return false;
        }
        Bitmap textBitmap = getTextBitmap();
        if (nativeIsBitmapSame(textBitmap, defaultFontBmp)) {
            textBitmap.recycle();
            return false;
        }
        defaultFontBmp.recycle();
        defaultFontBmp = Bitmap.createBitmap(textBitmap);
        textBitmap.recycle();
        return true;
    }

    private static native boolean nativeIsBitmapSame(Bitmap bitmap, Bitmap bitmap2);

    public static synchronized void registFontCache(int i10, Typeface typeface) {
        if (i10 == 0 || typeface == null) {
            return;
        }
        try {
            if (fontCache == null) {
                fontCache = new SparseArray<>();
            }
            C8157a c8157a = fontCache.get(i10);
            if (c8157a == null) {
                C8157a c8157a2 = new C8157a();
                c8157a2.f39538a = typeface;
                c8157a2.f39539b++;
                fontCache.put(i10, c8157a2);
            } else {
                c8157a.f39539b++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeFontCache(int i10) {
        C8157a c8157a = fontCache.get(i10);
        if (c8157a == null) {
            return;
        }
        int i11 = c8157a.f39539b - 1;
        c8157a.f39539b = i11;
        if (i11 == 0) {
            fontCache.remove(i10);
        }
    }

    public static void setContext(Context context) {
        mContext = context;
    }
}
