package com.artillery.wechat.helper;

import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.model.InitBody;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2804s0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a f13463a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l f13464b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16556a f13465c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16556a f13466d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16556a f13467e;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.s0$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final a f13468a = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public C2804s0(InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a2, InterfaceC16556a interfaceC16556a3, InterfaceC16556a interfaceC16556a4) {
        interfaceC16556a.getClass();
        interfaceC16567l.getClass();
        interfaceC16556a2.getClass();
        interfaceC16556a3.getClass();
        interfaceC16556a4.getClass();
        this.f13463a = interfaceC16556a;
        this.f13464b = interfaceC16567l;
        this.f13465c = interfaceC16556a2;
        this.f13466d = interfaceC16556a3;
        this.f13467e = interfaceC16556a4;
    }

    /* JADX INFO: renamed from: a */
    public final String m12420a(InitBody initBody, boolean z10) {
        Object objM95611b;
        Object objM95611b2;
        Object objM95611b3;
        initBody.getClass();
        C2802r0 c2802r0M12431a = AbstractC2806t0.m12431a(initBody);
        if (c2802r0M12431a == null) {
            return null;
        }
        String string = C19614g0.m93920m1((String) this.f13463a.invoke()).toString();
        if (string.length() == 0) {
            return null;
        }
        InterfaceC2798p0 interfaceC2798p0 = (InterfaceC2798p0) this.f13466d.invoke();
        boolean zMo12040c = interfaceC2798p0.mo12040c(string);
        if (zMo12040c) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(interfaceC2798p0.mo12036b(string));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            if (C20233o.m95614e(objM95611b) != null) {
                try {
                    interfaceC2798p0.mo12030a();
                    C20233o.m95611b(C20221e0.f100007a);
                } catch (Throwable th3) {
                    C20233o.a aVar3 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th3));
                }
                this.f13465c.invoke();
                return null;
            }
            string = (String) objM95611b;
        }
        try {
            C20233o.a aVar4 = C20233o.f100018b;
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            objM95611b2 = C20233o.m95611b((C2800q0) defaultJson.m83163a(C2800q0.Companion.serializer(), string));
        } catch (Throwable th4) {
            C20233o.a aVar5 = C20233o.f100018b;
            objM95611b2 = C20233o.m95611b(C20234p.m95620a(th4));
        }
        if (C20233o.m95614e(objM95611b2) != null) {
            this.f13465c.invoke();
            return null;
        }
        C2800q0 c2800q0 = (C2800q0) objM95611b2;
        long jLongValue = ((Number) this.f13467e.invoke()).longValue() - c2800q0.m12404a();
        if (!C20771a0.m97525Q(C20803r.m97728o("debug", "release"), c2800q0.m12406c()) || c2800q0.m12404a() <= 0 || 0 > jLongValue || jLongValue >= 604800000) {
            this.f13465c.invoke();
            return null;
        }
        if (!zMo12040c) {
            try {
                this.f13464b.invoke(interfaceC2798p0.mo12029a(string));
                objM95611b3 = C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th5) {
                C20233o.a aVar6 = C20233o.f100018b;
                objM95611b3 = C20233o.m95611b(C20234p.m95620a(th5));
            }
            if (C20233o.m95614e(objM95611b3) != null) {
                this.f13465c.invoke();
                return null;
            }
        }
        String strM12408e = c2800q0.m12408e();
        if (C15526s.m79938b(c2800q0.m12407d(), c2802r0M12431a.m12413b()) && C15526s.m79938b(c2800q0.m12405b(), c2802r0M12431a.m12412a()) && C15526s.m79938b(c2800q0.m12406c(), m12421a(z10)) && !C19614g0.m93923o0(strM12408e)) {
            return strM12408e;
        }
        return null;
    }

    public /* synthetic */ C2804s0(InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a2, InterfaceC16556a interfaceC16556a3, InterfaceC16556a interfaceC16556a4, int i10, C15509j c15509j) {
        this(interfaceC16556a, interfaceC16567l, interfaceC16556a2, interfaceC16556a3, (i10 & 16) != 0 ? a.f13468a : interfaceC16556a4);
    }

    /* JADX INFO: renamed from: a */
    public final void m12423a(InitBody initBody, String str, boolean z10) {
        initBody.getClass();
        str.getClass();
        C2802r0 c2802r0M12431a = AbstractC2806t0.m12431a(initBody);
        if (c2802r0M12431a == null || C19614g0.m93923o0(str)) {
            return;
        }
        C2800q0 c2800q0 = new C2800q0(c2802r0M12431a.m12413b(), c2802r0M12431a.m12412a(), str, ((Number) this.f13467e.invoke()).longValue(), m12421a(z10));
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        this.f13464b.invoke(((InterfaceC2798p0) this.f13466d.invoke()).mo12029a(defaultJson.m83164b(C15114a.m78173t(C2800q0.Companion.serializer()), c2800q0)));
    }

    /* JADX INFO: renamed from: a */
    public final void m12422a() {
        this.f13465c.invoke();
    }

    /* JADX INFO: renamed from: a */
    public final String m12421a(boolean z10) {
        return z10 ? "debug" : "release";
    }
}
