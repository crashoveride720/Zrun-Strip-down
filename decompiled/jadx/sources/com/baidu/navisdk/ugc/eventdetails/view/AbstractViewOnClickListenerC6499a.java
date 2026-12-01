package com.baidu.navisdk.ugc.eventdetails.view;

import android.R;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.SoftKeyboardStateHelper;
import com.baidu.navisdk.p159ui.widget.TwoStateScrollView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PullToRefreshRecyclerView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.navisdk.ugc.dialog.C6468b;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.eventdetails.adapter.C6479b;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.navisdk.ugc.eventdetails.control.C6486e;
import com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b;
import com.baidu.navisdk.ugc.eventdetails.model.C6491a;
import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.listener.InterfaceC6525a;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c;
import com.baidu.navisdk.ugc.quickinput.C6534a;
import com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView;
import com.baidu.navisdk.ugc.quickinput.tags.C6543b;
import com.baidu.navisdk.ugc.quickinput.tags.InterfaceC6542a;
import com.baidu.navisdk.ugc.utils.C6611b;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.ugc.video.C6627b;
import com.baidu.navisdk.ugc.video.C6628c;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.utils.C7431a;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractViewOnClickListenerC6499a implements InterfaceC6489b, View.OnClickListener, InterfaceC6525a, C6628c.a, VideoWidget.InterfaceC6498a, InterfaceC6527c, ViewOnClickListenerC6531c.e {

    /* JADX INFO: renamed from: A */
    private ImageView f30220A;

    /* JADX INFO: renamed from: B */
    View f30221B;

    /* JADX INFO: renamed from: C */
    private TextView f30222C;

    /* JADX INFO: renamed from: D */
    private ImageView f30223D;

    /* JADX INFO: renamed from: E */
    View f30224E;

    /* JADX INFO: renamed from: F */
    TextView f30225F;

    /* JADX INFO: renamed from: G */
    ViewGroup f30226G;

    /* JADX INFO: renamed from: H */
    View f30227H;

    /* JADX INFO: renamed from: I */
    TextView f30228I;

    /* JADX INFO: renamed from: J */
    TextView f30229J;

    /* JADX INFO: renamed from: K */
    View f30230K;

    /* JADX INFO: renamed from: L */
    TextView f30231L;

    /* JADX INFO: renamed from: M */
    ImageView f30232M;

    /* JADX INFO: renamed from: N */
    TextView f30233N;

    /* JADX INFO: renamed from: O */
    private View f30234O;

    /* JADX INFO: renamed from: P */
    private View f30235P;

    /* JADX INFO: renamed from: Q */
    private View f30236Q;

    /* JADX INFO: renamed from: U */
    private View f30240U;

    /* JADX INFO: renamed from: a */
    int f30246a;

    /* JADX INFO: renamed from: b */
    protected C6482a f30248b;

    /* JADX INFO: renamed from: d */
    private View f30252d;

    /* JADX INFO: renamed from: d0 */
    private TextView f30253d0;

    /* JADX INFO: renamed from: e */
    private View f30254e;

    /* JADX INFO: renamed from: e0 */
    private int f30255e0;

    /* JADX INFO: renamed from: f */
    private View f30256f;

    /* JADX INFO: renamed from: g */
    private View f30258g;

    /* JADX INFO: renamed from: h */
    protected ViewGroup f30260h;

    /* JADX INFO: renamed from: i0 */
    private C6628c f30263i0;

    /* JADX INFO: renamed from: j */
    C6479b f30264j;

    /* JADX INFO: renamed from: j0 */
    private C6627b f30265j0;

    /* JADX INFO: renamed from: k0 */
    ViewOnClickListenerC6531c f30267k0;

    /* JADX INFO: renamed from: l */
    private View f30268l;

    /* JADX INFO: renamed from: l0 */
    private boolean f30269l0;

    /* JADX INFO: renamed from: m */
    private ViewGroup f30270m;

    /* JADX INFO: renamed from: m0 */
    private final C6486e f30271m0;

    /* JADX INFO: renamed from: n0 */
    private InterfaceC6526b f30273n0;

    /* JADX INFO: renamed from: o */
    private InterceptTouchLinearLayout f30274o;

    /* JADX INFO: renamed from: o0 */
    private ViewTreeObserver.OnGlobalLayoutListener f30275o0;

    /* JADX INFO: renamed from: p */
    View f30276p;

    /* JADX INFO: renamed from: p0 */
    private ViewTreeObserver.OnGlobalLayoutListener f30277p0;

    /* JADX INFO: renamed from: q */
    View f30278q;

    /* JADX INFO: renamed from: q0 */
    private boolean f30279q0;

    /* JADX INFO: renamed from: r0 */
    C6491a f30281r0;

    /* JADX INFO: renamed from: s */
    ImageView f30282s;

    /* JADX INFO: renamed from: s0 */
    private d0 f30283s0;

    /* JADX INFO: renamed from: t */
    TextView f30284t;

    /* JADX INFO: renamed from: t0 */
    private c0 f30285t0;

    /* JADX INFO: renamed from: u */
    TextView f30286u;

    /* JADX INFO: renamed from: w */
    TextView f30290w;

    /* JADX INFO: renamed from: x */
    ViewGroup f30292x;

    /* JADX INFO: renamed from: y */
    View f30294y;

    /* JADX INFO: renamed from: z */
    private TextView f30296z;

    /* JADX INFO: renamed from: c */
    protected View f30250c = null;

    /* JADX INFO: renamed from: i */
    private PullToRefreshRecyclerView f30262i = null;

    /* JADX INFO: renamed from: k */
    private boolean f30266k = false;

    /* JADX INFO: renamed from: n */
    View f30272n = null;

    /* JADX INFO: renamed from: r */
    TextView f30280r = null;

    /* JADX INFO: renamed from: v */
    TextView f30288v = null;

    /* JADX INFO: renamed from: R */
    private TextView f30237R = null;

    /* JADX INFO: renamed from: S */
    private ImageView f30238S = null;

    /* JADX INFO: renamed from: T */
    private C6468b f30239T = null;

    /* JADX INFO: renamed from: V */
    private EditText f30241V = null;

    /* JADX INFO: renamed from: W */
    private ImageView f30242W = null;

    /* JADX INFO: renamed from: X */
    private View f30243X = null;

    /* JADX INFO: renamed from: Y */
    private ImageView f30244Y = null;

    /* JADX INFO: renamed from: Z */
    private ImageView f30245Z = null;

    /* JADX INFO: renamed from: a0 */
    private ImageView f30247a0 = null;

    /* JADX INFO: renamed from: b0 */
    private boolean f30249b0 = false;

    /* JADX INFO: renamed from: c0 */
    private boolean f30251c0 = false;

    /* JADX INFO: renamed from: f0 */
    private boolean f30257f0 = false;

    /* JADX INFO: renamed from: g0 */
    private boolean f30259g0 = false;

    /* JADX INFO: renamed from: h0 */
    private boolean f30261h0 = false;

    /* JADX INFO: renamed from: u0 */
    private boolean f30287u0 = false;

    /* JADX INFO: renamed from: v0 */
    private final AbstractC7421f<String, String> f30289v0 = new u("UgcModule_EventDetails-EnablePullTask", null);

    /* JADX INFO: renamed from: w0 */
    private final C6486e.d f30291w0 = new w();

    /* JADX INFO: renamed from: x0 */
    private final C6486e.d f30293x0 = new x();

    /* JADX INFO: renamed from: y0 */
    private final View.OnFocusChangeListener f30295y0 = new n();

    /* JADX INFO: renamed from: z0 */
    private final TextWatcher f30297z0 = new r();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$a */
    public class a implements C6479b.f {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.adapter.C6479b.f
        /* JADX INFO: renamed from: a */
        public void mo31674a(C6495e.a aVar) {
            AbstractViewOnClickListenerC6499a.this.f30248b.m31756a(aVar);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$a0 */
    public class a0 implements PullToRefreshRecyclerView.PagingableListener {
        public a0() {
        }

        @Override // com.baidu.navisdk.ui.widget.ptrrecyclerview.PullToRefreshRecyclerView.PagingableListener
        public void onLoadMoreItems() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "onLoadMoreItems:  --> ");
                TipTool.onCreateToastDialog(AbstractViewOnClickListenerC6499a.this.f30248b.m31773f(), "onLoadMoreItems");
            }
            C7411b.m39083r().m39087a("3.u.2.2", null, null, null);
            AbstractViewOnClickListenerC6499a.this.f30248b.m31765b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onTouch: action --> " + motionEvent.getAction());
            if (motionEvent.getAction() == 1) {
                AbstractViewOnClickListenerC6499a.this.mo32113g(true);
            }
            return motionEvent.getAction() == 1 || motionEvent.getAction() == 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$b0 */
    public class b0 implements BaseLoadMoreView.OnDrawListener {
        public b0() {
        }

        @Override // com.baidu.navisdk.ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView.OnDrawListener
        public boolean onDrawLoadMore(Canvas canvas, RecyclerView recyclerView) {
            if (AbstractViewOnClickListenerC6499a.this.f30270m.getChildCount() == 0) {
                View viewM31822a = AbstractViewOnClickListenerC6499a.this.f30271m0 != null ? AbstractViewOnClickListenerC6499a.this.f30271m0.m31822a(AbstractViewOnClickListenerC6499a.this.f30248b.m31773f()) : null;
                if (viewM31822a != null) {
                    ViewParent parent = viewM31822a.getParent();
                    if (parent != null && (parent instanceof ViewGroup)) {
                        ((ViewGroup) parent).removeView(viewM31822a);
                    }
                    AbstractViewOnClickListenerC6499a.this.f30270m.addView(viewM31822a, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            AbstractViewOnClickListenerC6499a.this.f30270m.setVisibility(0);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$c */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onTouch: action --> " + motionEvent.getAction());
            if (motionEvent.getAction() == 1) {
                AbstractViewOnClickListenerC6499a.this.mo32113g(false);
            }
            return motionEvent.getAction() == 1 || motionEvent.getAction() == 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$c0 */
    public interface c0 {
        /* JADX INFO: renamed from: a */
        void mo32126a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6482a c6482a = AbstractViewOnClickListenerC6499a.this.f30248b;
            if (c6482a != null) {
                c6482a.m31792x();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$d0 */
    public interface d0 {
        /* JADX INFO: renamed from: a */
        void mo32127a(TwoStateScrollView.DragState dragState);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6499a.this.m32035H();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractViewOnClickListenerC6499a.this.f30262i == null || !AbstractViewOnClickListenerC6499a.this.f30279q0) {
                return;
            }
            AbstractViewOnClickListenerC6499a.this.f30262i.goToTop();
            AbstractViewOnClickListenerC6499a.this.m32032G();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$g */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6499a.this.m32043O();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6499a.this.m32095w();
            AbstractViewOnClickListenerC6499a.this.m32029E();
            AbstractViewOnClickListenerC6499a.this.m32076h(false);
            C6473g.m31595e().m31600a(AbstractViewOnClickListenerC6499a.this.f30248b.m31769d(), BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, AbstractViewOnClickListenerC6499a.this.f30273n0, AbstractViewOnClickListenerC6499a.this.f30263i0, AbstractViewOnClickListenerC6499a.this, 2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractViewOnClickListenerC6499a.this.f30241V == null || !AbstractViewOnClickListenerC6499a.this.f30249b0) {
                return;
            }
            AbstractViewOnClickListenerC6499a.this.f30249b0 = false;
            if (AbstractViewOnClickListenerC6499a.this.f30238S != null) {
                AbstractViewOnClickListenerC6499a.this.f30238S.setVisibility(8);
            }
            if (AbstractViewOnClickListenerC6499a.this.f30242W != null) {
                AbstractViewOnClickListenerC6499a.this.f30242W.setVisibility(8);
            }
            if (AbstractViewOnClickListenerC6499a.this.f30241V != null) {
                AbstractViewOnClickListenerC6499a.this.f30241V.setText("");
            }
            if (AbstractViewOnClickListenerC6499a.this.f30237R != null) {
                AbstractViewOnClickListenerC6499a.this.f30237R.setText("");
                AbstractViewOnClickListenerC6499a.this.f30237R.setHint(C7080b.m37807g(C4662R.string.nsdk_string_ugc_detail_post_comment_prompt));
                AbstractViewOnClickListenerC6499a.this.f30237R.setHintTextColor(C7080b.m37796b(C4662R.color.nsdk_ugc_txt_normal));
            }
            AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31939g(null);
            AbstractViewOnClickListenerC6499a.this.m32047S();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6499a.this.m32095w();
            if (C7086h.m37839a()) {
                return;
            }
            boolean zM31789u = AbstractViewOnClickListenerC6499a.this.f30248b.m31789u();
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = AbstractViewOnClickListenerC6499a.this;
            if (zM31789u) {
                TipTool.onCreateToastDialog(abstractViewOnClickListenerC6499a.f30248b.m31773f(), "正在发布中...");
                return;
            }
            boolean zM38033a = C7259d0.m38033a(abstractViewOnClickListenerC6499a.f30248b.m31773f());
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a2 = AbstractViewOnClickListenerC6499a.this;
            if (!zM38033a) {
                TipTool.onCreateToastDialog(abstractViewOnClickListenerC6499a2.f30248b.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
                return;
            }
            String strM32357a = C6516d.m32357a(abstractViewOnClickListenerC6499a2.f30281r0.m31874m());
            boolean zIsEmpty = TextUtils.isEmpty(strM32357a);
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a3 = AbstractViewOnClickListenerC6499a.this;
            if (zIsEmpty) {
                TipTool.onCreateToastDialog(abstractViewOnClickListenerC6499a3.f30248b.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_lackgps));
                return;
            }
            abstractViewOnClickListenerC6499a3.f30248b.m31779k().m31961r(strM32357a);
            if (AbstractViewOnClickListenerC6499a.this.f30248b.m31749B()) {
                return;
            }
            AbstractViewOnClickListenerC6499a.this.f30248b.m31751D();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$k */
    public class k implements InterfaceC6506h {
        public k(AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a) {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.view.InterfaceC6506h
        /* JADX INFO: renamed from: a */
        public boolean mo32128a(MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$l */
    public class l implements View.OnTouchListener {
        public l(AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$n */
    public class n implements View.OnFocusChangeListener {
        public n() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                return;
            }
            AbstractViewOnClickListenerC6499a.this.m32098y();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$o */
    public class o implements SoftKeyboardStateHelper.SoftKeyboardStateListener {
        public o() {
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardClosed() {
            AbstractViewOnClickListenerC6499a.this.m32095w();
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardOpened(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$p */
    public class p implements QuickInputPromptView.InterfaceC6537b {
        public p() {
        }

        @Override // com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView.InterfaceC6537b
        /* JADX INFO: renamed from: a */
        public void mo32131a(String str, String str2) {
            AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31916a(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$q */
    public class q implements InterfaceC6542a {
        public q() {
        }

        @Override // com.baidu.navisdk.ugc.quickinput.tags.InterfaceC6542a
        /* JADX INFO: renamed from: a */
        public void mo32132a(int i10, String str, int i11) {
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = AbstractViewOnClickListenerC6499a.this;
            if (i11 == 2) {
                abstractViewOnClickListenerC6499a.f30248b.m31779k().m31909a(i10, str);
            } else {
                abstractViewOnClickListenerC6499a.f30248b.m31779k().m31923b(i10, str);
            }
            AbstractViewOnClickListenerC6499a.this.m32047S();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$r */
    public class r implements TextWatcher {
        public r() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (AbstractViewOnClickListenerC6499a.this.f30241V == null) {
                return;
            }
            int length = editable.length();
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = AbstractViewOnClickListenerC6499a.this;
            if (length <= 0) {
                if (abstractViewOnClickListenerC6499a.f30249b0) {
                    AbstractViewOnClickListenerC6499a.this.f30249b0 = false;
                    if (AbstractViewOnClickListenerC6499a.this.f30238S != null) {
                        AbstractViewOnClickListenerC6499a.this.f30238S.setVisibility(8);
                    }
                    if (AbstractViewOnClickListenerC6499a.this.f30242W != null) {
                        AbstractViewOnClickListenerC6499a.this.f30242W.setVisibility(8);
                    }
                }
            } else if (!abstractViewOnClickListenerC6499a.f30249b0) {
                AbstractViewOnClickListenerC6499a.this.f30249b0 = true;
                if (AbstractViewOnClickListenerC6499a.this.f30238S != null) {
                    AbstractViewOnClickListenerC6499a.this.f30238S.setVisibility(0);
                }
                if (AbstractViewOnClickListenerC6499a.this.f30242W != null) {
                    AbstractViewOnClickListenerC6499a.this.f30242W.setVisibility(0);
                }
            }
            if (editable.length() > 40) {
                AbstractViewOnClickListenerC6499a.this.f30241V.setText(AbstractViewOnClickListenerC6499a.this.f30241V.getText().toString().substring(0, 40));
                Selection.setSelection(AbstractViewOnClickListenerC6499a.this.f30241V.getText(), 40);
                TipTool.onCreateToastDialog(AbstractViewOnClickListenerC6499a.this.f30248b.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_content_max_length));
            }
            AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31939g(AbstractViewOnClickListenerC6499a.this.f30241V.getText().toString().trim());
            AbstractViewOnClickListenerC6499a.this.m32047S();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$s */
    public class s implements ViewTreeObserver.OnGlobalLayoutListener {
        public s() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            AbstractViewOnClickListenerC6499a.this.m32106b(1);
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = AbstractViewOnClickListenerC6499a.this;
            abstractViewOnClickListenerC6499a.m32052a(abstractViewOnClickListenerC6499a.f30256f);
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a2 = AbstractViewOnClickListenerC6499a.this;
            abstractViewOnClickListenerC6499a2.m32063b(abstractViewOnClickListenerC6499a2.f30256f, AbstractViewOnClickListenerC6499a.this.f30277p0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$t */
    public class t implements Animation.AnimationListener {
        public t() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractViewOnClickListenerC6499a.this.m32025C();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$u */
    public class u extends AbstractC7421f<String, String> {
        public u(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (AbstractViewOnClickListenerC6499a.this.f30262i == null) {
                return null;
            }
            AbstractViewOnClickListenerC6499a.this.f30262i.setScrollSupport(true);
            AbstractViewOnClickListenerC6499a.this.f30262i.onFinishLoading(true, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$v */
    public class v implements Animator.AnimatorListener {
        public v() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup = AbstractViewOnClickListenerC6499a.this.f30260h;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$w */
    public class w implements C6486e.d {
        public w() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6486e.d
        public void onAction(int i10) {
            if (i10 != 1) {
                return;
            }
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "mOutlineLoadingListener: --> ACTION_RETRY");
            AbstractViewOnClickListenerC6499a.this.m32106b(1);
            AbstractViewOnClickListenerC6499a.this.m32025C();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$x */
    public class x implements C6486e.d {
        public x() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6486e.d
        public void onAction(int i10) {
            if (i10 != 1) {
                return;
            }
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "mCommentsLoadingListener: --> ACTION_RETRY");
            AbstractViewOnClickListenerC6499a.this.m32100z();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$y */
    public class y implements ViewTreeObserver.OnGlobalLayoutListener {
        public y() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "onGlobalLayout: outlineViewContainer --> " + AbstractViewOnClickListenerC6499a.this.f30276p + ", scrollViewInited: " + AbstractViewOnClickListenerC6499a.this.f30257f0);
            }
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = AbstractViewOnClickListenerC6499a.this;
            if (abstractViewOnClickListenerC6499a.f30276p == null || abstractViewOnClickListenerC6499a.f30257f0) {
                return;
            }
            int measuredHeight = AbstractViewOnClickListenerC6499a.this.f30276p.getMeasuredHeight();
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a2 = AbstractViewOnClickListenerC6499a.this;
            int i10 = abstractViewOnClickListenerC6499a2.f30246a;
            if (i10 == 1) {
                abstractViewOnClickListenerC6499a2.m32020A();
                if (AbstractViewOnClickListenerC6499a.this.f30262i != null) {
                    int measuredHeight2 = AbstractViewOnClickListenerC6499a.this.f30258g.getMeasuredHeight() - AbstractViewOnClickListenerC6499a.this.f30262i.getTopMargin();
                    AbstractViewOnClickListenerC6499a.this.f30262i.setHeights(measuredHeight, measuredHeight2);
                    int iMax = Math.max((measuredHeight2 - measuredHeight) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_detail_post_comment_height), JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_161dp));
                    if (AbstractViewOnClickListenerC6499a.this.f30248b.m31788t()) {
                        iMax -= ScreenUtil.getInstance().getStatusBarHeight(AbstractViewOnClickListenerC6499a.this.f30248b.m31769d());
                    }
                    AbstractViewOnClickListenerC6499a.this.f30264j.m31664a(iMax);
                    AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a3 = AbstractViewOnClickListenerC6499a.this;
                    abstractViewOnClickListenerC6499a3.f30264j.m31671a(abstractViewOnClickListenerC6499a3.f30248b.m31779k().m31926c(), AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31890F(), AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31950m());
                    AbstractViewOnClickListenerC6499a.this.f30264j.notifyDataSetChanged();
                    boolean z10 = AbstractViewOnClickListenerC6499a.this.f30269l0;
                    AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a4 = AbstractViewOnClickListenerC6499a.this;
                    if (z10) {
                        abstractViewOnClickListenerC6499a4.f30269l0 = false;
                        PullToRefreshRecyclerView pullToRefreshRecyclerView = AbstractViewOnClickListenerC6499a.this.f30262i;
                        TwoStateScrollView.DragState dragState = TwoStateScrollView.DragState.BOTTOM;
                        pullToRefreshRecyclerView.status = dragState;
                        AbstractViewOnClickListenerC6499a.this.f30248b.m31758a(dragState);
                        AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a5 = AbstractViewOnClickListenerC6499a.this;
                        abstractViewOnClickListenerC6499a5.f30257f0 = abstractViewOnClickListenerC6499a5.f30262i.goToTop(2);
                    } else {
                        abstractViewOnClickListenerC6499a4.f30257f0 = abstractViewOnClickListenerC6499a4.f30262i.goToBottom(2);
                    }
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("UgcModule_EventDetails", "onGlobalLayout: scrollViewInited --> " + AbstractViewOnClickListenerC6499a.this.f30257f0);
                    }
                    if (AbstractViewOnClickListenerC6499a.this.f30248b.m31775g() == TwoStateScrollView.DragState.TOP) {
                        AbstractViewOnClickListenerC6499a.this.f30259g0 = true;
                    }
                }
            } else if (i10 == 0) {
                if (abstractViewOnClickListenerC6499a2.f30252d != null) {
                    AbstractViewOnClickListenerC6499a.this.f30252d.setVisibility(8);
                }
                if (AbstractViewOnClickListenerC6499a.this.f30262i != null) {
                    AbstractViewOnClickListenerC6499a.this.f30262i.setVisibility(8);
                }
                if (AbstractViewOnClickListenerC6499a.this.f30270m != null) {
                    AbstractViewOnClickListenerC6499a.this.f30270m.setVisibility(8);
                }
                if (AbstractViewOnClickListenerC6499a.this.f30268l != null) {
                    AbstractViewOnClickListenerC6499a.this.f30268l.setVisibility(8);
                }
                if (AbstractViewOnClickListenerC6499a.this.f30234O != null) {
                    AbstractViewOnClickListenerC6499a.this.f30234O.setVisibility(8);
                }
            }
            if (AbstractViewOnClickListenerC6499a.this.f30281r0.m31873l()) {
                AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a6 = AbstractViewOnClickListenerC6499a.this;
                abstractViewOnClickListenerC6499a6.m32053a(abstractViewOnClickListenerC6499a6.f30276p, measuredHeight - abstractViewOnClickListenerC6499a6.f30260h.getHeight());
                AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a7 = AbstractViewOnClickListenerC6499a.this;
                abstractViewOnClickListenerC6499a7.m32053a(abstractViewOnClickListenerC6499a7.f30268l, measuredHeight - AbstractViewOnClickListenerC6499a.this.f30260h.getHeight());
            }
            AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a8 = AbstractViewOnClickListenerC6499a.this;
            abstractViewOnClickListenerC6499a8.m32063b(abstractViewOnClickListenerC6499a8.f30274o, AbstractViewOnClickListenerC6499a.this.f30275o0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$z */
    public class z implements TwoStateScrollView.OnStatusChangeListener {
        public z() {
        }

        @Override // com.baidu.navisdk.ui.widget.TwoStateScrollView.OnStatusChangeListener
        public void onStatusChange(TwoStateScrollView.DragState dragState) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "onStatusChange: --> mCurState: " + AbstractViewOnClickListenerC6499a.this.f30248b.m31775g() + ", state: " + dragState + ", needRecoverState: " + AbstractViewOnClickListenerC6499a.this.f30259g0);
            }
            if (AbstractViewOnClickListenerC6499a.this.f30283s0 != null) {
                AbstractViewOnClickListenerC6499a.this.f30283s0.mo32127a(dragState);
            }
            C6482a c6482a = AbstractViewOnClickListenerC6499a.this.f30248b;
            if (c6482a != null && c6482a.m31775g() != dragState) {
                AbstractViewOnClickListenerC6499a.this.f30248b.m31758a(dragState);
                TwoStateScrollView.DragState dragState2 = TwoStateScrollView.DragState.BOTTOM;
                AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = AbstractViewOnClickListenerC6499a.this;
                if (dragState == dragState2) {
                    boolean z10 = abstractViewOnClickListenerC6499a.f30259g0;
                    AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a2 = AbstractViewOnClickListenerC6499a.this;
                    if (z10) {
                        abstractViewOnClickListenerC6499a2.f30259g0 = false;
                        if (AbstractViewOnClickListenerC6499a.this.f30262i != null) {
                            AbstractViewOnClickListenerC6499a.this.f30262i.goToTop(2);
                        }
                    } else {
                        View view = abstractViewOnClickListenerC6499a2.f30278q;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                    }
                    AbstractViewOnClickListenerC6499a.this.f30248b.m31750C();
                } else {
                    View view2 = abstractViewOnClickListenerC6499a.f30278q;
                    if (view2 != null) {
                        view2.setVisibility(4);
                    }
                    AbstractViewOnClickListenerC6499a.this.m32032G();
                    if (AbstractViewOnClickListenerC6499a.this.f30261h0 && AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31929d() == 0) {
                        AbstractViewOnClickListenerC6499a.this.m32043O();
                    }
                    AbstractViewOnClickListenerC6499a.this.f30248b.m31766c(false);
                }
            }
            AbstractViewOnClickListenerC6499a.this.f30261h0 = false;
        }
    }

    public AbstractViewOnClickListenerC6499a(Context context, int i10, C6491a c6491a, C6482a c6482a) {
        this.f30255e0 = 1;
        this.f30269l0 = false;
        this.f30279q0 = true;
        this.f30248b = c6482a;
        this.f30255e0 = i10;
        this.f30281r0 = c6491a;
        this.f30279q0 = c6491a.m31866e() == 0;
        this.f30271m0 = new C6486e();
        this.f30269l0 = c6491a.f30059f == 7;
        if (!this.f30279q0) {
            this.f30269l0 = false;
        }
        m32061b(context);
        m32110e(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public synchronized void m32020A() {
        try {
            if (this.f30264j == null) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "initCommentsList: --> ");
                }
                this.f30262i.setNeedStatusChangeAlways(true);
                this.f30262i.setScrollSupport(this.f30279q0);
                if (this.f30248b.m31786r()) {
                    this.f30252d.setVisibility(0);
                    int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_details_title_height);
                    if (this.f30248b.m31788t()) {
                        dimensionPixelOffset += ScreenUtil.getInstance().getStatusBarHeight(this.f30248b.m31769d());
                    }
                    ViewGroup.LayoutParams layoutParams = this.f30252d.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = dimensionPixelOffset;
                    }
                    this.f30252d.setLayoutParams(layoutParams);
                    this.f30262i.setTopMargin(dimensionPixelOffset + this.f30248b.m31776h());
                    this.f30262i.setTitleView(this.f30252d, (int) (((double) ScreenUtil.getInstance().getHeightPixels()) / 3.0d));
                    this.f30262i.setTitleAnimEnabled(true);
                } else {
                    this.f30262i.setTitleView(null, 0);
                    this.f30262i.setTitleAnimEnabled(false);
                    this.f30262i.setTopMargin(this.f30248b.m31776h());
                }
                this.f30262i.setViewBg(this.f30268l);
                this.f30262i.setEnableBg(true);
                this.f30262i.setBottomView(this.f30234O, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_detail_post_comment_height), (int) (((double) ScreenUtil.getInstance().getHeightPixels()) / 3.0d));
                this.f30262i.setEnableBottomAnim(true);
                this.f30262i.setSwipeEnable(true);
                this.f30262i.setLayoutManager(new DetailLinearLayoutManager(this.f30248b.m31773f()));
                this.f30262i.setPagingableListener(new a0());
                BaseLoadMoreView baseLoadMoreView = new BaseLoadMoreView(this.f30248b.m31773f(), this.f30262i.getRecyclerView());
                baseLoadMoreView.setLoadMorePadding(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_detail_loading_footer_height));
                this.f30262i.setLoadMoreFooter(baseLoadMoreView);
                this.f30262i.getLoadMoreFooter().setOnDrawListener(new b0());
                C6479b c6479b = new C6479b(this.f30248b.m31773f(), this.f30248b);
                this.f30264j = c6479b;
                c6479b.m31667a(new a());
                this.f30264j.m31670a(this);
                this.f30264j.m31673b(false);
                if (this.f30276p.getParent() instanceof ViewGroup) {
                    ((ViewGroup) this.f30276p.getParent()).removeView(this.f30276p);
                }
                this.f30264j.m31665a(this.f30276p);
                this.f30262i.setAdapter(this.f30264j);
                this.f30262i.setVisibility(0);
                mo32117l();
                m32026D();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m32023B() {
        View view = this.f30258g;
        if (view != null && this.f30281r0.f30060g != 3) {
            view.setOnClickListener(this);
        }
        View view2 = this.f30254e;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view3 = this.f30252d;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.f30260h;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        if (this.f30274o != null && this.f30275o0 == null) {
            y yVar = new y();
            this.f30275o0 = yVar;
            m32054a(this.f30274o, yVar);
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
        if (pullToRefreshRecyclerView == null || this.f30246a != 1) {
            return;
        }
        pullToRefreshRecyclerView.setOnStatusChangeListener(new z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m32025C() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "initOutlineData mPanelType: " + this.f30281r0.f30064k);
        }
        int iM31865d = this.f30281r0.m31865d();
        C6482a c6482a = this.f30248b;
        if (iM31865d == 1) {
            if (c6482a.m31768c(this.f30281r0.m31871j())) {
                return;
            }
            mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
        } else {
            if (c6482a == null || c6482a.m31761a()) {
                return;
            }
            this.f30248b.m31783o();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m32026D() {
        View view = this.f30234O;
        if (view != null) {
            this.f30235P = view.findViewById(C4662R.id.ugc_detail_post_comment_edit_layout);
            this.f30236Q = this.f30234O.findViewById(C4662R.id.ugc_post_comment_input_tv_view);
            this.f30237R = (TextView) this.f30234O.findViewById(C4662R.id.ugc_post_comment_input_tv);
            this.f30242W = (ImageView) this.f30234O.findViewById(C4662R.id.ugc_post_comment_delete_tv);
            this.f30240U = this.f30234O.findViewById(C4662R.id.ugc_post_comment_input_et_view);
            this.f30241V = (EditText) this.f30234O.findViewById(C4662R.id.ugc_post_comment_input_et);
            this.f30238S = (ImageView) this.f30234O.findViewById(C4662R.id.ugc_post_comment_delete_et);
            this.f30243X = this.f30234O.findViewById(C4662R.id.ugc_sub_photo_show_layout);
            ImageView imageView = (ImageView) this.f30234O.findViewById(C4662R.id.ugc_sub_info_fill_photo_iv);
            this.f30244Y = imageView;
            imageView.setVisibility(C4820j.m21710e() ? 0 : 8);
            this.f30245Z = (ImageView) this.f30234O.findViewById(C4662R.id.ugc_sub_photo_show_iv);
            this.f30253d0 = (TextView) this.f30234O.findViewById(C4662R.id.ugc_post_comment_submit_tv);
            this.f30247a0 = (ImageView) this.f30234O.findViewById(C4662R.id.ugc_sub_photo_show_play_video_iv);
            this.f30236Q.setVisibility(0);
            this.f30240U.setVisibility(8);
            m32047S();
            TextView textView = this.f30237R;
            if (textView != null) {
                textView.setOnClickListener(new g());
            }
            EditText editText = this.f30241V;
            if (editText != null) {
                editText.setOnFocusChangeListener(this.f30295y0);
                this.f30241V.addTextChangedListener(this.f30297z0);
            }
            if (m32123r()) {
                ImageView imageView2 = this.f30245Z;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(this);
                }
                ImageView imageView3 = this.f30244Y;
                if (imageView3 != null) {
                    imageView3.setOnClickListener(new h());
                }
            } else {
                View view2 = this.f30243X;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            i iVar = new i();
            ImageView imageView4 = this.f30242W;
            if (imageView4 != null) {
                imageView4.setOnClickListener(iVar);
            }
            ImageView imageView5 = this.f30238S;
            if (imageView5 != null) {
                imageView5.setOnClickListener(iVar);
            }
            TextView textView2 = this.f30253d0;
            if (textView2 != null) {
                textView2.setOnClickListener(new j());
            }
            View view3 = this.f30234O;
            if (view3 != null) {
                view3.setOnTouchListener(new l(this));
            }
            m32040L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m32029E() {
        if (this.f30263i0 == null) {
            C6628c c6628c = new C6628c(this.f30281r0.f30060g == 1);
            this.f30263i0 = c6628c;
            c6628c.m33320a((C6628c.a) this);
            this.f30263i0.m33319a((InterfaceC6527c) this);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m32030F() {
        if (this.f30248b.m31779k() == null || this.f30248b.m31779k().m31964t() == null) {
            return;
        }
        mo32125t();
        int iM31983d = this.f30248b.m31779k().m31964t().m31983d();
        if (iM31983d != 0) {
            C6482a c6482a = this.f30248b;
            if (iM31983d == 1) {
                c6482a.m31779k().m31933e(1);
                this.f30248b.m31779k().m31927c(this.f30248b.m31779k().m31893I() + 1);
                m32112f(true);
            } else {
                c6482a.m31779k().m31933e(2);
                this.f30248b.m31779k().m31930d(this.f30248b.m31779k().m31894J() + 1);
                m32112f(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m32032G() {
        int i10 = this.f30281r0.f30060g;
        int i11 = 2;
        if (i10 != 1) {
            if (i10 == 2) {
                i11 = 3;
            } else {
                i11 = i10 == 3 ? 4 : 1;
            }
        }
        C7411b.m39083r().m39087a("3.u.2.1", "" + i11, null, null);
        m32100z();
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setSwipeEnable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m32035H() {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
        if (pullToRefreshRecyclerView != null && this.f30279q0) {
            this.f30261h0 = pullToRefreshRecyclerView.goToTop();
        }
        if (this.f30261h0) {
            C7411b.m39083r().m39087a("3.u.2.6", this.f30248b.m31781m() + "", null, null);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m32037I() {
        if (mo32120o()) {
            return;
        }
        C6482a c6482a = this.f30248b;
        if (c6482a != null) {
            c6482a.m31793y();
        }
        View view = this.f30250c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m32038J() {
        if (this.f30267k0 == null) {
            ViewOnClickListenerC6531c viewOnClickListenerC6531c = new ViewOnClickListenerC6531c(this);
            this.f30267k0 = viewOnClickListenerC6531c;
            viewOnClickListenerC6531c.m32553a(this);
        }
        this.f30267k0.m32552a(this.f30248b.m31769d(), this.f30248b.m31779k().m31966u(), 2);
    }

    /* JADX INFO: renamed from: K */
    private void m32039K() {
        C6628c c6628c = this.f30263i0;
        if (c6628c != null) {
            c6628c.m33318a(this.f30248b.m31769d());
        }
    }

    /* JADX INFO: renamed from: L */
    private void m32040L() {
        if (!TextUtils.isEmpty(this.f30248b.m31779k().m31954o()) && this.f30241V != null && this.f30237R != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "recoverInputs: txt --> " + this.f30248b.m31779k().m31954o());
            }
            this.f30237R.setText(this.f30248b.m31779k().m31954o());
            this.f30241V.setText(this.f30248b.m31779k().m31954o());
            this.f30237R.setTextColor(this.f30241V.getCurrentTextColor());
        }
        if (!TextUtils.isEmpty(this.f30248b.m31779k().m31966u())) {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_EventDetails", "recoverInputs: pic --> " + this.f30248b.m31779k().m31966u());
            }
            m32051a((Bitmap) null, this.f30248b.m31779k().m31966u());
        } else if (this.f30248b.m31779k().m31905U()) {
            m32029E();
            C6495e.b bVar = this.f30248b.m31779k().f30107P;
            m32062b((Bitmap) null, bVar.f30193b);
            C6628c c6628c = this.f30263i0;
            c6628c.f31328a = bVar.f30192a;
            c6628c.f31329b = bVar.f30193b;
            c6628c.f31330c = bVar.f30194c;
        }
        m32047S();
    }

    /* JADX INFO: renamed from: M */
    private void m32041M() {
        try {
            ((FragmentActivity) C4665a.m20958c().m20961b()).getSupportFragmentManager().m4873p();
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.IMLog;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38115c(e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m32042N() {
        ImageView imageView = this.f30245Z;
        if (imageView == null || this.f30244Y == null || this.f30247a0 == null) {
            return;
        }
        this.f30251c0 = false;
        imageView.setVisibility(8);
        this.f30247a0.setVisibility(8);
        this.f30244Y.setVisibility(C4820j.m21710e() ? 0 : 8);
        this.f30248b.m31779k().m31943i(null);
        this.f30245Z.setImageDrawable(null);
        m32047S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m32043O() {
        m32095w();
        if (this.f30235P == null || this.f30236Q == null || this.f30237R == null || this.f30240U == null || this.f30241V == null) {
            return;
        }
        m32110e(true);
        if (this.f30239T == null) {
            C6468b c6468b = new C6468b();
            this.f30239T = c6468b;
            c6468b.m31564c(this.f30235P);
            this.f30239T.m31562b(this.f30236Q);
            this.f30239T.m31558a(this.f30237R);
            this.f30239T.m31556a(this.f30240U);
            this.f30239T.m31557a(this.f30241V);
            this.f30239T.m31555a(this.f30255e0);
            this.f30239T.m31561b(2);
            this.f30239T.m31559a(new o());
            this.f30239T.f29879h.f30699b = this.f30248b.m31779k().m31900P();
            this.f30239T.f29879h.f30702e = new p();
            this.f30239T.f29879h.f30706i = new q();
            this.f30239T.f29879h.f30704g = this.f30248b.m31781m();
            boolean zM25692b = C5359a.m25692b(this.f30281r0.m31864c());
            C6468b c6468b2 = this.f30239T;
            if (zM25692b) {
                C6534a c6534a = c6468b2.f29879h;
                c6534a.f30700c = false;
                c6534a.f30701d = false;
            } else {
                C6534a c6534a2 = c6468b2.f29879h;
                c6534a2.f30700c = true;
                c6534a2.f30701d = true;
            }
        }
        C6543b c6543b = this.f30248b.m31779k().f30105N;
        C6468b c6468b3 = this.f30239T;
        if (c6543b != null) {
            c6468b3.f29879h.f30707j = this.f30248b.m31779k().f30105N.f30761b;
        } else {
            c6468b3.f29879h.f30707j = -1;
        }
        C6543b c6543b2 = this.f30248b.m31779k().f30104M;
        C6468b c6468b4 = this.f30239T;
        if (c6543b2 != null) {
            c6468b4.f29879h.f30708k = this.f30248b.m31779k().f30104M.f30761b;
        } else {
            c6468b4.f29879h.f30708k = -1;
        }
        C6473g.m31595e().m31601a(this.f30248b.m31769d(), this.f30239T);
    }

    /* JADX INFO: renamed from: P */
    private void m32044P() {
        if (this.f30225F == null || this.f30248b.m31779k().f30110S != 1) {
            return;
        }
        this.f30225F.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_comment, Integer.valueOf(this.f30248b.m31779k().m31929d())));
    }

    /* JADX INFO: renamed from: Q */
    private void m32045Q() {
        if (C4820j.m21710e()) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "chatId from mapJson or engine = " + this.f30281r0.f30077x + " chatId from server = " + this.f30248b.m31779k().f30115X);
            }
            if (this.f30255e0 == 2) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "chat room not show in landscape");
                    return;
                }
                return;
            }
            if (C5044f.m23195c().f24097I.m23241a()) {
                long j10 = this.f30248b.m31779k().f30115X;
                if (j10 == 0 && !TextUtils.isEmpty(this.f30281r0.f30077x) && !this.f30281r0.f30077x.equals("0")) {
                    try {
                        j10 = Long.parseLong(this.f30281r0.f30077x);
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("UgcModule_EventDetails", "load chatId from mapJson or engine = " + j10);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (j10 != 0) {
                    m32060b(j10, this.f30248b.m31779k().f30116Y);
                    EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("UgcModule_EventDetails", "load UgcChatView with chatId = " + j10);
                    }
                } else {
                    EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("UgcModule_EventDetails", "Load UgcChatView fail! ChatId = " + j10);
                    }
                }
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "chat cloud disable");
            }
            if (this.f30292x != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f30274o.getLayoutParams();
                if (this.f30292x.getVisibility() == 0) {
                    layoutParams.removeRule(12);
                } else if (this.f30292x.getVisibility() == 8) {
                    layoutParams.addRule(12);
                }
                this.f30274o.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    private void m32046R() {
        boolean zM31904T = this.f30248b.m31779k().m31904T();
        this.f30279q0 = zM31904T;
        if (!zM31904T) {
            this.f30269l0 = false;
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setScrollSupport(zM31904T);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m32047S() {
        if (this.f30253d0 != null) {
            if (this.f30249b0 || this.f30251c0 || this.f30248b.m31779k().m31903S()) {
                this.f30253d0.setEnabled(true);
                this.f30253d0.setTextColor(C7080b.m37796b(C4662R.color.nsdk_cl_link_a));
            } else {
                this.f30253d0.setEnabled(false);
                this.f30253d0.setTextColor(C7080b.m37796b(C4662R.color.nsdk_ugc_txt_normal));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m32076h(boolean z10) {
        if (this.f30273n0 == null || z10) {
            this.f30273n0 = new m();
        }
    }

    /* JADX INFO: renamed from: u */
    private void m32090u() {
        View view = this.f30256f;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.height = ((ScreenUtil.getInstance().isNaviBarShown() ? ScreenUtil.getInstance().getHeightPixels() : ScreenUtil.getInstance().getAbsoluteHeight()) - ScreenUtil.getInstance().getStatusBarHeight(this.f30248b.m31769d())) - ScreenUtil.getInstance().dip2px(5);
            this.f30256f.setLayoutParams(layoutParams);
        }
        ViewGroup viewGroup = this.f30292x;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        View view2 = this.f30258g;
        if (view2 != null) {
            view2.setBackgroundColor(Color.parseColor("#66000000"));
        }
    }

    /* JADX INFO: renamed from: v */
    private void m32093v() {
        ImageView imageView;
        if (this.f30244Y == null || (imageView = this.f30245Z) == null || this.f30247a0 == null) {
            return;
        }
        this.f30251c0 = false;
        imageView.setVisibility(8);
        this.f30247a0.setVisibility(8);
        this.f30244Y.setVisibility(0);
        this.f30245Z.setImageDrawable(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m32095w() {
        C6473g.m31595e().m31596a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m32097x() {
        C6473g.m31595e().m31606c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m32098y() {
        if (this.f30241V != null) {
            ((InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method")).hideSoftInputFromWindow(this.f30241V.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m32100z() {
        C6482a c6482a;
        if (this.f30266k || (c6482a = this.f30248b) == null || c6482a.m31765b()) {
            return;
        }
        this.f30266k = true;
        m32106b(3);
        this.f30248b.m31782n();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: a */
    public void mo31845a(int i10, String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "loadingEnd: --> type: " + i10 + ", suc: " + z10 + ", err: " + str);
        }
        if (i10 == 1) {
            if (!z10) {
                this.f30269l0 = false;
                C6486e c6486e = this.f30271m0;
                if (c6486e != null) {
                    c6486e.m31825a(2, z10, this.f30260h, this.f30291w0);
                    return;
                }
                return;
            }
            m32046R();
            m32045Q();
            C6486e c6486e2 = this.f30271m0;
            if (c6486e2 != null) {
                c6486e2.m31825a(2, z10, this.f30260h, null);
            }
            C7431a.m39141a(this.f30260h, 300, new v());
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                C6486e c6486e3 = this.f30271m0;
                if (c6486e3 != null) {
                    c6486e3.m31825a(1, z10, null, null);
                }
                TipTool.onCreateToastDialog(this.f30248b.m31773f(), str);
                return;
            }
            if (z10) {
                return;
            }
            this.f30264j.notifyDataSetChanged();
            TipTool.onCreateToastDialog(this.f30248b.m31773f(), str);
            return;
        }
        if (z10) {
            return;
        }
        if (this.f30248b.m31779k().m31938g() != 0) {
            TipTool.onCreateToastDialog(this.f30248b.m31773f(), str);
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
            if (pullToRefreshRecyclerView != null) {
                pullToRefreshRecyclerView.onFinishLoading(false, false);
                this.f30262i.setScrollSupport(false);
            }
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f30289v0, false);
            C7418c.m39119a().mo39124a(this.f30289v0, new C7420e(2, 0), 500L);
            return;
        }
        this.f30266k = false;
        C6479b c6479b = this.f30264j;
        if (c6479b != null) {
            c6479b.m31668a(C6479b.i.LOADED_FAILED);
            this.f30264j.notifyDataSetChanged();
        }
        C6486e c6486e4 = this.f30271m0;
        if (c6486e4 != null) {
            c6486e4.m31825a(2, z10, null, this.f30293x0);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: b */
    public void mo31841b(boolean z10) {
        C6482a c6482a = this.f30248b;
        if (z10) {
            c6482a.m31779k().m31933e(1);
            this.f30248b.m31779k().m31927c(this.f30248b.m31779k().m31893I() + 1);
            this.f30248b.m31779k().m31964t().m31975a(1);
        } else {
            c6482a.m31779k().m31933e(2);
            this.f30248b.m31779k().m31930d(this.f30248b.m31779k().m31894J() + 1);
            this.f30248b.m31779k().m31964t().m31975a(2);
        }
        m32112f(z10);
        if (z10) {
            C7431a.m39144a(this.f30294y, 3.0f, 500);
        } else {
            C7431a.m39144a(this.f30221B, 3.0f, 500);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: c */
    public void mo31842c() {
        this.f30248b.m31779k().m31939g(null);
        this.f30248b.m31779k().m31909a(-1, (String) null);
        this.f30248b.m31779k().m31923b(-1, null);
        m32095w();
        EditText editText = this.f30241V;
        if (editText != null) {
            editText.setText("");
        }
        TextView textView = this.f30237R;
        if (textView != null) {
            textView.setText("");
            this.f30237R.setHint(C7080b.m37807g(C4662R.string.nsdk_string_ugc_detail_post_comment_prompt));
            this.f30237R.setHintTextColor(C7080b.m37796b(C4662R.color.nsdk_ugc_txt_normal));
        }
        m32042N();
    }

    /* JADX INFO: renamed from: e */
    public void m32110e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "setIsUserOperating: " + z10);
        }
        int i10 = this.f30281r0.f30060g;
        if (i10 == 1 || i10 == 3) {
            C6466d.m31543a(z10);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m32112f(boolean z10) {
        boolean z11;
        int iM31897M = this.f30248b.m31779k().m31897M();
        int color = JarUtils.getResources().getColor(C4662R.color.nsdk_ugc_txt_unfocused);
        int color2 = JarUtils.getResources().getColor(C4662R.color.nsdk_ugc_txt_normal);
        if (z10) {
            z11 = iM31897M == 1;
            TextView textView = this.f30296z;
            if (textView != null) {
                textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_useful, Integer.valueOf(this.f30248b.m31779k().m31893I())));
                TextView textView2 = this.f30296z;
                if (z11) {
                    color = color2;
                }
                textView2.setTextColor(color);
            }
            ImageView imageView = this.f30220A;
            if (imageView != null) {
                imageView.setImageDrawable(z11 ? C7080b.m37806f(C4662R.drawable.nsdk_ugc_useful_selected) : C7080b.m37806f(C4662R.drawable.nsdk_ugc_useful_normal));
                return;
            }
            return;
        }
        z11 = iM31897M == 2;
        TextView textView3 = this.f30222C;
        if (textView3 != null) {
            textView3.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_useless, Integer.valueOf(this.f30248b.m31779k().m31894J())));
            TextView textView4 = this.f30222C;
            if (z11) {
                color = color2;
            }
            textView4.setTextColor(color);
        }
        ImageView imageView2 = this.f30223D;
        if (imageView2 != null) {
            imageView2.setImageDrawable(z11 ? C7080b.m37806f(C4662R.drawable.nsdk_ugc_useless_selected) : C7080b.m37806f(C4662R.drawable.nsdk_ugc_useless_normal));
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo32113g(boolean z10) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(this.f30248b.m31773f(), JarUtils.getResources().getString(C4662R.string.ugc_network_unconnected));
            return;
        }
        int i10 = z10 ? 1 : 2;
        C6482a c6482a = this.f30248b;
        if (c6482a == null || c6482a.m31790v()) {
            return;
        }
        int iM31897M = this.f30248b.m31779k().m31897M();
        C6482a c6482a2 = this.f30248b;
        if (iM31897M == 0) {
            c6482a2.m31764b(z10);
            this.f30248b.m31753a(i10);
            m32106b(2);
        } else {
            Activity activityM31769d = c6482a2.m31769d();
            C6482a c6482a3 = this.f30248b;
            if (activityM31769d != null) {
                TipTool.onCreateToastDialog(c6482a3.m31769d(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_evaluated));
            } else {
                TipTool.onCreateToastDialog(c6482a3.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_evaluated));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo32114i() {
        this.f30252d = this.f30250c.findViewById(C4662R.id.title_container);
        this.f30254e = this.f30250c.findViewById(C4662R.id.back_container);
        this.f30256f = this.f30250c.findViewById(C4662R.id.detail_contents);
        View viewFindViewById = this.f30250c.findViewById(C4662R.id.ugc_rc_details_bg);
        this.f30258g = viewFindViewById;
        if (this.f30281r0.f30060g == 4) {
            viewFindViewById.setBackgroundColor(Color.parseColor("#66000000"));
        } else {
            viewFindViewById.setBackgroundColor(JarUtils.getResources().getColor(R.color.transparent));
        }
        this.f30260h = (ViewGroup) this.f30250c.findViewById(C4662R.id.contents_loading_state_container);
        InterceptTouchLinearLayout interceptTouchLinearLayout = (InterceptTouchLinearLayout) this.f30250c.findViewById(C4662R.id.outline_container_outer);
        this.f30274o = interceptTouchLinearLayout;
        interceptTouchLinearLayout.setOnInterceptTouchListener(new k(this));
        this.f30292x = (ViewGroup) this.f30250c.findViewById(C4662R.id.im_container);
        this.f30268l = this.f30250c.findViewById(C4662R.id.ugc_comments_listview_bg);
        this.f30270m = (ViewGroup) this.f30250c.findViewById(C4662R.id.ugc_comments_loading_footer_container);
        this.f30262i = (PullToRefreshRecyclerView) this.f30250c.findViewById(C4662R.id.ugc_comments_listview);
        this.f30234O = this.f30250c.findViewById(C4662R.id.post_comment_container);
    }

    /* JADX INFO: renamed from: j */
    public void mo32115j() {
        this.f30278q = this.f30276p.findViewById(C4662R.id.v_pull_up);
        this.f30282s = (ImageView) this.f30276p.findViewById(C4662R.id.ic_event_type);
        this.f30284t = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_type);
        this.f30272n = this.f30276p.findViewById(C4662R.id.ugc_event_details_content_layout);
        this.f30286u = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_description);
        this.f30288v = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_address_and_distance);
        this.f30280r = (TextView) this.f30276p.findViewById(C4662R.id.view_avoid_congestion);
        this.f30290w = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_time_stamp);
        this.f30230K = this.f30276p.findViewById(C4662R.id.layout_ugc_source);
        this.f30231L = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_reporter_ugc_name);
        this.f30232M = (ImageView) this.f30276p.findViewById(C4662R.id.iv_event_reporter_ugc_icon);
        this.f30233N = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_reporter_ugc_supplement);
        this.f30294y = this.f30276p.findViewById(C4662R.id.view_useful);
        this.f30296z = (TextView) this.f30276p.findViewById(C4662R.id.tv_useful);
        this.f30220A = (ImageView) this.f30276p.findViewById(C4662R.id.iv_useful);
        this.f30221B = this.f30276p.findViewById(C4662R.id.view_useless);
        this.f30222C = (TextView) this.f30276p.findViewById(C4662R.id.tv_useless);
        this.f30223D = (ImageView) this.f30276p.findViewById(C4662R.id.iv_useless);
        this.f30224E = this.f30276p.findViewById(C4662R.id.view_detail_comment);
        this.f30225F = (TextView) this.f30276p.findViewById(C4662R.id.tv_detail_comment);
        this.f30226G = (ViewGroup) this.f30276p.findViewById(C4662R.id.nsdk_layout_ugc_useful_new);
        this.f30227H = this.f30276p.findViewById(C4662R.id.btn_container_new);
        this.f30228I = (TextView) this.f30276p.findViewById(C4662R.id.report_open);
        this.f30229J = (TextView) this.f30276p.findViewById(C4662R.id.try_to_avoid);
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo32116k();

    /* JADX INFO: renamed from: m */
    public void mo32118m() {
        if (this.f30274o == null) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "initOutlineView: --> outlineViewContainerOuter = null");
            return;
        }
        View viewInflate = JarUtils.inflate(this.f30248b.m31773f(), mo32116k(), null);
        this.f30276p = viewInflate;
        if (viewInflate == null) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "initUgcPanelOutlineView: --> inflate fail");
            C6482a c6482a = this.f30248b;
            if (c6482a != null) {
                c6482a.m31793y();
            }
            View view = this.f30250c;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        mo32115j();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "initOutlineView: --> outlineViewContainerOuter add inner view");
        }
        if (this.f30274o.getChildCount() == 0) {
            this.f30274o.addView(this.f30276p, new ViewGroup.LayoutParams(-1, -2));
            this.f30274o.setVisibility(0);
        }
        View view2 = this.f30294y;
        if (view2 != null) {
            view2.setOnTouchListener(new b());
        }
        View view3 = this.f30221B;
        if (view3 != null) {
            view3.setOnTouchListener(new c());
        }
        TextView textView = this.f30229J;
        if (textView != null) {
            textView.setOnClickListener(new d());
        }
        if (this.f30224E != null) {
            this.f30225F.setText("评论(0)");
            this.f30224E.setOnClickListener(new e());
        }
        View view4 = this.f30230K;
        if (view4 != null) {
            view4.setOnClickListener(this);
        }
        View view5 = this.f30276p;
        if (view5 != null) {
            view5.setOnClickListener(new f());
        }
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6525a
    /* JADX INFO: renamed from: n */
    public void mo32119n() {
        C6482a c6482a = this.f30248b;
        if (c6482a != null) {
            c6482a.m31751D();
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onActivityResult(int i10, int i11, Intent intent) {
        C6628c c6628c = this.f30263i0;
        if (c6628c != null && c6628c.m33321a(i10)) {
            this.f30263i0.m33322b(i11, intent);
            return;
        }
        if (C6611b.m33241a(i10)) {
            C6611b.m33240a(i10, i11, intent, this);
            return;
        }
        C6627b c6627b = this.f30265j0;
        if (c6627b != null && c6627b.m33312a(i10)) {
            this.f30265j0.m33309a(this.f30248b.m31769d(), i10, i11, intent);
        } else if (C6473g.m31595e().m31604a(i10)) {
            C6473g.m31595e().m31597a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public boolean onBackPressed() {
        if (mo32121p()) {
            return true;
        }
        C6482a c6482a = this.f30248b;
        if (c6482a == null) {
            return false;
        }
        c6482a.m31793y();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.ugc_rc_details_bg) {
            m32037I();
            return;
        }
        if (id2 == C4662R.id.layout_pgc_source || id2 == C4662R.id.layout_ugc_source) {
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
            if (pullToRefreshRecyclerView == null || !this.f30279q0) {
                return;
            }
            pullToRefreshRecyclerView.goToTop();
            m32032G();
            return;
        }
        if (id2 == C4662R.id.back_container) {
            C6482a c6482a = this.f30248b;
            if (c6482a != null) {
                c6482a.m31793y();
            }
            View view2 = this.f30250c;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (id2 == C4662R.id.ugc_sub_photo_show_iv) {
            ImageView imageView = this.f30247a0;
            if (imageView == null || imageView.getVisibility() != 0) {
                m32038J();
            } else {
                m32039K();
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onDestroy() {
        TextWatcher textWatcher;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "BNUgcEventDetailsSlidablyView onDestroy");
        }
        m32110e(false);
        m32095w();
        m32097x();
        m32077i(false);
        m32041M();
        m32108d(false);
        C6486e c6486e = this.f30271m0;
        if (c6486e != null) {
            c6486e.m31824a();
        }
        m32063b(this.f30274o, this.f30275o0);
        this.f30275o0 = null;
        m32063b(this.f30256f, this.f30277p0);
        this.f30277p0 = null;
        C6627b c6627b = this.f30265j0;
        if (c6627b != null) {
            c6627b.m33308a();
            this.f30265j0 = null;
        }
        C6628c c6628c = this.f30263i0;
        if (c6628c != null) {
            c6628c.m33317a();
            this.f30263i0 = null;
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setOnStatusChangeListener(null);
        }
        EditText editText = this.f30241V;
        if (editText != null && (textWatcher = this.f30297z0) != null) {
            editText.removeTextChangedListener(textWatcher);
        }
        if (this.f30281r0.f30060g == 1) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "BNUgcEventDetailsSlidablyView naving onDestroy focus resumeVoiceTTSOutput");
            }
            TTSPlayerControl.resumeVoiceTTSOutput();
            C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
        }
        this.f30266k = false;
        C6479b c6479b = this.f30264j;
        if (c6479b != null) {
            c6479b.m31670a((VideoWidget.InterfaceC6498a) null);
            this.f30264j.m31667a((C6479b.f) null);
        }
        C7089k.m37849b(this.f30282s);
        C7089k.m37849b(this.f30245Z);
        this.f30276p = null;
        if (!C6620k.f31313a.m33292c()) {
            C4666b.m21030b(true);
        }
        ViewOnClickListenerC6531c viewOnClickListenerC6531c = this.f30267k0;
        if (viewOnClickListenerC6531c != null) {
            viewOnClickListenerC6531c.m32556c();
            this.f30267k0 = null;
        }
        this.f30248b = null;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onPause() {
        EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onPause: --> ");
        m32095w();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onResume() {
        EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onResume: --> ");
        if (this.f30281r0.m31873l() && this.f30256f != null && this.f30277p0 == null) {
            s sVar = new s();
            this.f30277p0 = sVar;
            m32054a(this.f30256f, sVar);
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m32123r() {
        return C4820j.m21710e();
    }

    /* JADX INFO: renamed from: s */
    public void mo32124s() {
        if (this.f30282s != null) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f30248b.m31779k().m31898N());
            ImageView imageView = this.f30282s;
            if (zIsEmpty) {
                imageView.setVisibility(8);
            } else {
                try {
                    imageView.setVisibility(0);
                    C6614e.m33259a(this.f30248b.m31779k().m31900P(), this.f30282s, this.f30248b.m31779k().m31898N());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        TextView textView = this.f30284t;
        if (textView != null) {
            textView.setText(this.f30248b.m31779k().m31899O());
        }
        if (this.f30286u != null) {
            String strM31935f = this.f30248b.m31779k().m31935f();
            C6482a c6482a = this.f30248b;
            String strM31935f2 = strM31935f == null ? c6482a.m31779k().m31935f() : c6482a.m31779k().m31935f().trim();
            boolean zIsEmpty2 = TextUtils.isEmpty(strM31935f2);
            TextView textView2 = this.f30286u;
            if (zIsEmpty2) {
                textView2.setVisibility(8);
                View view = this.f30272n;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                textView2.setText(strM31935f2);
            }
        }
        if (this.f30290w != null) {
            String strM31885A = this.f30248b.m31779k().m31885A();
            boolean zIsEmpty3 = TextUtils.isEmpty(strM31885A);
            TextView textView3 = this.f30290w;
            if (zIsEmpty3) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(strM31885A);
            }
        }
        m32112f(true);
        m32112f(false);
        m32044P();
        m32030F();
    }

    /* JADX INFO: renamed from: l */
    public void mo32117l() {
    }

    /* JADX INFO: renamed from: q */
    public boolean m32122q() {
        return this.f30287u0;
    }

    /* JADX INFO: renamed from: t */
    public void mo32125t() {
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: d */
    public View mo31849d() {
        return this.f30250c;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo32120o() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo32121p() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m32108d(boolean z10) {
        this.f30287u0 = z10;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: h */
    public void mo31844h() {
        C6479b c6479b = this.f30264j;
        if (c6479b != null) {
            c6479b.m31663a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.a$m */
    public class m implements InterfaceC6526b {
        public m() {
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32129a(C7265g0.a aVar) {
            AbstractViewOnClickListenerC6499a.this.f30248b.m31779k().m31943i(aVar.f34714a);
            AbstractViewOnClickListenerC6499a.this.m32051a(aVar.f34715b, aVar.f34714a);
            AbstractViewOnClickListenerC6499a.this.m32097x();
            AbstractViewOnClickListenerC6499a.this.m32047S();
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32130a(String str) {
            AbstractViewOnClickListenerC6499a.this.m32097x();
        }
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: e */
    public void mo32109e() {
        m32097x();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: c */
    public void mo31843c(boolean z10) {
        C6479b c6479b = this.f30264j;
        if (c6479b != null) {
            c6479b.m31672a(z10);
        }
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6525a
    /* JADX INFO: renamed from: c */
    public void mo32107c(String str) {
    }

    /* JADX INFO: renamed from: b */
    private void m32061b(Context context) {
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "BNUgcEventDetailsSlidablyView initViews context == null");
            }
            this.f30250c = null;
            return;
        }
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_details_view, null);
        this.f30250c = viewInflate;
        if (viewInflate != null) {
            mo32114i();
            m32077i(true);
            this.f30252d.setVisibility(8);
            m32023B();
            if (!this.f30281r0.m31873l()) {
                m32106b(1);
                m32025C();
            }
            if (C6620k.f31313a.m33292c()) {
                return;
            }
            C4666b.m21030b(false);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: g */
    public int mo31850g() {
        View view = this.f30276p;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        return measuredHeight == 0 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_161dp) : measuredHeight;
    }

    /* JADX INFO: renamed from: b */
    public void m32106b(int i10) {
        C6482a c6482a;
        C6482a c6482a2;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "loadingStart: type --> " + i10);
        }
        if (i10 == 1) {
            ViewGroup viewGroup = this.f30260h;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            C6486e c6486e = this.f30271m0;
            if (c6486e == null || (c6482a = this.f30248b) == null) {
                return;
            }
            c6486e.m31826a(c6482a.m31769d(), 2, this.f30260h);
            return;
        }
        if (i10 != 3) {
            C6486e c6486e2 = this.f30271m0;
            if (c6486e2 == null || (c6482a2 = this.f30248b) == null) {
                return;
            }
            c6486e2.m31826a(c6482a2.m31769d(), 1, null);
            return;
        }
        C6479b c6479b = this.f30264j;
        if (c6479b != null) {
            c6479b.m31668a(C6479b.i.LOADING);
            this.f30264j.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m32063b(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view == null || onGlobalLayoutListener == null) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: b */
    private void m32062b(Bitmap bitmap, String str) {
        ImageView imageView;
        if (this.f30247a0 == null || (imageView = this.f30245Z) == null || this.f30244Y == null) {
            return;
        }
        this.f30251c0 = true;
        imageView.setVisibility(0);
        this.f30247a0.setVisibility(0);
        this.f30244Y.setVisibility(8);
        if (bitmap != null) {
            this.f30245Z.setImageBitmap(bitmap);
        } else {
            ImageLoader.with(this.f30248b.m31773f()).load(str).into(this.f30245Z);
        }
    }

    @Override // com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c.e
    /* JADX INFO: renamed from: b */
    public void mo30874b(String str) {
        m32042N();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31847b() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onFixedPanelDataSetChanged: --> start: scrollViewInited = " + this.f30257f0);
        }
        m32046R();
        if (!this.f30257f0) {
            mo32118m();
            mo32124s();
        }
        enumC7268i.m38122e("UgcModule_EventDetails", "onFixedPanelDataSetChanged: --> end");
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31848b(Context context, int i10) {
        this.f30257f0 = false;
        this.f30259g0 = false;
        this.f30261h0 = false;
        this.f30266k = false;
        this.f30249b0 = false;
        this.f30251c0 = false;
        this.f30274o = null;
        this.f30264j = null;
        this.f30239T = null;
        this.f30255e0 = i10;
        m32050a(context);
    }

    /* JADX INFO: renamed from: b */
    private void m32060b(long j10, String str) {
        m32049a(j10, str);
        m32108d(true);
        c0 c0Var = this.f30285t0;
        if (c0Var != null) {
            c0Var.mo32126a();
        }
        C7411b.m39083r().mo21702a("e.1.b", this.f30281r0.m31864c() + "");
        m32090u();
    }

    /* JADX INFO: renamed from: i */
    private void m32077i(boolean z10) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30262i;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setNotInterruptBlankTouchEvent(z10);
        }
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: f */
    public void mo32111f() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onDeleteVideo ");
        }
        m32093v();
        C6482a c6482a = this.f30248b;
        if (c6482a != null) {
            c6482a.m31779k().m31917a(null, null, 0);
        }
        m32047S();
    }

    /* JADX INFO: renamed from: a */
    private void m32054a(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view == null || onGlobalLayoutListener == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: a */
    public void mo31840a() {
        if (this.f30264j == null || this.f30270m == null) {
            return;
        }
        boolean zM31784p = this.f30248b.m31784p();
        int iM31938g = this.f30248b.m31779k().m31938g();
        m32044P();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onCommentsDataSetChanged: --> moreCommentsPending: " + zM31784p + ", dataCount: " + iM31938g);
        }
        if (iM31938g == 0) {
            this.f30264j.m31668a(C6479b.i.LOADED_NO_DATA);
            this.f30264j.notifyDataSetChanged();
            return;
        }
        m32020A();
        this.f30264j.m31668a(C6479b.i.LOADED_HAS_DATA);
        this.f30264j.m31671a(this.f30248b.m31779k().m31926c(), this.f30248b.m31779k().m31890F(), this.f30248b.m31779k().m31950m());
        C6479b c6479b = this.f30264j;
        if (!zM31784p) {
            c6479b.m31673b(true);
            this.f30264j.notifyDataSetChanged();
            this.f30270m.setVisibility(8);
            this.f30262i.onFinishLoading(false, false);
            return;
        }
        c6479b.notifyDataSetChanged();
        this.f30262i.onFinishLoading(true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32051a(Bitmap bitmap, String str) {
        ImageView imageView = this.f30245Z;
        if (imageView == null || this.f30244Y == null || this.f30247a0 == null) {
            return;
        }
        this.f30251c0 = true;
        imageView.setVisibility(0);
        this.f30247a0.setVisibility(8);
        this.f30244Y.setVisibility(8);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "showPhotoBmpOrFile --> " + bitmap + ", localFilePath: " + str + ", photoShowIv:" + this.f30245Z);
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f30245Z.setImageBitmap(bitmap);
        } else if (!TextUtils.isEmpty(str)) {
            ImageLoader.with(this.f30248b.m31773f()).load(str).into(this.f30245Z);
        } else {
            m32042N();
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: a */
    public boolean mo31846a(int i10) {
        C6628c c6628c = this.f30263i0;
        if ((c6628c != null && c6628c.m33321a(i10)) || C6611b.m33241a(i10)) {
            return true;
        }
        C6627b c6627b = this.f30265j0;
        return (c6627b != null && c6627b.m33312a(i10)) || C6473g.m31595e().m31604a(i10) || i10 == 100 || i10 == 101;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32052a(View view) {
        if (view == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, view.getHeight(), LlmConfig.TEMPERATURE_MIN);
        translateAnimation.setDuration(200L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setAnimationListener(new t());
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32053a(View view, int i10) {
        if (view == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, LlmConfig.TEMPERATURE_MIN);
        translateAnimation.setDuration(200L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        view.startAnimation(translateAnimation);
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: a */
    public void mo32102a(Bitmap bitmap) {
        if (this.f30248b == null || this.f30263i0 == null) {
            return;
        }
        m32097x();
        m32062b(bitmap, (String) null);
        C6493c c6493cM31779k = this.f30248b.m31779k();
        C6628c c6628c = this.f30263i0;
        c6493cM31779k.m31917a(c6628c.f31328a, c6628c.f31329b, c6628c.f31330c);
        m32047S();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.VideoWidget.InterfaceC6498a
    /* JADX INFO: renamed from: a */
    public void mo31693a(String str, int i10) {
        if (this.f30265j0 == null) {
            C6627b c6627b = new C6627b(this.f30248b.m31773f(), this.f30281r0.f30060g == 1);
            this.f30265j0 = c6627b;
            c6627b.m33311a(this);
        }
        this.f30265j0.m33310a(this.f30248b.m31769d(), str);
        C7411b.m39083r().m39087a("3.u.2.5", this.f30248b.m31781m() + "", i10 + "", null);
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6527c
    /* JADX INFO: renamed from: a */
    public void mo32105a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onUserOperate: " + z10);
        }
        m32110e(z10);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: a */
    public View mo31839a(Context context, int i10) {
        C6486e c6486e = this.f30271m0;
        if (c6486e != null) {
            return c6486e.m31823a(context, i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m32050a(Context context) {
        if (m32122q()) {
            this.f30250c = null;
            m32108d(false);
        } else {
            m32061b(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32104a(d0 d0Var) {
        this.f30283s0 = d0Var;
    }

    /* JADX INFO: renamed from: a */
    public void m32103a(c0 c0Var) {
        this.f30285t0 = c0Var;
    }

    /* JADX INFO: renamed from: a */
    private void m32049a(long j10, String str) {
        FragmentActivity fragmentActivity;
        try {
            C6482a c6482a = this.f30248b;
            if (c6482a != null && (fragmentActivity = (FragmentActivity) c6482a.m31769d()) != null && !fragmentActivity.isFinishing()) {
            }
        } catch (Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.IMLog;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38115c(th2.getMessage());
            }
        }
    }
}
