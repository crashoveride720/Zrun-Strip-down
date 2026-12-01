package p398ik;

import android.view.MotionEvent;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ik.i */
/* JADX INFO: loaded from: classes5.dex */
public class C14642i {

    /* JADX INFO: renamed from: a */
    public float f80120a;

    /* JADX INFO: renamed from: b */
    public float f80121b;

    /* JADX INFO: renamed from: c */
    public float f80122c;

    /* JADX INFO: renamed from: d */
    public float f80123d;

    /* JADX INFO: renamed from: e */
    public int f80124e = -1;

    /* JADX INFO: renamed from: f */
    public int f80125f = -1;

    /* JADX INFO: renamed from: g */
    public float f80126g;

    /* JADX INFO: renamed from: h */
    public boolean f80127h;

    /* JADX INFO: renamed from: i */
    public a f80128i;

    /* JADX INFO: renamed from: ik.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo66700a(C14642i c14642i);
    }

    /* JADX INFO: renamed from: ik.i$b */
    public static class b implements a {
    }

    public C14642i(a aVar) {
        this.f80128i = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final float m76234a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return m76235b((float) Math.toDegrees((float) Math.atan2(f11 - f13, f10 - f12)), (float) Math.toDegrees((float) Math.atan2(f15 - f17, f14 - f16)));
    }

    /* JADX INFO: renamed from: b */
    public final float m76235b(float f10, float f11) {
        float f12 = (f11 % 360.0f) - (f10 % 360.0f);
        this.f80126g = f12;
        if (f12 < -180.0f) {
            this.f80126g = f12 + 360.0f;
        } else if (f12 > 180.0f) {
            this.f80126g = f12 - 360.0f;
        }
        return this.f80126g;
    }

    /* JADX INFO: renamed from: c */
    public float m76236c() {
        return this.f80126g;
    }

    /* JADX INFO: renamed from: d */
    public boolean m76237d(MotionEvent motionEvent) {
        C14642i c14642i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f80122c = motionEvent.getX();
            this.f80123d = motionEvent.getY();
            this.f80124e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            this.f80126g = LlmConfig.TEMPERATURE_MIN;
            this.f80127h = true;
        } else if (actionMasked == 1) {
            this.f80124e = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                this.f80120a = motionEvent.getX();
                this.f80121b = motionEvent.getY();
                this.f80125f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                this.f80126g = LlmConfig.TEMPERATURE_MIN;
                this.f80127h = true;
            } else if (actionMasked == 6) {
                this.f80125f = -1;
            }
        } else if (this.f80124e != -1 && this.f80125f != -1 && motionEvent.getPointerCount() > this.f80125f) {
            float x10 = motionEvent.getX(this.f80124e);
            float y10 = motionEvent.getY(this.f80124e);
            float x11 = motionEvent.getX(this.f80125f);
            float y11 = motionEvent.getY(this.f80125f);
            if (this.f80127h) {
                this.f80126g = LlmConfig.TEMPERATURE_MIN;
                this.f80127h = false;
                c14642i = this;
            } else {
                m76234a(this.f80120a, this.f80121b, this.f80122c, this.f80123d, x11, y11, x10, y10);
                c14642i = this;
            }
            a aVar = c14642i.f80128i;
            if (aVar != null) {
                aVar.mo66700a(this);
            }
            c14642i.f80120a = x11;
            c14642i.f80121b = y11;
            c14642i.f80122c = x10;
            c14642i.f80123d = y10;
        }
        return true;
    }
}
