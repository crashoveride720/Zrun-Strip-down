package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.client.android.R$color;
import com.google.zxing.client.android.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p287di.C13112t;
import p580qg.C17685t;

/* JADX INFO: loaded from: classes4.dex */
public class ViewfinderView extends View {

    /* JADX INFO: renamed from: n */
    public static final int[] f65819n = {0, 64, 128, 192, 255, 192, 128, 64};

    /* JADX INFO: renamed from: a */
    public final Paint f65820a;

    /* JADX INFO: renamed from: b */
    public Bitmap f65821b;

    /* JADX INFO: renamed from: c */
    public int f65822c;

    /* JADX INFO: renamed from: d */
    public final int f65823d;

    /* JADX INFO: renamed from: e */
    public final int f65824e;

    /* JADX INFO: renamed from: f */
    public final int f65825f;

    /* JADX INFO: renamed from: g */
    public boolean f65826g;

    /* JADX INFO: renamed from: h */
    public int f65827h;

    /* JADX INFO: renamed from: i */
    public List<C17685t> f65828i;

    /* JADX INFO: renamed from: j */
    public List<C17685t> f65829j;

    /* JADX INFO: renamed from: k */
    public C11399a f65830k;

    /* JADX INFO: renamed from: l */
    public Rect f65831l;

    /* JADX INFO: renamed from: m */
    public C13112t f65832m;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.ViewfinderView$a */
    public class C11398a implements C11399a.f {
        public C11398a() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: a */
        public void mo63206a() {
            ViewfinderView.this.m63205b();
            ViewfinderView.this.invalidate();
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: b */
        public void mo63207b() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: c */
        public void mo63208c(Exception exc) {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: d */
        public void mo63209d() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: e */
        public void mo63210e() {
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65820a = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_finder);
        this.f65822c = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_viewfinder_mask, resources.getColor(R$color.zxing_viewfinder_mask));
        this.f65823d = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_result_view, resources.getColor(R$color.zxing_result_view));
        this.f65824e = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_viewfinder_laser, resources.getColor(R$color.zxing_viewfinder_laser));
        this.f65825f = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_possible_result_points, resources.getColor(R$color.zxing_possible_result_points));
        this.f65826g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f65827h = 0;
        this.f65828i = new ArrayList(20);
        this.f65829j = new ArrayList(20);
    }

    /* JADX INFO: renamed from: a */
    public void m63204a(C17685t c17685t) {
        if (this.f65828i.size() < 20) {
            this.f65828i.add(c17685t);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m63205b() {
        C11399a c11399a = this.f65830k;
        if (c11399a == null) {
            return;
        }
        Rect framingRect = c11399a.getFramingRect();
        C13112t previewSize = this.f65830k.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.f65831l = framingRect;
        this.f65832m = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C13112t c13112t;
        m63205b();
        Rect rect = this.f65831l;
        if (rect == null || (c13112t = this.f65832m) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.f65820a.setColor(this.f65821b != null ? this.f65823d : this.f65822c);
        float f10 = width;
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f10, rect.top, this.f65820a);
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, rect.top, rect.left, rect.bottom + 1, this.f65820a);
        canvas.drawRect(rect.right + 1, rect.top, f10, rect.bottom + 1, this.f65820a);
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, rect.bottom + 1, f10, height, this.f65820a);
        if (this.f65821b != null) {
            this.f65820a.setAlpha(160);
            canvas.drawBitmap(this.f65821b, (Rect) null, rect, this.f65820a);
            return;
        }
        if (this.f65826g) {
            this.f65820a.setColor(this.f65824e);
            Paint paint = this.f65820a;
            int[] iArr = f65819n;
            paint.setAlpha(iArr[this.f65827h]);
            this.f65827h = (this.f65827h + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.f65820a);
        }
        float width2 = getWidth() / c13112t.f73804a;
        float height2 = getHeight() / c13112t.f73805b;
        if (!this.f65829j.isEmpty()) {
            this.f65820a.setAlpha(80);
            this.f65820a.setColor(this.f65825f);
            for (C17685t c17685t : this.f65829j) {
                canvas.drawCircle((int) (c17685t.m86265c() * width2), (int) (c17685t.m86266d() * height2), 3.0f, this.f65820a);
            }
            this.f65829j.clear();
        }
        if (!this.f65828i.isEmpty()) {
            this.f65820a.setAlpha(160);
            this.f65820a.setColor(this.f65825f);
            for (C17685t c17685t2 : this.f65828i) {
                canvas.drawCircle((int) (c17685t2.m86265c() * width2), (int) (c17685t2.m86266d() * height2), 6.0f, this.f65820a);
            }
            List<C17685t> list = this.f65828i;
            List<C17685t> list2 = this.f65829j;
            this.f65828i = list2;
            this.f65829j = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(C11399a c11399a) {
        this.f65830k = c11399a;
        c11399a.m63223i(new C11398a());
    }

    public void setLaserVisibility(boolean z10) {
        this.f65826g = z10;
    }

    public void setMaskColor(int i10) {
        this.f65822c = i10;
    }
}
