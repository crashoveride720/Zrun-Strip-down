package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import p634t5.AbstractC18691b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC18691b abstractC18691b) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3685a = abstractC18691b.m90748p(iconCompat.f3685a, 1);
        iconCompat.f3687c = abstractC18691b.m90742j(iconCompat.f3687c, 2);
        iconCompat.f3688d = abstractC18691b.m90750r(iconCompat.f3688d, 3);
        iconCompat.f3689e = abstractC18691b.m90748p(iconCompat.f3689e, 4);
        iconCompat.f3690f = abstractC18691b.m90748p(iconCompat.f3690f, 5);
        iconCompat.f3691g = (ColorStateList) abstractC18691b.m90750r(iconCompat.f3691g, 6);
        iconCompat.f3693i = abstractC18691b.m90752t(iconCompat.f3693i, 7);
        iconCompat.f3694j = abstractC18691b.m90752t(iconCompat.f3694j, 8);
        iconCompat.m3787k();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC18691b abstractC18691b) {
        abstractC18691b.m90756x(true, true);
        iconCompat.m3788l(abstractC18691b.m90738f());
        int i10 = iconCompat.f3685a;
        if (-1 != i10) {
            abstractC18691b.m90724F(i10, 1);
        }
        byte[] bArr = iconCompat.f3687c;
        if (bArr != null) {
            abstractC18691b.m90720B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f3688d;
        if (parcelable != null) {
            abstractC18691b.m90726H(parcelable, 3);
        }
        int i11 = iconCompat.f3689e;
        if (i11 != 0) {
            abstractC18691b.m90724F(i11, 4);
        }
        int i12 = iconCompat.f3690f;
        if (i12 != 0) {
            abstractC18691b.m90724F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f3691g;
        if (colorStateList != null) {
            abstractC18691b.m90726H(colorStateList, 6);
        }
        String str = iconCompat.f3693i;
        if (str != null) {
            abstractC18691b.m90728J(str, 7);
        }
        String str2 = iconCompat.f3694j;
        if (str2 != null) {
            abstractC18691b.m90728J(str2, 8);
        }
    }
}
