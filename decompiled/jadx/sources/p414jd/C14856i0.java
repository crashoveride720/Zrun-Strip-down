package p414jd;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import cd.InterfaceC2169b;
import p416jg.InterfaceC14893p;
import p456ld.C15678a;
import p755yc.C20609b;

/* JADX INFO: renamed from: jd.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14856i0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m77169a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m77170b(Object obj) {
        return !(obj instanceof InterfaceC2169b);
    }

    /* JADX INFO: renamed from: c */
    public static void m77171c(C20609b.b bVar) {
        bVar.m97161b();
        if (bVar.m97164e() instanceof Spanned) {
            if (!(bVar.m97164e() instanceof Spannable)) {
                bVar.m97174o(SpannableString.valueOf(bVar.m97164e()));
            }
            m77173e((Spannable) C15678a.m80393e(bVar.m97164e()), new InterfaceC14893p() { // from class: jd.g0
                @Override // p416jg.InterfaceC14893p
                public final boolean apply(Object obj) {
                    return C14856i0.m77170b(obj);
                }
            });
        }
        m77172d(bVar);
    }

    /* JADX INFO: renamed from: d */
    public static void m77172d(C20609b.b bVar) {
        bVar.m97176q(-3.4028235E38f, Integer.MIN_VALUE);
        if (bVar.m97164e() instanceof Spanned) {
            if (!(bVar.m97164e() instanceof Spannable)) {
                bVar.m97174o(SpannableString.valueOf(bVar.m97164e()));
            }
            m77173e((Spannable) C15678a.m80393e(bVar.m97164e()), new InterfaceC14893p() { // from class: jd.h0
                @Override // p416jg.InterfaceC14893p
                public final boolean apply(Object obj) {
                    return C14856i0.m77169a(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m77173e(Spannable spannable, InterfaceC14893p<Object> interfaceC14893p) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (interfaceC14893p.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static float m77174f(int i10, float f10, int i11, int i12) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 == 0) {
            f11 = i12;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i11;
        }
        return f10 * f11;
    }
}
