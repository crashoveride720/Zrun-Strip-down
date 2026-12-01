package com.baidu.p055ar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.p055ar.bean.NavigationNpc;
import com.baidu.p055ar.marker.model.TranslationPrior;
import com.baidu.p055ar.util.UiThreadUtil;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.ar.kc */
/* JADX INFO: loaded from: classes.dex */
public class C3261kc implements SensorEventListener, InterfaceC3260kb {

    /* JADX INFO: renamed from: BC */
    private static C3261kc f15456BC;

    /* JADX INFO: renamed from: BD */
    private ViewGroup f15457BD;

    /* JADX INFO: renamed from: BE */
    private boolean f15458BE;

    /* JADX INFO: renamed from: BF */
    private Handler f15459BF;

    /* JADX INFO: renamed from: BJ */
    private View.OnClickListener f15463BJ;

    /* JADX INFO: renamed from: BK */
    private View.OnClickListener f15464BK;

    /* JADX INFO: renamed from: BL */
    private InterfaceC3259ka f15465BL;

    /* JADX INFO: renamed from: BN */
    private RelativeLayout f15467BN;

    /* JADX INFO: renamed from: BO */
    private RelativeLayout f15468BO;

    /* JADX INFO: renamed from: BP */
    private RelativeLayout f15469BP;

    /* JADX INFO: renamed from: BQ */
    private RelativeLayout f15470BQ;

    /* JADX INFO: renamed from: BR */
    private RelativeLayout f15471BR;

    /* JADX INFO: renamed from: BS */
    private boolean f15472BS;

    /* JADX INFO: renamed from: BV */
    private int f15475BV;

    /* JADX INFO: renamed from: BW */
    private boolean f15476BW;

    /* JADX INFO: renamed from: BX */
    private boolean f15477BX;

    /* JADX INFO: renamed from: BY */
    private boolean f15478BY;

    /* JADX INFO: renamed from: Ca */
    private TextView f15480Ca;

    /* JADX INFO: renamed from: Cb */
    private ScrollView f15481Cb;

    /* JADX INFO: renamed from: Cd */
    private int f15483Cd;

    /* JADX INFO: renamed from: Ce */
    private Button f15484Ce;

    /* JADX INFO: renamed from: Cf */
    private Button f15485Cf;

    /* JADX INFO: renamed from: Cg */
    private Button f15486Cg;

    /* JADX INFO: renamed from: Ch */
    private Button f15487Ch;

    /* JADX INFO: renamed from: Ci */
    private Button f15488Ci;

    /* JADX INFO: renamed from: Cl */
    private TextView f15491Cl;

    /* JADX INFO: renamed from: Cm */
    private boolean f15492Cm;

    /* JADX INFO: renamed from: Co */
    private boolean f15494Co;

    /* JADX INFO: renamed from: Cp */
    private boolean f15495Cp;

    /* JADX INFO: renamed from: Cr */
    private Handler f15497Cr;

    /* JADX INFO: renamed from: Cs */
    private String f15498Cs;

    /* JADX INFO: renamed from: Ct */
    private boolean f15499Ct;

    /* JADX INFO: renamed from: Cu */
    private ImageView f15500Cu;

    /* JADX INFO: renamed from: Cv */
    private ImageView f15501Cv;
    private Context mContext;

    /* JADX INFO: renamed from: sY */
    private float f15506sY;

    /* JADX INFO: renamed from: sv */
    private SensorManager f15507sv;

    /* JADX INFO: renamed from: BG */
    private RelativeLayout f15460BG = null;

    /* JADX INFO: renamed from: BH */
    private RelativeLayout f15461BH = null;

    /* JADX INFO: renamed from: BI */
    private RelativeLayout f15462BI = null;

    /* JADX INFO: renamed from: BM */
    private long f15466BM = 0;

    /* JADX INFO: renamed from: BT */
    private long f15473BT = System.currentTimeMillis();

    /* JADX INFO: renamed from: BU */
    private float f15474BU = 50.0f;

    /* JADX INFO: renamed from: BZ */
    private TextView f15479BZ = null;

    /* JADX INFO: renamed from: Cc */
    private StringBuffer f15482Cc = new StringBuffer();

    /* JADX INFO: renamed from: dK */
    private long f15505dK = System.currentTimeMillis();

    /* JADX INFO: renamed from: Cj */
    private ValueAnimator f15489Cj = null;

    /* JADX INFO: renamed from: Ck */
    private ValueAnimator f15490Ck = null;

    /* JADX INFO: renamed from: Cn */
    private boolean f15493Cn = true;

    /* JADX INFO: renamed from: Cq */
    private int f15496Cq = -1;

    /* JADX INFO: renamed from: Cw */
    private String[] f15502Cw = {" . ", " . . ", " . . ."};

    /* JADX INFO: renamed from: Cx */
    private boolean f15503Cx = false;

    /* JADX INFO: renamed from: Cy */
    private int f15504Cy = -86;

    /* JADX INFO: renamed from: com.baidu.ar.kc$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: CN */
        private View f15548CN;

        public a(View view) {
            this.f15548CN = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(final ValueAnimator valueAnimator) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.f15548CN != null) {
                        a.this.f15548CN.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.kc$b */
    public static class b extends Handler {

        /* JADX INFO: renamed from: CQ */
        private InterfaceC3260kb f15552CQ;

        public b(Looper looper, InterfaceC3260kb interfaceC3260kb) {
            super(looper);
            this.f15552CQ = interfaceC3260kb;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f15552CQ.mo14351g(message);
        }
    }

    private C3261kc(Context context, ViewGroup viewGroup, boolean z10) {
        this.mContext = context;
        this.f15457BD = viewGroup;
        if (z10) {
            return;
        }
        this.f15459BF = new b(context.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14374a(boolean z10, boolean z11) {
        if (z10 || this.f15495Cp || this.f15496Cq == 0) {
            return;
        }
        this.f15482Cc.append("创建定位错误弹窗 \n");
        m14384cg(this.f15482Cc.toString());
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        RelativeLayout relativeLayout = this.f15460BG;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f15467BN;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = this.f15470BQ;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.f15471BR;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        RelativeLayout relativeLayout5 = this.f15469BP;
        if (relativeLayout5 != null) {
            relativeLayout5.setVisibility(8);
        }
        if (this.f15468BO == null) {
            this.f15468BO = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_fail_group);
        }
        ((TextView) this.f15457BD.findViewById(C3594R.id.bdar_text_fail)).setText(z11 ? C3594R.string.bdar_tracking_fail : C3594R.string.bdar_location_fail);
        this.f15468BO.setVisibility(0);
        this.f15468BO.setBackgroundColor(Color.parseColor("#B2000000"));
        ((Button) this.f15457BD.findViewById(C3594R.id.bdar_button_reset)).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.ar.kc.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3261kc.this.f15463BJ != null) {
                    C3261kc.this.f15463BJ.onClick(view);
                }
                C3261kc.this.f15477BX = false;
                if (C3261kc.this.f15460BG != null) {
                    C3261kc.this.f15460BG.setVisibility(8);
                }
                if (C3261kc.this.f15467BN != null) {
                    C3261kc.this.f15467BN.setVisibility(8);
                }
                if (C3261kc.this.f15470BQ != null) {
                    C3261kc.this.f15470BQ.setVisibility(8);
                }
                if (C3261kc.this.f15468BO != null) {
                    C3261kc.this.f15468BO.setVisibility(8);
                }
                if (C3261kc.this.f15471BR != null) {
                    C3261kc.this.f15471BR.setVisibility(8);
                }
                C3261kc.this.f15472BS = false;
                C3261kc.this.f15466BM = 0L;
                C3261kc.this.m14406gZ();
                C3261kc.this.f15482Cc.append("点击了重试\n");
                C3261kc c3261kc = C3261kc.this;
                c3261kc.m14384cg(c3261kc.f15482Cc.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ab */
    public void m14376ab(boolean z10) {
        if (this.f15506sY >= this.f15474BU || this.f15458BE) {
            RelativeLayout relativeLayout = this.f15460BG;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = this.f15468BO;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            RelativeLayout relativeLayout3 = this.f15470BQ;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.f15471BR;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
            if (this.f15467BN == null) {
                this.f15467BN = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_scanaroud_group);
            }
            this.f15467BN.setVisibility(0);
            if (this.f15462BI == null) {
                this.f15462BI = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_top_bar);
            }
            this.f15462BI.setVisibility(0);
            ImageView imageView = (ImageView) this.f15457BD.findViewById(C3594R.id.bdar_image_scanaroud);
            ((TextView) this.f15457BD.findViewById(C3594R.id.bdar_text_scanroud)).setText(z10 ? C3594R.string.bdar_hint_vpas_reset : C3594R.string.bdar_hint_scan);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, C3594R.anim.bdar_wsdk_scan_round_anim_set);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.baidu.ar.kc.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (C3261kc.this.f15467BN == null || C3261kc.this.f15459BF == null) {
                        return;
                    }
                    Message message = new Message();
                    message.what = 1002;
                    message.obj = C3261kc.this.f15467BN;
                    C3261kc.this.f15459BF.sendMessageDelayed(message, 1000L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            imageView.setAnimation(animationLoadAnimation);
            imageView.startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14380b(TranslationPrior translationPrior) {
        if (translationPrior != null) {
            this.f15482Cc.append("lng:" + translationPrior.getCoordinate()[0] + "\n lat:" + translationPrior.getCoordinate()[1] + "\ntime:" + getDateToString(System.currentTimeMillis()) + "\n floorID:" + translationPrior.getFloorID() + "\n");
        }
        m14384cg(this.f15482Cc.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cg */
    public void m14384cg(final String str) {
        Handler handler = this.f15459BF;
        if (handler == null || this.f15479BZ == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.baidu.ar.kc.4
            @Override // java.lang.Runnable
            public void run() {
                C3261kc.this.f15479BZ.setText(str);
                C3261kc.this.f15481Cb.fullScroll(130);
            }
        });
    }

    /* JADX INFO: renamed from: gF */
    private void m14392gF() {
        if (this.f15497Cr == null) {
            this.f15497Cr = new Handler() { // from class: com.baidu.ar.kc.1
                @Override // android.os.Handler
                public void handleMessage(final Message message) {
                    UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C3261kc c3261kc;
                            boolean z10;
                            Message message2 = message;
                            if (message2 == null || message2.what != 1001 || C3261kc.this.f15500Cu == null) {
                                return;
                            }
                            C3261kc.this.m14394gH();
                            boolean z11 = C3261kc.this.f15499Ct;
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (z11) {
                                ValueAnimator valueAnimator = C3261kc.this.f15489Cj;
                                C3261kc c3261kc2 = C3261kc.this;
                                valueAnimator.addUpdateListener(c3261kc2.new a(c3261kc2.f15501Cv));
                                C3261kc.this.f15489Cj.start();
                                ValueAnimator valueAnimator2 = C3261kc.this.f15490Ck;
                                C3261kc c3261kc3 = C3261kc.this;
                                valueAnimator2.addUpdateListener(c3261kc3.new a(c3261kc3.f15500Cu));
                                C3261kc.this.f15490Ck.start();
                                c3261kc = C3261kc.this;
                                z10 = false;
                            } else {
                                ValueAnimator valueAnimator3 = C3261kc.this.f15489Cj;
                                C3261kc c3261kc4 = C3261kc.this;
                                valueAnimator3.addUpdateListener(c3261kc4.new a(c3261kc4.f15500Cu));
                                C3261kc.this.f15489Cj.start();
                                ValueAnimator valueAnimator4 = C3261kc.this.f15490Ck;
                                C3261kc c3261kc5 = C3261kc.this;
                                valueAnimator4.addUpdateListener(c3261kc5.new a(c3261kc5.f15501Cv));
                                C3261kc.this.f15490Ck.start();
                                c3261kc = C3261kc.this;
                                z10 = true;
                            }
                            c3261kc.f15499Ct = z10;
                        }
                    });
                    super.handleMessage(message);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gG */
    public void m14393gG() {
        ViewGroup viewGroup = this.f15457BD;
        if (viewGroup == null || this.f15497Cr == null) {
            return;
        }
        viewGroup.findViewById(C3594R.id.bdar_npc_view_group).setVisibility(8);
        this.f15497Cr.removeMessages(1001);
        this.f15497Cr.removeCallbacksAndMessages(null);
        this.f15498Cs = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gH */
    public void m14394gH() {
        ValueAnimator valueAnimator = this.f15489Cj;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f15490Ck.removeAllUpdateListeners();
            this.f15489Cj = null;
        }
        if (this.f15497Cr != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
            this.f15489Cj = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1000L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
            this.f15490Ck = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(1000L);
            this.f15490Ck.addListener(new AnimatorListenerAdapter() { // from class: com.baidu.ar.kc.21
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    Message message = new Message();
                    message.what = 1001;
                    C3261kc.this.f15497Cr.sendMessageDelayed(message, 4000L);
                }
            });
        }
    }

    /* JADX INFO: renamed from: gJ */
    private void m14395gJ() {
        if (this.f15507sv == null) {
            this.f15507sv = (SensorManager) this.mContext.getSystemService(C11807bt.f67045ac);
        }
        SensorManager sensorManager = this.f15507sv;
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(3), 0);
    }

    /* JADX INFO: renamed from: gK */
    private void m14396gK() {
        SensorManager sensorManager = this.f15507sv;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.f15507sv = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gM */
    public void m14397gM() {
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.24
                @Override // java.lang.Runnable
                public void run() {
                    C3261kc.this.f15459BF.removeMessages(1002);
                    C3261kc.this.f15477BX = false;
                    C3261kc c3261kc = C3261kc.this;
                    c3261kc.m14374a(c3261kc.f15478BY, true);
                    C3261kc.this.f15478BY = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gN */
    public void m14398gN() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gO */
    public void m14399gO() {
        if (this.f15460BG == null) {
            RelativeLayout relativeLayout = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_lift_up_group);
            this.f15460BG = relativeLayout;
            relativeLayout.setBackgroundColor(Color.parseColor("#B2000000"));
        }
        if (this.f15462BI == null) {
            this.f15462BI = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_top_bar);
        }
        this.f15462BI.setVisibility(0);
        this.f15460BG.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gP */
    public void m14400gP() {
        this.f15482Cc.append("算法库加载失败 \n");
        m14384cg(this.f15482Cc.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gQ */
    public void m14401gQ() {
        this.f15482Cc.append("session 创建失败\n");
        m14384cg(this.f15482Cc.toString());
        RelativeLayout relativeLayout = this.f15468BO;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f15460BG;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = this.f15471BR;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.f15470BQ;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        RelativeLayout relativeLayout5 = this.f15467BN;
        if (relativeLayout5 != null) {
            relativeLayout5.setVisibility(8);
        }
        if (this.f15469BP == null) {
            this.f15469BP = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_net_fail_group);
        }
        m14396gK();
        this.f15459BF.removeCallbacksAndMessages(null);
        this.f15469BP.findViewById(C3594R.id.bdar_button_netfail_reset).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.ar.kc.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3261kc.this.f15464BK != null) {
                    C3261kc.this.f15464BK.onClick(view);
                }
                C3261kc.this.f15477BX = false;
                if (C3261kc.this.f15460BG != null) {
                    C3261kc.this.f15460BG.setVisibility(8);
                }
                if (C3261kc.this.f15467BN != null) {
                    C3261kc.this.f15467BN.setVisibility(8);
                }
                if (C3261kc.this.f15470BQ != null) {
                    C3261kc.this.f15470BQ.setVisibility(8);
                }
                if (C3261kc.this.f15468BO != null) {
                    C3261kc.this.f15468BO.setVisibility(8);
                }
                if (C3261kc.this.f15471BR != null) {
                    C3261kc.this.f15471BR.setVisibility(8);
                }
                if (C3261kc.this.f15469BP != null) {
                    C3261kc.this.f15469BP.setVisibility(8);
                }
                C3261kc.this.f15472BS = false;
                C3261kc.this.f15466BM = 0L;
                C3261kc.this.m14406gZ();
                C3261kc.this.f15482Cc.append("点击网络异常的重试\n");
                C3261kc c3261kc = C3261kc.this;
                c3261kc.m14384cg(c3261kc.f15482Cc.toString());
            }
        });
        this.f15469BP.setBackgroundColor(Color.parseColor("#B2000000"));
        this.f15469BP.setVisibility(0);
    }

    /* JADX INFO: renamed from: gR */
    private void m14402gR() {
        this.f15482Cc.append("创建定位中UI \n");
        m14384cg(this.f15482Cc.toString());
        RelativeLayout relativeLayout = this.f15468BO;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f15460BG;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = this.f15471BR;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.f15469BP;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        if (this.f15470BQ == null) {
            this.f15470BQ = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_locgoing_group);
        }
        this.f15470BQ.setVisibility(0);
        ImageView imageView = (ImageView) this.f15457BD.findViewById(C3594R.id.bdar_image_scan);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C3278kt.m14530a(this.mContext, 340.0f), -1);
        layoutParams.setMargins(-((int) C3278kt.m14530a(this.mContext, 340.0f)), 0, 0, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.startAnimation(AnimationUtils.loadAnimation(this.mContext, C3594R.anim.bdar_wsdk_anim_rg_scan));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gS */
    public void m14403gS() {
        this.f15482Cc.append("创建定位成功UI \n");
        m14384cg(this.f15482Cc.toString());
        RelativeLayout relativeLayout = this.f15468BO;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f15460BG;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = this.f15467BN;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.f15470BQ;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        RelativeLayout relativeLayout5 = this.f15469BP;
        if (relativeLayout5 != null) {
            relativeLayout5.setVisibility(8);
        }
        RelativeLayout relativeLayout6 = this.f15462BI;
        if (relativeLayout6 != null) {
            relativeLayout6.setVisibility(8);
        }
        if (this.f15471BR == null) {
            this.f15471BR = (RelativeLayout) this.f15457BD.findViewById(C3594R.id.bdar_locfinish_group);
        }
        this.f15471BR.setVisibility(0);
        final TextView textView = (TextView) this.f15457BD.findViewById(C3594R.id.bdar_text_loc_finish);
        final String string = this.mContext.getResources().getString(C3594R.string.bdar_hint_Loc_finish);
        ValueAnimator duration = ValueAnimator.ofInt(0, 3).setDuration(1000L);
        duration.setRepeatCount(-1);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.ar.kc.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                textView.setText(string + C3261kc.this.f15502Cw[iIntValue % C3261kc.this.f15502Cw.length]);
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gT */
    public void m14404gT() {
        RelativeLayout relativeLayout = this.f15460BG;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f15467BN;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = this.f15470BQ;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.f15468BO;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        RelativeLayout relativeLayout5 = this.f15469BP;
        if (relativeLayout5 != null) {
            relativeLayout5.setVisibility(8);
        }
        RelativeLayout relativeLayout6 = this.f15471BR;
        if (relativeLayout6 != null) {
            relativeLayout6.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: gU */
    private void m14405gU() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.9
            @Override // java.lang.Runnable
            public void run() {
                if (C3261kc.this.f15485Cf != null) {
                    C3261kc.this.f15485Cf.setBackground(C3261kc.this.f15485Cf.getContext().getDrawable(C3594R.drawable.bdar_round_button_red));
                }
                if (C3261kc.this.f15486Cg != null) {
                    C3261kc.this.f15486Cg.setBackground(C3261kc.this.f15486Cg.getContext().getDrawable(C3594R.drawable.bdar_round_button_red));
                }
                if (C3261kc.this.f15487Ch != null) {
                    C3261kc.this.f15487Ch.setBackground(C3261kc.this.f15487Ch.getContext().getDrawable(C3594R.drawable.bdar_round_button_red));
                }
                if (C3261kc.this.f15488Ci != null) {
                    C3261kc.this.f15488Ci.setBackground(C3261kc.this.f15488Ci.getContext().getDrawable(C3594R.drawable.bdar_round_button_red));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gZ */
    public void m14406gZ() {
        m14395gJ();
    }

    private String getDateToString(long j10) {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(j10));
    }

    /* JADX INFO: renamed from: ha */
    private void m14408ha() {
        RelativeLayout relativeLayout;
        if (this.f15457BD == null || (relativeLayout = this.f15470BQ) == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: hb */
    private void m14409hb() {
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.removeMessages(1001);
            this.f15459BF.removeMessages(1002);
            this.f15459BF.removeMessages(1003);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m14428V(final int i10) {
        Handler handler;
        if (this.f15457BD == null || (handler = this.f15459BF) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.baidu.ar.kc.3
            @Override // java.lang.Runnable
            public void run() {
                int i11 = i10;
                if (i11 == 0) {
                    C3261kc.this.m14399gO();
                } else if (i11 == 1) {
                    C3261kc.this.m14376ab(false);
                } else {
                    if (i11 != 9) {
                        return;
                    }
                    C3261kc.this.m14398gN();
                }
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public void m14429W(int i10) {
        if (i10 > 1) {
            this.f15495Cp = true;
        }
        this.f15482Cc.append("********定位成功 定位结果：" + i10 + "个 \n");
        m14384cg(this.f15482Cc.toString());
        m14396gK();
        if (this.f15459BF != null) {
            m14409hb();
            this.f15459BF.post(new Runnable() { // from class: com.baidu.ar.kc.10
                @Override // java.lang.Runnable
                public void run() {
                    C3261kc.this.f15477BX = true;
                    C3261kc.this.m14403gS();
                }
            });
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m14430Y(boolean z10) {
        this.f15493Cn = z10;
    }

    /* JADX INFO: renamed from: Z */
    public void m14431Z(boolean z10) {
        if (z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.22
                @Override // java.lang.Runnable
                public void run() {
                    if (C3261kc.this.f15486Cg != null) {
                        C3261kc.this.f15486Cg.setBackground(C3261kc.this.f15486Cg.getResources().getDrawable(C3594R.drawable.bdar_round_button_greed));
                        C3261kc.this.f15486Cg.setTextColor(-16777216);
                        C3261kc.this.f15486Cg.setText("R");
                    }
                }
            });
            Handler handler = this.f15459BF;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.baidu.ar.kc.23
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3261kc.this.f15460BG != null) {
                            C3261kc.this.f15460BG.setVisibility(8);
                        }
                        if (C3261kc.this.f15467BN != null) {
                            C3261kc.this.f15467BN.setVisibility(8);
                        }
                        if (C3261kc.this.f15470BQ != null) {
                            C3261kc.this.f15470BQ.setVisibility(8);
                        }
                        if (C3261kc.this.f15468BO != null) {
                            C3261kc.this.f15468BO.setVisibility(8);
                        }
                        if (C3261kc.this.f15471BR != null) {
                            C3261kc.this.f15471BR.setVisibility(8);
                        }
                        C3261kc.this.f15459BF.removeCallbacksAndMessages(null);
                        C3261kc.this.f15482Cc.append("渲染路线 \n");
                        C3261kc c3261kc = C3261kc.this;
                        c3261kc.m14384cg(c3261kc.f15482Cc.toString());
                        if (C3261kc.this.f15486Cg != null) {
                            C3261kc.this.f15486Cg.setBackground(C3261kc.this.f15486Cg.getResources().getDrawable(C3594R.drawable.bdar_round_button_greed));
                            C3261kc.this.f15486Cg.setTextColor(-16777216);
                            C3261kc.this.f15486Cg.setText("R");
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: aa */
    public void m14435aa(boolean z10) {
        Handler handler;
        Runnable runnable;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f15505dK > 100) {
            this.f15505dK = jCurrentTimeMillis;
            if (z10) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.25
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3261kc.this.f15487Ch != null) {
                            C3261kc.this.f15487Ch.setBackground(C3261kc.this.f15487Ch.getResources().getDrawable(C3594R.drawable.bdar_round_button_greed));
                            C3261kc.this.f15487Ch.setTextColor(-16777216);
                            C3261kc.this.f15487Ch.setText("A");
                        }
                    }
                });
                handler = this.f15459BF;
                if (handler != null) {
                    runnable = new Runnable() { // from class: com.baidu.ar.kc.26
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C3261kc.this.f15480Ca != null) {
                                C3261kc.this.f15480Ca.setText("AREngine Tracking");
                                C3261kc.this.f15480Ca.setTextColor(-16711936);
                            }
                        }
                    };
                    handler.post(runnable);
                }
            } else {
                m14405gU();
                handler = this.f15459BF;
                if (handler != null) {
                    runnable = new Runnable() { // from class: com.baidu.ar.kc.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C3261kc.this.f15480Ca != null) {
                                C3261kc.this.f15480Ca.setText("AREngine Pause");
                                C3261kc.this.f15480Ca.setTextColor(-65536);
                            }
                        }
                    };
                    handler.post(runnable);
                }
            }
        }
        this.f15476BW = z10;
    }

    /* JADX INFO: renamed from: ac */
    public void m14436ac(final boolean z10) {
        this.f15482Cc.append("hideARUI \n");
        m14384cg(this.f15482Cc.toString());
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.13
                @Override // java.lang.Runnable
                public void run() {
                    C3261kc.this.m14404gT();
                    if (z10) {
                        C3261kc.this.f15496Cq = 0;
                    }
                    C3261kc.this.f15477BX = false;
                    C3261kc.this.f15466BM = 0L;
                }
            });
        }
    }

    /* JADX INFO: renamed from: ad */
    public void m14437ad(final boolean z10) {
        this.f15482Cc.append(z10 ? "runAbilityResult success \n" : "runAbilityResult fail \n");
        m14384cg(this.f15482Cc.toString());
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.18
            @Override // java.lang.Runnable
            public void run() {
                Button button;
                Resources resources;
                int i10;
                if (C3261kc.this.f15488Ci != null) {
                    boolean z11 = z10;
                    C3261kc c3261kc = C3261kc.this;
                    if (z11) {
                        button = c3261kc.f15488Ci;
                        resources = C3261kc.this.f15488Ci.getResources();
                        i10 = C3594R.drawable.bdar_round_button_greed;
                    } else {
                        button = c3261kc.f15488Ci;
                        resources = C3261kc.this.f15488Ci.getResources();
                        i10 = C3594R.drawable.bdar_round_button_red;
                    }
                    button.setBackground(resources.getDrawable(i10));
                }
            }
        });
    }

    /* JADX INFO: renamed from: cf */
    public void m14439cf(String str) {
        this.f15482Cc.append(str + "\n");
        m14384cg(this.f15482Cc.toString());
    }

    public void choseFloor() {
        this.f15495Cp = false;
    }

    public void clearRoute() {
        this.f15482Cc.append("清除路线 \n");
        m14384cg(this.f15482Cc.toString());
    }

    /* JADX INFO: renamed from: d */
    public void m14440d(int i10, int i11, int i12, int i13) {
        ViewGroup viewGroup = this.f15457BD;
        if (viewGroup != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((RelativeLayout) viewGroup.findViewById(C3594R.id.bdar_npc_view_group)).getLayoutParams();
            layoutParams.rightMargin = i10 - i12;
            layoutParams.topMargin = i13;
            int i14 = (int) ((i12 - 13) * 0.17699115f);
            layoutParams.height = i14;
            layoutParams.width = i12;
            ImageView imageView = this.f15501Cv;
            if (imageView == null || this.f15500Cu == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.height = i14;
            layoutParams2.width = i14;
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f15500Cu.getLayoutParams();
            layoutParams3.height = i14;
            layoutParams3.width = i14;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m14441e(final float f10) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.20
            @Override // java.lang.Runnable
            public void run() {
                if (C3261kc.this.f15491Cl != null) {
                    C3261kc.this.f15491Cl.setVisibility(0);
                    C3261kc.this.f15491Cl.setText(String.valueOf(f10));
                }
            }
        });
    }

    @Override // com.baidu.p055ar.InterfaceC3260kb
    /* JADX INFO: renamed from: g */
    public void mo14351g(Message message) {
        if (this.f15459BF == null || this.f15477BX) {
            return;
        }
        switch (message.what) {
            case 1001:
                Object obj = message.obj;
                if (obj != null) {
                    ((View) obj).setVisibility(8);
                }
                m14396gK();
                m14428V(1);
                break;
            case 1002:
                Object obj2 = message.obj;
                if (obj2 != null) {
                    ((View) obj2).setVisibility(8);
                }
                m14402gR();
                Message message2 = new Message();
                message2.what = 1003;
                this.f15459BF.sendMessageDelayed(message2, 6000L);
                break;
            case 1003:
                m14408ha();
                if (!this.f15476BW) {
                    m14374a(false, true);
                } else {
                    long j10 = this.f15466BM + 1;
                    this.f15466BM = j10;
                    if (j10 < 3) {
                        m14376ab(true);
                    } else {
                        m14374a(false, false);
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: gE */
    public void m14442gE() {
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15459BF = null;
        }
        if (this.f15457BD != null) {
            this.f15457BD = null;
        }
        f15456BC = null;
    }

    /* JADX INFO: renamed from: gI */
    public void m14443gI() {
        this.f15482Cc.append("发帧啦~~~~~~~~\n");
        m14384cg(this.f15482Cc.toString());
    }

    /* JADX INFO: renamed from: gL */
    public boolean m14444gL() {
        return this.f15494Co;
    }

    /* JADX INFO: renamed from: gV */
    public void m14445gV() {
        this.f15476BW = true;
        this.f15492Cm = true;
    }

    /* JADX INFO: renamed from: gW */
    public void m14446gW() {
        this.f15482Cc.append("showARUI\n");
        m14384cg(this.f15482Cc.toString());
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.12
                @Override // java.lang.Runnable
                public void run() {
                    if (C3261kc.this.f15460BG != null) {
                        C3261kc.this.f15460BG.setVisibility(8);
                    }
                    if (C3261kc.this.f15467BN != null) {
                        C3261kc.this.f15467BN.setVisibility(8);
                    }
                    if (C3261kc.this.f15470BQ != null) {
                        C3261kc.this.f15470BQ.setVisibility(8);
                    }
                    if (C3261kc.this.f15468BO != null) {
                        C3261kc.this.f15468BO.setVisibility(8);
                    }
                    if (C3261kc.this.f15469BP != null) {
                        C3261kc.this.f15469BP.setVisibility(8);
                    }
                    if (C3261kc.this.f15471BR != null) {
                        C3261kc.this.f15471BR.setVisibility(8);
                    }
                    C3261kc.this.f15472BS = false;
                    C3261kc.this.f15466BM = 0L;
                    C3261kc.this.m14406gZ();
                    C3261kc.this.f15496Cq = 1;
                }
            });
        }
    }

    /* JADX INFO: renamed from: gX */
    public boolean m14447gX() {
        return this.f15496Cq == 0;
    }

    /* JADX INFO: renamed from: gY */
    public void m14448gY() {
        this.f15495Cp = false;
        this.f15482Cc.append("resetUI \n");
        m14384cg(this.f15482Cc.toString());
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.14
                @Override // java.lang.Runnable
                public void run() {
                    C3261kc.this.f15477BX = false;
                    C3261kc.this.m14404gT();
                    C3261kc.this.f15472BS = false;
                    C3261kc.this.f15466BM = 0L;
                    if (C3261kc.this.f15496Cq == 0) {
                        return;
                    }
                    C3261kc.this.f15482Cc.append("resetUI:resetUIControllerState \n");
                    C3261kc c3261kc = C3261kc.this;
                    c3261kc.m14384cg(c3261kc.f15482Cc.toString());
                    C3261kc.this.m14406gZ();
                }
            });
        }
    }

    /* JADX INFO: renamed from: hc */
    public void m14449hc() {
        this.f15483Cd++;
        this.f15482Cc.append("********定位成功 第：" + this.f15483Cd + "次定位成功 \n");
        m14384cg(this.f15482Cc.toString());
    }

    /* JADX INFO: renamed from: hd */
    public void m14450hd() {
        Button button = this.f15485Cf;
        if (button != null) {
            button.setBackground(button.getResources().getDrawable(C3594R.drawable.bdar_round_button_greed));
            this.f15485Cf.setText("L");
            this.f15485Cf.setTextColor(-16777216);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    public void onCaseDestroy() {
        this.f15482Cc.append("case 销毁完成 \n");
        m14384cg(this.f15482Cc.toString());
    }

    public void onCreateSessionFail() {
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.15
                @Override // java.lang.Runnable
                public void run() {
                    C3261kc.this.m14401gQ();
                }
            });
        }
    }

    public void onCreateVpasAlgoFail() {
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.16
                @Override // java.lang.Runnable
                public void run() {
                    C3261kc.this.m14400gP();
                }
            });
        }
    }

    public void onPause() {
        this.f15478BY = true;
        this.f15477BX = false;
        this.f15482Cc.append("onPause\n");
        m14384cg(this.f15482Cc.toString());
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m14404gT();
        if (!this.f15492Cm) {
            this.f15476BW = false;
        }
        Handler handler2 = this.f15497Cr;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f15497Cr = null;
            m14434a(false, (NavigationNpc) null);
        }
        m14405gU();
    }

    public void onResume() {
        int i10 = this.f15496Cq;
        StringBuffer stringBuffer = this.f15482Cc;
        if (i10 == 0) {
            stringBuffer.append("resume 拦截~~~~ \n");
            m14384cg(this.f15482Cc.toString());
            return;
        }
        stringBuffer.append("onResume \n");
        m14384cg(this.f15482Cc.toString());
        m14404gT();
        this.f15472BS = false;
        this.f15466BM = 0L;
        m14406gZ();
    }

    public void onResuourceCreated() {
        this.f15482Cc.append("case 加载完成 \n");
        m14384cg(this.f15482Cc.toString());
        Button button = this.f15484Ce;
        if (button != null) {
            button.setBackground(button.getResources().getDrawable(C3594R.drawable.bdar_round_button_greed));
            this.f15484Ce.setTextColor(-16777216);
            this.f15484Ce.setText("C");
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f10 = sensorEvent.values[1];
        this.f15506sY = Math.abs(f10);
        long jAbs = Math.abs(this.f15473BT - System.currentTimeMillis()) / 1000;
        if (this.f15472BS || jAbs < 1) {
            return;
        }
        this.f15473BT = System.currentTimeMillis();
        if (Math.abs(f10) < this.f15474BU) {
            this.f15475BV = 1;
            m14428V(0);
            return;
        }
        this.f15458BE = true;
        this.f15472BS = true;
        if (this.f15459BF != null) {
            if (this.f15475BV != 1) {
                Message message = new Message();
                message.what = 1001;
                this.f15459BF.sendMessage(message);
            } else {
                Message message2 = new Message();
                message2.what = 1001;
                message2.obj = this.f15460BG;
                this.f15459BF.sendMessageDelayed(message2, 1000L);
            }
        }
    }

    public void onVpasAlgoStatePrint(int i10, final int i11, final float f10) {
        Handler handler;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f15505dK <= 100 || (handler = this.f15459BF) == null) {
            return;
        }
        this.f15505dK = jCurrentTimeMillis;
        handler.post(new Runnable() { // from class: com.baidu.ar.kc.19
            @Override // java.lang.Runnable
            public void run() {
                if (C3261kc.this.f15491Cl != null) {
                    C3261kc.this.f15491Cl.setVisibility(0);
                    C3261kc.this.f15491Cl.setText("stepCount:" + i11 + "\r\n stepLength:" + f10 + "\r\n VpasLocCount:" + C3261kc.this.f15483Cd);
                    C3261kc.this.f15491Cl.setTextColor(-16711936);
                }
            }
        });
    }

    public void onVpasTrackingState(final int i10) {
        Handler handler = this.f15459BF;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.kc.17
                @Override // java.lang.Runnable
                public void run() {
                    int i11;
                    if (C3261kc.this.f15503Cx && ((i11 = i10) == -86 || i11 == -1)) {
                        C3261kc.this.f15503Cx = false;
                        C3261kc.this.m14397gM();
                    }
                    if (i10 == 0) {
                        C3261kc.this.f15503Cx = true;
                    }
                }
            });
        }
    }

    public void updateAuxiliaryLPositions(TranslationPrior translationPrior) {
        m14380b(translationPrior);
    }

    /* JADX INFO: renamed from: b */
    public void m14438b(View.OnClickListener onClickListener) {
        this.f15464BK = onClickListener;
    }

    /* JADX INFO: renamed from: a */
    public static C3261kc m14371a(Context context, ViewGroup viewGroup, boolean z10) {
        if (f15456BC == null) {
            f15456BC = new C3261kc(context, viewGroup, z10);
        }
        return f15456BC;
    }

    /* JADX INFO: renamed from: a */
    public void m14432a(View.OnClickListener onClickListener) {
        this.f15463BJ = onClickListener;
    }

    /* JADX INFO: renamed from: a */
    public void m14433a(InterfaceC3259ka interfaceC3259ka) {
        this.f15465BL = interfaceC3259ka;
    }

    /* JADX INFO: renamed from: a */
    public void m14434a(final boolean z10, final NavigationNpc navigationNpc) {
        m14392gF();
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.baidu.ar.kc.11
            @Override // java.lang.Runnable
            public void run() {
                if (C3261kc.this.f15457BD != null) {
                    if (!z10 || navigationNpc == null) {
                        C3261kc.this.m14393gG();
                        return;
                    }
                    C3261kc.this.f15457BD.findViewById(C3594R.id.bdar_npc_view_group).setVisibility(0);
                    if (navigationNpc != null) {
                        C3261kc c3261kc = C3261kc.this;
                        c3261kc.f15500Cu = (ImageView) c3261kc.f15457BD.findViewById(C3594R.id.bdar_iv_npc_icon);
                        C3261kc c3261kc2 = C3261kc.this;
                        c3261kc2.f15501Cv = (ImageView) c3261kc2.f15457BD.findViewById(C3594R.id.bdar_iv_npc_dir);
                        TextView textView = (TextView) C3261kc.this.f15457BD.findViewById(C3594R.id.bdar_npc_content);
                        ((RelativeLayout) C3261kc.this.f15457BD.findViewById(C3594R.id.bdar_npc_bg)).setBackground(new BitmapDrawable(BitmapFactory.decodeFile(navigationNpc.getBGPath())));
                        C3261kc.this.f15501Cv.setImageBitmap(BitmapFactory.decodeFile(navigationNpc.getDirPath()));
                        C3261kc.this.f15500Cu.setImageBitmap(BitmapFactory.decodeFile(navigationNpc.getIconPath()));
                        if (TextUtils.isEmpty(C3261kc.this.f15498Cs) || (!C3261kc.this.f15498Cs.equals(navigationNpc.getDirPath()) && C3261kc.this.f15497Cr != null)) {
                            C3261kc.this.f15498Cs = navigationNpc.getDirPath();
                            C3261kc.this.f15497Cr.removeMessages(1001);
                            C3261kc.this.f15497Cr.removeCallbacksAndMessages(null);
                            Message message = new Message();
                            message.what = 1001;
                            C3261kc.this.f15497Cr.sendMessageDelayed(message, 4000L);
                        }
                        String titleTxt = navigationNpc.getTitleTxt();
                        int iIndexOf = titleTxt.indexOf("[");
                        int iIndexOf2 = titleTxt.indexOf("]") - 1;
                        if (iIndexOf < 0 || iIndexOf2 < 0) {
                            textView.setText(titleTxt);
                            return;
                        }
                        SpannableString spannableString = new SpannableString(titleTxt.replace("[", "").replace("]", ""));
                        spannableString.setSpan(new AbsoluteSizeSpan(55), iIndexOf, iIndexOf2, 33);
                        spannableString.setSpan(new C3262kd(55), iIndexOf, iIndexOf2, 33);
                        spannableString.setSpan(new StyleSpan(0), iIndexOf, iIndexOf2, 33);
                        textView.setText(spannableString);
                    }
                }
            }
        });
    }
}
