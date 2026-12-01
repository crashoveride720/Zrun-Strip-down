package com.zijun.zrun.p266ui.device.card;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import bm.AbstractC1779k0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.qix.library.bean.QRCodeConfigReturn;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.card.CardListActivity;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class CardListActivity extends AbstractActivityC12349a<AbstractC1779k0> {

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardListActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.card.CardListActivity$init$3", m71961f = "CardListActivity.kt", m71962l = {39}, m71963m = "invokeSuspend")
    public static final class C12424a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70041h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardListActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CardListActivity f70043a;

            public a(CardListActivity cardListActivity) {
                this.f70043a = cardListActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(QRCodeConfigReturn qRCodeConfigReturn, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (qRCodeConfigReturn != null) {
                    this.f70043a.getMBind().f8243F.setVisibility(qRCodeConfigReturn.isSupportWallet() ? 0 : 8);
                    this.f70043a.getMBind().f8239B.setVisibility(qRCodeConfigReturn.isSupportBC() ? 0 : 8);
                }
                return C20221e0.f100007a;
            }
        }

        public C12424a(InterfaceC2014e<? super C12424a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CardListActivity.this.new C12424a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12424a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70041h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<QRCodeConfigReturn> interfaceC2041k0M86787G1 = C17762r.f90892k1.m86958a().m86787G1();
                a aVar = new a(CardListActivity.this);
                this.f70041h = 1;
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

    /* JADX INFO: renamed from: K */
    public static void m67413K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/CardActivity").m93735w("type", 0), null, null, 3, null);
    }

    /* JADX INFO: renamed from: M */
    public static void m67414M(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/CardActivity").m93735w("type", 1), null, null, 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_card_list;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.device_card);
        string.getClass();
        Toolbar toolbar = getMBind().f8241D.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8243F.setOnClickListener(new View.OnClickListener() { // from class: km.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardListActivity.m67414M(view);
            }
        });
        getMBind().f8239B.setOnClickListener(new View.OnClickListener() { // from class: km.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardListActivity.m67413K(view);
            }
        });
        C17762r.f90892k1.m86958a().m86790H1();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12424a(null), 3, null);
    }
}
