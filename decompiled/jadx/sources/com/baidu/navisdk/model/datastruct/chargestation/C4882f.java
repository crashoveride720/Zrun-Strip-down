package com.baidu.navisdk.model.datastruct.chargestation;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p765yn.C20807v;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4882f {

    /* JADX INFO: renamed from: n */
    public static final a f23182n = new a(null);

    /* JADX INFO: renamed from: a */
    private boolean f23183a;

    /* JADX INFO: renamed from: b */
    private boolean f23184b;

    /* JADX INFO: renamed from: c */
    private int f23185c;

    /* JADX INFO: renamed from: d */
    private int f23186d;

    /* JADX INFO: renamed from: h */
    private C4877a f23190h;

    /* JADX INFO: renamed from: j */
    private ArrayList<C4878b.f> f23192j;

    /* JADX INFO: renamed from: e */
    private final ArrayList<C4878b> f23187e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private final ArrayList<Object> f23188f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final SparseArray<C4879c> f23189g = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    private ArrayList<C4877a> f23191i = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    private ArrayList<Object> f23193k = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    private final c f23194l = new c();

    /* JADX INFO: renamed from: m */
    private final Comparator<Object> f23195m = new Comparator() { // from class: com.baidu.navisdk.model.datastruct.chargestation.g
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C4882f.m22195a(obj, obj2);
        }
    };

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.f$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo22213a(C4878b c4878b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.f$c */
    public static final class c implements b {
        @Override // com.baidu.navisdk.model.datastruct.chargestation.C4882f.b
        /* JADX INFO: renamed from: a */
        public boolean mo22213a(C4878b c4878b) {
            c4878b.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4879c m22200a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        boolean zEquals = TextUtils.equals("77778888", str);
        SparseArray<C4879c> sparseArray = this.f23189g;
        if (zEquals) {
            return sparseArray.get(-1);
        }
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            C4879c c4879cValueAt = this.f23189g.valueAt(i10);
            if (c4879cValueAt != null && c4879cValueAt.m22187d().containsKey(str)) {
                return c4879cValueAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<C4877a> m22207d() {
        return this.f23191i;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<Object> m22208e() {
        return this.f23188f;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList<C4878b> m22209f() {
        return this.f23187e;
    }

    public String toString() {
        return "SingleRouteCsData(isMd5NotMatch=" + this.f23183a + ", isRecommendCharge=" + this.f23184b + ", alongWayRecGroupRange=" + this.f23185c + ", backupCsCount=" + this.f23186d + ", neCsInfoGroupArray=" + this.f23189g + ", endBubble=" + this.f23190h + ", extraBubbles=" + this.f23191i + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4882f m22212a(ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, Bundle bundle, b bVar) {
            arrayList.getClass();
            arrayList2.getClass();
            bundle.getClass();
            C4882f c4882f = new C4882f();
            if (bVar == null) {
                bVar = c4882f.f23194l;
            }
            c4882f.m22204a(bundle.getInt("need_recommend_charge", 1) != 0);
            C4882f.f23182n.m22211a(c4882f, bundle);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C4878b c4878bM22113a = C4878b.f23093E.m22113a(arrayList.get(i10));
                if (c4878bM22113a != null) {
                    EnumC7268i enumC7268i = EnumC7268i.COMMON;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("SingleRouteCsData", "parseByBundle --> 当前路线，第" + i10 + "个充电站，info = " + c4878bM22113a);
                    }
                    if (!bVar.mo22213a(c4878bM22113a)) {
                        C4879c c4879c = (C4879c) c4882f.f23189g.get(c4878bM22113a.m22095i());
                        if (c4879c == null) {
                            c4879c = new C4879c();
                            c4882f.f23189g.append(c4878bM22113a.m22095i(), c4879c);
                        }
                        c4879c.m22183a(c4878bM22113a.m22104r(), c4878bM22113a);
                    } else if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("SingleRouteCsData", "parseByBundle --> 当前路线，第" + i10 + "个充电站，过滤！");
                    }
                }
            }
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                C4877a c4877aM22068a = C4877a.f23081l.m22068a(arrayList2.get(i11));
                if (c4877aM22068a != null) {
                    EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("SingleRouteCsData", "parseByBundle --> 当前路线，第" + i11 + "个额外气泡，extraBubble = " + c4877aM22068a);
                    }
                    c4882f.m22207d().add(c4877aM22068a);
                }
            }
            C4882f.f23182n.m22210a(c4882f);
            return c4882f;
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        private final void m22211a(C4882f c4882f, Bundle bundle) {
            if (bundle.containsKey("chargeTagsBundleArrKey")) {
                Parcelable[] parcelableArray = bundle.getParcelableArray("chargeTagsBundleArrKey");
                if (parcelableArray != null) {
                    Bundle[] bundleArr = (Bundle[]) parcelableArray;
                    if (bundleArr.length == 0) {
                        return;
                    }
                    c4882f.m22203a(new ArrayList<>(bundleArr.length));
                    for (Bundle bundle2 : bundleArr) {
                        C4878b.f fVar = new C4878b.f();
                        fVar.m22180a(bundle2.getString("charge_tag_text", null));
                        fVar.m22181b(bundle2.getString("charge_tag_value", null));
                        ArrayList<C4878b.f> arrayListM22206c = c4882f.m22206c();
                        if (arrayListM22206c != null) {
                            arrayListM22206c.add(fVar);
                        }
                    }
                    return;
                }
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Array<android.os.Bundle>");
            }
        }

        /* JADX INFO: renamed from: a */
        private final void m22210a(C4882f c4882f) {
            int size = c4882f.f23189g.size();
            C4878b c4878bM22190g = null;
            for (int i10 = 0; i10 < size; i10++) {
                C4879c c4879c = (C4879c) c4882f.f23189g.valueAt(i10);
                if (c4879c != null) {
                    c4879c.m22184a(c4882f.f23195m);
                    if (c4879c.m22188e() == -1) {
                        c4878bM22190g = c4879c.m22190g();
                    } else {
                        c4882f.m22202a(c4882f.m22205b() + c4879c.m22185b());
                        C4878b c4878bM22182a = c4879c.m22182a();
                        if (c4878bM22182a != null) {
                            c4882f.m22209f().add(c4878bM22182a);
                            c4882f.m22208e().add(c4878bM22182a);
                        } else {
                            C4878b c4878bM22190g2 = c4879c.m22190g();
                            if (c4878bM22190g2 != null) {
                                c4882f.m22209f().add(c4878bM22190g2);
                                c4882f.m22208e().add(c4878bM22190g2);
                            }
                        }
                    }
                }
            }
            c4882f.m22208e().addAll(c4882f.m22207d());
            C20807v.m97739z(c4882f.m22209f(), c4882f.f23195m);
            C20807v.m97739z(c4882f.m22208e(), c4882f.f23195m);
            if (c4878bM22190g != null) {
                c4882f.m22209f().add(c4878bM22190g);
                c4882f.m22208e().add(c4878bM22190g);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<C4878b.f> m22206c() {
        return this.f23192j;
    }

    /* JADX INFO: renamed from: b */
    public final int m22205b() {
        return this.f23186d;
    }

    /* JADX INFO: renamed from: a */
    public final void m22204a(boolean z10) {
        this.f23184b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22202a(int i10) {
        this.f23186d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22203a(ArrayList<C4878b.f> arrayList) {
        this.f23192j = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final int m22195a(Object obj, Object obj2) {
        int iM22062d;
        int iM22062d2 = 0;
        if (obj instanceof C4878b) {
            iM22062d = ((C4878b) obj).m22069a();
        } else {
            iM22062d = obj instanceof C4877a ? ((C4877a) obj).m22062d() : 0;
        }
        if (obj2 instanceof C4878b) {
            iM22062d2 = ((C4878b) obj2).m22069a();
        } else if (obj2 instanceof C4877a) {
            iM22062d2 = ((C4877a) obj2).m22062d();
        }
        return iM22062d - iM22062d2;
    }

    /* JADX INFO: renamed from: a */
    public final List<C4878b> m22201a() {
        ArrayList arrayList = new ArrayList();
        int size = this.f23189g.size();
        for (int i10 = 0; i10 < size; i10++) {
            C4879c c4879cValueAt = this.f23189g.valueAt(i10);
            if (c4879cValueAt != null) {
                arrayList.addAll(c4879cValueAt.m22189f());
            }
        }
        return arrayList;
    }
}
