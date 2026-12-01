package com.baidu.navisdk.ugc.eventdetails.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4766n;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.RoundImageView;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.eventdetails.C6477a;
import com.baidu.navisdk.ugc.eventdetails.adapter.C6478a;
import com.baidu.navisdk.ugc.eventdetails.adapter.C6479b;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.navisdk.ugc.eventdetails.control.C6483b;
import com.baidu.navisdk.ugc.eventdetails.model.C6491a;
import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import com.baidu.navisdk.ugc.eventdetails.model.C6497g;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6504f extends AbstractViewOnClickListenerC6499a {

    /* JADX INFO: renamed from: Z0 */
    static final Long f30475Z0 = 3000L;

    /* JADX INFO: renamed from: A0 */
    private TextView f30476A0;

    /* JADX INFO: renamed from: B0 */
    private View f30477B0;

    /* JADX INFO: renamed from: C0 */
    private TextView f30478C0;

    /* JADX INFO: renamed from: D0 */
    private ImageView f30479D0;

    /* JADX INFO: renamed from: E0 */
    private TextView f30480E0;

    /* JADX INFO: renamed from: F0 */
    private BNRCEventDetailLabelsView f30481F0;

    /* JADX INFO: renamed from: G0 */
    private ImageView f30482G0;

    /* JADX INFO: renamed from: H0 */
    private Bitmap f30483H0;

    /* JADX INFO: renamed from: I0 */
    private View f30484I0;

    /* JADX INFO: renamed from: J0 */
    private RecyclerView f30485J0;

    /* JADX INFO: renamed from: K0 */
    private View f30486K0;

    /* JADX INFO: renamed from: L0 */
    private View f30487L0;

    /* JADX INFO: renamed from: M0 */
    private View f30488M0;

    /* JADX INFO: renamed from: N0 */
    private RoundImageView f30489N0;

    /* JADX INFO: renamed from: O0 */
    private View f30490O0;

    /* JADX INFO: renamed from: P0 */
    private TextView f30491P0;

    /* JADX INFO: renamed from: Q0 */
    private ImageView f30492Q0;

    /* JADX INFO: renamed from: R0 */
    private View f30493R0;

    /* JADX INFO: renamed from: S0 */
    private View f30494S0;

    /* JADX INFO: renamed from: T0 */
    private ProgressBar f30495T0;

    /* JADX INFO: renamed from: U0 */
    private n f30496U0;

    /* JADX INFO: renamed from: V0 */
    private Runnable f30497V0;

    /* JADX INFO: renamed from: W0 */
    private C6477a f30498W0;

    /* JADX INFO: renamed from: X0 */
    private InterfaceC6515c f30499X0;

    /* JADX INFO: renamed from: Y0 */
    private C4751a.a f30500Y0;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6504f.this.f30491P0 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(C6504f.this.f30491P0, "alpha", 1.0f, LlmConfig.TEMPERATURE_MIN);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.start();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6504f.this.f30492Q0 == null || C6504f.this.f30496U0 != n.TO_PAUSE) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(C6504f.this.f30492Q0, "alpha", 1.0f, LlmConfig.TEMPERATURE_MIN);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.start();
            C6504f c6504f = C6504f.this;
            n nVar = n.PLAYING;
            c6504f.f30496U0 = nVar;
            if (C6504f.this.f30498W0 != null) {
                C6504f.this.f30498W0.m31637a().postValue(nVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$d */
    public class d implements C4751a.a {
        public d() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4766n) {
                int i10 = ((C4766n) obj).f22449a;
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "network change event = " + i10);
                }
                if (i10 == 0) {
                    C6504f.this.m32246B();
                } else {
                    if (i10 == 2 || i10 == 3 || i10 != 1) {
                        return;
                    }
                    TipTool.onCreateToastDialog(C6504f.this.f30248b.m31769d(), "当前为非wifi网络，请注意流量");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$e */
    public class e implements C6478a.b {
        public e() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.adapter.C6478a.b
        /* JADX INFO: renamed from: a */
        public void mo31646a(C6497g c6497g) {
            C6504f.this.m32255a(true, c6497g.m32008a(), false);
            C7411b.m39083r().m39087a("8.0.1.2", C6504f.this.f30248b.m31771e().m31864c() + "", C6504f.this.f30248b.m31779k().f30125d0 + "", C6504f.this.f30248b.m31771e().f30060g + "");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$f */
    public class f implements C6478a.d {
        public f() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.adapter.C6478a.d
        /* JADX INFO: renamed from: a */
        public void mo31650a(String str, int i10) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C6504f.this.mo31693a(str, i10);
            C7411b.m39083r().m39087a("8.0.1.1354", C6504f.this.f30248b.m31771e().m31864c() + "", C6504f.this.f30248b.m31779k().f30125d0 + "", C6504f.this.f30248b.m31771e().f30060g + "");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$g */
    public class g implements C6479b.j {
        public g() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.adapter.C6479b.j
        /* JADX INFO: renamed from: a */
        public void mo31688a(boolean z10, String str, boolean z11) {
            C6504f.this.m32255a(z10, str, z11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6504f.this.m32271z();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$i */
    public class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f30509a;

        /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$i$a */
        public class a implements View.OnClickListener {

            /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$i$a$a, reason: collision with other inner class name */
            public class ViewOnClickListenerC21530a implements View.OnClickListener {
                public ViewOnClickListenerC21530a(a aVar) {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C6473g.m31595e().m31605b();
                }
            }

            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C6473g.m31595e().m31602a(C6504f.this.f30248b.m31769d(), C6504f.this.f30286u.getText().toString(), new ViewOnClickListenerC21530a(this));
            }
        }

        public i(int i10) {
            this.f30509a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int lineCount = C6504f.this.f30286u.getLineCount();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "count = " + lineCount + " maxline = " + this.f30509a);
            }
            int i10 = this.f30509a;
            if (lineCount < i10) {
                C6504f.this.f30486K0.setVisibility(8);
                return;
            }
            if (lineCount != i10) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "line more than max line ,strange !!!");
                    return;
                }
                return;
            }
            int ellipsisCount = C6504f.this.f30286u.getLayout().getEllipsisCount(this.f30509a - 1);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "ellipseCount = " + ellipsisCount);
            }
            C6504f c6504f = C6504f.this;
            if (ellipsisCount <= 0) {
                c6504f.f30486K0.setVisibility(8);
            } else {
                c6504f.f30486K0.setVisibility(0);
                C6504f.this.f30486K0.setOnClickListener(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6504f.this.m32255a(false, (String) null, false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$k */
    public class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f30513a;

        /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$k$a */
        public class a implements InterfaceC6527c {
            public a() {
            }

            @Override // com.baidu.navisdk.ugc.listener.InterfaceC6527c
            /* JADX INFO: renamed from: a */
            public void mo32105a(boolean z10) {
                C6504f.this.m32110e(z10);
            }
        }

        public k(String str) {
            this.f30513a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6504f c6504f = C6504f.this;
            if (c6504f.f30267k0 == null) {
                c6504f.f30267k0 = new ViewOnClickListenerC6531c(null);
                C6504f.this.f30267k0.m32553a(new a());
            }
            C6504f c6504f2 = C6504f.this;
            c6504f2.f30267k0.m32552a(c6504f2.f30248b.m31769d(), this.f30513a, 4);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$l */
    public class l implements InterfaceC1017b0<n> {
        public l() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n nVar) {
            if (nVar != n.PLAYING) {
                C6504f.this.m32251a(C6504f.f30475Z0.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$m */
    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6504f.this.f30493R0 != null) {
                C6504f.this.f30493R0.setVisibility(8);
            }
            if (C6504f.this.f30495T0 != null) {
                C6504f.this.f30495T0.setVisibility(0);
            }
            C6504f c6504f = C6504f.this;
            C6482a c6482a = c6504f.f30248b;
            if (c6482a != null) {
                c6482a.m31757a(c6504f.f30499X0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$n */
    public enum n {
        DEFAULT,
        PLAYING,
        TO_PAUSE,
        STOP
    }

    public C6504f(Context context, int i10, C6491a c6491a, C6482a c6482a) {
        super(context, i10, c6491a, c6482a);
        this.f30476A0 = null;
        this.f30481F0 = null;
        this.f30496U0 = n.DEFAULT;
        this.f30497V0 = null;
        this.f30498W0 = null;
    }

    /* JADX INFO: renamed from: A */
    private void m32245A() {
        m32267v();
        m32269x();
        View view = this.f30494S0;
        if (view != null) {
            view.setOnClickListener(new m());
        }
        C6482a c6482a = this.f30248b;
        if (c6482a != null) {
            c6482a.m31757a(this.f30499X0);
        }
        C4751a.m21395a().m21400a(this.f30500Y0, C4766n.class, new Class[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m32246B() {
        View view = this.f30493R0;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m32247C() {
        int i10 = this.f30248b.m31779k().f30110S;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "updateCommentBtnStatues: " + i10);
        }
        if (i10 != 2) {
            if (i10 == 3) {
                View view = this.f30227H;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.f30278q;
                if (view2 != null) {
                    view2.setVisibility(4);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.f30227H;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        TextView textView = this.f30228I;
        if (textView != null) {
            textView.setVisibility(0);
            this.f30228I.setOnClickListener(new h());
        }
        TextView textView2 = this.f30229J;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m32248D() {
        View view;
        if (this.f30282s != null) {
            if (TextUtils.isEmpty(this.f30248b.m31779k().m31898N())) {
                int iM31801a = C6483b.m31801a(this.f30281r0.m31864c());
                ImageView imageView = this.f30282s;
                if (iM31801a > 0) {
                    imageView.setImageResource(iM31801a);
                } else {
                    imageView.setVisibility(8);
                }
            } else {
                try {
                    this.f30282s.setVisibility(0);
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
            boolean zIsEmpty = TextUtils.isEmpty(strM31935f2);
            TextView textView2 = this.f30286u;
            if (zIsEmpty) {
                textView2.setVisibility(8);
                View view2 = this.f30272n;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                textView2.setText(strM31935f2);
            }
        }
        if (this.f30290w != null) {
            String strM31885A = this.f30248b.m31779k().m31885A();
            boolean zIsEmpty2 = TextUtils.isEmpty(strM31885A);
            TextView textView3 = this.f30290w;
            if (zIsEmpty2) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(strM31885A);
            }
        }
        TextView textView4 = this.f30280r;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        boolean zM31785q = this.f30248b.m31785q();
        ViewGroup viewGroup = this.f30226G;
        if (zM31785q) {
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view3 = this.f30227H;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            TextView textView5 = this.f30228I;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.f30229J;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
        } else if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (this.f30248b.m31787s()) {
            ViewGroup viewGroup2 = this.f30226G;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            View view4 = this.f30294y;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.f30221B;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            m32112f(true);
            m32112f(false);
        } else {
            View view6 = this.f30294y;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            View view7 = this.f30221B;
            if (view7 != null) {
                view7.setVisibility(8);
            }
        }
        if (this.f30288v != null) {
            if (TextUtils.isEmpty(this.f30248b.m31779k().m31971z())) {
                String strM31968w = this.f30248b.m31779k().m31968w();
                String strM31944j = this.f30248b.m31779k().m31944j();
                if (!TextUtils.isEmpty(strM31968w) && !TextUtils.isEmpty(strM31944j)) {
                    strM31968w = strM31968w + " · " + strM31944j;
                } else if (TextUtils.isEmpty(strM31968w)) {
                    strM31968w = !TextUtils.isEmpty(strM31944j) ? strM31944j : null;
                }
                boolean zIsEmpty3 = TextUtils.isEmpty(strM31968w);
                TextView textView7 = this.f30288v;
                if (zIsEmpty3) {
                    textView7.setVisibility(8);
                } else {
                    textView7.setText(strM31968w);
                }
            } else {
                this.f30288v.setText(this.f30248b.m31779k().m31971z());
            }
        }
        BNRCEventDetailLabelsView bNRCEventDetailLabelsView = this.f30481F0;
        if (bNRCEventDetailLabelsView != null) {
            bNRCEventDetailLabelsView.m32015a(this.f30248b.m31779k().m31957p());
        }
        C6493c.d dVar = new C6493c.d[]{new C6493c.d()}[0];
        dVar.f30155b = 2;
        dVar.f30154a = "百度地图大数据";
        if (dVar == null || TextUtils.isEmpty("百度地图大数据")) {
            View view8 = this.f30477B0;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        } else {
            TextView textView8 = this.f30478C0;
            if (textView8 != null) {
                textView8.setText(Html.fromHtml(dVar.f30154a));
            }
            if (this.f30479D0 != null) {
                int iM31987b = dVar.m31987b();
                ImageView imageView2 = this.f30479D0;
                if (iM31987b > 0) {
                    imageView2.setImageDrawable(C7080b.m37806f(iM31987b));
                } else {
                    imageView2.setVisibility(8);
                }
            }
        }
        View view9 = this.f30230K;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        String strM31969x = this.f30248b.m31779k().m31969x();
        if (this.f30489N0 != null && this.f30488M0 != null) {
            if (TextUtils.isEmpty(strM31969x)) {
                this.f30488M0.setVisibility(8);
            } else {
                ImageLoader.with(this.f30248b.m31773f()).load(strM31969x).into(this.f30489N0);
                this.f30488M0.setVisibility(0);
                this.f30489N0.setVisibility(0);
                this.f30489N0.setOnClickListener(new k(strM31969x));
            }
        }
        if (this.f30248b.m31787s() || (view = this.f30272n) == null) {
            return;
        }
        view.setVisibility(8);
    }

    /* JADX INFO: renamed from: E */
    private void m32249E() {
        View view = this.f30490O0;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.f30272n;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        RecyclerView recyclerView = this.f30485J0;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        if (this.f30248b.m31779k().m31902R()) {
            View view3 = this.f30477B0;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.f30230K;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32255a(boolean z10, String str, boolean z11) {
        if (this.f30482G0 == null) {
            return;
        }
        m32110e(z10);
        if (z10 && !TextUtils.isEmpty(str)) {
            ImageLoader.with(this.f30248b.m31773f()).load(str).placeHolder(C4662R.drawable.nsdk_rc_img_default_bg).into(this.f30482G0);
        }
        this.f30482G0.setVisibility(z10 ? 0 : 8);
        if (this.f30248b.m31779k() != null && this.f30248b.m31779k().m31964t() != null) {
            this.f30248b.m31779k().m31964t().m31978a(z10);
            this.f30248b.m31779k().m31964t().m31981b(z11);
            this.f30248b.m31779k().m31964t().m31976a(str);
        }
        if (z10) {
            this.f30482G0.setOnClickListener(new j());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m32257c(int i10) {
        TextView textView = this.f30286u;
        if (textView == null || this.f30486K0 == null) {
            return;
        }
        textView.post(new i(i10));
    }

    /* JADX INFO: renamed from: u */
    private void m32266u() {
        ViewGroup viewGroup = this.f30292x;
        if (viewGroup == null || viewGroup.getVisibility() == 8) {
            TextView textView = this.f30286u;
            if (textView != null) {
                textView.setMaxLines(8);
            }
            View view = this.f30486K0;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m32267v() {
        if (this.f30499X0 == null) {
            this.f30499X0 = new c();
        }
        if (this.f30500Y0 == null) {
            this.f30500Y0 = new d();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m32268w() {
        C6477a c6477a = (C6477a) new C1068z0((InterfaceC1018b1) this.f30248b.m31769d()).m5379a(C6477a.class);
        this.f30498W0 = c6477a;
        c6477a.m31638a(this.f30496U0);
        this.f30498W0.m31637a().observe((LifecycleOwner) this.f30248b.m31769d(), new l());
    }

    /* JADX INFO: renamed from: x */
    private void m32269x() {
        this.f30497V0 = new a();
        new b();
    }

    /* JADX INFO: renamed from: y */
    private boolean m32270y() {
        int i10 = this.f30281r0.f30059f;
        return (i10 == 10 || i10 == 14 || TextUtils.isEmpty(this.f30248b.m31779k().m31944j()) || TextUtils.isEmpty(this.f30248b.m31779k().m31968w())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m32271z() {
        C6482a c6482a = this.f30248b;
        if (c6482a != null) {
            C6491a c6491a = this.f30281r0;
            if (c6482a.m31762a(c6491a.f30071r, c6491a.f30072s, c6482a.m31779k().f30111T)) {
                this.f30248b.m31793y();
                View view = this.f30250c;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a, com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31847b() {
        C6491a c6491a = this.f30281r0;
        if (c6491a.f30064k == 3) {
            mo32118m();
            m32248D();
        } else if (c6491a.m31864c() == 108 && C4820j.m21710e()) {
            mo32118m();
            mo32124s();
            m32249E();
            m32245A();
            m32268w();
        } else {
            super.mo31847b();
        }
        m32266u();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: g */
    public void mo32113g(boolean z10) {
        super.mo32113g(z10);
        int i10 = z10 ? 1 : 2;
        C7411b.m39083r().m39087a("3.u.3", i10 + "", null, null);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: i */
    public void mo32114i() {
        super.mo32114i();
        this.f30482G0 = (ImageView) this.f30250c.findViewById(C4662R.id.img_full_screen_iv);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: j */
    public void mo32115j() {
        super.mo32115j();
        this.f30477B0 = this.f30276p.findViewById(C4662R.id.layout_pgc_source);
        this.f30478C0 = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_reporter_pgc_name);
        this.f30479D0 = (ImageView) this.f30276p.findViewById(C4662R.id.iv_event_reporter_pgc_icon);
        this.f30481F0 = (BNRCEventDetailLabelsView) this.f30276p.findViewById(C4662R.id.ugc_detail_labels_view);
        this.f30487L0 = this.f30276p.findViewById(C4662R.id.event_description_layout);
        this.f30480E0 = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_pgc_start_end_time);
        this.f30476A0 = (TextView) this.f30276p.findViewById(C4662R.id.tv_event_description_time);
        this.f30484I0 = this.f30276p.findViewById(C4662R.id.ugc_detail_close_icon);
        this.f30485J0 = (RecyclerView) this.f30276p.findViewById(C4662R.id.img_and_video);
        this.f30486K0 = this.f30276p.findViewById(C4662R.id.description_more);
        this.f30488M0 = this.f30276p.findViewById(C4662R.id.ugc_event_details_realistic_img_container);
        this.f30489N0 = (RoundImageView) this.f30276p.findViewById(C4662R.id.ugc_event_details_realistic_img);
        this.f30490O0 = this.f30276p.findViewById(C4662R.id.ugc_live_area);
        this.f30491P0 = (TextView) this.f30276p.findViewById(C4662R.id.video_info);
        this.f30492Q0 = (ImageView) this.f30276p.findViewById(C4662R.id.center_control_area);
        this.f30493R0 = this.f30276p.findViewById(C4662R.id.loading_failed_area);
        this.f30494S0 = this.f30276p.findViewById(C4662R.id.loading_failed_retry);
        this.f30495T0 = (ProgressBar) this.f30276p.findViewById(C4662R.id.ugc_live_loading);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: k */
    public int mo32116k() {
        return C4662R.layout.nsdk_layout_ugc_detail_outline;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: l */
    public void mo32117l() {
        super.mo32117l();
        this.f30264j.m31669a(new g());
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: m */
    public void mo32118m() {
        C6482a c6482a;
        super.mo32118m();
        TextView textView = this.f30280r;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C6482a c6482a2 = this.f30248b;
        if (c6482a2 != null) {
            View view = this.f30227H;
            if (view != null) {
                view.setVisibility(c6482a2.m31785q() ? 0 : 8);
            }
            TextView textView2 = this.f30229J;
            if (textView2 != null) {
                textView2.setVisibility(this.f30248b.m31785q() ? 0 : 8);
            }
        }
        View view2 = this.f30477B0;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view3 = this.f30484I0;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        RecyclerView recyclerView = this.f30485J0;
        if (recyclerView != null && (c6482a = this.f30248b) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(c6482a.m31773f(), 0, false));
            ArrayList arrayList = new ArrayList();
            ArrayList<C6497g> arrayListM31942i = this.f30248b.m31779k().m31942i();
            if (arrayListM31942i != null && arrayListM31942i.size() > 0) {
                arrayList.addAll(arrayListM31942i);
            }
            if (arrayList.size() == 0) {
                this.f30485J0.setVisibility(8);
            } else {
                C6478a c6478a = new C6478a(this.f30248b.m31773f(), arrayList);
                c6478a.m31644a(new e());
                c6478a.m31645a(new f());
                this.f30485J0.setAdapter(c6478a);
            }
        }
        m32247C();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: o */
    public boolean mo32120o() {
        ImageView imageView = this.f30482G0;
        if (imageView == null || !imageView.isShown()) {
            return false;
        }
        m32255a(false, (String) null, false);
        return true;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == C4662R.id.img_thumbnail) {
            m32255a(true, this.f30248b.m31779k().m31948l(), false);
            C7411b.m39083r().m39087a("3.u.2.4", this.f30248b.m31781m() + "", "1", null);
            return;
        }
        if (id2 == C4662R.id.view_avoid_congestion) {
            C7411b.m39083r().m39087a("3.u.2.3", "" + this.f30248b.m31781m(), "1", null);
            C6482a c6482a = this.f30248b;
            if (c6482a != null) {
                c6482a.m31792x();
                return;
            }
            return;
        }
        if (id2 == C4662R.id.ugc_detail_close_icon) {
            C6482a c6482a2 = this.f30248b;
            if (c6482a2 != null) {
                c6482a2.m31793y();
            }
            if (mo31849d() != null) {
                mo31849d().setVisibility(8);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a, com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onDestroy() {
        super.onDestroy();
        C7089k.m37849b(this.f30482G0);
        Bitmap bitmap = this.f30483H0;
        if (bitmap != null) {
            if (C4823k.f22765a) {
                bitmap.recycle();
            }
            this.f30483H0 = null;
        }
        if (this.f30499X0 != null) {
            this.f30499X0 = null;
        }
        if (this.f30500Y0 != null) {
            C4751a.m21395a().m21399a(this.f30500Y0);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a, com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onPause() {
        super.onPause();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a, com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onResume() {
        super.onResume();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: p */
    public boolean mo32121p() {
        ImageView imageView = this.f30482G0;
        if (imageView == null || !imageView.isShown()) {
            return false;
        }
        m32255a(false, (String) null, false);
        return true;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: s */
    public void mo32124s() {
        super.mo32124s();
        TextView textView = this.f30286u;
        m32257c(textView == null ? 0 : textView.getMaxLines());
        boolean zM32270y = m32270y();
        C6482a c6482a = this.f30248b;
        if (zM32270y) {
            String str = c6482a.m31779k().m31968w() + " · " + this.f30248b.m31779k().m31944j();
            TextView textView2 = this.f30288v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        } else {
            String strM31971z = c6482a.m31779k().m31971z();
            boolean zIsEmpty = TextUtils.isEmpty(strM31971z);
            TextView textView3 = this.f30288v;
            if (zIsEmpty) {
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else if (textView3 != null) {
                textView3.setText(strM31971z);
            }
        }
        if (this.f30248b.m31779k().m31902R()) {
            View view = this.f30477B0;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView4 = this.f30231L;
            if (textView4 != null) {
                textView4.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_enthusiastic_user));
            }
        } else {
            View view2 = this.f30230K;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.f30477B0;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            for (C6493c.d dVar : this.f30248b.m31779k().m31886B()) {
                if (dVar != null && !dVar.m31988c()) {
                    int i10 = dVar.f30155b;
                    if (i10 == 0 || i10 == 1) {
                        View view4 = this.f30230K;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        TextView textView5 = this.f30231L;
                        if (textView5 != null) {
                            textView5.setText(Html.fromHtml(dVar.f30154a));
                        }
                        ImageView imageView = this.f30232M;
                        if (imageView != null && dVar.f30155b == 1) {
                            imageView.setVisibility(0);
                            this.f30232M.setImageDrawable(C7080b.m37806f(dVar.m31987b()));
                        }
                        if (this.f30233N != null && !TextUtils.isEmpty(dVar.f30156c)) {
                            this.f30233N.setText(Html.fromHtml(dVar.f30156c));
                            this.f30233N.setVisibility(0);
                        }
                    } else if (i10 == 2) {
                        View view5 = this.f30477B0;
                        if (view5 != null) {
                            view5.setVisibility(0);
                        }
                        String str2 = dVar.f30154a;
                        if (!TextUtils.isEmpty(dVar.f30156c)) {
                            str2 = str2 + dVar.f30156c;
                        }
                        TextView textView6 = this.f30478C0;
                        if (textView6 != null) {
                            textView6.setText(Html.fromHtml(str2));
                        }
                        ImageView imageView2 = this.f30479D0;
                        if (imageView2 != null) {
                            imageView2.setImageDrawable(C7080b.m37806f(dVar.m31987b()));
                        }
                    }
                }
            }
        }
        BNRCEventDetailLabelsView bNRCEventDetailLabelsView = this.f30481F0;
        if (bNRCEventDetailLabelsView != null) {
            bNRCEventDetailLabelsView.m32015a(this.f30248b.m31779k().m31957p());
        }
        if (this.f30480E0 != null) {
            String strM31989a = this.f30248b.m31779k().m31887C() != null ? this.f30248b.m31779k().m31887C().m31989a() : null;
            boolean zIsEmpty2 = TextUtils.isEmpty(strM31989a);
            TextView textView7 = this.f30480E0;
            if (zIsEmpty2) {
                textView7.setVisibility(8);
            } else {
                textView7.setText(strM31989a);
                this.f30480E0.setVisibility(0);
            }
        }
        if (this.f30476A0 != null) {
            boolean zIsEmpty3 = TextUtils.isEmpty(this.f30248b.m31779k().m31889E());
            TextView textView8 = this.f30476A0;
            if (zIsEmpty3) {
                textView8.setVisibility(8);
            } else {
                textView8.setText(this.f30248b.m31779k().m31889E());
            }
        }
        if (this.f30487L0 != null) {
            if (this.f30248b.m31779k().m31887C() != null && TextUtils.isEmpty(this.f30248b.m31779k().m31887C().m31989a()) && TextUtils.isEmpty(this.f30248b.m31779k().m31889E())) {
                this.f30487L0.setVisibility(8);
            } else {
                this.f30487L0.setVisibility(0);
            }
        }
        TextView textView9 = this.f30286u;
        if (textView9 != null) {
            int visibility = textView9.getVisibility();
            View view6 = this.f30272n;
            if (visibility == 8) {
                view6.setVisibility(8);
            } else {
                view6.setVisibility(0);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a
    /* JADX INFO: renamed from: t */
    public void mo32125t() {
        super.mo32125t();
        if (this.f30248b.m31779k().m31964t().m31979a()) {
            m32255a(true, this.f30248b.m31779k().m31964t().m31982c(), this.f30248b.m31779k().m31964t().m31984e());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.f$c */
    public class c implements InterfaceC6515c {
        public c() {
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            String strOptString;
            C6482a c6482a = C6504f.this.f30248b;
            if (c6482a != null) {
                c6482a.m31760a(false);
            }
            C6493c c6493cM31779k = C6504f.this.f30248b.m31779k();
            if (c6493cM31779k != null) {
                if (jSONObject.has("video_url")) {
                    C6504f.this.f30248b.m31779k().f30117Z = jSONObject.optString("video_url");
                }
                if (jSONObject.has("camera_name")) {
                    C6504f.this.f30248b.m31779k().f30119a0 = jSONObject.optString("camera_name");
                }
            }
            if (c6493cM31779k == null || c6493cM31779k.f30117Z == null) {
                jSONObject.optString("video_url");
            }
            if (c6493cM31779k == null || (strOptString = c6493cM31779k.f30119a0) == null) {
                strOptString = jSONObject.optString("camera_name");
            }
            if (C6504f.this.f30491P0 != null) {
                C6504f.this.f30491P0.setText(strOptString);
                C6504f.this.m32251a(C6504f.f30475Z0.longValue());
            }
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            C6482a c6482a = C6504f.this.f30248b;
            if (c6482a != null) {
                c6482a.m31760a(false);
            }
            C6504f.this.m32246B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32251a(long j10) {
        TextView textView = this.f30491P0;
        if (textView != null) {
            textView.setVisibility(0);
            this.f30491P0.setAlpha(1.0f);
            this.f30491P0.removeCallbacks(this.f30497V0);
            this.f30491P0.postDelayed(this.f30497V0, j10);
        }
    }
}
