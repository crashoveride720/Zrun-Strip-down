package p331fd;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import cd.C2168a;
import cd.C2170c;
import cd.C2171d;
import cd.C2172e;
import java.util.ArrayDeque;
import java.util.Map;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: fd.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C13661f {
    /* JADX INFO: renamed from: a */
    public static void m72908a(Spannable spannable, int i10, int i11, C13662g c13662g, C13659d c13659d, Map<String, C13662g> map, int i12) {
        C13659d c13659dM72912e;
        C13662g c13662gM72913f;
        int i13;
        if (c13662g.m72936l() != -1) {
            spannable.setSpan(new StyleSpan(c13662g.m72936l()), i10, i11, 33);
        }
        if (c13662g.m72943s()) {
            spannable.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (c13662g.m72944t()) {
            spannable.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (c13662g.m72941q()) {
            C2171d.m9226a(spannable, new ForegroundColorSpan(c13662g.m72927c()), i10, i11, 33);
        }
        if (c13662g.m72940p()) {
            C2171d.m9226a(spannable, new BackgroundColorSpan(c13662g.m72926b()), i10, i11, 33);
        }
        if (c13662g.m72928d() != null) {
            C2171d.m9226a(spannable, new TypefaceSpan(c13662g.m72928d()), i10, i11, 33);
        }
        if (c13662g.m72939o() != null) {
            C13657b c13657b = (C13657b) C15678a.m80393e(c13662g.m72939o());
            int i14 = c13657b.f76378a;
            if (i14 == -1) {
                i14 = (i12 == 2 || i12 == 1) ? 3 : 1;
                i13 = 1;
            } else {
                i13 = c13657b.f76379b;
            }
            int i15 = c13657b.f76380c;
            if (i15 == -2) {
                i15 = 1;
            }
            C2171d.m9226a(spannable, new C2172e(i14, i13, i15), i10, i11, 33);
        }
        int iM72934j = c13662g.m72934j();
        if (iM72934j == 2) {
            C13659d c13659dM72911d = m72911d(c13659d, map);
            if (c13659dM72911d != null && (c13659dM72912e = m72912e(c13659dM72911d, map)) != null) {
                if (c13659dM72912e.m72899g() != 1 || c13659dM72912e.m72898f(0).f76399b == null) {
                    C15710s.m80714f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) C15703m0.m80634j(c13659dM72912e.m72898f(0).f76399b);
                    C13662g c13662gM72913f2 = m72913f(c13659dM72912e.f76403f, c13659dM72912e.m72903l(), map);
                    int iM72933i = c13662gM72913f2 != null ? c13662gM72913f2.m72933i() : -1;
                    if (iM72933i == -1 && (c13662gM72913f = m72913f(c13659dM72911d.f76403f, c13659dM72911d.m72903l(), map)) != null) {
                        iM72933i = c13662gM72913f.m72933i();
                    }
                    spannable.setSpan(new C2170c(str, iM72933i), i10, i11, 33);
                }
            }
        } else if (iM72934j == 3 || iM72934j == 4) {
            spannable.setSpan(new C13656a(), i10, i11, 33);
        }
        if (c13662g.m72938n()) {
            C2171d.m9226a(spannable, new C2168a(), i10, i11, 33);
        }
        int iM72930f = c13662g.m72930f();
        if (iM72930f == 1) {
            C2171d.m9226a(spannable, new AbsoluteSizeSpan((int) c13662g.m72929e(), true), i10, i11, 33);
        } else if (iM72930f == 2) {
            C2171d.m9226a(spannable, new RelativeSizeSpan(c13662g.m72929e()), i10, i11, 33);
        } else {
            if (iM72930f != 3) {
                return;
            }
            C2171d.m9226a(spannable, new RelativeSizeSpan(c13662g.m72929e() / 100.0f), i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m72909b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: c */
    public static void m72910c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* JADX INFO: renamed from: d */
    public static C13659d m72911d(C13659d c13659d, Map<String, C13662g> map) {
        while (c13659d != null) {
            C13662g c13662gM72913f = m72913f(c13659d.f76403f, c13659d.m72903l(), map);
            if (c13662gM72913f != null && c13662gM72913f.m72934j() == 1) {
                return c13659d;
            }
            c13659d = c13659d.f76407j;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static C13659d m72912e(C13659d c13659d, Map<String, C13662g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c13659d);
        while (!arrayDeque.isEmpty()) {
            C13659d c13659d2 = (C13659d) arrayDeque.pop();
            C13662g c13662gM72913f = m72913f(c13659d2.f76403f, c13659d2.m72903l(), map);
            if (c13662gM72913f != null && c13662gM72913f.m72934j() == 3) {
                return c13659d2;
            }
            for (int iM72899g = c13659d2.m72899g() - 1; iM72899g >= 0; iM72899g--) {
                arrayDeque.push(c13659d2.m72898f(iM72899g));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C13662g m72913f(C13662g c13662g, String[] strArr, Map<String, C13662g> map) {
        int i10 = 0;
        if (c13662g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C13662g c13662g2 = new C13662g();
                int length = strArr.length;
                while (i10 < length) {
                    c13662g2.m72925a(map.get(strArr[i10]));
                    i10++;
                }
                return c13662g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return c13662g.m72925a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    c13662g.m72925a(map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return c13662g;
    }
}
