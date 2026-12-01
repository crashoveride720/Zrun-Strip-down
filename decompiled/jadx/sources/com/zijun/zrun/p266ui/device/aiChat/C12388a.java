package com.zijun.zrun.p266ui.device.aiChat;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.p055ar.constants.HttpConstants;
import com.zijun.zrun.p266ui.device.aiChat.C12388a;
import java.util.List;
import nl.C16509h;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17719b;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20917x0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12388a extends C1637f {

    /* JADX INFO: renamed from: s */
    public int f69831s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC20227i f69832t = C20228j.m95603a(new InterfaceC16556a() { // from class: fm.o
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C12388a.m67213R(this.f76660a);
        }
    });

    /* JADX INFO: renamed from: u */
    public final InterfaceC20227i f69833u = C20228j.m95603a(new InterfaceC16556a() { // from class: fm.p
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C12388a.m67214S(this.f76661a);
        }
    });

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<AbstractC12389b> f69834v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<AbstractC12389b> f69835w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Boolean> f69836x;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.a$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatViewModel$sendMessage$1", m71961f = "AiChatViewModel.kt", m71962l = {71}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69837h;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12388a.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69837h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f69837h = 1;
                if (C20917x0.m98062a(300L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C12388a.this.f69834v.setValue(AbstractC12389b.b.f69842a);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.a$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatViewModel$sendMessage$2", m71961f = "AiChatViewModel.kt", m71962l = {PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69839h;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12388a.this.new b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69839h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f69839h = 1;
                if (C20917x0.m98062a(300L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C12388a.this.f69834v.setValue(AbstractC12389b.b.f69842a);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12388a() {
        InterfaceC2058w<AbstractC12389b> interfaceC2058wM8759a = C2045m0.m8759a(AbstractC12389b.b.f69842a);
        this.f69834v = interfaceC2058wM8759a;
        this.f69835w = C2030f.m8696b(interfaceC2058wM8759a);
        this.f69836x = C17719b.f90458u.m86435a().m86399C();
    }

    /* JADX INFO: renamed from: R */
    public static String m67213R(C12388a c12388a) {
        String strM99174n = C21275b0.f103086a.m99174n(HttpConstants.HTTP_USER_ID, "");
        String str = strM99174n != null ? strM99174n : "";
        C15836a.f84054a.m80962q(c12388a.m8338O()).mo80953a("当前userID: ".concat(str), new Object[0]);
        return str;
    }

    /* JADX INFO: renamed from: S */
    public static InterfaceC2026d m67214S(C12388a c12388a) {
        C15836a.f84054a.m80962q(c12388a.m8338O()).mo80953a("初始化msgQueue，查询userId: " + c12388a.m67216U() + ", aiType: " + c12388a.f69831s, new Object[0]);
        return C17726d0.f90531a.m86442b().mo66938l().mo81836c(c12388a.m67216U(), c12388a.f69831s);
    }

    /* JADX INFO: renamed from: U */
    public final String m67216U() {
        return (String) this.f69832t.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2026d<List<C16509h>> m67217V() {
        return (InterfaceC2026d) this.f69833u.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<AbstractC12389b> m67218W() {
        return this.f69835w;
    }

    /* JADX INFO: renamed from: X */
    public final void m67219X(int i10) {
        this.f69831s = i10;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("ViewModel初始化，aiType: " + i10, new Object[0]);
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC2041k0<Boolean> m67220Y() {
        return this.f69836x;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m67221Z(String str) {
        str.getClass();
        String string = C19614g0.m93920m1(str).toString();
        if (C19614g0.m93923o0(string)) {
            this.f69834v.setValue(new AbstractC12389b.a("消息内容不能为空"));
            return false;
        }
        boolean zM86412P = C17719b.f90458u.m86435a().m86412P(string);
        InterfaceC2058w<AbstractC12389b> interfaceC2058w = this.f69834v;
        if (zM86412P) {
            interfaceC2058w.setValue(AbstractC12389b.c.f69843a);
            m8339P(new b(null));
            return true;
        }
        interfaceC2058w.setValue(new AbstractC12389b.a("发送失败，当前正在对话中"));
        m8339P(new a(null));
        return false;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67222a0() {
        C17719b.f90458u.m86435a().m86421Z();
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
    }
}
