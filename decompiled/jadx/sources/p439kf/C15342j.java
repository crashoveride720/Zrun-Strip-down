package p439kf;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.C10326a;
import com.google.android.material.carousel.C10327b;
import p503o1.C16638a;

/* JADX INFO: renamed from: kf.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C15342j extends AbstractC15338f {

    /* JADX INFO: renamed from: d */
    public static final int[] f82912d = {1};

    /* JADX INFO: renamed from: e */
    public static final int[] f82913e = {1, 0};

    /* JADX INFO: renamed from: c */
    public int f82914c = 0;

    @Override // p439kf.AbstractC15338f
    /* JADX INFO: renamed from: g */
    public C10327b mo79310g(InterfaceC15334b interfaceC15334b, View view) {
        float fMo60016b = interfaceC15334b.mo60016b();
        if (interfaceC15334b.mo60020d()) {
            fMo60016b = interfaceC15334b.mo60014a();
        }
        float f10 = fMo60016b;
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC15334b.mo60020d()) {
            f11 = ((ViewGroup.MarginLayoutParams) c1135q).leftMargin + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f12 = f11;
        float fM79307d = m79307d() + f12;
        float fMax = Math.max(m79306c() + f12, fM79307d);
        float fMin = Math.min(measuredHeight + f12, f10);
        float fM83413a = C16638a.m83413a((measuredHeight / 3.0f) + f12, fM79307d + f12, fMax + f12);
        float f13 = (fMin + fM83413a) / 2.0f;
        int[] iArrM79304a = f82912d;
        if (f10 < 2.0f * fM79307d) {
            iArrM79304a = new int[]{0};
        }
        int[] iArrM79304a2 = f82913e;
        if (interfaceC15334b.mo60018c() == 1) {
            iArrM79304a = AbstractC15338f.m79304a(iArrM79304a);
            iArrM79304a2 = AbstractC15338f.m79304a(iArrM79304a2);
        }
        int[] iArr = iArrM79304a2;
        int[] iArr2 = iArrM79304a;
        int iMax = (int) Math.max(1.0d, Math.floor(((f10 - (C10326a.m60051i(iArr) * f13)) - (C10326a.m60051i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        C15333a c15333aM79280c = C15333a.m79280c(f10, fM83413a, fM79307d, fMax, iArr2, f13, iArr, fMin, iArr3);
        this.f82914c = c15333aM79280c.m79284e();
        if (m79312i(c15333aM79280c, interfaceC15334b.getItemCount())) {
            c15333aM79280c = C15333a.m79280c(f10, fM83413a, fM79307d, fMax, new int[]{c15333aM79280c.f82898c}, f13, new int[]{c15333aM79280c.f82899d}, fMin, new int[]{c15333aM79280c.f82902g});
        }
        return C10326a.m60046d(view.getContext(), f12, f10, c15333aM79280c, interfaceC15334b.mo60018c());
    }

    @Override // p439kf.AbstractC15338f
    /* JADX INFO: renamed from: h */
    public boolean mo79311h(InterfaceC15334b interfaceC15334b, int i10) {
        if (i10 >= this.f82914c || interfaceC15334b.getItemCount() < this.f82914c) {
            return i10 >= this.f82914c && interfaceC15334b.getItemCount() < this.f82914c;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m79312i(C15333a c15333a, int i10) {
        int iM79284e = c15333a.m79284e() - i10;
        boolean z10 = iM79284e > 0 && (c15333a.f82898c > 0 || c15333a.f82899d > 1);
        while (iM79284e > 0) {
            int i11 = c15333a.f82898c;
            if (i11 > 0) {
                c15333a.f82898c = i11 - 1;
            } else {
                int i12 = c15333a.f82899d;
                if (i12 > 1) {
                    c15333a.f82899d = i12 - 1;
                }
            }
            iM79284e--;
        }
        return z10;
    }
}
