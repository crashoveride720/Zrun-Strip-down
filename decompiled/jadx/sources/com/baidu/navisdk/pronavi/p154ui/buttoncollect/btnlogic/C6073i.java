package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6955z;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6073i extends AbstractC6065a {
    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (!EnumC4802b.FUNC_SCENIC_SETTING.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGScenicBroadcastBtnLogic", "visibility: FUNC_SCENIC_SETTING not enable");
            }
            return false;
        }
        if (!BNCommSettingManager.getInstance().isScenicBroadcastOpen()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGScenicBroadcastBtnLogic", "visibility: not isScenicBroadcastOpen");
            }
            return false;
        }
        if (TextUtils.isEmpty(C6955z.m36894c())) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGScenicBroadcastBtnLogic", "visibility: no content");
            }
            return false;
        }
        if (C6741d.m33915k().m33930f()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGScenicBroadcastBtnLogic", "visibility: isWakeUp");
            }
            return false;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RGScenicBroadcastBtnLogic", "visibility: isYawing");
            }
            return false;
        }
        if (c5978b != null && c5978b.m26194c(RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap)) {
            return false;
        }
        if (c5978b == null || !c5978b.m29099U()) {
            return c5978b == null || !c5978b.m26180E();
        }
        EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
        if (enumC7268i6.m38120d()) {
            enumC7268i6.m38122e("RGScenicBroadcastBtnLogic", "visibility: is3DMapNavi");
        }
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: f */
    public void mo29539f() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        c5978b.getClass();
        view.getClass();
        return true;
    }
}
