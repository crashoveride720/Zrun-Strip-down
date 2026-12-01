package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RoadCondBar extends View {
    private static final String TAG = "RoadCondBar";
    private NinePatchDrawable bgBitmap;
    private Bitmap carPointBitmap;
    private float carPointEdgeWidth;
    private float carPointPlaintEdge;
    private float carPointSize;
    private float colorBarEdgeWidth;
    private float colorBarMarginTop;
    private boolean hasSetData;
    private int height;
    private Paint mBGPaint;
    private Bitmap mCacheBitmap;
    private Canvas mCacheCanvas;
    private double mCurCarProgress;
    private int mItemTotalIndex;
    private int mLastH;
    private int mLastW;
    private Paint[] mPaints;
    private Paint mPassPaint;
    private List<C4912r> mRoadConditionItems;
    private int width;

    public RoadCondBar(Context context) {
        super(context);
        this.colorBarEdgeWidth = 16.0f;
        this.colorBarMarginTop = 13.34f;
        this.carPointSize = 54.6f;
        this.carPointEdgeWidth = LlmConfig.TEMPERATURE_MIN;
        this.carPointPlaintEdge = 6.0f;
        this.mCurCarProgress = 0.0d;
        this.mRoadConditionItems = new ArrayList();
        this.mItemTotalIndex = 0;
        this.mBGPaint = null;
        this.mPaints = new Paint[5];
        this.mPassPaint = null;
        this.mCacheBitmap = null;
        this.mCacheCanvas = null;
        this.mLastW = 0;
        this.mLastH = 0;
        this.height = 0;
        this.width = 0;
        this.bgBitmap = null;
        this.carPointBitmap = null;
        this.hasSetData = false;
        init(context);
    }

    private float getRoadConditionItemDrawHeight(int i10, int i11, int i12) {
        int i13 = this.mItemTotalIndex;
        return i13 <= 0 ? LlmConfig.TEMPERATURE_MIN : (float) ((((((double) (i12 - this.colorBarMarginTop)) * 1.0d) * ((double) (i11 - i10))) * 1.0d) / ((double) i13));
    }

    private void init(Context context) {
        initPaints();
        initSize(context);
        this.bgBitmap = (NinePatchDrawable) C7080b.m37806f(C4662R.drawable.nsdk_drawable_roadcondition_fg);
        this.carPointBitmap = C7080b.m37780a(C4662R.drawable.nsdk_drawable_roadcondition_carpoint);
        setBackgroundDrawable(null);
        Log.e(TAG, "graphics.Bitmap 初始化 -> viewHash= " + hashCode() + ",BitmapHash = " + this.carPointBitmap.hashCode());
    }

    private void initPaints() {
        Paint paint = new Paint();
        this.mBGPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mPassPaint = paint2;
        paint2.setColor(-3158065);
        this.mPaints[0] = new Paint();
        this.mPaints[0].setColor(C4912r.m22418b(0));
        this.mPaints[1] = new Paint();
        this.mPaints[1].setColor(C4912r.m22418b(1));
        this.mPaints[2] = new Paint();
        this.mPaints[2].setColor(C4912r.m22418b(2));
        this.mPaints[3] = new Paint();
        this.mPaints[3].setColor(C4912r.m22418b(3));
        this.mPaints[4] = new Paint();
        this.mPaints[4].setColor(C4912r.m22418b(4));
    }

    private void initSize(Context context) {
        this.colorBarEdgeWidth = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_8dp);
        this.carPointSize = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_27dp);
        this.colorBarMarginTop = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_7dp);
        this.carPointPlaintEdge = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp);
    }

    private boolean isDataValid() {
        List<C4912r> list = this.mRoadConditionItems;
        return list != null && list.size() > 0;
    }

    public void dispose() {
        if (LogUtil.LOGGABLE) {
            Log.e(TAG, "dispose ->");
        }
        recycle();
        List<C4912r> list = this.mRoadConditionItems;
        if (list != null) {
            list.clear();
        }
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        super.onDraw(canvas);
        int i11 = this.width;
        if (i11 <= 0 || (i10 = this.height) <= 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onDraw-> width= " + this.width + ", height= " + this.height);
                return;
            }
            return;
        }
        if (!this.hasSetData) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onDraw-> hasSetData false");
                return;
            }
            return;
        }
        Bitmap bitmap = this.mCacheBitmap;
        int i12 = 0;
        if (bitmap == null || this.mCacheCanvas == null || i11 != this.mLastW || i10 != this.mLastH) {
            if (C4823k.f22765a && bitmap != null && !bitmap.isRecycled()) {
                this.mCacheBitmap.recycle();
            }
            this.mCacheBitmap = null;
            int i13 = this.width;
            this.mLastW = i13;
            int i14 = this.height;
            this.mLastH = i14;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_4444);
            this.mCacheBitmap = bitmapCreateBitmap;
            bitmapCreateBitmap.eraseColor(0);
            this.mCacheCanvas = new Canvas(this.mCacheBitmap);
        }
        if (this.mCacheBitmap == null || this.mCacheCanvas == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onDraw-> mCacheBitmap= " + this.mCacheBitmap + ", mCacheCanvas= " + this.mCacheCanvas);
                return;
            }
            return;
        }
        float f10 = this.height - this.carPointSize;
        this.bgBitmap.setBounds(new Rect(0, 0, this.width, (int) ((this.height - this.carPointSize) + this.colorBarMarginTop)));
        this.bgBitmap.draw(canvas);
        canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.width, this.height, this.mBGPaint, 31);
        Canvas canvas2 = this.mCacheCanvas;
        float f11 = this.colorBarEdgeWidth;
        canvas2.drawRect(f11, this.colorBarMarginTop, this.width - f11, f10, this.mPaints[0]);
        if (isDataValid()) {
            int i15 = 0;
            float f12 = f10;
            while (i12 < this.mRoadConditionItems.size()) {
                C4912r c4912r = this.mRoadConditionItems.get(i12);
                float roadConditionItemDrawHeight = f12 - getRoadConditionItemDrawHeight(i15, c4912r.f23441c, (int) (this.height - this.carPointSize));
                int size = this.mRoadConditionItems.size();
                Canvas canvas3 = this.mCacheCanvas;
                if (size != 1) {
                    float f13 = this.colorBarEdgeWidth;
                    canvas3.drawRect(f13, roadConditionItemDrawHeight, this.width - f13, f12, this.mPaints[c4912r.f23440b]);
                } else {
                    float f14 = this.colorBarEdgeWidth;
                    canvas3.drawRect(f14, this.colorBarMarginTop, this.width - f14, f12, this.mPaints[c4912r.f23440b]);
                }
                i12++;
                f12 = roadConditionItemDrawHeight;
                i15 = c4912r.f23441c;
            }
        }
        float f15 = this.height - this.carPointSize;
        float f16 = this.colorBarMarginTop;
        int i16 = (int) ((((double) (f15 - f16)) * (1.0d - this.mCurCarProgress)) + ((double) f16));
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onDraw-> mCurCarProgress=" + this.mCurCarProgress + ", curCarPointH=" + i16);
        }
        Canvas canvas4 = this.mCacheCanvas;
        float f17 = this.colorBarEdgeWidth;
        float f18 = i16;
        canvas4.drawRect(f17, f18, this.width - f17, this.height - this.carPointSize, this.mPassPaint);
        try {
            float f19 = this.colorBarEdgeWidth;
            RectF rectF = new RectF(f19, this.colorBarMarginTop, this.width - f19, this.height - this.carPointSize);
            int i17 = this.width;
            float f20 = this.colorBarEdgeWidth;
            canvas.drawRoundRect(rectF, (i17 - (f20 * 2.0f)) / 2.0f, (i17 - (f20 * 2.0f)) / 2.0f, this.mBGPaint);
            this.mBGPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(this.mCacheBitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.mBGPaint);
            this.mBGPaint.setXfermode(null);
            canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.width, this.height, this.mBGPaint, 31);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RoadCondBar_onDraw", e10);
            }
        }
        try {
            float f21 = this.carPointEdgeWidth;
            float f22 = this.carPointPlaintEdge;
            canvas.drawBitmap(this.carPointBitmap, (Rect) null, new RectF(f21, f18 - f22, this.width - f21, (f18 + this.carPointSize) - f22), this.mBGPaint);
            canvas.restore();
        } catch (Exception e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RoadCondBar_onDraw", e11);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        long measuredHeight = getMeasuredHeight();
        long measuredWidth = getMeasuredWidth();
        long j10 = measuredHeight * measuredWidth * 16;
        if (measuredHeight <= 10000 && measuredWidth <= 10000 && j10 <= 2147483647L) {
            int i12 = (int) measuredWidth;
            this.width = i12;
            this.height = (int) measuredHeight;
            this.carPointEdgeWidth = (int) ((i12 - this.carPointSize) / 2.0f);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "---> BNRoadConditionView: cacheBitmapSize is " + j10 + ", cacheBitmapSize exceeds 32 bits ");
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
        if (this.bgBitmap != null) {
            this.bgBitmap = null;
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("graphics.Bitmap recycle -> viewHash= ");
            sb2.append(hashCode());
            sb2.append(",BitmapHash = ");
            Bitmap bitmap2 = this.carPointBitmap;
            sb2.append(bitmap2 == null ? "null" : Integer.valueOf(bitmap2.hashCode()));
            Log.e(TAG, sb2.toString());
        }
        Bitmap bitmap3 = this.carPointBitmap;
        if (bitmap3 != null) {
            if (C4823k.f22765a && Build.VERSION.SDK_INT < 28) {
                bitmap3.recycle();
            }
            this.carPointBitmap = null;
        }
    }

    public void resetData() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "resetData-> ");
        }
        List<C4912r> list = this.mRoadConditionItems;
        if (list != null) {
            list.clear();
        }
    }

    public void updateData(List<C4912r> list) {
        this.hasSetData = true;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("data:");
            if (list == null) {
                LogUtil.m37974e(TAG, "updateData data is null");
            } else if (list.size() <= 0) {
                LogUtil.m37974e(TAG, "updateData data is empty");
            } else {
                for (C4912r c4912r : list) {
                    sb2.append("\n\t----");
                    sb2.append(c4912r.toString());
                }
                LogUtil.m37974e(TAG, "updateData->".concat(sb2.toString()));
            }
        }
        if (list == null || list.size() == 0) {
            return;
        }
        List<C4912r> list2 = this.mRoadConditionItems;
        if (list2 != null) {
            list2.clear();
        }
        this.mRoadConditionItems.addAll(list);
        List<C4912r> list3 = this.mRoadConditionItems;
        this.mItemTotalIndex = list3.get(list3.size() - 1).f23441c;
    }

    public void updateProgress(double d10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "updateProgress-> carProgress=" + d10);
        }
        this.mCurCarProgress = d10;
        invalidate();
    }

    public RoadCondBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.colorBarEdgeWidth = 16.0f;
        this.colorBarMarginTop = 13.34f;
        this.carPointSize = 54.6f;
        this.carPointEdgeWidth = LlmConfig.TEMPERATURE_MIN;
        this.carPointPlaintEdge = 6.0f;
        this.mCurCarProgress = 0.0d;
        this.mRoadConditionItems = new ArrayList();
        this.mItemTotalIndex = 0;
        this.mBGPaint = null;
        this.mPaints = new Paint[5];
        this.mPassPaint = null;
        this.mCacheBitmap = null;
        this.mCacheCanvas = null;
        this.mLastW = 0;
        this.mLastH = 0;
        this.height = 0;
        this.width = 0;
        this.bgBitmap = null;
        this.carPointBitmap = null;
        this.hasSetData = false;
        init(context);
    }
}
