package p480mf;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import p659uf.C19075a;

/* JADX INFO: renamed from: mf.d */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC15984d {

    /* JADX INFO: renamed from: mf.d$b */
    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b */
        public static final TypeEvaluator<e> f84651b = new b();

        /* JADX INFO: renamed from: a */
        public final e f84652a = new e();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f10, e eVar, e eVar2) {
            this.f84652a.m81604a(C19075a.m92467c(eVar.f84655a, eVar2.f84655a, f10), C19075a.m92467c(eVar.f84656b, eVar2.f84656b, f10), C19075a.m92467c(eVar.f84657c, eVar2.f84657c, f10));
            return this.f84652a;
        }
    }

    /* JADX INFO: renamed from: mf.d$c */
    public static class c extends Property<InterfaceC15984d, e> {

        /* JADX INFO: renamed from: a */
        public static final Property<InterfaceC15984d, e> f84653a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(InterfaceC15984d interfaceC15984d) {
            return interfaceC15984d.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(InterfaceC15984d interfaceC15984d, e eVar) {
            interfaceC15984d.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: renamed from: mf.d$d */
    public static class d extends Property<InterfaceC15984d, Integer> {

        /* JADX INFO: renamed from: a */
        public static final Property<InterfaceC15984d, Integer> f84654a = new d("circularRevealScrimColor");

        public d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(InterfaceC15984d interfaceC15984d) {
            return Integer.valueOf(interfaceC15984d.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(InterfaceC15984d interfaceC15984d, Integer num) {
            interfaceC15984d.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    void mo81597a();

    /* JADX INFO: renamed from: b */
    void mo81598b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(e eVar);

    /* JADX INFO: renamed from: mf.d$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public float f84655a;

        /* JADX INFO: renamed from: b */
        public float f84656b;

        /* JADX INFO: renamed from: c */
        public float f84657c;

        public e(float f10, float f11, float f12) {
            this.f84655a = f10;
            this.f84656b = f11;
            this.f84657c = f12;
        }

        /* JADX INFO: renamed from: a */
        public void m81604a(float f10, float f11, float f12) {
            this.f84655a = f10;
            this.f84656b = f11;
            this.f84657c = f12;
        }

        public e() {
        }
    }
}
