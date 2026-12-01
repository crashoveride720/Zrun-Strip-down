package com.baidu.navisdk.pronavi.p154ui.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.dynamicui.C5053a;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c;
import com.baidu.navisdk.p159ui.routeguide.widget.volume.C7066d;
import com.baidu.navisdk.p159ui.routeguide.widget.volume.DialogC7063a;
import com.baidu.navisdk.p159ui.routeguide.widget.volume.DialogC7064b;
import com.baidu.navisdk.p159ui.routeguide.widget.volume.ViewOnClickListenerC7067e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNBaseDialog;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressDialog;
import com.baidu.navisdk.p159ui.widget.BNImageCheckboxDialog;
import com.baidu.navisdk.p159ui.widget.BNImageTextDialog;
import com.baidu.navisdk.p159ui.widget.BNMessageDialog;
import com.baidu.navisdk.p159ui.widget.dialog.BNDialog;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.data.p138vm.C5519e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGDialogsComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: A */
    private BNDialog f28617A;

    /* JADX INFO: renamed from: B */
    private BNDialog f28618B;

    /* JADX INFO: renamed from: C */
    private BNCommonProgressDialog f28619C;

    /* JADX INFO: renamed from: D */
    private ViewOnClickListenerC7067e f28620D;

    /* JADX INFO: renamed from: E */
    private AbstractDialogC7065c f28621E;

    /* JADX INFO: renamed from: s */
    private BNDialog f28622s;

    /* JADX INFO: renamed from: t */
    private boolean f28623t;

    /* JADX INFO: renamed from: u */
    private BNImageTextDialog f28624u;

    /* JADX INFO: renamed from: v */
    private BNImageTextDialog f28625v;

    /* JADX INFO: renamed from: w */
    private BNDialog f28626w;

    /* JADX INFO: renamed from: x */
    private BNImageCheckboxDialog f28627x;

    /* JADX INFO: renamed from: y */
    private BNMessageDialog f28628y;

    /* JADX INFO: renamed from: z */
    private BNDialog f28629z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.dialog.RGDialogsComponent$a */
    public static final class C6124a implements BNImageCheckboxDialog.OnClickListener {
        public C6124a() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNImageCheckboxDialog.OnClickListener
        public void onAutoHide(int i10) {
            if (i10 == 2) {
                C7411b.m39083r().m39087a("3.13.1.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                BNCommSettingManager.getInstance().setNaviDayAndNightMode(1);
            } else {
                C7411b.m39083r().m39087a("3.13.1.3", "1", null, null);
                BNCommSettingManager.getInstance().setNaviDayAndNightMode(2);
            }
            RGDialogsComponent.this.f28627x = null;
        }

        @Override // com.baidu.navisdk.ui.widget.BNImageCheckboxDialog.OnClickListener
        public void onItemChecked(int i10) {
            RGDialogsComponent.this.m29936K();
            if (i10 == 2) {
                C7411b.m39083r().m39087a("3.13.1.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                BNCommSettingManager.getInstance().setNaviDayAndNightMode(1);
            } else {
                C7411b.m39083r().m39087a("3.13.1.2", "1", null, null);
                BNCommSettingManager.getInstance().setNaviDayAndNightMode(2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGDialogsComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: L */
    private final void m29880L() {
        BNMessageDialog bNMessageDialog;
        BNMessageDialog bNMessageDialog2 = this.f28628y;
        if (bNMessageDialog2 == null || !bNMessageDialog2.isShowing() || !m29912e0() || (bNMessageDialog = this.f28628y) == null) {
            return;
        }
        bNMessageDialog.dismiss();
    }

    /* JADX INFO: renamed from: M */
    private final void m29881M() {
        BNDialog bNDialog;
        try {
            BNDialog bNDialog2 = this.f28622s;
            if (bNDialog2 != null && bNDialog2.isShowing() && (bNDialog = this.f28622s) != null) {
                bNDialog.dismiss();
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(this.f22318g, e10);
            }
        }
        this.f28622s = null;
    }

    /* JADX INFO: renamed from: N */
    private final void m29882N() {
        BNDialog bNDialog;
        BNDialog bNDialog2;
        try {
            if (this.f28629z != null && m29912e0() && (bNDialog = this.f28629z) != null && bNDialog.isShowing() && (bNDialog2 = this.f28629z) != null) {
                bNDialog2.dismiss();
            }
            this.f28629z = null;
        } catch (Exception e10) {
            this.f28629z = null;
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(this.f22318g, e10);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m29883O() {
        BNDialog bNDialog;
        BNDialog bNDialog2;
        try {
            if (this.f28617A != null && m29912e0() && (bNDialog = this.f28617A) != null && bNDialog.isShowing() && (bNDialog2 = this.f28617A) != null) {
                bNDialog2.dismiss();
            }
            this.f28617A = null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m29884P() {
        BNCommonProgressDialog bNCommonProgressDialog;
        try {
            if (this.f28619C == null || !m29912e0() || (bNCommonProgressDialog = this.f28619C) == null) {
                return;
            }
            bNCommonProgressDialog.dismiss();
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f28619C = null;
        }
    }

    /* JADX INFO: renamed from: Q */
    private final void m29885Q() {
        AbstractDialogC7065c abstractDialogC7065c;
        try {
            if (!m29912e0() || (abstractDialogC7065c = this.f28621E) == null) {
                return;
            }
            abstractDialogC7065c.getClass();
            if (abstractDialogC7065c.isShowing()) {
                AbstractDialogC7065c abstractDialogC7065c2 = this.f28621E;
                if (abstractDialogC7065c2 != null) {
                    abstractDialogC7065c2.dismiss();
                }
                this.f28621E = null;
            }
        } catch (Exception unused) {
            this.f28621E = null;
        }
    }

    /* JADX INFO: renamed from: R */
    private final void m29886R() {
        if (!C6784b.m34170h0() || BNCommSettingManager.getInstance().isRGFloatOpenGuideHasShow() || !this.f28623t || C15526s.m79938b("", "litemap") || m29905b0() || C5053a.f24456f.m23303a().m23302e() || !EnumC4802b.FUNC_FLOAT_SETTING.m21675b() || C6813d.m34556K().m34634m()) {
            return;
        }
        C5480u c5480u = (C5480u) ((C5978b) this.f22320i).m25968b(C5480u.class);
        int iM26655c = c5480u != null ? c5480u.m26655c() : 0;
        if (iM26655c > 1) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showRGFloatOpenGuidDialog onForeground carSpeed: " + iM26655c);
                return;
            }
            return;
        }
        C4906l c4906lM38669a = C7361c.m38661l().m38669a(3, 3000);
        if (c4906lM38669a == null || c4906lM38669a.f23368k != 1) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f22318g, "showRGFloatOpenGuidDialog-> 丢星！");
            }
        } else if (BNCommSettingManager.getInstance().getFloatMode() == 1) {
            if (!BNCommSettingManager.getInstance().getPrefFloatSwitch()) {
                m29921l0();
            }
            BNCommSettingManager.getInstance().setRGFloatOpenGuideHasShow();
        }
    }

    /* JADX INFO: renamed from: S */
    private final boolean m29887S() {
        BNDialog bNDialog = this.f28622s;
        if (bNDialog != null && bNDialog.isShowing()) {
            return true;
        }
        BNImageTextDialog bNImageTextDialog = this.f28624u;
        if ((bNImageTextDialog != null && bNImageTextDialog.isShowing()) || m29910d0()) {
            return true;
        }
        BNDialog bNDialog2 = this.f28626w;
        if (bNDialog2 != null && bNDialog2.isShowing()) {
            return true;
        }
        BNDialog bNDialog3 = this.f28629z;
        if (bNDialog3 != null && bNDialog3.isShowing()) {
            return true;
        }
        BNDialog bNDialog4 = this.f28617A;
        if (bNDialog4 != null && bNDialog4.isShowing()) {
            return true;
        }
        BNDialog bNDialog5 = this.f28618B;
        if (bNDialog5 != null && bNDialog5.isShowing()) {
            return true;
        }
        BNCommonProgressDialog bNCommonProgressDialog = this.f28619C;
        if (bNCommonProgressDialog != null && bNCommonProgressDialog.isShowing()) {
            return true;
        }
        BNDialog bNDialog6 = this.f28622s;
        return (bNDialog6 != null && bNDialog6.isShowing()) || m29894Z() || m29905b0();
    }

    /* JADX INFO: renamed from: T */
    private final void m29888T() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideAllDialogs: ");
        }
        m29882N();
        m29893Y();
        m29891W();
        m29890V();
        m29883O();
        m29892X();
        m29884P();
        m29881M();
        m29889U();
        m29885Q();
    }

    /* JADX INFO: renamed from: U */
    private final void m29889U() {
        ViewOnClickListenerC7067e viewOnClickListenerC7067e;
        if (this.f28620D == null || !m29912e0() || (viewOnClickListenerC7067e = this.f28620D) == null) {
            return;
        }
        viewOnClickListenerC7067e.dismiss();
    }

    /* JADX INFO: renamed from: V */
    private final void m29890V() {
        BNDialog bNDialog;
        if (this.f28626w != null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            if (activityMo20781e == null || !activityMo20781e.isFinishing()) {
                try {
                    BNDialog bNDialog2 = this.f28626w;
                    if (bNDialog2 != null && bNDialog2.isShowing() && (bNDialog = this.f28626w) != null) {
                        bNDialog.dismiss();
                    }
                } catch (Exception unused) {
                }
                this.f28626w = null;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    private final void m29891W() {
        BNImageTextDialog bNImageTextDialog;
        BNImageTextDialog bNImageTextDialog2;
        if (this.f28625v == null || ((C5978b) this.f22320i).mo20781e() == null) {
            return;
        }
        try {
            if (!((C5978b) this.f22320i).mo20781e().isFinishing() && (bNImageTextDialog = this.f28625v) != null && bNImageTextDialog.isShowing() && (bNImageTextDialog2 = this.f28625v) != null) {
                bNImageTextDialog2.dismiss();
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(this.f22318g, e10);
            }
        }
        this.f28625v = null;
    }

    /* JADX INFO: renamed from: X */
    private final void m29892X() {
        BNDialog bNDialog;
        if (this.f28618B == null || !m29912e0()) {
            return;
        }
        try {
            BNDialog bNDialog2 = this.f28618B;
            if (bNDialog2 != null && bNDialog2.isShowing() && (bNDialog = this.f28618B) != null) {
                bNDialog.dismiss();
            }
        } catch (Exception unused) {
        }
        this.f28618B = null;
    }

    /* JADX INFO: renamed from: Y */
    private final void m29893Y() {
        BNImageTextDialog bNImageTextDialog;
        BNImageTextDialog bNImageTextDialog2;
        if (this.f28624u == null || ((C5978b) this.f22320i).mo20781e() == null) {
            return;
        }
        try {
            if (!((C5978b) this.f22320i).mo20781e().isFinishing() && (bNImageTextDialog = this.f28624u) != null && bNImageTextDialog.isShowing() && (bNImageTextDialog2 = this.f28624u) != null) {
                bNImageTextDialog2.dismiss();
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(this.f22318g, e10);
            }
        }
        this.f28624u = null;
    }

    /* JADX INFO: renamed from: Z */
    private final boolean m29894Z() {
        ViewOnClickListenerC7067e viewOnClickListenerC7067e = this.f28620D;
        return viewOnClickListenerC7067e != null && viewOnClickListenerC7067e.isShowing();
    }

    /* JADX INFO: renamed from: a */
    private final void m29895a(int i10, int i11, int i12, int i13, boolean z10) {
        AbstractDialogC7065c abstractDialogC7065c;
        AbstractDialogC7065c abstractDialogC7065c2;
        AbstractDialogC7065c abstractDialogC7065c3;
        if (((C5978b) this.f22320i).mo20781e() == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "Show BNVolumeDialog Loading ");
        }
        try {
            if (!C4518b.m19928i().m19944f() || m29894Z() || C6784b.m34169g0().m34245v().m29109b0()) {
                AbstractDialogC7065c abstractDialogC7065c4 = this.f28621E;
                if (!(abstractDialogC7065c4 instanceof DialogC7064b)) {
                    if (abstractDialogC7065c4 != null && abstractDialogC7065c4.isShowing() && m29912e0() && (abstractDialogC7065c = this.f28621E) != null) {
                        abstractDialogC7065c.dismiss();
                    }
                    this.f28621E = C7066d.m37745b(((C5978b) this.f22320i).mo20781e(), (C5978b) this.f22320i);
                }
            } else {
                AbstractDialogC7065c abstractDialogC7065c5 = this.f28621E;
                if (!(abstractDialogC7065c5 instanceof DialogC7063a)) {
                    if (abstractDialogC7065c5 != null && abstractDialogC7065c5.isShowing() && m29912e0() && (abstractDialogC7065c3 = this.f28621E) != null) {
                        abstractDialogC7065c3.dismiss();
                    }
                    this.f28621E = C7066d.m37744a(((C5978b) this.f22320i).mo20781e(), (C5978b) this.f22320i);
                }
            }
            AbstractDialogC7065c abstractDialogC7065c6 = this.f28621E;
            if ((abstractDialogC7065c6 == null || !abstractDialogC7065c6.isShowing()) && m29912e0()) {
                AbstractDialogC7065c abstractDialogC7065c7 = this.f28621E;
                if (abstractDialogC7065c7 != null) {
                    abstractDialogC7065c7.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.n
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            RGDialogsComponent.m29904b(this.f28641a, dialogInterface);
                        }
                    });
                }
                AbstractDialogC7065c abstractDialogC7065c8 = this.f28621E;
                if (abstractDialogC7065c8 != null) {
                    abstractDialogC7065c8.show();
                }
            }
            AbstractDialogC7065c abstractDialogC7065c9 = this.f28621E;
            if (abstractDialogC7065c9 == null || !abstractDialogC7065c9.isShowing() || (abstractDialogC7065c2 = this.f28621E) == null) {
                return;
            }
            abstractDialogC7065c2.mo37736a(i10, i11, i12, i13, z10, C5121a.m23683e().m23694d(), ScreenUtil.getInstance().getStatusBarHeight(((C5978b) this.f22320i).mo20781e()));
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f22318g, "showVolume,error = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private final boolean m29902a0() {
        return (!m29908c0() || C5053a.f24456f.m23303a().m23302e() || BNCommSettingManager.getInstance().containsKey(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT) || BNCommSettingManager.getInstance().isDayNightGuideHasShowed() || C4547a.getInstance().m20135a() || BNCommSettingManager.getInstance().getNaviDayAndNightMode() != 2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29903b(RGDialogsComponent rGDialogsComponent) {
        rGDialogsComponent.getClass();
        rGDialogsComponent.m29882N();
    }

    /* JADX INFO: renamed from: b0 */
    private final boolean m29905b0() {
        BNImageCheckboxDialog bNImageCheckboxDialog = this.f28627x;
        return bNImageCheckboxDialog != null && bNImageCheckboxDialog.isShowing();
    }

    /* JADX INFO: renamed from: c */
    private final BNCommonProgressDialog m29906c(String str) {
        BNCommonProgressDialog bNCommonProgressDialog;
        if (((C5978b) this.f22320i).mo20781e() == null) {
            return null;
        }
        if (C6784b.m34169g0().m34178H()) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showLoading but in pip, return");
            }
            return null;
        }
        try {
            if (this.f28619C == null && ((C5978b) this.f22320i).mo20781e() != null) {
                this.f28619C = new BNCommonProgressDialog(((C5978b) this.f22320i).mo20781e());
            }
            BNCommonProgressDialog bNCommonProgressDialog2 = this.f28619C;
            if (bNCommonProgressDialog2 != null) {
                bNCommonProgressDialog2.setMessage(str);
            }
            BNCommonProgressDialog bNCommonProgressDialog3 = this.f28619C;
            if (bNCommonProgressDialog3 != null) {
                bNCommonProgressDialog3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.a
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        RGDialogsComponent.m29897a(this.f28631a, dialogInterface);
                    }
                });
            }
            BNCommonProgressDialog bNCommonProgressDialog4 = this.f28619C;
            if ((bNCommonProgressDialog4 == null || !bNCommonProgressDialog4.isShowing()) && m29912e0() && (bNCommonProgressDialog = this.f28619C) != null) {
                bNCommonProgressDialog.show();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return this.f28619C;
    }

    /* JADX INFO: renamed from: c0 */
    private final boolean m29908c0() {
        if (2 == C5232a.f25532j) {
            return false;
        }
        C4906l c4906lM38669a = C7361c.m38661l().m38669a(3, 3000);
        if (c4906lM38669a == null || c4906lM38669a.f23368k != 1) {
            if (LogUtil.LOGGABLE) {
                String str = this.f22318g;
                StringBuilder sb2 = new StringBuilder("isDialogCanShow-> return false! locData=");
                sb2.append(c4906lM38669a != null ? Integer.valueOf(c4906lM38669a.f23368k) : "null");
                LogUtil.m37974e(str, sb2.toString());
            }
            return false;
        }
        if (c4906lM38669a.f23360c <= 1.0f) {
            return true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "isDialogCanShow-> return false! locData.speed=" + c4906lM38669a.f23360c);
        }
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    private final boolean m29910d0() {
        BNImageTextDialog bNImageTextDialog = this.f28625v;
        return bNImageTextDialog != null && bNImageTextDialog.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m29911e(RGDialogsComponent rGDialogsComponent) {
        rGDialogsComponent.getClass();
        C7411b.m39083r().m39087a("3.x.7", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        BNCommSettingManager.getInstance().setPrefFloatSwitch(true);
        if (C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
            C6823s.m34780f0().m34821R();
        } else {
            rGDialogsComponent.m29919j0();
        }
    }

    /* JADX INFO: renamed from: e0 */
    private final boolean m29912e0() {
        return (((C5978b) this.f22320i).mo20781e() == null || ((C5978b) this.f22320i).mo20781e().isFinishing()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    private final void m29913f(int i10) {
        if (m29912e0()) {
            if (this.f28620D == null) {
                this.f28620D = new ViewOnClickListenerC7067e(((C5978b) this.f22320i).mo20781e(), (C5978b) this.f22320i);
            }
            ViewOnClickListenerC7067e viewOnClickListenerC7067e = this.f28620D;
            if (viewOnClickListenerC7067e != null) {
                viewOnClickListenerC7067e.m37750a(i10);
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    private final void m29915f0() {
        Activity activityMo20781e;
        if (!m29902a0() || (activityMo20781e = ((C5978b) this.f22320i).mo20781e()) == null || activityMo20781e.isFinishing()) {
            return;
        }
        C6124a c6124a = new C6124a();
        m29893Y();
        BNImageCheckboxDialog bNImageCheckboxDialog = new BNImageCheckboxDialog(activityMo20781e, false);
        this.f28627x = bNImageCheckboxDialog;
        bNImageCheckboxDialog.setBottomBackground(C4662R.drawable.bnav_shape_drawable_round_b_white);
        bNImageCheckboxDialog.setTopImageDrawable(C4662R.drawable.nsdk_drawable_day_night_guide_top);
        bNImageCheckboxDialog.setTitle(C7080b.m37807g(C4662R.string.nsdk_day_night_guide_title));
        bNImageCheckboxDialog.setFirstItemMainText(C7080b.m37807g(C4662R.string.nsdk_day_night_guide_day_mian_title));
        bNImageCheckboxDialog.setSecondItemMainText(C7080b.m37807g(C4662R.string.nsdk_day_night_guide_auto_main_title));
        bNImageCheckboxDialog.setOnClickListener(c6124a);
        bNImageCheckboxDialog.setAutoHideTime(20000);
        bNImageCheckboxDialog.show();
        BNCommSettingManager.getInstance().setDayNightGuideHasShow();
        C7411b.m39083r().m39089b("3.13.1.1");
    }

    /* JADX INFO: renamed from: g0 */
    private final void m29916g0() {
        BNDialog bNDialog;
        if (m29912e0()) {
            try {
                BNDialog secondBtnEnabled = new BNDialog(((C5978b) this.f22320i).mo20781e()).enableBackKey(true).setTitleText(C7080b.m37807g(C4662R.string.nsdk_string_rg_nav_title_tip)).setContentMessage(C7080b.m37807g(C4662R.string.nsdk_string_rg_its_first_tip)).setFirstBtnText(C7080b.m37807g(C4662R.string.nsdk_string_alert_iknown)).setOnFirstBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.m
                    @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29903b(this.f28640a);
                    }
                }).setSecondBtnEnabled(false);
                this.f28629z = secondBtnEnabled;
                if ((secondBtnEnabled == null || !secondBtnEnabled.isShowing()) && (bNDialog = this.f28629z) != null) {
                    bNDialog.show();
                }
            } catch (Exception e10) {
                this.f28629z = null;
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException(this.f22318g, e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private final void m29917h0() {
        BNDialog bNDialog;
        try {
            if (this.f28617A == null && m29912e0()) {
                String string = (Build.VERSION.SDK_INT >= 29 || !C7361c.m38661l().m38674c(((C5978b) this.f22320i).mo20781e())) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_gps_not_open_and_set) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_high_gps_not_open_and_set);
                string.getClass();
                this.f28617A = new BNDialog(((C5978b) this.f22320i).mo20781e()).setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_title_tip)).setContentMessage(string).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_alert_setting)).setFirstBtnTextColorHighLight().setOnFirstBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.f
                    @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29907c(this.f28636a);
                    }
                }).setSecondBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_dialog_cancel)).setOnSecondBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.g
                    @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29909d(this.f28637a);
                    }
                });
            }
            if (m29912e0()) {
                BNDialog bNDialog2 = this.f28617A;
                if ((bNDialog2 == null || !bNDialog2.isShowing()) && (bNDialog = this.f28617A) != null) {
                    bNDialog.show();
                }
            }
        } catch (Exception unused) {
            this.f28617A = null;
        }
    }

    /* JADX INFO: renamed from: i0 */
    private final void m29918i0() {
        if (!BNCommSettingManager.getInstance().getFirstGuide(SettingParams.FirstGuideKey.LONG_TUNNEL_TIPS, true) || ((C5978b) this.f22320i).m26184I() || BNRoutePlaner.getInstance().m20332B() || m29910d0() || m29905b0() || C5053a.f24456f.m23303a().m23302e() || !C6784b.m34169g0().m34180J() || !((C5978b) this.f22320i).m26186K() || !C4820j.m21710e()) {
            return;
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(21, 0, bundle);
        boolean z10 = bundle.getBoolean("bHasLongTunnel", false);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleFirstGuideNotification-> hasLongTunnel=" + z10);
        }
        if (z10) {
            m29927r0();
            BNCommSettingManager.getInstance().saveFirstGuide(SettingParams.FirstGuideKey.LONG_TUNNEL_TIPS, false);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private final void m29919j0() {
        BNDialog bNDialog;
        Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
        if (activityMo20781e == null || !activityMo20781e.isFinishing()) {
            BNDialog bNDialog2 = this.f28626w;
            if (bNDialog2 == null || !bNDialog2.isShowing()) {
                Resources resources = JarUtils.getResources();
                BNDialog bNDialog3 = new BNDialog(((C5978b) this.f22320i).mo20781e());
                this.f28626w = bNDialog3;
                bNDialog3.setContentMessage(resources.getString(C4662R.string.nsdk_string_rg_float_dialog_description));
                bNDialog3.setFirstBtnText(resources.getString(C4662R.string.nsdk_string_rg_float_dialog_cancle));
                bNDialog3.setSecondBtnTextColorHighLight();
                bNDialog3.setSecondBtnText(resources.getString(C4662R.string.nsdk_string_rg_float_dialog_ok));
                bNDialog3.setOnSecondBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.b
                    @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29920k0();
                    }
                });
                try {
                    Activity activityMo20781e2 = ((C5978b) this.f22320i).mo20781e();
                    if ((activityMo20781e2 == null || !activityMo20781e2.isFinishing()) && (bNDialog = this.f28626w) != null) {
                        bNDialog.show();
                    }
                } catch (Exception unused) {
                    LogUtil.m37974e(this.f22318g, "dialog show failed because activity is NOT running!");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final void m29920k0() {
        C4814h.m21688a("android.settings.action.MANAGE_OVERLAY_PERMISSION");
    }

    /* JADX INFO: renamed from: l0 */
    private final void m29921l0() {
        Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
        if (activityMo20781e == null || !activityMo20781e.isFinishing()) {
            try {
                BNImageTextDialog onFirstBtnClickListener = new BNImageTextDialog(((C5978b) this.f22320i).mo20781e()).enableBackKey(true).setTopImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_float_guid_dialog)).setBottomImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_image_text_btn_bottom_bg)).setTitleText(C7080b.m37807g(C4662R.string.nsdk_string_rg_float_open_guide_title)).setContentMessage(C7080b.m37807g(C4662R.string.nsdk_string_rg_float_open_guide_message)).setFirstBtnText(C7080b.m37807g(C4662R.string.nsdk_string_rg_float_open_guide_text_no_use)).setSecondBtnText(C7080b.m37807g(C4662R.string.nsdk_string_rg_float_open_guide_text_use)).setSecondBtnChecked().setOnSecondBtnClickListener(new BNImageTextDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.h
                    @Override // com.baidu.navisdk.ui.widget.BNImageTextDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29911e(this.f28638a);
                    }
                }).setOnFirstBtnClickListener(new BNImageTextDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.i
                    @Override // com.baidu.navisdk.ui.widget.BNImageTextDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29922m0();
                    }
                });
                this.f28625v = onFirstBtnClickListener;
                if (onFirstBtnClickListener != null) {
                    onFirstBtnClickListener.show();
                }
                C7411b.m39083r().m39087a("3.x.7", "1", null, null);
                m29893Y();
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException(this.f22318g, e10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m29922m0() {
        C7411b.m39083r().m39087a("3.x.7", "3", null, null);
    }

    /* JADX INFO: renamed from: n0 */
    private final void m29923n0() {
        BNDialog bNDialog;
        if (((C5978b) this.f22320i).mo20781e() == null) {
            LogUtil.m37974e(this.f22318g, "showReCalRouteQuitDialog mActivity == null");
            BNRoutePlaner.getInstance().m20365p();
            BNRoutePlaner.getInstance().m20369r();
            return;
        }
        try {
            BNDialog onFirstBtnClickListener = new BNDialog(((C5978b) this.f22320i).mo20781e()).enableBackKey(true).setTitleText(C7080b.m37807g(C4662R.string.nsdk_string_rg_nav_title_tip)).setContentMessage(C7080b.m37807g(C7255b0.m38005s() ? C4662R.string.nsdk_string_rg_nav_gps_demo_exit : C4662R.string.nsdk_string_rg_nav_yaw_exit)).setSecondBtnText(C7080b.m37807g(C4662R.string.nsdk_string_rg_exit_check)).setSecondBtnTextColorHighLight().setOnSecondBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.k
                @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                public final void onClick() {
                    RGDialogsComponent.m29924o0();
                }
            }).setFirstBtnText(C7080b.m37807g(C4662R.string.nsdk_string_rg_nav_dialog_cancel)).setOnFirstBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.l
                @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                public final void onClick() {
                    RGDialogsComponent.m29925p0();
                }
            });
            this.f28622s = onFirstBtnClickListener;
            if (onFirstBtnClickListener != null) {
                onFirstBtnClickListener.setCancelable(false);
            }
            BNDialog bNDialog2 = this.f28622s;
            if ((bNDialog2 == null || !bNDialog2.isShowing()) && m29912e0() && (bNDialog = this.f28622s) != null) {
                bNDialog.show();
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException(this.f22318g, e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final void m29924o0() {
        BNRoutePlaner.getInstance().m20365p();
        BNRoutePlaner.getInstance().m20369r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final void m29925p0() {
        BNRoutePlaner.getInstance().m20333C();
    }

    /* JADX INFO: renamed from: q0 */
    private final void m29926q0() {
        if (m29912e0()) {
            BNDialog bNDialog = this.f28618B;
            if (bNDialog == null || !bNDialog.isShowing()) {
                Resources resources = JarUtils.getResources();
                BNDialog bNDialog2 = new BNDialog(((C5978b) this.f22320i).mo20781e());
                this.f28618B = bNDialog2;
                bNDialog2.setContentMessage(resources.getString(C4662R.string.nsdk_string_power_save_mode_dialog_content));
                bNDialog2.setFirstBtnText(resources.getString(C4662R.string.nsdk_string_power_save_mode_dialog_cancel));
                bNDialog2.setSecondBtnTextColorHighLight();
                bNDialog2.setSecondBtnText(resources.getString(C4662R.string.nsdk_string_power_save_mode_dialog_ok));
                bNDialog2.setOnSecondBtnClickListener(new BNDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.j
                    @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
                    public final void onClick() {
                        RGDialogsComponent.m29914f(this.f28639a);
                    }
                });
                try {
                    if (m29912e0()) {
                        bNDialog2.show();
                    }
                } catch (Exception unused) {
                    LogUtil.m37974e(this.f22318g, "dialog show failed because activity is NOT running!");
                }
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    private final void m29927r0() {
        if (((C5978b) this.f22320i).mo20781e() == null || ((C5978b) this.f22320i).mo20781e().isFinishing()) {
            return;
        }
        try {
            BNImageTextDialog autoHideTime = new BNImageTextDialog(((C5978b) this.f22320i).mo20781e()).enableBackKey(true).setTopImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_tunnel_tips_dialog)).setBottomImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_image_text_btn_bottom_bg)).setTitleTextStyle(false).setTitleText(C7080b.m37807g(C4662R.string.nsdk_string_rg_tunnel_tips_dialog_text_title)).setSecondBtnText(C7080b.m37807g(C4662R.string.nsdk_string_rg_tunnel_tips_dialog_confirm)).setSecondBtnChecked().setAutoHideTime(10000);
            this.f28624u = autoHideTime;
            if (autoHideTime != null) {
                autoHideTime.show();
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException(this.f22318g, e10);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: A */
    public void mo28917A() {
        super.mo28917A();
        this.f28623t = true;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: B */
    public void mo28918B() {
        super.mo28918B();
        m29886R();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: F */
    public void mo29079F() {
        super.mo29079F();
        m29888T();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: G */
    public void mo29080G() {
        super.mo29080G();
        m29888T();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        super.mo28738H();
        m29888T();
    }

    /* JADX INFO: renamed from: K */
    public final void m29936K() {
        BNImageCheckboxDialog bNImageCheckboxDialog;
        BNImageCheckboxDialog bNImageCheckboxDialog2;
        if (this.f28627x == null || ((C5978b) this.f22320i).mo20781e() == null) {
            return;
        }
        try {
            try {
                if (!((C5978b) this.f22320i).mo20781e().isFinishing() && (bNImageCheckboxDialog = this.f28627x) != null && bNImageCheckboxDialog.isShowing() && (bNImageCheckboxDialog2 = this.f28627x) != null) {
                    bNImageCheckboxDialog2.dismiss();
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("hideDayNightGuideDialog", e10);
                }
            }
        } finally {
            this.f28627x = null;
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        C4750d<Boolean> c4750dM26869d;
        super.mo19426d();
        C5519e c5519e = (C5519e) ((C5978b) this.f22320i).mo25969c(C5519e.class);
        if (c5519e == null || (c4750dM26869d = c5519e.m26869d()) == null) {
            return;
        }
        c4750dM26869d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.dialog.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGDialogsComponent.m29899a(this.f28632a, (Boolean) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGDialogsComponent";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29904b(RGDialogsComponent rGDialogsComponent, DialogInterface dialogInterface) {
        rGDialogsComponent.getClass();
        rGDialogsComponent.f28621E = null;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        AbstractDialogC7065c abstractDialogC7065c = this.f28621E;
        if (abstractDialogC7065c != null) {
            abstractDialogC7065c.mo37737a(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m29909d(RGDialogsComponent rGDialogsComponent) {
        rGDialogsComponent.getClass();
        TipTool.onCreateToastDialog(((C5978b) rGDialogsComponent.f22320i).mo20781e(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_open_gps));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m29914f(RGDialogsComponent rGDialogsComponent) {
        rGDialogsComponent.getClass();
        C7278n.m38179a(((C5978b) rGDialogsComponent.f22320i).mo20781e(), 4101);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m29888T();
        m29936K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m29907c(RGDialogsComponent rGDialogsComponent) {
        rGDialogsComponent.getClass();
        try {
            ((C5978b) rGDialogsComponent.f22320i).mo20781e().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        } catch (Exception e10) {
            LogUtil.m37974e("", e10.toString());
            TipTool.onCreateToastDialog(((C5978b) rGDialogsComponent.f22320i).mo20781e(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_no_gps));
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1557469827) {
                if (iHashCode != -1510446851) {
                    if (iHashCode != -790691271) {
                        if (iHashCode == 82833682 && str2.equals(RGFSMTable.FsmState.Voice)) {
                            m29893Y();
                            m29889U();
                            return;
                        }
                        return;
                    }
                    if (!str2.equals(RGFSMTable.FsmState.ArriveDest)) {
                        return;
                    }
                } else if (!str2.equals(RGFSMTable.FsmState.IndoorPark)) {
                    return;
                }
            } else if (!str2.equals(RGFSMTable.FsmState.NaviReady)) {
                return;
            }
            m29888T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29899a(RGDialogsComponent rGDialogsComponent, Boolean bool) {
        rGDialogsComponent.getClass();
        bool.getClass();
        if (bool.booleanValue()) {
            rGDialogsComponent.m29888T();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                m29888T();
                return null;
            case 10002:
                m29918i0();
                return null;
            case 10003:
                m29919j0();
                return null;
            case 10004:
                m29915f0();
                return null;
            case 10005:
                m29900a((BNBaseDialog.OnNaviClickListener) c4323a.m19127a("paramA"), (DialogInterface.OnDismissListener) c4323a.m19127a("paramB"), c4323a.m19134b("paramC"));
                return null;
            case 10006:
                m29880L();
                return null;
            case 10007:
                m29916g0();
                return null;
            case 10008:
                m29917h0();
                return null;
            case 10009:
                m29883O();
                return null;
            case 10010:
                m29926q0();
                return null;
            case 10011:
                m29906c(c4323a.m19140d("paramA"));
                return null;
            case 10012:
                m29884P();
                return null;
            case 10013:
                m29923n0();
                return null;
            case 10014:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m29887S()));
            case 10015:
                m29913f(c4323a.m19135c("paramA"));
                return null;
            case 10016:
                m29889U();
                return null;
            case 10017:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m29894Z()));
            case 10018:
                m29895a(c4323a.m19135c("paramA"), c4323a.m19135c("paramB"), c4323a.m19135c("paramC"), c4323a.m19135c("paramD"), c4323a.m19134b("volumeUp"));
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        if (this.f28203q != 1) {
            m29893Y();
        }
        AbstractDialogC7065c abstractDialogC7065c = this.f28621E;
        if (abstractDialogC7065c != null) {
            abstractDialogC7065c.mo37735a(this.f28203q, C5121a.m23683e().m23694d(), ScreenUtil.getInstance().getStatusBarHeight(((C5978b) this.f22320i).mo20781e()));
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29900a(final BNBaseDialog.OnNaviClickListener onNaviClickListener, DialogInterface.OnDismissListener onDismissListener, boolean z10) {
        BNMessageDialog bNMessageDialog;
        BNMessageDialog bNMessageDialog2;
        BNMessageDialog bNMessageDialog3;
        if (m29912e0()) {
            try {
                if (this.f28628y == null) {
                    this.f28628y = new BNMessageDialog(((C5978b) this.f22320i).mo20781e()).setTitleText((String) null).setMessage(JarUtils.getResources().getString(C4662R.string.alert_bt_osc_msg)).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.alert_cancel)).setSecondBtnText(JarUtils.getResources().getString(C4662R.string.alert_bt_osc_open)).setOnFirstBtnClickListener(new BNBaseDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.d
                        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
                        public final void onClick() {
                            RGDialogsComponent.m29896a(this.f28633a);
                        }
                    }).setMessageGravity(8388611);
                }
                if (onDismissListener != null && (bNMessageDialog3 = this.f28628y) != null) {
                    bNMessageDialog3.setOnDismissListener(onDismissListener);
                }
                if (onNaviClickListener != null && (bNMessageDialog2 = this.f28628y) != null) {
                    bNMessageDialog2.setOnSecondBtnClickListener(new BNBaseDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.pronavi.ui.dialog.e
                        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
                        public final void onClick() {
                            RGDialogsComponent.m29901a(onNaviClickListener, this);
                        }
                    });
                }
                BNMessageDialog bNMessageDialog4 = this.f28628y;
                if ((bNMessageDialog4 == null || !bNMessageDialog4.isShowing()) && m29912e0() && (bNMessageDialog = this.f28628y) != null) {
                    bNMessageDialog.setFirstBtnTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
                    bNMessageDialog.setSecondBtnTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_other_btn_text));
                    bNMessageDialog.updateStyle();
                    bNMessageDialog.setCanceledOnTouchOutside(z10);
                    bNMessageDialog.show();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29896a(RGDialogsComponent rGDialogsComponent) {
        BNMessageDialog bNMessageDialog;
        rGDialogsComponent.getClass();
        try {
            BNMessageDialog bNMessageDialog2 = rGDialogsComponent.f28628y;
            if (bNMessageDialog2 == null || !bNMessageDialog2.isShowing() || !rGDialogsComponent.m29912e0() || (bNMessageDialog = rGDialogsComponent.f28628y) == null) {
                return;
            }
            bNMessageDialog.dismiss();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29901a(BNBaseDialog.OnNaviClickListener onNaviClickListener, RGDialogsComponent rGDialogsComponent) {
        BNMessageDialog bNMessageDialog;
        rGDialogsComponent.getClass();
        onNaviClickListener.onClick();
        try {
            BNMessageDialog bNMessageDialog2 = rGDialogsComponent.f28628y;
            if (bNMessageDialog2 == null || bNMessageDialog2 == null || !bNMessageDialog2.isShowing() || !rGDialogsComponent.m29912e0() || (bNMessageDialog = rGDialogsComponent.f28628y) == null) {
                return;
            }
            bNMessageDialog.dismiss();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29897a(RGDialogsComponent rGDialogsComponent, DialogInterface dialogInterface) {
        rGDialogsComponent.getClass();
        InterfaceC7030a interfaceC7030aM26210z = ((C5978b) rGDialogsComponent.f22320i).m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37341k();
        }
    }
}
