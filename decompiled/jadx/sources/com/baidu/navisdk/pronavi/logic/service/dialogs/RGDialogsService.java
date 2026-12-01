package com.baidu.navisdk.pronavi.logic.service.dialogs;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.pronavi.data.model.C5463f;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGDialogsService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27841q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.dialogs.RGDialogsService$a */
    public static final class C5814a extends AbstractC15528u implements InterfaceC16556a<C5463f> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGDialogsService<C> f27842a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5814a(RGDialogsService<C> rGDialogsService) {
            super(0);
            this.f27842a = rGDialogsService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5463f invoke() {
            return (C5463f) ((C5758a) ((Func) this.f27842a).f22320i).m25951b(C5463f.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.dialogs.RGDialogsService$b */
    public static final class C5815b extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGDialogsService<C> f27843a;

        public C5815b(RGDialogsService<C> rGDialogsService) {
            this.f27843a = rGDialogsService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "RGDialogsService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2 || i10 == 18) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27843a).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
                }
                this.f27843a.m28357z();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGDialogsService(C c10) {
        super(c10);
        c10.getClass();
        this.f27841q = C20228j.m95603a(new C5814a(this));
    }

    /* JADX INFO: renamed from: y */
    private final C5463f m28356y() {
        return (C5463f) this.f27841q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m28357z() {
        m28356y().m26444b().setValue(Boolean.TRUE);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        if (message.what == 4172) {
            int i10 = message.arg1;
            if (i10 == 0) {
                if (message.arg2 == 1) {
                    m28357z();
                }
            } else if (i10 != 6) {
                if (i10 != 11) {
                    return;
                }
                m28357z();
            } else {
                if (C6954y.m36851z().m36880q()) {
                    return;
                }
                m28357z();
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGDialogService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4172};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5815b(this);
    }
}
