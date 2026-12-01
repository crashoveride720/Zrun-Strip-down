package com.baidu.navisdk.pronavi.smallscreen.state;

import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.smallscreen.uiframe.C5942a;
import com.baidu.navisdk.pronavi.statemachine.AbstractC5946a;
import com.baidu.navisdk.pronavi.viewangle.InterfaceC6382a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.state.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5941d extends AbstractC5946a<C5942a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5941d(RGUiFrame<C5942a> rGUiFrame) {
        super(rGUiFrame);
        rGUiFrame.getClass();
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: c */
    public void mo28879c(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo28879c(c4778c, c4778c2, c4777b);
        InterfaceC6382a interfaceC6382aM26207w = ((C5942a) this.f34667b).m26207w();
        if (interfaceC6382aM26207w != null) {
            interfaceC6382aM26207w.mo28856a(((C5942a) this.f34667b).mo26199o(), 1, (C5978b) this.f34667b, null);
        }
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: d */
    public String mo28881d() {
        return RGFSMTable.FsmState.SimpleGuide;
    }
}
