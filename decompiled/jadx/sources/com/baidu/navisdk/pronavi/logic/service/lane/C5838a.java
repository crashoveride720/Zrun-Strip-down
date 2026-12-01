package com.baidu.navisdk.pronavi.logic.service.lane;

import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.p159ui.routeguide.model.C6945p;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.p159ui.routeguide.repository.AbstractC7027a;
import com.baidu.navisdk.pronavi.data.model.C5473n;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.lane.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5838a extends AbstractC7027a {

    /* JADX INFO: renamed from: a */
    private final C5473n f27915a;

    /* JADX INFO: renamed from: b */
    private ArrayList<Integer> f27916b;

    /* JADX INFO: renamed from: c */
    private boolean f27917c;

    /* JADX INFO: renamed from: d */
    private int f27918d;

    /* JADX INFO: renamed from: e */
    private Random f27919e;

    static {
        new a(null);
    }

    public C5838a(C5473n c5473n) {
        c5473n.getClass();
        this.f27915a = c5473n;
        this.f27916b = new ArrayList<>();
        this.f27917c = true;
        this.f27919e = new Random();
    }

    /* JADX INFO: renamed from: a */
    private final void m28468a(C6946q c6946q) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneLineRepository", "handleLaneLineShowMessage");
        }
        if (c6946q == null) {
            return;
        }
        c6946q.m36746b(true);
        if (!c6946q.m36758h()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGLaneLineRepository", "handleLaneLineShowMessage isLaneShow " + c6946q.m36758h());
            }
            m37435a(this.f27915a.m26549f(), Boolean.FALSE);
            return;
        }
        if (c6946q.m36754f() > 14) {
            c6946q.m36751d(14);
        }
        c6946q.m36750d().clear();
        c6946q.m36743b().clear();
        int iM36754f = c6946q.m36754f();
        for (int i10 = 0; i10 < iM36754f; i10++) {
            C6945p c6945p = C6945p.f33752a;
            c6946q.m36750d().add(Integer.valueOf(c6945p.m36735a(c6946q.m36753e()[i10], c6946q.m36748c(), c6946q.m36738a(), false)));
            c6946q.m36743b().add(Integer.valueOf(c6945p.m36735a(c6946q.m36753e()[i10], c6946q.m36748c(), c6946q.m36738a(), true)));
        }
        this.f27916b.clear();
        this.f27916b.addAll(c6946q.m36750d());
        m37435a(this.f27915a.m26549f(), Boolean.TRUE);
        m37435a(this.f27915a.m26550g(), c6946q);
        m37435a(this.f27915a.m26546c(), c6946q.m36750d());
        m37435a(this.f27915a.m26547d(), c6946q.m36743b());
    }

    /* JADX INFO: renamed from: d */
    private final void m28469d() {
        C6946q laneInfo = BNRouteGuider.getInstance().getLaneInfo();
        if (laneInfo != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGLaneLineRepository", "getLaneLineData - size = " + laneInfo.m36753e().length);
            }
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("getLaneLineData ：");
                String string = Arrays.toString(laneInfo.m36753e());
                string.getClass();
                sb2.append(string);
                enumC7268i.m38122e("RGLaneLineRepository", sb2.toString());
            }
            for (RGLineItem rGLineItem : laneInfo.m36753e()) {
                if (rGLineItem != null) {
                    rGLineItem.mAceUpdate = laneInfo.m36748c();
                }
                if (rGLineItem != null) {
                    rGLineItem.mDriveHabit = laneInfo.m36738a();
                }
            }
        }
        m28468a(laneInfo);
    }

    /* JADX INFO: renamed from: b */
    public final int m28471b() {
        boolean z10 = this.f27917c;
        int i10 = this.f27918d;
        if (z10) {
            int i11 = i10 + 1;
            this.f27918d = i11;
            if (i11 >= 14) {
                this.f27918d = 14;
                this.f27917c = false;
            }
        } else {
            int i12 = i10 - 1;
            this.f27918d = i12;
            if (i12 <= 0) {
                this.f27918d = 0;
                this.f27917c = true;
            }
        }
        int i13 = this.f27918d;
        if (i13 > 0) {
            C6946q c6946q = new C6946q();
            c6946q.m36746b(false);
            c6946q.m36741a(true);
            c6946q.m36749c(101);
            c6946q.m36751d(i13);
            c6946q.m36752e(11);
            c6946q.m36755f(101);
            c6946q.m36739a(0.0d);
            c6946q.m36744b(0.0d);
            RGLineItem[] rGLineItemArr = new RGLineItem[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                if (i14 % 4 == 0) {
                    RGLineItem rGLineItem = new RGLineItem(this.f27919e.nextBoolean(), false, true, true, true, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false);
                    rGLineItem.isORNLane = true;
                    rGLineItemArr[i14] = rGLineItem;
                } else {
                    int i15 = i14 % 2;
                    Random random = this.f27919e;
                    if (i15 == 0) {
                        rGLineItemArr[i14] = new RGLineItem(random.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), false, false, true, false, false, false, false, false, false, false, false);
                    } else {
                        rGLineItemArr[i14] = new RGLineItem(random.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean(), this.f27919e.nextBoolean());
                    }
                }
            }
            c6946q.m36747b(rGLineItemArr);
            c6946q.m36742a(rGLineItemArr);
            m28468a(c6946q);
        }
        return i13;
    }

    /* JADX INFO: renamed from: c */
    public final void m28472c() {
        m28469d();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.lane.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28470a() {
        this.f27916b.clear();
    }
}
