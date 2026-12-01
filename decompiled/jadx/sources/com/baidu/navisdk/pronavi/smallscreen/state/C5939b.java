package com.baidu.navisdk.pronavi.smallscreen.state;

import android.os.Message;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.smallscreen.uiframe.C5942a;
import com.baidu.navisdk.pronavi.statemachine.AbstractC5946a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.state.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5939b extends AbstractC5946a<C5942a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5939b(RGUiFrame<C5942a> rGUiFrame) {
        super(rGUiFrame);
        rGUiFrame.getClass();
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a, com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: a */
    public boolean mo21424a(Message message) {
        int i10 = message != null ? message.what : 0;
        if (i10 == 4096) {
            BaseUiFrame baseUiFrame = (BaseUiFrame) this.f34666a;
            baseUiFrame.m37937c(baseUiFrame.m37935c("Browse"));
        } else if (i10 == 4098) {
            BaseUiFrame baseUiFrame2 = (BaseUiFrame) this.f34666a;
            baseUiFrame2.m37937c(baseUiFrame2.m37935c(RGFSMTable.FsmState.SimpleGuide));
        }
        return super.mo21424a(message);
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: d */
    public String mo28881d() {
        return "BasicState";
    }
}
