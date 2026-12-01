package p557pb;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.github.mikephil.charting.charts.PieRadarChartBase;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import sb.AbstractC18453i;
import sb.C18449e;

/* JADX INFO: renamed from: pb.f */
/* JADX INFO: loaded from: classes3.dex */
public class C17449f extends AbstractViewOnTouchListenerC17445b<PieRadarChartBase<?>> {

    /* JADX INFO: renamed from: f */
    public C18449e f89030f;

    /* JADX INFO: renamed from: g */
    public float f89031g;

    /* JADX INFO: renamed from: h */
    public ArrayList<a> f89032h;

    /* JADX INFO: renamed from: i */
    public long f89033i;

    /* JADX INFO: renamed from: j */
    public float f89034j;

    /* JADX INFO: renamed from: pb.f$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public long f89035a;

        /* JADX INFO: renamed from: b */
        public float f89036b;

        public a(long j10, float f10) {
            this.f89035a = j10;
            this.f89036b = f10;
        }
    }

    public C17449f(PieRadarChartBase<?> pieRadarChartBase) {
        super(pieRadarChartBase);
        this.f89030f = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f89031g = LlmConfig.TEMPERATURE_MIN;
        this.f89032h = new ArrayList<>();
        this.f89033i = 0L;
        this.f89034j = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: f */
    public final float m85326f() {
        if (this.f89032h.isEmpty()) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        a aVar = this.f89032h.get(0);
        ArrayList<a> arrayList = this.f89032h;
        a aVar2 = arrayList.get(arrayList.size() - 1);
        a aVar3 = aVar;
        for (int size = this.f89032h.size() - 1; size >= 0; size--) {
            aVar3 = this.f89032h.get(size);
            if (aVar3.f89036b != aVar2.f89036b) {
                break;
            }
        }
        float f10 = (aVar2.f89035a - aVar.f89035a) / 1000.0f;
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.1f;
        }
        float f11 = aVar2.f89036b;
        float f12 = aVar3.f89036b;
        boolean z10 = f11 >= f12;
        if (Math.abs(f11 - f12) > 270.0d) {
            z10 = !z10;
        }
        float f13 = aVar2.f89036b;
        float f14 = aVar.f89036b;
        if (f13 - f14 > 180.0d) {
            aVar.f89036b = (float) (((double) f14) + 360.0d);
        } else if (f14 - f13 > 180.0d) {
            aVar2.f89036b = (float) (((double) f13) + 360.0d);
        }
        float fAbs = Math.abs((aVar2.f89036b - aVar.f89036b) / f10);
        return !z10 ? -fAbs : fAbs;
    }

    /* JADX INFO: renamed from: g */
    public void m85327g() {
        if (this.f89034j == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f89034j *= ((PieRadarChartBase) this.f89018e).getDragDecelerationFrictionCoef();
        float f10 = (jCurrentAnimationTimeMillis - this.f89033i) / 1000.0f;
        T t10 = this.f89018e;
        ((PieRadarChartBase) t10).setRotationAngle(((PieRadarChartBase) t10).getRotationAngle() + (this.f89034j * f10));
        this.f89033i = jCurrentAnimationTimeMillis;
        if (Math.abs(this.f89034j) >= 0.001d) {
            AbstractC18453i.m89539x(this.f89018e);
        } else {
            m85331k();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m85328h() {
        this.f89032h.clear();
    }

    /* JADX INFO: renamed from: i */
    public final void m85329i(float f10, float f11) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f89032h.add(new a(jCurrentAnimationTimeMillis, ((PieRadarChartBase) this.f89018e).m45054w(f10, f11)));
        for (int size = this.f89032h.size(); size - 2 > 0 && jCurrentAnimationTimeMillis - this.f89032h.get(0).f89035a > 1000; size--) {
            this.f89032h.remove(0);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m85330j(float f10, float f11) {
        this.f89031g = ((PieRadarChartBase) this.f89018e).m45054w(f10, f11) - ((PieRadarChartBase) this.f89018e).getRawRotationAngle();
    }

    /* JADX INFO: renamed from: k */
    public void m85331k() {
        this.f89034j = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: l */
    public void m85332l(float f10, float f11) {
        T t10 = this.f89018e;
        ((PieRadarChartBase) t10).setRotationAngle(((PieRadarChartBase) t10).m45054w(f10, f11) - this.f89031g);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.LONG_PRESS;
        ((PieRadarChartBase) this.f89018e).getOnChartGestureListener();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.f89014a = AbstractViewOnTouchListenerC17445b.a.SINGLE_TAP;
        ((PieRadarChartBase) this.f89018e).getOnChartGestureListener();
        if (!((PieRadarChartBase) this.f89018e).m45038o()) {
            return false;
        }
        m85323c(((PieRadarChartBase) this.f89018e).mo45006k(motionEvent.getX(), motionEvent.getY()), motionEvent);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f89017d.onTouchEvent(motionEvent) && ((PieRadarChartBase) this.f89018e).m45057z()) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                m85325e(motionEvent);
                m85331k();
                m85328h();
                if (((PieRadarChartBase) this.f89018e).m45037n()) {
                    m85329i(x10, y10);
                }
                m85330j(x10, y10);
                C18449e c18449e = this.f89030f;
                c18449e.f94078c = x10;
                c18449e.f94079d = y10;
            } else if (action == 1) {
                if (((PieRadarChartBase) this.f89018e).m45037n()) {
                    m85331k();
                    m85329i(x10, y10);
                    float fM85326f = m85326f();
                    this.f89034j = fM85326f;
                    if (fM85326f != LlmConfig.TEMPERATURE_MIN) {
                        this.f89033i = AnimationUtils.currentAnimationTimeMillis();
                        AbstractC18453i.m89539x(this.f89018e);
                    }
                }
                ((PieRadarChartBase) this.f89018e).m45035j();
                this.f89015b = 0;
                m85322b(motionEvent);
            } else if (action == 2) {
                if (((PieRadarChartBase) this.f89018e).m45037n()) {
                    m85329i(x10, y10);
                }
                if (this.f89015b == 0) {
                    C18449e c18449e2 = this.f89030f;
                    if (AbstractViewOnTouchListenerC17445b.m85321a(x10, c18449e2.f94078c, y10, c18449e2.f94079d) > AbstractC18453i.m89520e(8.0f)) {
                        this.f89014a = AbstractViewOnTouchListenerC17445b.a.ROTATE;
                        this.f89015b = 6;
                        ((PieRadarChartBase) this.f89018e).m45032g();
                    } else if (this.f89015b == 6) {
                        m85332l(x10, y10);
                        ((PieRadarChartBase) this.f89018e).invalidate();
                    }
                } else if (this.f89015b == 6) {
                    m85332l(x10, y10);
                    ((PieRadarChartBase) this.f89018e).invalidate();
                }
                m85322b(motionEvent);
            }
        }
        return true;
    }
}
