package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5477r extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26752a = C20228j.m95603a(e.f26762a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26753b = C20228j.m95603a(c.f26760a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26754c = C20228j.m95603a(f.f26763a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26755d = C20228j.m95603a(a.f26758a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26756e = C20228j.m95603a(d.f26761a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26757f = C20228j.m95603a(b.f26759a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final a f26758a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Double>> {

        /* JADX INFO: renamed from: a */
        public static final b f26759a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Double> invoke() {
            return new C4750d<>(Double.valueOf(0.0d));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f26760a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f26761a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(Integer.valueOf(BNCommSettingManager.getInstance().getIsShowMapSwitch()));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<List<? extends C4912r>>> {

        /* JADX INFO: renamed from: a */
        public static final e f26762a = new e();

        public e() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final C4750d<List<? extends C4912r>> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.r$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4750d<List<? extends C5248d>>> {

        /* JADX INFO: renamed from: a */
        public static final f f26763a = new f();

        public f() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final C4750d<List<? extends C5248d>> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: h */
    private final C4750d<Integer> m26582h() {
        return (C4750d) this.f26755d.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final C4750d<Double> m26583i() {
        return (C4750d) this.f26757f.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C4750d<Boolean> m26584j() {
        return (C4750d) this.f26753b.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C4750d<Integer> m26585k() {
        return (C4750d) this.f26756e.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C4750d<List<C4912r>> m26586l() {
        return (C4750d) this.f26752a.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final C4750d<List<C5248d>> m26587m() {
        return (C4750d) this.f26754c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m26590a(List<? extends C4912r> list) {
        m26586l().setValue(list);
        boolean z10 = list != 0 ? !list.isEmpty() : false;
        Boolean value = m26584j().getValue();
        if (value == null || !C15526s.m79938b(value, Boolean.valueOf(z10))) {
            m26584j().setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26592b(int i10) {
        m26582h().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<Boolean> m26594c() {
        return m26584j();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Integer> m26595d() {
        return m26585k();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Integer> m26596e() {
        return m26582h();
    }

    /* JADX INFO: renamed from: f */
    public final C4750d<List<C4912r>> m26597f() {
        return m26586l();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<List<C5248d>> m26598g() {
        return m26587m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m26593b(List<? extends C5248d> list) {
        m26587m().setValue(list);
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Double> m26591b() {
        return m26583i();
    }

    /* JADX INFO: renamed from: a */
    public final void m26589a(int i10) {
        m26585k().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m26588a(double d10) {
        m26583i().setValue(Double.valueOf(d10));
    }
}
