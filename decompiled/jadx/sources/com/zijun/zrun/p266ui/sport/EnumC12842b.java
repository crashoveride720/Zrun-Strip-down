package com.zijun.zrun.p266ui.sport;

import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.zijun.zrun.ui.sport.b */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC12842b {
    RUN(0, R.string.sport_type_run, 1.036d, 9.8d, R.mipmap.sport_type_2),
    WALK(1, R.string.sport_type_walk, 0.8214d, 3.5d, R.mipmap.sport_type_1),
    RIDE(2, R.string.sport_type_ride, 0.8214d, 7.5d, R.mipmap.sport_type_3),
    CLIMB(3, R.string.sport_type_climb, 1.036d, 6.0d, R.mipmap.sport_type_4);


    /* JADX INFO: renamed from: a */
    public final int f72449a;

    /* JADX INFO: renamed from: b */
    public final int f72450b;

    /* JADX INFO: renamed from: c */
    public final double f72451c;

    /* JADX INFO: renamed from: d */
    public final double f72452d;

    /* JADX INFO: renamed from: e */
    public final int f72453e;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ InterfaceC13781a f72448l = C13782b.m73170a(m69385a());

    /* JADX INFO: renamed from: f */
    public static final a f72442f = new a(null);

    EnumC12842b(int i10, int i11, double d10, double d11, int i12) {
        this.f72449a = i10;
        this.f72450b = i11;
        this.f72451c = d10;
        this.f72452d = d11;
        this.f72453e = i12;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC13781a<EnumC12842b> m69386c() {
        return f72448l;
    }

    /* JADX INFO: renamed from: b */
    public final double m69387b() {
        return this.f72451c;
    }

    /* JADX INFO: renamed from: d */
    public final int m69388d() {
        return this.f72453e;
    }

    /* JADX INFO: renamed from: e */
    public final double m69389e() {
        return this.f72452d;
    }

    /* JADX INFO: renamed from: f */
    public final int m69390f() {
        return this.f72450b;
    }

    /* JADX INFO: renamed from: g */
    public final int m69391g() {
        return this.f72449a;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC12842b m69392a(int i10) {
            EnumC12842b next;
            Iterator<EnumC12842b> it = EnumC12842b.m69386c().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.m69391g() != i10);
            EnumC12842b enumC12842b = next;
            return enumC12842b == null ? EnumC12842b.RUN : enumC12842b;
        }

        public a() {
        }
    }
}
