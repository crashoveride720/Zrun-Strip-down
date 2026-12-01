package com.baidu.navisdk.pronavi.logic.service.carlogooffset;

import android.graphics.Rect;
import android.view.View;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.carlogooffset.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5804a {

    /* JADX INFO: renamed from: a */
    private final Rect f27822a = new Rect(ComplexPt.TEN_THOUSAND, ComplexPt.TEN_THOUSAND, ComplexPt.TEN_THOUSAND, ComplexPt.TEN_THOUSAND);

    /* JADX INFO: renamed from: b */
    private int f27823b;

    /* JADX INFO: renamed from: c */
    private int f27824c;

    /* JADX INFO: renamed from: d */
    private int f27825d;

    /* JADX INFO: renamed from: e */
    private int f27826e;

    /* JADX INFO: renamed from: f */
    private int f27827f;

    /* JADX INFO: renamed from: g */
    private int f27828g;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final int m28317a(int i10, int i11, int i12, ArrayList<WeakReference<View>> arrayList) {
        int i13;
        int i14;
        View view;
        int i15;
        if (i12 != 2 ? (i13 = ((this.f27827f / 2) + i10) - this.f27823b) <= 0 : (i13 = ((this.f27828g / 2) + i10) - this.f27825d) <= 0) {
            i13 = 0;
        }
        int i16 = (i12 == 2 ? this.f27827f / 2 : this.f27828g / 2) - i11;
        if (arrayList != null) {
            Rect rect = new Rect();
            Iterator<T> it = arrayList.iterator();
            i14 = i13;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() != null && (view = (View) weakReference.get()) != null && view.isShown()) {
                    view.getGlobalVisibleRect(rect);
                    if (rect.bottom >= i16 && rect.top < i16 && (i15 = rect.right) > i14) {
                        i14 = i15;
                    }
                }
            }
        } else {
            i14 = i13;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "calcLeftOffsetRegion diff: " + i13 + ", " + i14);
        }
        if (i14 < i13) {
            i14 = i13;
        }
        int i17 = i14 - i13;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "calcLeftOffsetRegion diff: " + i17);
        }
        return (i10 - (i12 == 2 ? this.f27825d : this.f27823b)) + i17;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019 A[PHI: r2
      0x0019: PHI (r2v10 int) = (r2v2 int), (r2v13 int) binds: [B:8:0x0016, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    private final int m28318b(int i10, int i11, int i12, ArrayList<WeakReference<View>> arrayList) {
        int i13;
        int i14;
        int i15;
        View view;
        int i16;
        if (i12 == 2) {
            i13 = this.f27828g;
            i14 = (i13 / 2) + i10 + this.f27826e;
            if (i14 <= i13) {
                i13 = i14;
            }
        } else {
            i13 = this.f27827f;
            i14 = (i13 / 2) + i10 + this.f27824c;
            if (i14 <= i13) {
                i13 = i14;
            }
        }
        int i17 = (i12 == 2 ? this.f27827f / 2 : this.f27828g / 2) - i11;
        if (arrayList != null) {
            Rect rect = new Rect();
            Iterator<T> it = arrayList.iterator();
            i15 = i13;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() != null && (view = (View) weakReference.get()) != null && view.isShown()) {
                    view.getGlobalVisibleRect(rect);
                    if (rect.bottom >= i17 && rect.top < i17 && (i16 = rect.left) < i15) {
                        i15 = i16;
                    }
                }
            }
        } else {
            i15 = i13;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "calcRightOffsetRegion diff: " + i13 + ", " + i15);
        }
        if (i15 > i13) {
            i15 = i13;
        }
        int i18 = i13 - i15;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "calcRightOffsetRegion diff: " + i18);
        }
        return (i10 + (i12 == 2 ? this.f27826e : this.f27824c)) - i18;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m28320c() {
        return this.f27826e > 0;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m28321d() {
        return this.f27823b > 0;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m28322e() {
        return this.f27824c > 0;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.carlogooffset.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28325a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "updateOffset: " + i10 + ", " + i11);
        }
        if (i10 == this.f27827f && i11 == this.f27828g) {
            return;
        }
        this.f27827f = i10;
        this.f27828g = i11;
        C5044f.h hVar = C5044f.m23195c().f24114Z;
        double d10 = i10;
        this.f27823b = (int) (hVar.f24217a * d10);
        this.f27824c = (int) (d10 * hVar.f24218b);
        double d11 = i11;
        this.f27825d = (int) (hVar.f24219c * d11);
        this.f27826e = (int) (d11 * hVar.f24220d);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "updateOffsetRegion1234567 updateOffset: " + this.f27823b + ", " + this.f27824c + ", " + this.f27825d + ", " + this.f27826e);
        }
    }

    /* JADX INFO: renamed from: b */
    private final boolean m28319b() {
        return this.f27825d > 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m28324a(float f10, float f11, int i10, ArrayList<WeakReference<View>> arrayList, ArrayList<WeakReference<View>> arrayList2) {
        boolean zM28321d;
        boolean zM28322e;
        arrayList.getClass();
        arrayList2.getClass();
        if (i10 == 2) {
            zM28321d = m28319b();
        } else {
            zM28321d = m28321d();
        }
        if (i10 == 2) {
            zM28322e = m28320c();
        } else {
            zM28322e = m28322e();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "updateOffsetRegion1234567: " + f10 + ", " + f11 + ", " + i10 + ", " + zM28321d + ", " + zM28322e);
        }
        Rect rect = this.f27822a;
        int iM28318b = ComplexPt.TEN_THOUSAND;
        rect.left = zM28321d ? m28317a((int) f10, (int) f11, i10, arrayList) : 100000;
        Rect rect2 = this.f27822a;
        if (zM28322e) {
            iM28318b = m28318b((int) f10, (int) f11, i10, arrayList2);
        }
        rect2.right = iM28318b;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLogoOffsetRegion", "updateOffsetRegion1234567 end: " + this.f27822a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Rect m28323a() {
        return this.f27822a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28326a(Rect rect) {
        if (rect == null) {
            return false;
        }
        Rect rect2 = this.f27822a;
        return rect2.left == rect.left && rect2.right == rect.right;
    }
}
