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
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.imageloader.ImageLoader;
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

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractViewOnClickListenerC6500b implements InterfaceC6489b, View.OnClickListener, InterfaceC6525a, C6628c.a, VideoWidget.InterfaceC6498a, InterfaceC6527c, ViewOnClickListenerC6531c.e {

    /* JADX INFO: renamed from: A */
    View f30324A;

    /* JADX INFO: renamed from: B */
    private TextView f30325B;

    /* JADX INFO: renamed from: C */
    private ImageView f30326C;

    /* JADX INFO: renamed from: D */
    View f30327D;

    /* JADX INFO: renamed from: E */
    TextView f30328E;

    /* JADX INFO: renamed from: F */
    ViewGroup f30329F;

    /* JADX INFO: renamed from: G */
    View f30330G;

    /* JADX INFO: renamed from: H */
    TextView f30331H;

    /* JADX INFO: renamed from: I */
    TextView f30332I;

    /* JADX INFO: renamed from: J */
    View f30333J;

    /* JADX INFO: renamed from: K */
    TextView f30334K;

    /* JADX INFO: renamed from: L */
    ImageView f30335L;

    /* JADX INFO: renamed from: M */
    TextView f30336M;

    /* JADX INFO: renamed from: N */
    private View f30337N;

    /* JADX INFO: renamed from: O */
    private View f30338O;

    /* JADX INFO: renamed from: P */
    private View f30339P;

    /* JADX INFO: renamed from: T */
    private View f30343T;

    /* JADX INFO: renamed from: a */
    protected C6482a f30350a;

    /* JADX INFO: renamed from: c */
    private View f30354c;

    /* JADX INFO: renamed from: c0 */
    private TextView f30355c0;

    /* JADX INFO: renamed from: d */
    private View f30356d;

    /* JADX INFO: renamed from: d0 */
    private int f30357d0;

    /* JADX INFO: renamed from: e */
    private View f30358e;

    /* JADX INFO: renamed from: f */
    private View f30360f;

    /* JADX INFO: renamed from: g */
    protected ViewGroup f30362g;

    /* JADX INFO: renamed from: h0 */
    private C6628c f30365h0;

    /* JADX INFO: renamed from: i */
    C6479b f30366i;

    /* JADX INFO: renamed from: i0 */
    private C6627b f30367i0;

    /* JADX INFO: renamed from: j0 */
    ViewOnClickListenerC6531c f30369j0;

    /* JADX INFO: renamed from: k */
    private View f30370k;

    /* JADX INFO: renamed from: k0 */
    private boolean f30371k0;

    /* JADX INFO: renamed from: l */
    private ViewGroup f30372l;

    /* JADX INFO: renamed from: l0 */
    private final C6486e f30373l0;

    /* JADX INFO: renamed from: m0 */
    private InterfaceC6526b f30375m0;

    /* JADX INFO: renamed from: n */
    private InterceptTouchLinearLayout f30376n;

    /* JADX INFO: renamed from: n0 */
    private ViewTreeObserver.OnGlobalLayoutListener f30377n0;

    /* JADX INFO: renamed from: o */
    View f30378o;

    /* JADX INFO: renamed from: o0 */
    private ViewTreeObserver.OnGlobalLayoutListener f30379o0;

    /* JADX INFO: renamed from: p */
    View f30380p;

    /* JADX INFO: renamed from: p0 */
    private boolean f30381p0;

    /* JADX INFO: renamed from: q */
    TextView f30382q;

    /* JADX INFO: renamed from: q0 */
    C6491a f30383q0;

    /* JADX INFO: renamed from: r */
    ImageView f30384r;

    /* JADX INFO: renamed from: r0 */
    private AbstractViewOnClickListenerC6499a.d0 f30385r0;

    /* JADX INFO: renamed from: s */
    TextView f30386s;

    /* JADX INFO: renamed from: t */
    TextView f30388t;

    /* JADX INFO: renamed from: v */
    TextView f30392v;

    /* JADX INFO: renamed from: w */
    ViewGroup f30394w;

    /* JADX INFO: renamed from: x */
    View f30396x;

    /* JADX INFO: renamed from: y */
    private TextView f30397y;

    /* JADX INFO: renamed from: z */
    private ImageView f30398z;

    /* JADX INFO: renamed from: b */
    protected View f30352b = null;

    /* JADX INFO: renamed from: h */
    private PullToRefreshRecyclerView f30364h = null;

    /* JADX INFO: renamed from: j */
    private boolean f30368j = false;

    /* JADX INFO: renamed from: m */
    View f30374m = null;

    /* JADX INFO: renamed from: u */
    TextView f30390u = null;

    /* JADX INFO: renamed from: Q */
    private TextView f30340Q = null;

    /* JADX INFO: renamed from: R */
    private ImageView f30341R = null;

    /* JADX INFO: renamed from: S */
    private C6468b f30342S = null;

    /* JADX INFO: renamed from: U */
    private EditText f30344U = null;

    /* JADX INFO: renamed from: V */
    private ImageView f30345V = null;

    /* JADX INFO: renamed from: W */
    private View f30346W = null;

    /* JADX INFO: renamed from: X */
    private ImageView f30347X = null;

    /* JADX INFO: renamed from: Y */
    private ImageView f30348Y = null;

    /* JADX INFO: renamed from: Z */
    private ImageView f30349Z = null;

    /* JADX INFO: renamed from: a0 */
    private boolean f30351a0 = false;

    /* JADX INFO: renamed from: b0 */
    private boolean f30353b0 = false;

    /* JADX INFO: renamed from: e0 */
    private boolean f30359e0 = false;

    /* JADX INFO: renamed from: f0 */
    private boolean f30361f0 = false;

    /* JADX INFO: renamed from: g0 */
    private boolean f30363g0 = false;

    /* JADX INFO: renamed from: s0 */
    private final AbstractC7421f<String, String> f30387s0 = new u("UgcModule_EventDetails-EnablePullTask", null);

    /* JADX INFO: renamed from: t0 */
    private final C6486e.d f30389t0 = new w();

    /* JADX INFO: renamed from: u0 */
    private final C6486e.d f30391u0 = new x();

    /* JADX INFO: renamed from: v0 */
    private final View.OnFocusChangeListener f30393v0 = new n();

    /* JADX INFO: renamed from: w0 */
    private final TextWatcher f30395w0 = new r();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$a */
    public class a implements C6479b.f {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.adapter.C6479b.f
        /* JADX INFO: renamed from: a */
        public void mo31674a(C6495e.a aVar) {
            AbstractViewOnClickListenerC6500b.this.f30350a.m31756a(aVar);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$a0 */
    public class a0 implements PullToRefreshRecyclerView.PagingableListener {
        public a0() {
        }

        @Override // com.baidu.navisdk.ui.widget.ptrrecyclerview.PullToRefreshRecyclerView.PagingableListener
        public void onLoadMoreItems() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "onLoadMoreItems:  --> ");
                TipTool.onCreateToastDialog(AbstractViewOnClickListenerC6500b.this.f30350a.m31773f(), "onLoadMoreItems");
            }
            C7411b.m39083r().m39087a("3.u.2.2", null, null, null);
            AbstractViewOnClickListenerC6500b.this.f30350a.m31765b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onTouch: action --> " + motionEvent.getAction());
            if (motionEvent.getAction() == 1) {
                AbstractViewOnClickListenerC6500b.this.mo32210f(true);
            }
            return motionEvent.getAction() == 1 || motionEvent.getAction() == 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$b0 */
    public class b0 implements BaseLoadMoreView.OnDrawListener {
        public b0() {
        }

        @Override // com.baidu.navisdk.ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView.OnDrawListener
        public boolean onDrawLoadMore(Canvas canvas, RecyclerView recyclerView) {
            if (AbstractViewOnClickListenerC6500b.this.f30372l.getChildCount() == 0) {
                View viewM31822a = AbstractViewOnClickListenerC6500b.this.f30373l0 != null ? AbstractViewOnClickListenerC6500b.this.f30373l0.m31822a(AbstractViewOnClickListenerC6500b.this.f30350a.m31773f()) : null;
                if (viewM31822a != null) {
                    ViewParent parent = viewM31822a.getParent();
                    if (parent != null && (parent instanceof ViewGroup)) {
                        ((ViewGroup) parent).removeView(viewM31822a);
                    }
                    AbstractViewOnClickListenerC6500b.this.f30372l.addView(viewM31822a, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            AbstractViewOnClickListenerC6500b.this.f30372l.setVisibility(0);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$c */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onTouch: action --> " + motionEvent.getAction());
            if (motionEvent.getAction() == 1) {
                AbstractViewOnClickListenerC6500b.this.mo32210f(false);
            }
            return motionEvent.getAction() == 1 || motionEvent.getAction() == 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6482a c6482a = AbstractViewOnClickListenerC6500b.this.f30350a;
            if (c6482a != null) {
                c6482a.m31792x();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6500b.this.m32143F();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractViewOnClickListenerC6500b.this.f30364h == null || !AbstractViewOnClickListenerC6500b.this.f30381p0) {
                return;
            }
            AbstractViewOnClickListenerC6500b.this.f30364h.goToTop();
            AbstractViewOnClickListenerC6500b.this.m32141E();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$g */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6500b.this.m32151L();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6500b.this.m32196u();
            AbstractViewOnClickListenerC6500b.this.m32137C();
            AbstractViewOnClickListenerC6500b.this.m32178g(false);
            C6473g.m31595e().m31600a(AbstractViewOnClickListenerC6500b.this.f30350a.m31769d(), BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, AbstractViewOnClickListenerC6500b.this.f30375m0, AbstractViewOnClickListenerC6500b.this.f30365h0, AbstractViewOnClickListenerC6500b.this, 2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractViewOnClickListenerC6500b.this.f30344U == null || !AbstractViewOnClickListenerC6500b.this.f30351a0) {
                return;
            }
            AbstractViewOnClickListenerC6500b.this.f30351a0 = false;
            if (AbstractViewOnClickListenerC6500b.this.f30341R != null) {
                AbstractViewOnClickListenerC6500b.this.f30341R.setVisibility(8);
            }
            if (AbstractViewOnClickListenerC6500b.this.f30345V != null) {
                AbstractViewOnClickListenerC6500b.this.f30345V.setVisibility(8);
            }
            if (AbstractViewOnClickListenerC6500b.this.f30344U != null) {
                AbstractViewOnClickListenerC6500b.this.f30344U.setText("");
            }
            if (AbstractViewOnClickListenerC6500b.this.f30340Q != null) {
                AbstractViewOnClickListenerC6500b.this.f30340Q.setText("");
                AbstractViewOnClickListenerC6500b.this.f30340Q.setHint(C7080b.m37807g(C4662R.string.nsdk_string_ugc_detail_post_comment_prompt));
                AbstractViewOnClickListenerC6500b.this.f30340Q.setHintTextColor(C7080b.m37796b(C4662R.color.nsdk_ugc_txt_normal));
            }
            AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31939g(null);
            AbstractViewOnClickListenerC6500b.this.m32154O();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractViewOnClickListenerC6500b.this.m32196u();
            if (C7086h.m37839a()) {
                return;
            }
            boolean zM31789u = AbstractViewOnClickListenerC6500b.this.f30350a.m31789u();
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b = AbstractViewOnClickListenerC6500b.this;
            if (zM31789u) {
                TipTool.onCreateToastDialog(abstractViewOnClickListenerC6500b.f30350a.m31773f(), "正在发布中...");
                return;
            }
            boolean zM38033a = C7259d0.m38033a(abstractViewOnClickListenerC6500b.f30350a.m31773f());
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b2 = AbstractViewOnClickListenerC6500b.this;
            if (!zM38033a) {
                TipTool.onCreateToastDialog(abstractViewOnClickListenerC6500b2.f30350a.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
                return;
            }
            String strM32357a = C6516d.m32357a(abstractViewOnClickListenerC6500b2.f30383q0.m31874m());
            boolean zIsEmpty = TextUtils.isEmpty(strM32357a);
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b3 = AbstractViewOnClickListenerC6500b.this;
            if (zIsEmpty) {
                TipTool.onCreateToastDialog(abstractViewOnClickListenerC6500b3.f30350a.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_lackgps));
                return;
            }
            abstractViewOnClickListenerC6500b3.f30350a.m31779k().m31961r(strM32357a);
            if (AbstractViewOnClickListenerC6500b.this.f30350a.m31749B()) {
                return;
            }
            AbstractViewOnClickListenerC6500b.this.f30350a.m31751D();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$k */
    public class k implements InterfaceC6506h {
        public k(AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b) {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.view.InterfaceC6506h
        /* JADX INFO: renamed from: a */
        public boolean mo32128a(MotionEvent motionEvent) {
            motionEvent.getAction();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$l */
    public class l implements View.OnTouchListener {
        public l(AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$n */
    public class n implements View.OnFocusChangeListener {
        public n() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                return;
            }
            AbstractViewOnClickListenerC6500b.this.m32200w();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$o */
    public class o implements SoftKeyboardStateHelper.SoftKeyboardStateListener {
        public o() {
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardClosed() {
            AbstractViewOnClickListenerC6500b.this.m32196u();
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardOpened(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$p */
    public class p implements QuickInputPromptView.InterfaceC6537b {
        public p() {
        }

        @Override // com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView.InterfaceC6537b
        /* JADX INFO: renamed from: a */
        public void mo32131a(String str, String str2) {
            AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31916a(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$q */
    public class q implements InterfaceC6542a {
        public q() {
        }

        @Override // com.baidu.navisdk.ugc.quickinput.tags.InterfaceC6542a
        /* JADX INFO: renamed from: a */
        public void mo32132a(int i10, String str, int i11) {
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b = AbstractViewOnClickListenerC6500b.this;
            if (i11 == 2) {
                abstractViewOnClickListenerC6500b.f30350a.m31779k().m31909a(i10, str);
            } else {
                abstractViewOnClickListenerC6500b.f30350a.m31779k().m31923b(i10, str);
            }
            AbstractViewOnClickListenerC6500b.this.m32154O();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$r */
    public class r implements TextWatcher {
        public r() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (AbstractViewOnClickListenerC6500b.this.f30344U == null) {
                return;
            }
            int length = editable.length();
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b = AbstractViewOnClickListenerC6500b.this;
            if (length <= 0) {
                if (abstractViewOnClickListenerC6500b.f30351a0) {
                    AbstractViewOnClickListenerC6500b.this.f30351a0 = false;
                    if (AbstractViewOnClickListenerC6500b.this.f30341R != null) {
                        AbstractViewOnClickListenerC6500b.this.f30341R.setVisibility(8);
                    }
                    if (AbstractViewOnClickListenerC6500b.this.f30345V != null) {
                        AbstractViewOnClickListenerC6500b.this.f30345V.setVisibility(8);
                    }
                }
            } else if (!abstractViewOnClickListenerC6500b.f30351a0) {
                AbstractViewOnClickListenerC6500b.this.f30351a0 = true;
                if (AbstractViewOnClickListenerC6500b.this.f30341R != null) {
                    AbstractViewOnClickListenerC6500b.this.f30341R.setVisibility(0);
                }
                if (AbstractViewOnClickListenerC6500b.this.f30345V != null) {
                    AbstractViewOnClickListenerC6500b.this.f30345V.setVisibility(0);
                }
            }
            if (editable.length() > 40) {
                AbstractViewOnClickListenerC6500b.this.f30344U.setText(AbstractViewOnClickListenerC6500b.this.f30344U.getText().toString().substring(0, 40));
                Selection.setSelection(AbstractViewOnClickListenerC6500b.this.f30344U.getText(), 40);
                TipTool.onCreateToastDialog(AbstractViewOnClickListenerC6500b.this.f30350a.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_content_max_length));
            }
            AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31939g(AbstractViewOnClickListenerC6500b.this.f30344U.getText().toString().trim());
            AbstractViewOnClickListenerC6500b.this.m32154O();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$s */
    public class s implements ViewTreeObserver.OnGlobalLayoutListener {
        public s() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            AbstractViewOnClickListenerC6500b.this.m32207b(1);
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b = AbstractViewOnClickListenerC6500b.this;
            abstractViewOnClickListenerC6500b.m32158a(abstractViewOnClickListenerC6500b.f30358e);
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b2 = AbstractViewOnClickListenerC6500b.this;
            abstractViewOnClickListenerC6500b2.m32167b(abstractViewOnClickListenerC6500b2.f30358e, AbstractViewOnClickListenerC6500b.this.f30379o0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$t */
    public class t implements Animation.AnimationListener {
        public t() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractViewOnClickListenerC6500b.this.m32134A();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$u */
    public class u extends AbstractC7421f<String, String> {
        public u(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (AbstractViewOnClickListenerC6500b.this.f30364h == null) {
                return null;
            }
            AbstractViewOnClickListenerC6500b.this.f30364h.setScrollSupport(true);
            AbstractViewOnClickListenerC6500b.this.f30364h.onFinishLoading(true, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$v */
    public class v implements Animator.AnimatorListener {
        public v() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup viewGroup = AbstractViewOnClickListenerC6500b.this.f30362g;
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

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$w */
    public class w implements C6486e.d {
        public w() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6486e.d
        public void onAction(int i10) {
            if (i10 != 1) {
                return;
            }
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "mOutlineLoadingListener: --> ACTION_RETRY");
            AbstractViewOnClickListenerC6500b.this.m32207b(1);
            AbstractViewOnClickListenerC6500b.this.m32134A();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$x */
    public class x implements C6486e.d {
        public x() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6486e.d
        public void onAction(int i10) {
            if (i10 != 1) {
                return;
            }
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "mCommentsLoadingListener: --> ACTION_RETRY");
            AbstractViewOnClickListenerC6500b.this.m32201x();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$y */
    public class y implements ViewTreeObserver.OnGlobalLayoutListener {
        public y() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "onGlobalLayout: outlineViewContainer --> " + AbstractViewOnClickListenerC6500b.this.f30378o + ", scrollViewInited: " + AbstractViewOnClickListenerC6500b.this.f30359e0);
            }
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b = AbstractViewOnClickListenerC6500b.this;
            if (abstractViewOnClickListenerC6500b.f30378o == null || abstractViewOnClickListenerC6500b.f30359e0) {
                return;
            }
            int measuredHeight = AbstractViewOnClickListenerC6500b.this.f30378o.getMeasuredHeight();
            AbstractViewOnClickListenerC6500b.this.m32203y();
            if (AbstractViewOnClickListenerC6500b.this.f30364h != null) {
                int measuredHeight2 = AbstractViewOnClickListenerC6500b.this.f30360f.getMeasuredHeight() - AbstractViewOnClickListenerC6500b.this.f30364h.getTopMargin();
                AbstractViewOnClickListenerC6500b.this.f30364h.setHeights(measuredHeight, measuredHeight2);
                int iMax = Math.max((measuredHeight2 - measuredHeight) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_detail_post_comment_height), JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_161dp));
                if (AbstractViewOnClickListenerC6500b.this.f30350a.m31788t()) {
                    iMax -= ScreenUtil.getInstance().getStatusBarHeight(AbstractViewOnClickListenerC6500b.this.f30350a.m31769d());
                }
                AbstractViewOnClickListenerC6500b.this.f30366i.m31664a(iMax);
                AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b2 = AbstractViewOnClickListenerC6500b.this;
                abstractViewOnClickListenerC6500b2.f30366i.m31671a(abstractViewOnClickListenerC6500b2.f30350a.m31779k().m31926c(), AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31890F(), AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31950m());
                AbstractViewOnClickListenerC6500b.this.f30366i.notifyDataSetChanged();
                boolean z10 = AbstractViewOnClickListenerC6500b.this.f30371k0;
                AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b3 = AbstractViewOnClickListenerC6500b.this;
                if (z10) {
                    abstractViewOnClickListenerC6500b3.f30371k0 = false;
                    PullToRefreshRecyclerView pullToRefreshRecyclerView = AbstractViewOnClickListenerC6500b.this.f30364h;
                    TwoStateScrollView.DragState dragState = TwoStateScrollView.DragState.BOTTOM;
                    pullToRefreshRecyclerView.status = dragState;
                    AbstractViewOnClickListenerC6500b.this.f30350a.m31758a(dragState);
                    AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b4 = AbstractViewOnClickListenerC6500b.this;
                    abstractViewOnClickListenerC6500b4.f30359e0 = abstractViewOnClickListenerC6500b4.f30364h.goToTop(2);
                } else {
                    abstractViewOnClickListenerC6500b3.f30359e0 = abstractViewOnClickListenerC6500b3.f30364h.goToBottom(2);
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "onGlobalLayout: scrollViewInited --> " + AbstractViewOnClickListenerC6500b.this.f30359e0);
                }
                if (AbstractViewOnClickListenerC6500b.this.f30350a.m31775g() == TwoStateScrollView.DragState.TOP) {
                    AbstractViewOnClickListenerC6500b.this.f30361f0 = true;
                }
            }
            if (AbstractViewOnClickListenerC6500b.this.f30383q0.m31873l()) {
                AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b5 = AbstractViewOnClickListenerC6500b.this;
                abstractViewOnClickListenerC6500b5.m32159a(abstractViewOnClickListenerC6500b5.f30378o, measuredHeight - abstractViewOnClickListenerC6500b5.f30362g.getHeight());
                AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b6 = AbstractViewOnClickListenerC6500b.this;
                abstractViewOnClickListenerC6500b6.m32159a(abstractViewOnClickListenerC6500b6.f30370k, measuredHeight - AbstractViewOnClickListenerC6500b.this.f30362g.getHeight());
            }
            AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b7 = AbstractViewOnClickListenerC6500b.this;
            abstractViewOnClickListenerC6500b7.m32167b(abstractViewOnClickListenerC6500b7.f30376n, AbstractViewOnClickListenerC6500b.this.f30377n0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$z */
    public class z implements TwoStateScrollView.OnStatusChangeListener {
        public z() {
        }

        @Override // com.baidu.navisdk.ui.widget.TwoStateScrollView.OnStatusChangeListener
        public void onStatusChange(TwoStateScrollView.DragState dragState) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "onStatusChange: --> mCurState: " + AbstractViewOnClickListenerC6500b.this.f30350a.m31775g() + ", state: " + dragState + ", needRecoverState: " + AbstractViewOnClickListenerC6500b.this.f30361f0);
            }
            if (AbstractViewOnClickListenerC6500b.this.f30385r0 != null) {
                AbstractViewOnClickListenerC6500b.this.f30385r0.mo32127a(dragState);
            }
            C6482a c6482a = AbstractViewOnClickListenerC6500b.this.f30350a;
            if (c6482a != null && c6482a.m31775g() != dragState) {
                AbstractViewOnClickListenerC6500b.this.f30350a.m31758a(dragState);
                TwoStateScrollView.DragState dragState2 = TwoStateScrollView.DragState.BOTTOM;
                AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b = AbstractViewOnClickListenerC6500b.this;
                if (dragState == dragState2) {
                    boolean z10 = abstractViewOnClickListenerC6500b.f30361f0;
                    AbstractViewOnClickListenerC6500b abstractViewOnClickListenerC6500b2 = AbstractViewOnClickListenerC6500b.this;
                    if (z10) {
                        abstractViewOnClickListenerC6500b2.f30361f0 = false;
                        if (AbstractViewOnClickListenerC6500b.this.f30364h != null) {
                            AbstractViewOnClickListenerC6500b.this.f30364h.goToTop(2);
                        }
                    } else {
                        View view = abstractViewOnClickListenerC6500b2.f30380p;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                    }
                    AbstractViewOnClickListenerC6500b.this.f30350a.m31750C();
                } else {
                    View view2 = abstractViewOnClickListenerC6500b.f30380p;
                    if (view2 != null) {
                        view2.setVisibility(4);
                    }
                    AbstractViewOnClickListenerC6500b.this.m32141E();
                    if (AbstractViewOnClickListenerC6500b.this.f30363g0 && AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31929d() == 0) {
                        AbstractViewOnClickListenerC6500b.this.m32151L();
                    }
                    AbstractViewOnClickListenerC6500b.this.f30350a.m31766c(false);
                }
            }
            AbstractViewOnClickListenerC6500b.this.f30363g0 = false;
        }
    }

    public AbstractViewOnClickListenerC6500b(Context context, int i10, C6491a c6491a, C6482a c6482a) {
        this.f30357d0 = 1;
        this.f30371k0 = false;
        this.f30381p0 = true;
        this.f30350a = c6482a;
        this.f30357d0 = i10;
        this.f30383q0 = c6491a;
        this.f30381p0 = c6491a.m31866e() == 0;
        this.f30373l0 = new C6486e();
        this.f30371k0 = c6491a.f30059f == 7;
        if (!this.f30381p0) {
            this.f30371k0 = false;
        }
        m32156a(context);
        m32208d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m32134A() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "initOutlineData mPanelType: " + this.f30383q0.f30064k);
        }
        int iM31865d = this.f30383q0.m31865d();
        C6482a c6482a = this.f30350a;
        if (iM31865d == 1) {
            if (c6482a.m31768c(this.f30383q0.m31871j())) {
                return;
            }
            mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
        } else {
            if (c6482a == null || c6482a.m31761a()) {
                return;
            }
            this.f30350a.m31783o();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m32136B() {
        View view = this.f30337N;
        if (view != null) {
            this.f30338O = view.findViewById(C4662R.id.ugc_detail_post_comment_edit_layout);
            this.f30339P = this.f30337N.findViewById(C4662R.id.ugc_post_comment_input_tv_view);
            this.f30340Q = (TextView) this.f30337N.findViewById(C4662R.id.ugc_post_comment_input_tv);
            this.f30345V = (ImageView) this.f30337N.findViewById(C4662R.id.ugc_post_comment_delete_tv);
            this.f30343T = this.f30337N.findViewById(C4662R.id.ugc_post_comment_input_et_view);
            this.f30344U = (EditText) this.f30337N.findViewById(C4662R.id.ugc_post_comment_input_et);
            this.f30341R = (ImageView) this.f30337N.findViewById(C4662R.id.ugc_post_comment_delete_et);
            this.f30346W = this.f30337N.findViewById(C4662R.id.ugc_sub_photo_show_layout);
            ImageView imageView = (ImageView) this.f30337N.findViewById(C4662R.id.ugc_sub_info_fill_photo_iv);
            this.f30347X = imageView;
            imageView.setVisibility(C4820j.m21710e() ? 0 : 8);
            this.f30348Y = (ImageView) this.f30337N.findViewById(C4662R.id.ugc_sub_photo_show_iv);
            this.f30355c0 = (TextView) this.f30337N.findViewById(C4662R.id.ugc_post_comment_submit_tv);
            this.f30349Z = (ImageView) this.f30337N.findViewById(C4662R.id.ugc_sub_photo_show_play_video_iv);
            this.f30339P.setVisibility(0);
            this.f30343T.setVisibility(8);
            m32154O();
            TextView textView = this.f30340Q;
            if (textView != null) {
                textView.setOnClickListener(new g());
            }
            EditText editText = this.f30344U;
            if (editText != null) {
                editText.setOnFocusChangeListener(this.f30393v0);
                this.f30344U.addTextChangedListener(this.f30395w0);
            }
            if (mo32218q()) {
                ImageView imageView2 = this.f30348Y;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(this);
                }
                ImageView imageView3 = this.f30347X;
                if (imageView3 != null) {
                    imageView3.setOnClickListener(new h());
                }
            } else {
                View view2 = this.f30346W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            i iVar = new i();
            ImageView imageView4 = this.f30345V;
            if (imageView4 != null) {
                imageView4.setOnClickListener(iVar);
            }
            ImageView imageView5 = this.f30341R;
            if (imageView5 != null) {
                imageView5.setOnClickListener(iVar);
            }
            TextView textView2 = this.f30355c0;
            if (textView2 != null) {
                textView2.setOnClickListener(new j());
            }
            View view3 = this.f30337N;
            if (view3 != null) {
                view3.setOnTouchListener(new l(this));
            }
            m32149J();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m32137C() {
        if (this.f30365h0 == null) {
            C6628c c6628c = new C6628c(this.f30383q0.f30060g == 1);
            this.f30365h0 = c6628c;
            c6628c.m33320a((C6628c.a) this);
            this.f30365h0.m33319a((InterfaceC6527c) this);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m32140D() {
        if (this.f30350a.m31779k() == null || this.f30350a.m31779k().m31964t() == null) {
            return;
        }
        m32220s();
        int iM31983d = this.f30350a.m31779k().m31964t().m31983d();
        if (iM31983d != 0) {
            C6482a c6482a = this.f30350a;
            if (iM31983d == 1) {
                c6482a.m31779k().m31933e(1);
                this.f30350a.m31779k().m31927c(this.f30350a.m31779k().m31893I() + 1);
                m32209e(true);
            } else {
                c6482a.m31779k().m31933e(2);
                this.f30350a.m31779k().m31930d(this.f30350a.m31779k().m31894J() + 1);
                m32209e(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m32141E() {
        int i10 = this.f30383q0.f30060g;
        int i11 = 2;
        if (i10 != 1) {
            if (i10 == 2) {
                i11 = 3;
            } else {
                i11 = i10 == 3 ? 4 : 1;
            }
        }
        C7411b.m39083r().m39087a("3.u.2.1", "" + i11, null, null);
        m32201x();
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setSwipeEnable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m32143F() {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
        if (pullToRefreshRecyclerView != null && this.f30381p0) {
            this.f30363g0 = pullToRefreshRecyclerView.goToTop();
        }
        if (this.f30363g0) {
            C7411b.m39083r().m39087a("3.u.2.6", this.f30350a.m31781m() + "", null, null);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m32146G() {
        if (m32216o()) {
            return;
        }
        C6482a c6482a = this.f30350a;
        if (c6482a != null) {
            c6482a.m31793y();
        }
        View view = this.f30352b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m32147H() {
        if (this.f30369j0 == null) {
            ViewOnClickListenerC6531c viewOnClickListenerC6531c = new ViewOnClickListenerC6531c(this);
            this.f30369j0 = viewOnClickListenerC6531c;
            viewOnClickListenerC6531c.m32553a(this);
        }
        this.f30369j0.m32552a(this.f30350a.m31769d(), this.f30350a.m31779k().m31966u(), 2);
    }

    /* JADX INFO: renamed from: I */
    private void m32148I() {
        C6628c c6628c = this.f30365h0;
        if (c6628c != null) {
            c6628c.m33318a(this.f30350a.m31769d());
        }
    }

    /* JADX INFO: renamed from: J */
    private void m32149J() {
        if (!TextUtils.isEmpty(this.f30350a.m31779k().m31954o()) && this.f30344U != null && this.f30340Q != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "recoverInputs: txt --> " + this.f30350a.m31779k().m31954o());
            }
            this.f30340Q.setText(this.f30350a.m31779k().m31954o());
            this.f30344U.setText(this.f30350a.m31779k().m31954o());
            this.f30340Q.setTextColor(this.f30344U.getCurrentTextColor());
        }
        if (!TextUtils.isEmpty(this.f30350a.m31779k().m31966u())) {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_EventDetails", "recoverInputs: pic --> " + this.f30350a.m31779k().m31966u());
            }
            m32157a((Bitmap) null, this.f30350a.m31779k().m31966u());
        } else if (this.f30350a.m31779k().m31905U()) {
            m32137C();
            C6495e.b bVar = this.f30350a.m31779k().f30107P;
            m32166b((Bitmap) null, bVar.f30193b);
            C6628c c6628c = this.f30365h0;
            c6628c.f31328a = bVar.f30192a;
            c6628c.f31329b = bVar.f30193b;
            c6628c.f31330c = bVar.f30194c;
        }
        m32154O();
    }

    /* JADX INFO: renamed from: K */
    private void m32150K() {
        ImageView imageView = this.f30348Y;
        if (imageView == null || this.f30347X == null || this.f30349Z == null) {
            return;
        }
        this.f30353b0 = false;
        imageView.setVisibility(8);
        this.f30349Z.setVisibility(8);
        this.f30347X.setVisibility(C4820j.m21710e() ? 0 : 8);
        this.f30350a.m31779k().m31943i(null);
        this.f30348Y.setImageDrawable(null);
        m32154O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public void m32151L() {
        m32196u();
        if (this.f30338O == null || this.f30339P == null || this.f30340Q == null || this.f30343T == null || this.f30344U == null) {
            return;
        }
        m32208d(true);
        if (this.f30342S == null) {
            C6468b c6468b = new C6468b();
            this.f30342S = c6468b;
            c6468b.m31564c(this.f30338O);
            this.f30342S.m31562b(this.f30339P);
            this.f30342S.m31558a(this.f30340Q);
            this.f30342S.m31556a(this.f30343T);
            this.f30342S.m31557a(this.f30344U);
            this.f30342S.m31555a(this.f30357d0);
            this.f30342S.m31561b(2);
            this.f30342S.m31559a(new o());
            this.f30342S.f29879h.f30699b = this.f30350a.m31779k().m31900P();
            this.f30342S.f29879h.f30702e = new p();
            this.f30342S.f29879h.f30706i = new q();
            this.f30342S.f29879h.f30704g = this.f30350a.m31781m();
            boolean zM25692b = C5359a.m25692b(this.f30383q0.m31864c());
            C6468b c6468b2 = this.f30342S;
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
        C6543b c6543b = this.f30350a.m31779k().f30105N;
        C6468b c6468b3 = this.f30342S;
        if (c6543b != null) {
            c6468b3.f29879h.f30707j = this.f30350a.m31779k().f30105N.f30761b;
        } else {
            c6468b3.f29879h.f30707j = -1;
        }
        C6543b c6543b2 = this.f30350a.m31779k().f30104M;
        C6468b c6468b4 = this.f30342S;
        if (c6543b2 != null) {
            c6468b4.f29879h.f30708k = this.f30350a.m31779k().f30104M.f30761b;
        } else {
            c6468b4.f29879h.f30708k = -1;
        }
        C6473g.m31595e().m31601a(this.f30350a.m31769d(), this.f30342S);
    }

    /* JADX INFO: renamed from: M */
    private void m32152M() {
        if (this.f30328E == null || this.f30350a.m31779k().f30110S != 1) {
            return;
        }
        this.f30328E.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_comment, Integer.valueOf(this.f30350a.m31779k().m31929d())));
    }

    /* JADX INFO: renamed from: N */
    private void m32153N() {
        boolean zM31904T = this.f30350a.m31779k().m31904T();
        this.f30381p0 = zM31904T;
        if (!zM31904T) {
            this.f30371k0 = false;
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setScrollSupport(zM31904T);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m32154O() {
        if (this.f30355c0 != null) {
            if (this.f30351a0 || this.f30353b0 || this.f30350a.m31779k().m31903S()) {
                this.f30355c0.setEnabled(true);
                this.f30355c0.setTextColor(C7080b.m37796b(C4662R.color.nsdk_cl_link_a));
            } else {
                this.f30355c0.setEnabled(false);
                this.f30355c0.setTextColor(C7080b.m37796b(C4662R.color.nsdk_ugc_txt_normal));
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m32194t() {
        ImageView imageView;
        if (this.f30347X == null || (imageView = this.f30348Y) == null || this.f30349Z == null) {
            return;
        }
        this.f30353b0 = false;
        imageView.setVisibility(8);
        this.f30349Z.setVisibility(8);
        this.f30347X.setVisibility(0);
        this.f30348Y.setImageDrawable(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m32196u() {
        C6473g.m31595e().m31596a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m32197v() {
        C6473g.m31595e().m31606c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m32200w() {
        if (this.f30344U != null) {
            ((InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method")).hideSoftInputFromWindow(this.f30344U.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m32201x() {
        C6482a c6482a;
        if (this.f30368j || (c6482a = this.f30350a) == null || c6482a.m31765b()) {
            return;
        }
        this.f30368j = true;
        m32207b(3);
        this.f30350a.m31782n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public synchronized void m32203y() {
        try {
            if (this.f30366i == null) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "initCommentsList: --> ");
                }
                this.f30364h.setNeedStatusChangeAlways(true);
                this.f30364h.setScrollSupport(this.f30381p0);
                if (this.f30350a.m31786r()) {
                    this.f30354c.setVisibility(0);
                    int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_details_title_height);
                    if (this.f30350a.m31788t()) {
                        dimensionPixelOffset += ScreenUtil.getInstance().getStatusBarHeight(this.f30350a.m31769d());
                    }
                    ViewGroup.LayoutParams layoutParams = this.f30354c.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = dimensionPixelOffset;
                    }
                    this.f30354c.setLayoutParams(layoutParams);
                    this.f30364h.setTopMargin(dimensionPixelOffset + this.f30350a.m31776h());
                    this.f30364h.setTitleView(this.f30354c, (int) (((double) ScreenUtil.getInstance().getHeightPixels()) / 3.0d));
                    this.f30364h.setTitleAnimEnabled(true);
                } else {
                    this.f30364h.setTitleView(null, 0);
                    this.f30364h.setTitleAnimEnabled(false);
                    this.f30364h.setTopMargin(this.f30350a.m31776h());
                }
                this.f30364h.setViewBg(this.f30370k);
                this.f30364h.setEnableBg(true);
                this.f30364h.setBottomView(this.f30337N, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_detail_post_comment_height), (int) (((double) ScreenUtil.getInstance().getHeightPixels()) / 3.0d));
                this.f30364h.setEnableBottomAnim(true);
                this.f30364h.setSwipeEnable(true);
                this.f30364h.setLayoutManager(new DetailLinearLayoutManager(this.f30350a.m31773f()));
                this.f30364h.setPagingableListener(new a0());
                BaseLoadMoreView baseLoadMoreView = new BaseLoadMoreView(this.f30350a.m31773f(), this.f30364h.getRecyclerView());
                baseLoadMoreView.setLoadMorePadding(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_ugc_detail_loading_footer_height));
                this.f30364h.setLoadMoreFooter(baseLoadMoreView);
                this.f30364h.getLoadMoreFooter().setOnDrawListener(new b0());
                C6479b c6479b = new C6479b(this.f30350a.m31773f(), this.f30350a);
                this.f30366i = c6479b;
                c6479b.m31667a(new a());
                this.f30366i.m31670a(this);
                this.f30366i.m31673b(false);
                if (this.f30378o.getParent() instanceof ViewGroup) {
                    ((ViewGroup) this.f30378o.getParent()).removeView(this.f30378o);
                }
                this.f30366i.m31665a(this.f30378o);
                this.f30364h.setAdapter(this.f30366i);
                this.f30364h.setVisibility(0);
                m32214l();
                m32136B();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m32205z() {
        View view = this.f30360f;
        if (view != null && this.f30383q0.f30060g != 3) {
            view.setOnClickListener(this);
        }
        View view2 = this.f30356d;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view3 = this.f30354c;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.f30362g;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        if (this.f30376n != null && this.f30377n0 == null) {
            y yVar = new y();
            this.f30377n0 = yVar;
            m32160a(this.f30376n, yVar);
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setOnStatusChangeListener(new z());
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: a */
    public void mo31845a(int i10, String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "loadingEnd: --> type: " + i10 + ", suc: " + z10 + ", err: " + str);
        }
        if (i10 == 1) {
            if (z10) {
                m32153N();
                C6486e c6486e = this.f30373l0;
                if (c6486e != null) {
                    c6486e.m31825a(2, z10, this.f30362g, null);
                }
                C7431a.m39141a(this.f30362g, 300, new v());
                return;
            }
            this.f30371k0 = false;
            C6486e c6486e2 = this.f30373l0;
            if (c6486e2 != null) {
                c6486e2.m31825a(2, z10, this.f30362g, this.f30389t0);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                C6486e c6486e3 = this.f30373l0;
                if (c6486e3 != null) {
                    c6486e3.m31825a(1, z10, null, null);
                }
                TipTool.onCreateToastDialog(this.f30350a.m31773f(), str);
                return;
            }
            if (z10) {
                return;
            }
            this.f30366i.notifyDataSetChanged();
            TipTool.onCreateToastDialog(this.f30350a.m31773f(), str);
            return;
        }
        if (z10) {
            return;
        }
        if (this.f30350a.m31779k().m31938g() != 0) {
            TipTool.onCreateToastDialog(this.f30350a.m31773f(), str);
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
            if (pullToRefreshRecyclerView != null) {
                pullToRefreshRecyclerView.onFinishLoading(false, false);
                this.f30364h.setScrollSupport(false);
            }
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f30387s0, false);
            C7418c.m39119a().mo39124a(this.f30387s0, new C7420e(2, 0), 500L);
            return;
        }
        this.f30368j = false;
        C6479b c6479b = this.f30366i;
        if (c6479b != null) {
            c6479b.m31668a(C6479b.i.LOADED_FAILED);
            this.f30366i.notifyDataSetChanged();
        }
        C6486e c6486e4 = this.f30373l0;
        if (c6486e4 != null) {
            c6486e4.m31825a(2, z10, null, this.f30391u0);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: b */
    public void mo31841b(boolean z10) {
        C6482a c6482a = this.f30350a;
        if (z10) {
            c6482a.m31779k().m31933e(1);
            this.f30350a.m31779k().m31927c(this.f30350a.m31779k().m31893I() + 1);
            this.f30350a.m31779k().m31964t().m31975a(1);
        } else {
            c6482a.m31779k().m31933e(2);
            this.f30350a.m31779k().m31930d(this.f30350a.m31779k().m31894J() + 1);
            this.f30350a.m31779k().m31964t().m31975a(2);
        }
        m32209e(z10);
        if (z10) {
            C7431a.m39144a(this.f30396x, 3.0f, 500);
        } else {
            C7431a.m39144a(this.f30324A, 3.0f, 500);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: c */
    public void mo31842c() {
        this.f30350a.m31779k().m31939g(null);
        this.f30350a.m31779k().m31909a(-1, (String) null);
        this.f30350a.m31779k().m31923b(-1, null);
        m32196u();
        EditText editText = this.f30344U;
        if (editText != null) {
            editText.setText("");
        }
        TextView textView = this.f30340Q;
        if (textView != null) {
            textView.setText("");
            this.f30340Q.setHint(C7080b.m37807g(C4662R.string.nsdk_string_ugc_detail_post_comment_prompt));
            this.f30340Q.setHintTextColor(C7080b.m37796b(C4662R.color.nsdk_ugc_txt_normal));
        }
        m32150K();
    }

    /* JADX INFO: renamed from: d */
    public void m32208d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "setIsUserOperating: " + z10);
        }
        int i10 = this.f30383q0.f30060g;
        if (i10 == 1 || i10 == 3) {
            C6466d.m31543a(z10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32209e(boolean z10) {
        boolean z11;
        int iM31897M = this.f30350a.m31779k().m31897M();
        int color = JarUtils.getResources().getColor(C4662R.color.nsdk_ugc_txt_unfocused);
        int color2 = JarUtils.getResources().getColor(C4662R.color.nsdk_ugc_txt_normal);
        if (z10) {
            z11 = iM31897M == 1;
            TextView textView = this.f30397y;
            if (textView != null) {
                textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_useful, Integer.valueOf(this.f30350a.m31779k().m31893I())));
                TextView textView2 = this.f30397y;
                if (z11) {
                    color = color2;
                }
                textView2.setTextColor(color);
            }
            ImageView imageView = this.f30398z;
            if (imageView != null) {
                imageView.setImageDrawable(z11 ? C7080b.m37806f(C4662R.drawable.nsdk_ugc_useful_selected) : C7080b.m37806f(C4662R.drawable.nsdk_ugc_useful_normal));
                return;
            }
            return;
        }
        z11 = iM31897M == 2;
        TextView textView3 = this.f30325B;
        if (textView3 != null) {
            textView3.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_useless, Integer.valueOf(this.f30350a.m31779k().m31894J())));
            TextView textView4 = this.f30325B;
            if (z11) {
                color = color2;
            }
            textView4.setTextColor(color);
        }
        ImageView imageView2 = this.f30326C;
        if (imageView2 != null) {
            imageView2.setImageDrawable(z11 ? C7080b.m37806f(C4662R.drawable.nsdk_ugc_useless_selected) : C7080b.m37806f(C4662R.drawable.nsdk_ugc_useless_normal));
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo32210f(boolean z10) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(this.f30350a.m31773f(), JarUtils.getResources().getString(C4662R.string.ugc_network_unconnected));
            return;
        }
        int i10 = z10 ? 1 : 2;
        C6482a c6482a = this.f30350a;
        if (c6482a == null || c6482a.m31790v()) {
            return;
        }
        int iM31897M = this.f30350a.m31779k().m31897M();
        C6482a c6482a2 = this.f30350a;
        if (iM31897M == 0) {
            c6482a2.m31764b(z10);
            this.f30350a.m31753a(i10);
            m32207b(2);
        } else {
            Activity activityM31769d = c6482a2.m31769d();
            C6482a c6482a3 = this.f30350a;
            if (activityM31769d != null) {
                TipTool.onCreateToastDialog(c6482a3.m31769d(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_evaluated));
            } else {
                TipTool.onCreateToastDialog(c6482a3.m31773f(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_evaluated));
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: g */
    public int mo31850g() {
        View view = this.f30378o;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        return measuredHeight == 0 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_161dp) : measuredHeight;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: h */
    public void mo31844h() {
        C6479b c6479b = this.f30366i;
        if (c6479b != null) {
            c6479b.m31663a();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m32211i() {
        this.f30354c = this.f30352b.findViewById(C4662R.id.title_container);
        this.f30356d = this.f30352b.findViewById(C4662R.id.back_container);
        this.f30358e = this.f30352b.findViewById(C4662R.id.detail_contents);
        View viewFindViewById = this.f30352b.findViewById(C4662R.id.ugc_rc_details_bg);
        this.f30360f = viewFindViewById;
        if (this.f30383q0.f30060g == 4) {
            viewFindViewById.setBackgroundColor(Color.parseColor("#66000000"));
        } else {
            viewFindViewById.setBackgroundColor(JarUtils.getResources().getColor(R.color.transparent));
        }
        this.f30362g = (ViewGroup) this.f30352b.findViewById(C4662R.id.contents_loading_state_container);
        InterceptTouchLinearLayout interceptTouchLinearLayout = (InterceptTouchLinearLayout) this.f30352b.findViewById(C4662R.id.outline_container_outer);
        this.f30376n = interceptTouchLinearLayout;
        interceptTouchLinearLayout.setOnInterceptTouchListener(new k(this));
        this.f30394w = (ViewGroup) this.f30352b.findViewById(C4662R.id.im_container);
        this.f30370k = this.f30352b.findViewById(C4662R.id.ugc_comments_listview_bg);
        this.f30372l = (ViewGroup) this.f30352b.findViewById(C4662R.id.ugc_comments_loading_footer_container);
        this.f30364h = (PullToRefreshRecyclerView) this.f30352b.findViewById(C4662R.id.ugc_comments_listview);
        this.f30337N = this.f30352b.findViewById(C4662R.id.post_comment_container);
    }

    /* JADX INFO: renamed from: j */
    public void mo32212j() {
        this.f30380p = this.f30378o.findViewById(C4662R.id.v_pull_up);
        this.f30384r = (ImageView) this.f30378o.findViewById(C4662R.id.ic_event_type);
        this.f30386s = (TextView) this.f30378o.findViewById(C4662R.id.tv_event_type);
        this.f30374m = this.f30378o.findViewById(C4662R.id.ugc_event_details_content_layout);
        this.f30388t = (TextView) this.f30378o.findViewById(C4662R.id.tv_event_description);
        this.f30390u = (TextView) this.f30378o.findViewById(C4662R.id.tv_event_address_and_distance);
        this.f30382q = (TextView) this.f30378o.findViewById(C4662R.id.view_avoid_congestion);
        this.f30392v = (TextView) this.f30378o.findViewById(C4662R.id.tv_event_time_stamp);
        this.f30333J = this.f30378o.findViewById(C4662R.id.layout_ugc_source);
        this.f30334K = (TextView) this.f30378o.findViewById(C4662R.id.tv_event_reporter_ugc_name);
        this.f30335L = (ImageView) this.f30378o.findViewById(C4662R.id.iv_event_reporter_ugc_icon);
        this.f30336M = (TextView) this.f30378o.findViewById(C4662R.id.tv_event_reporter_ugc_supplement);
        this.f30396x = this.f30378o.findViewById(C4662R.id.view_useful);
        this.f30397y = (TextView) this.f30378o.findViewById(C4662R.id.tv_useful);
        this.f30398z = (ImageView) this.f30378o.findViewById(C4662R.id.iv_useful);
        this.f30324A = this.f30378o.findViewById(C4662R.id.view_useless);
        this.f30325B = (TextView) this.f30378o.findViewById(C4662R.id.tv_useless);
        this.f30326C = (ImageView) this.f30378o.findViewById(C4662R.id.iv_useless);
        this.f30327D = this.f30378o.findViewById(C4662R.id.view_detail_comment);
        this.f30328E = (TextView) this.f30378o.findViewById(C4662R.id.tv_detail_comment);
        this.f30329F = (ViewGroup) this.f30378o.findViewById(C4662R.id.nsdk_layout_ugc_useful_new);
        this.f30330G = this.f30378o.findViewById(C4662R.id.btn_container_new);
        this.f30331H = (TextView) this.f30378o.findViewById(C4662R.id.report_open);
        this.f30332I = (TextView) this.f30378o.findViewById(C4662R.id.try_to_avoid);
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo32213k();

    /* JADX INFO: renamed from: m */
    public void mo32215m() {
        if (this.f30376n == null) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "initOutlineView: --> outlineViewContainerOuter = null");
            return;
        }
        View viewInflate = JarUtils.inflate(this.f30350a.m31773f(), mo32213k(), null);
        this.f30378o = viewInflate;
        if (viewInflate == null) {
            EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "initUgcPanelOutlineView: --> inflate fail");
            C6482a c6482a = this.f30350a;
            if (c6482a != null) {
                c6482a.m31793y();
            }
            View view = this.f30352b;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        mo32212j();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "initOutlineView: --> outlineViewContainerOuter add inner view");
        }
        if (this.f30376n.getChildCount() == 0) {
            this.f30376n.addView(this.f30378o, new ViewGroup.LayoutParams(-1, -2));
            this.f30376n.setVisibility(0);
        }
        View view2 = this.f30396x;
        if (view2 != null) {
            view2.setOnTouchListener(new b());
        }
        View view3 = this.f30324A;
        if (view3 != null) {
            view3.setOnTouchListener(new c());
        }
        TextView textView = this.f30332I;
        if (textView != null) {
            textView.setOnClickListener(new d());
        }
        if (this.f30327D != null) {
            this.f30328E.setText("评论(0)");
            this.f30327D.setOnClickListener(new e());
        }
        View view4 = this.f30333J;
        if (view4 != null) {
            view4.setOnClickListener(this);
        }
        View view5 = this.f30378o;
        if (view5 != null) {
            view5.setOnClickListener(new f());
        }
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6525a
    /* JADX INFO: renamed from: n */
    public void mo32119n() {
        C6482a c6482a = this.f30350a;
        if (c6482a != null) {
            c6482a.m31751D();
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onActivityResult(int i10, int i11, Intent intent) {
        C6628c c6628c = this.f30365h0;
        if (c6628c != null && c6628c.m33321a(i10)) {
            this.f30365h0.m33322b(i11, intent);
            return;
        }
        if (C6611b.m33241a(i10)) {
            C6611b.m33240a(i10, i11, intent, this);
            return;
        }
        C6627b c6627b = this.f30367i0;
        if (c6627b != null && c6627b.m33312a(i10)) {
            this.f30367i0.m33309a(this.f30350a.m31769d(), i10, i11, intent);
        } else if (C6473g.m31595e().m31604a(i10)) {
            C6473g.m31595e().m31597a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public boolean onBackPressed() {
        if (m32217p()) {
            return true;
        }
        C6482a c6482a = this.f30350a;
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
            m32146G();
            return;
        }
        if (id2 == C4662R.id.layout_pgc_source || id2 == C4662R.id.layout_ugc_source) {
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
            if (pullToRefreshRecyclerView == null || !this.f30381p0) {
                return;
            }
            pullToRefreshRecyclerView.goToTop();
            m32141E();
            return;
        }
        if (id2 == C4662R.id.back_container) {
            C6482a c6482a = this.f30350a;
            if (c6482a != null) {
                c6482a.m31793y();
            }
            View view2 = this.f30352b;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (id2 == C4662R.id.ugc_sub_photo_show_iv) {
            ImageView imageView = this.f30349Z;
            if (imageView == null || imageView.getVisibility() != 0) {
                m32147H();
            } else {
                m32148I();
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
        m32208d(false);
        m32196u();
        m32197v();
        m32181h(false);
        C6486e c6486e = this.f30373l0;
        if (c6486e != null) {
            c6486e.m31824a();
        }
        m32167b(this.f30376n, this.f30377n0);
        this.f30377n0 = null;
        m32167b(this.f30358e, this.f30379o0);
        this.f30379o0 = null;
        C6627b c6627b = this.f30367i0;
        if (c6627b != null) {
            c6627b.m33308a();
            this.f30367i0 = null;
        }
        C6628c c6628c = this.f30365h0;
        if (c6628c != null) {
            c6628c.m33317a();
            this.f30365h0 = null;
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setOnStatusChangeListener(null);
        }
        EditText editText = this.f30344U;
        if (editText != null && (textWatcher = this.f30395w0) != null) {
            editText.removeTextChangedListener(textWatcher);
        }
        if (this.f30383q0.f30060g == 1) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "BNUgcEventDetailsSlidablyView naving onDestroy focus resumeVoiceTTSOutput");
            }
            TTSPlayerControl.resumeVoiceTTSOutput();
            C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
        }
        this.f30368j = false;
        C6479b c6479b = this.f30366i;
        if (c6479b != null) {
            c6479b.m31670a((VideoWidget.InterfaceC6498a) null);
            this.f30366i.m31667a((C6479b.f) null);
        }
        C7089k.m37849b(this.f30384r);
        C7089k.m37849b(this.f30348Y);
        this.f30378o = null;
        if (!C6620k.f31313a.m33292c()) {
            C4666b.m21030b(true);
        }
        ViewOnClickListenerC6531c viewOnClickListenerC6531c = this.f30369j0;
        if (viewOnClickListenerC6531c != null) {
            viewOnClickListenerC6531c.m32556c();
            this.f30369j0 = null;
        }
        this.f30350a = null;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onPause() {
        EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onPause: --> ");
        m32196u();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onResume() {
        EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "onResume: --> ");
        if (this.f30358e == null || this.f30379o0 != null) {
            return;
        }
        s sVar = new s();
        this.f30379o0 = sVar;
        m32160a(this.f30358e, sVar);
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo32218q();

    /* JADX INFO: renamed from: r */
    public void mo32219r() {
        if (this.f30384r != null) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f30350a.m31779k().m31898N());
            ImageView imageView = this.f30384r;
            if (zIsEmpty) {
                imageView.setVisibility(8);
            } else {
                try {
                    imageView.setVisibility(0);
                    C6614e.m33259a(this.f30350a.m31779k().m31900P(), this.f30384r, this.f30350a.m31779k().m31898N());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        TextView textView = this.f30386s;
        if (textView != null) {
            textView.setText(this.f30350a.m31779k().m31899O());
        }
        if (this.f30388t != null) {
            String strM31935f = this.f30350a.m31779k().m31935f();
            C6482a c6482a = this.f30350a;
            String strM31935f2 = strM31935f == null ? c6482a.m31779k().m31935f() : c6482a.m31779k().m31935f().trim();
            boolean zIsEmpty2 = TextUtils.isEmpty(strM31935f2);
            TextView textView2 = this.f30388t;
            if (zIsEmpty2) {
                textView2.setVisibility(8);
                View view = this.f30374m;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                textView2.setText(strM31935f2);
            }
        }
        if (this.f30392v != null) {
            String strM31885A = this.f30350a.m31779k().m31885A();
            boolean zIsEmpty3 = TextUtils.isEmpty(strM31885A);
            TextView textView3 = this.f30392v;
            if (zIsEmpty3) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(strM31885A);
            }
        }
        m32209e(true);
        m32209e(false);
        m32152M();
        m32140D();
    }

    /* JADX INFO: renamed from: p */
    public boolean m32217p() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public void m32220s() {
    }

    /* JADX INFO: renamed from: l */
    public void m32214l() {
    }

    /* JADX INFO: renamed from: o */
    public boolean m32216o() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m32181h(boolean z10) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.f30364h;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.setNotInterruptBlankTouchEvent(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m32178g(boolean z10) {
        if (this.f30375m0 == null || z10) {
            this.f30375m0 = new m();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.b$m */
    public class m implements InterfaceC6526b {
        public m() {
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32129a(C7265g0.a aVar) {
            AbstractViewOnClickListenerC6500b.this.f30350a.m31779k().m31943i(aVar.f34714a);
            AbstractViewOnClickListenerC6500b.this.m32157a(aVar.f34715b, aVar.f34714a);
            AbstractViewOnClickListenerC6500b.this.m32197v();
            AbstractViewOnClickListenerC6500b.this.m32154O();
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32130a(String str) {
            AbstractViewOnClickListenerC6500b.this.m32197v();
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: d */
    public View mo31849d() {
        return this.f30352b;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: c */
    public void mo31843c(boolean z10) {
        C6479b c6479b = this.f30366i;
        if (c6479b != null) {
            c6479b.m31672a(z10);
        }
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6525a
    /* JADX INFO: renamed from: c */
    public void mo32107c(String str) {
    }

    /* JADX INFO: renamed from: b */
    public void m32207b(int i10) {
        C6482a c6482a;
        C6482a c6482a2;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "loadingStart: type --> " + i10);
        }
        if (i10 == 1) {
            ViewGroup viewGroup = this.f30362g;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            C6486e c6486e = this.f30373l0;
            if (c6486e == null || (c6482a = this.f30350a) == null) {
                return;
            }
            c6486e.m31826a(c6482a.m31769d(), 2, this.f30362g);
            return;
        }
        if (i10 != 3) {
            C6486e c6486e2 = this.f30373l0;
            if (c6486e2 == null || (c6482a2 = this.f30350a) == null) {
                return;
            }
            c6486e2.m31826a(c6482a2.m31769d(), 1, null);
            return;
        }
        C6479b c6479b = this.f30366i;
        if (c6479b != null) {
            c6479b.m31668a(C6479b.i.LOADING);
            this.f30366i.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m32167b(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view == null || onGlobalLayoutListener == null) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: b */
    private void m32166b(Bitmap bitmap, String str) {
        ImageView imageView;
        if (this.f30349Z == null || (imageView = this.f30348Y) == null || this.f30347X == null) {
            return;
        }
        this.f30353b0 = true;
        imageView.setVisibility(0);
        this.f30349Z.setVisibility(0);
        this.f30347X.setVisibility(8);
        if (bitmap != null) {
            this.f30348Y.setImageBitmap(bitmap);
        } else {
            ImageLoader.with(this.f30350a.m31773f()).load(str).into(this.f30348Y);
        }
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: f */
    public void mo32111f() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onDeleteVideo ");
        }
        m32194t();
        C6482a c6482a = this.f30350a;
        if (c6482a != null) {
            c6482a.m31779k().m31917a(null, null, 0);
        }
        m32154O();
    }

    @Override // com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c.e
    /* JADX INFO: renamed from: b */
    public void mo30874b(String str) {
        m32150K();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31847b() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onFixedPanelDataSetChanged: --> start: scrollViewInited = " + this.f30359e0);
        }
        m32153N();
        if (!this.f30359e0) {
            mo32215m();
            mo32219r();
        }
        enumC7268i.m38122e("UgcModule_EventDetails", "onFixedPanelDataSetChanged: --> end");
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31848b(Context context, int i10) {
        this.f30359e0 = false;
        this.f30361f0 = false;
        this.f30363g0 = false;
        this.f30368j = false;
        this.f30351a0 = false;
        this.f30353b0 = false;
        this.f30376n = null;
        this.f30366i = null;
        this.f30342S = null;
        this.f30357d0 = i10;
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: e */
    public void mo32109e() {
        m32197v();
    }

    /* JADX INFO: renamed from: a */
    private void m32156a(Context context) {
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "BNUgcEventDetailsSlidablyView initViews context == null");
            }
            this.f30352b = null;
            return;
        }
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_details_view, null);
        this.f30352b = viewInflate;
        if (viewInflate != null) {
            m32211i();
            m32181h(true);
            this.f30354c.setVisibility(8);
            m32205z();
            if (!this.f30383q0.m31873l()) {
                m32207b(1);
                m32134A();
            }
            if (C6620k.f31313a.m33292c()) {
                return;
            }
            C4666b.m21030b(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32160a(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view == null || onGlobalLayoutListener == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: a */
    public void mo31840a() {
        if (this.f30366i == null || this.f30372l == null) {
            return;
        }
        boolean zM31784p = this.f30350a.m31784p();
        int iM31938g = this.f30350a.m31779k().m31938g();
        m32152M();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onCommentsDataSetChanged: --> moreCommentsPending: " + zM31784p + ", dataCount: " + iM31938g);
        }
        if (iM31938g == 0) {
            this.f30366i.m31668a(C6479b.i.LOADED_NO_DATA);
            this.f30366i.notifyDataSetChanged();
            return;
        }
        m32203y();
        this.f30366i.m31668a(C6479b.i.LOADED_HAS_DATA);
        this.f30366i.m31671a(this.f30350a.m31779k().m31926c(), this.f30350a.m31779k().m31890F(), this.f30350a.m31779k().m31950m());
        C6479b c6479b = this.f30366i;
        if (!zM31784p) {
            c6479b.m31673b(true);
            this.f30366i.notifyDataSetChanged();
            this.f30372l.setVisibility(8);
            this.f30364h.onFinishLoading(false, false);
            return;
        }
        c6479b.notifyDataSetChanged();
        this.f30364h.onFinishLoading(true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32157a(Bitmap bitmap, String str) {
        ImageView imageView = this.f30348Y;
        if (imageView == null || this.f30347X == null || this.f30349Z == null) {
            return;
        }
        this.f30353b0 = true;
        imageView.setVisibility(0);
        this.f30349Z.setVisibility(8);
        this.f30347X.setVisibility(8);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "showPhotoBmpOrFile --> " + bitmap + ", localFilePath: " + str + ", photoShowIv:" + this.f30348Y);
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f30348Y.setImageBitmap(bitmap);
        } else if (!TextUtils.isEmpty(str)) {
            ImageLoader.with(this.f30350a.m31773f()).load(str).into(this.f30348Y);
        } else {
            m32150K();
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: a */
    public boolean mo31846a(int i10) {
        C6628c c6628c = this.f30365h0;
        if ((c6628c != null && c6628c.m33321a(i10)) || C6611b.m33241a(i10)) {
            return true;
        }
        C6627b c6627b = this.f30367i0;
        return (c6627b != null && c6627b.m33312a(i10)) || C6473g.m31595e().m31604a(i10) || i10 == 100 || i10 == 101;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32158a(View view) {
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
    public void m32159a(View view, int i10) {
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
        if (this.f30350a == null || this.f30365h0 == null) {
            return;
        }
        m32197v();
        m32166b(bitmap, (String) null);
        C6493c c6493cM31779k = this.f30350a.m31779k();
        C6628c c6628c = this.f30365h0;
        c6493cM31779k.m31917a(c6628c.f31328a, c6628c.f31329b, c6628c.f31330c);
        m32154O();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.VideoWidget.InterfaceC6498a
    /* JADX INFO: renamed from: a */
    public void mo31693a(String str, int i10) {
        if (this.f30367i0 == null) {
            C6627b c6627b = new C6627b(this.f30350a.m31773f(), this.f30383q0.f30060g == 1);
            this.f30367i0 = c6627b;
            c6627b.m33311a(this);
        }
        this.f30367i0.m33310a(this.f30350a.m31769d(), str);
        C7411b.m39083r().m39087a("3.u.2.5", this.f30350a.m31781m() + "", i10 + "", null);
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6527c
    /* JADX INFO: renamed from: a */
    public void mo32105a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onUserOperate: " + z10);
        }
        m32208d(z10);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b
    /* JADX INFO: renamed from: a */
    public View mo31839a(Context context, int i10) {
        C6486e c6486e = this.f30373l0;
        if (c6486e != null) {
            return c6486e.m31823a(context, i10);
        }
        return null;
    }
}
