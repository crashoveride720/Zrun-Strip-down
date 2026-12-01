package com.baidu.navisdk.module.newguide.settings.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1060v0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.bluetooth.BNBluetoothAudio;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4725j;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.abtest.model.C4932a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.module.motorbike.C5109a;
import com.baidu.navisdk.module.newguide.controllers.C5129c;
import com.baidu.navisdk.module.newguide.settings.C5145i;
import com.baidu.navisdk.module.newguide.settings.model.C5148a;
import com.baidu.navisdk.module.newguide.settings.model.C5149b;
import com.baidu.navisdk.module.newguide.settings.model.C5150c;
import com.baidu.navisdk.module.newguide.settings.model.C5151d;
import com.baidu.navisdk.module.newguide.settings.model.C5152e;
import com.baidu.navisdk.module.newguide.settings.shortcut.C5154b;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.module.newguide.settings.shortcut.repository.C5157a;
import com.baidu.navisdk.module.newguide.settings.voice.C5176c;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.module.routepreference.C5272j;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.module.trucknavi.C5347c;
import com.baidu.navisdk.module.trucknavi.logic.calcroute.C5348a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6955z;
import com.baidu.navisdk.p159ui.routeguide.module.diyspeak.C6966j;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNBaseDialog;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5683b;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.logic.service.settings.InterfaceC5873a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7256c;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7258d;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.ArrayList;
import p483n.InterfaceC16370a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5173a extends AbstractC1062w0 {

    /* JADX INFO: renamed from: a */
    private final C5145i f25074a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1063x<ArrayList<C5155a>> f25075b;

    /* JADX INFO: renamed from: c */
    private SparseArray<C1014a0<Boolean>> f25076c;

    /* JADX INFO: renamed from: d */
    private SparseArray<C1014a0<Integer>> f25077d;

    /* JADX INFO: renamed from: e */
    private SparseArray<C1014a0<String>> f25078e;

    /* JADX INFO: renamed from: f */
    private SparseArray<C1014a0<C5150c>> f25079f;

    /* JADX INFO: renamed from: g */
    private C1014a0<C5148a> f25080g;

    /* JADX INFO: renamed from: h */
    private C1014a0<C5149b> f25081h;

    /* JADX INFO: renamed from: k */
    private InterfaceC7030a f25084k;

    /* JADX INFO: renamed from: l */
    private String f25085l;

    /* JADX INFO: renamed from: m */
    private boolean f25086m;

    /* JADX INFO: renamed from: n */
    private int f25087n;

    /* JADX INFO: renamed from: p */
    private C4749c<C5151d> f25089p;

    /* JADX INFO: renamed from: q */
    private InterfaceC5873a f25090q;

    /* JADX INFO: renamed from: i */
    private final C1014a0<String[]> f25082i = new C1014a0<>();

    /* JADX INFO: renamed from: o */
    private boolean f25088o = false;

    /* JADX INFO: renamed from: j */
    private final Context f25083j = C4665a.m20958c().m20959a();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$a */
    public class a implements InterfaceC16370a<ArrayList<C5155a>, ArrayList<C5155a>> {
        public a() {
        }

        @Override // p483n.InterfaceC16370a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C5155a> apply(ArrayList<C5155a> arrayList) {
            return C5173a.this.m24226a(arrayList);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$b */
    public class b implements InterfaceC1017b0<C5176c> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5176c c5176c) {
            C5173a.this.m24291o();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$d */
    public class d implements DialogInterface.OnDismissListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C5173a.this.m24211B();
        }
    }

    public C5173a() {
        this.f25086m = false;
        this.f25087n = 1;
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        if (c6784bM34169g0 != null) {
            C5252h c5252hM34240q = c6784bM34169g0.m34240q();
            if (c5252hM34240q != null) {
                this.f25086m = c5252hM34240q.m24982n();
                this.f25087n = c5252hM34240q.m24975g();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGSettingsPageViewModel", "RGSettingsPageViewModel: mVehicle:" + this.f25087n + SystemInfoUtil.COMMA + this.f25086m);
                }
            }
            C5978b c5978bM34245v = c6784bM34169g0.m34245v();
            if (c5978bM34245v != null) {
                this.f25090q = (InterfaceC5873a) c5978bM34245v.m25971e("RGSettingsService");
                c5978bM34245v.m26182G();
            }
        }
        C5145i c5145i = new C5145i();
        this.f25074a = c5145i;
        this.f25075b = C1060v0.m5367a(c5145i.m24017e(), new a());
        m24210A();
        if (C4820j.m21710e()) {
            this.f25089p.addSource(c5145i.m24014b(), new b());
        }
    }

    /* JADX INFO: renamed from: A */
    private void m24210A() {
        if (this.f25089p == null) {
            this.f25089p = new C4749c<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m24211B() {
        int i10;
        String string;
        int bluetoothChannelMode = BNCommSettingManager.getInstance().getBluetoothChannelMode();
        if (bluetoothChannelMode == 0) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_bluetooth_panel_default_sub_title);
            i10 = 0;
        } else {
            i10 = 1;
            if (bluetoothChannelMode == 1) {
                string = JarUtils.getResources().getString(C4662R.string.nsdk_bluetooth_panel_phone_sub_title);
            } else {
                i10 = 2;
                if (bluetoothChannelMode == 2) {
                    string = JarUtils.getResources().getString(C4662R.string.nsdk_bluetooth_panel_speaker_sub_title);
                } else {
                    string = "";
                    i10 = -1;
                }
            }
        }
        if (i10 != -1) {
            m24227a(12, i10, string);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m24212C() {
        int naviDayAndNightMode = BNCommSettingManager.getInstance().getNaviDayAndNightMode();
        int i10 = 1;
        if (naviDayAndNightMode == 1) {
            i10 = 0;
        } else if (naviDayAndNightMode != 2) {
            i10 = 2;
        }
        m24242j(7).setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: D */
    private void m24213D() {
        this.f25082i.setValue(C4627a.m20760i().m20768c() ? C7080b.m37808h(C4662R.array.rg_setting_nav_guide_angle_item_for_carlife) : JarUtils.getResources().getStringArray(C4662R.array.rg_setting_nav_guide_angle_item));
    }

    /* JADX INFO: renamed from: E */
    private void m24214E() {
        m24242j(6).setValue(Integer.valueOf(BNCommSettingManager.getInstance().getMapMode() == 1 ? 0 : 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f A[PHI: r2
      0x000f: PHI (r2v2 int) = (r2v0 int), (r2v1 int) binds: [B:6:0x000d, B:9:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: F */
    private void m24215F() {
        int hdScreenMode = BNCommSettingManager.getInstance().getHdScreenMode();
        int i10 = 0;
        if (hdScreenMode != 0) {
            int i11 = 1;
            if (hdScreenMode == 1) {
                i10 = i11;
            } else {
                i11 = 2;
                if (hdScreenMode == 2) {
                    i10 = i11;
                }
            }
        }
        m24242j(33).setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: G */
    private void m24216G() {
        BNCommSettingManager bNCommSettingManager = BNCommSettingManager.getInstance();
        RGMultiMapStateService.C5842a c5842a = RGMultiMapStateService.f27926y;
        int userSetMultiMapState = bNCommSettingManager.getUserSetMultiMapState(c5842a.m28512a(C6378a.f29433a.m31110k(), this.f25083j));
        int i10 = 2;
        if (!c5842a.m28514a(this.f25083j) && userSetMultiMapState == 2) {
            userSetMultiMapState = 3;
        }
        if (userSetMultiMapState == 3) {
            i10 = 0;
        } else if (userSetMultiMapState != 2) {
            i10 = 1;
        }
        m24242j(35).setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: H */
    private void m24217H() {
        int i10;
        String string;
        int playTTsVoiceMode = BNCommSettingManager.getInstance().getPlayTTsVoiceMode();
        if (playTTsVoiceMode == 0) {
            string = JarUtils.getResources().getString(C4662R.string.setting_val_lower);
            i10 = 0;
        } else {
            i10 = 1;
            if (playTTsVoiceMode == 1) {
                string = JarUtils.getResources().getString(C4662R.string.setting_val_stop);
            } else {
                string = "";
                i10 = -1;
            }
        }
        if (i10 != -1) {
            m24227a(13, i10, string);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m24218I() {
        int iM37683b = C7054f.f34366a.m37683b();
        int i10 = 1;
        if (iM37683b != 1) {
            i10 = 2;
            if (iM37683b != 2) {
                i10 = 0;
            }
        }
        m24242j(8).setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: J */
    private void m24219J() {
        m24220K();
    }

    /* JADX INFO: renamed from: K */
    private void m24220K() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickChangePlate: " + this.f25086m);
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "离线导航车牌限行不可用");
            return;
        }
        if (C5369b.m25766i().mo21371d()) {
            if (!this.f25088o) {
                C5109a.m23476a("CarLimitManagePG_Motorbike");
                return;
            }
            if (C4666b.m21082m0()) {
                C5109a.m23477b("CarLimitManagePG_Motorbike");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("plate", m24275e());
            bundle.putString("source", "CarLimitManagePG_Motorbike");
            bundle.putString("is_new_energy", String.valueOf(0));
            C5109a.m23475a(bundle);
            return;
        }
        if (C5369b.m25766i().mo21375h()) {
            if (!this.f25088o) {
                C5347c.m25523a("CarLimitManagePG_Truck");
                return;
            }
            if (C4666b.m21082m0()) {
                C5347c.m25525b("CarLimitManagePG_Truck");
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("plate", m24275e());
            bundle2.putString("source", "CarLimitManagePG_Truck");
            bundle2.putString("is_new_energy", String.valueOf(0));
            C5347c.m25522a(bundle2);
            return;
        }
        if (TextUtils.isEmpty(C5276a.m25105b().m25114a(this.f25086m ? 1 : 0).getPlate())) {
            C7411b.m39083r().m39087a("3.5.o", "1", null, "1");
            Bundle bundle3 = new Bundle();
            bundle3.putString("is_new_energy", this.f25086m ? String.valueOf(1) : String.valueOf(0));
            bundle3.putString("source", "NavSettingPG2_CarManage_Car");
            C4814h.m21685a(1, bundle3);
            return;
        }
        if (!C7259d0.m38034b(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "当前无网络，请稍后再试");
            return;
        }
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        if (c6784bM34169g0 == null || c6784bM34169g0.m34236m() == null) {
            return;
        }
        m24223N();
        c6784bM34169g0.m34236m().m37253i().m34951a();
    }

    /* JADX INFO: renamed from: L */
    private void m24221L() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "click continuous");
        }
        if (C7084f.m37828b()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingsPageViewModel", "click continuous into fastClick");
            }
        } else {
            boolean zM38137a = C7269i0.m38129a(this.f25083j).m38137a(SettingParams.Key.J_MUTIPLY_MODE, true);
            boolean z10 = !zM38137a;
            C7269i0.m38129a(this.f25083j).m38144b(SettingParams.Key.J_MUTIPLY_MODE, z10);
            m24237h(29).setValue(Boolean.valueOf(z10));
            C7411b.m39083r().mo21702a("20.0.1.1392", !zM38137a ? "1" : "0");
        }
    }

    /* JADX INFO: renamed from: M */
    private void m24222M() {
        C7411b.m39083r().m39089b("3.5.m");
        BNCommSettingManager.getInstance().setIsEnteredBroadcastContentSettingPage(true);
        m24290n();
        C4666b.m20999a(14, (Object) new Bundle());
    }

    /* JADX INFO: renamed from: N */
    private void m24223N() {
        m24254q(false);
    }

    /* JADX INFO: renamed from: c */
    private void m24231c(int i10, int i11) {
        int i12;
        if (C7258d.f34681h) {
            TipTool.onCreateToastDialog(this.f25083j, C4662R.string.nsdk_bluetooth_panel_switch_when_calling);
            return;
        }
        if (i11 == 1) {
            i12 = 1;
        } else {
            i12 = i11 == 2 ? 2 : 0;
        }
        if (i12 == BNCommSettingManager.getInstance().getBluetoothChannelMode()) {
            return;
        }
        if (i12 == 0) {
            C7411b.m39083r().m39087a("b.a.1", "1", null, "1");
            if (BNCommSettingManager.getInstance().getBluetoothChannelMode() != i12) {
                BNCommSettingManager.getInstance().setBluetoothChannelMode(i12);
                C4518b.m19928i().m19933a(0, new c());
            }
            m24227a(i10, i11, JarUtils.getResources().getString(C4662R.string.nsdk_bluetooth_panel_default_sub_title));
            return;
        }
        if (i12 == 1) {
            C7411b.m39083r().m39087a("b.a.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            C7411b.m39083r().m39087a("b.a.3", "1", null, "1");
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10005).m19124a(new e(i12)).m19131b(new d()).m19136c(Boolean.FALSE).m19126a();
                return;
            }
            return;
        }
        if (i12 == 2) {
            C7411b.m39083r().m39087a("b.a.1", "3", null, "1");
            if (BNCommSettingManager.getInstance().getBluetoothChannelMode() != i12) {
                BNCommSettingManager.getInstance().setBluetoothChannelMode(i12);
                C4518b.m19928i().m19933a(2, new f());
            }
            m24227a(i10, i11, JarUtils.getResources().getString(C4662R.string.nsdk_bluetooth_panel_speaker_sub_title));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m24232d(int i10, int i11) {
        int i12;
        if (i11 == 0) {
            i12 = 1;
        } else {
            i12 = 2;
            if (i11 != 1) {
                i12 = i11 == 2 ? 3 : 0;
            }
        }
        if (BNCommSettingManager.getInstance().getNaviDayAndNightMode() == i12) {
            return;
        }
        BNCommSettingManager.getInstance().setNaviDayAndNightMode(i12);
        if (i12 == 3) {
            C7411b.m39083r().m39087a("3.5.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_night_mode"));
        } else if (i12 == 1) {
            C7411b.m39083r().m39087a("3.5.5", "3", null, "1");
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_auto_day_night_mode"));
        } else {
            C7411b.m39083r().m39087a("3.5.5", "1", null, "1");
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_day_mode"));
        }
        m24242j(i10).setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: g */
    private void m24236g(int i10, int i11) {
        int i12;
        if (i11 == 0) {
            i12 = 0;
        } else if (i11 == 1) {
            i12 = 2;
        } else {
            i12 = i11 == 2 ? 3 : -1;
        }
        if (i12 == BNCommSettingManager.getInstance().getVoiceMode()) {
            return;
        }
        if (i12 == 0) {
            C7411b.m39083r().m39087a("3.5.7.2", "0", null, "1");
            InterfaceC7030a interfaceC7030a = this.f25084k;
            if (interfaceC7030a != null) {
                interfaceC7030a.mo37326a(6, 0, 0, null);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_play_inset"));
        } else if (i12 == 2) {
            TTSPlayerControl.playTTS(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_open_quiet_mode_voice), 1);
            C7411b.m39083r().m39087a("3.5.7.2", "1", null, "1");
            InterfaceC7030a interfaceC7030a2 = this.f25084k;
            if (interfaceC7030a2 != null) {
                interfaceC7030a2.mo37326a(6, 0, 2, null);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_quiet_inset"));
        } else if (i12 == 3) {
            TTSPlayerControl.playTTS(C7080b.m37807g(C4662R.string.nsdk_string_rg_nav_voice_mode_switch_off_play_warning_text), 1);
            C7411b.m39083r().m39087a("3.5.7.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            InterfaceC7030a interfaceC7030a3 = this.f25084k;
            if (interfaceC7030a3 != null) {
                interfaceC7030a3.mo37326a(6, 0, 3, null);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_justwarning_inset"));
        }
        m24242j(i10).setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: h */
    private C1014a0<Boolean> m24237h(int i10) {
        if (this.f25076c == null) {
            this.f25076c = new SparseArray<>(12);
        }
        C1014a0<Boolean> c1014a0 = this.f25076c.get(i10);
        if (c1014a0 != null) {
            return c1014a0;
        }
        C1014a0<Boolean> c1014a1 = new C1014a0<>();
        this.f25076c.put(i10, c1014a1);
        return c1014a1;
    }

    /* JADX INFO: renamed from: i */
    private void m24240i(int i10, int i11) {
        if (i11 == 0) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b(SettingParams.Key.J_STYLE, EnumC5683b.WARM.m27707a());
            C7411b.m39083r().mo21702a("20.0.1.1392", "0");
        } else if (i11 == 1) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b(SettingParams.Key.J_STYLE, EnumC5683b.COLD.m27707a());
            C7411b.m39083r().mo21702a("20.0.1.1392", "1");
        }
        BNRouteGuider.getInstance().setJMode(true, true, BNCommSettingManager.getInstance().getJStyle(), BNCommSettingManager.getInstance().getJCall());
        C7411b.m39083r().m39087a("31.0.16.1614", "1", "1", BNSettingManager.getJCall());
        m24242j(30).setValue(Integer.valueOf(i11));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0008  */
    /* JADX INFO: renamed from: j */
    private void m24243j(int i10, int i11) {
        int i12;
        if (i11 == 0) {
            i12 = 3;
        } else if (i11 == 1) {
            i12 = 0;
        } else {
            i12 = 2;
            if (i11 != 2) {
                i12 = 0;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickMapState: " + i12);
        }
        if (i12 == BNCommSettingManager.getInstance().getUserSetMultiMapState(RGMultiMapStateService.f27926y.m28512a(C6378a.f29433a.m31110k(), this.f25083j))) {
            return;
        }
        m24242j(i10).setValue(Integer.valueOf(i11));
        InterfaceC7030a interfaceC7030a = this.f25084k;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37324a(i12);
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m24247k(boolean z10) {
        if (z10) {
            C7411b.m39083r().m39086a("b.h", "1", "3");
        } else {
            C7411b.m39083r().m39086a("b.h", "0", "3");
        }
        if (!BNCommSettingManager.getInstance().setHdNaviEnable(z10)) {
            return false;
        }
        if (z10 && C5044f.m23195c().f24096H.f24435c) {
            z10 = false;
        }
        BNRouteGuider.getInstance().setHdLaneMapMode(z10);
        m24237h(27).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().isHdNaviEnable()));
        return true;
    }

    /* JADX INFO: renamed from: m */
    private boolean m24250m(boolean z10) {
        if (z10) {
            C7411b.m39083r().m39087a("11.0.1.1340", "0", "0", "3");
        } else {
            C7411b.m39083r().m39087a("11.0.1.1341", "0", "0", "3");
        }
        if (!BNCommSettingManager.getInstance().setNormalHdNaviEnable(z10)) {
            return false;
        }
        if (z10 && C5044f.m23195c().f24108T.f24380b) {
            z10 = false;
        }
        BNRouteGuider.getInstance().setCommonRoadHDLaneMapMode(z10);
        return true;
    }

    /* JADX INFO: renamed from: n */
    private boolean m24251n(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickPlateLimit: " + z10);
        }
        C7411b.m39083r().m39089b("3.5.j.4");
        boolean zMo37347q = false;
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "网络连接不可用");
            return false;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "离线导航车牌限行不可用");
            return false;
        }
        int i10 = this.f25087n;
        if (i10 == 1) {
            if (TextUtils.isEmpty(this.f25086m ? C5276a.m25105b().m25115b(1).getPlate(1) : C4814h.m21683a(false)) && z10) {
                Bundle bundle = new Bundle();
                bundle.putString("is_new_energy", String.valueOf(0));
                bundle.putString("source", "NavSettingPG2_Limit_Car");
                C4814h.m21685a(1, bundle);
                m24223N();
                return false;
            }
            C5265d.m25064i().m25065b(z10);
        } else {
            if (i10 == 2) {
                boolean z11 = this.f25088o;
                if (!z11 && z10) {
                    C5109a.m23476a("NavSettingPG2_Limit_Motorbike");
                } else if (z11 && !z10) {
                    TipTool.onCreateToastDialog(this.f25083j, "摩托车强制开启限行!");
                }
                return false;
            }
            if (i10 == 3) {
                if (!this.f25088o && z10) {
                    C5347c.m25523a("NavSettingPG2_Limit_Truck");
                    m24223N();
                    return false;
                }
                C5350b.m25536f().mo25532b(z10);
                C5348a.m25526i().m25527b(z10);
            }
        }
        if (z10) {
            C7411b.m39083r().m39087a("b.1", "1", null, "1");
        } else {
            C7411b.m39083r().m39087a("b.1", "0", null, "1");
        }
        C4505a.m19873a().m19879a(z10 ? new C4488b("asr_e_c_open_car_limit_inset") : new C4488b("asr_e_c_close_car_limit_inset"));
        m24297u();
        InterfaceC7030a interfaceC7030a = this.f25084k;
        if (interfaceC7030a != null && this.f25088o) {
            zMo37347q = interfaceC7030a.mo37347q();
        }
        if (zMo37347q) {
            m24223N();
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m24253p(boolean z10) {
        if (!C5044f.m23195c().f24119c.f24260H) {
            TipTool.onCreateToastDialog(this.f25083j, "服务暂不可用，敬请期待");
            return false;
        }
        if (z10) {
            BNCommSettingManager.getInstance().setScenicBroadcastOpen(true);
            C6784b.m34169g0().m34244u().m37277n();
            C6955z.m36896d();
        } else {
            BNCommSettingManager.getInstance().setScenicBroadcastOpen(false);
            C6851a.m35113X1().m35173J1();
            C6851a.m35113X1().m35284e1();
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private void m24254q(boolean z10) {
        m24237h(3).setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: x */
    private ArrayList<C5155a> m24255x() {
        boolean zM20768c = C4627a.m20760i().m20768c();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "getFilterShortcutList: " + this.f25086m + ", carLifeMode = " + zM20768c);
        }
        ArrayList<C5155a> arrayList = new ArrayList<>(8);
        if (!EnumC4802b.FUNC_AR.m21675b() || !C4932a.m22589v()) {
            arrayList.add(new C5155a(9));
        }
        if (zM20768c) {
            arrayList.add(new C5155a(8));
            arrayList.add(new C5155a(4));
            arrayList.add(new C5155a(5));
        }
        if (!EnumC4802b.FUNC_NEARBY_SEARCH.m21675b()) {
            arrayList.add(new C5155a(1));
        }
        if (C6378a.f29433a.m31110k()) {
            arrayList.add(new C5155a(9));
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "getFilterShortcutList result: " + arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    private C1014a0<C5148a> m24256y() {
        if (this.f25080g == null) {
            this.f25080g = new C1014a0<>();
        }
        return this.f25080g;
    }

    /* JADX INFO: renamed from: z */
    private C1014a0<C5149b> m24257z() {
        if (this.f25081h == null) {
            this.f25081h = new C1014a0<>();
        }
        return this.f25081h;
    }

    /* JADX INFO: renamed from: a */
    public boolean m24264a(C5148a c5148a) {
        C4627a.m20760i().m20768c();
        String strM24275e = m24275e();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "plateSet: " + strM24275e + ", " + this.f25087n);
        }
        int i10 = this.f25087n;
        if (i10 == 1) {
            if (TextUtils.isEmpty(strM24275e)) {
                c5148a.f24869b = false;
                c5148a.f24870c = "车牌信息";
                c5148a.f24871d = "请填写车牌信息，可避让限行路线";
                c5148a.f24872e = "添加车牌";
                c5148a.f24873f = "";
                if (this.f25086m) {
                    c5148a.f24874g = false;
                } else {
                    C5265d.m25064i().m25065b(false);
                }
                return false;
            }
            boolean zMo23487g = C5265d.m25064i().mo23487g();
            c5148a.f24869b = zMo23487g;
            c5148a.f24870c = strM24275e;
            c5148a.f24872e = "修改车牌";
            if (zMo23487g) {
                c5148a.f24871d = "常用车辆，已开启限行避让";
            } else {
                c5148a.f24871d = "常用车辆，未开启限行避让";
            }
            if (C4666b.m20988Z()) {
                c5148a.f24873f = "(新能源车牌)";
            } else {
                c5148a.f24873f = "";
            }
            return true;
        }
        if (i10 == 2) {
            if (TextUtils.isEmpty(strM24275e)) {
                c5148a.f24869b = false;
                c5148a.f24870c = "车牌信息";
                c5148a.f24871d = "摩托车限行为开启";
                c5148a.f24872e = "添加车牌";
                c5148a.f24873f = "";
                c5148a.f24876i = false;
                return false;
            }
            c5148a.f24869b = true;
            c5148a.f24870c = strM24275e;
            c5148a.f24872e = "修改车牌";
            c5148a.f24871d = "摩托车强制开启限行";
            c5148a.f24873f = "(摩托车牌)";
            c5148a.f24876i = false;
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (TextUtils.isEmpty(strM24275e)) {
            c5148a.f24869b = C5350b.m25536f().mo25534d();
            c5148a.f24868a = C5350b.m25536f().mo25535e();
            c5148a.f24870c = "车牌信息";
            if (c5148a.f24869b) {
                c5148a.f24871d = "常用车辆，已开启限行避让";
            } else {
                c5148a.f24871d = "常用车辆，未开启限行避让";
            }
            c5148a.f24872e = "添加车牌";
            c5148a.f24873f = "";
            return false;
        }
        c5148a.f24869b = C5350b.m25536f().mo25534d();
        c5148a.f24868a = C5350b.m25536f().mo25535e();
        c5148a.f24870c = strM24275e;
        c5148a.f24872e = "修改车牌";
        if (c5148a.f24869b) {
            c5148a.f24871d = "常用车辆，已开启限行避让";
        } else {
            c5148a.f24871d = "常用车辆，未开启限行避让";
        }
        c5148a.f24873f = "(货车车牌)";
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m24268b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "loadAllData: " + z10);
        }
        C5145i c5145i = this.f25074a;
        if (c5145i != null && !z10) {
            c5145i.m24019g();
            m24213D();
        }
        m24297u();
        m24237h(9).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().isAutoLevelMode()));
        m24237h(15).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().getPrefParkSearch()));
        m24237h(17).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().getPowerSaveMode() != 2 && C7278n.m38183c(C6784b.m34169g0().m34220c())));
        m24237h(14).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().isPlayVoiceWhenCalling()));
        m24237h(16).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().isScenicBroadcastOpen()));
        m24237h(32).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().isRoadCondOnOrOff()));
        m24298v();
        m24237h(22).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().getPrefFloatSwitch()));
        m24211B();
        m24212C();
        m24218I();
        m24216G();
        m24214E();
        m24299w();
        m24217H();
        m24290n();
        m24292p();
        m24291o();
        m24215F();
    }

    /* JADX INFO: renamed from: e */
    public String m24275e() {
        String plate;
        int i10 = this.f25087n;
        if (i10 == 1) {
            plate = this.f25086m ? C5276a.m25105b().m25115b(1).getPlate(1) : C4814h.m21683a(false);
        } else if (i10 != 2) {
            plate = i10 != 3 ? C4814h.m21683a(false) : C5347c.m25520a();
        } else {
            plate = C5109a.m23474a();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "getPlate mVehicle:" + this.f25087n + ",isNewEnergyCar:" + this.f25086m + ",plateNum:" + plate);
        }
        return plate;
    }

    /* JADX INFO: renamed from: f */
    public void m24279f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickShortcutFun: " + C5154b.m24029a(i10));
        }
        if (C7086h.m37839a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingsPageViewModel", "onClickShortcutFun: isFastDoubleClick");
                return;
            }
            return;
        }
        m24254q(true);
        switch (i10) {
            case 1:
                InterfaceC7030a interfaceC7030a = this.f25084k;
                if (interfaceC7030a != null) {
                    interfaceC7030a.mo37329b();
                }
                C7411b.m39083r().m39089b("3.5.j.2");
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_route_search_shortcut_btn"));
                break;
            case 2:
                BNCommSettingManager.getInstance().setLocationShareBtnNeedNewTag(false);
                C7411b.m39083r().m39087a("y.0", "3", null, null);
                InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
                if (interfaceC4706aM21159i != null && interfaceC4706aM21159i.m21243l()) {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageSrc", "navigation");
                    bundle.putInt("vehicleType", 1);
                    C4666b.m21037c(bundle);
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_location_share"));
                } else {
                    TipTool.onCreateToastDialog(this.f25083j, "服务暂不可用，敬请期待");
                }
                break;
            case 3:
                C7411b.m39083r().m39089b("3.5.j.3");
                InterfaceC7030a interfaceC7030a2 = this.f25084k;
                if (interfaceC7030a2 != null) {
                    interfaceC7030a2.mo37334d();
                }
                if (C5101a.m23461a(this.f25083j)) {
                    return;
                }
                C4929a.m22560i().m22571a(C6784b.m34169g0().m34220c(), 0, true);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_route_share"));
                break;
            case 4:
                C7411b.m39083r().m39087a("3.u", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                InterfaceC7030a interfaceC7030a3 = this.f25084k;
                if (interfaceC7030a3 != null) {
                    interfaceC7030a3.mo37327a(2, true);
                }
                if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
                    C6828x.m34987a().m35227a(0L);
                }
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_reprot_ugc"));
                break;
            case 5:
                C6784b c6784bM34169g0 = C6784b.m34169g0();
                if (c6784bM34169g0 != null) {
                    c6784bM34169g0.m34236m().m37250f().m23757a(this.f25084k);
                    c6784bM34169g0.m34221c(false);
                }
                C4666b.m21027b(new Bundle());
                break;
            case 7:
                C7411b.m39083r().m39089b("3.5.b");
                BNCommSettingManager.getInstance().setFirstCarLogoGuide(true);
                InterfaceC7030a interfaceC7030a4 = this.f25084k;
                if (interfaceC7030a4 != null) {
                    interfaceC7030a4.mo37342l();
                }
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_carlogo"));
                C7411b.m39083r().m39087a("b.f.1", "3", null, null);
                break;
            case 8:
                m24219J();
                break;
            case 9:
                InterfaceC7030a interfaceC7030a5 = this.f25084k;
                if (interfaceC7030a5 != null) {
                    interfaceC7030a5.mo37339i();
                }
                C7411b.m39083r().mo21702a("3.1.5", "1");
                break;
        }
        m24235g(i10);
    }

    /* JADX INFO: renamed from: l */
    public void m24288l() {
        if (this.f25084k == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingsPageViewModel", "handlerFromCarOwnerBack: mSubViewListener == null");
                return;
            }
            return;
        }
        String str = this.f25085l;
        String strM24275e = m24275e();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGSettingsPageViewModel", "handlerFromCarOwnerBack old: " + str + ",new:" + strM24275e);
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(strM24275e)) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGSettingsPageViewModel", "handlerFromCarOwnerBack: two plate num is empty");
            }
        } else {
            if (TextUtils.equals(strM24275e, str)) {
                return;
            }
            m24223N();
            this.f25084k.mo37338h();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m24291o() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return;
        }
        String currentVoice = voiceInterfaceImplProxyM21165o.getCurrentVoice();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "loadCurrentUseSuperVoiceInfo: " + currentVoice);
        }
        m24210A();
        if (TextUtils.isEmpty(voiceInterfaceImplProxyM21165o.getDownloadedVoiceOuterBeanName(currentVoice))) {
            return;
        }
        C5151d value = this.f25089p.getValue();
        if (value == null) {
            value = new C5151d();
        }
        if (TextUtils.equals(currentVoice, "putonghua99")) {
            value.f24883c = C4662R.drawable.nsdk_normal_head_view;
            value.f24882b = null;
        } else {
            value.f24883c = 0;
            value.f24882b = voiceInterfaceImplProxyM21165o.getDownloadedVoiceOuterBeanImageUrl(currentVoice);
        }
        if (TextUtils.isEmpty(voiceInterfaceImplProxyM21165o.getDownloadedVoiceOuterBeanName(currentVoice))) {
            value.f24881a = "";
        } else {
            value.f24881a = voiceInterfaceImplProxyM21165o.getDownloadedVoiceOuterBeanName(currentVoice);
        }
        this.f25089p.setValue(value);
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C5145i c5145i = this.f25074a;
        if (c5145i != null) {
            c5145i.m24012a();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m24294r() {
        InterfaceC7030a interfaceC7030a = this.f25084k;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37326a(5, 3, 0, null);
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_star_voice"));
        C7411b.m39083r().m39089b("3.5.j.7");
    }

    /* JADX INFO: renamed from: s */
    public void m24295s() {
        InterfaceC7030a interfaceC7030a = this.f25084k;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37326a(5, 4, 0, null);
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_star_voice"));
    }

    /* JADX INFO: renamed from: t */
    public void m24296t() {
        InterfaceC4725j interfaceC4725jM34237n;
        if (C6784b.m34169g0() == null || (interfaceC4725jM34237n = C6784b.m34169g0().m34237n()) == null) {
            return;
        }
        interfaceC4725jM34237n.m21319b();
    }

    /* JADX INFO: renamed from: u */
    public void m24297u() {
        C1014a0<C5148a> c1014a0M24256y = m24256y();
        C5148a value = c1014a0M24256y.getValue();
        if (value == null) {
            value = new C5148a();
        }
        value.f24874g = !C4627a.m20760i().m20768c();
        this.f25088o = m24264a(value);
        value.f24875h = false;
        value.f24876i = false;
        c1014a0M24256y.setValue(value);
    }

    /* JADX INFO: renamed from: v */
    public void m24298v() {
        C1014a0<C5149b> c1014a0M24257z = m24257z();
        C5149b value = c1014a0M24257z.getValue();
        if (value == null) {
            value = new C5149b();
        }
        value.f24877a = C6784b.m34169g0().m34229f().m37354d();
        value.f24878b = C6784b.m34169g0().m34229f().m37350b();
        c1014a0M24257z.setValue(value);
    }

    /* JADX INFO: renamed from: w */
    public void m24299w() {
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        int i10 = 2;
        if (voiceMode == 2) {
            i10 = 1;
        } else if (voiceMode != 3) {
            i10 = 0;
        }
        m24242j(10).setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$c */
    public class c implements BNBluetoothAudio.InterfaceC4516g {
        public c() {
        }

        @Override // com.baidu.navisdk.bluetooth.BNBluetoothAudio.InterfaceC4516g
        /* JADX INFO: renamed from: a */
        public void mo19922a(int i10, int i11) {
            TipTool.onCreateToastDialog(C5173a.this.f25083j, "设置失败");
        }

        @Override // com.baidu.navisdk.bluetooth.BNBluetoothAudio.InterfaceC4516g
        /* JADX INFO: renamed from: a */
        public void mo19921a(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$f */
    public class f implements BNBluetoothAudio.InterfaceC4516g {
        public f() {
        }

        @Override // com.baidu.navisdk.bluetooth.BNBluetoothAudio.InterfaceC4516g
        /* JADX INFO: renamed from: a */
        public void mo19922a(int i10, int i11) {
            TipTool.onCreateToastDialog(C5173a.this.f25083j, "手机声道设置失败");
        }

        @Override // com.baidu.navisdk.bluetooth.BNBluetoothAudio.InterfaceC4516g
        /* JADX INFO: renamed from: a */
        public void mo19921a(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$e */
    public class e implements BNBaseDialog.OnNaviClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25095a;

        public e(int i10) {
            this.f25095a = i10;
        }

        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
        public void onClick() {
            C7411b.m39083r().m39087a("b.a.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            C4518b.m19928i().m19933a(1, new a());
            BNCommSettingManager.getInstance().setBluetoothChannelMode(this.f25095a);
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewmodel.a$e$a */
        public class a implements BNBluetoothAudio.InterfaceC4516g {
            public a() {
            }

            @Override // com.baidu.navisdk.bluetooth.BNBluetoothAudio.InterfaceC4516g
            /* JADX INFO: renamed from: a */
            public void mo19922a(int i10, int i11) {
                TipTool.onCreateToastDialog(C5173a.this.f25083j, "蓝牙电话声道设置失败");
            }

            @Override // com.baidu.navisdk.bluetooth.BNBluetoothAudio.InterfaceC4516g
            /* JADX INFO: renamed from: a */
            public void mo19921a(int i10) {
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m24293q() {
        C5145i c5145i = this.f25074a;
        if (c5145i != null) {
            c5145i.m24020h();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m24238h(int i10, int i11) {
        if (i11 == 0) {
            BNCommSettingManager.getInstance().setHdScreenMode(0);
        } else if (i11 == 1) {
            BNCommSettingManager.getInstance().setHdScreenMode(1);
        } else if (i11 == 2) {
            BNCommSettingManager.getInstance().setHdScreenMode(2);
        }
    }

    /* JADX INFO: renamed from: h */
    public AbstractC1063x<ArrayList<C5272j>> m24283h() {
        return this.f25074a.m24016d();
    }

    /* JADX INFO: renamed from: h */
    public void m24284h(boolean z10) {
        m24237h(26).setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: m */
    public boolean m24289m() {
        InterfaceC7030a interfaceC7030a = this.f25084k;
        if (interfaceC7030a != null) {
            return interfaceC7030a.mo37340j();
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m24292p() {
        String string;
        int floatMode = BNCommSettingManager.getInstance().getFloatMode();
        if (floatMode == 0) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_float_setting_tips_pip);
        } else if (floatMode == 1) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_float_setting_tips_float);
        } else {
            string = "";
        }
        m24227a(24, floatMode, string);
        m24237h(22).setValue(Boolean.valueOf(BNCommSettingManager.getInstance().getPrefFloatSwitch()));
    }

    /* JADX INFO: renamed from: k */
    private void m24246k(int i10, int i11) {
        String string;
        int i12 = (i11 != 0 && i11 == 1) ? 1 : 0;
        if (i12 == BNCommSettingManager.getInstance().getPlayTTsVoiceMode()) {
            return;
        }
        if (i12 == 0) {
            BNCommSettingManager.getInstance().setPlayTTsVoiceMode(0);
            string = JarUtils.getResources().getString(C4662R.string.setting_val_lower);
        } else if (i12 == 1) {
            BNCommSettingManager.getInstance().setPlayTTsVoiceMode(1);
            string = JarUtils.getResources().getString(C4662R.string.setting_val_stop);
        } else {
            string = "";
        }
        m24227a(i10, i11, string);
    }

    /* JADX INFO: renamed from: j */
    private boolean m24244j(boolean z10) {
        if (z10 && !C5044f.m23195c().f24119c.f24253A) {
            TipTool.onCreateToastDialog(this.f25083j, "当前地区暂不支持停车场推荐服务");
            return false;
        }
        BNCommSettingManager.getInstance().setPrefParkSearch(z10);
        BNCommSettingManager.getInstance().setDestParkClicked();
        if (!z10) {
            return true;
        }
        TipTool.onCreateToastDialog(this.f25083j, "已开启停车场推荐服务");
        return true;
    }

    /* JADX INFO: renamed from: k */
    private C1014a0<String> m24245k(int i10) {
        if (this.f25078e == null) {
            this.f25078e = new SparseArray<>(8);
        }
        C1014a0<String> c1014a0 = this.f25078e.get(i10);
        if (c1014a0 != null) {
            return c1014a0;
        }
        C1014a0<String> c1014a1 = new C1014a0<>();
        this.f25078e.put(i10, c1014a1);
        return c1014a1;
    }

    /* JADX INFO: renamed from: j */
    private C1014a0<Integer> m24242j(int i10) {
        if (this.f25077d == null) {
            this.f25077d = new SparseArray<>(12);
        }
        C1014a0<Integer> c1014a0 = this.f25077d.get(i10);
        if (c1014a0 != null) {
            return c1014a0;
        }
        C1014a0<Integer> c1014a1 = new C1014a0<>();
        this.f25077d.put(i10, c1014a1);
        return c1014a1;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC1063x<ArrayList<C5176c>> m24287k() {
        return this.f25074a.m24018f();
    }

    /* JADX INFO: renamed from: j */
    public AbstractC1063x<C5151d> m24286j() {
        m24210A();
        return this.f25089p;
    }

    /* JADX INFO: renamed from: e */
    private void m24233e(int i10, int i11) {
        int i12 = 0;
        if (i11 != 0 && i11 == 1) {
            i12 = 1;
        }
        BNCommSettingManager.getInstance().setFloatMode(i12);
        m24292p();
    }

    /* JADX INFO: renamed from: l */
    private boolean m24249l(boolean z10) {
        if (z10) {
            C7411b.m39083r().m39087a("3.5.q", "1", null, "1");
        } else {
            C7411b.m39083r().m39087a("3.5.q", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
        }
        BNMapController.getInstance().getMapController().m40136m(z10);
        BNCommSettingManager.getInstance().setAutoLevelMode(z10);
        C4505a.m19873a().m19879a(new C4488b(z10 ? "asr_e_c_open_autolevel" : "asr_e_c_close_autolevel"));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m24277e(boolean z10) {
        BNCommSettingManager.getInstance().setSaveParkingSwitch(z10);
        C4505a.m19873a().m19879a(new C4488b(z10 ? "asr_e_c_open_save_parking" : "asr_e_c_close_save_parking"));
        m24237h(34).setValue(Boolean.valueOf(z10));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m24276e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickItem: " + i10);
        }
        if (i10 == 11) {
            m24222M();
            return;
        }
        if (i10 == 25) {
            m24223N();
            m24294r();
        } else {
            if (i10 != 29) {
                return;
            }
            m24221L();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0007 A[PHI: r1
      0x0007: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0005, B:9:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: l */
    private void m24248l(int i10, int i11) {
        int i12 = 0;
        if (i11 != 0) {
            int i13 = 1;
            if (i11 == 1) {
                i12 = i13;
            } else {
                i13 = 2;
                if (i11 == 2) {
                    i12 = i13;
                }
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickScreenOrientation: " + i12);
        }
        if (i12 == C7054f.f34366a.m37683b()) {
            return;
        }
        BNCommSettingManager.getInstance().putScreenOrientationMode(i12);
        m24242j(i10).setValue(Integer.valueOf(i11));
        C5129c.m23767a(i12);
        C7411b.m39083r().mo21702a("3.5.j.5", String.valueOf(i11));
    }

    /* JADX INFO: renamed from: i */
    private boolean m24241i(boolean z10) {
        if (z10) {
            C7411b.m39083r().m39087a("b.a.2", "1", null, "1");
            BNCommSettingManager.getInstance().setPlayVoiceWhenCalling(true);
            if (TTSPlayerControl.getTTSState() == 3) {
                TTSPlayerControl.resumeVoiceTTSOutput();
            }
        } else {
            C7411b.m39083r().m39087a("b.a.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            BNCommSettingManager.getInstance().setPlayVoiceWhenCalling(false);
            if (C7256c.m38010a()) {
                C4666b.m21045d(true);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private boolean m24252o(boolean z10) {
        if (z10) {
            C7411b.m39083r().m39087a("35.0.1.1424", "1", null, null);
        } else {
            C7411b.m39083r().m39087a("35.0.1.1424", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        }
        m24237h(32).setValue(Boolean.valueOf(z10));
        if (!z10) {
            C7411b.m39083r().m39087a("3.5.2", null, "", "1");
            InterfaceC7030a interfaceC7030a = this.f25084k;
            if (interfaceC7030a != null) {
                interfaceC7030a.mo37333c(false);
                return z10;
            }
        } else {
            C7411b.m39083r().m39087a("3.5.2", "", null, "1");
            if (C7259d0.m38034b(C4665a.m20958c().m20959a())) {
                InterfaceC7030a interfaceC7030a2 = this.f25084k;
                if (interfaceC7030a2 != null) {
                    interfaceC7030a2.mo37333c(true);
                }
            } else {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_its_real_offline));
                return z10;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m24274d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickBgFloat: " + z10);
        }
        if (z10 && !m24229a(C4665a.m20958c().m20961b())) {
            return false;
        }
        BNCommSettingManager.getInstance().setPrefFloatSwitch(z10);
        m24237h(22).setValue(Boolean.valueOf(z10));
        if (BNCommSettingManager.getInstance().getFloatMode() == 0) {
            if (z10) {
                C7411b.m39083r().mo21702a("3.x.8.5", "1");
                return true;
            }
            C7411b.m39083r().mo21702a("3.x.8.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            return true;
        }
        if (z10) {
            C7411b.m39083r().m39087a("3.x.1", "", null, null);
            return true;
        }
        C7411b.m39083r().m39087a("3.x.1", null, "", null);
        return true;
    }

    /* JADX INFO: renamed from: i */
    private C1014a0<C5150c> m24239i(int i10) {
        if (this.f25079f == null) {
            this.f25079f = new SparseArray<>(2);
        }
        C1014a0<C5150c> c1014a0 = this.f25079f.get(i10);
        if (c1014a0 != null) {
            return c1014a0;
        }
        C1014a0<C5150c> c1014a1 = new C1014a0<>();
        this.f25079f.put(i10, c1014a1);
        return c1014a1;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1063x<String> m24273d(int i10) {
        return m24245k(i10);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC1063x<ArrayList<C5155a>> m24285i() {
        return this.f25075b;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1063x<String[]> m24272d() {
        return this.f25082i;
    }

    /* JADX INFO: renamed from: g */
    public boolean m24282g(boolean z10) {
        C4488b c4488b;
        boolean zMo37347q = false;
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "网络连接不可用");
            return false;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "离线导航避开限重不可用");
            return false;
        }
        if (!this.f25088o && z10) {
            C5347c.m25523a("NavSettingPG2_Limit_Truck");
            m24223N();
            return false;
        }
        C5350b.m25536f().mo25530a(z10);
        C4505a c4505aM19873a = C4505a.m19873a();
        if (z10) {
            c4488b = new C4488b("asr_e_c_open_car_limit_inset");
        } else {
            c4488b = new C4488b("asr_e_c_close_car_limit_inset");
        }
        c4505aM19873a.m19879a(c4488b);
        m24297u();
        InterfaceC7030a interfaceC7030a = this.f25084k;
        if (interfaceC7030a != null && this.f25088o) {
            zMo37347q = interfaceC7030a.mo37347q();
        }
        if (!zMo37347q) {
            return true;
        }
        m24223N();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC1063x<C5149b> m24281g() {
        return m24257z();
    }

    /* JADX INFO: renamed from: g */
    private void m24235g(int i10) {
        String strValueOf = String.valueOf(i10);
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        C7411b.m39083r().mo21702a("3.7.1", strValueOf);
    }

    /* JADX INFO: renamed from: c */
    public void m24271c(boolean z10) {
        C5145i c5145i = this.f25074a;
        if (c5145i != null) {
            c5145i.m24013a(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1063x<Integer> m24270c(int i10) {
        return m24242j(i10);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1063x<ArrayList<C5152e>> m24269c() {
        return this.f25074a.m24015c();
    }

    /* JADX INFO: renamed from: b */
    public void m24267b(int i10, int i11) {
        RGRoutePlanFunc rGRoutePlanFunc;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickRoutePrefer: " + i10 + ",currentPreferValue: " + i11);
        }
        if (C7086h.m37839a()) {
            return;
        }
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "网络连接不可用");
            return;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "离线导航路线偏好不可用");
            return;
        }
        int i12 = (i11 & 32) != 0 ? i10 | 32 : i10;
        if (i12 != i11) {
            m24223N();
            C6784b.m34169g0().m34229f().m37353c(i12);
            C6741d.m33915k().m33924b(false);
            C6929b0.f33537E = 2;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28226C();
            }
            C6823s.m34780f0().m34862a(false, false, false);
            C7411b.m39083r().m39087a("3.5.a", Integer.toString(i12), "1", null);
            C7411b.m39083r().m39087a("2.i.1", String.valueOf(i10), "3", null);
            m24298v();
            InterfaceC7030a interfaceC7030a = this.f25084k;
            if (interfaceC7030a != null) {
                interfaceC7030a.mo37325a(i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24261a(InterfaceC7030a interfaceC7030a) {
        this.f25084k = interfaceC7030a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ArrayList<C5155a> m24226a(ArrayList<C5155a> arrayList) {
        ArrayList<C5155a> arrayList2 = new ArrayList<>(8);
        ArrayList<C5155a> arrayListM24255x = m24255x();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
            m24228a(arrayList2, arrayListM24255x);
        }
        if (arrayList2.size() < 11) {
            ArrayList<C5155a> arrayListM24066c = new C5157a().m24066c();
            for (C5155a c5155a : arrayList2) {
                if (c5155a != null) {
                    arrayListM24066c.remove(c5155a);
                }
            }
            m24228a(arrayListM24066c, arrayListM24255x);
            int size = 11 - arrayList2.size();
            for (int i10 = 0; i10 < size && i10 < arrayListM24066c.size(); i10++) {
                arrayList2.add(arrayListM24066c.get(i10));
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "handlerShortcutFun final: " + arrayList2);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1063x<C5150c> m24266b(int i10) {
        return m24239i(i10);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1063x<C5176c> m24265b() {
        return this.f25074a.m24014b();
    }

    /* JADX INFO: renamed from: a */
    private void m24228a(ArrayList<C5155a> arrayList, ArrayList<C5155a> arrayList2) {
        if (arrayList == null || arrayList.isEmpty() || arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        for (C5155a c5155a : arrayList2) {
            if (c5155a != null) {
                arrayList.remove(c5155a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m24263a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickSwitchItem: " + z10 + ",itemType: " + i10);
        }
        if (i10 == 5) {
            return m24251n(z10);
        }
        if (i10 == 9) {
            return m24249l(z10);
        }
        if (i10 == 22) {
            return m24274d(z10);
        }
        if (i10 == 32) {
            return m24252o(z10);
        }
        if (i10 == 34) {
            return m24277e(z10);
        }
        if (i10 == 122661) {
            return m24282g(z10);
        }
        if (i10 == 27) {
            return m24247k(z10);
        }
        if (i10 != 28) {
            switch (i10) {
                case 14:
                    return m24241i(z10);
                case 15:
                    return m24244j(z10);
                case 16:
                    return m24253p(z10);
                case 17:
                    return m24280f(z10);
                default:
                    return false;
            }
        }
        return m24250m(z10);
    }

    /* JADX INFO: renamed from: n */
    public void m24290n() {
        String str;
        String strM36987a = C6966j.m36987a();
        if (TextUtils.isEmpty(strM36987a)) {
            str = "";
        } else {
            str = "<font color='#999999'>正在使用</font><font color='#3385ff'>" + strM36987a + "模式</font>";
        }
        m24245k(11).setValue(str);
    }

    /* JADX INFO: renamed from: a */
    public void m24260a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "onClickRadioItem: " + i10 + ", position:" + i11);
        }
        if (i10 == 6) {
            m24234f(i10, i11);
            return;
        }
        if (i10 == 7) {
            m24232d(i10, i11);
            return;
        }
        if (i10 == 8) {
            m24248l(i10, i11);
            return;
        }
        if (i10 == 10) {
            m24236g(i10, i11);
            return;
        }
        if (i10 == 24) {
            m24233e(i10, i11);
            return;
        }
        if (i10 == 30) {
            m24240i(i10, i11);
            return;
        }
        if (i10 == 33) {
            m24238h(i10, i11);
            return;
        }
        if (i10 == 35) {
            m24243j(i10, i11);
        } else if (i10 == 12) {
            m24231c(i10, i11);
        } else {
            if (i10 != 13) {
                return;
            }
            m24246k(i10, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24227a(int i10, int i11, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageViewModel", "setIntParamValue: " + i10 + ", position:" + i11 + ", content:" + str);
        }
        C1014a0<C5150c> c1014a0M24239i = m24239i(i10);
        C5150c value = c1014a0M24239i.getValue();
        if (value == null) {
            value = new C5150c();
        }
        value.f24879a = i11;
        value.f24880b = str;
        c1014a0M24239i.setValue(value);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24229a(Activity activity) {
        if (BNCommSettingManager.getInstance().getFloatMode() == 0) {
            if (BNCommSettingManager.getInstance().hasPipPermission()) {
                return true;
            }
            try {
                Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
                intent.setData(Uri.parse("package:" + activity.getPackageName()));
                activity.startActivityForResult(intent, 3006);
                return false;
            } catch (Exception unused) {
                return true;
            }
        }
        if (C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
            return true;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10003).m19126a();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m24262a(boolean z10) {
        m24237h(2).setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1063x<Boolean> m24258a(int i10) {
        return m24237h(i10);
    }

    /* JADX INFO: renamed from: a */
    public String m24259a() {
        String strM24275e = m24275e();
        this.f25085l = strM24275e;
        return strM24275e;
    }

    /* JADX INFO: renamed from: f */
    private void m24234f(int i10, int i11) {
        if (i11 == 0) {
            if (BNCommSettingManager.getInstance().getMapMode() == 1) {
                return;
            }
            InterfaceC5873a interfaceC5873a = this.f25090q;
            if (interfaceC5873a != null) {
                interfaceC5873a.mo28581a(1);
            }
            C7411b.m39083r().m39087a("3.5.1", "", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_3d_inset"));
            m24242j(i10).setValue(Integer.valueOf(i11));
            return;
        }
        if (i11 == 1) {
            if (BNCommSettingManager.getInstance().getMapMode() == 2) {
                return;
            }
            InterfaceC5873a interfaceC5873a2 = this.f25090q;
            if (interfaceC5873a2 != null) {
                interfaceC5873a2.mo28581a(2);
            }
            C7411b.m39083r().m39087a("3.5.1", null, "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_2d_inset"));
            m24242j(i10).setValue(Integer.valueOf(i11));
            return;
        }
        if (i11 == 2) {
            m24214E();
            if (C6828x.m34987a().m35157E0()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGSettingsPageViewModel", "onChangeAngleHUDModeSetting isInterceptToHUDModeOnVdr ");
                }
            } else {
                if (C6851a.m35113X1().m35366y0()) {
                    TipTool.onCreateToastDialog(this.f25083j, C7080b.m37807g(C4662R.string.nsdk_string_rg_hud_not_allowed_fuzzy));
                    return;
                }
                if (C6851a.m35113X1().m35184N0()) {
                    TipTool.onCreateToastDialog(this.f25083j, C7080b.m37807g(C4662R.string.nsdk_string_rg_hud_not_allowed_fuzzy));
                    return;
                }
                m24223N();
                C7411b.m39083r().m39089b("3.5.4");
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_HUD_ENTER);
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_hud_inset"));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m24280f(boolean z10) {
        if (z10 && !C7278n.m38183c(this.f25083j)) {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10010).m19126a();
            }
            return false;
        }
        if (z10) {
            C7411b.m39083r().m39087a("b.b", "1", null, null);
        } else {
            C7411b.m39083r().m39087a("b.b", "0", null, null);
        }
        BNCommSettingManager.getInstance().setPowerSaveMode(z10 ? 0 : 2);
        C4505a.m19873a().m19879a(new C4488b(z10 ? "asr_e_c_open_powersaver" : "asr_e_c_close_powersaver"));
        m24237h(17).setValue(Boolean.valueOf(z10));
        return true;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1063x<C5148a> m24278f() {
        return m24256y();
    }
}
