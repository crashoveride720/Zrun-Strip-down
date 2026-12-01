package com.baidu.navisdk.yellowtipdata.model.data;

import com.baidu.entity.p068pb.yellow_tips_t;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.jvm.internal.C15509j;
import p765yn.C20803r;
import p765yn.C20807v;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C7500i {

    /* JADX INFO: renamed from: f */
    public static final a f36045f = new a(null);

    /* JADX INFO: renamed from: a */
    private String f36046a;

    /* JADX INFO: renamed from: b */
    private int f36047b;

    /* JADX INFO: renamed from: c */
    private String f36048c;

    /* JADX INFO: renamed from: d */
    private boolean f36049d;

    /* JADX INFO: renamed from: e */
    private final ArrayList<C7497f> f36050e = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m39780a(int i10) {
        this.f36047b = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m39784b(String str) {
        this.f36046a = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m39785c() {
        return this.f36046a;
    }

    /* JADX INFO: renamed from: d */
    public final int m39786d() {
        return this.f36047b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m39787e() {
        return this.f36049d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7500i m39790a(String str, yellow_tips_t yellow_tips_tVar, yellow_tips_t yellow_tips_tVar2) {
            C7500i c7500i = new C7500i();
            c7500i.m39784b(str);
            int i10 = 0;
            if (yellow_tips_tVar != null) {
                c7500i.m39780a(yellow_tips_tVar.getTipsType());
                try {
                    c7500i.m39781a(yellow_tips_tVar.getName().toString("GBK"));
                } catch (Exception e10) {
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38108a("parse yellow tip on route tab data name error!", e10);
                    }
                }
                c7500i.m39782a(yellow_tips_tVar.getRoutePreviewOff());
                EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("YellowTipDataParse", "parseYellowTabData --> routeMd5 = " + c7500i.m39785c() + ", dataType = " + c7500i.m39786d() + ", onRoute = true, name = " + c7500i.m39783b() + ", routePreviewOff = " + yellow_tips_tVar.getRoutePreviewOff());
                }
                int groupTipsCount = yellow_tips_tVar.getGroupTipsCount();
                for (int i11 = 0; i11 < groupTipsCount; i11++) {
                    C7497f c7497fM39694a = C7497f.f35984f.m39694a(c7500i.m39785c(), true, i11, c7500i.m39786d(), yellow_tips_tVar.getGroupTips(i11));
                    if (c7497fM39694a != null && c7497fM39694a.m39693e().size() > 0) {
                        c7500i.m39779a().add(c7497fM39694a);
                    }
                }
            }
            if (yellow_tips_tVar2 != null) {
                c7500i.m39780a(yellow_tips_tVar2.getTipsType());
                try {
                    String strM39783b = c7500i.m39783b();
                    if (strM39783b == null || strM39783b.length() == 0) {
                        c7500i.m39781a(yellow_tips_tVar2.getName().toString("GBK"));
                    }
                } catch (Exception e11) {
                    EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38108a("parse yellow tip out route tab data name error!", e11);
                    }
                }
                c7500i.m39782a(c7500i.m39787e() || yellow_tips_tVar2.getRoutePreviewOff());
                EnumC7268i enumC7268i4 = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e("YellowTipDataParse", "parseYellowTabData --> routeMd5 = " + c7500i.m39785c() + ", dataType = " + c7500i.m39786d() + ", onRoute = false, name = " + c7500i.m39783b() + ", routePreviewOff = " + yellow_tips_tVar2.getRoutePreviewOff());
                }
                int groupTipsCount2 = yellow_tips_tVar2.getGroupTipsCount();
                for (int i12 = 0; i12 < groupTipsCount2; i12++) {
                    C7497f c7497fM39694a2 = C7497f.f35984f.m39694a(c7500i.m39785c(), false, i12, c7500i.m39786d(), yellow_tips_tVar2.getGroupTips(i12));
                    if (c7497fM39694a2 != null && c7497fM39694a2.m39693e().size() > 0) {
                        c7500i.m39779a().add(c7497fM39694a2);
                    }
                }
            }
            C20807v.m97739z(c7500i.m39779a(), new Comparator() { // from class: com.baidu.navisdk.yellowtipdata.model.data.k
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C7500i.a.m39788a((C7497f) obj, (C7497f) obj2);
                }
            });
            for (Object obj : c7500i.m39779a()) {
                int i13 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                ((C7497f) obj).m39681a(i10);
                i10 = i13;
            }
            return c7500i;
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final int m39788a(C7497f c7497f, C7497f c7497f2) {
            return c7497f.m39680a() - c7497f2.m39680a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m39781a(String str) {
        this.f36048c = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m39783b() {
        return this.f36048c;
    }

    /* JADX INFO: renamed from: a */
    public final void m39782a(boolean z10) {
        this.f36049d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C7497f> m39779a() {
        return this.f36050e;
    }
}
