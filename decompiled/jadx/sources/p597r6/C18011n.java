package p597r6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.vectordrawable.graphics.drawable.AbstractC1238b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p045c7.EnumC2141f;
import p348g7.C13873b;
import p490n6.C16412h0;
import p508o6.C16668i;
import p614rp.C18211b1;
import to.C18912h;

/* JADX INFO: renamed from: r6.n */
/* JADX INFO: loaded from: classes.dex */
public final class C18011n extends Drawable implements Animatable {

    /* JADX INFO: renamed from: w */
    public static final a f92416w = new a(null);

    /* JADX INFO: renamed from: a */
    public final Movie f92417a;

    /* JADX INFO: renamed from: b */
    public final Bitmap.Config f92418b;

    /* JADX INFO: renamed from: c */
    public final EnumC2141f f92419c;

    /* JADX INFO: renamed from: h */
    public Canvas f92424h;

    /* JADX INFO: renamed from: i */
    public Bitmap f92425i;

    /* JADX INFO: renamed from: l */
    public float f92428l;

    /* JADX INFO: renamed from: m */
    public float f92429m;

    /* JADX INFO: renamed from: n */
    public boolean f92430n;

    /* JADX INFO: renamed from: o */
    public long f92431o;

    /* JADX INFO: renamed from: p */
    public long f92432p;

    /* JADX INFO: renamed from: r */
    public int f92434r;

    /* JADX INFO: renamed from: s */
    public InterfaceC18006i f92435s;

    /* JADX INFO: renamed from: t */
    public Picture f92436t;

    /* JADX INFO: renamed from: v */
    public boolean f92438v;

    /* JADX INFO: renamed from: d */
    public final Paint f92420d = new Paint(3);

    /* JADX INFO: renamed from: e */
    public final List<AbstractC1238b> f92421e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final Rect f92422f = new Rect();

    /* JADX INFO: renamed from: g */
    public final Rect f92423g = new Rect();

    /* JADX INFO: renamed from: j */
    public float f92426j = 1.0f;

    /* JADX INFO: renamed from: k */
    public float f92427k = 1.0f;

    /* JADX INFO: renamed from: q */
    public int f92433q = -1;

    /* JADX INFO: renamed from: u */
    public EnumC18012o f92437u = EnumC18012o.UNCHANGED;

    public C18011n(Movie movie, Bitmap.Config config, EnumC2141f enumC2141f) {
        this.f92417a = movie;
        this.f92418b = config;
        this.f92419c = enumC2141f;
        if (C13873b.m73616d(config)) {
            C16412h0.m82600a("Bitmap config must not be hardware.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m87787a(Canvas canvas) {
        Canvas canvas2 = this.f92424h;
        Bitmap bitmap = this.f92425i;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f10 = this.f92426j;
            canvas2.scale(f10, f10);
            this.f92417a.draw(canvas2, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92420d);
            Picture picture = this.f92436t;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.f92428l, this.f92429m);
                float f11 = this.f92427k;
                canvas.scale(f11, f11);
                canvas.drawBitmap(bitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92420d);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th2) {
            canvas2.restoreToCount(iSave);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Rect m87788b(Canvas canvas) {
        Rect rect = this.f92423g;
        rect.set(0, 0, canvas.getWidth(), canvas.getHeight());
        return rect;
    }

    /* JADX INFO: renamed from: c */
    public void m87789c(AbstractC1238b abstractC1238b) {
        this.f92421e.add(abstractC1238b);
    }

    /* JADX INFO: renamed from: d */
    public final void m87790d(InterfaceC18006i interfaceC18006i) {
        this.f92435s = interfaceC18006i;
        if (interfaceC18006i == null || this.f92417a.width() <= 0 || this.f92417a.height() <= 0) {
            this.f92436t = null;
            this.f92437u = EnumC18012o.UNCHANGED;
            this.f92438v = false;
        } else {
            Picture picture = new Picture();
            this.f92437u = interfaceC18006i.m87776a(picture.beginRecording(this.f92417a.width(), this.f92417a.height()));
            picture.endRecording();
            this.f92436t = picture;
            this.f92438v = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean zM87793g = m87793g();
        if (this.f92438v) {
            m87792f(m87788b(canvas));
            int iSave = canvas.save();
            try {
                float f10 = 1 / this.f92426j;
                canvas.scale(f10, f10);
                m87787a(canvas);
                canvas.restoreToCount(iSave);
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave);
                throw th2;
            }
        } else {
            m87792f(getBounds());
            m87787a(canvas);
        }
        if (this.f92430n && zM87793g) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m87791e(int i10) {
        if (i10 >= -1) {
            this.f92433q = i10;
        } else {
            C18211b1.m88531a("Invalid repeatCount: ", i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m87792f(Rect rect) {
        if (C15526s.m79938b(this.f92422f, rect)) {
            return;
        }
        this.f92422f.set(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iWidth2 = this.f92417a.width();
        int iHeight2 = this.f92417a.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        double dM83509d = C16668i.m83509d(iWidth2, iHeight2, iWidth, iHeight, this.f92419c);
        if (!this.f92438v) {
            dM83509d = C18912h.m91894f(dM83509d, 1.0d);
        }
        float f10 = (float) dM83509d;
        this.f92426j = f10;
        int i10 = (int) (iWidth2 * f10);
        int i11 = (int) (f10 * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, this.f92418b);
        Bitmap bitmap = this.f92425i;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f92425i = bitmapCreateBitmap;
        this.f92424h = new Canvas(bitmapCreateBitmap);
        if (this.f92438v) {
            this.f92427k = 1.0f;
            this.f92428l = LlmConfig.TEMPERATURE_MIN;
            this.f92429m = LlmConfig.TEMPERATURE_MIN;
        } else {
            float fM83509d = (float) C16668i.m83509d(i10, i11, iWidth, iHeight, this.f92419c);
            this.f92427k = fM83509d;
            float f11 = iWidth - (i10 * fM83509d);
            float f12 = 2;
            this.f92428l = rect.left + (f11 / f12);
            this.f92429m = rect.top + ((iHeight - (fM83509d * i11)) / f12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final boolean m87793g() {
        boolean z10;
        int iDuration = this.f92417a.duration();
        int i10 = 0;
        if (iDuration == 0) {
            z10 = 0;
        } else {
            if (this.f92430n) {
                this.f92432p = SystemClock.uptimeMillis();
            }
            int i11 = (int) (this.f92432p - this.f92431o);
            int i12 = i11 / iDuration;
            this.f92434r = i12;
            int i13 = this.f92433q;
            i10 = (i13 == -1 || i12 <= i13) ? 1 : 0;
            if (i10 != 0) {
                iDuration = i11 - (i12 * iDuration);
            }
            int i14 = i10;
            i10 = iDuration;
            z10 = i14;
        }
        this.f92417a.setTime(i10);
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f92417a.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f92417a.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f92420d.getAlpha() != 255) {
            return -3;
        }
        EnumC18012o enumC18012o = this.f92437u;
        if (enumC18012o != EnumC18012o.OPAQUE) {
            return (enumC18012o == EnumC18012o.UNCHANGED && this.f92417a.isOpaque()) ? -1 : -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f92430n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 < 0 || i10 >= 256) {
            C18211b1.m88531a("Invalid alpha: ", i10);
        } else {
            this.f92420d.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f92420d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f92430n) {
            return;
        }
        this.f92430n = true;
        this.f92434r = 0;
        this.f92431o = SystemClock.uptimeMillis();
        int size = this.f92421e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f92421e.get(i10).onAnimationStart(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f92430n) {
            this.f92430n = false;
            int size = this.f92421e.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f92421e.get(i10).onAnimationEnd(this);
            }
        }
    }

    /* JADX INFO: renamed from: r6.n$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
