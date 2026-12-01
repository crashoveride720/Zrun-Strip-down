package com.baidu.navisdk.b4nav.framework;

import com.baidu.navisdk.b4nav.InterfaceC4364a;
import com.baidu.navisdk.b4nav.framework.context.C4369a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.pageframe.logic.BNLogicFrame;

/* JADX INFO: loaded from: classes2.dex */
public class B4NavEngine<C extends C4369a> extends BNLogicFrame<C> {
    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: a */
    public void mo19465a(InterfaceC4676b interfaceC4676b) {
        interfaceC4676b.getClass();
        InterfaceC4364a interfaceC4364a = (InterfaceC4364a) m21129l().mo20778a(InterfaceC4364a.class);
        if (interfaceC4364a != null) {
            interfaceC4364a.m19435a(m21129l().mo20774a(), interfaceC4676b);
        } else {
            C4666b.m21016a(m21129l().mo20774a(), interfaceC4676b);
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: n */
    public boolean mo19466n() {
        return mo19434v();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: o */
    public boolean mo19467o() {
        return mo19434v();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: p */
    public boolean mo19431p() {
        return mo19434v();
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicFrame
    /* JADX INFO: renamed from: t */
    public void mo19468t() {
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicFrame
    /* JADX INFO: renamed from: u */
    public void mo19469u() {
    }

    /* JADX INFO: renamed from: v */
    public boolean mo19434v() {
        return false;
    }
}
