package com.baidu.navisdk.pronavi.smallscreen.state;

import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.statemachine.AbstractC5946a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.state.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5938a<C extends C5978b> extends AbstractC5946a<C> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5938a(RGUiFrame<C> rGUiFrame) {
        super(rGUiFrame);
        rGUiFrame.getClass();
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: c */
    public void mo28879c(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo28879c(c4778c, c4778c2, c4777b);
        BNRouteGuider.getInstance().setBrowseStatus(true);
        C6818n.m34704f().m34705a();
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: d */
    public void mo28880d(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo28880d(c4778c, c4778c2, c4777b);
        BNRouteGuider.getInstance().setBrowseStatus(false);
    }
}
