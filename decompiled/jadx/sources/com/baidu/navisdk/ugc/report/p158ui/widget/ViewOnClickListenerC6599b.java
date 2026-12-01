package com.baidu.navisdk.ugc.report.p158ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.SoftKeyboardStateHelper;
import com.baidu.navisdk.ugc.dialog.C6468b;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.module.C6528a;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6530b;
import com.baidu.navisdk.ugc.pictures.show.UgcInputShowPicLayout;
import com.baidu.navisdk.ugc.quickinput.C6534a;
import com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.b */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6599b extends AbstractC6600c implements View.OnClickListener, ViewOnClickListenerC6530b.e, UgcInputShowPicLayout.InterfaceC6533a {

    /* JADX INFO: renamed from: d */
    private Context f31177d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6572a f31178e;

    /* JADX INFO: renamed from: f */
    private int f31179f;

    /* JADX INFO: renamed from: g */
    private AbstractC6575d.c f31180g;

    /* JADX INFO: renamed from: h */
    private int f31181h;

    /* JADX INFO: renamed from: i */
    private View f31182i;

    /* JADX INFO: renamed from: j */
    private View f31183j;

    /* JADX INFO: renamed from: o */
    private UgcInputShowPicLayout f31188o;

    /* JADX INFO: renamed from: p */
    private C6528a f31189p;

    /* JADX INFO: renamed from: q */
    private ViewOnClickListenerC6530b f31190q;

    /* JADX INFO: renamed from: k */
    private TextView f31184k = null;

    /* JADX INFO: renamed from: l */
    private EditText f31185l = null;

    /* JADX INFO: renamed from: m */
    private View f31186m = null;

    /* JADX INFO: renamed from: n */
    private C6468b f31187n = null;

    /* JADX INFO: renamed from: r */
    private int f31191r = -1;

    /* JADX INFO: renamed from: s */
    TextWatcher f31192s = new a();

    /* JADX INFO: renamed from: t */
    private View.OnFocusChangeListener f31193t = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.b$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z10 = editable.length() > 40;
            if (ViewOnClickListenerC6599b.this.f31186m != null) {
                int length = editable.length();
                ViewOnClickListenerC6599b viewOnClickListenerC6599b = ViewOnClickListenerC6599b.this;
                if (length > 0) {
                    viewOnClickListenerC6599b.f31186m.setVisibility(0);
                } else {
                    viewOnClickListenerC6599b.f31186m.setVisibility(8);
                }
            }
            ViewOnClickListenerC6599b viewOnClickListenerC6599b2 = ViewOnClickListenerC6599b.this;
            if (!z10) {
                if (viewOnClickListenerC6599b2.f31180g != null) {
                    ViewOnClickListenerC6599b.this.f31180g.mo32909b(ViewOnClickListenerC6599b.this.f31185l.getText().toString());
                }
            } else {
                try {
                    ViewOnClickListenerC6599b.this.f31185l.setText(viewOnClickListenerC6599b2.f31185l.getText().toString().substring(0, 40));
                    ViewOnClickListenerC6599b.this.f31185l.setSelection(40);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                TipTool.onCreateToastDialog(ViewOnClickListenerC6599b.this.f31177d, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_content_max_length));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.b$b */
    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                return;
            }
            ViewOnClickListenerC6599b.this.m33132g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.b$c */
    public class c implements SoftKeyboardStateHelper.SoftKeyboardStateListener {
        public c() {
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardClosed() {
            ViewOnClickListenerC6599b.this.m33121i();
        }

        @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
        public void onSoftKeyboardOpened(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.b$d */
    public class d implements QuickInputPromptView.InterfaceC6537b {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView.InterfaceC6537b
        /* JADX INFO: renamed from: a */
        public void mo32131a(String str, String str2) {
            if (ViewOnClickListenerC6599b.this.f31180g != null) {
                ViewOnClickListenerC6599b.this.f31180g.mo32908a(str, str2);
            }
        }
    }

    public ViewOnClickListenerC6599b(Activity activity, InterfaceC6572a interfaceC6572a, boolean z10, int i10, AbstractC6575d.c cVar, int i11) {
        this.f31177d = activity;
        this.f31178e = interfaceC6572a;
        this.f31179f = i10;
        this.f31180g = cVar;
        this.f31181h = i11;
    }

    /* JADX INFO: renamed from: b */
    private void m33113b(View view) {
        EditText editText;
        this.f31188o = (UgcInputShowPicLayout) view.findViewById(C4662R.id.truck_input_show_pic_layout);
        this.f31183j = view.findViewById(C4662R.id.truck_ugc_input_layout);
        this.f31184k = (TextView) view.findViewById(C4662R.id.ugc_sub_info_fill_content_tv);
        this.f31185l = (EditText) view.findViewById(C4662R.id.ugc_sub_info_fill_content_et);
        this.f31186m = view.findViewById(C4662R.id.truck_ugc_delete_btn);
        this.f31185l.setHintTextColor(Color.parseColor("#999999"));
        this.f31184k.setHintTextColor(Color.parseColor("#999999"));
        if (this.f31184k != null && (editText = this.f31185l) != null) {
            editText.setVisibility(8);
            this.f31184k.setVisibility(0);
        }
        m33127o();
        int measuredWidth = this.f31182i.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = ScreenUtil.getInstance().getWidthPixels();
        }
        boolean zM21713h = C4820j.m21713h();
        UgcInputShowPicLayout ugcInputShowPicLayout = this.f31188o;
        if (zM21713h) {
            ugcInputShowPicLayout.setVisibility(8);
            return;
        }
        ugcInputShowPicLayout.setVisibility(0);
        this.f31188o.m32559b(measuredWidth);
        this.f31188o.setListener(this);
        this.f31188o.m32567b();
    }

    /* JADX INFO: renamed from: h */
    private void m33120h() {
        this.f31184k.setText("");
        this.f31185l.setText("");
        m33127o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m33121i() {
        m33132g();
        C6473g.m31595e().m31596a();
    }

    /* JADX INFO: renamed from: j */
    private void m33122j() {
        C6473g.m31595e().m31606c();
    }

    /* JADX INFO: renamed from: k */
    private Activity m33123k() {
        Context context = this.f31177d;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private void m33124l() {
        TextView textView = this.f31184k;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        EditText editText = this.f31185l;
        if (editText != null) {
            editText.setOnFocusChangeListener(this.f31193t);
            this.f31185l.addTextChangedListener(this.f31192s);
        }
        View view = this.f31186m;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public boolean m33125m() {
        InterfaceC6572a interfaceC6572a = this.f31178e;
        if (interfaceC6572a == null) {
            return false;
        }
        int iMo32862e = interfaceC6572a.mo32862e();
        return iMo32862e == 3 || iMo32862e == 2;
    }

    /* JADX INFO: renamed from: n */
    private boolean m33126n() {
        InterfaceC6572a interfaceC6572a = this.f31178e;
        return interfaceC6572a != null && interfaceC6572a.mo32862e() == 2;
    }

    /* JADX INFO: renamed from: o */
    private void m33127o() {
        EditText editText = this.f31185l;
        if (editText != null) {
            editText.setHint("点击输入详情");
        }
        TextView textView = this.f31184k;
        if (textView != null) {
            textView.setHint("点击输入详情");
        }
    }

    /* JADX INFO: renamed from: p */
    private void m33128p() {
        InterfaceC6572a interfaceC6572a;
        C6569a c6569aMo32860c = C6585i.f31050B;
        if (c6569aMo32860c == null && (interfaceC6572a = this.f31178e) != null) {
            c6569aMo32860c = interfaceC6572a.mo32860c();
        }
        if (c6569aMo32860c == null) {
            return;
        }
        if (!TextUtils.isEmpty(c6569aMo32860c.f30945h)) {
            m33115c(c6569aMo32860c.f30945h);
        }
        ArrayList<String> arrayListM32837c = c6569aMo32860c.m32837c();
        if (arrayListM32837c != null && !arrayListM32837c.isEmpty()) {
            UgcInputShowPicLayout ugcInputShowPicLayout = this.f31188o;
            if (ugcInputShowPicLayout != null) {
                ugcInputShowPicLayout.m32566a(arrayListM32837c);
            }
            if (this.f31180g != null) {
                Iterator<String> it = arrayListM32837c.iterator();
                while (it.hasNext()) {
                    this.f31180g.mo32911c(it.next(), c6569aMo32860c.f30947j);
                }
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportTruck", "showExistentData statusPackage.content = " + c6569aMo32860c.f30945h);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m33129q() {
        C6473g.m31595e().m31596a();
        if (this.f31183j == null || this.f31184k == null || this.f31185l == null || this.f31177d == null) {
            return;
        }
        if (this.f31187n == null) {
            C6468b c6468b = new C6468b();
            this.f31187n = c6468b;
            c6468b.m31564c(this.f31183j);
            this.f31187n.m31562b(this.f31184k);
            this.f31187n.m31558a(this.f31184k);
            this.f31187n.m31556a((View) this.f31185l);
            this.f31187n.m31557a(this.f31185l);
            this.f31187n.m31555a(this.f31181h);
            this.f31187n.m31561b(1);
            C6468b c6468b2 = this.f31187n;
            c6468b2.f29880i = C4662R.color.ugc_white_color;
            c6468b2.m31559a(new c());
            this.f31187n.f29879h.f30702e = new d();
            C6534a c6534a = this.f31187n.f29879h;
            c6534a.f30699b = this.f31179f;
            c6534a.f30704g = this.f31178e.mo32867o();
        }
        C6534a c6534a2 = this.f31187n.f29879h;
        c6534a2.f30700c = false;
        c6534a2.f30701d = false;
        if (this.f31177d != null) {
            C6473g.m31595e().m31601a(m33123k(), this.f31187n);
        } else {
            EnumC7268i.UGC.m38122e("UgcModule_UgcReportTruck", "UgcReportDetailInputAndPhotoView show input dialog context == null");
        }
    }

    @Override // com.baidu.navisdk.ugc.pictures.show.UgcInputShowPicLayout.InterfaceC6533a
    /* JADX INFO: renamed from: a */
    public void mo32569a(int i10, ArrayList<String> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onClickPic(), index = ");
            sb2.append(i10);
            sb2.append(" picPathList = ");
            sb2.append(arrayList == null ? "null" : Arrays.toString(arrayList.toArray()));
            enumC7268i.m38122e("UgcModule_UgcReportTruck", sb2.toString());
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m33112b(i10, arrayList);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: c */
    public void mo33108c() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportTruck", "ugc report details input onDestroy");
        }
        m33122j();
        m33121i();
        if (m33126n()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReportTruck", "UgcReportDetailInputAndPhotoView naving onDestroy focus resumeVoiceTTSOutput");
            }
            TTSPlayerControl.resumeVoiceTTSOutput();
            C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
        }
        Activity activityM33123k = m33123k();
        if (this.f31191r != -1 && activityM33123k != null && activityM33123k.getWindow() != null) {
            activityM33123k.getWindow().setSoftInputMode(this.f31191r);
            this.f31191r = -1;
        }
        EditText editText = this.f31185l;
        if (editText != null) {
            editText.removeTextChangedListener(this.f31192s);
        }
        C6528a c6528a = this.f31189p;
        if (c6528a != null) {
            c6528a.m32514a();
            this.f31189p = null;
        }
        UgcInputShowPicLayout ugcInputShowPicLayout = this.f31188o;
        if (ugcInputShowPicLayout != null) {
            ugcInputShowPicLayout.mo32558a();
            this.f31188o = null;
        }
        ViewOnClickListenerC6530b viewOnClickListenerC6530b = this.f31190q;
        if (viewOnClickListenerC6530b != null) {
            viewOnClickListenerC6530b.m32536b();
            this.f31190q = null;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6600c
    /* JADX INFO: renamed from: d */
    public int mo33131d() {
        return this.f31181h == 1 ? C4662R.layout.nsdk_layout_truck_ugc_report_input_and_photo_view : C4662R.layout.nsdk_layout_truck_ugc_report_input_and_photo_view_land;
    }

    /* JADX INFO: renamed from: g */
    public void m33132g() {
        InputMethodManager inputMethodManager;
        if (this.f31185l == null || (inputMethodManager = (InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method")) == null || !inputMethodManager.isActive(this.f31185l)) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f31185l.getWindowToken(), 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.ugc_sub_info_fill_content_tv) {
            m33129q();
        } else if (id2 == C4662R.id.truck_ugc_delete_btn) {
            m33120h();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6600c
    /* JADX INFO: renamed from: a */
    public void mo33130a(View view) {
        this.f31182i = view;
        Activity activityM33123k = m33123k();
        Window window = activityM33123k != null ? activityM33123k.getWindow() : null;
        if (window != null) {
            this.f31191r = window.getAttributes().softInputMode;
            window.setSoftInputMode(48);
        } else {
            EnumC7268i.UGC.m38122e("UgcModule", "UgcReportDetailInputAndPhotoView get window context is not activity");
        }
        m33113b(view);
        m33124l();
        mo33104a((Configuration) null);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public void mo33104a(Configuration configuration) {
        m33121i();
        m33128p();
        ViewOnClickListenerC6530b viewOnClickListenerC6530bM32531d = ViewOnClickListenerC6530b.m32531d();
        this.f31190q = viewOnClickListenerC6530bM32531d;
        if (viewOnClickListenerC6530bM32531d == null || !viewOnClickListenerC6530bM32531d.m32535a()) {
            return;
        }
        this.f31190q.m32534a(this, (InterfaceC6527c) null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.b$e */
    public class e implements InterfaceC6526b {
        public e() {
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32129a(C7265g0.a aVar) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReportTruck", "onClickPhotograph(), mPicProcessResInfo = " + aVar);
            }
            if (ViewOnClickListenerC6599b.this.f31188o != null) {
                ViewOnClickListenerC6599b.this.f31188o.m32564a(aVar.f34714a);
            }
            if (ViewOnClickListenerC6599b.this.f31180g != null) {
                ViewOnClickListenerC6599b.this.f31180g.mo32911c(aVar.f34714a, C6516d.m32357a(ViewOnClickListenerC6599b.this.m33125m()));
            }
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32130a(String str) {
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public void mo33103a(int i10, int i11, Intent intent) {
        C6528a c6528a = this.f31189p;
        if (c6528a == null || !c6528a.m32517a(i10)) {
            return;
        }
        this.f31189p.m32515a(i10, i11, intent, m33123k());
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public boolean mo33105a(int i10) {
        C6528a c6528a = this.f31189p;
        return c6528a != null && c6528a.m32517a(i10);
    }

    @Override // com.baidu.navisdk.ugc.pictures.show.UgcInputShowPicLayout.InterfaceC6533a
    /* JADX INFO: renamed from: a */
    public void mo32568a() {
        if (this.f31189p == null) {
            this.f31189p = new C6528a(new e());
        }
        this.f31189p.m32516a(m33123k());
    }

    /* JADX INFO: renamed from: a */
    private void m33110a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportTruck", "deletePhoto: " + str);
        }
        AbstractC6575d.c cVar = this.f31180g;
        if (cVar != null) {
            cVar.mo32906a(str);
        }
        try {
            C7294v.m38312a(str);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6530b.e
    /* JADX INFO: renamed from: a */
    public void mo32537a(String str, int i10) {
        UgcInputShowPicLayout ugcInputShowPicLayout = this.f31188o;
        if (ugcInputShowPicLayout != null) {
            ugcInputShowPicLayout.m32565a(str, i10);
            m33110a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m33115c(String str) {
        TextView textView = this.f31184k;
        if (textView != null) {
            textView.setText(str);
        }
        EditText editText = this.f31185l;
        if (editText != null) {
            editText.setText(str);
        }
        AbstractC6575d.c cVar = this.f31180g;
        if (cVar != null) {
            cVar.mo32909b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m33112b(int i10, ArrayList<String> arrayList) {
        if (this.f31190q == null) {
            this.f31190q = new ViewOnClickListenerC6530b();
        }
        this.f31190q.m32534a(this, (InterfaceC6527c) null);
        this.f31190q.m32533a(m33123k(), arrayList, 1, i10, true);
    }
}
