package com.baidu.platform.comapi.wnplatform.arclayout;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import com.baidu.platform.comapi.wnplatform.arclayout.p206b.C7793b;
import com.baidu.platform.comapi.wnplatform.arclayout.p206b.InterfaceC7792a;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.arclayout.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7791a extends RelativeLayout {
    private Bitmap clipBitmap;
    private InterfaceC7792a clipManager;
    private final Paint clipPaint;
    private final Path clipPath;
    protected Drawable drawable;
    protected PorterDuffXfermode pdMode;
    final Path rectView;
    private boolean requiersShapeUpdate;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.arclayout.a$a */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Path pathMo41913c;
            if (AbstractC7791a.this.clipManager == null || (pathMo41913c = AbstractC7791a.this.clipManager.mo41913c()) == null) {
                return;
            }
            try {
                outline.setConvexPath(pathMo41913c);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public AbstractC7791a(Context context) {
        super(context);
        this.clipPaint = new Paint(1);
        this.clipPath = new Path();
        this.pdMode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.drawable = null;
        this.clipManager = new C7793b();
        this.requiersShapeUpdate = true;
        this.rectView = new Path();
        init(context, null);
    }

    private void calculateLayout(int i10, int i11) {
        this.rectView.reset();
        this.rectView.addRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth() * 1.0f, getHeight() * 1.0f, Path.Direction.CW);
        InterfaceC7792a interfaceC7792a = this.clipManager;
        if (interfaceC7792a != null && i10 > 0 && i11 > 0) {
            interfaceC7792a.mo41912b(i10, i11);
            this.clipPath.reset();
            this.clipPath.set(this.clipManager.mo41909a(i10, i11));
            if (requiresBitmap()) {
                Bitmap bitmap = this.clipBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.clipBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.clipBitmap);
                Drawable drawable = this.drawable;
                if (drawable != null) {
                    drawable.setBounds(0, 0, i10, i11);
                    this.drawable.draw(canvas);
                } else {
                    canvas.drawPath(this.clipPath, this.clipManager.mo41911b());
                }
            }
            if (Build.VERSION.SDK_INT > 27) {
                this.rectView.op(this.clipPath, Path.Op.DIFFERENCE);
            }
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.clipPaint.setAntiAlias(true);
        setDrawingCacheEnabled(true);
        setWillNotDraw(false);
        this.clipPaint.setColor(-16776961);
        this.clipPaint.setStyle(Paint.Style.FILL);
        this.clipPaint.setStrokeWidth(1.0f);
        int i10 = Build.VERSION.SDK_INT;
        Paint paint = this.clipPaint;
        if (i10 <= 27) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            setLayerType(1, this.clipPaint);
        } else {
            paint.setXfermode(this.pdMode);
            setLayerType(1, null);
        }
    }

    private boolean requiresBitmap() {
        if (isInEditMode()) {
            return true;
        }
        InterfaceC7792a interfaceC7792a = this.clipManager;
        return (interfaceC7792a != null && interfaceC7792a.mo41910a()) || this.drawable != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.requiersShapeUpdate) {
            calculateLayout(canvas.getWidth(), canvas.getHeight());
            this.requiersShapeUpdate = false;
        }
        if (requiresBitmap()) {
            this.clipPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.clipBitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.clipPaint);
        } else if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.clipPath, this.clipPaint);
        } else {
            canvas.drawPath(this.rectView, this.clipPaint);
        }
        setLayerType(2, null);
    }

    public int dpToPx(float f10) {
        return (int) TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
    }

    @Override // android.view.View
    @TargetApi(21)
    public ViewOutlineProvider getOutlineProvider() {
        return new a();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            requiresShapeUpdate();
        }
    }

    public void requiresShapeUpdate() {
        this.requiersShapeUpdate = true;
        postInvalidate();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
    }

    public void setClipPathCreator(C7793b.a aVar) {
        ((C7793b) this.clipManager).m41914a(aVar);
        requiresShapeUpdate();
    }

    public void setDrawable(Drawable drawable) {
        this.drawable = drawable;
        requiresShapeUpdate();
    }

    public AbstractC7791a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.clipPaint = new Paint(1);
        this.clipPath = new Path();
        this.pdMode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.drawable = null;
        this.clipManager = new C7793b();
        this.requiersShapeUpdate = true;
        this.rectView = new Path();
        init(context, attributeSet);
    }

    public AbstractC7791a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.clipPaint = new Paint(1);
        this.clipPath = new Path();
        this.pdMode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.drawable = null;
        this.clipManager = new C7793b();
        this.requiersShapeUpdate = true;
        this.rectView = new Path();
        init(context, attributeSet);
    }
}
