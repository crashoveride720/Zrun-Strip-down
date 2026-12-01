package p038c0;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Comparator;
import p401j0.C14713d;
import p630t1.C18595i;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2067a {

    /* JADX INFO: renamed from: a */
    public static final Rational f9489a = new Rational(4, 3);

    /* JADX INFO: renamed from: b */
    public static final Rational f9490b = new Rational(3, 4);

    /* JADX INFO: renamed from: c */
    public static final Rational f9491c = new Rational(16, 9);

    /* JADX INFO: renamed from: d */
    public static final Rational f9492d = new Rational(9, 16);

    /* JADX INFO: renamed from: c0.a$a */
    public static final class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a */
        public final Rational f9493a;

        /* JADX INFO: renamed from: b */
        public final RectF f9494b;

        /* JADX INFO: renamed from: c */
        public final Rational f9495c;

        public a(Rational rational, Rational rational2) {
            this.f9493a = rational;
            this.f9495c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f9494b = m8838d(rational);
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFM8838d = m8838d(rational);
            RectF rectFM8838d2 = m8838d(rational2);
            boolean zM8839e = m8839e(rectFM8838d, this.f9494b);
            boolean zM8839e2 = m8839e(rectFM8838d2, this.f9494b);
            if (zM8839e && zM8839e2) {
                return (int) Math.signum(m8836b(rectFM8838d) - m8836b(rectFM8838d2));
            }
            if (zM8839e) {
                return -1;
            }
            if (zM8839e2) {
                return 1;
            }
            return -((int) Math.signum(m8837c(rectFM8838d, this.f9494b) - m8837c(rectFM8838d2, this.f9494b)));
        }

        /* JADX INFO: renamed from: b */
        public final float m8836b(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        /* JADX INFO: renamed from: c */
        public final float m8837c(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        /* JADX INFO: renamed from: d */
        public final RectF m8838d(Rational rational) {
            if (rational.floatValue() == this.f9495c.floatValue()) {
                return new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f9495c.getNumerator(), this.f9495c.getDenominator());
            }
            return rational.floatValue() > this.f9495c.floatValue() ? new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f9495c.getNumerator(), (rational.getDenominator() * this.f9495c.getNumerator()) / rational.getNumerator()) : new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (rational.getNumerator() * this.f9495c.getDenominator()) / rational.getDenominator(), this.f9495c.getDenominator());
        }

        /* JADX INFO: renamed from: e */
        public final boolean m8839e(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8831a(Size size, Rational rational) {
        return m8832b(size, rational, C14713d.f80318c);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8832b(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (C14713d.m76416b(size) >= C14713d.m76416b(size2)) {
            return m8833c(size, rational);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8833c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return m8834d(Math.max(0, height + (-16)), width, rational) || m8834d(Math.max(0, width + (-16)), height, rational2);
        }
        if (i10 == 0) {
            return m8834d(height, width, rational);
        }
        if (height % 16 == 0) {
            return m8834d(width, height, rational2);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8834d(int i10, int i11, Rational rational) {
        C18595i.m90001a(i11 % 16 == 0);
        double numerator = ((double) (i10 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + (-16))) && numerator < ((double) (i11 + 16));
    }
}
