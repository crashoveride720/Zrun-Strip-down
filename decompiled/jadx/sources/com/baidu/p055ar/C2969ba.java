package com.baidu.p055ar;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import com.baidu.p055ar.arplay.core.engine.rotate.Orientation;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import com.baidu.p055ar.arplay.core.renderer.OutputFillMode;
import com.baidu.p055ar.bean.MirriorType;
import com.baidu.p055ar.bean.RotationType;
import com.baidu.p055ar.bean.ScaleType;
import com.baidu.p055ar.bean.Size;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.ba */
/* JADX INFO: loaded from: classes.dex */
public class C2969ba {

    /* JADX INFO: renamed from: com.baidu.ar.ba$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation;

        /* JADX INFO: renamed from: iS */
        static final /* synthetic */ int[] f14174iS;

        /* JADX INFO: renamed from: iT */
        static final /* synthetic */ int[] f14175iT;

        static {
            int[] iArr = new int[ScaleType.values().length];
            f14175iT = iArr;
            try {
                iArr[ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14175iT[ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14175iT[ScaleType.FIT_XY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Orientation.values().length];
            $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation = iArr2;
            try {
                iArr2[Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation[Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation[Orientation.LANDSCAPE_REVERSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[RotationType.values().length];
            f14174iS = iArr3;
            try {
                iArr3[RotationType.ROTATE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14174iS[RotationType.ROTATE_90.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14174iS[RotationType.ROTATE_180.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14174iS[RotationType.ROTATE_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13085a(PointF pointF, boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput, boolean z11) {
        float inputWidth;
        int inputHeight;
        float outputWidth;
        int outputHeight;
        if (pointF == null || duMixInput == null || duMixOutput == null || duMixOutput.getScaleType() == ScaleType.FIT_XY) {
            return;
        }
        if (z10) {
            inputWidth = duMixInput.getInputHeight();
            inputHeight = duMixInput.getInputWidth();
        } else {
            inputWidth = duMixInput.getInputWidth();
            inputHeight = duMixInput.getInputHeight();
        }
        float f10 = inputWidth / inputHeight;
        if (z11) {
            outputWidth = duMixOutput.getOutputHeight();
            outputHeight = duMixOutput.getOutputWidth();
        } else {
            outputWidth = duMixOutput.getOutputWidth();
            outputHeight = duMixOutput.getOutputHeight();
        }
        float f11 = outputWidth / outputHeight;
        if (f10 == f11) {
            return;
        }
        float f12 = pointF.x;
        float f13 = pointF.y;
        if (f10 < f11) {
            if (AnonymousClass1.f14175iT[duMixOutput.getScaleType().ordinal()] == 1) {
                float f14 = 1.0f / f11;
                f13 = ((((f13 * 2.0f) - 1.0f) * (1.0f / f10)) + f14) / (f14 * 2.0f);
            }
        } else if (AnonymousClass1.f14175iT[duMixOutput.getScaleType().ordinal()] == 1) {
            f12 = ((((f12 * 2.0f) - 1.0f) * f10) + f11) / (f11 * 2.0f);
        }
        pointF.set(f12, f13);
    }

    /* JADX INFO: renamed from: b */
    public static Size m13086b(int i10, int i11, int i12, int i13) {
        Size size = new Size(i10, i11);
        if (i10 > 0 && i11 > 0 && i12 > 0 && i13 > 0) {
            float f10 = i10;
            float f11 = i11;
            float f12 = f10 / f11;
            float f13 = i12 / i13;
            if (f12 < f13) {
                size.setWidth((int) (f11 * f13));
                size.setHeight(i11);
                return size;
            }
            if (f12 > f13) {
                size.setWidth(i10);
                size.setHeight((int) (f10 / f13));
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: a */
    public static PixelRotation m13079a(boolean z10, RotationType rotationType, MirriorType mirriorType) {
        return z10 ? PixelRotation.FlipVertical : m13078a(rotationType, mirriorType);
    }

    /* JADX INFO: renamed from: a */
    public static OutputFillMode m13080a(ScaleType scaleType) {
        int i10 = AnonymousClass1.f14175iT[scaleType.ordinal()];
        if (i10 == 1) {
            return OutputFillMode.KeepRatioCrop;
        }
        if (i10 == 2 || i10 == 3) {
            return OutputFillMode.KeepRatioFill;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Size m13081a(int i10, int i11, int i12, int i13) {
        Size size = new Size(i10, i11);
        if (i10 > 0 && i11 > 0 && i12 > 0 && i13 > 0) {
            float f10 = i10;
            float f11 = i11;
            float f12 = f10 / f11;
            float f13 = i12 / i13;
            if (f12 > f13) {
                size.setWidth((int) (f11 * f13));
                size.setHeight(i11);
                return size;
            }
            if (f12 < f13) {
                size.setWidth(i10);
                size.setHeight((int) (f10 / f13));
            }
        }
        return size;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX INFO: renamed from: a */
    public static HashMap m13082a(Orientation orientation) {
        String str;
        HashMap map = new HashMap();
        int i10 = AnonymousClass1.$SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation[orientation.ordinal()];
        if (i10 == 1) {
            str = "portrait";
        } else if (i10 == 2) {
            str = "landscape_right";
        } else if (i10 != 3) {
            str = "portrait";
        } else {
            str = "landscape_left";
        }
        map.put("orient", str);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX INFO: renamed from: a */
    public static void m13083a(Context context, boolean z10, PixelReadParams pixelReadParams) {
        PixelRotation pixelRotation;
        if (C3279ku.isNexus6P()) {
            if (pixelReadParams.getIsPortrait()) {
                pixelRotation = z10 ? PixelRotation.RotateRightFlipVertical : PixelRotation.RotateRight;
            } else if (z10) {
                pixelRotation = PixelRotation.Rotate180;
            } else {
                pixelRotation = PixelRotation.NoRotation;
            }
        } else if (!C3279ku.m14533hk()) {
            if (!C3279ku.m14534x(context) || !pixelReadParams.getIsPortrait() || !z10) {
                return;
            }
        } else if (pixelReadParams.getIsPortrait()) {
            pixelRotation = z10 ? PixelRotation.RotateRightFlipHorizontal : PixelRotation.RotateLeft;
        } else if (z10) {
            pixelRotation = PixelRotation.NoRotation;
        } else {
            pixelRotation = PixelRotation.Rotate180;
        }
        pixelReadParams.setPixelRotate(pixelRotation);
    }

    /* JADX INFO: renamed from: a */
    public static void m13084a(Context context, float[] fArr, boolean z10) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i10;
        float[] fArr2;
        Matrix.setIdentityM(fArr, 0);
        if (C3279ku.isNexus6P() || C3279ku.m14534x(context)) {
            Matrix.rotateM(fArr, 0, 90.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
            Matrix.translateM(fArr, 0, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN);
            if (z10) {
                return;
            }
        } else {
            boolean zM14533hk = C3279ku.m14533hk();
            f11 = LlmConfig.TEMPERATURE_MIN;
            f10 = 1.0f;
            if (zM14533hk) {
                Matrix.rotateM(fArr, 0, 270.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
                Matrix.translateM(fArr, 0, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                if (z10) {
                    return;
                }
            } else {
                i10 = 0;
                if (z10) {
                    f13 = 270.0f;
                    f12 = LlmConfig.TEMPERATURE_MIN;
                    fArr2 = fArr;
                } else {
                    f12 = LlmConfig.TEMPERATURE_MIN;
                    fArr2 = fArr;
                    Matrix.rotateM(fArr2, 0, 90.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
                    Matrix.translateM(fArr, 0, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN);
                    f11 = 1.0f;
                    f10 = LlmConfig.TEMPERATURE_MIN;
                    f13 = 180.0f;
                }
            }
            Matrix.rotateM(fArr2, i10, f13, f12, f11, f10);
            Matrix.translateM(fArr, 0, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        f11 = 1.0f;
        f10 = LlmConfig.TEMPERATURE_MIN;
        i10 = 0;
        f13 = 180.0f;
        f12 = LlmConfig.TEMPERATURE_MIN;
        fArr2 = fArr;
        Matrix.rotateM(fArr2, i10, f13, f12, f11, f10);
        Matrix.translateM(fArr, 0, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0025, code lost:
    
        if (r3 == com.baidu.p055ar.bean.MirriorType.HORIZONTAL_MIRRIOR) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0036, code lost:
    
        if (r3 == com.baidu.p055ar.bean.MirriorType.HORIZONTAL_MIRRIOR) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0049, code lost:
    
        if (r3 == com.baidu.p055ar.bean.MirriorType.HORIZONTAL_MIRRIOR) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x005c, code lost:
    
        if (r3 == com.baidu.p055ar.bean.MirriorType.HORIZONTAL_MIRRIOR) goto L52;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PixelRotation m13078a(RotationType rotationType, MirriorType mirriorType) {
        PixelRotation pixelRotation = PixelRotation.NoRotation;
        int i10 = AnonymousClass1.f14174iS[rotationType.ordinal()];
        if (i10 == 1) {
            if (mirriorType != MirriorType.NO_MIRRIOR) {
                if (mirriorType != MirriorType.VERTICAL_MIRRIOR) {
                }
                return PixelRotation.FlipVertical;
            }
            return pixelRotation;
        }
        if (i10 == 2) {
            if (mirriorType == MirriorType.NO_MIRRIOR) {
                return PixelRotation.RotateRight;
            }
            if (mirriorType != MirriorType.VERTICAL_MIRRIOR) {
            }
            return PixelRotation.RotateRightFlipVertical;
        }
        if (i10 == 3) {
            if (mirriorType == MirriorType.NO_MIRRIOR) {
                return PixelRotation.Rotate180;
            }
            if (mirriorType != MirriorType.VERTICAL_MIRRIOR) {
            }
            return PixelRotation.FlipHorizontal;
        }
        if (i10 == 4) {
            if (mirriorType == MirriorType.NO_MIRRIOR) {
                return PixelRotation.RotateLeft;
            }
            if (mirriorType != MirriorType.VERTICAL_MIRRIOR) {
            }
            return PixelRotation.RotateRightFlipHorizontal;
        }
        return pixelRotation;
    }
}
