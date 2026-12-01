package p654u9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Looper;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: renamed from: u9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18979a extends View {

    /* JADX INFO: renamed from: a */
    public Context f96451a;

    /* JADX INFO: renamed from: b */
    public Bitmap f96452b;

    /* JADX INFO: renamed from: c */
    public Bitmap f96453c;

    /* JADX INFO: renamed from: d */
    public String f96454d;

    /* JADX INFO: renamed from: e */
    public int f96455e;

    /* JADX INFO: renamed from: f */
    public int f96456f;

    /* JADX INFO: renamed from: g */
    public int f96457g;

    /* JADX INFO: renamed from: h */
    public float f96458h;

    /* JADX INFO: renamed from: i */
    public Paint f96459i;

    /* JADX INFO: renamed from: j */
    public Rect f96460j;

    /* JADX INFO: renamed from: k */
    public Rect f96461k;

    /* JADX INFO: renamed from: l */
    public Paint f96462l;

    /* JADX INFO: renamed from: m */
    public Rect f96463m;

    /* JADX INFO: renamed from: n */
    public Paint.FontMetricsInt f96464n;

    /* JADX INFO: renamed from: o */
    public boolean f96465o;

    /* JADX INFO: renamed from: p */
    public boolean f96466p;

    /* JADX INFO: renamed from: q */
    public int f96467q;

    /* JADX INFO: renamed from: r */
    public int f96468r;

    /* JADX INFO: renamed from: a */
    public final Rect m92211a(Rect rect, Bitmap bitmap) {
        float fHeight;
        float fWidth = (rect.width() * 1.0f) / bitmap.getWidth();
        float fHeight2 = (rect.height() * 1.0f) / bitmap.getHeight();
        float fWidth2 = LlmConfig.TEMPERATURE_MIN;
        if (fWidth > fHeight2) {
            fHeight = 0.0f;
            fWidth2 = (rect.width() - (fHeight2 * bitmap.getWidth())) / 2.0f;
        } else {
            fHeight = (rect.height() - (fWidth * bitmap.getHeight())) / 2.0f;
        }
        this.f96461k.set((int) (rect.left + fWidth2 + 0.5f), (int) (rect.top + fHeight + 0.5f), (int) ((rect.right - fWidth2) + 0.5f), (int) ((rect.bottom - fHeight) + 0.5f));
        return this.f96461k;
    }

    /* JADX INFO: renamed from: b */
    public final float m92212b(Context context, float f10) {
        return (int) (f10 * context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: c */
    public final void m92213c(Canvas canvas) {
        int iM92212b;
        Bitmap bitmapCreateBitmap;
        int measuredWidth = getMeasuredWidth() / 14;
        int measuredHeight = getMeasuredHeight() / 9;
        if (measuredWidth >= measuredHeight) {
            measuredWidth = measuredHeight;
        }
        int i10 = this.f96467q;
        if (i10 <= 0) {
            if (i10 != 0 && this.f96466p) {
                Paint paint = new Paint();
                paint.setColor(this.f96468r);
                paint.setAntiAlias(true);
                float measuredWidth2 = (getMeasuredWidth() / 10) * 6.0f;
                float fM92212b = m92212b(getContext(), 5.0f);
                if (measuredWidth > 10) {
                    measuredWidth = 10;
                }
                float fM92212b2 = m92212b(getContext(), measuredWidth);
                canvas.drawOval(new RectF(measuredWidth2, fM92212b, measuredWidth2 + fM92212b2, fM92212b2 + fM92212b), paint);
                return;
            }
            return;
        }
        Paint paint2 = new Paint();
        paint2.setColor(this.f96468r);
        paint2.setAntiAlias(true);
        int i11 = this.f96467q;
        String strValueOf = i11 > 99 ? "99+" : String.valueOf(i11);
        float f10 = measuredWidth;
        float f11 = f10 / 1.5f;
        if (f11 == LlmConfig.TEMPERATURE_MIN) {
            f11 = 5.0f;
        }
        int iM92212b2 = (int) m92212b(this.f96451a, f10);
        if (strValueOf.length() == 1) {
            iM92212b = (int) m92212b(this.f96451a, f10);
            bitmapCreateBitmap = Bitmap.createBitmap(iM92212b, iM92212b2, Bitmap.Config.ARGB_8888);
        } else {
            int length = strValueOf.length();
            Context context = this.f96451a;
            if (length == 2) {
                iM92212b = (int) m92212b(context, measuredWidth + 5);
                bitmapCreateBitmap = Bitmap.createBitmap(iM92212b, iM92212b2, Bitmap.Config.ARGB_8888);
            } else {
                iM92212b = (int) m92212b(context, measuredWidth + 8);
                bitmapCreateBitmap = Bitmap.createBitmap(iM92212b, iM92212b, Bitmap.Config.ARGB_8888);
            }
        }
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        float f12 = iM92212b;
        float f13 = iM92212b2;
        canvas2.drawRoundRect(new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f12, f13), 50.0f, 50.0f, paint2);
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setTextSize(m92212b(this.f96451a, f11));
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(Typeface.DEFAULT_BOLD);
        Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
        float f14 = fontMetrics.descent;
        canvas2.drawText(strValueOf, f12 / 2.0f, ((f13 / 2.0f) - f14) + ((f14 - fontMetrics.ascent) / 2.0f), paint3);
        canvas.drawBitmap(bitmapCreateBitmap, (getMeasuredWidth() / 10) * 6.0f, m92212b(this.f96451a, 5.0f), (Paint) null);
        bitmapCreateBitmap.recycle();
    }

    /* JADX INFO: renamed from: d */
    public final void m92214d() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public int getBadgeNumber() {
        return this.f96467q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iCeil = (int) Math.ceil(this.f96458h * 255.0f);
        Bitmap bitmap = this.f96452b;
        if (bitmap != null && this.f96453c != null) {
            Rect rectM92211a = m92211a(this.f96460j, bitmap);
            this.f96459i.reset();
            this.f96459i.setAntiAlias(true);
            this.f96459i.setFilterBitmap(true);
            this.f96459i.setAlpha(255 - iCeil);
            canvas.drawBitmap(this.f96452b, (Rect) null, rectM92211a, this.f96459i);
            this.f96459i.reset();
            this.f96459i.setAntiAlias(true);
            this.f96459i.setFilterBitmap(true);
            this.f96459i.setAlpha(iCeil);
            canvas.drawBitmap(this.f96453c, (Rect) null, rectM92211a, this.f96459i);
        }
        if (this.f96454d != null) {
            this.f96462l.setColor(this.f96455e);
            this.f96462l.setAlpha(255 - iCeil);
            String str = this.f96454d;
            Rect rect = this.f96463m;
            canvas.drawText(str, rect.left, rect.bottom - (this.f96464n.bottom / 2), this.f96462l);
            this.f96462l.setColor(this.f96456f);
            this.f96462l.setAlpha(iCeil);
            String str2 = this.f96454d;
            Rect rect2 = this.f96463m;
            canvas.drawText(str2, rect2.left, rect2.bottom - (this.f96464n.bottom / 2), this.f96462l);
        }
        if (this.f96465o) {
            return;
        }
        m92213c(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f96454d == null && (this.f96452b == null || this.f96453c == null)) {
            C16412h0.m82600a("必须设置 tabText 或者 tabIconSelected、tabIconNormal 两个，或者全部设置");
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int measuredWidth = (getMeasuredWidth() - paddingLeft) - paddingRight;
        int measuredHeight = (getMeasuredHeight() - paddingTop) - paddingBottom;
        String str = this.f96454d;
        if (str != null && this.f96452b != null) {
            this.f96460j.set(paddingLeft, paddingTop, paddingLeft + measuredWidth, (measuredHeight - (this.f96463m.height() + this.f96457g)) + paddingTop);
            int iWidth = paddingLeft + ((measuredWidth - this.f96463m.width()) / 2);
            int i12 = this.f96460j.bottom + this.f96457g;
            Rect rect = this.f96463m;
            rect.set(iWidth, i12, rect.width() + iWidth, this.f96463m.height() + i12);
            return;
        }
        if (str == null) {
            this.f96460j.set(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
        } else if (this.f96452b == null) {
            int iWidth2 = paddingLeft + ((measuredWidth - this.f96463m.width()) / 2);
            int iHeight = paddingTop + ((measuredHeight - this.f96463m.height()) / 2);
            Rect rect2 = this.f96463m;
            rect2.set(iWidth2, iHeight, rect2.width() + iWidth2, this.f96463m.height() + iHeight);
        }
    }

    public void setIconAlpha(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f) {
            C16412h0.m82600a("透明度必须是 0.0 - 1.0");
        } else {
            this.f96458h = f10;
            m92214d();
        }
    }
}
