package p551p4;

import android.annotation.SuppressLint;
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
import java.util.ArrayDeque;
import java.util.Map;
import p618s2.C18343e;
import p618s2.C18344f;
import p618s2.C18345g;
import p618s2.C18346h;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: p4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C17388f {
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public static void m85020a(Spannable spannable, int i10, int i11, C17389g c17389g, C17385c c17385c, Map<String, C17389g> map, int i12) {
        C17385c c17385cM85024e;
        C17389g c17389gM85025f;
        int i13;
        if (c17389g.m85054n() != -1) {
            spannable.setSpan(new StyleSpan(c17389g.m85054n()), i10, i11, 33);
        }
        if (c17389g.m85061u()) {
            spannable.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (c17389g.m85062v()) {
            spannable.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (c17389g.m85059s()) {
            C18345g.m89032b(spannable, new ForegroundColorSpan(c17389g.m85044d()), i10, i11, 33);
        }
        if (c17389g.m85058r()) {
            C18345g.m89032b(spannable, new BackgroundColorSpan(c17389g.m85042b()), i10, i11, 33);
        }
        if (c17389g.m85045e() != null) {
            C18345g.m89032b(spannable, new TypefaceSpan(c17389g.m85045e()), i10, i11, 33);
        }
        if (c17389g.m85057q() != null) {
            C17384b c17384b = (C17384b) C18598a.m90016e(c17389g.m85057q());
            int i14 = c17384b.f88792a;
            if (i14 == -1) {
                i14 = (i12 == 2 || i12 == 1) ? 3 : 1;
                i13 = 1;
            } else {
                i13 = c17384b.f88793b;
            }
            int i15 = c17384b.f88794c;
            if (i15 == -2) {
                i15 = 1;
            }
            C18345g.m89032b(spannable, new C18346h(i14, i13, i15), i10, i11, 33);
        }
        int iM85052l = c17389g.m85052l();
        if (iM85052l == 2) {
            C17385c c17385cM85023d = m85023d(c17385c, map);
            if (c17385cM85023d != null && (c17385cM85024e = m85024e(c17385cM85023d, map)) != null) {
                if (c17385cM85024e.m84996g() != 1 || c17385cM85024e.m84995f(0).f88796b == null) {
                    C18642w.m90342g("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) C18643w0.m90423h(c17385cM85024e.m84995f(0).f88796b);
                    C17389g c17389gM85025f2 = m85025f(c17385cM85024e.f88800f, c17385cM85024e.m85000l(), map);
                    int iM85051k = c17389gM85025f2 != null ? c17389gM85025f2.m85051k() : -1;
                    if (iM85051k == -1 && (c17389gM85025f = m85025f(c17385cM85023d.f88800f, c17385cM85023d.m85000l(), map)) != null) {
                        iM85051k = c17389gM85025f.m85051k();
                    }
                    spannable.setSpan(new C18344f(str, iM85051k), i10, i11, 33);
                }
            }
        } else if (iM85052l == 3 || iM85052l == 4) {
            spannable.setSpan(new C17383a(), i10, i11, 33);
        }
        if (c17389g.m85056p()) {
            C18345g.m89032b(spannable, new C18343e(), i10, i11, 33);
        }
        int iM85047g = c17389g.m85047g();
        if (iM85047g == 1) {
            C18345g.m89032b(spannable, new AbsoluteSizeSpan((int) c17389g.m85046f(), true), i10, i11, 33);
        } else if (iM85047g == 2) {
            C18345g.m89032b(spannable, new RelativeSizeSpan(c17389g.m85046f()), i10, i11, 33);
        } else {
            if (iM85047g != 3) {
                return;
            }
            C18345g.m89031a(spannable, c17389g.m85046f() / 100.0f, i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m85021b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: c */
    public static void m85022c(SpannableStringBuilder spannableStringBuilder) {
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
    public static C17385c m85023d(C17385c c17385c, Map<String, C17389g> map) {
        while (c17385c != null) {
            C17389g c17389gM85025f = m85025f(c17385c.f88800f, c17385c.m85000l(), map);
            if (c17389gM85025f != null && c17389gM85025f.m85052l() == 1) {
                return c17385c;
            }
            c17385c = c17385c.f88804j;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static C17385c m85024e(C17385c c17385c, Map<String, C17389g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c17385c);
        while (!arrayDeque.isEmpty()) {
            C17385c c17385c2 = (C17385c) arrayDeque.pop();
            C17389g c17389gM85025f = m85025f(c17385c2.f88800f, c17385c2.m85000l(), map);
            if (c17389gM85025f != null && c17389gM85025f.m85052l() == 3) {
                return c17385c2;
            }
            for (int iM84996g = c17385c2.m84996g() - 1; iM84996g >= 0; iM84996g--) {
                arrayDeque.push(c17385c2.m84995f(iM84996g));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C17389g m85025f(C17389g c17389g, String[] strArr, Map<String, C17389g> map) {
        int i10 = 0;
        if (c17389g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C17389g c17389g2 = new C17389g();
                int length = strArr.length;
                while (i10 < length) {
                    c17389g2.m85041a(map.get(strArr[i10]));
                    i10++;
                }
                return c17389g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return c17389g.m85041a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    c17389g.m85041a(map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return c17389g;
    }
}
