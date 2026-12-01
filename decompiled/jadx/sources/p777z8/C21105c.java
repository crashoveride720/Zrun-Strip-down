package p777z8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.AbstractC1238b;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p365h9.C14196k;
import p454l8.InterfaceC15654a;
import p477m8.InterfaceC15931m;
import p490n6.C16412h0;

/* JADX INFO: renamed from: z8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C21105c extends Drawable implements C21109g.b, Animatable {

    /* JADX INFO: renamed from: a */
    public final a f102574a;

    /* JADX INFO: renamed from: b */
    public boolean f102575b;

    /* JADX INFO: renamed from: c */
    public boolean f102576c;

    /* JADX INFO: renamed from: d */
    public boolean f102577d;

    /* JADX INFO: renamed from: e */
    public boolean f102578e;

    /* JADX INFO: renamed from: f */
    public int f102579f;

    /* JADX INFO: renamed from: g */
    public int f102580g;

    /* JADX INFO: renamed from: h */
    public boolean f102581h;

    /* JADX INFO: renamed from: i */
    public Paint f102582i;

    /* JADX INFO: renamed from: j */
    public Rect f102583j;

    /* JADX INFO: renamed from: k */
    public List<AbstractC1238b> f102584k;

    public C21105c(Context context, InterfaceC15654a interfaceC15654a, InterfaceC15931m<Bitmap> interfaceC15931m, int i10, int i11, Bitmap bitmap) {
        this(new a(new C21109g(ComponentCallbacks2C8200b.m43543d(context), interfaceC15654a, i10, i11, interfaceC15931m, bitmap)));
    }

    @Override // p777z8.C21109g.b
    /* JADX INFO: renamed from: a */
    public void mo98584a() {
        if (m98585b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m98590g() == m98589f() - 1) {
            this.f102579f++;
        }
        int i10 = this.f102580g;
        if (i10 == -1 || this.f102579f < i10) {
            return;
        }
        m98593j();
        stop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Drawable.Callback m98585b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* JADX INFO: renamed from: c */
    public ByteBuffer m98586c() {
        return this.f102574a.f102585a.m98606b();
    }

    /* JADX INFO: renamed from: d */
    public final Rect m98587d() {
        if (this.f102583j == null) {
            this.f102583j = new Rect();
        }
        return this.f102583j;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f102577d) {
            return;
        }
        if (this.f102581h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m98587d());
            this.f102581h = false;
        }
        canvas.drawBitmap(this.f102574a.f102585a.m98607c(), (Rect) null, m98587d(), m98591h());
    }

    /* JADX INFO: renamed from: e */
    public Bitmap m98588e() {
        return this.f102574a.f102585a.m98609e();
    }

    /* JADX INFO: renamed from: f */
    public int m98589f() {
        return this.f102574a.f102585a.m98610f();
    }

    /* JADX INFO: renamed from: g */
    public int m98590g() {
        return this.f102574a.f102585a.m98608d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f102574a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f102574a.f102585a.m98611h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f102574a.f102585a.m98614l();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* JADX INFO: renamed from: h */
    public final Paint m98591h() {
        if (this.f102582i == null) {
            this.f102582i = new Paint(2);
        }
        return this.f102582i;
    }

    /* JADX INFO: renamed from: i */
    public int m98592i() {
        return this.f102574a.f102585a.m98613k();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f102575b;
    }

    /* JADX INFO: renamed from: j */
    public final void m98593j() {
        List<AbstractC1238b> list = this.f102584k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f102584k.get(i10).onAnimationEnd(this);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m98594k() {
        this.f102577d = true;
        this.f102574a.f102585a.m98605a();
    }

    /* JADX INFO: renamed from: l */
    public void m98595l(AbstractC1238b abstractC1238b) {
        if (abstractC1238b == null) {
            return;
        }
        if (this.f102584k == null) {
            this.f102584k = new ArrayList();
        }
        this.f102584k.add(abstractC1238b);
    }

    /* JADX INFO: renamed from: m */
    public final void m98596m() {
        this.f102579f = 0;
    }

    /* JADX INFO: renamed from: n */
    public void m98597n(InterfaceC15931m<Bitmap> interfaceC15931m, Bitmap bitmap) {
        this.f102574a.f102585a.m98618p(interfaceC15931m, bitmap);
    }

    /* JADX INFO: renamed from: o */
    public void m98598o(int i10) {
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            C16412h0.m82600a("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i10 != 0) {
            this.f102580g = i10;
        } else {
            int iM98612i = this.f102574a.f102585a.m98612i();
            this.f102580g = iM98612i != 0 ? iM98612i : -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f102581h = true;
    }

    /* JADX INFO: renamed from: p */
    public final void m98599p() {
        C14196k.m74653a(!this.f102577d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f102574a.f102585a.m98610f() == 1) {
            invalidateSelf();
        } else {
            if (this.f102575b) {
                return;
            }
            this.f102575b = true;
            this.f102574a.f102585a.m98621s(this);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m98600q() {
        this.f102575b = false;
        this.f102574a.f102585a.m98622t(this);
    }

    /* JADX INFO: renamed from: r */
    public boolean m98601r(AbstractC1238b abstractC1238b) {
        List<AbstractC1238b> list = this.f102584k;
        if (list == null || abstractC1238b == null) {
            return false;
        }
        return list.remove(abstractC1238b);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        m98591h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m98591h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        C14196k.m74653a(!this.f102577d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f102578e = z10;
        if (!z10) {
            m98600q();
        } else if (this.f102576c) {
            m98599p();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f102576c = true;
        m98596m();
        if (this.f102578e) {
            m98599p();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f102576c = false;
        m98600q();
    }

    /* JADX INFO: renamed from: z8.c$a */
    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final C21109g f102585a;

        public a(C21109g c21109g) {
            this.f102585a = c21109g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C21105c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C21105c(a aVar) {
        this.f102578e = true;
        this.f102580g = -1;
        this.f102574a = (a) C14196k.m74656d(aVar);
    }
}
