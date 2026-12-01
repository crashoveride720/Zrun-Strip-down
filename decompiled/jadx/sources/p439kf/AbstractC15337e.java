package p439kf;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: renamed from: kf.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15337e {

    /* JADX INFO: renamed from: a */
    public final int f82906a;

    /* JADX INFO: renamed from: kf.e$a */
    public class a extends AbstractC15337e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CarouselLayoutManager f82907b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.f82907b = carouselLayoutManager;
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: a */
        public void mo79290a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f10 = rectF2.top;
            float f11 = rectF3.top;
            if (f10 < f11 && rectF2.bottom > f11) {
                float f12 = f11 - f10;
                rectF.top += f12;
                rectF3.top += f12;
            }
            float f13 = rectF2.bottom;
            float f14 = rectF3.bottom;
            if (f13 <= f14 || rectF2.top >= f14) {
                return;
            }
            float f15 = f13 - f14;
            rectF.bottom = Math.max(rectF.bottom - f15, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f15, rectF2.top);
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: e */
        public float mo79291e(RecyclerView.C1135q c1135q) {
            return ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: f */
        public RectF mo79292f(float f10, float f11, float f12, float f13) {
            return new RectF(LlmConfig.TEMPERATURE_MIN, f12, f11, f10 - f12);
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: g */
        public int mo79293g() {
            return this.f82907b.getHeight();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: h */
        public int mo79294h() {
            return mo79293g();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: i */
        public int mo79295i() {
            return this.f82907b.getPaddingLeft();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: j */
        public int mo79296j() {
            return this.f82907b.getWidth() - this.f82907b.getPaddingRight();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: k */
        public int mo79297k() {
            return mo79298l();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: l */
        public int mo79298l() {
            return 0;
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: m */
        public void mo79299m(View view, int i10, int i11) {
            int iMo79295i = mo79295i();
            this.f82907b.layoutDecoratedWithMargins(view, iMo79295i, i10, iMo79295i + m79302p(view), i11);
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: n */
        public void mo79300n(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.bottom <= rectF3.top) {
                float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                rectF.bottom = fFloor;
                rectF.top = Math.min(rectF.top, fFloor);
            }
            if (rectF2.top >= rectF3.bottom) {
                float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                rectF.top = fCeil;
                rectF.bottom = Math.max(fCeil, rectF.bottom);
            }
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: o */
        public void mo79301o(View view, Rect rect, float f10, float f11) {
            view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
        }

        /* JADX INFO: renamed from: p */
        public int m79302p(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return this.f82907b.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin;
        }
    }

    /* JADX INFO: renamed from: kf.e$b */
    public class b extends AbstractC15337e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CarouselLayoutManager f82908b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.f82908b = carouselLayoutManager;
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: a */
        public void mo79290a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f10 = rectF2.left;
            float f11 = rectF3.left;
            if (f10 < f11 && rectF2.right > f11) {
                float f12 = f11 - f10;
                rectF.left += f12;
                rectF2.left += f12;
            }
            float f13 = rectF2.right;
            float f14 = rectF3.right;
            if (f13 <= f14 || rectF2.left >= f14) {
                return;
            }
            float f15 = f13 - f14;
            rectF.right = Math.max(rectF.right - f15, rectF.left);
            rectF2.right = Math.max(rectF2.right - f15, rectF2.left);
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: e */
        public float mo79291e(RecyclerView.C1135q c1135q) {
            return ((ViewGroup.MarginLayoutParams) c1135q).rightMargin + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin;
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: f */
        public RectF mo79292f(float f10, float f11, float f12, float f13) {
            return new RectF(f13, LlmConfig.TEMPERATURE_MIN, f11 - f13, f10);
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: g */
        public int mo79293g() {
            return this.f82908b.getHeight() - this.f82908b.getPaddingBottom();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: h */
        public int mo79294h() {
            return this.f82908b.m60003P() ? mo79295i() : mo79296j();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: i */
        public int mo79295i() {
            return 0;
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: j */
        public int mo79296j() {
            return this.f82908b.getWidth();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: k */
        public int mo79297k() {
            return this.f82908b.m60003P() ? mo79296j() : mo79295i();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: l */
        public int mo79298l() {
            return this.f82908b.getPaddingTop();
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: m */
        public void mo79299m(View view, int i10, int i11) {
            int iMo79298l = mo79298l();
            this.f82908b.layoutDecoratedWithMargins(view, i10, iMo79298l, i11, iMo79298l + m79303p(view));
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: n */
        public void mo79300n(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.right <= rectF3.left) {
                float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                rectF.right = fFloor;
                rectF.left = Math.min(rectF.left, fFloor);
            }
            if (rectF2.left >= rectF3.right) {
                float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                rectF.left = fCeil;
                rectF.right = Math.max(fCeil, rectF.right);
            }
        }

        @Override // p439kf.AbstractC15337e
        /* JADX INFO: renamed from: o */
        public void mo79301o(View view, Rect rect, float f10, float f11) {
            view.offsetLeftAndRight((int) (f11 - (rect.left + f10)));
        }

        /* JADX INFO: renamed from: p */
        public int m79303p(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return this.f82908b.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        }
    }

    public AbstractC15337e(int i10) {
        this.f82906a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC15337e m79287b(CarouselLayoutManager carouselLayoutManager) {
        return new b(0, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC15337e m79288c(CarouselLayoutManager carouselLayoutManager, int i10) {
        if (i10 == 0) {
            return m79287b(carouselLayoutManager);
        }
        if (i10 == 1) {
            return m79289d(carouselLayoutManager);
        }
        C16412h0.m82600a("invalid orientation");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC15337e m79289d(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo79290a(RectF rectF, RectF rectF2, RectF rectF3);

    /* JADX INFO: renamed from: e */
    public abstract float mo79291e(RecyclerView.C1135q c1135q);

    /* JADX INFO: renamed from: f */
    public abstract RectF mo79292f(float f10, float f11, float f12, float f13);

    /* JADX INFO: renamed from: g */
    public abstract int mo79293g();

    /* JADX INFO: renamed from: h */
    public abstract int mo79294h();

    /* JADX INFO: renamed from: i */
    public abstract int mo79295i();

    /* JADX INFO: renamed from: j */
    public abstract int mo79296j();

    /* JADX INFO: renamed from: k */
    public abstract int mo79297k();

    /* JADX INFO: renamed from: l */
    public abstract int mo79298l();

    /* JADX INFO: renamed from: m */
    public abstract void mo79299m(View view, int i10, int i11);

    /* JADX INFO: renamed from: n */
    public abstract void mo79300n(RectF rectF, RectF rectF2, RectF rectF3);

    /* JADX INFO: renamed from: o */
    public abstract void mo79301o(View view, Rect rect, float f10, float f11);

    public /* synthetic */ AbstractC15337e(int i10, a aVar) {
        this(i10);
    }
}
