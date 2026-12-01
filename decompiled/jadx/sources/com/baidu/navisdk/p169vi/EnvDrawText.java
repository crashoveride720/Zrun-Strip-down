package com.baidu.navisdk.p169vi;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class EnvDrawText {
    public static boolean bBmpChange = false;
    public static Bitmap bmp;
    public static int[] buffer;
    public static Canvas canvasTemp;
    public static int iWordHightMax;
    public static int iWordWidthMax;

    /* JADX INFO: renamed from: pt */
    public static Paint f35621pt;

    public static int[] drawText(String str, int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15) {
        boolean z10;
        int iMeasureText;
        Paint paint = f35621pt;
        if (paint == null) {
            f35621pt = new Paint();
        } else {
            paint.reset();
        }
        f35621pt.setSubpixelText(true);
        f35621pt.setAntiAlias(true);
        f35621pt.setTextSize(i10);
        int iIndexOf = str.indexOf(92, 0);
        if (iIndexOf == -1) {
            Paint.FontMetrics fontMetrics = f35621pt.getFontMetrics();
            int iMeasureText2 = (int) f35621pt.measureText(str);
            int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
            iArr[0] = iMeasureText2;
            iArr[1] = iCeil;
            double dLog = Math.log(2.0d);
            if (dLog > 1.0E-7d || dLog < -1.0E-7d) {
                iMeasureText2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iMeasureText2) / dLog));
                iCeil = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / dLog));
            }
            if (iWordWidthMax < iMeasureText2 || iWordHightMax < iCeil) {
                bBmpChange = r6;
                iWordWidthMax = iMeasureText2;
                iWordHightMax = iCeil;
            }
            int i16 = iWordWidthMax;
            iArr[2] = i16;
            int i17 = iWordHightMax;
            iArr[3] = i17;
            if (!bBmpChange) {
                bmp.eraseColor(0);
            } else {
                if (i16 <= 0 || i17 <= 0) {
                    bBmpChange = r7;
                    return null;
                }
                bmp = Bitmap.createBitmap(i16, i17, Bitmap.Config.ARGB_8888);
                canvasTemp = new Canvas(bmp);
            }
            if ((i14 & (-16777216)) == 0) {
                canvasTemp.drawColor(33554431);
            } else {
                canvasTemp.drawColor(i14);
            }
            if (i15 != 0) {
                f35621pt.setStrokeWidth(i15);
                f35621pt.setStrokeCap(Paint.Cap.ROUND);
                f35621pt.setStrokeJoin(Paint.Join.ROUND);
                f35621pt.setStyle(Paint.Style.STROKE);
                f35621pt.setColor(i13);
                canvasTemp.drawText(str, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - fontMetrics.ascent, f35621pt);
            }
            f35621pt.setStyle(Paint.Style.FILL);
            f35621pt.setColor(i12);
            canvasTemp.drawText(str, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN - fontMetrics.ascent, f35621pt);
        } else {
            int i18 = iIndexOf + 1;
            int iMeasureText3 = (int) f35621pt.measureText(str.substring(0, iIndexOf));
            int i19 = 2;
            while (true) {
                int iIndexOf2 = str.indexOf(92, i18);
                if (iIndexOf2 <= 0) {
                    break;
                }
                int iMeasureText4 = (int) f35621pt.measureText(str.substring(i18, iIndexOf2));
                if (iMeasureText4 > iMeasureText3) {
                    iMeasureText3 = iMeasureText4;
                }
                i18 = iIndexOf2 + 1;
                i19++;
            }
            if (i18 != str.length() && (iMeasureText = (int) f35621pt.measureText(str.substring(i18, str.length()))) > iMeasureText3) {
                iMeasureText3 = iMeasureText;
            }
            Paint.FontMetrics fontMetrics2 = f35621pt.getFontMetrics();
            int iCeil2 = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
            int i20 = i19 * iCeil2;
            iArr[0] = iMeasureText3;
            iArr[1] = i20;
            int iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iMeasureText3) / Math.log(2.0d)));
            int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i20) / Math.log(2.0d)));
            int i21 = iWordWidthMax;
            if (i21 >= iPow && iWordHightMax >= iPow2) {
                z10 = true;
            } else {
                if (i21 <= 0 || iWordHightMax <= 0) {
                    bBmpChange = false;
                    return null;
                }
                z10 = true;
                bBmpChange = true;
                iWordWidthMax = iPow;
                iWordHightMax = iPow2;
            }
            int i22 = iWordWidthMax;
            iArr[2] = i22;
            int i23 = iWordHightMax;
            iArr[3] = i23;
            if (bBmpChange == z10) {
                try {
                    bmp = Bitmap.createBitmap(i22, i23, Bitmap.Config.ARGB_8888);
                } catch (OutOfMemoryError unused) {
                    bmp = null;
                }
                canvasTemp = new Canvas(bmp);
            } else {
                bmp.eraseColor(0);
            }
            if ((i14 & (-16777216)) == 0) {
                canvasTemp.drawColor(33554431);
            } else {
                canvasTemp.drawColor(i14);
            }
            int i24 = 0;
            int i25 = 0;
            while (true) {
                int iIndexOf3 = str.indexOf(92, i24);
                if (iIndexOf3 <= 0) {
                    break;
                }
                String strSubstring = str.substring(i24, iIndexOf3);
                int iMeasureText5 = (int) f35621pt.measureText(strSubstring);
                int i26 = iIndexOf3 + 1;
                if (i15 != 0) {
                    f35621pt.setStrokeWidth(i15);
                    f35621pt.setStrokeCap(Paint.Cap.ROUND);
                    f35621pt.setStrokeJoin(Paint.Join.ROUND);
                    f35621pt.setStyle(Paint.Style.STROKE);
                    f35621pt.setColor(i13);
                    canvasTemp.drawText(strSubstring, (iArr[0] - iMeasureText5) / 2, (i25 * iCeil2) - fontMetrics2.ascent, f35621pt);
                }
                f35621pt.setStyle(Paint.Style.FILL);
                f35621pt.setColor(i12);
                canvasTemp.drawText(strSubstring, (iArr[0] - iMeasureText5) / 2, (i25 * iCeil2) - fontMetrics2.ascent, f35621pt);
                i25++;
                i24 = i26;
            }
            if (i24 != str.length()) {
                String strSubstring2 = str.substring(i24, str.length());
                int iMeasureText6 = (int) f35621pt.measureText(strSubstring2);
                if (i15 != 0) {
                    f35621pt.setStrokeWidth(i15);
                    f35621pt.setStrokeCap(Paint.Cap.ROUND);
                    f35621pt.setStrokeJoin(Paint.Join.ROUND);
                    f35621pt.setStyle(Paint.Style.STROKE);
                    f35621pt.setColor(i13);
                    canvasTemp.drawText(strSubstring2, (iArr[0] - iMeasureText6) / 2, (i25 * iCeil2) - fontMetrics2.ascent, f35621pt);
                }
                f35621pt.setStyle(Paint.Style.FILL);
                f35621pt.setColor(i12);
                canvasTemp.drawText(strSubstring2, (iArr[0] - iMeasureText6) / 2, (i25 * iCeil2) - fontMetrics2.ascent, f35621pt);
            }
        }
        int i27 = iWordWidthMax;
        int i28 = iWordHightMax;
        int i29 = i27 * i28;
        if (bBmpChange) {
            buffer = new int[i29];
        }
        bmp.getPixels(buffer, 0, i27, 0, 0, i27, i28);
        bBmpChange = false;
        return buffer;
    }

    public static short[] getTextSize(String str, int i10) {
        int i11;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(true);
        paint.setTextSize(i10);
        short[] sArr = new short[length];
        for (int i12 = 0; i12 < length; i12++) {
            if (length > 0 && (i11 = i12 + 1) <= length) {
                sArr[i12] = (short) paint.measureText(str.substring(0, i11));
            }
        }
        return sArr;
    }
}
