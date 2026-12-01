package com.baidu.navisdk.pronavi.smallscreen.uiframe;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.car.C5430a;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.uiframe.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5942a extends C5430a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5942a(Activity activity, C4668a c4668a, C5252h c5252h, InterfaceC7030a interfaceC7030a, InterfaceC5406b<?> interfaceC5406b, ViewGroup viewGroup, RGBaseLogicFrame rGBaseLogicFrame) {
        super(activity, c4668a, c5252h, interfaceC7030a, interfaceC5406b, viewGroup, rGBaseLogicFrame);
        activity.getClass();
        c4668a.getClass();
        interfaceC5406b.getClass();
    }

    /* JADX INFO: renamed from: h */
    private final int m28890h(String str) {
        return (C15526s.m79938b(str, RGFSMTable.FsmEvent.MAP_MOVE) || C15526s.m79938b(str, RGFSMTable.FsmEvent.TOUCH_MAP)) ? 4096 : 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.C5978b
    /* JADX INFO: renamed from: g */
    public boolean mo28891g(String str) {
        m37961a(m28890h(str));
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.base.C5428c
    /* JADX INFO: renamed from: o */
    public int mo26199o() {
        Resources resources;
        Configuration configuration;
        Activity activityMo20781e = mo20781e();
        if (activityMo20781e == null || (resources = activityMo20781e.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 2;
        }
        return configuration.orientation;
    }
}
