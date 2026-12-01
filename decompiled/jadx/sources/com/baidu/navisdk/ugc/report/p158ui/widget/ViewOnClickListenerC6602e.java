package com.baidu.navisdk.ugc.report.p158ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.SoftKeyboardStateHelper;
import com.baidu.navisdk.ugc.dialog.C6468b;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.dialog.DialogC6474h;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c;
import com.baidu.navisdk.ugc.quickinput.C6534a;
import com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView;
import com.baidu.navisdk.ugc.report.data.datarepository.C6562d;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i;
import com.baidu.navisdk.ugc.report.p158ui.innavi.sub.C6592c;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.ugc.video.C6628c;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.hjq.permissions.Permission;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6602e extends AbstractC6600c implements View.OnClickListener, C6628c.a, ViewOnClickListenerC6531c.e {

    /* JADX INFO: renamed from: A */
    private boolean f31226A;

    /* JADX INFO: renamed from: B */
    private DialogC6474h.i f31227B;

    /* JADX INFO: renamed from: C */
    private InterfaceC6526b f31228C;

    /* JADX INFO: renamed from: d */
    private Context f31232d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6572a f31233e;

    /* JADX INFO: renamed from: f */
    private boolean f31234f;

    /* JADX INFO: renamed from: g */
    private int f31235g;

    /* JADX INFO: renamed from: h */
    private AbstractC6575d.c f31236h;

    /* JADX INFO: renamed from: i */
    private int f31237i;

    /* JADX INFO: renamed from: j */
    private View f31238j;

    /* JADX INFO: renamed from: k */
    private View f31239k;

    /* JADX INFO: renamed from: w */
    private C6628c f31251w;

    /* JADX INFO: renamed from: x */
    private ViewOnClickListenerC6531c f31252x;

    /* JADX INFO: renamed from: y */
    private String f31253y;

    /* JADX INFO: renamed from: z */
    private boolean f31254z;

    /* JADX INFO: renamed from: l */
    private TextView f31240l = null;

    /* JADX INFO: renamed from: m */
    private EditText f31241m = null;

    /* JADX INFO: renamed from: n */
    private ImageView f31242n = null;

    /* JADX INFO: renamed from: o */
    private TextView f31243o = null;

    /* JADX INFO: renamed from: p */
    private View f31244p = null;

    /* JADX INFO: renamed from: q */
    private ImageView f31245q = null;

    /* JADX INFO: renamed from: r */
    private ImageView f31246r = null;

    /* JADX INFO: renamed from: s */
    private ImageView f31247s = null;

    /* JADX INFO: renamed from: t */
    private C6468b f31248t = null;

    /* JADX INFO: renamed from: u */
    private DialogC6474h f31249u = null;

    /* JADX INFO: renamed from: v */
    private boolean f31250v = false;

    /* JADX INFO: renamed from: D */
    private int f31229D = -1;

    /* JADX INFO: renamed from: E */
    TextWatcher f31230E = new a();

    /* JADX INFO: renamed from: F */
    private View.OnFocusChangeListener f31231F = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z10 = editable.length() > 40;
            if (ViewOnClickListenerC6602e.this.f31242n != null) {
                int length = editable.length();
                ViewOnClickListenerC6602e viewOnClickListenerC6602e = ViewOnClickListenerC6602e.this;
                if (length > 0) {
                    viewOnClickListenerC6602e.f31242n.setVisibility(0);
                    ViewOnClickListenerC6602e.this.f31242n.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_ugc_sub_info_fill_sounds_deleted_icon));
                } else {
                    if (viewOnClickListenerC6602e.f31254z) {
                        ViewOnClickListenerC6602e.this.f31242n.setVisibility(8);
                    }
                    ViewOnClickListenerC6602e.this.f31242n.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_ugc_sub_info_fill_sounds_icon));
                }
            }
            ViewOnClickListenerC6602e viewOnClickListenerC6602e2 = ViewOnClickListenerC6602e.this;
            if (!z10) {
                if (viewOnClickListenerC6602e2.f31236h != null) {
                    ViewOnClickListenerC6602e.this.f31236h.mo32909b(ViewOnClickListenerC6602e.this.f31241m.getText().toString());
                }
            } else {
                try {
                    ViewOnClickListenerC6602e.this.f31241m.setText(viewOnClickListenerC6602e2.f31241m.getText().toString().substring(0, 40));
                    ViewOnClickListenerC6602e.this.f31241m.setSelection(40);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                TipTool.onCreateToastDialog(ViewOnClickListenerC6602e.this.f31232d, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_content_max_length));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$b */
    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                return;
            }
            ViewOnClickListenerC6602e.this.m33192g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$c */
    public class c implements SoftKeyboardStateHelper.SoftKeyboardStateListener {
        public c() {
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardClosed() {
            ViewOnClickListenerC6602e.this.m33173j();
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardOpened(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$d */
    public class d implements QuickInputPromptView.InterfaceC6537b {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView.InterfaceC6537b
        /* JADX INFO: renamed from: a */
        public void mo32131a(String str, String str2) {
            if (ViewOnClickListenerC6602e.this.f31236h != null) {
                ViewOnClickListenerC6602e.this.f31236h.mo32908a(str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$e */
    public class e implements C7289s0.b {
        public e() {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            if (i10 == 3003) {
                if (z10) {
                    ViewOnClickListenerC6602e.this.m33151E();
                } else {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "没有麦克风权限，请打开后重试");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$g */
    public class g implements DialogC6474h.i {
        public g() {
        }

        @Override // com.baidu.navisdk.ugc.dialog.DialogC6474h.i
        /* JADX INFO: renamed from: a */
        public void mo31635a(int i10, String str, boolean z10) {
            if (z10) {
                ViewOnClickListenerC6602e viewOnClickListenerC6602e = ViewOnClickListenerC6602e.this;
                if (i10 >= 1) {
                    viewOnClickListenerC6602e.m33161c(i10);
                    if (ViewOnClickListenerC6602e.this.f31236h != null) {
                        ViewOnClickListenerC6602e.this.f31236h.mo32907a(str, i10);
                    }
                } else {
                    TipTool.onCreateToastDialog(viewOnClickListenerC6602e.f31232d, "录音时间过短");
                }
            }
            ViewOnClickListenerC6602e.this.m33177l();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$h */
    public class h implements DialogC6474h.h {
        public h() {
        }

        @Override // com.baidu.navisdk.ugc.dialog.DialogC6474h.h
        /* JADX INFO: renamed from: a */
        public boolean mo31634a() {
            return ViewOnClickListenerC6602e.this.f31226A;
        }
    }

    public ViewOnClickListenerC6602e(Activity activity, InterfaceC6572a interfaceC6572a, boolean z10, int i10, AbstractC6575d.c cVar, int i11) {
        this.f31254z = false;
        this.f31226A = false;
        this.f31232d = activity;
        this.f31233e = interfaceC6572a;
        this.f31234f = z10;
        this.f31235g = i10;
        this.f31236h = cVar;
        this.f31237i = i11;
        this.f31254z = m33183r();
        this.f31226A = false;
    }

    /* JADX INFO: renamed from: A */
    private void m33147A() {
        if (this.f31249u == null || !m33184s()) {
            return;
        }
        this.f31249u.m31632a(new h());
    }

    /* JADX INFO: renamed from: B */
    private void m33148B() {
        boolean z10;
        InterfaceC6572a interfaceC6572a;
        C6569a c6569aMo32860c = C6585i.f31050B;
        if (c6569aMo32860c == null && (interfaceC6572a = this.f31233e) != null) {
            c6569aMo32860c = interfaceC6572a.mo32860c();
        }
        if (c6569aMo32860c == null) {
            return;
        }
        boolean z11 = true;
        if (TextUtils.isEmpty(c6569aMo32860c.f30945h)) {
            z10 = false;
        } else {
            m33163c(c6569aMo32860c.f30945h);
            m33157a(c6569aMo32860c.f30945h);
            z10 = true;
        }
        if (TextUtils.isEmpty(c6569aMo32860c.f30946i)) {
            if (C6473g.m31595e().m31607d()) {
                m33180o();
                C6473g.m31595e().m31603a(this.f31228C);
            }
            z11 = false;
        } else {
            String str = c6569aMo32860c.f30946i;
            this.f31253y = str;
            try {
                m33158b(BitmapFactory.decodeFile(str));
                this.f31236h.mo32910b(c6569aMo32860c.f30946i, c6569aMo32860c.f30947j);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "UgcReportDetailInputAndPhotoViewstatusPackage.voicePath = " + c6569aMo32860c.f30951n + ", statusPackage.recordTime = " + c6569aMo32860c.f30931W);
        }
        if (TextUtils.isEmpty(c6569aMo32860c.f30951n)) {
            if (!z10 && m33185t()) {
                m33181p();
                DialogC6474h dialogC6474h = this.f31249u;
                if (dialogC6474h != null) {
                    dialogC6474h.m31633a(this.f31227B);
                }
                m33147A();
            }
        } else if (z10) {
            this.f31236h.mo32907a("", -1);
        } else {
            m33161c(c6569aMo32860c.f30931W);
            this.f31236h.mo32907a(c6569aMo32860c.f30951n, c6569aMo32860c.f30931W);
        }
        if (z11 || !c6569aMo32860c.m32839e()) {
            return;
        }
        m33154a(c6569aMo32860c.f30929U);
        m33162c(BitmapFactory.decodeFile(c6569aMo32860c.f30929U.f30193b));
        this.f31236h.mo32905a(c6569aMo32860c.f30929U);
    }

    /* JADX INFO: renamed from: C */
    private void m33149C() {
        C6473g.m31595e().m31596a();
        if (this.f31239k == null || this.f31240l == null || this.f31241m == null || this.f31232d == null) {
            return;
        }
        if (this.f31248t == null) {
            C6468b c6468b = new C6468b();
            this.f31248t = c6468b;
            c6468b.m31564c(this.f31239k);
            this.f31248t.m31562b(this.f31240l);
            this.f31248t.m31558a(this.f31240l);
            this.f31248t.m31556a((View) this.f31241m);
            this.f31248t.m31557a(this.f31241m);
            this.f31248t.m31555a(this.f31237i);
            this.f31248t.m31561b(1);
            this.f31248t.m31559a(new c());
            this.f31248t.f29879h.f30702e = new d();
            C6534a c6534a = this.f31248t.f29879h;
            c6534a.f30699b = this.f31235g;
            c6534a.f30704g = this.f31233e.mo32867o();
        }
        this.f31248t.f29879h.f30700c = true ^ this.f31234f;
        if (this.f31232d != null) {
            C6473g.m31595e().m31601a(m33178m(), this.f31248t);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("UgcModule", "UgcReportDetailInputAndPhotoView show input dialog context == null");
        }
    }

    /* JADX INFO: renamed from: D */
    private void m33150D() {
        TextView textView;
        if (this.f31243o == null || (textView = this.f31240l) == null || this.f31242n == null || this.f31241m == null) {
            return;
        }
        if (this.f31250v) {
            textView.setVisibility(0);
            this.f31241m.setVisibility(8);
        }
        this.f31250v = false;
        this.f31240l.setText("");
        this.f31241m.setText("");
        m33191z();
        m33190y();
        this.f31243o.setVisibility(8);
        if (this.f31254z) {
            this.f31242n.setVisibility(8);
        }
        this.f31242n.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_ugc_sub_info_fill_sounds_icon));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m33151E() {
        m33177l();
        this.f31249u = new DialogC6474h(m33178m(), 1);
        m33181p();
        this.f31249u.m31633a(this.f31227B);
        m33147A();
        this.f31249u.show();
    }

    /* JADX INFO: renamed from: b */
    private void m33159b(View view) {
        ImageView imageView;
        EditText editText;
        this.f31240l = (TextView) view.findViewById(C4662R.id.ugc_sub_info_fill_content_tv);
        this.f31241m = (EditText) view.findViewById(C4662R.id.ugc_sub_info_fill_content_et);
        this.f31242n = (ImageView) view.findViewById(C4662R.id.ugc_sub_info_fill_sounds_iv);
        this.f31243o = (TextView) view.findViewById(C4662R.id.ugc_sub_sounds_content_tv);
        ImageView imageView2 = (ImageView) view.findViewById(C4662R.id.ugc_sub_info_fill_photo_iv);
        this.f31246r = imageView2;
        imageView2.setVisibility(C4820j.m21710e() ? 0 : 8);
        this.f31244p = view.findViewById(C4662R.id.ugc_sub_photo_show_layout);
        this.f31245q = (ImageView) view.findViewById(C4662R.id.ugc_sub_photo_show_iv);
        this.f31247s = (ImageView) view.findViewById(C4662R.id.ugc_sub_photo_show_play_video_iv);
        this.f31241m.setHintTextColor(Color.parseColor("#999999"));
        this.f31240l.setHintTextColor(Color.parseColor("#999999"));
        if (this.f31240l != null && (editText = this.f31241m) != null) {
            editText.setVisibility(8);
            this.f31240l.setVisibility(0);
        }
        m33190y();
        m33191z();
        if (!this.f31254z || (imageView = this.f31242n) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: h */
    private void m33170h() {
        m33150D();
        this.f31236h.mo32907a("", -1);
    }

    /* JADX INFO: renamed from: i */
    private void m33171i() {
        ImageView imageView;
        if (this.f31244p != null && this.f31246r != null && (imageView = this.f31245q) != null) {
            imageView.setImageDrawable(null);
            this.f31244p.setVisibility(8);
            this.f31246r.setVisibility(0);
            this.f31247s.setVisibility(8);
        }
        AbstractC6575d.c cVar = this.f31236h;
        if (cVar != null) {
            cVar.mo32905a((C6495e.b) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m33173j() {
        m33192g();
        C6473g.m31595e().m31596a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m33175k() {
        C6473g.m31595e().m31606c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m33177l() {
        DialogC6474h dialogC6474h = this.f31249u;
        if (dialogC6474h == null || !dialogC6474h.isShowing()) {
            return;
        }
        this.f31249u.dismiss();
        this.f31249u = null;
    }

    /* JADX INFO: renamed from: m */
    private Activity m33178m() {
        Context context = this.f31232d;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private void m33179n() {
        ImageView imageView = this.f31246r;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f31242n;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        TextView textView = this.f31240l;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        EditText editText = this.f31241m;
        if (editText != null) {
            editText.setOnFocusChangeListener(this.f31231F);
            this.f31241m.addTextChangedListener(this.f31230E);
        }
        ImageView imageView3 = this.f31245q;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m33180o() {
        if (this.f31228C == null) {
            this.f31228C = new f();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m33181p() {
        this.f31227B = new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m33182q() {
        InterfaceC6572a interfaceC6572a = this.f31233e;
        if (interfaceC6572a == null) {
            return false;
        }
        int iMo32862e = interfaceC6572a.mo32862e();
        return iMo32862e == 3 || iMo32862e == 2;
    }

    /* JADX INFO: renamed from: r */
    private boolean m33183r() {
        return true;
    }

    /* JADX INFO: renamed from: s */
    private boolean m33184s() {
        InterfaceC6572a interfaceC6572a = this.f31233e;
        return interfaceC6572a != null && interfaceC6572a.mo32862e() == 2;
    }

    /* JADX INFO: renamed from: t */
    private boolean m33185t() {
        DialogC6474h dialogC6474hM31610a = DialogC6474h.m31610a();
        this.f31249u = dialogC6474hM31610a;
        return dialogC6474hM31610a != null && dialogC6474hM31610a.isShowing();
    }

    /* JADX INFO: renamed from: u */
    private void m33186u() {
        if (this.f31233e == null) {
            return;
        }
        m33180o();
        if (this.f31233e instanceof C6592c) {
            if (this.f31234f) {
                C6473g.m31595e().m31598a(m33178m(), 17, this.f31228C, 1);
            } else {
                m33154a((C6495e.b) null);
                C6473g.m31595e().m31599a(m33178m(), BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, this.f31228C, this.f31251w, 1);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m33187v() {
        if (C7287r0.m38267a(this.f31232d, Permission.RECORD_AUDIO)) {
            m33151E();
        } else {
            C7289s0.m38274b().m38276a(3003, new e());
        }
    }

    /* JADX INFO: renamed from: w */
    private void m33188w() {
        if (this.f31252x == null) {
            this.f31252x = new ViewOnClickListenerC6531c(this);
        }
        this.f31252x.m32552a(m33178m(), this.f31253y, 1);
    }

    /* JADX INFO: renamed from: x */
    private void m33189x() {
        C6628c c6628c = this.f31251w;
        if (c6628c != null) {
            c6628c.m33318a(m33178m());
        }
    }

    /* JADX INFO: renamed from: y */
    private void m33190y() {
        if (this.f31241m != null) {
            if (!C6562d.m32736h().m32739a(this.f31235g)) {
                this.f31241m.setHint("以上选项说不清，可以在这里吐槽...");
            } else {
                if (this.f31235g != 15) {
                    this.f31241m.setHint("以上选项说不清，可以在这里吐槽...");
                    return;
                }
                if (this.f31237i == 1) {
                    this.f31241m.setRawInputType(2);
                }
                this.f31241m.setHint("请输入其他速度或描述...");
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m33191z() {
        if (this.f31240l != null) {
            if (!C6562d.m32736h().m32739a(this.f31235g)) {
                this.f31240l.setHint("以上选项说不清，可以在这里吐槽...");
                return;
            }
            int i10 = this.f31235g;
            TextView textView = this.f31240l;
            if (i10 == 15) {
                textView.setHint("请输入其他速度或描述...");
            } else {
                textView.setHint("以上选项说不清，可以在这里吐槽...");
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public void mo33103a(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "onActivityResult: " + i10 + SystemInfoUtil.COMMA + i11);
        }
        C6628c c6628c = this.f31251w;
        if (c6628c != null && c6628c.m33321a(i10)) {
            this.f31251w.m33322b(i11, intent);
        } else if (C6473g.m31595e().m31604a(i10)) {
            C6473g.m31595e().m31597a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: c */
    public void mo33108c() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_UgcReport", "ugc report details input onDestroy");
        }
        this.f31226A = true;
        m33175k();
        m33177l();
        m33173j();
        Activity activityM33178m = m33178m();
        if (this.f31229D != -1 && activityM33178m != null && activityM33178m.getWindow() != null) {
            activityM33178m.getWindow().setSoftInputMode(this.f31229D);
            this.f31229D = -1;
        }
        ImageView imageView = this.f31245q;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        C6628c c6628c = this.f31251w;
        if (c6628c != null) {
            c6628c.m33317a();
            this.f31251w = null;
        } else if (m33184s()) {
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "UgcReportDetailInputAndPhotoView naving onDestroy focus resumeVoiceTTSOutput");
            }
            TTSPlayerControl.resumeVoiceTTSOutput();
            C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
        }
        ViewOnClickListenerC6531c viewOnClickListenerC6531c = this.f31252x;
        if (viewOnClickListenerC6531c != null) {
            viewOnClickListenerC6531c.m32556c();
            this.f31252x = null;
        }
        this.f31253y = null;
        EditText editText = this.f31241m;
        if (editText != null) {
            editText.removeTextChangedListener(this.f31230E);
        }
        this.f31227B = null;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6600c
    /* JADX INFO: renamed from: d */
    public int mo33131d() {
        return this.f31237i == 1 ? C4662R.layout.nsdk_layout_ugc_report_sub_detail_input_and_photo_view : C4662R.layout.nsdk_layout_ugc_report_sub_detail_input_and_photo_view_land;
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: e */
    public void mo32109e() {
        m33175k();
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: f */
    public void mo32111f() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_UgcReport", "onDeleteVideo");
        }
        m33171i();
        AbstractC6575d.c cVar = this.f31236h;
        if (cVar != null) {
            cVar.mo32905a((C6495e.b) null);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m33192g() {
        InputMethodManager inputMethodManager;
        if (this.f31241m == null || (inputMethodManager = (InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method")) == null || !inputMethodManager.isActive(this.f31241m)) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f31241m.getWindowToken(), 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        TextView textView;
        EditText editText;
        int id2 = view.getId();
        if (id2 == C4662R.id.ugc_sub_info_fill_photo_iv) {
            m33173j();
            m33186u();
            return;
        }
        if (id2 == C4662R.id.ugc_sub_photo_show_iv) {
            ImageView imageView = this.f31247s;
            if (imageView == null || imageView.getVisibility() != 0) {
                m33188w();
                return;
            } else {
                m33189x();
                return;
            }
        }
        if (id2 != C4662R.id.ugc_sub_info_fill_sounds_iv) {
            if (id2 == C4662R.id.ugc_sub_info_fill_content_tv) {
                m33149C();
                return;
            }
            return;
        }
        TextView textView2 = this.f31243o;
        if (textView2 == null || textView2.getVisibility() != 8 || (textView = this.f31240l) == null || !TextUtils.isEmpty(textView.getText()) || (editText = this.f31241m) == null || !TextUtils.isEmpty(editText.getText())) {
            m33170h();
        } else {
            m33173j();
            m33187v();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.e$f */
    public class f implements InterfaceC6526b {
        public f() {
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32129a(C7265g0.a aVar) {
            if (aVar == null) {
                return;
            }
            ViewOnClickListenerC6602e.this.m33158b(aVar.f34715b);
            ViewOnClickListenerC6602e.this.m33175k();
            ViewOnClickListenerC6602e.this.f31253y = aVar.f34714a;
            ViewOnClickListenerC6602e.this.f31236h.mo32910b(aVar.f34714a, C6516d.m32357a(ViewOnClickListenerC6602e.this.m33182q()));
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32130a(String str) {
            ViewOnClickListenerC6602e.this.m33175k();
            ViewOnClickListenerC6602e.this.f31253y = null;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6600c
    /* JADX INFO: renamed from: a */
    public void mo33130a(View view) {
        this.f31238j = view;
        this.f31239k = view.findViewById(C4662R.id.ugc_sub_input_and_photo);
        Activity activityM33178m = m33178m();
        Window window = activityM33178m != null ? activityM33178m.getWindow() : null;
        if (window != null) {
            this.f31229D = window.getAttributes().softInputMode;
            window.setSoftInputMode(48);
        } else {
            EnumC7268i.UGC.m38122e("UgcModule", "UgcReportDetailInputAndPhotoView get window context is not activity");
        }
        m33159b(view);
        m33179n();
        mo33104a((Configuration) null);
    }

    /* JADX INFO: renamed from: a */
    private void m33157a(String str) {
        EditText editText;
        EditText editText2 = this.f31241m;
        if (editText2 != null) {
            editText2.setText(str);
        }
        AbstractC6575d.c cVar = this.f31236h;
        if (cVar == null || (editText = this.f31241m) == null) {
            return;
        }
        cVar.mo32909b(editText.getText().toString());
    }

    /* JADX INFO: renamed from: a */
    private void m33154a(C6495e.b bVar) {
        if (this.f31251w == null) {
            C6628c c6628c = new C6628c(m33184s());
            this.f31251w = c6628c;
            c6628c.m33320a(this);
        }
        if (bVar != null) {
            C6628c c6628c2 = this.f31251w;
            c6628c2.f31330c = bVar.f30194c;
            c6628c2.f31328a = bVar.f30192a;
            c6628c2.f31329b = bVar.f30193b;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public void mo33104a(Configuration configuration) {
        m33173j();
        m33148B();
        ViewOnClickListenerC6531c viewOnClickListenerC6531cM32550e = ViewOnClickListenerC6531c.m32550e();
        this.f31252x = viewOnClickListenerC6531cM32550e;
        if (viewOnClickListenerC6531cM32550e == null || !viewOnClickListenerC6531cM32550e.m32555b()) {
            return;
        }
        this.f31252x.m32554a(this, (InterfaceC6527c) null);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public boolean mo33105a(int i10) {
        C6628c c6628c = this.f31251w;
        return (c6628c != null && c6628c.m33321a(i10)) || C6473g.m31595e().m31604a(i10);
    }

    @Override // com.baidu.navisdk.ugc.video.C6628c.a
    /* JADX INFO: renamed from: a */
    public void mo32102a(Bitmap bitmap) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "onVideoRecordSuccess");
        }
        m33175k();
        m33162c(bitmap);
        if (this.f31236h != null) {
            C6495e.b bVar = new C6495e.b();
            C6628c c6628c = this.f31251w;
            bVar.f30192a = c6628c.f31328a;
            bVar.f30193b = c6628c.f31329b;
            bVar.f30194c = c6628c.f31330c;
            this.f31236h.mo32905a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m33161c(int i10) {
        TextView textView;
        if (this.f31243o == null || this.f31241m == null || this.f31242n == null || (textView = this.f31240l) == null) {
            return;
        }
        this.f31250v = true;
        textView.setVisibility(8);
        this.f31241m.setVisibility(8);
        this.f31243o.setVisibility(0);
        this.f31242n.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_ugc_sub_info_fill_sounds_deleted_icon));
        this.f31243o.setText(Html.fromHtml("语音描述  <font color=\"#3a86fd\"> " + i10 + " \""));
    }

    /* JADX INFO: renamed from: c */
    private void m33163c(String str) {
        TextView textView;
        TextView textView2 = this.f31240l;
        if (textView2 != null) {
            textView2.setText(str);
        }
        AbstractC6575d.c cVar = this.f31236h;
        if (cVar == null || (textView = this.f31240l) == null) {
            return;
        }
        cVar.mo32909b(textView.getText().toString());
    }

    /* JADX INFO: renamed from: c */
    private void m33162c(Bitmap bitmap) {
        if (bitmap != null) {
            this.f31244p.setVisibility(0);
            this.f31246r.setVisibility(8);
            this.f31245q.setImageBitmap(bitmap);
            this.f31247s.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m33158b(Bitmap bitmap) {
        View view = this.f31244p;
        if (view == null || this.f31245q == null || this.f31246r == null || bitmap == null) {
            return;
        }
        view.setVisibility(0);
        this.f31246r.setVisibility(8);
        this.f31245q.setImageBitmap(bitmap);
        this.f31247s.setVisibility(8);
    }

    @Override // com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c.e
    /* JADX INFO: renamed from: b */
    public void mo30874b(String str) {
        View view = this.f31244p;
        if (view != null && this.f31246r != null) {
            view.setVisibility(8);
            this.f31246r.setVisibility(0);
            this.f31245q.setImageDrawable(null);
        }
        this.f31236h.mo32910b("", "");
        this.f31253y = null;
    }
}
