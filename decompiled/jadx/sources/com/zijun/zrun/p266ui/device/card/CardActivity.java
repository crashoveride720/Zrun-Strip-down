package com.zijun.zrun.p266ui.device.card;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1751i0;
import bm.AbstractC1814m8;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.qix.library.bean.QRCodeConfigReturn;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.card.CardActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20802q;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class CardActivity extends AbstractActivityC12349a<AbstractC1751i0> {

    /* JADX INFO: renamed from: h */
    public int f70030h;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardActivity$a */
    public static final class C12420a {

        /* JADX INFO: renamed from: a */
        public final int f70031a;

        /* JADX INFO: renamed from: b */
        public final int f70032b;

        /* JADX INFO: renamed from: c */
        public final int f70033c;

        public C12420a(int i10, int i11, int i12) {
            this.f70031a = i10;
            this.f70032b = i11;
            this.f70033c = i12;
        }

        /* JADX INFO: renamed from: a */
        public final int m67407a() {
            return this.f70031a;
        }

        /* JADX INFO: renamed from: b */
        public final int m67408b() {
            return this.f70032b;
        }

        /* JADX INFO: renamed from: c */
        public final int m67409c() {
            return this.f70033c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12420a)) {
                return false;
            }
            C12420a c12420a = (C12420a) obj;
            return this.f70031a == c12420a.f70031a && this.f70032b == c12420a.f70032b && this.f70033c == c12420a.f70033c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f70031a) * 31) + Integer.hashCode(this.f70032b)) * 31) + Integer.hashCode(this.f70033c);
        }

        public String toString() {
            return "CardModel(iconRes=" + this.f70031a + ", title=" + this.f70032b + ", type=" + this.f70033c + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.card.CardActivity$init$1", m71961f = "CardActivity.kt", m71962l = {62}, m71963m = "invokeSuspend")
    public static final class C12421b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70034h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C19275e f70035i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CardActivity f70036j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19275e f70037a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CardActivity f70038b;

            public a(C19275e c19275e, CardActivity cardActivity) {
                this.f70037a = c19275e;
                this.f70038b = cardActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(QRCodeConfigReturn qRCodeConfigReturn, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70037a.m93064a0(this.f70038b.m67405P(qRCodeConfigReturn != null ? qRCodeConfigReturn.getSupportBC() : 0));
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12421b(C19275e c19275e, CardActivity cardActivity, InterfaceC2014e<? super C12421b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70035i = c19275e;
            this.f70036j = cardActivity;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12421b(this.f70035i, this.f70036j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12421b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70034h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<QRCodeConfigReturn> interfaceC2041k0M86787G1 = C17762r.f90892k1.m86958a().m86787G1();
                a aVar = new a(this.f70035i, this.f70036j);
                this.f70034h = 1;
                if (interfaceC2041k0M86787G1.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardActivity$c */
    public static final class C12422c extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70039f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12422c(int i10) {
            super(2);
            this.f70039f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67411b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70039f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67411b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardActivity$d */
    public static final class C12423d extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70040f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12423d(int i10) {
            super(2);
            this.f70040f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67412b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70040f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67412b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m67401K(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C12420a c12420a = (C12420a) aVar.m93082k();
        AbstractC1814m8 abstractC1814m8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1814m8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1814m8)) {
                    objInvoke = null;
                }
                AbstractC1814m8 abstractC1814m9 = (AbstractC1814m8) objInvoke;
                aVar.m93086o(abstractC1814m9);
                abstractC1814m8 = abstractC1814m9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1814m8 = (AbstractC1814m8) (interfaceC18964aM93084m instanceof AbstractC1814m8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1814m8 != null) {
            abstractC1814m8.f8418A.setImageResource(c12420a.m67407a());
            abstractC1814m8.f8420C.setText(c12420a.m67408b());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m67402M(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/CardPushActivity").m93735w("type", ((C12420a) aVar.m93082k()).m67409c()), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67403N(C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_card;
        if (Modifier.isInterface(C12420a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12420a.class), new C12422c(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12420a.class), new C12423d(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: km.b
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return CardActivity.m67401K((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.item_card, new InterfaceC16571p() { // from class: km.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return CardActivity.m67402M((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public final List<C12420a> m67405P(int i10) {
        boolean z10 = (i10 & 1) != 0;
        boolean z11 = (i10 & 2) != 0;
        boolean z12 = (i10 & 16) != 0;
        boolean z13 = (i10 & 32) != 0;
        boolean z14 = (i10 & 64) != 0;
        boolean z15 = (i10 & 128) != 0;
        boolean z16 = (i10 & 256) != 0;
        boolean z17 = (i10 & 512) != 0;
        if (this.f70030h == 1) {
            List listM97716c = C20802q.m97716c();
            if (z10) {
                listM97716c.add(new C12420a(R.mipmap.notify_wechat_icon, R.string.notify_wechat, 2));
            }
            listM97716c.add(new C12420a(R.mipmap.notify_alipay_icon, R.string.notify_alipay, 3));
            return C20802q.m97714a(listM97716c);
        }
        List listM97716c2 = C20802q.m97716c();
        if (z10) {
            listM97716c2.add(new C12420a(R.mipmap.notify_wechat_icon, R.string.notify_wechat, 5));
        }
        if (z11) {
            listM97716c2.add(new C12420a(R.mipmap.notify_qq_icon, R.string.notify_qq, 4));
        }
        if (z12) {
            listM97716c2.add(new C12420a(R.mipmap.notify_whatsapp_icon, R.string.notify_whatsapp, 6));
        }
        if (z13) {
            listM97716c2.add(new C12420a(R.mipmap.notify_messenger_icon, R.string.notify_messenger, 7));
        }
        if (z14) {
            listM97716c2.add(new C12420a(R.mipmap.notify_line_icon, R.string.notify_line, 8));
        }
        if (z15) {
            listM97716c2.add(new C12420a(R.mipmap.notify_kakaotalk_icon, R.string.notify_kakao_talk, 9));
        }
        if (z16) {
            listM97716c2.add(new C12420a(R.mipmap.notify_snapchat_icon, R.string.notify_snapchat, 10));
        }
        if (z17) {
            listM97716c2.add(new C12420a(R.mipmap.notify_linkedin_icon, R.string.notify_linkedin, 11));
        }
        return C20802q.m97714a(listM97716c2);
    }

    /* JADX INFO: renamed from: Q */
    public final void m67406Q(int i10) {
        this.f70030h = i10;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_card;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        int i10 = this.f70030h;
        String string = (i10 == 0 || i10 != 1) ? getString(R.string.carte_title) : getString(R.string.wallet_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8085B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f8084A;
        recyclerView.getClass();
        C19275e c19275eM8231p = C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: km.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return CardActivity.m67403N((C19275e) obj, (RecyclerView) obj2);
            }
        });
        c19275eM8231p.m93064a0(m67405P(-1));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12421b(c19275eM8231p, this, null), 3, null);
    }
}
