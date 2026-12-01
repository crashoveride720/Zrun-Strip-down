package cd;

import android.text.Spannable;

/* JADX INFO: renamed from: cd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C2171d {
    /* JADX INFO: renamed from: a */
    public static void m9226a(Spannable spannable, Object obj, int i10, int i11, int i12) {
        for (Object obj2 : spannable.getSpans(i10, i11, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i10 && spannable.getSpanEnd(obj2) == i11 && spannable.getSpanFlags(obj2) == i12) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i10, i11, i12);
    }
}
