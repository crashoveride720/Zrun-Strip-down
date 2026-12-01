package com.kongzue.dialogx.util.views;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.impl.ActivityLifecycleImpl;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.util.DialogXFloatingWindowActivity;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class ActivityScreenShotImageView extends ImageView {
    public static boolean hideContentView = false;
    public static boolean useHardwareRenderingMode = true;
    private WeakReference<View> contentView;
    BaseDialog dialog;
    float height;
    public boolean hideActivityContentView;
    private boolean inited;
    private boolean isScreenshotSuccess;
    float mRadius;
    boolean readyDraw;
    private int screenHeight;
    private int screenWidth;
    float width;

    public ActivityScreenShotImageView(Context context) {
        super(context);
        this.readyDraw = false;
        this.inited = false;
        init(null);
    }

    private void doScreenshotActivityAndZoom() {
        ViewGroup decorView = getDecorView();
        if (decorView == null) {
            return;
        }
        drawViewImage(decorView);
        setVisibility(0);
        this.inited = true;
    }

    private void drawViewImage(View view) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        this.dialog.getDialogView().setVisibility(8);
        setContentViewVisibility(true);
        if (view.getWidth() + view.getHeight() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            view.draw(new Canvas(bitmapCreateBitmap));
        } catch (Exception e10) {
            if (DialogX.DEBUGMODE) {
                e10.printStackTrace();
            }
            if (useHardwareRenderingMode) {
                useHardwareRenderingMode = false;
                requestLayoutType();
                drawViewImage(view);
            }
        }
        setImageBitmap(Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, view.getWidth(), view.getHeight()));
        this.isScreenshotSuccess = true;
        setContentViewVisibility(false);
        this.dialog.getDialogView().setVisibility(0);
        this.dialog.getDialogView().requestFocus();
    }

    private ViewGroup getDecorView() {
        BaseDialog baseDialog = this.dialog;
        if (baseDialog != null) {
            return (ViewGroup) baseDialog.getOwnActivity().getWindow().getDecorView();
        }
        Activity topActivity = ActivityLifecycleImpl.getTopActivity();
        if (topActivity != null) {
            return topActivity instanceof DialogXFloatingWindowActivity ? (ViewGroup) ((DialogXFloatingWindowActivity) topActivity).getFromActivity().getWindow().getDecorView() : (ViewGroup) topActivity.getWindow().getDecorView();
        }
        return null;
    }

    private void init(AttributeSet attributeSet) {
        requestLayoutType();
    }

    private void refreshImage() {
        if (isAttachedToWindow()) {
            if (this.screenWidth == getMeasuredWidth() && this.screenHeight == getMeasuredHeight()) {
                return;
            }
            this.screenWidth = getMeasuredWidth();
            this.screenHeight = getMeasuredHeight();
            doScreenshotActivityAndZoom();
        }
    }

    private void requestLayoutType() {
        setLayerType(useHardwareRenderingMode ? 2 : 1, null);
    }

    public void bindDialog(BaseDialog baseDialog) {
        this.dialog = baseDialog;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setContentViewVisibility(true);
        WeakReference<View> weakReference = this.contentView;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.readyDraw) {
            super.onDraw(canvas);
        }
        float f10 = this.width;
        float f11 = this.mRadius;
        if (f10 >= f11 && this.height > f11) {
            if (this.isScreenshotSuccess) {
                canvas.drawColor(-16777216);
            }
            Path path = new Path();
            path.moveTo(this.mRadius, LlmConfig.TEMPERATURE_MIN);
            path.lineTo(this.width - this.mRadius, LlmConfig.TEMPERATURE_MIN);
            float f12 = this.width;
            path.quadTo(f12, LlmConfig.TEMPERATURE_MIN, f12, this.mRadius);
            path.lineTo(this.width, this.height - this.mRadius);
            float f13 = this.width;
            float f14 = this.height;
            path.quadTo(f13, f14, f13 - this.mRadius, f14);
            path.lineTo(this.mRadius, this.height);
            float f15 = this.height;
            path.quadTo(LlmConfig.TEMPERATURE_MIN, f15, LlmConfig.TEMPERATURE_MIN, f15 - this.mRadius);
            path.lineTo(LlmConfig.TEMPERATURE_MIN, this.mRadius);
            path.quadTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.mRadius, LlmConfig.TEMPERATURE_MIN);
            canvas.clipPath(path);
        }
        canvas.drawColor(-1);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.width != getWidth() || this.height != getHeight()) {
            refreshImage();
        }
        this.width = getWidth();
        this.height = getHeight();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.isScreenshotSuccess) {
            return;
        }
        refreshImage();
    }

    public void setContentViewVisibility(boolean z10) {
        if (hideContentView || this.hideActivityContentView) {
            if (z10) {
                WeakReference<View> weakReference = this.contentView;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                this.contentView.get().setVisibility(0);
                return;
            }
            ViewGroup decorView = getDecorView();
            Objects.requireNonNull(decorView);
            View childAt = decorView.getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(8);
                this.contentView = new WeakReference<>(childAt);
            }
        }
    }

    public void setRadius(float f10) {
        this.mRadius = f10;
        invalidate();
    }

    public void setScale(float f10) {
        setScaleX(f10);
        setScaleY(f10);
        this.readyDraw = true;
    }

    public ActivityScreenShotImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.readyDraw = false;
        this.inited = false;
        init(attributeSet);
    }

    public ActivityScreenShotImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.readyDraw = false;
        this.inited = false;
        init(attributeSet);
    }
}
