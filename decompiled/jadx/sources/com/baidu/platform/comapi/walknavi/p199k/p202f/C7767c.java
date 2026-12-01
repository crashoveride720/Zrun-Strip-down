package com.baidu.platform.comapi.walknavi.p199k.p202f;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.WinRound;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.adapter.IWMoreNPCModelOnClickListener;
import com.baidu.mapapi.walknavi.adapter.IWNPCEngineInitListener;
import com.baidu.mapapi.walknavi.adapter.IWNPCLoadAndInitListener;
import com.baidu.mapapi.walknavi.model.BaseNpcModel;
import com.baidu.mapapi.walknavi.model.C3924a;
import com.baidu.mapapi.walknavi.model.C3925b;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p186g.C7709a;
import com.baidu.platform.comapi.walknavi.p186g.C7713e;
import com.baidu.platform.comapi.walknavi.p186g.C7714f;
import com.baidu.platform.comapi.walknavi.p186g.InterfaceC7710b;
import com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7746g;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.p199k.C7760c;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7763b;
import com.baidu.platform.comapi.walknavi.p199k.p203g.C7769b;
import com.baidu.platform.comapi.walknavi.widget.DialogC7780b;
import com.baidu.platform.comapi.wnplatform.ArSoDownLoader;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p220m.C7831a;
import com.baidu.platform.comapi.wnplatform.p223p.AbstractViewOnClickListenerC7862m;
import com.baidu.platform.comapi.wnplatform.p223p.C7850a;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.C7861l;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.baidu.platform.comapi.wnplatform.tts.C7875c;
import com.baidu.platform.comjni.jninative.tts.WNaviTTSPlayer;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7767c extends AbstractC7766b implements CompoundButton.OnCheckedChangeListener, InterfaceC7710b {

    /* JADX INFO: renamed from: A */
    private RelativeLayout f37676A;

    /* JADX INFO: renamed from: B */
    private RelativeLayout f37677B;

    /* JADX INFO: renamed from: D */
    private int f37679D;

    /* JADX INFO: renamed from: E */
    private ImageView f37680E;

    /* JADX INFO: renamed from: F */
    private RelativeLayout f37681F;

    /* JADX INFO: renamed from: H */
    private ImageView f37683H;

    /* JADX INFO: renamed from: I */
    Animation f37684I;

    /* JADX INFO: renamed from: J */
    Animation f37685J;

    /* JADX INFO: renamed from: M */
    private String f37688M;

    /* JADX INFO: renamed from: O */
    private RelativeLayout f37690O;

    /* JADX INFO: renamed from: P */
    private TextView f37691P;

    /* JADX INFO: renamed from: Q */
    private int f37692Q;

    /* JADX INFO: renamed from: R */
    private String f37693R;

    /* JADX INFO: renamed from: T */
    private DialogC7780b f37695T;

    /* JADX INFO: renamed from: U */
    private IWMoreNPCModelOnClickListener f37696U;

    /* JADX INFO: renamed from: V */
    private IWNPCLoadAndInitListener f37697V;

    /* JADX INFO: renamed from: b */
    private RelativeLayout f37703b;

    /* JADX INFO: renamed from: b0 */
    private C3925b f37704b0;

    /* JADX INFO: renamed from: c */
    private Context f37705c;

    /* JADX INFO: renamed from: c0 */
    private C3924a f37706c0;

    /* JADX INFO: renamed from: d */
    private View f37707d;

    /* JADX INFO: renamed from: e */
    private C7759b f37709e;

    /* JADX INFO: renamed from: e0 */
    private C7760c f37710e0;

    /* JADX INFO: renamed from: g */
    private View f37713g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f37715h;

    /* JADX INFO: renamed from: i */
    private ImageView f37717i;

    /* JADX INFO: renamed from: i0 */
    CheckBox f37718i0;

    /* JADX INFO: renamed from: j */
    private ImageButton f37719j;

    /* JADX INFO: renamed from: j0 */
    CheckBox f37720j0;

    /* JADX INFO: renamed from: k0 */
    CheckBox f37722k0;

    /* JADX INFO: renamed from: l0 */
    Button f37724l0;

    /* JADX INFO: renamed from: m0 */
    View f37726m0;

    /* JADX INFO: renamed from: n */
    private int f37727n;

    /* JADX INFO: renamed from: n0 */
    ImageView f37728n0;

    /* JADX INFO: renamed from: o0 */
    private final View.OnClickListener f37730o0;

    /* JADX INFO: renamed from: p0 */
    final Runnable f37732p0;

    /* JADX INFO: renamed from: q */
    private RelativeLayout f37733q;

    /* JADX INFO: renamed from: q0 */
    final Runnable f37734q0;

    /* JADX INFO: renamed from: r */
    private RelativeLayout f37735r;

    /* JADX INFO: renamed from: s */
    private ImageButton f37736s;

    /* JADX INFO: renamed from: t */
    private TextView f37737t;

    /* JADX INFO: renamed from: u */
    private View f37738u;

    /* JADX INFO: renamed from: v */
    private RelativeLayout f37739v;

    /* JADX INFO: renamed from: w */
    private ImageView f37740w;

    /* JADX INFO: renamed from: x */
    private TextView f37741x;

    /* JADX INFO: renamed from: y */
    private boolean f37742y;

    /* JADX INFO: renamed from: z */
    private RelativeLayout f37743z;

    /* JADX INFO: renamed from: f */
    private Handler f37711f = new Handler();

    /* JADX INFO: renamed from: k */
    private final int f37721k = 1;

    /* JADX INFO: renamed from: l */
    private final int f37723l = 2;

    /* JADX INFO: renamed from: m */
    private final int f37725m = 3;

    /* JADX INFO: renamed from: o */
    private int f37729o = 1;

    /* JADX INFO: renamed from: p */
    private int f37731p = 1;

    /* JADX INFO: renamed from: C */
    private ImageView f37678C = null;

    /* JADX INFO: renamed from: G */
    private boolean f37682G = false;

    /* JADX INFO: renamed from: K */
    private AlphaAnimation f37686K = new AlphaAnimation(1.0f, LlmConfig.TEMPERATURE_MIN);

    /* JADX INFO: renamed from: L */
    private AlphaAnimation f37687L = new AlphaAnimation(LlmConfig.TEMPERATURE_MIN, 1.0f);

    /* JADX INFO: renamed from: N */
    private boolean f37689N = false;

    /* JADX INFO: renamed from: S */
    private boolean f37694S = false;

    /* JADX INFO: renamed from: W */
    private boolean f37698W = true;

    /* JADX INFO: renamed from: X */
    private long f37699X = 0;

    /* JADX INFO: renamed from: Y */
    private boolean f37700Y = true;

    /* JADX INFO: renamed from: Z */
    private boolean f37701Z = false;

    /* JADX INFO: renamed from: a0 */
    private boolean f37702a0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f37708d0 = true;

    /* JADX INFO: renamed from: f0 */
    private TextView f37712f0 = null;

    /* JADX INFO: renamed from: g0 */
    private View f37714g0 = null;

    /* JADX INFO: renamed from: h0 */
    private TextView f37716h0 = null;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$a */
    public class a implements y {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BaseNpcModel f37744a;

        public a(BaseNpcModel baseNpcModel) {
            this.f37744a = baseNpcModel;
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c.y
        public void onFail() {
            if (C7767c.this.f37697V != null) {
                C7713e.m41203d().m41222e("");
                C7767c.this.m41734a(true);
                C7699b.m41013m().m41116r().m41920a(0, 0);
                C7767c.this.m41705f();
                C7767c.this.f37697V.onFail();
            }
            C7767c.this.f37683H.setImageBitmap(BitmapFactory.decodeResource(C7865a.m42388e(), C3594R.drawable.wsdk_npc_drawer_img_default));
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c.y
        public void onSuccess() {
            if (C7767c.this.f37697V != null) {
                C7767c.this.f37697V.onSuccess();
            }
            C7767c.this.f37683H.setImageBitmap(this.f37744a.getIcon());
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$b */
    public class b implements DialogC7780b.c {
        public b() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$c */
    public class c implements DialogC7780b.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37747a;

        public c(String str) {
            this.f37747a = str;
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            C7767c.this.m41733a(this.f37747a, (y) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$d */
    public class d implements Animation.AnimationListener {
        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7767c.this.f37733q.clearAnimation();
            C7767c.this.f37733q.setVisibility(8);
            C7767c.this.f37677B.clearAnimation();
            C7767c.this.f37677B.setVisibility(8);
            C7767c.this.f37735r.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7767c.this.f37705c == null) {
                return;
            }
            C7767c.this.f37676A.setAnimation(C7865a.m42383c(C7767c.this.f37705c, C3594R.anim.wsdk_anim_rg_down_out));
            C7767c.this.f37676A.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7699b.m41013m().m41118t() == 4) {
                C7767c.this.f37718i0.setChecked(false);
            } else {
                boolean zM42361a = C7699b.m41013m().m41121w().m42361a("WALKNAVI_VOICE_ON_OFF", true);
                C7767c c7767c = C7767c.this;
                if (zM42361a) {
                    c7767c.f37718i0.setChecked(true);
                } else {
                    c7767c.f37718i0.setChecked(false);
                }
            }
            boolean zM42361a2 = C7699b.m41013m().m41121w().m42361a("WALKNAVI_STREET_POI_ON_OFF", true);
            C7767c c7767c2 = C7767c.this;
            if (zM42361a2) {
                c7767c2.f37720j0.setChecked(true);
            } else {
                c7767c2.f37720j0.setChecked(false);
            }
            boolean zM42361a3 = C7699b.m41013m().m41121w().m42361a("WALKNAVI_THREED_MAP_ON_OFF", true);
            C7767c c7767c3 = C7767c.this;
            if (zM42361a3) {
                c7767c3.f37722k0.setChecked(true);
            } else {
                c7767c3.f37722k0.setChecked(false);
            }
            try {
                C7767c.this.f37676A.setAnimation(C7865a.m42383c(C7767c.this.f37705c, C3594R.anim.wsdk_anim_rg_down_in));
            } catch (Exception unused) {
            }
            C7767c.this.f37676A.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$g */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37752a;

        public g(String str) {
            this.f37752a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7699b.m41013m().m41116r().m41923a(true);
            C7767c.this.m41694c(this.f37752a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$h */
    public class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37754a;

        public h(String str) {
            this.f37754a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7699b.m41013m().m41116r().m41923a(true);
            C7767c.this.m41699d(this.f37754a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$i */
    public class i implements Runnable {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$i$a */
        public class a implements y {
            public a() {
            }

            @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c.y
            public void onFail() {
                if (C7767c.this.f37697V != null) {
                    C7713e.m41203d().m41222e("");
                    C7767c.this.m41734a(true);
                    C7699b.m41013m().m41116r().m41920a(0, 0);
                    C7767c.this.m41705f();
                    C7767c.this.f37697V.onFail();
                }
            }

            @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c.y
            public void onSuccess() {
                if (C7767c.this.f37697V != null) {
                    C7767c.this.f37697V.onSuccess();
                }
            }
        }

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7767c.this.f37698W) {
                C7767c.this.f37698W = false;
                String strM42360a = C7699b.m41013m().m41121w().m42360a("walknavi_current_npc_token", "");
                if (!TextUtils.isEmpty(strM42360a) && C7767c.this.m41691b(strM42360a)) {
                    C7767c.this.m41733a(strM42360a, new a());
                    return;
                }
            } else if (!TextUtils.isEmpty(C7713e.m41203d().m41218c())) {
                C7767c.this.m41744q();
                return;
            }
            C7713e.m41203d().m41222e("");
            C7767c.this.m41734a(true);
            C7699b.m41013m().m41116r().m41920a(0, 0);
            C7767c.this.m41705f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$k */
    public class k implements ArSoDownLoader.ISoDownLoadCallBack {
        public k() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.ArSoDownLoader.ISoDownLoadCallBack
        /* JADX INFO: renamed from: a */
        public void mo17198a() {
            C7767c.this.m41739i();
            if (C7767c.this.f37709e != null) {
                C7767c.this.f37709e.m41599f(1);
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.ArSoDownLoader.ISoDownLoadCallBack
        /* JADX INFO: renamed from: b */
        public void mo17199b() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$n */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7713e.m41203d().m41233o();
            C7713e.m41203d().m41210a(false);
            C7713e.m41203d().m41215b("\npod_node:stop_action(id_play_music)\nid_play_music = pod_node:play_audio(\"res/media/tap1.mp3\", -1, 0)\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"turnAndSayHi\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 1\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\ncurrent_scene:set_event_handler(0, 0)\nparam._repeat_count = 1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onTurnAndSayHiPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onTurnAndSayHiPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"turnAndSayHi\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "turnAndSayHi");
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$o */
    public class o extends AbstractViewOnClickListenerC7862m {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C7760c f37768b;

        public o(C7760c c7760c) {
            this.f37768b = c7760c;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p223p.AbstractViewOnClickListenerC7862m
        /* JADX INFO: renamed from: a */
        public void mo41750a(View view) {
            if (PermissionUtils.getInstance().isWalkARNaviAuthorized() || C7767c.this.f37705c == null) {
                C7767c.this.m41707g();
            } else {
                Toast.makeText(C7767c.this.f37705c, C7865a.m42379b(C7767c.this.f37705c, this.f37768b.m41613G0()), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$p */
    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7767c.this.f37680E != null) {
                C7767c.this.f37680E.performClick();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$q */
    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7831a.m42177a().m42180a("FootNaviPG.turnDire");
            C7799a.m42019c("yang13", "loc click:" + C7756c.m41524r());
            if (C7756c.m41524r() == EnumC7755b.GUIDING_TO_SEGMENTBROWSE) {
                C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
                C7699b.m41013m().m41116r().m41978x();
                C7767c.this.m41737c(true);
                return;
            }
            int i10 = C7767c.this.f37727n;
            if (i10 == 1) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
            } else if (i10 == 2) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D);
            } else {
                if (i10 != 3) {
                    return;
                }
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$r */
    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7767c.this.f37709e != null) {
                C7767c.this.f37709e.mo40284q();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$s */
    public class s implements View.OnClickListener {
        public s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7767c.this.f37709e != null) {
                C7767c.this.f37709e.mo40284q();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$t */
    public class t implements View.OnClickListener {
        public t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7767c.this.m41723t();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$u */
    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7767c.this.f37705c == null) {
                return;
            }
            C7767c.this.f37676A.setAnimation(AnimationUtils.loadAnimation(C7767c.this.f37705c, C3594R.anim.wsdk_anim_rg_down_out));
            C7767c.this.f37676A.setVisibility(8);
            C7767c.this.f37739v.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$v */
    public class v implements IWNPCEngineInitListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37776a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f37777b;

        public v(String str, String str2) {
            this.f37776a = str;
            this.f37777b = str2;
        }

        @Override // com.baidu.mapapi.walknavi.adapter.IWNPCEngineInitListener
        public void onFail(String str) {
            if (C7767c.this.f37697V != null) {
                C7767c.this.f37697V.onFail();
            }
        }

        @Override // com.baidu.mapapi.walknavi.adapter.IWNPCEngineInitListener
        public void onSuccess() {
            C7767c.this.m41689b(this.f37776a, this.f37777b);
            C7699b.m41013m().m41121w().m42362b(this.f37776a, this.f37777b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$w */
    public interface w {
        /* JADX INFO: renamed from: a */
        void mo41748a(int i10);

        /* JADX INFO: renamed from: a */
        void mo41749a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$x */
    public static class x implements C7714f.c {

        /* JADX INFO: renamed from: a */
        private WeakReference<AbstractC7766b> f37779a;

        public x(AbstractC7766b abstractC7766b) {
            this.f37779a = null;
            this.f37779a = new WeakReference<>(abstractC7766b);
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.C7714f.c
        /* JADX INFO: renamed from: a */
        public void mo41267a(C7714f.d dVar) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$y */
    public interface y {
        void onFail();

        void onSuccess();
    }

    public C7767c(Context context, C7759b c7759b, View view, C7760c c7760c) {
        ImageView imageView;
        ImageView imageView2;
        f fVar = new f();
        this.f37730o0 = fVar;
        this.f37732p0 = new i();
        this.f37734q0 = new n();
        this.f37705c = context;
        this.f37707d = view;
        this.f37710e0 = c7760c;
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f37705c, C3594R.anim.wsdk_anim_rg_down_out);
        this.f37684I = animationLoadAnimation;
        animationLoadAnimation.setFillAfter(true);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f37705c, C3594R.anim.wsdk_anim_rg_down_in);
        this.f37685J = animationLoadAnimation2;
        animationLoadAnimation2.setFillAfter(true);
        this.f37686K.setDuration(300L);
        this.f37687L.setDuration(300L);
        this.f37709e = c7759b;
        this.f37713g = view.findViewById(C3594R.id.ar_mode_enter_mask);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C3594R.id.normal_layout);
        this.f37677B = relativeLayout;
        relativeLayout.setVisibility(0);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C3594R.id.common_switch_panel);
        this.f37676A = relativeLayout2;
        m41677a(relativeLayout2);
        m41693c(view);
        ImageView imageView3 = (ImageView) view.findViewById(C3594R.id.ar_entry);
        this.f37680E = imageView3;
        imageView3.setImageDrawable(C7865a.m42371a(context, c7760c.m41643k0()));
        if (!C7699b.m41013m().m41027N() || this.f37680E == null) {
            ImageView imageView4 = this.f37680E;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
        } else if (C7699b.m41013m().m41116r().m41974t()) {
            this.f37680E.setVisibility(8);
        } else {
            if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getShowImageToAR() || (imageView2 = this.f37680E) == null) {
                this.f37680E.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
            if (walkNaviDisplayOptionM41022I != null && walkNaviDisplayOptionM41022I.getImageToAR() != null && (imageView = this.f37680E) != null) {
                imageView.setImageBitmap(walkNaviDisplayOptionM41022I.getImageToAR());
            }
        }
        this.f37680E.setOnClickListener(new o(c7760c));
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(C3594R.id.ar_entry_tip);
        this.f37681F = relativeLayout3;
        relativeLayout3.setOnClickListener(new p());
        this.f37715h = (RelativeLayout) view.findViewById(C3594R.id.bnav_rg_location_layout);
        ImageView imageView5 = (ImageView) view.findViewById(C3594R.id.bnav_rg_btn_location);
        this.f37717i = imageView5;
        imageView5.setOnClickListener(new q());
        m41676a(view);
        this.f37740w.setOnClickListener(new r());
        this.f37738u.setOnClickListener(new s());
        this.f37742y = true;
        this.f37690O.setOnClickListener(new t());
        this.f37743z.setOnClickListener(fVar);
        this.f37736s.setOnClickListener(fVar);
        RelativeLayout relativeLayout4 = (RelativeLayout) view.findViewById(C3594R.id.normal_panel_top_ly);
        this.f37739v = relativeLayout4;
        relativeLayout4.setOnClickListener(new u());
    }

    /* JADX INFO: renamed from: b */
    private void m41687b(View view) {
        if (view != null) {
            this.f37740w = (ImageView) view.findViewById(C3594R.id.bnav_rg_bar_icon);
            this.f37738u = view.findViewById(C3594R.id.bnav_rg_bar_quit);
            this.f37741x = (TextView) view.findViewById(C3594R.id.bnav_rg_bar_tv);
            this.f37737t = (TextView) view.findViewById(C3594R.id.bnav_rg_bar_text);
            this.f37691P = (TextView) view.findViewById(C3594R.id.normal_remain);
            this.f37690O = (RelativeLayout) view.findViewById(C3594R.id.bottom_bar_ly);
            this.f37736s = (ImageButton) view.findViewById(C3594R.id.bnav_rg_bar_more);
            this.f37743z = (RelativeLayout) view.findViewById(C3594R.id.bnav_rg_bar_more_ly);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m41700d(boolean z10) {
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        MapStatus.Builder builder = new MapStatus.Builder();
        if (mapStatusM42439d == null) {
            return;
        }
        if (z10) {
            OverLookingMode overLookingMode = OverLookingMode.OverLooking_3D;
            builder.overlook(overLookingMode.getValue());
            C7699b.m41013m().m41073a(overLookingMode);
        } else {
            OverLookingMode overLookingMode2 = OverLookingMode.OverLooking_2D;
            builder.overlook(overLookingMode2.getValue());
            C7699b.m41013m().m41073a(overLookingMode2);
        }
        C7699b.m41013m().m41117s().m42429a(mapStatusM42439d, FeatureCodes.f14127VO);
    }

    /* JADX INFO: renamed from: e */
    private void m41703e(String str) {
        String strM41218c = C7713e.m41203d().m41218c();
        ArrayList<C7709a> arrayListM41025L = C7699b.m41013m().m41025L();
        if (arrayListM41025L != null) {
            for (int i10 = 0; i10 < arrayListM41025L.size(); i10++) {
                if (!TextUtils.isEmpty(strM41218c) && TextUtils.equals(strM41218c, arrayListM41025L.get(i10).m41182a())) {
                    String strM41188c = arrayListM41025L.get(i10).m41188c();
                    String strM41190d = arrayListM41025L.get(i10).m41190d();
                    if (TextUtils.isEmpty(strM41188c) || TextUtils.isEmpty(strM41190d)) {
                        C7699b.m41013m().m41116r().m41920a(0, 0);
                    } else {
                        try {
                            C7699b.m41013m().m41116r().m41920a(Integer.parseInt(strM41188c), Integer.parseInt(strM41190d));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if (C7713e.m41203d().m41224f()) {
            C7713e.m41203d().m41230l();
            this.f37711f.postDelayed(new h(str), 500L);
            return;
        }
        C7713e.m41203d().m41206a(this);
        new FrameLayout.LayoutParams(-1, (m41712l() / 9) * 9);
        C7713e.m41203d().m41213b().setZOrderOnTop(true);
        C7713e.m41203d().m41213b().setFrameRate(30);
        C7713e.m41203d().m41230l();
        this.f37711f.postDelayed(new g(str), 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m41705f() {
        ImageView imageView;
        if (this.f37683H == null) {
            return;
        }
        String strM41218c = C7713e.m41203d().m41218c();
        if (TextUtils.isEmpty(strM41218c)) {
            this.f37683H.setVisibility(0);
            WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
            if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getImageNPC() == null || (imageView = this.f37683H) == null) {
                this.f37683H.setImageDrawable(C7865a.m42371a(this.f37705c, C3594R.drawable.wsdk_icon_classic));
                return;
            } else {
                imageView.setImageBitmap(walkNaviDisplayOptionM41022I.getImageNPC());
                return;
            }
        }
        C7709a c7709aM41040a = C7699b.m41013m().m41040a(strM41218c);
        if (c7709aM41040a == null) {
            return;
        }
        Bitmap bitmapM41186b = c7709aM41040a.m41186b();
        ImageView imageView2 = this.f37683H;
        if (bitmapM41186b != null) {
            imageView2.setVisibility(0);
            this.f37683H.setImageBitmap(bitmapM41186b);
        } else {
            imageView2.setVisibility(0);
            this.f37683H.setImageDrawable(C7865a.m42371a(this.f37705c, C3594R.drawable.wsdk_npc_drawer_img_default));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m41707g() {
        ArSoDownLoader.m41888a().m41892a(this.f37705c, new k());
    }

    /* JADX INFO: renamed from: l */
    private int m41712l() {
        return C7857h.m42334b(this.f37705c);
    }

    /* JADX INFO: renamed from: n */
    private boolean m41716n() {
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I == null) {
            Log.e("CustomWNaviView", "Load bottomSetting layout failed,WalkNaviDisplayOption is null.");
            return false;
        }
        int bottomSettingLayout = walkNaviDisplayOptionM41022I.getBottomSettingLayout();
        if (bottomSettingLayout == 0) {
            Log.e("CustomWNaviView", "BottomSetting layout resource is empty.");
            return false;
        }
        if (this.f37733q == null) {
            Log.e("CustomWNaviView", "BottomSetting layout add failed.");
            return false;
        }
        View viewInflate = LayoutInflater.from((Activity) this.f37705c).inflate(bottomSettingLayout, (ViewGroup) this.f37733q, false);
        if (viewInflate == null) {
            Log.e("CustomWNaviView", "Load bottomSetting layout failed,please checking xml layout.");
            return false;
        }
        if (!C7769b.m41752a().m41762a((Activity) this.f37705c, 3, bottomSettingLayout, this)) {
            Log.e("CustomWNaviView", "Parser bottomSetting layout failed,please checking layout.");
            return false;
        }
        C3924a c3924a = this.f37706c0;
        if (c3924a == null) {
            Log.e("CustomWNaviView", "Parser bottomSetting layout failed,missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        if (TextUtils.isEmpty(c3924a.m17253a()) || TextUtils.isEmpty(this.f37706c0.m17257c()) || TextUtils.isEmpty(this.f37706c0.m17259d()) || TextUtils.isEmpty(this.f37706c0.m17255b()) || TextUtils.isEmpty(this.f37706c0.m17261e())) {
            Log.e("CustomWNaviView", "BottomSetting layout missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        try {
            this.f37738u = viewInflate.findViewById(Integer.parseInt(this.f37706c0.m17253a().replace("@", "")));
            this.f37740w = (ImageView) viewInflate.findViewById(Integer.parseInt(this.f37706c0.m17257c().replace("@", "")));
            this.f37741x = (TextView) viewInflate.findViewById(Integer.parseInt(this.f37706c0.m17259d().replace("@", "")));
            this.f37737t = (TextView) viewInflate.findViewById(Integer.parseInt(this.f37706c0.m17255b().replace("@", "")));
            TextView textView = (TextView) viewInflate.findViewById(Integer.parseInt(this.f37706c0.m17261e().replace("@", "")));
            this.f37691P = textView;
            if (this.f37738u == null || this.f37740w == null || this.f37741x == null || this.f37737t == null || textView == null) {
                Log.e("CustomWNaviView", "BottomSetting layout control initialize failed,Missing other keywords like TAG attribute or ID attribute.");
                return false;
            }
            this.f37733q.removeAllViews();
            this.f37733q.addView(viewInflate);
            if (TextUtils.isEmpty(this.f37741x.getText())) {
                this.f37741x.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42260H()));
            }
            this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42274V()));
            this.f37702a0 = true;
            this.f37733q.setBackgroundColor(0);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.e("CustomWNaviView", "BottomSetting layout control type error");
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m41718p() {
        if (C7699b.m41013m().m41121w().m42361a("WALKNAVI_AR_NPC_IS_DOWNLOADING", false)) {
            C7713e.m41203d().m41204a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m41723t() {
        C7699b.m41013m().m41081b("底部bar点击：mLocBtnId：" + this.f37727n + "；mLastLocBtnId：" + this.f37679D);
        if (this.f37742y) {
            C7699b.m41013m().m41110k().run("[查看全览]按钮点击");
            this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42290k()));
            this.f37691P.setVisibility(8);
            this.f37742y = !this.f37742y;
            return;
        }
        this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42274V()));
        this.f37691P.setVisibility(0);
        this.f37742y = !this.f37742y;
        if (C7699b.m41013m().m41118t() == 4) {
            m41702e();
        } else {
            C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
            C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
            C7699b.m41013m().m41116r().m41978x();
            C7699b.m41013m().m41097f(1);
        }
        m41737c(true);
    }

    /* JADX INFO: renamed from: u */
    private void m41724u() {
        boolean zM42307a = C7850a.m42307a();
        View view = this.f37726m0;
        if (zM42307a) {
            view.setVisibility(0);
            this.f37728n0.setVisibility(0);
            C7699b.m41013m().m41116r().m41932b(true);
        } else {
            view.setVisibility(8);
            this.f37728n0.setVisibility(8);
            C7699b.m41013m().m41116r().m41932b(false);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m41725v() {
    }

    @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7710b
    /* JADX INFO: renamed from: a */
    public void mo41192a(int i10, HashMap<String, Object> map) {
        Runnable runnable;
        C7799a.m42019c("NpcSDKManagerImp", "messageType:" + i10);
        if (i10 == 1) {
            if (((Integer) map.get("succeeded")).intValue() == 1) {
                C7713e.m41203d().m41219c(true);
                C7713e.m41203d().m41232n();
                m41745r();
                C7713e.m41203d().m41233o();
                C7713e.m41203d().m41215b("\npod_node:stop_action(id_play_music)\nid_play_music = pod_node:play_audio(\"res/media/start.mp3\", -1, 0)\n\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"enter\"\nfunction run()\n    local cfg = an.ActionPriorityConfig:new()\n    cfg.forward_logic = 1\n    cfg.backward_logic = 1\n    local param = an.GpbAnimationParam:new()\n    param._speed = 1.0\n    param._repeat_count = 1\n    param._name = pod_name\n    local id_play_pod = pod_node:play_gpb_animation(param, cfg)\n    if id_play_pod == -1 then\n        local mapData = an.MapData:new()\n        mapData:put_string(\"action_type\", \"animation_failed\")\n        mapData:put_string(\"token\", token)\n        lua_handler:send_message_tosdk(mapData)\n        return\n    end\n    \n    local podFinishedHandlerId = lua_handler:register_handle(\"onEnterPlayPodFinished\")\n    pod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\n\nfunction onEnterPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"enter\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "enter");
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4 && map.containsKey("url")) {
                    String str = (String) map.get("url");
                    if (C7699b.m41013m().m41121w().m42361a("WALKNAVI_VOICE_ON_OFF", true)) {
                        C7861l.m42352a().m42356a(str);
                    }
                    return;
                }
                return;
            }
            if (System.currentTimeMillis() - this.f37699X >= 300) {
                this.f37700Y = true;
                this.f37699X = System.currentTimeMillis();
                this.f37711f.postDelayed(this.f37734q0, 500L);
                return;
            } else {
                if (this.f37700Y) {
                    this.f37700Y = false;
                    this.f37699X = System.currentTimeMillis();
                    Handler handler = this.f37711f;
                    if (handler != null && (runnable = this.f37734q0) != null) {
                        handler.removeCallbacks(runnable);
                    }
                    C7713e.m41203d().m41233o();
                    C7713e.m41203d().m41210a(false);
                    C7713e.m41203d().m41215b("\npod_node:stop_action(id_play_music)\nid_play_music = pod_node:play_audio(\"res/media/tap2.mp3\", -1, 0)\n\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"multiClickAndTumble\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 0\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.2\nparam._repeat_count = 1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onMultiClickAndTumblePlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onMultiClickAndTumblePlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"multiClickAndTumble\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "multiClickAndTumble");
                    return;
                }
                return;
            }
        }
        if (map == null || map.isEmpty() || !map.containsKey("action_name")) {
            return;
        }
        String str2 = (String) map.get("action_name");
        C7799a.m42019c("NpcSDKManagerImp", "animation end:" + str2);
        str2.getClass();
        switch (str2) {
            case "multiClickAndTumble":
                C7713e.m41203d().m41210a(true);
                C7713e.m41203d().m41216b(true);
                this.f37700Y = true;
                break;
            case "withoutGPS":
                C7713e.m41203d().m41216b(true);
                break;
            case "helpless":
                C7713e.m41203d().m41216b(true);
                break;
            case "turnAndGuide":
                C7713e.m41203d().m41210a(true);
                C7713e.m41203d().m41216b(true);
                break;
            case "turnAndSayHi":
                C7713e.m41203d().m41210a(true);
                C7713e.m41203d().m41216b(true);
                break;
            case "turnAndCry":
                C7713e.m41203d().m41216b(true);
                break;
            case "turnRight":
                C7713e.m41203d().m41216b(true);
                C7713e.m41203d().m41210a(true);
                break;
            case "enter":
                C7713e.m41203d().m41210a(true);
                C7713e.m41203d().m41216b(true);
                C7713e.m41203d().m41215b("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"stopBreath\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 0\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = -1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onStopBreathPlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onStopBreathPlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n \nlocal onClickHandler = lua_handler:register_handle(\"onStopBreathClick\")\ncurrent_scene:set_event_handler(0, onClickHandler)\nfunction onStopBreathClick()\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_type\", \"click\")\n    mapData:put_string(\"name\", pod_name)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "stopBreath");
                break;
            case "turnLeft":
                C7713e.m41203d().m41216b(true);
                C7713e.m41203d().m41210a(true);
                break;
            case "achieveGoal":
                C7713e.m41203d().m41233o();
                C7713e.m41203d().m41216b(false);
                C7713e.m41203d().m41210a(false);
                break;
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b
    /* JADX INFO: renamed from: c */
    public void mo40346c() {
        Animation animationM42383c = C7865a.m42383c(this.f37705c, C3594R.anim.wsdk_anim_rg_down_in);
        if (C7699b.m41013m().m41023J() == 1) {
            WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
            if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getShowImageToLocation()) {
                RelativeLayout relativeLayout = this.f37715h;
                if (relativeLayout == null) {
                    return;
                }
                if (!relativeLayout.isShown()) {
                    this.f37715h.setAnimation(animationM42383c);
                }
                this.f37715h.setVisibility(0);
            } else {
                RelativeLayout relativeLayout2 = this.f37715h;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
            }
            if (!this.f37733q.isShown()) {
                this.f37733q.setAnimation(animationM42383c);
            }
            if (this.f37708d0) {
                this.f37733q.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m41738h() {
        this.f37705c = null;
        if (this.f37696U != null) {
            this.f37696U = null;
        }
        if (this.f37697V != null) {
            this.f37697V = null;
        }
        C7713e.m41203d().m41227i();
    }

    /* JADX INFO: renamed from: i */
    public void m41739i() {
        this.f37692Q = this.f37679D;
        if (C7699b.m41013m().m41021H()) {
            C7699b.m41013m().m41094e(false);
        }
        C7699b.m41013m().m41045a((WorkModeConfig.m41893b().m41894a() & (-2)) | 2, false);
        C7699b.m41013m().m41116r().m41978x();
        C7699b.m41013m().m41116r().m41938c(false);
        m41737c(true);
        C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
        int visibility = this.f37681F.getVisibility();
        C7759b c7759b = this.f37709e;
        if (visibility == 0) {
            if (c7759b != null) {
                c7759b.f37592b0 = true;
            }
        } else if (c7759b != null) {
            c7759b.f37592b0 = false;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m41742m() {
        this.f37677B.clearAnimation();
        this.f37677B.setVisibility(8);
        this.f37733q.clearAnimation();
        this.f37733q.setVisibility(8);
    }

    /* JADX INFO: renamed from: o */
    public void m41743o() {
        Runnable runnable;
        C7875c.m42409a().m42410a(false);
        if (C7713e.m41203d().m41224f()) {
            m41718p();
            C7713e.m41203d().m41219c(true);
            C7713e.m41203d().m41216b(false);
            C7713e.m41203d().m41227i();
        }
        Handler handler = this.f37711f;
        if (handler == null || (runnable = this.f37732p0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f37711f = null;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        if (compoundButton.getId() == C3594R.id.sound_check) {
            if (C7699b.m41013m().m41118t() == 4) {
                return;
            }
            C7799a.m42015a("yang12", "onCheckedChanged:sound_check:" + z10);
            if (z10) {
                if (C7699b.m41013m().m41118t() != 4) {
                    C7831a.m42177a().m42178a("sound", 1);
                    C7831a.m42177a().m42180a("FootNaviPG");
                }
                WNaviTTSPlayer.resumeVoiceTTSOutput();
                C7699b.m41013m().m41121w().m42363b("WALKNAVI_VOICE_ON_OFF", true);
                return;
            }
            if (C7699b.m41013m().m41118t() != 4) {
                C7831a.m42177a().m42178a("sound", 0);
                C7831a.m42177a().m42180a("FootNaviPG");
            }
            WNaviTTSPlayer.pauseVoiceTTSOutput();
            C7699b.m41013m().m41121w().m42363b("WALKNAVI_VOICE_ON_OFF", false);
            return;
        }
        if (compoundButton.getId() != C3594R.id.pano_check) {
            if (compoundButton.getId() == C3594R.id.threeD_check) {
                if (z10) {
                    C7699b.m41013m().m41121w().m42363b("WALKNAVI_THREED_MAP_ON_OFF", true);
                    m41700d(true);
                    C7831a.m42177a().m42178a("threeD", 1);
                    C7831a.m42177a().m42180a("FootNaviPG");
                    return;
                }
                C7699b.m41013m().m41121w().m42363b("WALKNAVI_THREED_MAP_ON_OFF", false);
                m41700d(false);
                C7831a.m42177a().m42178a("threeD", 0);
                C7831a.m42177a().m42180a("FootNaviPG");
                return;
            }
            return;
        }
        C7799a.m42015a("yang12", "onCheckedChanged:panocheck:" + z10);
        if (z10) {
            C7699b.m41013m().m41121w().m42363b("WALKNAVI_STREET_POI_ON_OFF", true);
            C7699b.m41013m().m41116r().m41932b(true);
            C7831a.m42177a().m42178a("streetPoi", 1);
            C7831a.m42177a().m42180a("FootNaviPG");
            return;
        }
        C7699b.m41013m().m41121w().m42363b("WALKNAVI_STREET_POI_ON_OFF", false);
        C7699b.m41013m().m41116r().m41932b(false);
        C7831a.m42177a().m42178a("streetPoi", 0);
        C7831a.m42177a().m42180a("FootNaviPG");
    }

    /* JADX INFO: renamed from: q */
    public void m41744q() {
        C7699b.m41013m().m41116r().m41923a(true);
        C7713e.m41203d().m41231m();
    }

    /* JADX INFO: renamed from: r */
    public void m41745r() {
        String strM41218c = C7713e.m41203d().m41218c();
        if (TextUtils.isEmpty(C7699b.m41013m().m41121w().m42360a(strM41218c, ""))) {
            C7713e.m41203d().m41208a(strM41218c, new m(strM41218c));
        }
    }

    /* JADX INFO: renamed from: s */
    public void m41746s() {
        if (this.f37694S) {
            C7713e.m41203d().m41207a(new x(this));
            String strM41218c = C7713e.m41203d().m41218c();
            if (TextUtils.isEmpty(strM41218c)) {
                m41734a(true);
                C7699b.m41013m().m41116r().m41920a(0, 0);
                m41705f();
            } else {
                m41733a(strM41218c, (y) null);
            }
            this.f37694S = false;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m41747w() {
        m41725v();
    }

    /* JADX INFO: renamed from: k */
    public TextView m41741k() {
        return this.f37691P;
    }

    /* JADX INFO: renamed from: j */
    public TextView m41740j() {
        return this.f37691P;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$m */
    public class m implements InterfaceC7711c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37764a;

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$m$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zM41433d = C7746g.m41433d(C7767c.this.f37705c);
                m mVar = m.this;
                if (zM41433d) {
                    C7767c.this.m41733a(mVar.f37764a, (y) null);
                } else if (C7767c.this.f37705c != null) {
                    m mVar2 = m.this;
                    C7767c c7767c = C7767c.this;
                    c7767c.m41683a(mVar2.f37764a, C7865a.m42379b(c7767c.f37705c, C7767c.this.f37710e0.m41616J0()), 4);
                }
            }
        }

        public m(String str) {
            this.f37764a = str;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41127a(boolean z10, float f10) {
            if (!z10) {
                C7713e.m41203d().m41212a(this.f37764a, true);
            } else {
                C7767c.this.f37689N = z10;
                C7767c.this.f37711f.postDelayed(new a(), 500L);
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41125a(int i10) {
            C7799a.m42017b("aaaaa progress: " + i10);
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41126a(int i10, String str) {
            C7799a.m42017b("aaaaa responseCode = " + i10 + ", responseMessage = " + str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$l */
    public class l implements w {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37761a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ y f37762b;

        public l(String str, y yVar) {
            this.f37761a = str;
            this.f37762b = yVar;
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c.w
        /* JADX INFO: renamed from: a */
        public void mo41749a(String str) {
            if (C7767c.this.f37689N) {
                C7767c.this.f37689N = false;
                Toast.makeText(C7767c.this.f37705c, C7865a.m42379b(C7767c.this.f37705c, C7767c.this.f37710e0.m41627U0()), 0).show();
            } else if (WorkModeConfig.m41893b().m41900d()) {
                C7767c.this.m41689b(this.f37761a, str);
                y yVar = this.f37762b;
                if (yVar != null) {
                    yVar.onSuccess();
                }
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c.w
        /* JADX INFO: renamed from: a */
        public void mo41748a(int i10) {
            this.f37762b.onFail();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m41697d(View view) {
        this.f37735r = (RelativeLayout) view.findViewById(C3594R.id.sync_view);
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getCustomBottomView() == null) {
            return;
        }
        this.f37735r.removeAllViews();
        this.f37735r.addView(walkNaviDisplayOptionM41022I.getCustomBottomView());
        this.f37735r.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m41699d(String str) {
        C7799a.m42019c(MapItem.KEY_CLICK_TAG, "call npcSwitchCase");
        C7713e.m41203d().m41219c(false);
    }

    /* JADX INFO: renamed from: b */
    public void m41735b(int i10) {
    }

    @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b
    /* JADX INFO: renamed from: b */
    public void mo40345b() {
        ImageButton imageButton;
        Animation animationM42383c = C7865a.m42383c(this.f37705c, C3594R.anim.wsdk_anim_rg_down_out);
        if (C7763b.f37668a != 2 || (imageButton = this.f37719j) == null) {
            return;
        }
        if (imageButton.isShown()) {
            this.f37719j.setAnimation(animationM42383c);
        }
        this.f37719j.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m41689b(String str, String str2) {
        C7713e.m41203d().m41222e(str);
        m41703e(str2);
        m41705f();
    }

    /* JADX INFO: renamed from: c */
    private void m41693c(View view) {
        this.f37703b = (RelativeLayout) view.findViewById(C3594R.id.user_npc);
    }

    /* JADX INFO: renamed from: b */
    public void m41736b(boolean z10) {
        if (C7713e.m41203d().m41223e()) {
            m41734a(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m41737c(boolean z10) {
        this.f37742y = z10;
        TextView textView = this.f37737t;
        if (z10) {
            textView.setVisibility(0);
            this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42274V()));
            this.f37691P.setVisibility(0);
        } else {
            textView.setVisibility(0);
            this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42290k()));
            this.f37691P.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m41691b(String str) {
        ArrayList<C7709a> arrayListM41025L = C7699b.m41013m().m41025L();
        if (arrayListM41025L == null) {
            return false;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < arrayListM41025L.size(); i10++) {
            if (TextUtils.equals(str, arrayListM41025L.get(i10).m41182a())) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m41694c(String str) {
        C7713e.m41203d().m41219c(false);
    }

    /* JADX INFO: renamed from: e */
    private void m41702e() {
        if (C7756c.m41512g() == 0) {
            MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
            if (mapStatusM42439d != null) {
                MapStatus.Builder builder = new MapStatus.Builder();
                builder.overlook(LlmConfig.TEMPERATURE_MIN);
                builder.zoom(19.0f);
                WinRound winRound = mapStatusM42439d.winRound;
                long jAbs = (long) (0.0d - (((double) (Math.abs(winRound.bottom - winRound.top) - 75)) * 0.25d));
                WinRound winRound2 = mapStatusM42439d.winRound;
                builder.targetScreen(new Point((winRound2.right + winRound2.left) / 2, ((winRound2.top + winRound2.bottom) / 2) - ((int) jAbs)));
                com.baidu.platform.comapi.basestruct.Point pointM41017D = C7699b.m41013m().m41017D();
                if (pointM41017D != null) {
                    builder.target(new LatLng(pointM41017D.getDoubleY(), pointM41017D.getDoubleX()));
                }
                C7699b.m41013m().m41117s().m42429a(mapStatusM42439d, 500);
                return;
            }
            return;
        }
        C7756c.m41509e(C7756c.m41512g());
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.f.c$j */
    public class j implements InterfaceC7711c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ w f37758a;

        public j(w wVar) {
            this.f37758a = wVar;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41126a(int i10, String str) {
            C7799a.m42017b("downloadnpc:responseCode = " + i10 + ", responseMessage = " + str);
            if (i10 == 0) {
                C7767c.this.f37688M = str + File.separator + "ar";
                this.f37758a.mo41749a(C7767c.this.f37688M);
                return;
            }
            if (i10 == 2 || i10 == 4 || i10 == 3) {
                Toast.makeText(C7767c.this.f37705c, C7865a.m42379b(C7767c.this.f37705c, C7767c.this.f37710e0.m41628V0()), 0).show();
                this.f37758a.mo41748a(i10);
                return;
            }
            if (i10 == 7) {
                this.f37758a.mo41748a(i10);
                return;
            }
            if (i10 == 8) {
                Toast.makeText(C7767c.this.f37705c, C7865a.m42379b(C7767c.this.f37705c, C7767c.this.f37710e0.m41630X0()), 0).show();
                this.f37758a.mo41748a(i10);
                return;
            }
            if (i10 == 1) {
                Toast.makeText(C7767c.this.f37705c, C7865a.m42379b(C7767c.this.f37705c, C7767c.this.f37710e0.m42257E()), 0).show();
                this.f37758a.mo41748a(i10);
            } else if (i10 == 6 || i10 == 5 || i10 == -1) {
                Toast.makeText(C7767c.this.f37705c, C7865a.m42379b(C7767c.this.f37705c, C7767c.this.f37710e0.m42296q()), 0).show();
                this.f37758a.mo41748a(i10);
            } else {
                this.f37758a.mo41748a(i10);
                Toast.makeText(C7767c.this.f37705c, str, 0).show();
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41127a(boolean z10, float f10) {
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41125a(int i10) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41676a(View view) {
        m41697d(view);
        this.f37733q = (RelativeLayout) view.findViewById(C3594R.id.bnav_rg_bar_layout);
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I != null && walkNaviDisplayOptionM41022I.getIsCustomWNaviRgBarLayout()) {
            if (!m41716n()) {
                m41687b(view);
            }
            this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42274V()));
            return;
        }
        m41687b(view);
        if (walkNaviDisplayOptionM41022I != null && !walkNaviDisplayOptionM41022I.getIsShowBottomGuideLayout()) {
            this.f37733q.setVisibility(8);
            this.f37708d0 = false;
        } else {
            this.f37708d0 = true;
        }
        this.f37737t.setText(C7865a.m42379b(this.f37705c, this.f37710e0.m42274V()));
    }

    /* JADX INFO: renamed from: a */
    public void m41728a(IWMoreNPCModelOnClickListener iWMoreNPCModelOnClickListener) {
        this.f37696U = iWMoreNPCModelOnClickListener;
    }

    /* JADX INFO: renamed from: a */
    public void m41729a(IWNPCLoadAndInitListener iWNPCLoadAndInitListener) {
        this.f37697V = iWNPCLoadAndInitListener;
    }

    /* JADX INFO: renamed from: a */
    private void m41682a(String str, String str2) {
        if (!m41685a(str2)) {
            Log.e("LoadLocalNPCError", "the localNPCPath is not found, please check");
            return;
        }
        if (C7713e.m41203d().m41226h()) {
            m41689b(str, str2);
            C7699b.m41013m().m41121w().m42362b(str, str2);
            IWNPCLoadAndInitListener iWNPCLoadAndInitListener = this.f37697V;
            if (iWNPCLoadAndInitListener != null) {
                iWNPCLoadAndInitListener.onSuccess();
                return;
            }
            return;
        }
        C7699b.m41013m().m41059a(new v(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public void m41730a(BaseNpcModel baseNpcModel) {
        if (this.f37683H == null || this.f37705c == null) {
            return;
        }
        if (baseNpcModel == null) {
            Log.e("BaseNpcModel error", "BaseNpcModel is null,please check!");
            return;
        }
        if (TextUtils.equals(baseNpcModel.getDownLoadKey(), "")) {
            C7713e.m41203d().m41222e("");
            m41734a(true);
            C7699b.m41013m().m41116r().m41920a(0, 0);
            m41705f();
            return;
        }
        if (WorkModeConfig.m41893b().m41900d() && baseNpcModel.isLoadFromLocal()) {
            m41682a(baseNpcModel.getDownLoadKey(), baseNpcModel.getLocalPath());
            return;
        }
        boolean zM41431b = C7746g.m41431b(this.f37705c);
        Context context = this.f37705c;
        if (!zM41431b) {
            Toast.makeText(context, C7865a.m42379b(context, this.f37710e0.m41614H0()), 0).show();
        } else if (!C7746g.m41433d(context)) {
            m41683a(baseNpcModel.getDownLoadKey(), C7865a.m42379b(this.f37705c, this.f37710e0.m41615I0()), 4);
        } else {
            m41733a(baseNpcModel.getDownLoadKey(), new a(baseNpcModel));
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m41685a(String str) {
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41683a(String str, String str2, int i10) {
        Context context;
        DialogC7780b dialogC7780bM41802a = new DialogC7780b(this.f37705c).m41804a(true).m41810d(C7865a.m42379b(this.f37705c, this.f37710e0.m42271S())).m41803a(String.format(str2, Integer.valueOf(i10))).m41808c(C7865a.m42379b(this.f37705c, this.f37710e0.m42267O())).m41809d().m41805b(new c(str)).m41806b(C7865a.m42379b(this.f37705c, this.f37710e0.m42288i())).m41802a(new b());
        this.f37695T = dialogC7780bM41802a;
        if (dialogC7780bM41802a.isShowing() || (context = this.f37705c) == null || ((Activity) context).isFinishing()) {
            return;
        }
        this.f37695T.show();
    }

    /* JADX INFO: renamed from: a */
    public void m41727a(int i10, boolean z10) {
        if (WorkModeConfig.m41893b().m41904h()) {
            this.f37682G = false;
            if (this.f37708d0) {
                this.f37733q.setVisibility(0);
                this.f37735r.setVisibility(0);
            }
            this.f37677B.setVisibility(0);
            if (C7713e.m41203d().m41224f()) {
                m41736b(true);
            }
            if (z10) {
                return;
            }
            this.f37733q.clearAnimation();
            this.f37733q.startAnimation(this.f37685J);
            this.f37677B.clearAnimation();
            this.f37677B.startAnimation(this.f37685J);
            if (this.f37692Q == 2) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D);
                return;
            } else {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
                return;
            }
        }
        if (WorkModeConfig.m41893b().m41900d()) {
            this.f37682G = true;
            RelativeLayout relativeLayout = this.f37733q;
            if (z10) {
                relativeLayout.setVisibility(8);
                this.f37677B.setVisibility(8);
                this.f37735r.setVisibility(8);
            } else {
                relativeLayout.setVisibility(8);
                this.f37733q.startAnimation(this.f37684I);
                this.f37677B.startAnimation(this.f37684I);
                this.f37735r.setVisibility(8);
                this.f37684I.setAnimationListener(new d());
            }
            C7699b.m41013m().m41116r().m41923a(true);
            this.f37711f.postDelayed(this.f37732p0, 500L);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41677a(RelativeLayout relativeLayout) {
        CheckBox checkBox = (CheckBox) relativeLayout.findViewById(C3594R.id.sound_check);
        this.f37718i0 = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        if (C7699b.m41013m().m41118t() == 4) {
            this.f37718i0.setClickable(false);
        }
        CheckBox checkBox2 = (CheckBox) relativeLayout.findViewById(C3594R.id.pano_check);
        this.f37720j0 = checkBox2;
        checkBox2.setOnCheckedChangeListener(this);
        this.f37726m0 = relativeLayout.findViewById(C3594R.id.pano_switch_layout);
        this.f37728n0 = (ImageView) relativeLayout.findViewById(C3594R.id.divider_line2);
        m41724u();
        CheckBox checkBox3 = (CheckBox) relativeLayout.findViewById(C3594R.id.threeD_check);
        this.f37722k0 = checkBox3;
        checkBox3.setOnCheckedChangeListener(this);
        Button button = (Button) relativeLayout.findViewById(C3594R.id.switch_hide_btn);
        this.f37724l0 = button;
        button.setOnClickListener(new e());
    }

    /* JADX INFO: renamed from: a */
    public void m41726a(int i10) {
        if (i10 == C3594R.drawable.wsdk_drawable_rg_ic_walk_bike3d_new) {
            this.f37717i.setImageDrawable(C7865a.m42371a(this.f37705c, this.f37710e0.m42276X()));
            this.f37727n = 1;
        } else {
            if (i10 == C3594R.drawable.wsdk_drawable_rg_ic_north_walk_bike2d) {
                this.f37717i.setImageDrawable(C7865a.m42371a(this.f37705c, this.f37710e0.m42275W()));
                this.f37727n = 2;
                return;
            }
            int i11 = C3594R.drawable.wsdk_drawable_rg_ic_locate_walk_bike_point;
            if (i10 == i11) {
                this.f37717i.setImageDrawable(C7865a.m42371a(this.f37705c, i11));
                this.f37727n = 3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41734a(boolean z10) {
        if (z10) {
            C7699b.m41013m().m41116r().m41923a(false);
            C7713e.m41203d().m41229k();
            C7875c.m42409a().m42410a(false);
            return;
        }
        C7713e.m41203d().m41228j();
    }

    /* JADX INFO: renamed from: a */
    private void m41681a(String str, w wVar) {
        C7831a.m42177a().m42179a(ARConfigKey.OLD_AR_KEY, str);
        C7713e.m41203d().m41214b(str, new j(wVar));
    }

    /* JADX INFO: renamed from: a */
    public void m41733a(String str, y yVar) {
        String strM42360a = C7699b.m41013m().m41121w().m42360a(str, "");
        if (!TextUtils.isEmpty(strM42360a)) {
            m41682a(str, strM42360a);
            return;
        }
        this.f37693R = C7713e.m41203d().m41221d(str);
        if (!C7713e.m41203d().m41220c(str) && !this.f37689N) {
            String str2 = this.f37693R + File.separator + "ar";
            if (WorkModeConfig.m41893b().m41900d()) {
                m41689b(str, str2);
                if (yVar != null) {
                    yVar.onSuccess();
                    return;
                }
                return;
            }
            return;
        }
        m41681a(str, new l(str, yVar));
    }

    /* JADX INFO: renamed from: a */
    public void m41732a(C3925b c3925b) {
        this.f37704b0 = c3925b;
    }

    /* JADX INFO: renamed from: a */
    public void m41731a(C3924a c3924a) {
        this.f37706c0 = c3924a;
    }
}
