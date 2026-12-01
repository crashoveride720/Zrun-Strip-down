package com.kongzue.dialogx.util.views;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import androidx.renderscript.Allocation;
import androidx.renderscript.Element;
import androidx.renderscript.RenderScript;
import androidx.renderscript.ScriptIntrinsicBlur;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class BlurView extends View {
    public static boolean DEBUGMODE = false;
    private static int RENDERING_COUNT = 0;
    private static boolean supportRenderScript = false;
    Paint cutPaint;
    private boolean isInit;
    private Bitmap mBitmapToBlur;
    private Allocation mBlurInput;
    private Allocation mBlurOutput;
    private float mBlurRadius;
    private ScriptIntrinsicBlur mBlurScript;
    private Bitmap mBlurredBitmap;
    private Canvas mBlurringCanvas;
    private View mDecorView;
    private boolean mDifferentRoot;
    private boolean mDirty;
    private float mDownsampleFactor;
    private boolean mIsRendering;
    private int mOverlayColor;
    private Paint mPaint;
    private float mRadius;
    private final Rect mRectDst;
    private RectF mRectF;
    private final Rect mRectSrc;
    private RenderScript mRenderScript;
    Paint overlayPaint;
    private boolean overrideOverlayColor;
    private final ViewTreeObserver.OnPreDrawListener preDrawListener;
    private boolean useBlur;

    static {
        new Thread() { // from class: com.kongzue.dialogx.util.views.BlurView.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    BlurView.class.getClassLoader().loadClass(RenderScript.class.getCanonicalName());
                    boolean unused = BlurView.supportRenderScript = true;
                } catch (Throwable th2) {
                    if (BlurView.isDebug()) {
                        th2.printStackTrace();
                    }
                    boolean unused2 = BlurView.supportRenderScript = false;
                }
            }
        }.start();
        DEBUGMODE = false;
    }

    public BlurView(Context context) {
        super(context);
        this.mDownsampleFactor = 4.0f;
        this.mOverlayColor = -1;
        this.mBlurRadius = 35.0f;
        this.overrideOverlayColor = false;
        this.mRadius = LlmConfig.TEMPERATURE_MIN;
        this.mRectSrc = new Rect();
        this.mRectDst = new Rect();
        this.isInit = false;
        this.preDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.kongzue.dialogx.util.views.BlurView.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                int[] iArr = new int[2];
                Bitmap bitmap = BlurView.this.mBlurredBitmap;
                View view = BlurView.this.mDecorView;
                if (view != null && BlurView.this.isShown() && BlurView.this.prepare()) {
                    boolean z10 = BlurView.this.mBlurredBitmap != bitmap;
                    view.getLocationInWindow(iArr);
                    int i10 = -iArr[0];
                    int i11 = -iArr[1];
                    BlurView.this.getLocationInWindow(iArr);
                    int i12 = i10 + iArr[0];
                    int i13 = i11 + iArr[1];
                    BlurView.this.mBitmapToBlur.eraseColor(BlurView.this.mOverlayColor & 16777215);
                    int iSave = BlurView.this.mBlurringCanvas.save();
                    BlurView.this.mIsRendering = true;
                    BlurView.access$708();
                    try {
                        try {
                            BlurView.this.mBlurringCanvas.scale((BlurView.this.mBitmapToBlur.getWidth() * 1.0f) / BlurView.this.getWidth(), (BlurView.this.mBitmapToBlur.getHeight() * 1.0f) / BlurView.this.getHeight());
                            BlurView.this.mBlurringCanvas.translate(-i12, -i13);
                            if (view.getBackground() != null) {
                                view.getBackground().draw(BlurView.this.mBlurringCanvas);
                            }
                            view.draw(BlurView.this.mBlurringCanvas);
                        } catch (Exception e10) {
                            if (BlurView.isDebug()) {
                                e10.printStackTrace();
                            }
                        }
                        BlurView.this.mIsRendering = false;
                        BlurView.access$710();
                        BlurView.this.mBlurringCanvas.restoreToCount(iSave);
                        BlurView blurView = BlurView.this;
                        blurView.blur(blurView.mBitmapToBlur, BlurView.this.mBlurredBitmap);
                        if (z10 || BlurView.this.mDifferentRoot) {
                            BlurView.this.invalidate();
                        }
                    } catch (Throwable th2) {
                        BlurView.this.mIsRendering = false;
                        BlurView.access$710();
                        BlurView.this.mBlurringCanvas.restoreToCount(iSave);
                        throw th2;
                    }
                }
                return true;
            }
        };
        this.useBlur = true;
        init(context, null);
    }

    public static /* synthetic */ int access$708() {
        int i10 = RENDERING_COUNT;
        RENDERING_COUNT = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$710() {
        int i10 = RENDERING_COUNT;
        RENDERING_COUNT = i10 - 1;
        return i10;
    }

    private void drawBlurredBitmapCompat(Canvas canvas) {
        if (this.mBlurredBitmap == null) {
            Bitmap bitmapDrawOverlyColor = drawOverlyColor(Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888));
            if (bitmapDrawOverlyColor != null) {
                canvas.drawBitmap(bitmapDrawOverlyColor, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
                return;
            }
            return;
        }
        this.mRectDst.right = getWidth();
        this.mRectDst.bottom = getHeight();
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Bitmap roundedCornerBitmap = getRoundedCornerBitmap(resizeImage(this.mBlurredBitmap, getWidth(), getHeight()), this.mRectDst);
        if (roundedCornerBitmap != null) {
            canvas.drawBitmap(roundedCornerBitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
            return;
        }
        Bitmap bitmapDrawOverlyColor2 = drawOverlyColor(Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888));
        if (bitmapDrawOverlyColor2 != null) {
            canvas.drawBitmap(bitmapDrawOverlyColor2, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
        }
    }

    private Bitmap drawOverlyColor(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect();
        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawBitmap(bitmap, rect, rect, this.overlayPaint);
        boolean zNeedRemoveAlphaColor = needRemoveAlphaColor();
        int iRemoveAlphaColor = this.mOverlayColor;
        if (zNeedRemoveAlphaColor) {
            iRemoveAlphaColor = removeAlphaColor(iRemoveAlphaColor);
        }
        canvas.drawColor(iRemoveAlphaColor);
        return bitmapCreateBitmap;
    }

    public static void error(Object obj) {
        if (isDebug()) {
            Log.e(">>>", obj.toString());
        }
    }

    private Bitmap getRoundedCornerBitmap(Bitmap bitmap, Rect rect) {
        Bitmap bitmapDrawOverlyColor = drawOverlyColor(resizeImage(bitmap, rect.width(), rect.height()));
        if (bitmapDrawOverlyColor == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDrawOverlyColor.getWidth(), bitmapDrawOverlyColor.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapDrawOverlyColor, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(rect);
        float f10 = this.mRadius;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        return bitmapCreateBitmap;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (this.isInit || context == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11401R.styleable.RealtimeBlurView);
        this.mBlurRadius = typedArrayObtainStyledAttributes.getDimension(C11401R.styleable.RealtimeBlurView_realtimeBlurRadius, TypedValue.applyDimension(1, 35.0f, context.getResources().getDisplayMetrics()));
        this.mDownsampleFactor = typedArrayObtainStyledAttributes.getFloat(C11401R.styleable.RealtimeBlurView_realtimeDownsampleFactor, 4.0f);
        this.mOverlayColor = typedArrayObtainStyledAttributes.getColor(C11401R.styleable.RealtimeBlurView_realtimeOverlayColor, 16777215);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mRectF = new RectF();
        Paint paint2 = new Paint();
        this.cutPaint = paint2;
        paint2.setAntiAlias(true);
        this.cutPaint.setColor(this.mOverlayColor);
        Paint paint3 = new Paint();
        this.overlayPaint = paint3;
        paint3.setAntiAlias(true);
        this.mRadius = typedArrayObtainStyledAttributes.getDimension(C11401R.styleable.RealtimeBlurView_realtimeRadius, TypedValue.applyDimension(1, 15.0f, context.getResources().getDisplayMetrics()));
        typedArrayObtainStyledAttributes.recycle();
        this.isInit = true;
        if (isCompatMode()) {
            return;
        }
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.util.views.BlurView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), BlurView.this.mRadius);
            }
        });
        setClipToOutline(true);
    }

    private boolean isCompatMode() {
        return false;
    }

    public static boolean isDebug() {
        return DEBUGMODE && DialogX.DEBUGMODE;
    }

    private static void log(Object obj) {
        if (isDebug()) {
            Log.i(">>>", "DialogX.BlurView: " + obj.toString());
        }
    }

    private boolean needRemoveAlphaColor() {
        if (this.overrideOverlayColor) {
            return false;
        }
        return (supportRenderScript && this.useBlur) ? false : true;
    }

    private void releaseBitmap() {
        Allocation allocation = this.mBlurInput;
        if (allocation != null) {
            allocation.destroy();
            this.mBlurInput = null;
        }
        Allocation allocation2 = this.mBlurOutput;
        if (allocation2 != null) {
            allocation2.destroy();
            this.mBlurOutput = null;
        }
        Bitmap bitmap = this.mBitmapToBlur;
        if (bitmap != null) {
            bitmap.recycle();
            this.mBitmapToBlur = null;
        }
        Bitmap bitmap2 = this.mBlurredBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.mBlurredBitmap = null;
        }
    }

    private void releaseScript() {
        RenderScript renderScript = this.mRenderScript;
        if (renderScript != null) {
            renderScript.destroy();
            this.mRenderScript = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.mBlurScript;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.mBlurScript = null;
        }
    }

    private static int removeAlphaColor(int i10) {
        return Color.argb(255, Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    private static int replaceAlphaColor(int i10, int i11) {
        return Color.argb(i11, Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    private Bitmap resizeImage(Bitmap bitmap, int i10, int i11) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i10 / width, i11 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public void blur(Bitmap bitmap, Bitmap bitmap2) {
        this.mBlurInput.copyFrom(bitmap);
        this.mBlurScript.setInput(this.mBlurInput);
        this.mBlurScript.forEach(this.mBlurOutput);
        this.mBlurOutput.copyTo(bitmap2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.useBlur && supportRenderScript) {
            if (this.mIsRendering || RENDERING_COUNT > 0) {
                return;
            }
            super.draw(canvas);
            return;
        }
        this.mRectF.right = getWidth();
        this.mRectF.bottom = getHeight();
        Paint paint = this.overlayPaint;
        boolean zNeedRemoveAlphaColor = needRemoveAlphaColor();
        int iRemoveAlphaColor = this.mOverlayColor;
        if (zNeedRemoveAlphaColor) {
            iRemoveAlphaColor = removeAlphaColor(iRemoveAlphaColor);
        }
        paint.setColor(iRemoveAlphaColor);
        RectF rectF = this.mRectF;
        float f10 = this.mRadius;
        canvas.drawRoundRect(rectF, f10, f10, this.overlayPaint);
    }

    public void drawBlurredBitmap(Canvas canvas, Bitmap bitmap) {
        if (bitmap == null) {
            Bitmap bitmapDrawOverlyColor = drawOverlyColor(Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888));
            if (bitmapDrawOverlyColor != null) {
                canvas.drawBitmap(bitmapDrawOverlyColor, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
                return;
            }
            return;
        }
        this.mRectSrc.right = bitmap.getWidth();
        this.mRectSrc.bottom = bitmap.getHeight();
        this.mRectDst.right = getWidth();
        this.mRectDst.bottom = getHeight();
        canvas.drawBitmap(bitmap, this.mRectSrc, this.mRectDst, (Paint) null);
        boolean zNeedRemoveAlphaColor = needRemoveAlphaColor();
        int iRemoveAlphaColor = this.mOverlayColor;
        if (zNeedRemoveAlphaColor) {
            iRemoveAlphaColor = removeAlphaColor(iRemoveAlphaColor);
        }
        canvas.drawColor(iRemoveAlphaColor);
    }

    public boolean isUseBlur() {
        return this.useBlur;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        log(getContext());
        ViewGroup viewGroup = (ViewGroup) (getContext() instanceof Activity ? (Activity) getContext() : BaseDialog.getTopActivity()).getWindow().getDecorView();
        if (viewGroup.getChildCount() >= 1) {
            this.mDecorView = viewGroup.getChildAt(0);
        }
        if (this.mDecorView == null) {
            log("mDecorView is NULL.");
            this.mDifferentRoot = false;
            return;
        }
        log("mDecorView is ok.");
        this.mDecorView.getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
        boolean z10 = this.mDecorView.getRootView() != getRootView();
        this.mDifferentRoot = z10;
        if (z10) {
            this.mDecorView.postInvalidate();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        View view = this.mDecorView;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
        }
        release();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isCompatMode()) {
            drawBlurredBitmapCompat(canvas);
        } else {
            drawBlurredBitmap(canvas, this.mBlurredBitmap);
        }
    }

    public boolean prepare() {
        Bitmap bitmap;
        if (this.mBlurRadius == LlmConfig.TEMPERATURE_MIN) {
            release();
            return false;
        }
        float f10 = this.mDownsampleFactor;
        if ((this.mDirty || this.mRenderScript == null) && supportRenderScript && this.useBlur) {
            if (this.mRenderScript == null) {
                try {
                    RenderScript renderScriptCreate = RenderScript.create(getContext());
                    this.mRenderScript = renderScriptCreate;
                    this.mBlurScript = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                } catch (Exception e10) {
                    supportRenderScript = false;
                    if (isDebug()) {
                        e10.printStackTrace();
                    }
                }
            }
            this.mDirty = false;
            float f11 = this.mBlurRadius / f10;
            if (f11 > 25.0f) {
                f10 = (f10 * f11) / 25.0f;
                f11 = 25.0f;
            }
            ScriptIntrinsicBlur scriptIntrinsicBlur = this.mBlurScript;
            if (scriptIntrinsicBlur != null) {
                scriptIntrinsicBlur.setRadius(f11);
            }
        }
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(1, (int) (width / f10));
        int iMax2 = Math.max(1, (int) (height / f10));
        if (this.mBlurringCanvas == null || (bitmap = this.mBlurredBitmap) == null || bitmap.getWidth() != iMax || this.mBlurredBitmap.getHeight() != iMax2) {
            releaseBitmap();
            try {
                try {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, config);
                    this.mBitmapToBlur = bitmapCreateBitmap;
                    if (bitmapCreateBitmap == null) {
                        releaseBitmap();
                        return false;
                    }
                    this.mBlurringCanvas = new Canvas(this.mBitmapToBlur);
                    if (supportRenderScript && this.useBlur) {
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.mRenderScript, this.mBitmapToBlur, Allocation.MipmapControl.MIPMAP_NONE, 1);
                        this.mBlurInput = allocationCreateFromBitmap;
                        this.mBlurOutput = Allocation.createTyped(this.mRenderScript, allocationCreateFromBitmap.getType());
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax, iMax2, config);
                        this.mBlurredBitmap = bitmapCreateBitmap2;
                        if (bitmapCreateBitmap2 == null) {
                            releaseBitmap();
                            return false;
                        }
                    }
                    releaseBitmap();
                    return false;
                } catch (Exception e11) {
                    if (isDebug()) {
                        e11.printStackTrace();
                    }
                    releaseBitmap();
                    return false;
                }
            } catch (Throwable unused) {
                releaseBitmap();
                return false;
            }
        }
        return true;
    }

    public void release() {
        releaseBitmap();
        releaseScript();
    }

    public void setBlurRadius(float f10) {
        if (this.mBlurRadius != f10) {
            this.mBlurRadius = f10;
            this.mDirty = true;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            C16412h0.m82600a("Downsample factor must be greater than 0.");
        } else if (this.mDownsampleFactor != f10) {
            this.mDownsampleFactor = f10;
            this.mDirty = true;
            releaseBitmap();
            invalidate();
        }
    }

    public void setOverlayColor(int i10) {
        if (this.mOverlayColor != i10) {
            this.mOverlayColor = i10;
            invalidate();
        }
    }

    public BlurView setOverrideOverlayColor(boolean z10) {
        log("setOverrideOverlayColor: " + z10);
        this.overrideOverlayColor = z10;
        return this;
    }

    public void setRadiusPx(float f10) {
        if (this.mRadius != f10) {
            this.mRadius = f10;
            this.mDirty = true;
            invalidate();
        }
    }

    public BlurView setUseBlur(boolean z10) {
        this.useBlur = z10;
        invalidate();
        return this;
    }

    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDownsampleFactor = 4.0f;
        this.mOverlayColor = -1;
        this.mBlurRadius = 35.0f;
        this.overrideOverlayColor = false;
        this.mRadius = LlmConfig.TEMPERATURE_MIN;
        this.mRectSrc = new Rect();
        this.mRectDst = new Rect();
        this.isInit = false;
        this.preDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.kongzue.dialogx.util.views.BlurView.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                int[] iArr = new int[2];
                Bitmap bitmap = BlurView.this.mBlurredBitmap;
                View view = BlurView.this.mDecorView;
                if (view != null && BlurView.this.isShown() && BlurView.this.prepare()) {
                    boolean z10 = BlurView.this.mBlurredBitmap != bitmap;
                    view.getLocationInWindow(iArr);
                    int i10 = -iArr[0];
                    int i11 = -iArr[1];
                    BlurView.this.getLocationInWindow(iArr);
                    int i12 = i10 + iArr[0];
                    int i13 = i11 + iArr[1];
                    BlurView.this.mBitmapToBlur.eraseColor(BlurView.this.mOverlayColor & 16777215);
                    int iSave = BlurView.this.mBlurringCanvas.save();
                    BlurView.this.mIsRendering = true;
                    BlurView.access$708();
                    try {
                        try {
                            BlurView.this.mBlurringCanvas.scale((BlurView.this.mBitmapToBlur.getWidth() * 1.0f) / BlurView.this.getWidth(), (BlurView.this.mBitmapToBlur.getHeight() * 1.0f) / BlurView.this.getHeight());
                            BlurView.this.mBlurringCanvas.translate(-i12, -i13);
                            if (view.getBackground() != null) {
                                view.getBackground().draw(BlurView.this.mBlurringCanvas);
                            }
                            view.draw(BlurView.this.mBlurringCanvas);
                        } catch (Exception e10) {
                            if (BlurView.isDebug()) {
                                e10.printStackTrace();
                            }
                        }
                        BlurView.this.mIsRendering = false;
                        BlurView.access$710();
                        BlurView.this.mBlurringCanvas.restoreToCount(iSave);
                        BlurView blurView = BlurView.this;
                        blurView.blur(blurView.mBitmapToBlur, BlurView.this.mBlurredBitmap);
                        if (z10 || BlurView.this.mDifferentRoot) {
                            BlurView.this.invalidate();
                        }
                    } catch (Throwable th2) {
                        BlurView.this.mIsRendering = false;
                        BlurView.access$710();
                        BlurView.this.mBlurringCanvas.restoreToCount(iSave);
                        throw th2;
                    }
                }
                return true;
            }
        };
        this.useBlur = true;
        init(context, attributeSet);
    }

    public BlurView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mDownsampleFactor = 4.0f;
        this.mOverlayColor = -1;
        this.mBlurRadius = 35.0f;
        this.overrideOverlayColor = false;
        this.mRadius = LlmConfig.TEMPERATURE_MIN;
        this.mRectSrc = new Rect();
        this.mRectDst = new Rect();
        this.isInit = false;
        this.preDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.kongzue.dialogx.util.views.BlurView.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                int[] iArr = new int[2];
                Bitmap bitmap = BlurView.this.mBlurredBitmap;
                View view = BlurView.this.mDecorView;
                if (view != null && BlurView.this.isShown() && BlurView.this.prepare()) {
                    boolean z10 = BlurView.this.mBlurredBitmap != bitmap;
                    view.getLocationInWindow(iArr);
                    int i11 = -iArr[0];
                    int i12 = -iArr[1];
                    BlurView.this.getLocationInWindow(iArr);
                    int i13 = i11 + iArr[0];
                    int i14 = i12 + iArr[1];
                    BlurView.this.mBitmapToBlur.eraseColor(BlurView.this.mOverlayColor & 16777215);
                    int iSave = BlurView.this.mBlurringCanvas.save();
                    BlurView.this.mIsRendering = true;
                    BlurView.access$708();
                    try {
                        try {
                            BlurView.this.mBlurringCanvas.scale((BlurView.this.mBitmapToBlur.getWidth() * 1.0f) / BlurView.this.getWidth(), (BlurView.this.mBitmapToBlur.getHeight() * 1.0f) / BlurView.this.getHeight());
                            BlurView.this.mBlurringCanvas.translate(-i13, -i14);
                            if (view.getBackground() != null) {
                                view.getBackground().draw(BlurView.this.mBlurringCanvas);
                            }
                            view.draw(BlurView.this.mBlurringCanvas);
                        } catch (Exception e10) {
                            if (BlurView.isDebug()) {
                                e10.printStackTrace();
                            }
                        }
                        BlurView.this.mIsRendering = false;
                        BlurView.access$710();
                        BlurView.this.mBlurringCanvas.restoreToCount(iSave);
                        BlurView blurView = BlurView.this;
                        blurView.blur(blurView.mBitmapToBlur, BlurView.this.mBlurredBitmap);
                        if (z10 || BlurView.this.mDifferentRoot) {
                            BlurView.this.invalidate();
                        }
                    } catch (Throwable th2) {
                        BlurView.this.mIsRendering = false;
                        BlurView.access$710();
                        BlurView.this.mBlurringCanvas.restoreToCount(iSave);
                        throw th2;
                    }
                }
                return true;
            }
        };
        this.useBlur = true;
        init(context, attributeSet);
    }
}
