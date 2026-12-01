package com.baidu.navisdk.p159ui.routeguide.navicenter;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.C1167l;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.C6409q;
import com.baidu.navisdk.C6458t;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.bluetooth.InterfaceC4519c;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.commontool.BNPowerSaver;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.commontool.C4550d;
import com.baidu.navisdk.comapi.commontool.InterfaceC4548b;
import com.baidu.navisdk.comapi.geolocate.AbstractC4553a;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.InterfaceC4564c;
import com.baidu.navisdk.comapi.routeguide.InterfaceC4567f;
import com.baidu.navisdk.comapi.routeguide.InterfaceC4568g;
import com.baidu.navisdk.comapi.routeguide.InterfaceC4569h;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.comapi.trajectory.C4598b;
import com.baidu.navisdk.comapi.trajectory.C4600d;
import com.baidu.navisdk.comapi.trajectory.EnumC4607k;
import com.baidu.navisdk.comapi.trajectory.EnumC4608l;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectory;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4702j;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.InterfaceC4740v;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4710a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4718f;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4725j;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4753a;
import com.baidu.navisdk.framework.message.bean.C4766n;
import com.baidu.navisdk.framework.message.bean.C4767o;
import com.baidu.navisdk.framework.message.bean.C4774v;
import com.baidu.navisdk.function.C4801a;
import com.baidu.navisdk.function.C4803c;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4913s;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4923b;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.abtest.model.C4935d;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.asr.busi.C4970d;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.base.C4983a;
import com.baidu.navisdk.module.carlogo.control.C5010c;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5040b;
import com.baidu.navisdk.module.dynamicui.C5053a;
import com.baidu.navisdk.module.navifeedback.C5116a;
import com.baidu.navisdk.module.navisafeguard.C5118a;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.newguide.controllers.C5129c;
import com.baidu.navisdk.module.perform.C5205b;
import com.baidu.navisdk.module.performance.memory.C5206a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.InterfaceC5237d;
import com.baidu.navisdk.module.pronavi.message.EnumC5239b;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.module.routepreference.C5271i;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.module.routeresultbase.framework.utils.C5278b;
import com.baidu.navisdk.module.trucknavi.C5346b;
import com.baidu.navisdk.module.trucknavi.InterfaceC5345a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.monitor.C5385b;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.C6799c;
import com.baidu.navisdk.p159ui.routeguide.asr.C6739b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6769b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6771d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6773f;
import com.baidu.navisdk.p159ui.routeguide.brule.C6785a;
import com.baidu.navisdk.p159ui.routeguide.control.C6801b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6827w;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.C6829y;
import com.baidu.navisdk.p159ui.routeguide.control.C6830z;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.heatmonitor.C6847j;
import com.baidu.navisdk.p159ui.routeguide.map.C6849a;
import com.baidu.navisdk.p159ui.routeguide.map.C6850b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.control.C6852a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6861d0;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6901o;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6926a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6944o;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.model.C6955z;
import com.baidu.navisdk.p159ui.routeguide.module.convoy.C6956a;
import com.baidu.navisdk.p159ui.routeguide.module.diyspeak.C6961e;
import com.baidu.navisdk.p159ui.routeguide.module.locationshare.C6970a;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7011a;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7012b;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7014d;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7016f;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7017g;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7018h;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7019i;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7020j;
import com.baidu.navisdk.p159ui.routeguide.navidiff.C7021a;
import com.baidu.navisdk.p159ui.routeguide.p163ar.C6732a;
import com.baidu.navisdk.p159ui.routeguide.pip.C7023b;
import com.baidu.navisdk.p159ui.routeguide.routeplan.C7029b;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.tts.C7037a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7051c;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.routesearchfilterview.BNRouteNearbySearchUtils;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.base.C5428c;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.data.p138vm.C5615x;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.page.C5920c;
import com.baidu.navisdk.pronavi.state.RGUiStateFrame;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.statistic.C6381a;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.skyeye.C6434b;
import com.baidu.navisdk.skyeye.event.C6439d;
import com.baidu.navisdk.skyeye.event.C6441f;
import com.baidu.navisdk.ugc.dialog.DialogC6474h;
import com.baidu.navisdk.ugc.external.C6510d;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.report.data.datarepository.C6565g;
import com.baidu.navisdk.ugc.utils.C6610a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7258d;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.C7271j0;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.C7290t;
import com.baidu.navisdk.util.common.C7298x;
import com.baidu.navisdk.util.common.C7299x0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.jar.style.BNInflaterFactory;
import com.baidu.navisdk.util.listener.BatteryStatusReceiver;
import com.baidu.navisdk.util.listener.RGScreenStatusReceiver;
import com.baidu.navisdk.util.listener.RingModeStatusReceiver;
import com.baidu.navisdk.util.listener.UsbListener;
import com.baidu.navisdk.util.logic.AbstractC7364f;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.logic.C7370l;
import com.baidu.navisdk.util.logic.C7373o;
import com.baidu.navisdk.util.statistic.C7396i;
import com.baidu.navisdk.util.statistic.C7401n;
import com.baidu.navisdk.util.statistic.C7402o;
import com.baidu.navisdk.util.statistic.C7405r;
import com.baidu.navisdk.util.statistic.C7409u;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.task.AbstractC7414b;
import com.baidu.navisdk.util.task.C7413a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.C7546k;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.hjq.permissions.Permission;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.component.audio.AudioConfig;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class BNavigatorLogic extends C5920c implements InterfaceC4702j {

    /* JADX INFO: renamed from: z0 */
    public static volatile boolean f33983z0 = false;

    /* JADX INFO: renamed from: A */
    private final InterfaceC4705a f33984A;

    /* JADX INFO: renamed from: B */
    private C6847j f33985B;

    /* JADX INFO: renamed from: G */
    private long f33990G;

    /* JADX INFO: renamed from: J */
    private Runnable f33993J;

    /* JADX INFO: renamed from: M */
    private View f33996M;

    /* JADX INFO: renamed from: Q */
    private AbstractC7364f f34000Q;

    /* JADX INFO: renamed from: R */
    private C4906l f34001R;

    /* JADX INFO: renamed from: g0 */
    private RoutePlanNode f34016g0;

    /* JADX INFO: renamed from: h */
    private Context f34017h;

    /* JADX INFO: renamed from: h0 */
    private InterfaceC4725j f34018h0;

    /* JADX INFO: renamed from: i */
    private LifecycleOwner f34019i;

    /* JADX INFO: renamed from: j0 */
    private final C6987h0 f34022j0;

    /* JADX INFO: renamed from: k0 */
    private C7008c f34024k0;

    /* JADX INFO: renamed from: l0 */
    private C7021a f34026l0;

    /* JADX INFO: renamed from: m0 */
    private final InterfaceC4704l f34028m0;

    /* JADX INFO: renamed from: n0 */
    private long f34030n0;

    /* JADX INFO: renamed from: o */
    private BNMapObserver f34031o;

    /* JADX INFO: renamed from: p */
    private BNDynamicOverlay.OnClickListener f34033p;

    /* JADX INFO: renamed from: q */
    private final AbstractC4584a f34035q;

    /* JADX INFO: renamed from: q0 */
    private InterfaceC4568g f34036q0;

    /* JADX INFO: renamed from: r */
    private InterfaceC4569h f34037r;

    /* JADX INFO: renamed from: s */
    private InterfaceC4567f f34039s;

    /* JADX INFO: renamed from: t */
    private InterfaceC4564c f34041t;

    /* JADX INFO: renamed from: u */
    private InterfaceC4734o f34043u;

    /* JADX INFO: renamed from: v */
    private InterfaceC4724i f34045v;

    /* JADX INFO: renamed from: w */
    private InterfaceC4733n f34047w;

    /* JADX INFO: renamed from: x */
    private InterfaceC4718f f34049x;

    /* JADX INFO: renamed from: z */
    private C7006a f34053z;

    /* JADX INFO: renamed from: j */
    public boolean f34021j = false;

    /* JADX INFO: renamed from: k */
    private boolean f34023k = false;

    /* JADX INFO: renamed from: l */
    private boolean f34025l = false;

    /* JADX INFO: renamed from: m */
    private boolean f34027m = true;

    /* JADX INFO: renamed from: n */
    private boolean f34029n = false;

    /* JADX INFO: renamed from: y */
    private C7413a f34051y = null;

    /* JADX INFO: renamed from: C */
    private boolean f33986C = false;

    /* JADX INFO: renamed from: D */
    private boolean f33987D = false;

    /* JADX INFO: renamed from: E */
    private boolean f33988E = false;

    /* JADX INFO: renamed from: F */
    private int f33989F = 2;

    /* JADX INFO: renamed from: H */
    private boolean f33991H = false;

    /* JADX INFO: renamed from: I */
    private final C7023b f33992I = new C7023b();

    /* JADX INFO: renamed from: K */
    private final C6829y f33994K = new C6829y();

    /* JADX INFO: renamed from: L */
    private SharedPreferences.OnSharedPreferenceChangeListener f33995L = new SharedPreferencesOnSharedPreferenceChangeListenerC6990k(this);

    /* JADX INFO: renamed from: N */
    private boolean f33997N = false;

    /* JADX INFO: renamed from: O */
    private boolean f33998O = true;

    /* JADX INFO: renamed from: P */
    private boolean f33999P = false;

    /* JADX INFO: renamed from: S */
    private int f34002S = 0;

    /* JADX INFO: renamed from: T */
    private boolean f34003T = false;

    /* JADX INFO: renamed from: U */
    private long f34004U = 0;

    /* JADX INFO: renamed from: V */
    private String f34005V = null;

    /* JADX INFO: renamed from: W */
    private Bundle f34006W = null;

    /* JADX INFO: renamed from: X */
    private volatile boolean f34007X = true;

    /* JADX INFO: renamed from: Y */
    private volatile boolean f34008Y = false;

    /* JADX INFO: renamed from: Z */
    private volatile boolean f34009Z = false;

    /* JADX INFO: renamed from: a0 */
    private boolean f34010a0 = true;

    /* JADX INFO: renamed from: b0 */
    private volatile boolean f34011b0 = false;

    /* JADX INFO: renamed from: c0 */
    private boolean f34012c0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f34013d0 = false;

    /* JADX INFO: renamed from: e0 */
    private boolean f34014e0 = false;

    /* JADX INFO: renamed from: f0 */
    private volatile boolean f34015f0 = false;

    /* JADX INFO: renamed from: i0 */
    private ContentObserver f34020i0 = null;

    /* JADX INFO: renamed from: o0 */
    private final C4751a.a f34032o0 = new C6985g0();

    /* JADX INFO: renamed from: p0 */
    private ContentObserver f34034p0 = null;

    /* JADX INFO: renamed from: r0 */
    private final C7282p.b f34038r0 = new C6972a();

    /* JADX INFO: renamed from: s0 */
    private Handler f34040s0 = new HandlerC6980e("BNavigator");

    /* JADX INFO: renamed from: t0 */
    private final AbstractHandlerC4544d f34042t0 = new HandlerC6984g("Naving5");

    /* JADX INFO: renamed from: u0 */
    private final AbstractC4553a f34044u0 = new C6986h();

    /* JADX INFO: renamed from: v0 */
    private final C5367a.b f34046v0 = new C6988i();

    /* JADX INFO: renamed from: w0 */
    private final InterfaceC4548b f34048w0 = new C6996q();

    /* JADX INFO: renamed from: x0 */
    private final BroadcastReceiver f34050x0 = new BroadcastReceiver() { // from class: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic.27
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (RouteGuideParams.ACTION_QUITNAVI.equals(intent.getAction())) {
                BNavigatorLogic.this.m37204t0();
            }
        }
    };

    /* JADX INFO: renamed from: y0 */
    private long f34052y0 = 0;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$a0 */
    public class C6973a0 extends C6920u.l {
        public C6973a0() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            BNavigatorLogic.this.m37011B1();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$b */
    public class C6974b implements AbstractC6919t.d {
        public C6974b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            BNavigatorLogic.this.m37092n1();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$b0 */
    public class C6975b0 implements C7289s0.b {
        public C6975b0(BNavigatorLogic bNavigatorLogic) {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            if (i10 == 3008) {
                if (!z10) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有蓝牙权限，请打开后重试");
                } else {
                    C4665a.m20958c().m20961b().startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$c */
    public class ViewOnClickListenerC6976c implements View.OnClickListener {
        public ViewOnClickListenerC6976c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BNavigatorLogic.this.m37092n1();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$c0 */
    public class RunnableC6977c0 implements Runnable {
        public RunnableC6977c0(BNavigatorLogic bNavigatorLogic) {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BNavigatorLogic.f33983z0) {
                new C6830z().m34996a("ugcvalidate");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$d */
    public class C6978d extends C6920u.l {
        public C6978d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            BNavigatorLogic.this.m37092n1();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            BNavigatorLogic.this.m37092n1();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            BNavigatorLogic.this.m37092n1();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$d0 */
    public class C6979d0 implements InterfaceC5237d {
        public C6979d0() {
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5237d
        /* JADX INFO: renamed from: a */
        public int mo18916a(AudioManager audioManager, int i10) {
            return BNavigatorLogic.this.m37153a(audioManager, i10);
        }

        @Override // com.baidu.navisdk.module.pronavi.InterfaceC5237d
        /* JADX INFO: renamed from: b */
        public int mo18917b(AudioManager audioManager, int i10) {
            return BNavigatorLogic.this.m37166b(audioManager, i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$e */
    public class HandlerC6980e extends HandlerC7426a {
        public HandlerC6980e(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1003) {
                if (message.arg1 != 0) {
                    if (BNavigatorLogic.this.f34017h != null) {
                        TipTool.onCreateToastDialog(BNavigatorLogic.this.f34017h, C7080b.m37807g(C4662R.string.nsdk_string_rg_pp_no_data_no_network));
                        return;
                    }
                    return;
                }
                C4918x c4918xM22471b = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b();
                if (c4918xM22471b == null || c4918xM22471b.f23485e.length() <= 0) {
                    return;
                }
                C5416b.m26061p().m26066a(c4918xM22471b);
                C6828x.m34987a().m35191P1();
                C6828x.m34987a().m35367y1();
                return;
            }
            if (i10 == 10901) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "mHandler MSG_TYPE_OPEN_BLUETOOTH_SCO");
                }
                C6851a.m35113X1().m35291g(2);
                return;
            }
            if (i10 == 10921) {
                if (message.arg1 == 1) {
                    C5978b c5978bMo28780f = BNavigatorLogic.this.mo28780f();
                    if (c5978bMo28780f != null) {
                        c5978bMo28780f.m20786j().m19141e("RGScaleLogoComponent").m19123a(1000002).m19126a();
                    }
                    C6828x.m34987a().m35271d();
                    return;
                }
                return;
            }
            if (i10 == 10941) {
                TipTool.onCreateStrongToastDialog(C6784b.m34169g0().m34220c(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_tts_volume_too_low));
                C6828x.m34987a().m35278e(132).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_rg_tts_volume_too_low)).mo23955g();
                return;
            }
            if (i10 == 10961) {
                if (C4820j.m21710e() || C4820j.m21708c()) {
                    BNavigatorLogic.this.f33994K.m34989b();
                    return;
                }
                return;
            }
            if (i10 == 10971 && BNavigatorLogic.f33983z0) {
                BNavigatorLogic.this.m37029U0();
                BNavigatorLogic.this.m37110w1();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$e0 */
    public class RunnableC6981e0 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f34065a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f34066b;

        public RunnableC6981e0(boolean z10, int i10) {
            this.f34065a = z10;
            this.f34066b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "handleActionWhenExitNavi doTask bg onStart :" + this.f34065a);
            }
            boolean z10 = this.f34065a;
            if (z10) {
                if (z10) {
                    C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410344", "410344");
                } else {
                    C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410343", "410343");
                }
            }
            BNavigatorLogic.this.m37049b(this.f34066b, true);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "handleActionWhenExitNavi doTask bg end");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$f */
    public class C6982f extends AbstractC7421f<String, String> {
        public C6982f(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            BNavigatorLogic.this.m37030V0();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$f0 */
    public class C6983f0 extends AbstractC7421f<String, String> {
        public C6983f0(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (BNavigatorLogic.this.f34043u != null) {
                try {
                    C4666b.m20999a(2, (Object) null);
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$g */
    public class HandlerC6984g extends AbstractHandlerC7427b {
        public HandlerC6984g(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message.what == 4099) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", " mRouteGuideUiHandler MSG_NAVI_ROUTE_PLAN_RESULT:" + BNavigatorLogic.this.f34009Z);
                }
                if (message.arg1 == 0 && !BNavigatorLogic.this.f34009Z) {
                    if (!C6929b0.m36405D().f33557r) {
                        C7050b.m37615w();
                    }
                    if (C6929b0.m36405D().f33557r) {
                        C6828x.m34987a().m35327n0();
                        C6828x.m34987a().m35343r0();
                    }
                }
                C7439b.m39159b(BNavigatorLogic.this.f34042t0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$g0 */
    public class C6985g0 implements C4751a.a {
        public C6985g0() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4766n) {
                BNavigatorLogic.this.m37067f(((C4766n) obj).f22449a);
                return;
            }
            if (obj instanceof C4767o) {
                BNavigatorLogic.this.m37071g(((C4767o) obj).f22450a);
                return;
            }
            if (obj instanceof C4774v) {
                int iM38324a = C7299x0.m38324a(C4665a.m20958c().m20959a());
                if (iM38324a == 1) {
                    C4667c.m21096b().m21099a(13, 14);
                } else if (iM38324a == 3) {
                    C4667c.m21096b().m21099a(13, 14);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h */
    public class C6986h extends AbstractC4553a {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C6851a.m35113X1().m35188O1();
                if (BNavigatorLogic.this.f34028m0 != null) {
                    C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
                    C5480u c5480u = c5978bM34245v != null ? (C5480u) c5978bM34245v.m25968b(C5480u.class) : null;
                    BNavigatorLogic.this.f34028m0.mo19976a(HttpClient.ENDFLAG, (c5480u == null || c5480u.m26656d() == null) ? 0 : c5480u.m26656d().m26368b());
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4906l f34074a;

            public b(C4906l c4906l) {
                this.f34074a = c4906l;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5480u c5480u;
                C5618y c5618y;
                if (BNavigatorLogic.this.f34028m0 != null) {
                    C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
                    if (c5978bM34245v != null) {
                        c5480u = (C5480u) c5978bM34245v.m25968b(C5480u.class);
                        c5618y = (C5618y) c5978bM34245v.mo25969c(C5618y.class);
                    } else {
                        c5480u = null;
                        c5618y = null;
                    }
                    BNavigatorLogic.this.f34028m0.mo19976a((c5618y == null || c5618y.m27381d().getValue() == null) ? HttpClient.ENDFLAG : c5618y.m27381d().getValue().m27394d(), (c5480u == null || c5480u.m26656d() == null) ? 0 : c5480u.m26656d().m26368b());
                }
                C6851a.m35113X1().m35188O1();
                if (C6944o.m36715e().m36723c() && !C6944o.m36715e().m36722b() && C6944o.m36715e().m36720a(this.f34074a.f23360c)) {
                    C6823s.m34780f0().m34894c(false);
                }
            }
        }

        public C6986h() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.AbstractC4553a, com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("From app: onGpsStatusChange enabled=" + z10 + ", available=" + z11);
            }
            if (enumC7268i.m38114b()) {
                TipTool.onCreateToastDialog(C6784b.m34169g0().m34220c(), "来自应用: onGpsStatusChange enabled=" + z10 + ", available=" + z11);
                SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("From app: onGpsStatusChange enabled=" + z10 + ", available=" + z11);
            }
            C5254j.m24998g().f25683f = z10;
            BNavigatorLogic.this.f34042t0.post(new a());
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            boolean z10;
            boolean z11;
            GeoPoint geoPointM38715a;
            ProNaviStatItem.m38884L().m38928v();
            C4906l c4906l3 = c4906l2;
            BNavigatorLogic.this.f34001R = c4906l3;
            if (c4906l == null || c4906l.f23372o == 3) {
                z10 = false;
            } else {
                c4906l3 = c4906l;
                z10 = true;
            }
            int i10 = c4906l3.f23368k;
            if (!z10 && c4906l == null && C5044f.m23195c().f24119c.f24263K && i10 == 1) {
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onWGS84LocationChange correct type wifi");
                }
                i10 = 2;
            }
            if (SDKDebugFileUtil.getInstance().isShowCoreLog(2, 0, c4906l3.f23364g, null, null) || EnumC7268i.GPS.m38120d()) {
                EnumC7268i.GPS.m38104a("sysloc=long:" + (c4906l3.f23359b * 100000.0d) + ", lati:" + (c4906l3.f23358a * 100000.0d) + ", speed:" + c4906l3.f23360c + ", bias:" + c4906l3.f23361d + ", direction:" + c4906l3.f23362e + ", accuracy:" + c4906l3.f23363f + ", locType:" + c4906l3.f23368k + ", correct type:" + i10 + ", satellitesNum:" + c4906l3.f23364g + ", isWgs84:" + z10);
            }
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                z11 = z10;
                BNRouteGuider.getInstance().triggerGPSDataChange((int) (c4906l3.f23359b * 100000.0d), (int) (c4906l3.f23358a * 100000.0d), c4906l3.f23360c, c4906l3.f23362e, c4906l3.f23363f, (float) c4906l3.f23365h, c4906l3.f23364g, i10, c4906l3.f23367j, z11 ? 1 : 2, c4906l3.f23372o, c4906l3.m22379a());
                C4929a.m22560i().m22570a(C6784b.m34169g0().m34220c(), c4906l3.f23360c);
                C5367a.m25759e();
            } else {
                z11 = z10;
            }
            if (z11 && i10 == 1) {
                BNRouteGuider.getInstance().triggerStartLocationData((int) (c4906l3.f23359b * 100000.0d), (int) (c4906l3.f23358a * 100000.0d), (float) c4906l3.f23365h, c4906l3.f23360c, c4906l3.f23362e, c4906l3.f23363f, c4906l3.f23361d, i10, 0, c4906l3.f23367j);
            }
            float curAdjustedGPSSpeed = JNIGuidanceControl.getInstance().getCurAdjustedGPSSpeed();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "updateCurCarSpeed speed = " + curAdjustedGPSSpeed);
            }
            double d10 = curAdjustedGPSSpeed;
            C5254j.m24998g().m25000a(d10);
            C4751a.m21395a().m21403a(new C4753a(C7255b0.m37984a(d10)));
            C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
            if (c5758aM34233j != null) {
                c5758aM34233j.m28074a("BNSpeedService", 500001, Float.valueOf(curAdjustedGPSSpeed));
            }
            if (C4820j.m21710e()) {
                C5381c.m25823f().onLocationChange(c4906l);
            }
            BNavigatorLogic.this.f34042t0.post(new b(c4906l3));
            InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
            if (interfaceC4706aM21159i != null && interfaceC4706aM21159i.m21237f() && (geoPointM38715a = C7366h.m38715a()) != null) {
                Bundle bundleM38262c = C7286r.m38262c(geoPointM38715a.getLongitudeE6(), geoPointM38715a.getLatitudeE6());
                interfaceC4706aM21159i.m21231a(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.onLocationChange(c4906l);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$i */
    public class C6988i implements C5367a.b {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$i$a */
        public class a implements Runnable {
            public a(C6988i c6988i) {
            }

            @Override // java.lang.Runnable
            public void run() {
                C6851a.m35113X1().m35188O1();
            }
        }

        public C6988i() {
        }

        @Override // com.baidu.navisdk.module.vdr.C5367a.b
        /* JADX INFO: renamed from: a */
        public void mo25762a(String str, C4710a c4710a) {
            if (c4710a != null) {
                C5254j.m24998g().m25001a(c4710a.f22384s);
                C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
                if (c5758aM34233j != null) {
                    c5758aM34233j.m28074a("BNSpeedService", 500002, Float.valueOf(c4710a.f22384s));
                }
                BNavigatorLogic.this.f34042t0.post(new a(this));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$j */
    public class HandlerC6989j extends Handler {
        public HandlerC6989j(BNavigatorLogic bNavigatorLogic) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$k */
    public class SharedPreferencesOnSharedPreferenceChangeListenerC6990k implements SharedPreferences.OnSharedPreferenceChangeListener {
        public SharedPreferencesOnSharedPreferenceChangeListenerC6990k(BNavigatorLogic bNavigatorLogic) {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNavigatorLogic", "onSharedPreferenceChanged->sp-key:" + str);
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (!BNCommSettingManager.getInstance().getKeyByVehicle(SettingParams.Key.NAVI_VOICE_MODE).equalsIgnoreCase(str) || interfaceC4704lM21161k == null) {
                return;
            }
            interfaceC4704lM21161k.mo20019n(BNCommSettingManager.getInstance().getVoiceMode());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$l */
    public class C6991l extends ContentObserver {
        public C6991l(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "LOCATION_PROVIDERS_ALLOWED onChange");
            }
            boolean zM38293i = C7290t.m38293i();
            BNavigatorLogic bNavigatorLogic = BNavigatorLogic.this;
            if (!zM38293i) {
                bNavigatorLogic.m37201s();
            } else if (bNavigatorLogic.m37191m0()) {
                BNavigatorLogic.this.m37201s();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$m */
    public class HandlerC6992m extends Handler {
        public HandlerC6992m(BNavigatorLogic bNavigatorLogic) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$n */
    public class C6993n extends ContentObserver {
        public C6993n(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            BNavigatorLogic.this.m37168b(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$o */
    public class C6994o implements BNRoutePlaner.InterfaceC4575f {
        public C6994o() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.BNRoutePlaner.InterfaceC4575f
        /* JADX INFO: renamed from: a */
        public void mo20380a(ArrayList<RoutePlanNode> arrayList) {
            C4550d.m20144c().m20150a(arrayList, C5369b.m25766i().mo21370c(), BNRoutePlaner.getInstance().m20510l(), C5265d.m25064i().mo23481b(), ((C5920c) BNavigatorLogic.this).f28095e.f25666l);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$p */
    public class C6995p implements C7289s0.b {
        public C6995p() {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            if (i10 == 3008) {
                if (z10) {
                    BNavigatorLogic.this.m37032X0();
                } else {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有蓝牙权限，请打开后重试");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$q */
    public class C6996q implements InterfaceC4548b {
        public C6996q() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (i10 == 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                return;
                            }
                        }
                    }
                    BNavigatorLogic.this.m37087l(false);
                    BNRouteGuider.getInstance().messageCallback(12, 0, 0, EnumC5239b.NIGHT);
                    return;
                }
                BNavigatorLogic.this.m37087l(true);
                BNRouteGuider.getInstance().messageCallback(12, 0, 0, EnumC5239b.DAY);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$r */
    public class C6997r implements C4666b.b {
        public C6997r(BNavigatorLogic bNavigatorLogic) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$s */
    public class C6998s extends TTSPlayerControl.C4618g {
        public C6998s(BNavigatorLogic bNavigatorLogic) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            TTSPlayerControl.setStopVoiceOutput(false);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoice", " onPlayEnd resumeVoiceTTSOutput");
            }
            TTSPlayerControl.removeTTSPlayStateListener(this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$t */
    public class C6999t extends AbstractC7421f<String, String> {
        public C6999t(BNavigatorLogic bNavigatorLogic, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoice", " play 5s later, resumeVoiceTTSOutput");
            }
            TTSPlayerControl.setStopVoiceOutput(false);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$u */
    public class C7000u implements C5118a.b {
        public C7000u(BNavigatorLogic bNavigatorLogic) {
        }

        @Override // com.baidu.navisdk.module.navisafeguard.C5118a.b
        /* JADX INFO: renamed from: a */
        public void mo23643a(boolean z10) {
            if (z10) {
                C7411b.m39083r().m39089b("3.v.7");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$v */
    public class C7001v implements C4518b.b {
        public C7001v() {
        }

        @Override // com.baidu.navisdk.bluetooth.C4518b.b
        /* JADX INFO: renamed from: a */
        public void mo19947a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4518b.f21686h, "queryDeviceName success, name=" + str);
            }
            C7411b.m39083r().m39087a("3.r.1", "-1", null, null);
            BNavigatorLogic.this.m37085k1();
        }

        @Override // com.baidu.navisdk.bluetooth.C4518b.b
        public void onFail() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4518b.f21686h, "queryDeviceName error");
            }
            C7411b.m39083r().m39087a("3.r.1", null, null, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$x */
    public class C7003x extends AbstractC7421f<String, String> {
        public C7003x(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            String string = JarUtils.getResources().getString(C4662R.string.bluetooth_enter_tips, BNavigatorLogic.this.m37027S0());
            if (BNavigatorLogic.this.m28777c() == null) {
                return null;
            }
            TipTool.onCreateToastDialog2(BNavigatorLogic.this.m28777c(), string);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$y */
    public class C7004y extends AbstractC7421f<String, String> {
        public C7004y(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            BNavigatorLogic.this.m37025Q0();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$z */
    public class RunnableC7005z implements Runnable {
        public RunnableC7005z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BNavigatorLogic.this.f33993J = null;
            ((C5920c) BNavigatorLogic.this).f28096f.mo37345o();
        }
    }

    public BNavigatorLogic() {
        this.f28096f = new C7020j(this);
        this.f34022j0 = new C6987h0();
        this.f34035q = new C7018h(this);
        this.f33984A = (InterfaceC4705a) C4678c.m21147p().m21149a("LightRouteGuideScene");
        this.f28095e = new C5252h();
        this.f34028m0 = C4678c.m21147p().m21161k();
    }

    /* JADX INFO: renamed from: A1 */
    private void m37009A1() {
        if (this.f28095e.f25666l != 4 || this.f28097g == null) {
            return;
        }
        if (this.f33993J == null) {
            this.f33993J = new RunnableC7005z();
        }
        this.f28097g.postDelayed(this.f33993J, 600L);
        this.f28095e.f25666l = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B1 */
    public void m37011B1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "startBluetoothSetting->");
        }
        if (Build.VERSION.SDK_INT >= 31 && m37209w().checkSelfPermission(Permission.BLUETOOTH_CONNECT) != 0) {
            C7289s0.m38274b().m38276a(3008, new C6975b0(this));
        } else {
            C4665a.m20958c().m20961b().startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C1 */
    public boolean m37013C1() {
        if (!m37031W0()) {
            this.f34007X = true;
        }
        this.f33997N = BNRouteGuider.getInstance().startRouteGuide(this.f34007X, C5232a.f25538p);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("BNavigatorLogic", "startRouteGuide: mIsStartRouteGuideSuc --> " + this.f33997N);
        }
        BNRoutePlaner.getInstance().m20368q(2);
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGUgcGroupComponent").m19123a(10012).m19126a();
        }
        C5388a.m25907f().m25909a().m25923b(false);
        if (this.f33997N) {
            this.f34007X = false;
        }
        return this.f33997N;
    }

    /* JADX INFO: renamed from: D1 */
    private void m37015D1() {
        BNRouteGuider.getInstance().stopRouteGuide();
        C6524c.m32484a().m32504a(2);
        BNRoutePlaner.getInstance().m20368q(10);
    }

    /* JADX INFO: renamed from: E1 */
    private void m37017E1() {
        int i10 = C5232a.f25532j;
        if (i10 == 1 || i10 == 5) {
            Activity activityM34220c = C6784b.m34169g0().m34220c();
            if (activityM34220c == null) {
                activityM34220c = C4665a.m20958c().m20961b();
            }
            if (activityM34220c == null || this.f34034p0 == null) {
                return;
            }
            activityM34220c.getContentResolver().unregisterContentObserver(this.f34034p0);
        }
    }

    /* JADX INFO: renamed from: F1 */
    private void m37018F1() {
        C4751a.m21395a().m21399a(this.f34032o0);
    }

    /* JADX INFO: renamed from: K0 */
    private void m37019K0() {
        UsbListener.m38617b(this.f34040s0);
        UsbListener.m38616b(this.f34017h);
        BatteryStatusReceiver.m38596b(this.f34017h);
        RingModeStatusReceiver.m38612b(this.f34017h);
        try {
            this.f34017h.unregisterReceiver(this.f34050x0);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "unregisterReceiver(mNavQuitReceiver)-> e: " + e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public void m37020L0() {
        InterfaceC4740v interfaceC4740vM21160j;
        C4983a.m22812b(1);
        String strM38042a = C7261e0.m38042a(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.bnav_hp_package_name));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "Get hp_service version code = " + strM38042a + " when asyncStartNaviReally");
        }
        if (!TextUtils.isEmpty(strM38042a)) {
            JNIGuidanceControl.getInstance().setSupportHighPrecision(strM38042a);
        }
        this.f34016g0 = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22523o();
        m37172c(false);
        if (m37140N() == 3) {
            BNMapController.getInstance().setMapFuncTruckLimitInfo(InterfaceC5345a.f26142a, true);
            C5346b.m25512b().m25517a();
        }
        if (C4820j.m21708c()) {
            C7271j0.m38152d().m38199a().postDelayed(new RunnableC6977c0(this), 3000L);
        } else {
            new C6830z().m34996a("ugcvalidate");
        }
        if (m37211x().m37357f()) {
            m37058d("4");
        } else if (m37211x().m37358g()) {
            m37058d("3");
        } else {
            m37058d("1");
        }
        m37084k(true);
        InterfaceC4734o interfaceC4734o = this.f34043u;
        if (interfaceC4734o != null) {
            interfaceC4734o.mo18910b();
        }
        InterfaceC4704l interfaceC4704l = this.f34028m0;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19949C();
        }
        C5388a.m25907f().m25909a().m25918a(true);
        C5367a.m25758d(1);
        Bundle bundleM36437h = C6929b0.m36405D().m36437h();
        ProNaviStatItem.m38884L().m38901a((bundleM36437h == null || !bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime)) ? 0 : bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime), (bundleM36437h == null || !bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist)) ? 0 : bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist));
        ProNaviStatItem.m38884L().m38903b(BNSettingManager.getTTSCopyTime());
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic_", String.valueOf(c4927f.f23631f));
        }
        C7411b.m39083r().m39087a("3.1", C7411b.m39083r().m39088b(c4927f.m22480a(false), "-", SystemInfoUtil.COMMA), "0", C7411b.m39083r().m39088b(c4927f.m22491b(false), "-", SystemInfoUtil.COMMA));
        m37197q();
        BNMapController.getInstance().setSimpleModeGuide(!C7050b.m37611s());
        if (C4666b.m20982T()) {
            BNRouteNearbySearchUtils.INSTANCE.startQuery();
        }
        if (m37140N() == 3 && C4820j.m21710e() && (interfaceC4740vM21160j = C4678c.m21147p().m21160j()) != null) {
            interfaceC4740vM21160j.m21377a(C5350b.m25536f().mo25529a());
        }
        C7008c c7008c = this.f34024k0;
        if (c7008c != null) {
            c7008c.m37245b().m34510a().m36402c();
        }
        int vDRSwitchStatus = JNIGuidanceControl.getInstance().getVDRSwitchStatus(1);
        C5367a.f26240b = vDRSwitchStatus == 1;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "vdrSwitchStatustatus :" + vDRSwitchStatus);
        }
        if (TextUtils.isEmpty(C5232a.f25537o)) {
            ProNaviStatItem.m38884L().m38925s();
        }
        C6381a.m31124n().m20614k();
        if (!C4820j.m21708c()) {
            m37205u();
        }
        C6852a.m35392w();
        m37203t();
        if (C4820j.m21710e()) {
            C7402o.m39019o().m20614k();
            C5381c.m25823f().mo25814a(C4665a.m20958c().m20959a());
        }
        C6949t.m36781t().m36801g();
        C6932d.m36467f().m36472b();
        if (EnumC4802b.FUNC_DIY_SPEAK_MUSIC_MONITOR.m21675b() && !C6378a.f29433a.m31110k()) {
            C6961e.f33903f.m36932c().m36969c();
        }
        C6785a.m34254d().m34255a();
        HashMap map = new HashMap();
        map.put("j_mode", Boolean.valueOf(m37190l0()));
        map.put(SettingParams.Key.J_STYLE, Integer.valueOf(BNSettingManager.getJStyle()));
        map.put("j_call", BNSettingManager.getJCall());
        C6785a.m34254d().m34256a(map);
        C4505a.m19873a().m19879a(new C4489c("asr_e_s_enter_navi"));
        C4355a.m19359a(C4665a.m20958c().m20959a()).m19361a();
        C5367a.f26239a = BNSettingManager.isVDRMockForDebugEnabled();
        C5116a.m23632a();
        C6956a.m36902d().m36904b();
        BNMapController.getInstance().setMonitorMode(ViewOnKeyListenerC7547l.d.NaviNormal);
    }

    /* JADX INFO: renamed from: M0 */
    private void m37021M0() {
        if (Build.VERSION.SDK_INT < 31 || m37209w().checkSelfPermission(Permission.BLUETOOTH_CONNECT) == 0) {
            m37032X0();
        } else {
            C7289s0.m38274b().m38276a(3008, new C6995p());
        }
    }

    /* JADX INFO: renamed from: N0 */
    private void m37022N0() {
        boolean zM37165a0 = m37165a0();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "isEndNodeIParkType-> " + zM37165a0);
        }
        if (zM37165a0) {
            boolean zIsEnabled = BluetoothAdapter.getDefaultAdapter().isEnabled();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "isBluetoothEnable-> enable:" + zIsEnabled);
            }
            if (zIsEnabled) {
                return;
            }
            m37114y1();
        }
    }

    /* JADX INFO: renamed from: O0 */
    private void m37023O0() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE, true);
        boolean zM37609q = C7050b.m37609q();
        bundle.putBoolean(RGFSMTable.FsmParamsKey.IS_AR_NAVI, zM37609q);
        bundle.putBoolean(RGFSMTable.FsmParamsKey.IS_NEED_EXECUTE_GLASS_FMS, !zM37609q);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_PORT_LAND_SCREEN_CHANGED, bundle);
    }

    /* JADX INFO: renamed from: P0 */
    private boolean m37024P0() {
        return EnumC5120b.INSTANCE.m23666a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: Q0 */
    public void m37025Q0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "endRecordInThread");
        }
        int iM20664a = C4600d.m20641c().m20643a().m20664a(m37038a(this.f33999P, false), EnumC4608l.TRAJECTORY_FROM_NAVI);
        if (C5232a.f25532j != 2 && iM20664a == 0) {
            ?? r10 = 3;
            if (3 != this.f28095e.m24972d()) {
                r10 = 7 == this.f28095e.m24972d() ? 4 : C5232a.f25542t;
            }
            C4598b.m20635a();
            C4598b.m20636a(false, r10);
        }
        if (C7361c.m38661l().mo38646h()) {
            C6433a.m31364m().m31367a(EnumC7268i.GPS, "命名作弊");
        }
    }

    /* JADX INFO: renamed from: R0 */
    private void m37026R0() {
        try {
            RouteGuideFSM.getInstance().setFullViewByUser(false);
            String latestMap2DOr3DState = RouteGuideFSM.getInstance().getLatestMap2DOr3DState();
            if (latestMap2DOr3DState != null && latestMap2DOr3DState.equals(RGFSMTable.FsmState.North2D)) {
                BNCommSettingManager.getInstance().setMapMode(2);
            } else if (BNCommSettingManager.getInstance().getMapMode() != 3) {
                BNCommSettingManager.getInstance().setMapMode(1);
            }
        } catch (Exception e10) {
            if (EnumC7268i.PRO_NAV.m38117c()) {
                e10.printStackTrace();
                LogUtil.printException("BNavigatorLogic", e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public String m37027S0() {
        String strM19942d = C4518b.m19928i().m19942d();
        return strM19942d.length() > 30 ? strM19942d.substring(0, 30).concat("...") : strM19942d;
    }

    /* JADX INFO: renamed from: T0 */
    private int m37028T0() {
        int iMo21370c = C5369b.m25766i().mo21370c();
        int iMo21367a = C5369b.m25766i().mo21367a();
        if (iMo21370c == 1) {
            if (iMo21367a == 1) {
                return 2;
            }
            return iMo21370c;
        }
        if (iMo21370c == 2) {
            return 4;
        }
        return iMo21370c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public void m37029U0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "handleNaviPeriodEvent->");
        }
        C7418c.m39119a().mo39126c(new C6982f("handleNaviPeriodEvent", null), new C7420e(99, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public void m37030V0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "handleNaviPeriodEventInAsync->");
        }
        C4550d.m20144c().m20148a(this.f34017h, System.currentTimeMillis() / 1000);
        ProNaviStatItem.m38884L().m38923q();
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o != null) {
            voiceInterfaceImplProxyM21165o.checkSwitchDefaultVoiceForMemory();
        }
        m37172c(false);
    }

    /* JADX INFO: renamed from: W0 */
    private boolean m37031W0() {
        InterfaceC4705a interfaceC4705a = this.f33984A;
        return interfaceC4705a != null && interfaceC4705a.mo21229y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public void m37032X0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM19944f = C4518b.m19928i().m19944f();
        if (C4666b.m20979Q()) {
            BNRouteGuider.getInstance().setBlueToothStatus(zM19944f, BNSettingManager.getInt("BlueToothBlankRate", -1));
        }
        if (zM19944f) {
            C4518b.m19928i().m19934a(this.f34017h, new C7001v());
        }
        C4518b.m19928i().m19936a(new C7002w());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(C4518b.f21686h, "bluetooth onCreateView : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m37033Y0() {
        BNRouteGuider.getInstance().enableExpandmapDownload(BNCommSettingManager.getInstance().getPrefRealEnlargementNavi());
    }

    /* JADX INFO: renamed from: Z0 */
    private void m37034Z0() {
        C7365g.m38703j().m38705a(this.f34017h);
        m37193o();
    }

    /* JADX INFO: renamed from: a1 */
    private void m37047a1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "time initMapView onStart");
        }
        C6803d.m34416j().m34417a();
        this.f34031o = new C6849a(this, this);
        this.f34033p = new C6850b(this);
        C6803d.m34416j().m34418a(this.f34031o);
        BNMapController.getDynamicOverlay().addClickedListener(this.f34033p);
        C5412c.m26019a();
        C5412c.m26027b();
        C6901o.m36026h0();
        BNMapController.getInstance().setPreFinishStatus(false);
        ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
        if (mapController != null) {
            try {
                mapController.m40136m(BNCommSettingManager.getInstance().isAutoLevelMode());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        BNMapController.getInstance().setNightMode(!C7080b.m37803c());
        BNMapController.getInstance().setRedLineRender(BNCommSettingManager.getInstance().getShowCarLogoToEnd());
        BNMapController.getInstance().setCompassVisible(BNCommSettingManager.getInstance().isShowCarDirCompass());
        if (TextUtils.isEmpty(C5232a.f25537o)) {
            if (!JNIGuidanceControl.getInstance().judgeRouteInfoAllReady(JNIGuidanceControl.getInstance().getSelectRouteIdx())) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("BNavigatorLogic", "time initMapView clear route layer");
                }
                BNMapController.getInstance().clearLayer(10);
                BNMapController.getInstance().clearLayer(8);
                BNMapController.getInstance().clearLayer(35);
            }
        }
        NavMapManager.getInstance().setOverlookGestureEnable(true);
        C6378a c6378a = C6378a.f29433a;
        if (c6378a.m31110k() && !c6378a.m31108i()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNavigatorLogic", "initMapView: is icar");
            }
            BNMapController.getInstance().setICarScreenMode(2);
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("BNavigatorLogic", "time initMapView end");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m37050b(Configuration configuration, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "onConfigurationChanged4MainUiFrame changed to " + configuration.orientation + "old:" + C5255k.f25691a);
        }
        EnumC7268i enumC7268i2 = EnumC7268i.MAP;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("kpkkikkpk", "onConfigurationChanged:" + configuration.orientation);
        }
        if (m28777c() == null || m28777c().isInPictureInPictureMode()) {
            return;
        }
        if (z10 && m37152Z() && m37143Q()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "onRotationEvent changed isBackground ");
                return;
            }
            return;
        }
        int i10 = configuration.orientation;
        BNMapController.getInstance().notifyOrientation(i10 == 1);
        if (i10 != C5255k.f25691a) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "Orientation changed!");
            }
            ScreenUtil.getInstance().resetStatusBarHeight(m28777c());
            C6828x.m34987a().m35290g();
            C7411b.m39083r().mo21702a("1.6", String.valueOf(i10));
            if (i10 == 1) {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410275", "410275");
            } else {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410274", "410274");
            }
            if (i10 == 2) {
                ProNaviStatItem.m38884L().m38896E();
            } else {
                ProNaviStatItem.m38884L().m38893B();
            }
            C5255k.f25691a = i10;
            C6936g.m36525g().m36529a(true);
            boolean zM36530a = C6936g.m36525g().m36530a();
            String strM36531b = C6936g.m36525g().m36531b();
            RGUiStateFrame<?> rGUiStateFrameM28781g = m28781g();
            if (rGUiStateFrameM28781g != null) {
                C6828x.m34987a().m35230a(configuration, rGUiStateFrameM28781g.mo26133a(m28777c(), i10));
            } else if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNavigatorLogic", "onConfigurationChanged: ");
                enumC7268i.m38108a("onConfigurationChanged uiFrame is null", new Throwable());
            }
            super.m28773a(configuration, this.f28097g);
            m37023O0();
            if (zM36530a && C5044f.m23195c().f24145p.f24414a && !RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.NearbySearch) && !RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                m37138L().m37274c(false);
            }
            if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.NearbySearch) && C5415a.m26041k().m26058h()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onActionMapStatus --> ORIENTATION_CHANGE");
                }
                if (C6771d.m34097k().m34075d()) {
                    C6771d.m34097k().m34100i();
                } else if (C6769b.m34079b().m34080a().mo22758d()) {
                    C6769b.m34079b().m34080a().mo22774a();
                } else {
                    C6822r.m34746h().m34748a(C5415a.m26041k().f26417j, true);
                }
                BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), true);
            }
            if (RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(strM36531b) && !C5415a.m26041k().m26058h()) {
                C6822r.m34746h().m34760f();
            }
            C6823s.m34780f0().m34814H();
            C6815k.m34664g().m34674e();
            C6936g.m36525g().m36529a(false);
            C7023b c7023b = this.f33992I;
            if (c7023b != null) {
                c7023b.m37397a(i10);
            }
            if (z10) {
                C7411b.m39083r().mo21702a("11.0.2.1601", C6378a.f29433a.m31105g() + "");
            }
        } else {
            C6378a c6378a = C6378a.f29433a;
            c6378a.m31102e(m28777c());
            if (c6378a.m31113n()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onConfigurationChanged3: isWideScreen");
                }
                ScreenUtil.getInstance().resetStatusBarHeight(m28777c());
                C6828x.m34987a().m35216Z0();
                m37023O0();
            }
            if (c6378a.m31109j()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onConfigurationChanged4: isChangeFoldState");
                }
                if (!c6378a.m31113n()) {
                    ScreenUtil.getInstance().resetStatusBarHeight(m28777c());
                    C6828x.m34987a().m35216Z0();
                    m37023O0();
                }
                RGUiStateFrame<?> rGUiStateFrameM28781g2 = m28781g();
                if (rGUiStateFrameM28781g2 != null) {
                    rGUiStateFrameM28781g2.m28910u();
                }
                C6828x.m34987a().m35304i1();
                C6828x.m34987a().m35319l1();
            }
        }
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null && C4820j.m21710e() && C6861d0.m35544q()) {
            c5978bMo28780f.m20786j().m19141e("RGUgcComponent").m19123a(10009).m19124a((Object) this.f34005V).m19131b(this.f34006W).m19136c(Boolean.TRUE).m19126a();
        }
        if (C6936g.f33635g && c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGNearbySearchComponent").m19123a(10001).m19126a();
        }
        C4815i.m21698b().m21699a();
        if (C6771d.m34097k().m34075d()) {
            C6771d.m34097k().m34100i();
        }
        C6553f.m32663s().m32686m();
        if (C6378a.f29433a.m31113n()) {
            C7411b.m39083r().m39089b("w.s.1.1");
        }
        BNMapController.getInstance().setSimpleModeGuide(!C7050b.m37611s());
        C5053a.f24456f.m23303a().m23299b();
    }

    /* JADX INFO: renamed from: b1 */
    private void m37054b1() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(RouteGuideParams.ACTION_QUITNAVI);
        try {
            this.f34017h.registerReceiver(this.f34050x0, intentFilter);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "initNavQuitReceiver Exception -> " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    private C7413a m37057c1() {
        C7413a c7413aM39097c = C7413a.m39097c();
        c7413aM39097c.m39100b(this.f34022j0.m37223d());
        c7413aM39097c.m39100b(this.f34022j0.m37225f());
        return c7413aM39097c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public void m37062d1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "initLogic START");
        }
        C7439b.m39157a(this.f34042t0, 0);
        if (!m37031W0()) {
            C7401n.m39009d().m39014b(C6784b.m34169g0().m34220c());
            TTSPlayerControl.clearTagMap();
        }
        if (!C7369k.m38753r().f35143C) {
            C7369k.m38753r().m38770n();
        }
        m37150X();
        m37149W();
        m37146T();
        m37054b1();
        if (C4929a.m22560i().m22568a() != null) {
            C4923b c4923bM22568a = C4929a.m22560i().m22568a();
            int i10 = C5232a.f25532j;
            boolean z10 = true;
            if (i10 != 1 && i10 != 5 && i10 != 6) {
                z10 = false;
            }
            c4923bM22568a.f23568d = z10;
        }
        C5255k.f25693c = false;
        m37168b(false);
        m37147U();
        BNMapController.getInstance().notifyOrientation(C6828x.m34987a().m35163G0());
        m37208v0();
        C4815i.m21698b().m21699a();
        m37096p1();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "initLogic end");
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m37064e(int i10) {
        return i10 == 5300;
    }

    /* JADX INFO: renamed from: e1 */
    private void m37066e1() {
        int iM24974f;
        int i10;
        ArrayList<RoutePlanNode> arrayListM22519k = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22519k();
        C5252h c5252h = this.f28095e;
        if (c5252h != null) {
            iM24974f = c5252h.m24974f();
            i10 = this.f28095e.f25666l;
        } else {
            iM24974f = 0;
            i10 = 2;
        }
        C4550d.m20144c().m20150a(arrayListM22519k, C5369b.m25766i().mo21370c(), iM24974f, C5265d.m25064i().mo23481b(), i10);
        if (2 != C5232a.f25532j) {
            C4550d.m20144c().m20148a(this.f34017h, System.currentTimeMillis() / 1000);
            C4550d.m20144c().m20147a(this.f34017h, C4550d.f21790c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m37067f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "networkChange " + i10);
        }
        m37082k(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public void m37069f1() {
        RouteGuideFSM.getInstance().setInitialState(RGFSMTable.FsmState.SimpleGuide);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m37071g(int i10) {
        if (i10 == 1) {
            m37088l1();
        } else {
            m37090m1();
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m37072g1() {
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (voiceMode == 2 || voiceMode == 3) {
            C6929b0.m36405D().f33556q = true;
            return;
        }
        if (C6784b.m34169g0().m34220c() != null && C7258d.m38023c(C6784b.m34169g0().m34220c()) <= 0) {
            C6929b0.m36405D().f33556q = true;
        } else if (C7258d.m38027d()) {
            C6929b0.m36405D().f33556q = true;
        } else {
            C6929b0.m36405D().f33556q = false;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m37074h(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "quitNaviUI destPage:" + i10);
        }
        C5388a.m25907f().m25910a(EnumC4608l.TRAJECTORY_FROM_NAVI, EnumC4607k.END_RECORD_REASON_OTHER);
        if (RouteGuideParams.getRouteGuideMode() == 1) {
            m37076i(2);
        }
        C7008c c7008c = this.f34024k0;
        C6732a c6732aM37242a = c7008c != null ? c7008c.m37242a(false) : null;
        if (c6732aM37242a != null) {
            c6732aM37242a.mo21340a();
        }
        f33983z0 = false;
        m37172c(true);
        if (BNRouteGuider.getInstance().getRemainDist() < 200) {
            C4550d.m20144c().m20147a(this.f34017h, C4550d.f21792e);
        } else {
            C4550d.m20144c().m20147a(this.f34017h, C4550d.f21791d);
        }
        m37094o1();
        C5206a.m24655b().m24662a();
        C7413a c7413a = this.f34051y;
        if (c7413a != null) {
            c7413a.m39098a();
            this.f34051y = null;
        }
        C5367a.m25758d(0);
        C4338e.m19198E().m19233a(true);
        C6741d.m33915k().m33933i();
        if (!C4820j.m21710e() && m37031W0()) {
            BNRouteGuider.getInstance().naviSwitchingCalcRoute(1);
        }
        m37015D1();
        InterfaceC4704l interfaceC4704l = this.f34028m0;
        if (interfaceC4704l != null) {
            interfaceC4704l.mo19966a();
        }
        InterfaceC4734o interfaceC4734o = this.f34043u;
        if (interfaceC4734o != null) {
            interfaceC4734o.mo18907a();
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37229j(), false);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37228i(), false);
        C7546k.m39997d().m40000c();
        C7546k.m39997d().m39999b();
        BNMapController.getDynamicOverlay().hideAll(1005);
        C7439b.m39159b(this.f34042t0);
        BNRoutePlaner.getInstance().m20490b(this.f34035q);
        this.f34035q.clearMsg();
        C7271j0.m38152d().m38204b(this.f34038r0);
        C7271j0.m38152d().m38200a(501);
        C7271j0.m38152d().m38200a(502);
        C7271j0.m38152d().m38200a(503);
        C7271j0.m38152d().m38200a(504);
        C7271j0.m38152d().m38200a(505);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37224e(), false);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37230k(), false);
        InterfaceC4733n interfaceC4733n = this.f34047w;
        if (interfaceC4733n != null) {
            interfaceC4733n.onDestroy();
        }
        ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
        if (mapController != null) {
            mapController.m40024H();
        }
        DialogC6474h.m31629j();
        C6828x.m34987a().m35213Y();
        C6823s.m34780f0().m34927l();
        try {
            C6823s.m34780f0().m34862a(false, false, false);
        } catch (Throwable unused) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("BNavigatorLogic", "quitNaviUI: RGNotificationController hideAllView exception");
                C3552j.m15396a("quitNaviUI: RGNotificationController hideAllView exception");
                return;
            }
        }
        if (C5415a.m26041k().m26058h()) {
            C6822r.m34746h().m34760f();
        }
        C5231f.m24805o().mo24781a();
        BNPowerSaver.getInstance().m20127c();
        if (BNCommSettingManager.getInstance().getBluetoothChannelMode() != 0) {
            C4518b.m19928i().m19932a(0);
        }
        C7258d.f34682i = false;
        C4929a.m22560i().m22571a(C6784b.m34169g0().m34220c(), 1, false);
        C4929a.m22560i().f23673n = false;
        C6807h.m34492i().m34502e();
        C6828x.m34987a().m35246a1();
        C6823s.m34780f0().m34908d0();
        C7365g.m38703j().m38714i();
        if (C4820j.m21710e()) {
            C5381c.m25823f().mo25813a();
        }
        m37118A0();
        C6847j c6847j = this.f33985B;
        if (c6847j != null) {
            c6847j.m35097c();
            this.f33985B = null;
        }
        BNRouteGuider.getInstance().setGuideEndType(0);
        m37104t1();
        if (C4820j.m21710e()) {
            boolean zM20751a = C4623e.f22099f.m20753a().m20751a();
            BNRouteGuider.getInstance().setJMode(false, zM20751a, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
            C7411b.m39083r().m39087a("31.0.16.1614", "0", zM20751a ? "1" : "0", BNSettingManager.getJCall());
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("BNavigatorLogic", "quitNaviUI END:");
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m37075h1() {
        this.f34024k0 = new C7008c();
    }

    /* JADX INFO: renamed from: i1 */
    private boolean m37078i1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f34052y0 < 2000) {
            this.f34052y0 = jCurrentTimeMillis;
            return true;
        }
        this.f34052y0 = jCurrentTimeMillis;
        return false;
    }

    /* JADX INFO: renamed from: j */
    private void m37079j(int i10) {
        if (i10 == 2) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20961b(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_voice_mode_switch_on_text));
        } else if (i10 == 3) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20961b(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_voice_mode_switch_off_play_warning_text));
        }
    }

    /* JADX INFO: renamed from: j1 */
    private boolean m37081j1() {
        C4330h c4330hM19126a;
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f == null || (c4330hM19126a = c5978bMo28780f.m20786j().m19141e("RGUgcGroupComponent").m19123a(10001).m19126a()) == null) {
            return false;
        }
        return c4330hM19126a.m19162a("resultA", false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000d A[PHI: r1
      0x000d: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:5:0x0005, B:8:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: k */
    private void m37082k(int i10) {
        int i11 = 0;
        if (i10 != 0) {
            int i12 = 2;
            if (i10 == 1) {
                i11 = i12;
            } else if (i10 != 2) {
                i12 = 3;
                if (i10 == 3) {
                    i11 = i12;
                }
            } else {
                i11 = 1;
            }
        }
        C7411b.m39083r().m39087a("3.n.1", "1", String.valueOf(i11), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m37085k1() {
        C7418c.m39119a().mo18732a((AbstractC7421f) new C7003x("", null), new C7420e(99, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m37087l(boolean z10) {
        if (!C5044f.m23195c().f24119c.f24255C) {
            BNInflaterFactory.getInstance().updateStyle(z10);
            BNMapController.getInstance().setNightMode(!z10);
            C4666b.m21006a(m28777c().getWindow(), z10);
            C6828x.m34987a().m35292g(z10);
            m28774a(z10);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "onDayNightChanged isDay:" + z10 + ", tmpIsDay :" + C7080b.m37800b());
        }
    }

    /* JADX INFO: renamed from: l1 */
    private void m37088l1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onConnectedToNotConnected --> 网络断开！！！");
        }
        C4667c.m21096b().m21099a(18, 14);
        C6823s.m34780f0().m34827X();
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGSettingPageComponent").m19123a(10007).m19124a(Boolean.FALSE).m19126a();
        }
    }

    /* JADX INFO: renamed from: m1 */
    private void m37090m1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onNotConnectedToConnected --> 网络恢复！！！");
        }
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGSettingPageComponent").m19123a(10007).m19124a(Boolean.TRUE).m19126a();
        }
        C6823s.m34780f0().m34810D();
        C4667c.m21096b().m21099a(17, 14);
        int prefRoutPlanMode = BNCommSettingManager.getInstance().getPrefRoutPlanMode();
        if (prefRoutPlanMode == 0 || prefRoutPlanMode == 2) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "onNotConnectedToConnected --> 完全离线或者离线算路优先不会在网络恢复时转在线！！！");
                return;
            }
            return;
        }
        if (C6823s.m34780f0().m34930m(110) || this.f34022j0 == null || !BNRoutePlaner.getInstance().m20332B()) {
            return;
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37227h(), true);
        this.f33989F = 2;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onNotConnectedToConnected --> 恢复网络，开始自动重算!!!");
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试toast: 恢复网络，开始第" + (3 - this.f33989F) + "次重算!!!");
        }
        BNRouteGuider.getInstance().calcOtherRoute(4);
        C7418c.m39119a().mo39124a(this.f34022j0.m37227h(), new C7420e(2, 0), 60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public void m37092n1() {
        C6823s.m34780f0().m34916f(146);
        m37204t0();
    }

    /* JADX INFO: renamed from: o1 */
    private void m37094o1() {
        C5252h c5252h = this.f28095e;
        if (c5252h == null || !c5252h.m24982n()) {
            return;
        }
        Bundle bundle = new Bundle();
        boolean routeDrivingInfo = BNRouteGuider.getInstance().getRouteDrivingInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "refreshNeRemainMileage: " + routeDrivingInfo + SystemInfoUtil.COMMA + bundle);
        }
        long j10 = 0;
        if (bundle.containsKey("distance")) {
            long j11 = bundle.getLong("distance", -1L);
            if (j11 >= 0) {
                j10 = (int) j11;
            }
        }
        if (j10 >= 1000) {
            BNSettingManager.setNewEnergyRemainMileage(C5276a.m25105b().m25115b(m37140N()).m25069a().f25750h);
        }
    }

    /* JADX INFO: renamed from: p1 */
    private void m37096p1() {
        UsbListener.m38614a(this.f34017h);
        UsbListener.m38615a(this.f34040s0);
        BatteryStatusReceiver.m38595a(this.f34017h);
        RingModeStatusReceiver.m38611a(this.f34017h);
    }

    /* JADX INFO: renamed from: q1 */
    private void m37098q1() {
        BNMapController.getInstance().setCarLogoOffsetXY(0, 0, false);
    }

    /* JADX INFO: renamed from: r1 */
    private void m37100r1() {
        String strM20340a = BNRoutePlaner.getInstance().m20340a("", "");
        C7409u.m39052u().m39059c(strM20340a);
        ProNaviStatItem.m38884L().m38909d(strM20340a);
        C7411b.m39083r().m39092d(strM20340a);
    }

    /* JADX INFO: renamed from: s1 */
    private void m37102s1() {
        C6929b0.m36405D().m36457z();
        C6936g.m36525g().m36535e();
        C5254j.m24998g().m25010e();
        C6851a.m35113X1().m35299h1();
        C5416b.m26061p().m26090o();
        C5415a.m26041k().m26059i();
        C6942m.m36610w().m36642u();
        C7006a c7006a = this.f34053z;
        if (c7006a != null) {
            c7006a.m37234b();
            this.f34053z = null;
        }
        C6941l.m36597f().m36608e();
        C6939j.m36577e().m36582d();
    }

    /* JADX INFO: renamed from: t1 */
    private void m37104t1() {
        if (this.f34031o != null) {
            C6803d.m34416j().m34423b(this.f34031o);
            this.f34031o = null;
        }
        if (this.f34033p != null) {
            BNMapController.getDynamicOverlay().removeClickedListener(this.f34033p);
            this.f34033p = null;
        }
        BNMapController.getInstance().setPreFinishStatus(false);
    }

    /* JADX INFO: renamed from: u1 */
    private void m37106u1() {
        VDeviceAPI.setScreenAlwaysOn(false);
    }

    /* JADX INFO: renamed from: v1 */
    private void m37108v1() {
        if (C6784b.m34169g0().m34245v().m29109b0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoice", "hud show, not restore");
                return;
            }
            return;
        }
        if (!C4666b.m21040c0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("XDVoice", "stack not empty, not restore");
                return;
            }
            return;
        }
        if (m37081j1()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("XDVoice", "ugc report is visibility, not restore");
                return;
            }
            return;
        }
        if (!C6815k.m34664g().m34672c(1009)) {
            C6741d.m33915k().m33932h();
            return;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("XDVoice", "plate setting is visibility, not restore");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public void m37110w1() {
        Handler handler = this.f34040s0;
        if (handler != null) {
            handler.removeMessages(10971);
            this.f34040s0.sendEmptyMessageDelayed(10971, 60000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public boolean m37112x1() {
        if (this.f34040s0 == null || !C5232a.f25536n || !C5256l.m25012f().m25016c() || BNRoutePlaner.getInstance().m20494d() == 22 || m37031W0()) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e("BNavigatorLogic", "shouldShowStartAnimation true");
        return true;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ int m37113y(BNavigatorLogic bNavigatorLogic) {
        int i10 = bNavigatorLogic.f33989F;
        bNavigatorLogic.f33989F = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: y1 */
    private void m37114y1() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "showOpenBluetoothNotification->");
        }
        if (C6823s.m34780f0().m34878b(129)) {
            C6828x.m34987a().m35285f(129).m36311o(100).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_indoor_park_bluetooth_icon)).m36277a("终点支持蓝牙定位停车场导航，是否现在开启蓝牙?").m36303k(2).m36290e(20000).m36298h(false).m36314p(false).m36287c("去设置").m36283b("知道了").m36276a(new C6973a0()).mo23955g();
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "showOpenBluetoothNotification allowOperableNotificationShow return false!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1 */
    public void m37116z1() {
        C6828x.m34987a().m35285f(146).m36277a("该地区暂不支持导航").m36282b((CharSequence) "即将退出导航").m36311o(300).m36300i(true).m36298h(true).m36290e(5000).m36287c("退出导航").m36302j(false).m36294f(true).m36276a(new C6978d()).m36272a(new ViewOnClickListenerC6976c()).m36274a(new C6974b()).mo23955g();
    }

    /* JADX INFO: renamed from: A0 */
    public void m37118A0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "resetNaviData");
        }
        this.f34011b0 = false;
        m37102s1();
        C5118a.m23639c().m23642b();
    }

    /* JADX INFO: renamed from: B */
    public C7006a m37119B() {
        if (this.f34053z == null) {
            this.f34053z = new C7006a();
        }
        return this.f34053z;
    }

    /* JADX INFO: renamed from: B0 */
    public void m37120B0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "resetWithReCalcRoute");
        }
        C6929b0.f33534B = true;
    }

    /* JADX INFO: renamed from: C0 */
    public void m37122C0() {
        C4547a.getInstance().addObserver(this.f34048w0);
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m37124D0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "time startNaviReally onStart");
        }
        this.f34012c0 = true;
        this.f33990G = System.currentTimeMillis();
        if (C4935d.m22596s() != null) {
            C4935d.m22596s().m22599a(0, 2);
        }
        C6929b0.f33534B = true;
        if (!m37031W0()) {
            C5255k.f25694d = false;
            C5255k.f25695e = false;
        }
        this.f34040s0.removeMessages(10931);
        this.f34040s0.sendEmptyMessageDelayed(10931, 30000L);
        if (!C4820j.m21708c()) {
            this.f34040s0.removeMessages(10961);
            this.f34040s0.sendEmptyMessageDelayed(10961, 10000L);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "sendNaviPeriodMsg->");
        }
        m37110w1();
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19125a("RGHUDComponent", "RGScaleLogoComponent").m19123a(1000001).m19126a();
        }
        C6828x.m34987a().m35271d();
        C6828x.m34987a().m35321m(0);
        m37079j(BNCommSettingManager.getInstance().getVoiceMode());
        mo28778d().m20786j().m19141e("BNRoadConditionService").m19123a(1).m19126a();
        C6955z.m36896d();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGEnterTipsComponent").m19123a(10001).m19126a();
        }
        if (C4678c.m21147p().m21165o() != null) {
            this.f33994K.m34988a();
        }
        m37201s();
        m37122C0();
        if (!C4820j.m21708c()) {
            BNPowerSaver.getInstance().m20125a(C6784b.m34169g0().m34220c());
            if (BNCommSettingManager.getInstance().getPowerSaveMode() != 2) {
                C5231f.m24805o().mo24784c();
            }
        }
        if (this.f33985B == null) {
            this.f33985B = new C6847j(mo28780f());
        }
        if (!m37151Y()) {
            this.f33985B.m35096b();
        }
        C6799c.m34298f().m34301a(false);
        C7271j0.m38152d().m38205b(505);
        if (this.f28095e.m24981m()) {
            m37076i(1);
        }
        C5205b.m24640d().m24649c("sdk_routeguide_start_nav_really");
        return true;
    }

    /* JADX INFO: renamed from: E */
    public InterfaceC4724i m37125E() {
        if (this.f34045v == null) {
            synchronized (this) {
                try {
                    if (this.f34045v == null) {
                        this.f34045v = new C7012b(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f34045v;
    }

    /* JADX INFO: renamed from: E0 */
    public void m37126E0() {
        C6987h0 c6987h0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "stopCarLocCountDown()");
        }
        if (this.f34040s0 == null || (c6987h0 = this.f34022j0) == null || c6987h0.m37221b() == null) {
            return;
        }
        try {
            this.f34040s0.removeCallbacks(this.f34022j0.m37221b());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: F */
    public InterfaceC4718f m37127F() {
        if (this.f34049x == null) {
            synchronized (this) {
                try {
                    if (this.f34049x == null) {
                        this.f34049x = new C7011a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f34049x;
    }

    /* JADX INFO: renamed from: F0 */
    public void m37128F0() {
        C4547a.getInstance().deleteObserver(this.f34048w0);
    }

    /* JADX INFO: renamed from: G */
    public C5252h m37129G() {
        return this.f28095e;
    }

    /* JADX INFO: renamed from: G0 */
    public void m37130G0() {
    }

    /* JADX INFO: renamed from: H */
    public C7023b m37131H() {
        return this.f33992I;
    }

    /* JADX INFO: renamed from: H0 */
    public void m37132H0() {
        try {
            BNRouteGuider.getInstance().setGpsStatusListener(null);
            BNRouteGuider.getInstance().setOnRGInfoListener(null);
            BNRouteGuider.getInstance().setRGSubStatusListener(null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: I */
    public InterfaceC7030a m37133I() {
        return this.f28096f;
    }

    /* JADX INFO: renamed from: I0 */
    public void m37134I0() {
    }

    /* JADX INFO: renamed from: J */
    public int m37135J() {
        return this.f28095e.m24972d();
    }

    /* JADX INFO: renamed from: J0 */
    public void m37136J0() {
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (voiceMode == 3) {
            C6961e.f33903f.m36930b(voiceMode);
            return;
        }
        if (voiceMode == 2) {
            C6961e.f33903f.m36930b(voiceMode);
            return;
        }
        C6961e c6961e = C6961e.f33903f;
        int iMo21175b = c6961e.mo21175b();
        if (iMo21175b == 6) {
            c6961e.m36929a(iMo21175b, BNCommSettingManager.getInstance().getDiyCustomModeValue());
        } else {
            c6961e.m36930b(iMo21175b);
        }
    }

    /* JADX INFO: renamed from: K */
    public int m37137K() {
        return C5369b.m25766i().mo21367a();
    }

    /* JADX INFO: renamed from: L */
    public C7014d m37138L() {
        if (this.f34047w == null) {
            synchronized (this) {
                try {
                    if (this.f34047w == null) {
                        this.f34047w = new C7014d(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (C7014d) this.f34047w;
    }

    /* JADX INFO: renamed from: M */
    public int m37139M() {
        C5615x c5615x;
        int mapMode = BNCommSettingManager.getInstance().getMapMode();
        C5978b c5978bMo28780f = mo28780f();
        return (c5978bMo28780f == null || (c5615x = (C5615x) c5978bMo28780f.mo25969c(C5615x.class)) == null) ? mapMode : c5615x.m27374e();
    }

    /* JADX INFO: renamed from: N */
    public int m37140N() {
        return C5369b.m25766i().mo21370c();
    }

    /* JADX INFO: renamed from: O */
    public C6829y m37141O() {
        return this.f33994K;
    }

    /* JADX INFO: renamed from: P */
    public void m37142P() {
        C6938i.m36542u().m36576t();
        C6828x.m34987a().m35279e();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m37143Q() {
        return this.f34009Z;
    }

    /* JADX INFO: renamed from: R */
    public boolean m37144R() {
        return this.f34008Y;
    }

    /* JADX INFO: renamed from: S */
    public void m37145S() {
        C5256l.m25012f().f25699b = false;
        C6851a.m35113X1().m35282e(true);
        BNMapController.getInstance().recoveryHighLightRoute();
    }

    /* JADX INFO: renamed from: T */
    public void m37146T() {
        int i10 = C5232a.f25532j;
        if ((i10 == 1 || i10 == 5) && C6784b.m34169g0().m34220c() != null) {
            if (this.f34034p0 == null) {
                this.f34034p0 = new C6991l(new HandlerC6989j(this));
            }
            Uri uriFor = Settings.Secure.getUriFor("location_providers_allowed");
            if (uriFor == null || C6784b.m34169g0().m34220c().getContentResolver() == null) {
                return;
            }
            try {
                C6784b.m34169g0().m34220c().getContentResolver().registerContentObserver(uriFor, false, this.f34034p0);
            } catch (Exception unused) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "registerContentObserver Exception");
                }
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public void m37147U() {
    }

    /* JADX INFO: renamed from: V */
    public void m37148V() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "time initOnBGThread onStart");
        }
        C7396i.f35451a = SystemClock.elapsedRealtime();
        BNSettingManager.setQuitForExceptionInNaviMode(true);
        if (EnumC4802b.FUNC_BLUETOOTH_SOUND.m21675b()) {
            C4518b.m19928i().m19943e();
            int bluetoothChannelMode = BNCommSettingManager.getInstance().getBluetoothChannelMode();
            if (bluetoothChannelMode != 0) {
                C4518b.m19928i().m19932a(bluetoothChannelMode);
            }
            if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
                m37021M0();
            }
        }
        BNRoutePlaner.getInstance().m20344a(new C6994o());
        BNRouteGuider.getInstance().setNaviMode(1);
        BNMapController.getInstance().showTrafficMap(BNCommSettingManager.getInstance().isRoadCondOnOrOff(), false);
        m37072g1();
        C6458t.m31491c();
        m37066e1();
        m37100r1();
        ProNaviStatItem.m38884L().m38913f(C5232a.f25538p);
        if (this.f28095e.m24973e() == 7) {
            ProNaviStatItem.m38884L().m20604c(5);
        } else {
            ProNaviStatItem.m38884L().m20604c(0);
        }
        ProNaviStatItem.m38884L().m20602b(C6378a.f29433a.m31110k());
        C7282p.m38198d().m38205b(100);
        C7411b.m39083r().m39087a("3.1.1", String.valueOf(C7257c0.m38012a(this.f34017h)), null, null);
        if (C5232a.f25532j == 2) {
            BNRouteGuider.getInstance().updateInstantConfigParams(true, C5256l.f25696h, 1);
        }
        if (m37031W0()) {
            ProNaviStatItem.m38884L().m38919l(8);
        } else {
            C6565g.m32780b().m32781a();
            ProNaviStatItem.m38884L().m38919l(2 == C5232a.f25532j ? 9 : 1);
        }
        m37033Y0();
        if (2 == C5232a.f25532j) {
            BNMapController.getInstance().setAnimationGlobalSwitch(true);
        }
        C7282p.m38198d().m38205b(30);
        RGScreenStatusReceiver.m38610a(this.f34017h);
        C6944o.m36715e().m36719a(false);
        m37034Z0();
        if (C5032a.m23099b().m23110b("set_rgc_cen_freq", true)) {
            if (m37151Y()) {
                C4666b.m21070i(2);
            } else {
                C4666b.m21070i(1);
            }
        }
        C7037a.m37529b().mo37533a(this.f34017h, EnumC4802b.FUNC_SUPPORT_TTS_VOLUME_INCREASE.m21675b());
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "time initOnBGThread onStart end");
        }
    }

    /* JADX INFO: renamed from: W */
    public void m37149W() {
        int i10 = C5232a.f25532j;
        if (i10 == 1 || i10 == 5) {
            BNRouteGuider.getInstance().setLocateMode(1);
        } else if (i10 == 2) {
            BNRouteGuider.getInstance().setLocateMode(2);
        }
        m37136J0();
        C7050b.m37614v();
        BNRouteGuider.getInstance().setHdLaneMapScreenMode(BNCommSettingManager.getInstance().getUserSetMultiMapState(RGMultiMapStateService.f27926y.m28512a(C6378a.f29433a.m31110k(), m28777c())));
        boolean z10 = C7050b.m37609q() || this.f28095e.m24976h();
        C7050b.m37597e(z10);
        C7050b.m37592c(z10);
        BNRoutePlaner.getInstance().m20481a(this.f34035q, true);
    }

    /* JADX INFO: renamed from: X */
    public void m37150X() {
        C4820j.m21710e();
        this.f34041t = new C7016f(this);
        this.f34037r = new C7017g(this);
        this.f34039s = new C7019i(this);
        BNRouteGuider.getInstance().setGpsStatusListener(this.f34041t);
        BNRouteGuider.getInstance().setOnRGInfoListener(this.f34037r);
        BNRouteGuider.getInstance().setRGSubStatusListener(this.f34039s);
        RGUiStateFrame<?> rGUiStateFrameM28781g = m28781g();
        if (rGUiStateFrameM28781g != null) {
            BNRouteGuider.getInstance().setMessageDispatcher(((C5428c) rGUiStateFrameM28781g.mo26138d()).m26203s());
            BNRouteGuider.getInstance().setRGNaviSubStatus(rGUiStateFrameM28781g);
        }
    }

    /* JADX INFO: renamed from: Y */
    public boolean m37151Y() {
        return C5232a.f25532j == 2;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m37152Z() {
        return this.f34025l;
    }

    /* JADX INFO: renamed from: a */
    public void m37164a(boolean z10, int i10) {
        String strM37037a;
        String strM37807g;
        int i11;
        String strM37807g2;
        String strM37807g3;
        RGRoutePlanFunc rGRoutePlanFunc;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        String name = "";
        RoutePlanNode routePlanNodeM28256u = null;
        switch (C6929b0.f33537E) {
            case 1:
                if (z10) {
                    strM37037a = C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_success);
                } else {
                    m37024P0();
                    strM37037a = m37037a(C4662R.string.nsdk_string_rg_add_via_fail, i10);
                }
                if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20020n0() != null) {
                    InterfaceC4704l.b bVarMo20020n0 = interfaceC4704lM21161k.mo20020n0();
                    if (z10) {
                        bVarMo20020n0.mo18914a(1, null, -1);
                    } else {
                        bVarMo20020n0.mo18915b(1, null, -1);
                    }
                }
                C6823s.m34780f0().m34854a(strM37037a, z10);
                if (C5415a.m26041k().m26056f() == 1) {
                    if (!TextUtils.isEmpty(C4338e.m19198E().m19234b(z10))) {
                        C4338e.m19198E().m19236b(C4980b.m22794a(C4338e.m19198E().m19234b(z10), true));
                    } else {
                        C4978h.m22787b(C6773f.m34113d().m22730a(z10));
                    }
                }
                break;
            case 2:
            case 4:
            case 7:
            case 12:
            default:
                if (!z10) {
                    C6823s.m34780f0().m34854a(m37037a(C4662R.string.nsdk_string_rg_route_plan_fail, i10), false);
                } else if (BNCommSettingManager.getInstance().getPrefRoutPlanMode() == 2) {
                    C4587d c4587dM20500g = BNRoutePlaner.getInstance().m20500g();
                    if (c4587dM20500g != null && c4587dM20500g.m20453i()) {
                        C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_route_plan_succeed_tips), true);
                    } else if (!BNRoutePlaner.getInstance().m20332B()) {
                        C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_to_online_succeed_tips), true);
                    }
                } else if (C6929b0.f33534B && C6823s.m34780f0().m34921h() != 1) {
                    C6823s.m34780f0().m34825V();
                    C6929b0.f33534B = false;
                }
                break;
            case 3:
                C6823s.m34780f0().m34854a(z10 ? m37211x().m37356e() ? C7080b.m37807g(C4662R.string.nsdk_string_rg_car_limit_open) : C7080b.m37807g(C4662R.string.nsdk_string_rg_car_limit_close) : m37037a(C4662R.string.nsdk_string_rg_route_plan_fail, i10), z10);
                C6929b0.f33534B = false;
                break;
            case 5:
                if (z10) {
                    C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_success, C6771d.m34097k().m34070b()), true);
                } else {
                    C6823s.m34780f0().m34854a(m37064e(i10) ? C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip) : m37059d(i10) ? C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip) : JarUtils.getResources().getString(C4662R.string.asr_rg_error_planing_select_route, C6771d.m34097k().m34070b()), false);
                }
                if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20020n0() != null) {
                    InterfaceC4704l.b bVarMo20020n1 = interfaceC4704lM21161k.mo20020n0();
                    if (!z10) {
                        bVarMo20020n1.mo18915b(10, null, -1);
                    } else {
                        bVarMo20020n1.mo18914a(10, null, -1);
                    }
                }
                break;
            case 6:
                String strM37807g4 = z10 ? C7080b.m37807g(C4662R.string.nsdk_string_rg_del_via_success) : m37037a(C4662R.string.nsdk_string_rg_del_via_fail, i10);
                if (C4970d.m22767a()) {
                    C4970d.m22768b(false);
                    C4970d.m22766a(z10);
                }
                if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20020n0() != null) {
                    InterfaceC4704l.b bVarMo20020n2 = interfaceC4704lM21161k.mo20020n0();
                    EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
                    RoutePlanNode routePlanNodeM23673c = enumC5120b.m23673c();
                    int iM23677d = enumC5120b.m23677d();
                    if (z10) {
                        bVarMo20020n2.mo18914a(6, routePlanNodeM23673c, iM23677d);
                    } else {
                        bVarMo20020n2.mo18915b(6, routePlanNodeM23673c, iM23677d);
                    }
                }
                EnumC5120b.INSTANCE.m23682g();
                C6823s.m34780f0().m34854a(strM37807g4, z10);
                break;
            case 8:
                if (z10) {
                    strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_success);
                } else {
                    m37024P0();
                    strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_fail);
                }
                C6823s.m34780f0().m34854a(strM37807g, z10);
                if (!z10) {
                    C6769b.m34079b().m34080a().mo22752b();
                } else {
                    C6769b.m34079b().m34080a().mo22755c();
                }
                break;
            case 9:
                if (!z10) {
                    C6823s.m34780f0().m34854a(m37037a(C4662R.string.nsdk_string_rg_add_restore_dest_fail_text, i10), false);
                } else {
                    C4587d c4587dM20500g2 = BNRoutePlaner.getInstance().m20500g();
                    if (c4587dM20500g2 != null && c4587dM20500g2.m20449e() != null && c4587dM20500g2.m20449e().f21869b != null && !TextUtils.isEmpty(c4587dM20500g2.m20449e().f21869b.mName)) {
                        name = c4587dM20500g2.m20449e().f21869b.mName;
                    }
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("BNavigatorLogic", "TYPE_AVOID_POOR_DEST,dest:" + name);
                    }
                    if (!TextUtils.isEmpty(name)) {
                        C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_add_restore_dest_success_text, name), true);
                    }
                }
                break;
            case 10:
                if (!z10) {
                    C6823s.m34780f0().m34854a(m37037a(C4662R.string.nsdk_string_rg_route_plan_fail, i10), false);
                } else {
                    C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_sdk_change_route_success), true);
                }
                break;
            case 11:
                if (z10) {
                    i11 = C4662R.string.nsdk_road_cond_refresh_succ;
                    C7411b.m39083r().m39087a("3.6.2.1", "1", null, null);
                } else {
                    i11 = C4662R.string.nsdk_road_cond_refresh_fail;
                    C7411b.m39083r().m39087a("3.6.2.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                }
                C6823s.m34780f0().m34855a(JarUtils.getResources().getString(i11), z10, 5000);
                break;
            case 13:
                if (z10) {
                    strM37807g2 = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_success, C6773f.m34113d().m22728a());
                    C6806g c6806g = C6806g.f32247a;
                    c6806g.m34473a();
                    c6806g.m34482b((RoutePlanNode) null);
                } else if (m37064e(i10)) {
                    strM37807g2 = C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip);
                } else {
                    strM37807g2 = m37059d(i10) ? C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip) : JarUtils.getResources().getString(C4662R.string.asr_rg_error_planing_select_route, C6773f.m34113d().m22728a());
                }
                C6823s.m34780f0().m34854a(strM37807g2, z10);
                if (C5415a.m26041k().m26056f() == 1) {
                    if (!TextUtils.isEmpty(C4338e.m19198E().m19234b(z10))) {
                        C4338e.m19198E().m19236b(C4980b.m22794a(C4338e.m19198E().m19234b(z10), true));
                    } else {
                        C4978h.m22787b(C6773f.m34113d().m22730a(z10));
                    }
                }
                break;
            case 14:
            case 16:
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                    routePlanNodeM28256u = rGRoutePlanFunc.m28256u();
                }
                name = routePlanNodeM28256u != null ? routePlanNodeM28256u.getName() : "";
                if (z10) {
                    strM37807g3 = TextUtils.isEmpty(name) ? C7080b.m37807g(C4662R.string.nsdk_string_rg_sdk_change_route_success) : C6929b0.f33537E == 16 ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_parking_success, name) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_success, name);
                } else if (m37064e(i10)) {
                    strM37807g3 = C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip);
                } else if (m37059d(i10)) {
                    strM37807g3 = C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip);
                } else {
                    strM37807g3 = TextUtils.isEmpty(name) ? C7080b.m37807g(C4662R.string.nsdk_string_rg_route_plan_fail) : JarUtils.getResources().getString(C4662R.string.asr_rg_error_planing_select_route, name);
                }
                C6823s.m34780f0().m34854a(strM37807g3, z10);
                break;
            case 15:
                C6823s.m34780f0().m34916f(140);
                if (!z10) {
                    C4338e.m19198E().m19229a("算路失败");
                } else {
                    C4338e.m19198E().m19229a(C7050b.m37591c(5));
                }
                break;
            case 17:
            case 18:
            case 19:
                break;
        }
        if (z10) {
            C6823s.m34780f0().m34920g(3, C5232a.f25538p == 9);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m37165a0() {
        RoutePlanNode routePlanNodeM22508g;
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null || (routePlanNodeM22508g = c4927f.m22508g()) == null) {
            return false;
        }
        return C7270j.m38150c(routePlanNodeM22508g.getParkType());
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m37169b0() {
        return this.f28095e.m24977i();
    }

    /* JADX INFO: renamed from: c */
    public void m37172c(boolean z10) {
        if (C4820j.m21710e()) {
            if (C5369b.m25766i().mo21370c() != 1) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("sendParamsToDuHelper, not car");
                    return;
                }
                return;
            }
            if (C5232a.f25532j == 2) {
                EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_GUIDE;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38121e("sendParamsToDuHelper, is demo");
                    return;
                }
                return;
            }
            try {
                Bundle bundle = new Bundle();
                JSONObject jSONObject = new JSONObject();
                C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
                RoutePlanNode routePlanNode = this.f34016g0;
                if (routePlanNode != null) {
                    jSONObject.put("start_pt", m37039a(routePlanNode));
                }
                if (c4927f.m22508g() != null) {
                    jSONObject.put("end_pt", m37039a(c4927f.m22508g()));
                }
                ArrayList<C5119a> arrayListM23679e = EnumC5120b.INSTANCE.m23679e();
                if (arrayListM23679e.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i10 = 0; i10 < arrayListM23679e.size(); i10++) {
                        jSONArray.put(m37039a(arrayListM23679e.get(i10)));
                    }
                    jSONObject.put("way_pt", jSONArray);
                }
                jSONObject.put("is_arrival", C5388a.m25907f().m25909a().m25933j() ? 1 : 0);
                jSONObject.put("is_closed", z10 ? 1 : 0);
                jSONObject.put("remaining_dis", C6929b0.m36405D().m36439i());
                String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
                if (C7283p0.m38228d(currentUUID)) {
                    jSONObject.put("travelled_dis", 0);
                } else {
                    jSONObject.put("travelled_dis", JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID));
                }
                C4906l c4906lM38704a = C7365g.m38703j().m38704a();
                if (c4906lM38704a != null) {
                    jSONObject.put("cur_loc", C7286r.m38263c(c4906lM38704a.f23359b, c4906lM38704a.f23358a));
                }
                jSONObject.put("cur_tm", (int) (System.currentTimeMillis() / 1000));
                jSONObject.put("navi_type", m37028T0());
                EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_GUIDE;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38121e("sendParamsToDuHelper " + jSONObject);
                }
                bundle.putString("ai_cardata", jSONObject.toString());
                C4666b.m21054f(bundle);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m37173c0() {
        return this.f28095e.m24979k();
    }

    /* JADX INFO: renamed from: d */
    public boolean m37175d(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "time naviStarted onStart");
        }
        boolean z10 = false;
        this.f34003T = false;
        f33983z0 = true;
        C3588e.m15545k().m15560b(false);
        C6806g c6806g = C6806g.f32247a;
        c6806g.m34482b((RoutePlanNode) null);
        c6806g.m34490g();
        C6828x.m34987a().m35210W0();
        C5206a.m24655b().m24663a(m37140N(), m37173c0());
        if (bundle != null) {
            String string = bundle.getString("clbduss");
            boolean z11 = bundle.getBoolean("bNormol");
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "naviStarted bduss " + string + " bNormol " + z11);
            }
            BNRouteGuider.getInstance().updateSpecVoiceText(string, z11);
        }
        C5040b.f24066g.m23159a().m23158d();
        if (C4820j.m21710e()) {
            boolean zM20751a = C4623e.f22099f.m20753a().m20751a();
            BNRouteGuider.getInstance().setJMode(m37190l0(), zM20751a, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
            C7411b.m39083r().m39087a("31.0.16.1614", m37190l0() ? "1" : "0", zM20751a ? "1" : "0", BNSettingManager.getJCall());
        }
        if (C4627a.m20760i().m20768c()) {
            C5252h c5252h = this.f28095e;
            C7411b.m39083r().mo21702a("44.0.44.1508", c5252h != null && c5252h.m24975g() == 2 ? "1" : "0");
        }
        C6828x.m34987a().m35340q1();
        C6828x.m34987a().m35332o1();
        this.f34051y = m37057c1();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "time naviStarted end");
        }
        C6741d.m33915k().m33923b(5, EnumC4802b.FUNC_XIAODU.m21675b());
        C5118a.m23639c().m23640a(m37209w(), m37140N(), m37211x().m37352c(), new C7000u(this));
        C4666b.m21030b(false);
        if (C5369b.m25766i().mo21373f() && C5369b.m25766i().mo21367a() == 0) {
            z10 = true;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "getSceneType -> " + m37135J() + ", isCar = " + z10);
        }
        if (m37135J() == 1 && z10) {
            m37022N0();
        }
        if (BNCommSettingManager.getInstance().getMapMode() == 3) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("bShow", true);
            BNMapController.getInstance().setMapFuncInfoMapStrategy(6, bundle2);
        }
        BNSettingManager.registerOnSharedPreferenceChangeListener(this.f33995L);
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m37176d0() {
        return this.f33986C;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m37178e0() {
        return this.f34015f0;
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m37180f0() {
        return this.f33992I.m37403d();
    }

    @Deprecated
    /* JADX INFO: renamed from: g0 */
    public boolean m37182g0() {
        return this.f28095e.m24980l();
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m37184h0() {
        String str = C5044f.m23195c().f24119c.f24261I;
        return !C7283p0.m38228d(str) && str.contains(Build.MODEL);
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a
    /* JADX INFO: renamed from: i */
    public boolean mo28783i() {
        C7405r.m39028a(8, "on_quit_back_press", System.currentTimeMillis());
        if (super.mo28783i()) {
            return true;
        }
        InterfaceC4704l interfaceC4704l = this.f34028m0;
        if (interfaceC4704l != null && interfaceC4704l.onBackPressed()) {
            return true;
        }
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null && c5978bMo28780f.m29102X()) {
            c5978bMo28780f.m29098T();
            return true;
        }
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getCurrentState()) || RGFSMTable.FsmState.Colladamap.equals(RouteGuideFSM.getInstance().getCurrentState())) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
        } else {
            if (C6823s.m34780f0().m34932n(113)) {
                C6823s.m34780f0().m34811E();
                return true;
            }
            if (C6823s.m34780f0().m34932n(109)) {
                C6823s.m34780f0().m34809C();
                return true;
            }
            if (C6823s.m34780f0().m34932n(106)) {
                C6823s.m34780f0().m34808B();
                return true;
            }
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getCurrentState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
                return true;
            }
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
                return true;
            }
            if (C6823s.m34780f0().m34932n(132)) {
                C6823s.m34780f0().m34944x();
                return true;
            }
            if (C6815k.m34664g().m34672c(1006)) {
                C6815k.m34664g().m34669b(1006);
                return true;
            }
            if (C6815k.m34664g().m34672c(ARPMessageType.MSG_TYPE_MUSIC_RESET)) {
                C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
                return true;
            }
            if (C6815k.m34664g().m34672c(1009)) {
                C6815k.m34664g().m34669b(1009);
                return true;
            }
            if (m28781g() != null && m28781g().mo28853g()) {
                return true;
            }
            boolean zM24978j = this.f28095e.m24978j();
            C5252h c5252h = this.f28095e;
            if (zM24978j) {
                c5252h.m24968a(true);
            } else {
                c5252h.m24968a(false);
                if (!m37078i1()) {
                    TipTool.onCreateToastDialog(C6784b.m34169g0().m34220c(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_double_back_quit));
                    return true;
                }
            }
            C7411b.m39083r().m39087a("1.5", "1", null, null);
            C7411b.m39083r().m39087a("3.v.a", "1", C6813d.m34556K().m34634m() ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1", null);
            C4943l.m22634x().m22645t();
            m37198q0();
        }
        new C7029b(C6784b.m34169g0().m34220c(), null).dismissWaitProgressDialog();
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m37186i0() {
        return this.f34029n;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m37188j0() {
        if (!TextUtils.isEmpty(C5232a.f25537o)) {
            boolean zIsBuildRouteReady = JNIGuidanceControl.getInstance().isBuildRouteReady(false, C5232a.f25537o);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("BNavigatorLogic", "isRoutePlanReady: 二片 --> isReady: " + zIsBuildRouteReady);
            }
            return zIsBuildRouteReady;
        }
        boolean zJudgeRouteInfoAllReady = JNIGuidanceControl.getInstance().judgeRouteInfoAllReady(JNIGuidanceControl.getInstance().getSelectRouteIdx());
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38123e()) {
            enumC7268i2.m38128g("BNavigatorLogic", "isRoutePlanReady: 全量 --> isReady: " + zJudgeRouteInfoAllReady);
        }
        return zJudgeRouteInfoAllReady;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m37189k0() {
        return this.f33997N;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m37190l0() {
        return this.f28095e.m24985q();
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m37191m0() {
        return this.f34027m;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m37192n0() {
        return this.f33991H;
    }

    /* JADX INFO: renamed from: o */
    public void m37193o() {
        if (5 == C5232a.f25532j) {
            this.f34000Q = C7359a.m38638j();
        }
        int i10 = C5232a.f25532j;
        if (1 == i10 || 6 == i10) {
            this.f34000Q = C7361c.m38661l();
            C7411b.m39083r().m39087a("8.3.3", "1", null, null);
        }
        if (this.f34000Q == null && 2 != C5232a.f25532j) {
            this.f34000Q = C7361c.m38661l();
            C7411b.m39083r().m39087a("8.3.3", "1", null, null);
        }
        if (this.f34000Q != null) {
            C7365g.m38703j().m38706a(this.f34000Q);
            if (!C7369k.m38753r().f35143C) {
                C7369k.m38753r().m38770n();
            }
            if (!C4820j.m21714i()) {
                if (this.f34000Q.mo38670a(this.f34017h)) {
                    C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37228i(), false);
                } else {
                    C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37228i(), false);
                    C7418c.m39119a().mo39124a(this.f34022j0.m37228i(), new C7420e(2, 0), 5000L);
                }
            }
            this.f34000Q.m38692a(this.f34044u0);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m37194o0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "jumpWhenRoutePlanFail");
        }
        m37204t0();
        if (this.f34043u != null) {
            C7418c.m39119a().mo18732a((AbstractC7421f) new C6983f0("jumpWhenRoutePlanFail-".concat(BNavigatorLogic.class.getSimpleName()), null), new C7420e(2, 0));
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onActivityResult(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onActivityResult: " + i10 + SystemInfoUtil.COMMA + i11);
        }
        if (i10 == 4102) {
            C6739b.m33901a(i10);
            return;
        }
        if (i10 == 4108) {
            C6813d.m34556K().m34642u();
            return;
        }
        if (i10 != 4109) {
            if (m28781g() != null) {
                m28781g().m37903a(i10, i11, intent);
            }
        } else {
            if (i11 != -1 || intent == null) {
                return;
            }
            C7373o.m38793a(C4665a.m20958c().m20961b()).m38810a(intent.getData());
        }
    }

    @Override // com.baidu.navisdk.pronavi.page.C5920c, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onBackground() {
        super.onBackground();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onBackground-->");
        }
        this.f33992I.m37404e();
        if (f33983z0) {
            DialogC6474h.m31627i();
            JNIGuidanceControl.getInstance().setGroundMode(1);
            C6741d.m33915k().m33933i();
            C6815k.m34664g().m34671c();
            C5381c.m25823f().onBackground();
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_enter_background"));
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onConfigurationChanged(Configuration configuration) {
        if (m28777c() != null) {
            C6378a.f29433a.m31102e(m28777c());
        }
        C6378a c6378a = C6378a.f29433a;
        Configuration configurationM31093a = c6378a.m31093a(configuration, m28777c());
        if (c6378a.m31104f(m28777c())) {
            C6854a.m35415c().m35422b(m28777c());
        }
        this.f34011b0 = false;
        m37041a(configurationM31093a, true);
    }

    @Override // com.baidu.navisdk.pronavi.page.C5920c, com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        FrameLayout frameLayout;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "onDestroy: " + C5369b.m25766i().mo21370c());
        }
        this.f34012c0 = false;
        this.f34029n = false;
        Runnable runnable = this.f33993J;
        if (runnable != null && (frameLayout = this.f28097g) != null) {
            frameLayout.removeCallbacks(runnable);
        }
        super.onDestroy();
        C7418c.m39119a().mo39126c(new C7004y("endRecord", null), new C7420e(2, 0));
        m37130G0();
        m37040a(m28777c(), false);
        C6433a.m31364m().m31374e();
        C6801b.m34390e().m34398a();
        C6739b.m33904b();
        C4518b.m19928i().m19945g();
        C6813d.m34556K().m34644w();
        C6813d.m34556K().m34605A();
        BNRouteGuider.getInstance().setMessageDispatcher(null);
        BNRouteGuider.getInstance().setRGNaviSubStatus(null);
        C6851a.m35112W1();
        C6803d.m34414h();
        RouteGuideFSM.destory();
        C5232a.m24811a();
        C6955z.m36892b();
        this.f33992I.m37405f();
        try {
            C7373o.m38793a(this.f34017h).m38809a();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C6378a.f29433a.m31114o();
        m37132H0();
        m37128F0();
        this.f34040s0.removeMessages(10961);
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNavigatorLogic", "removeNaviPeriodMsg->");
        }
        this.f34040s0.removeMessages(10971);
        this.f34040s0.removeMessages(10931);
        this.f34040s0.removeMessages(10951);
        this.f34040s0 = null;
        this.f28097g = null;
        C7298x.m38321a(this);
        C7298x.m38322b();
        InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
        if (interfaceC4706aM21159i != null && C4820j.m21710e()) {
            interfaceC4706aM21159i.m21238g();
        }
        C4667c.m21096b().m21097a();
        C4803c.m21676a(C6409q.m31234a(1));
        C4801a.m21668b();
        m37211x().m37359h();
        C6956a.m36902d().m36903a();
        C6936g.m36525g().m36527a((C5978b) null);
        this.f34019i = null;
        C6434b.m31382a().m21406b(new C6441f(16));
        C4751a.m21395a().m21396d(new C6441f(16));
        C7411b.m39083r().m39089b("3.v.b.1");
        C5385b.m25864d().m25868c();
    }

    @Override // com.baidu.navisdk.pronavi.page.C5920c, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onForeground() {
        super.onForeground();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onForeground-->");
        }
        if (f33983z0) {
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_enter_foreground"));
            JNIGuidanceControl.getInstance().setGroundMode(2);
            C6815k.m34664g().m34673d();
            C5381c.m25823f().mo25816b();
        }
        InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
        if (interfaceC4706aM21159i != null) {
            interfaceC4706aM21159i.onForeground();
        }
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onPause() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onPause: " + C5369b.m25766i().mo21370c());
        }
        super.onPause();
        this.f34027m = false;
        C6433a.m31364m().m31374e();
        C6828x.m34987a().m35212X0();
        C6741d.m33915k().m33921a();
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onResume() {
        C7413a c7413a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RouteGuide", "onResume START: " + C5369b.m25766i().mo21370c());
        }
        this.f34027m = true;
        this.f34010a0 = true;
        if (C6784b.m34169g0().m34220c() == null || C6784b.m34169g0().m34220c().isFinishing()) {
            return;
        }
        super.onResume();
        if (m37143Q()) {
            m37041a(C6378a.f29433a.m31093a(m28777c().getResources().getConfiguration(), m28777c()), false);
            BNRoutePlaner.getInstance().m20481a(this.f34035q, true);
        }
        C5231f.m24805o().onResume();
        C6828x.m34987a().m35214Y0();
        if (!C4666b.m20975M()) {
            C4666b.m21017a((C4666b.b) new C6997r(this));
        }
        JNIGuidanceControl.getInstance().setGroundMode(2);
        if (this.f33998O && (c7413a = this.f34051y) != null) {
            c7413a.m39101b();
        }
        C6433a.m31364m().m31378i();
        m37108v1();
        if (C4820j.m21710e()) {
            C5381c.m25823f().mo25816b();
        }
        if (2 == C5232a.f25532j) {
            C6741d.m33915k().m33923b(7, false);
        }
        C6741d.m33915k().m33923b(12, true ^ (C5278b.m25122a() != 0));
        if (!this.f33998O && !C4820j.m21710e() && !C6929b0.m36405D().m36447p()) {
            LogUtil.out("BNavigatorLogic", "gps not fix: reAddGpsLocation");
            m37206u0();
        }
        this.f33998O = false;
        m37009A1();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onResume end");
        }
        C5205b.m24640d().m24649c("pro_navi_page_resume_end");
    }

    @Override // com.baidu.navisdk.pronavi.page.C5920c, com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "BNavigator.onStart():" + C5369b.m25766i().mo21370c());
        }
        this.f34004U = SystemClock.elapsedRealtime();
        super.onStart();
        ProNaviStatItem.m38884L().m38927u();
        VDeviceAPI.setScreenAlwaysOn(true);
        this.f34025l = false;
        C4550d.m20144c().m20153c(this.f34017h);
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStop() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "BNavigator.onStop(): " + C5369b.m25766i().mo21370c());
        }
        if (f33983z0 && this.f34010a0 && m37143Q() && 2 != BNCommSettingManager.getInstance().getVoiceMode() && 3 != BNCommSettingManager.getInstance().getVoiceMode() && BNCommSettingManager.getInstance().isPlayBackgroundSpeak()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!this.f34003T || jElapsedRealtime - this.f34004U > 60000) {
                this.f34003T = true;
                if (C4820j.m21710e()) {
                    TTSPlayerControl.playTTS("<usraud>百度地图将持续为您导航</usraud>", 0);
                } else {
                    TTSPlayerControl.playTTS("百度导航持续为您服务", 0);
                }
                BNCommSettingManager.getInstance().setPlayBackgroundSpeak(false);
            }
            this.f34004U = jElapsedRealtime;
        }
        ProNaviStatItem.m38884L().m38926t();
        VDeviceAPI.setScreenAlwaysOn(false);
        C5231f.m24805o().onStop();
        this.f34025l = true;
        DialogC6474h.m31627i();
        C4550d.m20144c().m20152b(this.f34017h);
        super.onStop();
    }

    /* JADX INFO: renamed from: p */
    public void m37195p() {
        C5367a.m25744a(this.f34046v0);
    }

    /* JADX INFO: renamed from: p0 */
    public void m37196p0() {
        if (!BNCommSettingManager.getInstance().getPrefFloatSwitch()) {
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("kpkkikkpk", "switch false");
                return;
            }
            return;
        }
        if (C6813d.m34556K().m34634m()) {
            EnumC7268i enumC7268i2 = EnumC7268i.MAP;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("kpkkikkpk", "isIndoorParkNavi");
                return;
            }
            return;
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.ArriveDest)) {
            EnumC7268i enumC7268i3 = EnumC7268i.MAP;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("kpkkikkpk", "dest arrived");
                return;
            }
            return;
        }
        if (!this.f34029n) {
            EnumC7268i enumC7268i4 = EnumC7268i.MAP;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("kpkkikkpk", "is navi not top");
                return;
            }
            return;
        }
        if (this.f34010a0) {
            m37167b(2);
            return;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.MAP;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("kpkkikkpk", "can not BackgroundSpeak");
        }
    }

    /* JADX INFO: renamed from: q */
    public void m37197q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "cancelNotConnectedToConnectedTask --> notConnectedToConnectedRetryCount = " + this.f33989F);
        }
        if (this.f34022j0 == null) {
            return;
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37227h(), true);
        this.f33989F = 2;
    }

    /* JADX INFO: renamed from: q0 */
    public void m37198q0() {
        this.f33987D = true;
        this.f33988E = true;
        InterfaceC7030a interfaceC7030a = this.f28096f;
        if (interfaceC7030a != null) {
            interfaceC7030a.mo37328a(false);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m37200r0() {
        if (C7086h.m37839a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "onClickCarLogo: isFastDoubleClick");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNavigatorLogic", "onClickCarLogo: ");
        }
        C7008c c7008c = this.f34024k0;
        if (c7008c != null) {
            c7008c.m37243a().m34430c();
        }
    }

    /* JADX INFO: renamed from: s */
    public void m37201s() {
        int i10;
        if (this.f28095e.m24977i() || m37180f0() || C6813d.m34556K().m34634m() || !((i10 = C5232a.f25532j) == 1 || i10 == 5)) {
            C5978b c5978bMo28780f = mo28780f();
            if (c5978bMo28780f != null) {
                c5978bMo28780f.m20786j().m19141e("RGDialogsComponent").m19123a(10009).m19126a();
            }
        } else {
            boolean zM38673b = C7361c.m38661l().m38673b(this.f34017h);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "isGpsEnable:" + zM38673b);
            }
            C7411b.m39083r().m39087a("8.3.9", zM38673b ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            C5978b c5978bMo28780f2 = mo28780f();
            if (c5978bMo28780f2 != null) {
                if (zM38673b || !BNSettingManager.isShowRemindDialog()) {
                    c5978bMo28780f2.m20786j().m19141e("RGDialogsComponent").m19123a(10009).m19126a();
                } else {
                    c5978bMo28780f2.m20786j().m19141e("RGDialogsComponent").m19123a(10008).m19126a();
                }
            }
        }
        C6828x.m34987a().m35146A1();
        C7054f.f34366a.m37679a(mo28778d(), "RGRouteGuideService", 600012);
    }

    /* JADX INFO: renamed from: s0 */
    public void m37202s0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", "playOpeningFromVoiceIfNeeded");
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(4, 3, bundle);
        String string = bundle.getString("usWayRoadName");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        TTSPlayerControl.addTTSPlayStateListener(new C6998s(this));
        TTSPlayerControl.playTTS(string, 1);
        TTSPlayerControl.setStopVoiceOutput(true);
        C7418c.m39119a().mo39124a(new C6999t(this, "playOpeningFromVoiceIfNeeded", null), new C7420e(200, 0), 5000L);
    }

    /* JADX INFO: renamed from: t */
    public void m37203t() {
        if (C5232a.f25532j == 2) {
            return;
        }
        if (C5388a.m25907f().m25909a().m25927d() >= 0) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "checkNormalRouteTime: getNormalArriveTimeMillies --> " + C5388a.m25907f().m25909a().m25927d());
                return;
            }
            return;
        }
        if (m37188j0()) {
            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
            if (c4927f.m22523o() == null) {
                return;
            }
            if (c4927f.m22523o().mFrom != 3) {
                C5388a.m25907f().m25909a().m25919a(false, 0L, 0L);
                return;
            }
            int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
            int iM20373t = BNRoutePlaner.getInstance().m20373t();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < iM20373t; i12++) {
                Bundle bundle = new Bundle();
                BNRoutePlaner.getInstance().m20335a(i12, bundle);
                String string = bundle.getString("pusLabelName");
                int i13 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
                if (i12 == selectRouteIdx) {
                    i11 = i13;
                }
                if (string != null && string.equals("常规路线")) {
                    i10 = i13;
                }
            }
            C5388a.m25907f().m25909a().m25919a(true, ((long) i11) * 1000, ((long) i10) * 1000);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public void m37204t0() {
        m37157a(3, false, (Bundle) null);
    }

    /* JADX INFO: renamed from: u */
    public void m37205u() {
        Handler handler;
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (C6784b.m34169g0().m34220c() == null || 2 == voiceMode) {
            return;
        }
        try {
            AudioManager audioManager = (AudioManager) C6784b.m34169g0().m34220c().getSystemService(AudioConfig.DIR_AUDIO);
            if (audioManager == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "checkTTsVolume fail mAudioManager is null");
                    return;
                }
                return;
            }
            if (audioManager.getStreamMaxVolume(3) - (audioManager.getStreamVolume(3) * 5) <= 0 || (handler = this.f34040s0) == null) {
                return;
            }
            handler.sendEmptyMessage(10941);
        } catch (Exception unused) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "checkTTsVolume Exception");
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public void m37206u0() {
        SDKDebugFileUtil.get(SDKDebugFileUtil.NAVING_FLPLOC_FILENAME).add("reAddGpsLocation");
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37228i(), false);
        C7418c.m39119a().mo18732a((AbstractC7421f) this.f34022j0.m37228i(), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: v0 */
    public void m37208v0() {
        C4751a.m21395a().m21405b(this.f34032o0, C4766n.class, new Class[0]);
        C4751a.m21395a().m21400a(this.f34032o0, C4767o.class, new Class[0]);
        C4751a.m21395a().m21400a(this.f34032o0, C4774v.class, new Class[0]);
        m37082k(C7259d0.f34689a);
    }

    /* JADX INFO: renamed from: w0 */
    public void m37210w0() {
        if (this.f34014e0) {
            this.f34014e0 = false;
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37222c(), false);
            C6936g.m36525g().m36532b(false);
        }
    }

    /* JADX INFO: renamed from: x */
    public C7021a m37211x() {
        if (this.f34026l0 == null) {
            synchronized (C7021a.class) {
                try {
                    if (this.f34026l0 == null) {
                        this.f34026l0 = new C7021a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f34026l0;
    }

    /* JADX INFO: renamed from: x0 */
    public void m37212x0() {
        AbstractC7364f abstractC7364f = this.f34000Q;
        if (abstractC7364f != null) {
            abstractC7364f.m38699b(this.f34044u0);
            this.f34000Q.mo38676i();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m37214y0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "removeOpenBTSCOMessages");
        }
        Handler handler = this.f34040s0;
        if (handler != null) {
            handler.removeMessages(ErrorCode.MSP_ERROR_TUV_GETHIDPARAM);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public void m37216z0() {
        C5367a.m25753b(this.f34046v0);
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC4734o m37117A() {
        return this.f34043u;
    }

    /* JADX INFO: renamed from: C */
    public C7008c m37121C() {
        return this.f34024k0;
    }

    /* JADX INFO: renamed from: z */
    public LifecycleOwner m37215z() {
        return this.f34019i;
    }

    /* JADX INFO: renamed from: v */
    public C6987h0 m37207v() {
        return this.f34022j0;
    }

    /* JADX INFO: renamed from: w */
    public Context m37209w() {
        return this.f34017h;
    }

    /* JADX INFO: renamed from: D */
    public InterfaceC4725j m37123D() {
        return this.f34018h0;
    }

    /* JADX INFO: renamed from: r */
    public void m37199r() {
        C5129c.m23766a();
    }

    /* JADX INFO: renamed from: y */
    public Handler m37213y() {
        return this.f34040s0;
    }

    /* JADX INFO: renamed from: e */
    public void m37177e(boolean z10) {
        this.f34008Y = z10;
    }

    /* JADX INFO: renamed from: g */
    public void m37181g(boolean z10) {
        m37087l(z10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0 */
    public final class C6987h0 {

        /* JADX INFO: renamed from: a */
        private AbstractC7421f<String, String> f34076a;

        /* JADX INFO: renamed from: b */
        private AbstractC7414b<String, String> f34077b;

        /* JADX INFO: renamed from: c */
        private AbstractC7414b<String, String> f34078c;

        /* JADX INFO: renamed from: d */
        private AbstractC7421f<String, String> f34079d;

        /* JADX INFO: renamed from: e */
        private AbstractC7421f<String, String> f34080e;

        /* JADX INFO: renamed from: f */
        private AbstractC7421f f34081f;

        /* JADX INFO: renamed from: g */
        private AbstractC7421f f34082g;

        /* JADX INFO: renamed from: h */
        private Runnable f34083h;

        /* JADX INFO: renamed from: i */
        private AbstractC7421f<String, String> f34084i;

        /* JADX INFO: renamed from: j */
        private AbstractC7421f<String, String> f34085j;

        /* JADX INFO: renamed from: k */
        private AbstractC7421f<String, String> f34086k;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$a */
        public class a extends AbstractC7421f<String, String> {
            public a(C6987h0 c6987h0, String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                int bluetoothChannelMode = BNCommSettingManager.getInstance().getBluetoothChannelMode();
                if (bluetoothChannelMode == 0) {
                    return null;
                }
                C4518b.m19928i().m19932a(bluetoothChannelMode);
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$b */
        public class b extends AbstractC7421f<String, String> {
            public b(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                BNavigatorLogic.m37113y(BNavigatorLogic.this);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "mNotConnectedToConnectedTask --> notConnectedToConnectedRetryCount = " + BNavigatorLogic.this.f33989F);
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试toast: 恢复网络，开始第" + (3 - BNavigatorLogic.this.f33989F) + "次重算!!!");
                }
                BNRouteGuider.getInstance().calcOtherRoute(4);
                if (BNavigatorLogic.this.f33989F <= 0) {
                    return null;
                }
                C7418c.m39119a().mo39124a(C6987h0.this.f34086k, new C7420e(2, 0), 60000L);
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$c */
        public class c extends AbstractC7421f<String, String> {
            public c(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (!BNavigatorLogic.f33983z0 || RGFSMTable.FsmState.ArriveDest.equals(RouteGuideFSM.getInstance().getTopState()) || C6813d.m34556K().m34634m()) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "FsmRunInitialStateTask return");
                    }
                    return null;
                }
                if (BNavigatorLogic.this.f34011b0 || !BNavigatorLogic.this.f34013d0) {
                    boolean z10 = BNavigatorLogic.this.f34014e0;
                    C6987h0 c6987h0 = C6987h0.this;
                    if (z10) {
                        BNavigatorLogic.this.f34014e0 = false;
                        RouteGuideFSM.getInstance().run(RouteGuideFSM.getInstance().getLastestMap2DOr3DStateFromLocal());
                    } else {
                        BNavigatorLogic.this.m37069f1();
                        Bundle bundle = new Bundle();
                        if (C4820j.m21710e()) {
                            bundle.putBoolean("not_set_mapstate", BNavigatorLogic.this.f34011b0);
                        } else {
                            bundle.putBoolean("not_set_mapstate", false);
                        }
                        RouteGuideFSM.getInstance().runInitialState(bundle);
                    }
                    C5205b.m24640d().m24649c("sdk_routeguide_fsm_anim_end");
                } else {
                    BNavigatorLogic.this.f34011b0 = false;
                    BNavigatorLogic.this.f34013d0 = false;
                    BNavigatorLogic.this.f34014e0 = true;
                    BNavigatorLogic.this.m37069f1();
                    RouteGuideFSM.getInstance().runFirstFullViewSate();
                    C7418c.m39119a().mo39124a(C6987h0.this.f34076a, new C7420e(2, 0), BNRoutePlaner.getInstance().m20494d() == 39 ? 5000 : 3000);
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$d */
        public class d extends AbstractC7421f<String, String> {
            public d(C6987h0 c6987h0, String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                C6828x.m34987a().m35327n0();
                C6828x.m34987a().m35343r0();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$e */
        public class e extends AbstractC7414b<String, String> {

            /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$e$a */
            public class a extends TimerTask {
                public a() {
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    InterfaceC4704l interfaceC4704lM21161k;
                    if (!BNavigatorLogic.f33983z0) {
                        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e(AbstractCallableC7422g.TAG, "carOrderTryAgain return navi end");
                            return;
                        }
                        return;
                    }
                    if (BNavigatorLogic.this.m37188j0() || (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) == null) {
                        return;
                    }
                    interfaceC4704lM21161k.mo19950D();
                    C7411b.m39083r().m39087a("20.0.4.1568", null, null, null);
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(AbstractCallableC7422g.TAG, "carOrderTryAgain");
                    }
                }
            }

            public e(String str, String str2, int i10) {
                super(str, str2, i10);
            }

            @Override // com.baidu.navisdk.util.task.AbstractC7414b
            /* JADX INFO: renamed from: a */
            public void mo37231a() {
                if (!BNavigatorLogic.f33983z0) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "initFirstRGInfoTask return navi end");
                        return;
                    }
                    return;
                }
                boolean zM37188j0 = BNavigatorLogic.this.m37188j0();
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(AbstractCallableC7422g.TAG, "initFirstRGInfoTask isRoutePlanReady: " + zM37188j0);
                }
                if (!zM37188j0 || C6929b0.m36405D().f33557r) {
                    C6828x.m34987a().m35355u1();
                    new Timer().schedule(new a(), 500L);
                } else {
                    C7050b.m37615w();
                    C6828x.m34987a().m35343r0();
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$f */
        public class f extends AbstractC7414b<String, String> {
            public f(String str, String str2, int i10) {
                super(str, str2, i10);
            }

            @Override // com.baidu.navisdk.util.task.AbstractC7414b
            /* JADX INFO: renamed from: a */
            public void mo37231a() {
                if (BNavigatorLogic.f33983z0) {
                    BNavigatorLogic.this.m37062d1();
                    C7271j0.m38152d().m38205b(502);
                    BNRoutePlaner.getInstance().m20482a(true);
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "initOtherTask return navi end");
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$g */
        public class g extends AbstractC7421f<String, String> {
            public g(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (BNSettingManager.isShowJavaLog()) {
                    TipTool.onCreateToastDialog(C6784b.m34169g0().m34220c(), "提示：丢星超过60秒重新添加系统Gps监听");
                }
                BNavigatorLogic.this.f34021j = true;
                C7411b.m39083r().m39087a("8.3.6", null, null, null);
                SDKDebugFileUtil.get(SDKDebugFileUtil.NAVING_FLPLOC_FILENAME).add("lost Satellites more than 60s ReAddGpsLocation");
                BNavigatorLogic.this.m37212x0();
                BNavigatorLogic.this.m37193o();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$h */
        public class h extends AbstractC7421f<String, String> {
            public h(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                Bundle bundleM36437h = C6929b0.m36405D().m36437h();
                int iM38146a = C7270j.m38146a();
                int iM38148b = C7270j.m38148b();
                if (bundleM36437h != null && bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist)) {
                    iM38146a = bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist);
                }
                if (bundleM36437h != null && bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime)) {
                    iM38148b = bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
                }
                ProNaviStatItem.m38884L().m38900a(iM38146a);
                C6828x.m34987a().m35280e(C6929b0.m36405D().m36418b(iM38146a, iM38148b));
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) C6987h0.this.f34080e, false);
                C7418c.m39119a().mo39124a(C6987h0.this.f34080e, new C7420e(2, 0), 60000L);
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$i */
        public class i extends AbstractC7421f<String, String> {
            public i(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                C6828x.m34987a().m35327n0();
                BNavigatorLogic.this.m37124D0();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$j */
        public class j implements Runnable {
            public j() {
            }

            @Override // java.lang.Runnable
            public void run() {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "loc_car");
                }
                RouteGuideFSM.getInstance().setFullViewByUser(false);
                BNavigatorLogic.this.m37138L().m37277n();
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$h0$k */
        public class k extends AbstractC7421f<String, String> {
            public k(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (BNavigatorLogic.this.f34017h == null) {
                    return null;
                }
                TipTool.onCreateToastDialog(BNavigatorLogic.this.f34017h, JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_mock_gps_open));
                return null;
            }
        }

        public C6987h0() {
        }

        /* JADX INFO: renamed from: a */
        public AbstractC7421f<String, String> m37220a() {
            if (this.f34085j == null) {
                this.f34085j = new a(this, "BNBluetoothAudio-setPlayMode", null);
            }
            return this.f34085j;
        }

        /* JADX INFO: renamed from: b */
        public Runnable m37221b() {
            if (this.f34083h == null) {
                this.f34083h = new j();
            }
            return this.f34083h;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC7421f<String, String> m37222c() {
            if (this.f34076a == null) {
                this.f34076a = new c("FsmRunInitialStateTask", null);
            }
            return this.f34076a;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC7414b<String, String> m37223d() {
            if (this.f34077b == null) {
                this.f34077b = new e("initFirstRGInfoTask", null, 0);
            }
            return this.f34077b;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC7421f m37224e() {
            if (this.f34081f == null) {
                this.f34081f = new d(this, "execute-mInitFirstRGInfoTask", null);
            }
            return this.f34081f;
        }

        /* JADX INFO: renamed from: f */
        public AbstractC7414b<String, String> m37225f() {
            if (this.f34078c == null) {
                this.f34078c = new f("initOtherTask", null, 0);
            }
            return this.f34078c;
        }

        /* JADX INFO: renamed from: g */
        public AbstractC7421f<String, String> m37226g() {
            if (this.f34084i == null) {
                this.f34084i = new k("mockToastTask", null);
            }
            return this.f34084i;
        }

        /* JADX INFO: renamed from: h */
        public AbstractC7421f<String, String> m37227h() {
            if (this.f34086k == null) {
                this.f34086k = new b("mNotConnectedToConnectedTask", null);
            }
            return this.f34086k;
        }

        /* JADX INFO: renamed from: i */
        public AbstractC7421f<String, String> m37228i() {
            if (this.f34079d == null) {
                this.f34079d = new g("ReAddGpsLocationTask", null);
            }
            return this.f34079d;
        }

        /* JADX INFO: renamed from: j */
        public AbstractC7421f<String, String> m37229j() {
            if (this.f34080e == null) {
                this.f34080e = new h("refreshTotalRemainDistTimeTask", null);
            }
            return this.f34080e;
        }

        /* JADX INFO: renamed from: k */
        public AbstractC7421f m37230k() {
            if (this.f34082g == null) {
                this.f34082g = new i("execute-startNaviReally", null);
            }
            return this.f34082g;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m37179f(boolean z10) {
        this.f34010a0 = z10;
    }

    /* JADX INFO: renamed from: k */
    private void m37084k(boolean z10) {
        InterfaceC4568g interfaceC4568g = this.f34036q0;
        if (interfaceC4568g != null) {
            interfaceC4568g.m20306a(z10);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m37187j(boolean z10) {
        this.f33991H = z10;
        C7411b.m39083r().m39086a("4.0.25.1748", "0", "3");
    }

    @Override // com.baidu.navisdk.pronavi.page.C5920c
    /* JADX INFO: renamed from: l */
    public void mo28794l() {
        super.mo28794l();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onNavPageToBackground -> ");
        }
        this.f34029n = false;
        C4338e.m19198E().m19219a(1);
        C6741d.m33915k().m33926c(true);
        C5231f.m24805o().onBackground();
        C6828x.m34987a().m35208V0();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$w */
    public class C7002w implements InterfaceC4519c {
        public C7002w() {
        }

        /* JADX INFO: renamed from: d */
        private void m37232d() {
            if (BNCommSettingManager.getInstance().getBluetoothChannelMode() == 0 || C4518b.m19928i().m19944f()) {
                return;
            }
            C4518b.m19928i().m19946h();
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: a */
        public void mo19939a(boolean z10, String str) {
            if (z10) {
                return;
            }
            C7418c.m39119a().mo39124a(BNavigatorLogic.this.f34022j0.m37220a(), new C7420e(99, 0), 3000L);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4518b.f21686h, "blue connect success, device name=" + str);
            }
            C7411b.m39083r().m39087a("3.r.1", "-1", null, null);
            BNavigatorLogic.this.m37085k1();
            if (C4666b.m20979Q()) {
                BNRouteGuider.getInstance().setBlueToothStatus(true, BNSettingManager.getInt("BlueToothBlankRate", -1));
            }
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: b */
        public void mo19940b() {
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: c */
        public void mo19941c() {
            if (C7258d.f34681h || BNCommSettingManager.getInstance().getBluetoothChannelMode() != 1) {
                return;
            }
            C4518b.m19928i().m19932a(0);
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: a */
        public void mo19938a(boolean z10) {
            if (z10) {
                return;
            }
            TipTool.onCreateToastDialog(BNavigatorLogic.this.f34017h, "已断开蓝牙 " + BNavigatorLogic.this.m37027S0());
            m37232d();
            if (C4666b.m20979Q()) {
                BNRouteGuider.getInstance().setBlueToothStatus(false, BNSettingManager.getInt("BlueToothBlankRate", -1));
            }
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: a */
        public void mo19931a() {
            TipTool.onCreateToastDialog(BNavigatorLogic.this.f34017h, "已断开蓝牙 " + BNavigatorLogic.this.m37027S0());
            m37232d();
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: a */
        public void mo19937a(String str) {
            BNavigatorLogic.this.m37085k1();
        }

        @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
        /* JADX INFO: renamed from: a */
        public void mo19935a(Bundle bundle) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a(C4518b.f21686h, "playingStateChanged: bundle = " + bundle);
            }
            C4518b.m19928i().m19932a(BNCommSettingManager.getInstance().getBluetoothChannelMode());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37171c(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("parseConfigParams-> configParams:");
            sb2.append(bundle == null ? null : bundle.toString());
            enumC7268i.m38122e("BNavigatorLogic", sb2.toString());
        }
        if (bundle == null) {
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("BNavigatorLogic", "parseConfigParams: configParams == null");
                return;
            }
            return;
        }
        if (bundle.containsKey("car_result_has_show_anim")) {
            this.f34011b0 = bundle.getBoolean("car_result_has_show_anim");
        } else {
            this.f34011b0 = false;
        }
        int iM24975g = this.f28095e.m24975g();
        int iM24972d = this.f28095e.m24972d();
        C7051c.m37647e(this.f28095e.m24975g());
        C4803c.m21676a(C6409q.m31235a(iM24975g, iM24972d));
        m37211x().m37355d(iM24975g);
        C5369b.m25766i().mo21368a(iM24975g, this.f28095e.m24974f(), 6);
        C5232a.f25541s = true;
        C7411b.m39083r().m39085a(iM24975g, this.f28095e.m24974f() == 1 ? 2 : 0);
        C7411b.m39083r().m39091d(C6378a.f29433a.m31110k() ? 1 : 0);
        m37138L().m37275d(this.f28095e.m24984p());
        C6827w.m34986b(bundle);
        if (TextUtils.isEmpty(this.f28095e.m24971c())) {
            return;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f.m22508g() != null) {
            String str = c4927f.m22508g().mUID;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C6813d.m34556K().m34615b(this.f28095e.m24971c());
            C6813d.m34556K().m34612a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37170c(int i10) {
        int i11;
        InterfaceC7030a interfaceC7030a;
        C7008c c7008c = this.f34024k0;
        if (c7008c != null) {
            c7008c.m37256l().mo21332a((String) null, 0);
        }
        if (!m37143Q()) {
            C6929b0.m36405D().f33558s = true;
            C6828x.m34987a().m35146A1();
            C6823s.m34780f0().m34937q(i10);
            C7054f.f34366a.m37679a(mo28778d(), "RGRouteGuideService", 600009);
            return;
        }
        C6851a.m35113X1().m35269c0();
        if (f33983z0 && (((i11 = C6929b0.f33537E) == 1 || i11 == 6) && (interfaceC7030a = this.f28096f) != null)) {
            interfaceC7030a.mo37335e();
        }
        m37164a(false, i10);
        C6741d.m33915k().m33924b(true);
        if (C6929b0.f33537E != 15) {
            C6741d.m33915k().m33933i();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37174d(boolean z10) {
        this.f34009Z = z10;
    }

    /* JADX INFO: renamed from: d */
    private boolean m37059d(int i10) {
        return i10 == 5301;
    }

    /* JADX INFO: renamed from: d */
    private void m37058d(String str) {
        InterfaceC4734o interfaceC4734o = this.f34043u;
        if (interfaceC4734o != null) {
            interfaceC4734o.mo18909a(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public BNavigatorLogic m37185i(boolean z10) {
        this.f33999P = z10;
        return this;
    }

    /* JADX INFO: renamed from: i */
    private void m37076i(int i10) {
        Bundle bundle = new Bundle();
        String strM20340a = BNRoutePlaner.getInstance().m20340a("", "");
        String strM20973K = C4666b.m20973K();
        String strM21042d = C4666b.m21042d("");
        bundle.putString("baiduId", strM20973K);
        bundle.putString("sessionId", strM20340a);
        if (!TextUtils.isEmpty(strM21042d)) {
            bundle.putString("baiduName", strM21042d);
        }
        String strM21059g = C4666b.m21059g();
        if (!TextUtils.isEmpty(strM21059g)) {
            bundle.putString("bduss", strM21059g);
        }
        bundle.putInt("unSid", 1);
        bundle.putInt("enNaviMode", 1);
        bundle.putInt("enTripMode", 1);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "setAccountDataToEngine bundle:" + bundle);
        }
        boolean infoInUniform = BNRouteGuider.getInstance().setInfoInUniform(7, i10, bundle);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "setAccountDataToEngine result:" + infoInUniform);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$a */
    public class C6972a extends C7282p.b {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$a$a */
        public class a extends AbstractC7421f<String, String> {
            public a(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                C5978b c5978bMo28780f = BNavigatorLogic.this.mo28780f();
                if (c5978bMo28780f == null) {
                    return null;
                }
                c5978bMo28780f.m20786j().m19141e("RGDialogsComponent").m19123a(10002).m19126a();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$a$b */
        public class b extends AbstractRunnableC7425b {
            public b(String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                BNavigatorLogic.this.m37116z1();
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.BNavigatorLogic$a$c */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BNavigatorLogic.this.m37170c(0);
            }
        }

        public C6972a() {
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20556a(Message message) {
            switch (message.what) {
                case 501:
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38123e()) {
                        enumC7268i.m38128g("RouteGuide", "INIT_VIEW START");
                    }
                    BNavigatorLogic.this.m37148V();
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RouteGuide", "INIT_VIEW end");
                    }
                    break;
                case 502:
                    if (BNavigatorLogic.this.f34009Z) {
                        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38122e("BNavigatorLogic", "REALLY_START hasCalcRouteOk");
                        }
                    } else if (C5278b.m25122a() != 3) {
                        boolean zJudgeRouteInfoAllReady = JNIGuidanceControl.getInstance().judgeRouteInfoAllReady(JNIGuidanceControl.getInstance().getSelectRouteIdx());
                        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                        if (enumC7268i3.m38123e()) {
                            enumC7268i3.m38128g("BNavigatorLogic", "REALLY_START judgeRouteInfoAllReady isReady:" + zJudgeRouteInfoAllReady);
                        }
                        if (!zJudgeRouteInfoAllReady) {
                            C4587d c4587dM20500g = BNRoutePlaner.getInstance().m20500g();
                            if (c4587dM20500g != null) {
                                if (c4587dM20500g.m20447c() == 1 || c4587dM20500g.m20447c() == 3) {
                                    if (enumC7268i3.m38123e()) {
                                        enumC7268i3.m38128g("RouteGuide", "REALLY_START RoutePlan has fail currentState :" + c4587dM20500g.m20447c());
                                    }
                                    if (TextUtils.isEmpty(C5232a.f25537o)) {
                                        BNavigatorLogic.this.f34040s0.post(new c());
                                    } else if (enumC7268i3.m38120d()) {
                                        enumC7268i3.m38122e("BNavigatorLogic", "REALLY_START pRGMrsl != null return");
                                    }
                                }
                            }
                        } else {
                            TTSPlayerControl.setStopVoiceOutput(false);
                            if (BNRoutePlaner.getInstance().m20494d() == 39) {
                                BNavigatorLogic.this.m37202s0();
                            }
                            BNavigatorLogic bNavigatorLogic = BNavigatorLogic.this;
                            bNavigatorLogic.f34009Z = bNavigatorLogic.m37013C1();
                            if (BNavigatorLogic.this.f34009Z) {
                                C6741d.m33915k().m33923b(7, C5232a.f25532j != 2);
                                C6741d.m33915k().m33923b(12, !(C5278b.m25122a() != 0));
                                if (!C6929b0.m36405D().f33557r) {
                                    C7050b.m37615w();
                                    C7418c.m39119a().mo18732a(BNavigatorLogic.this.f34022j0.m37224e(), new C7420e(2, 0));
                                }
                                C7271j0.m38152d().m38200a(503);
                                C7271j0.m38152d().m38205b(503);
                            } else if (enumC7268i3.m38123e()) {
                                enumC7268i3.m38128g("BNavigatorLogic", "REALLY_START judgeRouteInfoAllReady startRouteGuide fail");
                            }
                        }
                    } else {
                        C7411b.m39083r().m39089b("11.0.19.1758");
                        C7424a.m39137c(new b("BNavigatorLogic: InternalRoute"));
                    }
                    break;
                case 503:
                    BNavigatorLogic bNavigatorLogic2 = BNavigatorLogic.this;
                    bNavigatorLogic2.f34013d0 = bNavigatorLogic2.m37112x1();
                    C7418c.m39119a().mo18732a((AbstractC7421f) BNavigatorLogic.this.f34022j0.m37222c(), new C7420e(2, 0));
                    if (!BNavigatorLogic.this.f34012c0) {
                        C7418c.m39119a().mo18732a(BNavigatorLogic.this.f34022j0.m37230k(), new C7420e(2, 0));
                    }
                    break;
                case 504:
                    EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e("RouteGuide", "showLongTunnelGuide");
                    }
                    C7418c.m39119a().mo18732a((AbstractC7421f) new a("SYNC_OPERATION-", null), new C7420e(99, 0));
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e("RouteGuide", "SYNC_OPERATION end");
                    }
                    break;
                case 505:
                    BNavigatorLogic.this.m37020L0();
                    break;
            }
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: b */
        public String mo22646b() {
            return "Navi-SDK-Inpage-Init";
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20555a() {
            m38206a(501);
            m38206a(502);
            m38206a(503);
            m38206a(504);
            m38206a(505);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m37183h(boolean z10) {
        this.f34015f0 = z10;
    }

    /* JADX INFO: renamed from: b */
    private void m37048b(int i10, Bundle bundle) {
        if (SystemClock.elapsedRealtime() - this.f34030n0 < 800) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "handleActionWhenExitNavi->限制多次调用!");
                return;
            }
            return;
        }
        this.f34030n0 = SystemClock.elapsedRealtime();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38111a()) {
            enumC7268i2.m38105a("BNavigatorLogic", "handleActionWhenExitNavi,destPage:" + i10);
        }
        ProNaviStatItem.m38884L().m38916i(C5388a.m25907f().m25909a().m25933j() ? 1 : 2);
        boolean z10 = false;
        if (C5032a.m23099b().m23110b("is_open_perform_monitor", false)) {
            C5205b.m24640d().m24647b();
            C5205b.m24640d().m24649c("on_quit_nav_click");
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RouteGuide", "MapSwitchGLSurfaceView handleActionWhenExitNavi===========");
        }
        C6806g c6806g = C6806g.f32247a;
        c6806g.m34473a();
        C5388a.m25907f().m25909a().m25920a(c6806g.m34485c());
        int iM25908g = C5388a.m25908g();
        boolean zM25900b = C5388a.m25900b(iM25908g);
        C5388a.m25907f().m25909a().m25925c(iM25908g);
        C5388a.m25907f().m25909a().m25926c(zM25900b);
        C5388a.m25907f().m25909a().m25934k();
        if (C6828x.m34987a().m35169I0()) {
            C6828x.m34987a().m35173J1();
        }
        m37074h(i10);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNavigatorLogic", "handleActionWhenExitNavi  BNRoutePlaner = " + BNRoutePlaner.getInstance());
        }
        BNRoutePlaner.getInstance().m20367q();
        C7271j0.m38152d().m38199a().post(new RunnableC6981e0(zM25900b, i10));
        if (this.f34043u == null) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "handleActionWhenExitNavi mBNavigatorListener == null!!");
                return;
            }
            return;
        }
        C7405r.m39028a(8, "on_quit_nav_anim_end", System.currentTimeMillis());
        if (3 == i10) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("locate_mode", C5232a.f25532j);
            bundle2.putBoolean("walknavi", zM25900b);
            this.f34023k = BNRouteGuider.getInstance().isDestHitWanDa(false);
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "handleActionWhenExitNavi  isWanda " + this.f34023k);
            }
            bundle2.putBoolean("is_wanda", this.f34023k);
            bundle2.putBoolean("has_end_record", this.f33987D);
            bundle2.putBoolean("is_arrive_dest", this.f33999P);
            bundle2.putBoolean("end_record_ok", this.f33988E);
            bundle2.putInt("back_page_orientation", C5255k.f25691a);
            bundle2.putInt("enter_navi_from", C5232a.f25538p);
            bundle2.putBoolean("end_arrived", C5388a.m25907f().m25909a().m25933j());
            if (m37176d0()) {
                bundle2.putBoolean("navi.end.ugcpage", true);
            }
            bundle2.putInt("back_page_for_vehicle_type", m37140N());
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "handleActionWhenExitNavi  BNavConfig.pPageFrom " + C5232a.f25538p);
            }
            if (this.f28095e.m24977i()) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("BNavigatorLogic", "handleActionWhenExitNavi  isFromHiCar = BNavigator.isFromHiCar");
                }
                z10 = true;
            }
            if (this.f28095e.m24983o()) {
                bundle2.putBoolean("back_page_go_back_home", true);
                z10 = true;
            }
            if (z10) {
                bundle2.putBoolean("back_page_go_to_where", true);
            }
            bundle2.putInt("page_from_scene", this.f28095e.m24972d());
            C6827w.m34985a(bundle2);
            String str = C5044f.m23195c().f24154w.f24360l;
            boolean z11 = C5044f.m23195c().f24154w.f24359k;
            if (!TextUtils.isEmpty(str)) {
                NaviTrajectory naviTrajectoryM20627a = C4600d.m20641c().m20643a().m20627a(C4600d.m20641c().m20643a().m20628a());
                StringBuilder sb2 = new StringBuilder(str);
                try {
                    sb2.append(str.endsWith("?") ? "distance=" : "&distance=");
                    sb2.append(naviTrajectoryM20627a != null ? naviTrajectoryM20627a.mDistance : -1.0f);
                    sb2.append("&truck_type=");
                    sb2.append(C5350b.m25536f().mo25531b().f26152a);
                    sb2.append("&truck_ext=");
                    sb2.append(URLEncoder.encode(C5350b.m25536f().mo25531b().f26168q, "UTF-8"));
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
                bundle2.putString("h5Url", sb2.toString());
            } else {
                bundle2.putString("h5Url", "");
            }
            bundle2.putBoolean("truckEnd2H5ResultPage", z11);
            C4666b.m20999a(1, (Object) bundle2);
        } else if (2 == i10) {
            C4666b.m20999a(16, (Object) bundle);
        } else if (4 == i10) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("commute_from_type", 7);
            bundle3.putInt("commute_jump_type", -1);
            bundle3.putString("source_page", C5232a.f25540r);
            bundle3.putBoolean("is_from_car_pro_navi", true);
            bundle3.putInt("commute_enter_page_type", 2);
            bundle3.putInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE, m37137K());
            bundle3.putInt("route_index", BNRouteGuider.getInstance().convertToTabIndex(JNIGuidanceControl.getInstance().getSelectRouteIdx()));
            Bundle bundle4 = new Bundle();
            BNRoutePlaner.getInstance().m20357d(bundle4);
            bundle3.putString(JNISearchConst.JNI_ROUTE_MRSL, bundle4.getString("mrsl", ""));
            C5252h c5252h = this.f28095e;
            if (c5252h != null) {
                bundle3.putInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE, c5252h.m24974f());
            }
            C4666b.m20999a(35, (Object) bundle3);
        }
        C6553f.m32663s().m32690q();
        C6610a.f31289a.m33233a();
        C5205b.m24640d().m24649c("on_quit_nav_end");
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("BNavigatorLogic", "handleActionWhenExitNavi end");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m37049b(int i10, boolean z10) {
        String currentVoice;
        InterfaceC4740v interfaceC4740vM21160j;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "quitNavLogic destPage:" + i10 + " isNormalQuit" + z10);
        }
        this.f34015f0 = false;
        this.f34009Z = false;
        C6956a.f33873c = false;
        C5256l.m25012f().f25699b = false;
        C6954y.m36851z().f33846a = false;
        C6929b0.f33534B = false;
        C6929b0.f33535C = false;
        C6510d.f30575n = false;
        C7369k.m38753r().f35163s = false;
        C6926a.m36387c().m36390b();
        C6949t.m36781t().m36811q();
        C6932d.m36467f().m36474c();
        C6818n.m34704f().m34716e();
        C4627a.m20760i().m20770e();
        C6828x.m34987a().m35316l(false);
        C7008c c7008c = this.f34024k0;
        if (c7008c != null) {
            c7008c.m37249e().onDestroy();
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37222c(), false);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34022j0.m37220a(), false);
        m37084k(false);
        m37212x0();
        m37017E1();
        m37134I0();
        m37018F1();
        m37214y0();
        m37019K0();
        C4666b.m21080l0();
        C7370l.getInstance().m38779a();
        C6805f.f32242a.m34444h();
        if (C5232a.f25532j == 2 && C5256l.m25012f().m25016c()) {
            C5256l.m25012f().m25017d();
        }
        if (m37140N() == 3 && C4820j.m21710e() && (interfaceC4740vM21160j = C4678c.m21147p().m21160j()) != null) {
            interfaceC4740vM21160j.m21376P();
        }
        BNSettingManager.setQuitForExceptionInNaviMode(false);
        m37132H0();
        BNMapController.getInstance().setHighLightRoute(0, 0);
        C6936g.m36525g().m36532b(false);
        int currentRouteGPCnt = BNRouteGuider.getInstance().getCurrentRouteGPCnt();
        this.f34002S = currentRouteGPCnt;
        if (currentRouteGPCnt != 0) {
            ProNaviStatItem.m38884L().m38910e(this.f34002S);
        }
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o != null) {
            currentVoice = voiceInterfaceImplProxyM21165o.getCurrentVoice();
            voiceInterfaceImplProxyM21165o.resetDefaultVoiceForMemory();
        } else {
            currentVoice = null;
        }
        if (currentVoice == null) {
            currentVoice = "2-0";
        } else if (currentVoice.equals("9999")) {
            currentVoice = "9999";
        }
        ProNaviStatItem.m38884L().m38911e(currentVoice);
        C7396i.f35453c = (SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000;
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410273", "410273");
        String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
        if (!C7283p0.m38228d(currentUUID)) {
            ProNaviStatItem.m38884L().m38905c(JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID));
        } else {
            ProNaviStatItem.m38884L().m38905c(0L);
        }
        ProNaviStatItem.m38884L().m38917j(C7257c0.m38012a(this.f34017h));
        ProNaviStatItem.m38884L().m38932z();
        ProNaviStatItem.m38884L().m38893B();
        ProNaviStatItem.m38884L().m38892A();
        ProNaviStatItem.m38884L().m38894C();
        C7411b.m39083r().mo21702a("11.0.2.1632", String.valueOf(ProNaviStatItem.m38884L().f35324F / 1000));
        C7282p.m38198d().m38205b(101);
        C6821q.m34723c().m34725a();
        m37058d(String.valueOf(0));
        m37026R0();
        m37106u1();
        m37126E0();
        if (voiceInterfaceImplProxyM21165o != null) {
            int voicePersonality = voiceInterfaceImplProxyM21165o.getVoicePersonality();
            if (voicePersonality == 0) {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410367", "410367");
            } else if (voicePersonality == 1) {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410368", "410368");
            } else if (voicePersonality == 3) {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410388", "410388");
            } else {
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410369", "410369");
            }
        }
        C5271i.m25081i().m25092e();
        RGScreenStatusReceiver.m38609a();
        C6822r.m34746h().m34749a();
        BNRouteNearbySearchUtils.INSTANCE.stopQuery();
        C7008c c7008c2 = this.f34024k0;
        if (c7008c2 != null) {
            c7008c2.m37257m();
            this.f34024k0 = null;
        }
        C4929a.m22560i().m22581f();
        C6961e c6961e = C6961e.f33903f;
        c6961e.m36932c().m36970d();
        C6785a.m34254d().m34257b();
        C4505a.m19873a().m19879a(new C4489c("asr_e_s_quit_navi"));
        m37211x().m37360i();
        C5010c.m22980c().m22997a(true);
        C7037a.m37529b().mo37531a();
        C6938i.m36542u().m36576t();
        if (C4935d.m22596s() != null) {
            C4935d.m22596s().m22600a(2, System.currentTimeMillis() - this.f33990G);
        }
        if (C5032a.m23099b().m23110b("set_rgc_cen_freq", true)) {
            C4666b.m21070i(0);
        }
        c6961e.m36931b(false);
        C4666b.m21030b(true);
        this.f34016g0 = null;
        if (!m37031W0()) {
            C7411b.m39083r().m39094n();
            C7282p.m38198d().m38205b(C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION);
        }
        InterfaceC4705a interfaceC4705a = this.f33984A;
        if (interfaceC4705a != null) {
            interfaceC4705a.mo21226m(false);
        }
        BNRoutePlaner.getInstance().m20344a((BNRoutePlaner.InterfaceC4575f) null);
        if (i10 != 4) {
            C4983a.m22811a(1);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "quitNavLogic END");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37168b(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public void m37167b(int i10) {
        if (!BNCommSettingManager.getInstance().deviceSupportPipMode()) {
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("kpkkikkpk", "device not support");
                return;
            }
            return;
        }
        if (C7050b.m37593d() != 0) {
            EnumC7268i enumC7268i2 = EnumC7268i.MAP;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("kpkkikkpk", "is not pip mode");
                return;
            }
            return;
        }
        if (!f33983z0) {
            EnumC7268i enumC7268i3 = EnumC7268i.MAP;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("kpkkikkpk", "is not navi begin");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(RouteGuideFSM.getInstance().getCurrentGlassState())) {
            EnumC7268i enumC7268i4 = EnumC7268i.MAP;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("kpkkikkpk", "fsm not init");
                return;
            }
            return;
        }
        this.f33992I.m37398a(i10, m28777c());
    }

    /* JADX INFO: renamed from: b */
    public int m37166b(AudioManager audioManager, int i10) {
        m37042a(audioManager);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("adjustVolume Up", "volume = " + TTSPlayerControl.getCurrentVolume());
        }
        int streamVolume = audioManager.getStreamVolume(3);
        audioManager.adjustStreamVolume(3, 1, 8);
        int streamVolume2 = audioManager.getStreamVolume(3);
        int currentVolume = TTSPlayerControl.getCurrentVolume();
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGDialogsComponent").m19123a(10018).m19124a(Integer.valueOf(streamVolume2)).m19131b(Integer.valueOf(streamVolume)).m19136c(Integer.valueOf(i10)).m19138d(Integer.valueOf(currentVolume)).m19132b("volumeUp", Boolean.TRUE).m19126a();
        }
        if (EnumC4802b.FUNC_SUPPORT_TTS_VOLUME_INCREASE.m21675b()) {
            int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "adjustVolumeUpKeyDown voiceMode: " + voiceMode);
            }
            if (voiceMode == 0) {
                C7037a.m37529b().mo37532a(this.f34017h.getApplicationContext(), streamVolume, streamVolume2, true, i10, currentVolume);
            }
        }
        return streamVolume2;
    }

    /* JADX INFO: renamed from: a */
    public void m37161a(Boolean bool) {
        bool.getClass();
    }

    /* JADX INFO: renamed from: a */
    public void m37159a(InterfaceC4734o interfaceC4734o) {
        this.f34043u = interfaceC4734o;
    }

    /* JADX INFO: renamed from: a */
    public void m37158a(C1015a1 c1015a1, LifecycleOwner lifecycleOwner) {
        this.f34019i = lifecycleOwner;
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public View mo21220a(Activity activity, Bundle bundle, View view) {
        InterfaceC4706a interfaceC4706aM21159i;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("BNavigatorLogic onCreateView," + C5369b.m25766i().mo21370c());
            LogUtil.m37974e("BaiduMapScreenInfo", activity.getResources().getDisplayMetrics() + SystemInfoUtil.COMMA + activity.getResources().getConfiguration());
        }
        C4815i.m21698b().m21700a(activity);
        C5385b.m25864d().m25867b();
        C6434b.m31382a().m21406b(new C6439d(16));
        C6378a c6378a = C6378a.f29433a;
        c6378a.m31093a(activity.getResources().getConfiguration(), activity);
        this.f34017h = activity.getApplicationContext();
        this.f28095e.m24966a(bundle, C4665a.m20958c().m20959a());
        c6378a.m31102e(activity);
        c6378a.m31106g(activity);
        this.f34027m = true;
        this.f34029n = true;
        this.f34009Z = false;
        this.f34011b0 = false;
        this.f34014e0 = false;
        this.f33986C = false;
        this.f33987D = false;
        this.f33988E = false;
        this.f34015f0 = false;
        this.f34008Y = false;
        this.f33998O = true;
        if (view != null) {
            this.f33996M = view;
        }
        C5388a.m25907f().m25913d();
        C4355a.m19359a(C4665a.m20958c().m20959a()).m19361a();
        C5256l.m25012f().f25699b = false;
        m37075h1();
        C5255k.f25691a = c6378a.m31105g();
        FrameLayout frameLayout = this.f28097g;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        try {
            FrameLayout frameLayout2 = (FrameLayout) JarUtils.inflate(activity, C4662R.layout.nsdk_layout_rg_main_layout, null);
            this.f28097g = frameLayout2;
            if (frameLayout2 == null) {
                C6433a.m31364m().m31367a(enumC7268i, "mParentView == null");
                return null;
            }
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("BNavigatorLogic", "当前手机型号：" + Build.MODEL + "，isMeta20= " + m37184h0() + "， SDK_INT = " + Build.VERSION.SDK_INT + ", 云端列表: " + C5044f.m23195c().f24119c.f24261I);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                Window window = activity.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            m37171c(bundle);
            boolean zM37169b0 = m37169b0();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "isFromCarLink：" + zM37169b0);
            }
            if (!zM37169b0) {
                C6854a.m35415c().m35424c(activity);
            } else {
                C6854a.m35415c().m35418a(activity);
            }
            m37040a(activity, true);
            super.mo21221a(activity, bundle);
            C5978b c5978bMo28780f = mo28780f();
            C6936g.m36525g().m36527a(c5978bMo28780f);
            m37138L().m37271a(c5978bMo28780f);
            C6828x.m34987a().m35236a(c5978bMo28780f);
            C6828x.m34987a().m35228a(m28777c(), this.f28097g, this.f33996M, this.f28096f, c6378a.m31105g(), m28781g().mo26133a(activity, c6378a.m31105g()));
            this.f33992I.m37399a(this.f34017h, this.f28097g);
            super.mo21220a(activity, bundle, view);
            C7051c.m37632a(c5978bMo28780f);
            m37047a1();
            C6739b.m33902a(c5978bMo28780f);
            C7271j0.m38152d().m38201a(this.f34038r0);
            C7271j0.m38152d().m38205b(501);
            C6851a.m35113X1().m35235a(new C6979d0());
            m37087l(C4547a.getInstance().m20136a(BNCommSettingManager.getInstance().getNaviDayAndNightMode()));
            enumC7268i.m38104a("current TTS volume:" + TTSPlayerControl.getCurrentVolume());
            if (C4820j.m21710e() && (interfaceC4706aM21159i = C4678c.m21147p().m21159i()) != null && !C7255b0.m38005s()) {
                interfaceC4706aM21159i.m21232a(new C6970a());
                interfaceC4706aM21159i.m21230a();
            }
            if (c6378a.m31113n()) {
                C7411b.m39083r().m39089b("w.s.1.1");
            }
            BNMapController.getInstance().enterNavi();
            C7411b.m39083r().mo21702a("11.0.2.1601", c6378a.m31105g() + "");
            return this.f28097g;
        } catch (Exception e10) {
            this.f28097g = null;
            C6433a.m31364m().m31367a(EnumC7268i.PRO_NAV, "onCreateViewException" + e10.getLocalizedMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37040a(Activity activity, boolean z10) {
        Log.i("xiaomi", "invoke setShowWhenLocked");
        if (C5232a.f25532j == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "setShowWhenLocked->NE_Locate_Mode_RouteDemoGPS!return!!");
                return;
            }
            return;
        }
        if (m37135J() != 1) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "setShowWhenLocked->非正常导航场景，否则不需要该功能");
                return;
            }
            return;
        }
        if (C5232a.f25538p != 6) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNavigatorLogic", "setShowWhenLocked->非OpenApi进入，不需要该功能");
                return;
            }
            return;
        }
        if (!C5044f.m23195c().f24119c.f24271S) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("BNavigatorLogic", "setShowWhenLocked->showWhenLocked=false!!!return!!");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("BNavigatorLogic", "setShowWhenLocked-> isVivo:" + C7290t.m38294j() + "， isHuawei：" + C4666b.m20985W() + ",isXiaoMi:" + C7290t.m38295k());
        }
        Log.i("xiaomi", "setShowWhenLocked isXiaoMi:" + C7290t.m38295k());
        if (C7290t.m38294j() || C4666b.m20985W() || C7290t.m38295k()) {
            Log.i("xiaomi", "start setShowWhenLocked");
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 28) {
                    activity.setShowWhenLocked(z10);
                } else if (i10 >= 27) {
                    if (z10) {
                        activity.getWindow().addFlags(524288);
                    } else {
                        activity.getWindow().clearFlags(524288);
                    }
                }
            } catch (Exception e10) {
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    LogUtil.printException("setShowWhenLocked", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37157a(int i10, boolean z10, Bundle bundle) {
        f33983z0 = false;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.printCallStack();
        }
        m37098q1();
        C7411b.m39083r().m39086a("3.v.b", z10 ? "1" : "0", String.valueOf(i10));
        if (z10) {
            TTSPlayerControl.stopVoiceTTSOutput();
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("BNavigatorLogic", "forceQuitNav: destPage --> " + i10);
            }
            m37074h(i10);
            BNRoutePlaner.getInstance().m20367q();
            m37049b(i10, false);
        } else {
            m37048b(i10, bundle);
        }
        if (C4666b.m20967E()) {
            C4666b.m21045d(false);
            if (TTSPlayerControl.getTTSState() == 3) {
                TTSPlayerControl.resumeVoiceTTSOutput();
            }
            C7411b.m39083r().mo21702a("b.a.4", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
        BNSettingManager.unregisterOnSharedPreferenceChangeListener(this.f33995L);
    }

    /* JADX INFO: renamed from: a */
    private String m37037a(int i10, int i11) {
        if (i11 == 5300) {
            return C7080b.m37807g(C4662R.string.nsdk_vdr_intercept_recal_route_tip);
        }
        if (i11 == 5301) {
            return C7080b.m37807g(C4662R.string.nsdk_intercept_pre_yawing_route_tip);
        }
        return C7080b.m37807g(i10);
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public void mo21221a(Context context, Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m37039a(RoutePlanNode routePlanNode) {
        if (routePlanNode == null) {
            return null;
        }
        String strM38263c = C7286r.m38263c(((double) routePlanNode.getLongitudeE6()) / 100000.0d, ((double) routePlanNode.getLatitudeE6()) / 100000.0d);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loc", strM38263c);
            jSONObject.put("city_id", routePlanNode.getDistrictID());
            jSONObject.put("uid", routePlanNode.getUID());
            jSONObject.put("name", routePlanNode.getName());
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m37038a(boolean z10, boolean z11) {
        if (!z10) {
            return "未知路";
        }
        String strM22480a = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22480a(z11);
        return !TextUtils.isEmpty(strM22480a) ? strM22480a : "未知路";
    }

    /* JADX INFO: renamed from: a */
    private void m37041a(Configuration configuration, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("BNavigatorLogic", "onConfigurationChanged changed to " + configuration.orientation + "old:" + C5255k.f25691a + "，" + z10);
        }
        if (m28776b("RGSmallScreenUi")) {
            super.m28773a(configuration, this.f28097g);
        } else {
            m37050b(configuration, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37155a(int i10, Bundle bundle) {
        C4919y c4919y;
        ArrayList<C4918x> arrayListM22436g;
        C4918x c4918x;
        GeoPoint geoPoint;
        if (C5415a.m26041k().m26058h()) {
            boolean z10 = false;
            if (C5415a.m26041k().m26054e() > -1) {
                BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
                BNMapController.getInstance().updateLayer(4);
                if (C5415a.m26041k().m26054e() == i10) {
                    C6828x.m34987a().m35245a0();
                    C6828x.m34987a().m35288f0();
                    C6828x.m34987a().m35171J();
                    C5416b.m26061p().m26079e(false);
                    C5416b.m26061p().m26073b(false);
                    C5416b.m26061p().m26071a(false);
                    C5415a.m26041k().m26060j();
                    return;
                }
                C5415a.m26041k().m26060j();
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.TOUCH_MAP);
            List<C4919y> listM22473d = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22473d();
            if (listM22473d == null || listM22473d.size() < 1 || (c4919y = listM22473d.get(0)) == null || (arrayListM22436g = c4919y.m22436g()) == null || i10 < 0 || i10 >= arrayListM22436g.size() || (geoPoint = (c4918x = arrayListM22436g.get(i10)).f23491k) == null || !geoPoint.isValid()) {
                return;
            }
            if (TextUtils.isEmpty(c4918x.f23487g)) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "handleBkgClick return searchPoi mAddress is null");
                    return;
                }
                return;
            }
            if (EnumC5120b.INSTANCE.m23676c(c4918x.f23491k)) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("BNavigatorLogic", "handleBkgClick return isViaPoint");
                    return;
                }
                return;
            }
            int i11 = (bundle == null || !bundle.containsKey(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE)) ? 0 : bundle.getInt(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE);
            c4918x.f23502v = i11;
            if (bundle != null && bundle.containsKey(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL)) {
                z10 = bundle.getBoolean(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL);
            }
            c4918x.f23503w = z10;
            C7411b.m39083r().m39087a("3.5.3.4", String.valueOf(i11 + 1), null, null);
            if (z10) {
                C7411b.m39083r().m39087a("2.a.a", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            }
            BNMapController.getInstance().focusItem(4, i10, true);
            C5416b.m26061p().m26068a(c4918x.f23491k);
            C5416b.m26061p().m26066a(c4918x);
            C6828x.m34987a().m35191P1();
            C6828x.m34987a().m35367y1();
            C5415a.m26041k().m26051c(i10);
            return;
        }
        C7411b.m39083r().m39087a("3.p.2", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        C6807h.m34492i().m34496a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m37160a(C4913s c4913s) {
        GeoPoint geoPoint;
        if (C5415a.m26041k().m26058h()) {
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            BNMapController.getInstance().updateLayer(4);
        }
        C6828x.m34987a().m35245a0();
        C6828x.m34987a().m35288f0();
        C5416b.m26061p().m26079e(false);
        C5416b.m26061p().m26073b(false);
        C5415a.m26041k().m26060j();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.TOUCH_MAP);
        if (c4913s == null || TextUtils.isEmpty(c4913s.f23443a) || (geoPoint = c4913s.f23446d) == null || !geoPoint.isValid()) {
            return;
        }
        if (EnumC5120b.INSTANCE.m23676c(c4913s.f23446d)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "handleBkgClick return isViaPoint");
                return;
            }
            return;
        }
        C5416b.m26061p().m26068a(c4913s.f23446d);
        C5416b.m26061p().m26065a(c4913s);
        C6828x.m34987a().m35191P1();
        C6828x.m34987a().m35158E1();
        C7411b.m39083r().m39087a("3.g.3.1", BNRouteNearbySearchUtils.getRouteAroundOpsTypeByStyleId(c4913s.f23445c), null, null);
    }

    /* JADX INFO: renamed from: a */
    public void m37156a(int i10, boolean z10) {
        boolean z11;
        if (i10 > 4) {
            i10 = -1;
            z11 = false;
        } else {
            z11 = true;
        }
        C6954y.m36851z().f33846a = false;
        String strValueOf = String.valueOf(C6954y.m36851z().f33863r);
        int iM36873j = C6954y.m36851z().m36873j();
        C6823s.m34780f0().m34888c(103, true);
        if (i10 == 3) {
            C7411b.m39083r().m39087a("3.s.7", String.valueOf(iM36873j), z10 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "0", strValueOf);
            m37154a(C6954y.m36851z().m36874k());
            C6823s.m34780f0().m34857a(true, i10);
            return;
        }
        C6823s.m34780f0().m34857a(false, i10);
        C6823s.m34780f0().m34818O();
        C7411b.m39083r().m39087a("3.s.7", String.valueOf(iM36873j), z10 ? "3" : "1", strValueOf);
        if (z11) {
            String strM37807g = C7080b.m37807g(C4662R.string.asr_rg_switch_route_cancel);
            if (z10) {
                TTSPlayerControl.playXDTTSText(strM37807g, 1);
            } else {
                TTSPlayerControl.playTTS(strM37807g, 1);
            }
        }
        if (iM36873j == 9) {
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_weak_fast_route_no"));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37154a(int i10) {
        if (i10 < 0) {
            return;
        }
        C6818n.m34704f().m34706a(i10);
        BNMapController.getInstance().updateLayer(10);
        BNMapController.getInstance().clearLayer(23);
    }

    /* JADX INFO: renamed from: a */
    public void m37163a(String str, boolean z10, Bundle bundle) {
        if (C5415a.m26041k().m26058h()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavigatorLogic", "showUgcDetailViewSource return by isRouteSearchMode");
                return;
            }
            return;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNavigatorLogic", "showUgcDetailViewSource return isyawing");
                return;
            }
            return;
        }
        if (!z10) {
            Context context = this.f34017h;
            if (context != null) {
                TipTool.onCreateToastDialog(context, "感谢您的反馈，我们将尽快处理");
                return;
            }
            return;
        }
        if (C4338e.m19198E().m19259t()) {
            return;
        }
        this.f34005V = str;
        this.f34006W = bundle;
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGUgcComponent").m19123a(10009).m19124a((Object) str).m19131b(bundle).m19136c(Boolean.FALSE).m19126a();
        }
    }

    @Override // com.baidu.navisdk.pronavi.page.C5920c
    /* JADX INFO: renamed from: a */
    public void mo28790a(Bundle bundle) {
        super.mo28790a(bundle);
        if (!C7080b.m37800b() && C6784b.m34169g0().m34220c() != null) {
            C4666b.m21006a(C6784b.m34169g0().m34220c().getWindow(), C7080b.m37800b());
        }
        this.f34029n = true;
        this.f34010a0 = true;
        String string = (bundle == null || !bundle.containsKey("from_page")) ? null : bundle.getString("from_page");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavigatorLogic", "onNavPageToTop -> bundle = " + bundle + ", " + string);
        }
        C6828x.m34987a().m35238a(string);
        if (!C7283p0.m38228d(string)) {
            if (string.equals("componentPanoClose")) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onNavPageToTop -> FROM_COMPONENT_PANO");
                }
            } else if (string.equals("location_share")) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onNavPageToTop -> FROM_LOCATION_SHARE");
                }
            } else if (string.equals("car_owner_plate_setting")) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNavigatorLogic", "onNavPageToTop -> FROM_CAR_OWNER_PLATE_SETTING");
                }
                C6784b c6784bM34169g0 = C6784b.m34169g0();
                if (c6784bM34169g0 != null && c6784bM34169g0.m34236m() != null) {
                    c6784bM34169g0.m34236m().m37253i().m34953b();
                }
            }
        }
        C5231f.m24805o().onForeground();
        C6741d.m33915k().m33932h();
        C5129c.m23769b();
        C4505a.m19873a().m19879a(new C4489c("asr_e_s_back_to_navi"));
    }

    /* JADX INFO: renamed from: a */
    public int m37153a(AudioManager audioManager, int i10) {
        m37042a(audioManager);
        int streamVolume = audioManager.getStreamVolume(3);
        audioManager.adjustStreamVolume(3, -1, 8);
        int streamVolume2 = audioManager.getStreamVolume(3);
        int currentVolume = TTSPlayerControl.getCurrentVolume();
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGDialogsComponent").m19123a(10018).m19124a(Integer.valueOf(streamVolume2)).m19131b(Integer.valueOf(streamVolume)).m19136c(Integer.valueOf(i10)).m19138d(Integer.valueOf(currentVolume)).m19132b("volumeUp", Boolean.FALSE).m19126a();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("adjustVolume Down", "volume = " + currentVolume);
        }
        if (EnumC4802b.FUNC_SUPPORT_TTS_VOLUME_INCREASE.m21675b()) {
            C7037a.m37529b().mo37532a(this.f34017h.getApplicationContext(), streamVolume, streamVolume2, false, i10, currentVolume);
        }
        return streamVolume2;
    }

    /* JADX INFO: renamed from: a */
    private void m37042a(AudioManager audioManager) {
        audioManager.adjustStreamVolume(3, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m37162a(String str, String str2, double d10, double d11, int i10) {
        C6813d.m34556K().m34613a(str, str2, d10, d11, i10);
    }
}
