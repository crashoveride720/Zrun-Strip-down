package sa;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.List;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16567l;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p687vo.C19626o;
import p687vo.EnumC19628q;
import p687vo.InterfaceC19621k;
import p765yn.C20796n;
import p765yn.C20803r;
import to.C18910f;

/* JADX INFO: renamed from: sa.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C18444a {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m89471a(CharSequence charSequence, CharSequence charSequence2, Object obj, int i10) {
        charSequence.getClass();
        charSequence2.getClass();
        CharSequence charSequenceM89477g = m89477g(charSequence2, obj, i10);
        if (charSequence instanceof SpannableStringBuilder) {
            SpannableStringBuilder spannableStringBuilderAppend = ((SpannableStringBuilder) charSequence).append(charSequenceM89477g);
            spannableStringBuilderAppend.getClass();
            return spannableStringBuilderAppend;
        }
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder(charSequence).append(charSequenceM89477g);
        spannableStringBuilderAppend2.getClass();
        return spannableStringBuilderAppend2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CharSequence m89472b(CharSequence charSequence, CharSequence charSequence2, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            i10 = 33;
        }
        return m89471a(charSequence, charSequence2, obj, i10);
    }

    /* JADX INFO: renamed from: c */
    public static final CharSequence m89473c(CharSequence charSequence, String str, boolean z10, int i10, InterfaceC16567l<? super InterfaceC19621k, ? extends Object> interfaceC16567l) {
        charSequence.getClass();
        str.getClass();
        interfaceC16567l.getClass();
        return m89476f(charSequence, z10 ? new C19626o(C19626o.f98194b.m93980c(str), EnumC19628q.IGNORE_CASE) : new C19626o(C19626o.f98194b.m93980c(str)), false, i10, interfaceC16567l, 2, null);
    }

    /* JADX WARN: Type inference failed for: r2v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX INFO: renamed from: d */
    public static final CharSequence m89474d(CharSequence charSequence, C19626o c19626o, boolean z10, int i10, InterfaceC16567l<? super InterfaceC19621k, ? extends Object> interfaceC16567l) {
        int i11;
        charSequence.getClass();
        c19626o.getClass();
        interfaceC16567l.getClass();
        InterfaceC19125i<InterfaceC19621k> interfaceC19125iM93973e = c19626o.m93973e(charSequence, i10);
        if (C19138v.m92605v(interfaceC19125iM93973e) == 0) {
            return charSequence;
        }
        int i12 = 0;
        Spannable spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
        int length = 0;
        for (InterfaceC19621k interfaceC19621k : interfaceC19125iM93973e) {
            C18910f c18910fMo93946c = interfaceC19621k.mo93946c();
            ?? Invoke = interfaceC16567l.invoke(interfaceC19621k);
            if (Invoke == 0) {
                i11 = i12;
            } else {
                if (Invoke instanceof List) {
                    for (Object obj : (List) Invoke) {
                        if (obj != null) {
                            m89479i(spannableStringBuilder, obj, c18910fMo93946c.m91879e(), c18910fMo93946c.m91880g() + 1, 0, 8, null);
                        }
                    }
                } else if (Invoke instanceof Object[]) {
                    Object[] objArr = (Object[]) Invoke;
                    int length2 = objArr.length;
                    for (int i13 = i12; i13 < length2; i13++) {
                        Object obj2 = objArr[i13];
                        if (obj2 != null) {
                            m89479i(spannableStringBuilder, obj2, c18910fMo93946c.m91879e(), c18910fMo93946c.m91880g() + 1, 0, 8, null);
                        }
                    }
                } else if (Invoke instanceof CharSequence) {
                    C15510j0 c15510j0 = new C15510j0();
                    c15510j0.f83335a = Invoke;
                    List<String> listM93948a = interfaceC19621k.mo93944a().m93948a();
                    if (!z10 || listM93948a.isEmpty()) {
                        i11 = i12;
                    } else {
                        Object[] spans = Invoke instanceof Spanned ? ((Spanned) Invoke).getSpans(i12, ((CharSequence) Invoke).length(), Object.class) : null;
                        int i14 = i12;
                        for (Object obj3 : listM93948a) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                C20803r.m97734u();
                            }
                            String str = (String) obj3;
                            C19626o c19626o2 = new C19626o("\\$" + i14);
                            if (c19626o2.m93971b((CharSequence) c15510j0.f83335a)) {
                                c15510j0.f83335a = c19626o2.m93976h((CharSequence) c15510j0.f83335a, str);
                            }
                            i14 = i15;
                        }
                        if (spans != null && c15510j0.f83335a != Invoke) {
                            for (Object obj4 : spans) {
                                T t10 = c15510j0.f83335a;
                                if (t10 instanceof Spannable) {
                                    m89480j((CharSequence) t10, obj4, 0, 2, null);
                                } else {
                                    ?? spannableStringBuilder2 = new SpannableStringBuilder((CharSequence) c15510j0.f83335a);
                                    m89480j(spannableStringBuilder2, obj4, 0, 2, null);
                                    c15510j0.f83335a = spannableStringBuilder2;
                                }
                            }
                        }
                        i11 = 0;
                    }
                    int length3 = interfaceC19621k.getValue().length();
                    if (!(spannableStringBuilder instanceof SpannableStringBuilder)) {
                        spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilder);
                    }
                    ((SpannableStringBuilder) spannableStringBuilder).replace(c18910fMo93946c.m91879e() + length, c18910fMo93946c.m91879e() + length + length3, (CharSequence) c15510j0.f83335a);
                    length += ((CharSequence) c15510j0.f83335a).length() - length3;
                } else {
                    i11 = i12;
                    m89479i(spannableStringBuilder, Invoke, c18910fMo93946c.m91879e(), c18910fMo93946c.m91880g() + 1, 0, 8, null);
                }
                i11 = i12;
            }
            i12 = i11;
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ CharSequence m89475e(CharSequence charSequence, String str, boolean z10, int i10, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m89473c(charSequence, str, z10, i10, interfaceC16567l);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ CharSequence m89476f(CharSequence charSequence, C19626o c19626o, boolean z10, int i10, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m89474d(charSequence, c19626o, z10, i10, interfaceC16567l);
    }

    /* JADX INFO: renamed from: g */
    public static final CharSequence m89477g(CharSequence charSequence, Object obj, int i10) {
        charSequence.getClass();
        return m89478h(charSequence, obj, 0, charSequence.length(), i10);
    }

    /* JADX INFO: renamed from: h */
    public static final CharSequence m89478h(CharSequence charSequence, Object obj, int i10, int i11, int i12) {
        charSequence.getClass();
        if (obj == null) {
            return charSequence;
        }
        Spannable spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
        if (obj instanceof Object[]) {
            for (Object obj2 : (Object[]) obj) {
                if (obj2 != null) {
                    Object[] spans = spannableStringBuilder.getSpans(i10, i11, obj2.getClass());
                    spans.getClass();
                    Object objM97670L = C20796n.m97670L(spans, 0);
                    if (objM97670L == null) {
                        spannableStringBuilder.setSpan(obj2, i10, i11, i12);
                    } else if (spannableStringBuilder.getSpanStart(objM97670L) != i10 || spannableStringBuilder.getSpanEnd(objM97670L) != i11) {
                        spannableStringBuilder.removeSpan(objM97670L);
                        spannableStringBuilder.setSpan(obj2, i10, i11, i12);
                    }
                }
            }
        } else if (obj instanceof List) {
            for (Object obj3 : (Iterable) obj) {
                if (obj3 != null) {
                    Object[] spans2 = spannableStringBuilder.getSpans(i10, i11, obj3.getClass());
                    spans2.getClass();
                    Object objM97670L2 = C20796n.m97670L(spans2, 0);
                    if (objM97670L2 == null) {
                        spannableStringBuilder.setSpan(obj3, i10, i11, i12);
                    } else if (spannableStringBuilder.getSpanStart(objM97670L2) != i10 || spannableStringBuilder.getSpanEnd(objM97670L2) != i11) {
                        spannableStringBuilder.removeSpan(objM97670L2);
                        spannableStringBuilder.setSpan(obj3, i10, i11, i12);
                    }
                }
            }
        } else {
            Object[] spans3 = spannableStringBuilder.getSpans(i10, i11, obj.getClass());
            spans3.getClass();
            Object objM97670L3 = C20796n.m97670L(spans3, 0);
            if (objM97670L3 == null) {
                spannableStringBuilder.setSpan(obj, i10, i11, i12);
                return spannableStringBuilder;
            }
            if (spannableStringBuilder.getSpanStart(objM97670L3) != i10 || spannableStringBuilder.getSpanEnd(objM97670L3) != i11) {
                spannableStringBuilder.removeSpan(objM97670L3);
                spannableStringBuilder.setSpan(obj, i10, i11, i12);
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ CharSequence m89479i(CharSequence charSequence, Object obj, int i10, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 8) != 0) {
            i12 = 33;
        }
        return m89478h(charSequence, obj, i10, i11, i12);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ CharSequence m89480j(CharSequence charSequence, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            i10 = 33;
        }
        return m89477g(charSequence, obj, i10);
    }
}
