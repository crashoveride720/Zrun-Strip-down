package p618s2;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C18342d {

    /* JADX INFO: renamed from: a */
    public static final String f93656a = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: b */
    public static final String f93657b = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: c */
    public static final String f93658c = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: d */
    public static final String f93659d = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: e */
    public static final String f93660e = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: a */
    public static ArrayList<Bundle> m89026a(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (C18344f c18344f : (C18344f[]) spanned.getSpans(0, spanned.length(), C18344f.class)) {
            arrayList.add(m89027b(spanned, c18344f, 1, c18344f.m89030b()));
        }
        for (C18346h c18346h : (C18346h[]) spanned.getSpans(0, spanned.length(), C18346h.class)) {
            arrayList.add(m89027b(spanned, c18346h, 2, c18346h.m89035b()));
        }
        for (C18343e c18343e : (C18343e[]) spanned.getSpans(0, spanned.length(), C18343e.class)) {
            arrayList.add(m89027b(spanned, c18343e, 3, null));
        }
        for (C18347i c18347i : (C18347i[]) spanned.getSpans(0, spanned.length(), C18347i.class)) {
            arrayList.add(m89027b(spanned, c18347i, 4, c18347i.m89037b()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m89027b(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f93656a, spanned.getSpanStart(obj));
        bundle2.putInt(f93657b, spanned.getSpanEnd(obj));
        bundle2.putInt(f93658c, spanned.getSpanFlags(obj));
        bundle2.putInt(f93659d, i10);
        if (bundle != null) {
            bundle2.putBundle(f93660e, bundle);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public static void m89028c(Bundle bundle, Spannable spannable) {
        int i10 = bundle.getInt(f93656a);
        int i11 = bundle.getInt(f93657b);
        int i12 = bundle.getInt(f93658c);
        int i13 = bundle.getInt(f93659d, -1);
        Bundle bundle2 = bundle.getBundle(f93660e);
        if (i13 == 1) {
            spannable.setSpan(C18344f.m89029a((Bundle) C18598a.m90016e(bundle2)), i10, i11, i12);
            return;
        }
        if (i13 == 2) {
            spannable.setSpan(C18346h.m89034a((Bundle) C18598a.m90016e(bundle2)), i10, i11, i12);
        } else if (i13 == 3) {
            spannable.setSpan(new C18343e(), i10, i11, i12);
        } else {
            if (i13 != 4) {
                return;
            }
            spannable.setSpan(C18347i.m89036a((Bundle) C18598a.m90016e(bundle2)), i10, i11, i12);
        }
    }
}
