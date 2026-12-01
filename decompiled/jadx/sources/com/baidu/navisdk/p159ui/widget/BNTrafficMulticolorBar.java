package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BNTrafficMulticolorBar extends View {
    private static final String TAG = "BNTrafficMulticolorBar";
    DecimalFormat dec;
    private Paint mBGPaint;
    private Bitmap mCacheBitmap;
    private Canvas mCacheCanvas;
    private List<C4912r> mRoadConditionItems;
    private Paint paint;
    private int totalLength;

    public BNTrafficMulticolorBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.dec = new DecimalFormat("0.00");
        this.mRoadConditionItems = new ArrayList();
        this.mCacheBitmap = null;
        this.mCacheCanvas = null;
        initPaint();
    }

    private void initPaint() {
        if (this.paint == null) {
            Paint paint = new Paint();
            this.paint = paint;
            paint.setAntiAlias(true);
        }
        if (this.mBGPaint == null) {
            Paint paint2 = new Paint();
            this.mBGPaint = paint2;
            paint2.setAntiAlias(true);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        int i10 = height / 2;
        if (height <= 0 || width <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "onDraw height: " + height + ";rootViewWidth:" + width);
                return;
            }
            return;
        }
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap == null || this.mCacheCanvas == null) {
            if (C4823k.f22765a && bitmap != null && !bitmap.isRecycled()) {
                this.mCacheBitmap.recycle();
            }
            this.mCacheBitmap = null;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_4444);
            this.mCacheBitmap = bitmapCreateBitmap;
            bitmapCreateBitmap.eraseColor(0);
            this.mCacheCanvas = new Canvas(this.mCacheBitmap);
        }
        if (this.mCacheBitmap == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onDraw --> mCacheBitmap= " + this.mCacheBitmap);
                return;
            }
            return;
        }
        canvas.drawARGB(0, 0, 0, 0);
        canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, width, height, this.mBGPaint, 31);
        List<C4912r> list = this.mRoadConditionItems;
        if (list != null && !list.isEmpty()) {
            int size = this.mRoadConditionItems.size();
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                C4912r c4912r = this.mRoadConditionItems.get(i13);
                try {
                    int i14 = (int) (((double) width) * Double.parseDouble(this.dec.format(((double) (c4912r.f23441c - i11)) / ((double) this.totalLength))));
                    this.paint.setColor(c4912r.m22419a());
                    int i15 = i14 + i12;
                    this.mCacheCanvas.drawRect(new Rect(i12, 0, i15, height), this.paint);
                    i12 = i15;
                    i11 = c4912r.f23441c;
                } catch (Exception unused) {
                }
            }
        }
        try {
            Rect rect = new Rect(0, 0, width, height);
            float f10 = i10;
            canvas.drawRoundRect(new RectF(rect), f10, f10, this.mBGPaint);
            this.mBGPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(this.mCacheBitmap, rect, rect, this.mBGPaint);
            this.mBGPaint.setXfermode(null);
            canvas.restore();
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_GUIDE;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38108a("BNTrafficMulticolorBar_onDraw", e10);
            }
        }
    }

    public void recycle() {
        if (LogUtil.LOGGABLE) {
            Log.e(TAG, "recycle ->");
        }
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap != null) {
            if (C4823k.f22765a && Build.VERSION.SDK_INT < 28) {
                bitmap.recycle();
            }
            this.mCacheBitmap = null;
        }
        this.mCacheCanvas = null;
    }

    public void setMulticolorData(List<C4912r> list) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("data:");
            if (list == null) {
                enumC7268i.m38122e(TAG, "updateData data is null");
            } else if (list.size() <= 0) {
                enumC7268i.m38122e(TAG, "updateData data is empty");
            } else {
                for (C4912r c4912r : list) {
                    sb2.append("\n\t----");
                    sb2.append(c4912r.toString());
                }
                EnumC7268i.COMMON.m38122e(TAG, "updateData->".concat(sb2.toString()));
            }
        }
        if (list == null || list.size() == 0) {
            return;
        }
        List<C4912r> list2 = this.mRoadConditionItems;
        if (list2 != null) {
            list2.clear();
        } else {
            this.mRoadConditionItems = new ArrayList();
        }
        this.mRoadConditionItems.addAll(list);
        List<C4912r> list3 = this.mRoadConditionItems;
        this.totalLength = list3.get(list3.size() - 1).f23441c;
        invalidate();
    }

    public BNTrafficMulticolorBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dec = new DecimalFormat("0.00");
        this.mRoadConditionItems = new ArrayList();
        this.mCacheBitmap = null;
        this.mCacheCanvas = null;
        initPaint();
    }

    public BNTrafficMulticolorBar(Context context) {
        super(context);
        this.dec = new DecimalFormat("0.00");
        this.mRoadConditionItems = new ArrayList();
        this.mCacheBitmap = null;
        this.mCacheCanvas = null;
        initPaint();
    }
}
