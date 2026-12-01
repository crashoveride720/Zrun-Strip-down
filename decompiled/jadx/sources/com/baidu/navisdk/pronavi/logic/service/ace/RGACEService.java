package com.baidu.navisdk.pronavi.logic.service.ace;

import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.ace.EnumC4949c;
import com.baidu.navisdk.module.ace.EnumC4950d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.ace.C6723a;
import com.baidu.navisdk.p159ui.routeguide.ace.C6725c;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.p159ui.routeguide.ace.C6728f;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.C7262f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RGACEService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5458a f27796q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.ace.RGACEService$a */
    public /* synthetic */ class C5794a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27797a;

        static {
            int[] iArr = new int[EnumC4950d.values().length];
            iArr[EnumC4950d.INVALID.ordinal()] = 1;
            iArr[EnumC4950d.Area_Enter.ordinal()] = 2;
            iArr[EnumC4950d.Area_Quit.ordinal()] = 3;
            iArr[EnumC4950d.LineGreen_Enter.ordinal()] = 4;
            iArr[EnumC4950d.LineGreen_Quit.ordinal()] = 5;
            f27797a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGACEService(C c10) {
        super(c10);
        c10.getClass();
        this.f27796q = (C5458a) c10.m25951b(C5458a.class);
    }

    /* JADX INFO: renamed from: b */
    private final void m28287b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22319h, "onLightStatusChange(), lightStatus = " + i10 + " lightNum =" + i11);
        }
        this.f27796q.m26395b().postValue(new C6723a(EnumC4949c.values()[i10], i11));
    }

    /* JADX INFO: renamed from: c */
    private final void m28288c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "onStatusChange(), status = " + i10);
        }
        EnumC4950d enumC4950d = EnumC4950d.values()[i10];
        ArrayList<CharSequence> arrayList = new ArrayList<>();
        C6726d value = this.f27796q.m26399f().getValue();
        if (value == null) {
            value = new C6726d(false, false, false, 4, null);
        }
        int i11 = C5794a.f27797a[enumC4950d.ordinal()];
        if (i11 == 1) {
            value.m33840c(false);
            value.m33838b(false);
        } else if (i11 == 2) {
            value.m33838b(true);
        } else if (i11 == 3) {
            value.m33838b(false);
        } else if (i11 == 4) {
            value.m33840c(true);
            C5044f.y yVar = C5044f.m23195c().f24138l0.get(Integer.valueOf(C7262f.m38067a()));
            List<String> arrayList2 = yVar != null ? yVar.f24430a : null;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo19430m(), "onStatusChange(), cur_cityid = " + C7262f.m38067a() + " cloudTextList = " + arrayList2);
            }
            if (arrayList2.size() > 0) {
                int size = arrayList2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList.add(arrayList2.get(i12));
                }
            } else {
                arrayList.add("绿波路段");
            }
        } else if (i11 == 5) {
            value.m33840c(false);
        }
        value.m33836a(C7050b.m37609q());
        this.f27796q.m26399f().postValue(value);
        this.f27796q.m26400g().postValue(arrayList);
        this.f27796q.m26397d().postValue(new C6728f(value.m33839b(), this.f27796q.m26396c()));
    }

    /* JADX INFO: renamed from: e */
    private final void m28291e(Message message) {
        if (message.what == 4500 && message.arg2 == 2251 && EnumC4950d.values()[message.arg1] == EnumC4950d.Area_Enter) {
            C7411b.m39083r().m39086a("36.0.2.1432", this.f27796q.m26396c().m33833a(), "" + BNRouteGuider.getInstance().getACEABTag());
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 60001) {
            m28290d(c4323a.m19134b("paramA"));
            return null;
        }
        if (iM19143f != 60002) {
            return null;
        }
        return C4330h.m19157a().m19164b("resultA", Boolean.valueOf(m28292y()));
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "receiveMsg(), message = " + message.what + " arg1 = " + message.arg1 + " arg2 = " + message.arg2);
        }
        m28291e(message);
        if (m28292y()) {
            return;
        }
        switch (message.what) {
            case 4500:
                int i10 = message.arg2;
                if (i10 == 2251 || i10 == 0) {
                    m28288c(message.arg1);
                }
                break;
            case 4501:
                m28287b(message.arg1, message.arg2);
                break;
            case 4502:
                m28289c(message.arg1, message.arg2);
                break;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGACEService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4500, 4501, 4502};
    }

    /* JADX INFO: renamed from: y */
    public final boolean m28292y() {
        int iMo21370c = C5369b.m25766i().mo21370c();
        return iMo21370c == 2 || iMo21370c == 3 || BNRouteGuider.getInstance().getACEABTag() == 1;
    }

    /* JADX INFO: renamed from: d */
    private final void m28290d(boolean z10) {
        if (m28292y()) {
            return;
        }
        C6726d value = this.f27796q.m26399f().getValue();
        if (value != null) {
            value.m33836a(z10);
        }
        this.f27796q.m26399f().postValue(value);
    }

    /* JADX INFO: renamed from: c */
    private final void m28289c(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "onSpeedChange(), minSpeed = " + i10 + " maxSpeed = " + i11);
        }
        this.f27796q.m26398e().postValue(new C6725c(i10, i11));
    }
}
