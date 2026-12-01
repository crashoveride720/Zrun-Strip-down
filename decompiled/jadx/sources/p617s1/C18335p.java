package p617s1;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import p490n6.C16412h0;
import p630t1.C18589c;

/* JADX INFO: renamed from: s1.p */
/* JADX INFO: loaded from: classes.dex */
public class C18335p implements Spannable {

    /* JADX INFO: renamed from: d */
    public static final Object f93568d = new Object();

    /* JADX INFO: renamed from: a */
    public final Spannable f93569a;

    /* JADX INFO: renamed from: b */
    public final a f93570b;

    /* JADX INFO: renamed from: c */
    public final PrecomputedText f93571c;

    /* JADX INFO: renamed from: a */
    public a m88984a() {
        return this.f93570b;
    }

    /* JADX INFO: renamed from: b */
    public PrecomputedText m88985b() {
        if (C18321b.m88970a(this.f93569a)) {
            return C18322c.m88971a(this.f93569a);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f93569a.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f93569a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f93569a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f93569a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f93571c.getSpans(i10, i11, cls) : (T[]) this.f93569a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f93569a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f93569a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            C16412h0.m82600a("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f93571c.removeSpan(obj);
        } else {
            this.f93569a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            C16412h0.m82600a("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f93571c.setSpan(obj, i10, i11, i12);
        } else {
            this.f93569a.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f93569a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f93569a.toString();
    }

    /* JADX INFO: renamed from: s1.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final TextPaint f93572a;

        /* JADX INFO: renamed from: b */
        public final TextDirectionHeuristic f93573b;

        /* JADX INFO: renamed from: c */
        public final int f93574c;

        /* JADX INFO: renamed from: d */
        public final int f93575d;

        /* JADX INFO: renamed from: e */
        public final PrecomputedText.Params f93576e;

        /* JADX INFO: renamed from: s1.p$a$a, reason: collision with other inner class name */
        public static class C21773a {

            /* JADX INFO: renamed from: a */
            public final TextPaint f93577a;

            /* JADX INFO: renamed from: c */
            public int f93579c = 1;

            /* JADX INFO: renamed from: d */
            public int f93580d = 1;

            /* JADX INFO: renamed from: b */
            public TextDirectionHeuristic f93578b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C21773a(TextPaint textPaint) {
                this.f93577a = textPaint;
            }

            /* JADX INFO: renamed from: a */
            public a m88991a() {
                return new a(this.f93577a, this.f93578b, this.f93579c, this.f93580d);
            }

            /* JADX INFO: renamed from: b */
            public C21773a m88992b(int i10) {
                this.f93579c = i10;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C21773a m88993c(int i10) {
                this.f93580d = i10;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public C21773a m88994d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f93578b = textDirectionHeuristic;
                return this;
            }
        }

        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f93576e = C18334o.m88983a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f93576e = null;
            }
            this.f93572a = textPaint;
            this.f93573b = textDirectionHeuristic;
            this.f93574c = i10;
            this.f93575d = i11;
        }

        /* JADX INFO: renamed from: a */
        public boolean m88986a(a aVar) {
            if (this.f93574c != aVar.m88987b() || this.f93575d != aVar.m88988c() || this.f93572a.getTextSize() != aVar.m88990e().getTextSize() || this.f93572a.getTextScaleX() != aVar.m88990e().getTextScaleX() || this.f93572a.getTextSkewX() != aVar.m88990e().getTextSkewX() || this.f93572a.getLetterSpacing() != aVar.m88990e().getLetterSpacing() || !TextUtils.equals(this.f93572a.getFontFeatureSettings(), aVar.m88990e().getFontFeatureSettings()) || this.f93572a.getFlags() != aVar.m88990e().getFlags() || !this.f93572a.getTextLocales().equals(aVar.m88990e().getTextLocales())) {
                return false;
            }
            if (this.f93572a.getTypeface() == null) {
                return aVar.m88990e().getTypeface() == null;
            }
            return this.f93572a.getTypeface().equals(aVar.m88990e().getTypeface());
        }

        /* JADX INFO: renamed from: b */
        public int m88987b() {
            return this.f93574c;
        }

        /* JADX INFO: renamed from: c */
        public int m88988c() {
            return this.f93575d;
        }

        /* JADX INFO: renamed from: d */
        public TextDirectionHeuristic m88989d() {
            return this.f93573b;
        }

        /* JADX INFO: renamed from: e */
        public TextPaint m88990e() {
            return this.f93572a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m88986a(aVar) && this.f93573b == aVar.m88989d();
        }

        public int hashCode() {
            return C18589c.m89994b(Float.valueOf(this.f93572a.getTextSize()), Float.valueOf(this.f93572a.getTextScaleX()), Float.valueOf(this.f93572a.getTextSkewX()), Float.valueOf(this.f93572a.getLetterSpacing()), Integer.valueOf(this.f93572a.getFlags()), this.f93572a.getTextLocales(), this.f93572a.getTypeface(), Boolean.valueOf(this.f93572a.isElegantTextHeight()), this.f93573b, Integer.valueOf(this.f93574c), Integer.valueOf(this.f93575d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f93572a.getTextSize());
            sb2.append(", textScaleX=" + this.f93572a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f93572a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f93572a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f93572a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f93572a.getTextLocales());
            sb2.append(", typeface=" + this.f93572a.getTypeface());
            sb2.append(", variationSettings=" + this.f93572a.getFontVariationSettings());
            sb2.append(", textDir=" + this.f93573b);
            sb2.append(", breakStrategy=" + this.f93574c);
            sb2.append(", hyphenationFrequency=" + this.f93575d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f93572a = params.getTextPaint();
            this.f93573b = params.getTextDirection();
            this.f93574c = params.getBreakStrategy();
            this.f93575d = params.getHyphenationFrequency();
            this.f93576e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
