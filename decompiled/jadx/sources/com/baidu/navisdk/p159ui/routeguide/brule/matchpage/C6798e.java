package com.baidu.navisdk.p159ui.routeguide.brule.matchpage;

import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.dynamicui.C5053a;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6798e {

    /* JADX INFO: renamed from: a */
    List<g> f32172a = new ArrayList();

    /* JADX INFO: renamed from: b */
    g f32173b = new a(this);

    /* JADX INFO: renamed from: c */
    g f32174c = new b(this);

    /* JADX INFO: renamed from: d */
    g f32175d = new c(this);

    /* JADX INFO: renamed from: e */
    g f32176e = new d(this);

    /* JADX INFO: renamed from: f */
    g f32177f = new e(this);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$a */
    public class a implements g {
        public a(C6798e c6798e) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6798e.g
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo34293a() {
            return EnumC4482d.SUCCESS;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$b */
    public class b implements g {
        public b(C6798e c6798e) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6798e.g
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo34293a() {
            if (!C6741d.m33915k().m33930f()) {
                return EnumC4482d.SUCCESS;
            }
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRGMatchPageConstructor", "isAllMatched(), 小度唤醒中");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$c */
    public class c implements g {
        public c(C6798e c6798e) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6798e.g
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo34293a() {
            if (C6784b.m34169g0().m34174D()) {
                EnumC7268i enumC7268i = EnumC7268i.BRULE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNRGMatchPageConstructor", "isAllMatched() 在后台运行中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (C5232a.f25532j == 2) {
                EnumC7268i enumC7268i2 = EnumC7268i.BRULE;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("BNRGMatchPageConstructor", "isAllMatched() 模拟导航中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (!BNavigatorLogic.f33983z0) {
                EnumC7268i enumC7268i3 = EnumC7268i.BRULE;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("BNRGMatchPageConstructor", "isAllMatched() error, 不在导航中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (!C6784b.m34169g0().m34171A()) {
                EnumC7268i enumC7268i4 = EnumC7268i.BRULE;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e("BNRGMatchPageConstructor", "isAllMatched() error, 还没算路成功");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getCurrentState())) {
                EnumC7268i enumC7268i5 = EnumC7268i.BRULE;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e("BNRGMatchPageConstructor", "isAllMatched() error, 在沿途搜态");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (RGFSMTable.FsmState.ArriveDest.equals(RouteGuideFSM.getInstance().getCurrentState())) {
                EnumC7268i enumC7268i6 = EnumC7268i.BRULE;
                if (enumC7268i6.m38120d()) {
                    enumC7268i6.m38122e("BNRGMatchPageConstructor", "isAllMatched() error, 在终点到达态");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState())) {
                EnumC7268i enumC7268i7 = EnumC7268i.BRULE;
                if (enumC7268i7.m38120d()) {
                    enumC7268i7.m38122e("BNRGMatchPageConstructor", "isAllMatched() error, 在动态图层状态");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (2 == BNCommSettingManager.getInstance().getVoiceMode()) {
                EnumC7268i enumC7268i8 = EnumC7268i.BRULE;
                if (enumC7268i8.m38120d()) {
                    enumC7268i8.m38122e("BNRGMatchPageConstructor", "isAllMatched(), 当前为静音模式");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (C6929b0.m36405D().m36444m()) {
                EnumC7268i enumC7268i9 = EnumC7268i.BRULE;
                if (enumC7268i9.m38120d()) {
                    enumC7268i9.m38122e("BNRGMatchPageConstructor", "isAllMatched(), 现在是车标自由态");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (C6929b0.m36405D().m36456y()) {
                EnumC7268i enumC7268i10 = EnumC7268i.BRULE;
                if (enumC7268i10.m38120d()) {
                    enumC7268i10.m38122e("BNRGMatchPageConstructor", "isAllMatched(), 偏航中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (!C7050b.m37609q()) {
                return EnumC4482d.SUCCESS;
            }
            EnumC7268i enumC7268i11 = EnumC7268i.BRULE;
            if (enumC7268i11.m38120d()) {
                enumC7268i11.m38122e("BNRGMatchPageConstructor", "isAllMatched(), ar导航中");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$d */
    public class d implements g {
        public d(C6798e c6798e) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6798e.g
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo34293a() {
            if (!C6741d.m33915k().m33929e()) {
                EnumC7268i enumC7268i = EnumC7268i.BRULE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNRGMatchPageConstructor", "isAllMatched(), 小度不可唤醒");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (!C4342i.m19272a()) {
                EnumC7268i enumC7268i2 = EnumC7268i.BRULE;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("BNRGMatchPageConstructor", "isAllMatched(), 小度没有麦克风权限等");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (C5053a.f24456f.m23303a().m23301d()) {
                EnumC7268i enumC7268i3 = EnumC7268i.BRULE;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("BNRGMatchPageConstructor", "isAllMatched(), Dialog展示中");
                }
                return EnumC4482d.ERROR_RESETVALUE;
            }
            if (EnumC4802b.FUNC_XIAODU_SCENEAID.m21675b()) {
                return EnumC4482d.SUCCESS;
            }
            EnumC7268i enumC7268i4 = EnumC7268i.BRULE;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("BNRGMatchPageConstructor", "isAllMatched() error, BNFunc开关是关的");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$e */
    public class e implements g {
        public e(C6798e c6798e) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6798e.g
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo34293a() {
            if (C6784b.m34169g0().m34181K()) {
                return EnumC4482d.SUCCESS;
            }
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRGMatchPageConstructor", "isAllMatched() 不是新能源场景");
            }
            return EnumC4482d.ERROR_RESETVALUE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        EnumC4482d mo34293a();
    }

    /* JADX INFO: renamed from: a */
    public EnumC4482d m34292a() {
        for (g gVar : this.f32172a) {
            if (gVar.mo34293a() != EnumC4482d.SUCCESS) {
                return gVar.mo34293a();
            }
        }
        return EnumC4482d.SUCCESS;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.e$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        private boolean f32178a;

        /* JADX INFO: renamed from: b */
        private boolean f32179b;

        /* JADX INFO: renamed from: c */
        private boolean f32180c;

        /* JADX INFO: renamed from: a */
        public C6798e m34295a() {
            C6798e c6798e = new C6798e();
            c6798e.f32172a.add(c6798e.f32173b);
            c6798e.f32172a.add(c6798e.f32175d);
            if (this.f32179b) {
                c6798e.f32172a.add(c6798e.f32177f);
            }
            if (this.f32178a) {
                c6798e.f32172a.add(c6798e.f32174c);
            }
            if (this.f32180c) {
                c6798e.f32172a.add(c6798e.f32176e);
            }
            return c6798e;
        }

        /* JADX INFO: renamed from: b */
        public f m34296b(boolean z10) {
            this.f32178a = z10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public f m34297c(boolean z10) {
            this.f32179b = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public f m34294a(boolean z10) {
            this.f32180c = z10;
            return this;
        }
    }
}
