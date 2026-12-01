package com.baidu.navisdk.pronavi.jmode.p144ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5040b;
import com.baidu.navisdk.network.C5393a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNSetNameListView;
import com.baidu.navisdk.ugc.dialog.DialogC6472f;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.a */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC5717a extends DialogC6472f {

    /* JADX INFO: renamed from: c */
    private final Context f27559c;

    /* JADX INFO: renamed from: d */
    private final View f27560d;

    /* JADX INFO: renamed from: e */
    private final TextView f27561e;

    /* JADX INFO: renamed from: f */
    private final BNSetNameListView f27562f;

    /* JADX INFO: renamed from: g */
    private final ImageView f27563g;

    /* JADX INFO: renamed from: h */
    private final Button f27564h;

    /* JADX INFO: renamed from: i */
    private final ProgressBar f27565i;

    /* JADX INFO: renamed from: j */
    private final InputMethodManager f27566j;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.a$a */
    public static final class a implements BNSetNameListView.LabelClickCallback {
        public a() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNSetNameListView.LabelClickCallback
        public void onClick() {
            C7411b.m39083r().m39087a("20.0.1.1389", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, DialogC5717a.this.m27909c().getName(), "1");
            C7411b.m39083r().mo21702a("31.0.1.1605", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.a$c */
    public static final class c implements C5393a.a {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f27569b;

        public c(String str) {
            this.f27569b = str;
        }

        @Override // com.baidu.navisdk.network.C5393a.a
        /* JADX INFO: renamed from: a */
        public void mo25943a() {
            DialogC5717a.this.m27908b().setVisibility(8);
            TipTool.onCreateToastDialog(DialogC5717a.this.m27906a(), "网络状况不佳，请稍后重试", true);
        }

        @Override // com.baidu.navisdk.network.C5393a.a
        /* JADX INFO: renamed from: b */
        public void mo25944b() {
            DialogC5717a.this.m27908b().setVisibility(8);
            C7269i0.m38129a(DialogC5717a.this.m27906a()).m38143b(SettingParams.Key.J_MODE_NAME, this.f27569b);
            BNRouteGuider.getInstance().setJMode(true, true, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
            C7411b.m39083r().m39087a("31.0.16.1614", "1", "1", BNSettingManager.getJCall());
            DialogC5717a.this.dismiss();
        }

        @Override // com.baidu.navisdk.network.C5393a.a
        /* JADX INFO: renamed from: c */
        public void mo25945c() {
            DialogC5717a.this.m27908b().setVisibility(8);
            TipTool.onCreateToastDialog(DialogC5717a.this.m27906a(), "昵称不合适，换一个试试吧", true);
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC5717a(Context context) {
        super(context, C4662R.style.BNDialog);
        context.getClass();
        this.f27559c = context;
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_set_name_dialog, (ViewGroup) null);
        viewInflate.getClass();
        this.f27560d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C4662R.id.my_name);
        viewFindViewById.getClass();
        this.f27561e = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C4662R.id.set_name_list_view);
        viewFindViewById2.getClass();
        BNSetNameListView bNSetNameListView = (BNSetNameListView) viewFindViewById2;
        this.f27562f = bNSetNameListView;
        View viewFindViewById3 = viewInflate.findViewById(C4662R.id.set_name_close_icon);
        viewFindViewById3.getClass();
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f27563g = imageView;
        View viewFindViewById4 = viewInflate.findViewById(C4662R.id.submit_name);
        viewFindViewById4.getClass();
        Button button = (Button) viewFindViewById4;
        this.f27564h = button;
        View viewFindViewById5 = viewInflate.findViewById(C4662R.id.set_name_loading);
        viewFindViewById5.getClass();
        this.f27565i = (ProgressBar) viewFindViewById5;
        Object systemService = getContext().getSystemService("input_method");
        if (systemService == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            throw null;
        }
        this.f27566j = (InputMethodManager) systemService;
        setContentView(viewInflate);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        Window window2 = getWindow();
        WindowManager.LayoutParams attributes = window2 != null ? window2.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        m27902e();
        bNSetNameListView.setData(C5040b.f24066g.m23159a().m23153a(), new a());
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5717a.m27897a(this.f27570a, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5717a.m27899b(this.f27586a, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5717a.m27900c(this.f27587a, view);
            }
        });
        C4338e.m19198E().m19233a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27899b(DialogC5717a dialogC5717a, View view) {
        dialogC5717a.getClass();
        String name = dialogC5717a.f27562f.getName();
        C7411b.m39083r().m39087a("20.0.1.1389", "0", name, "1");
        C7411b.m39083r().mo21702a("31.0.1.1605", "3");
        if (!TextUtils.isEmpty(name)) {
            dialogC5717a.m27910d();
            return;
        }
        C7269i0.m38129a(dialogC5717a.f27559c).m38143b(SettingParams.Key.J_MODE_NAME, name);
        BNRouteGuider.getInstance().setJMode(true, true, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
        C7411b.m39083r().m39087a("31.0.16.1614", "1", "1", BNSettingManager.getJCall());
        dialogC5717a.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m27900c(DialogC5717a dialogC5717a, View view) {
        dialogC5717a.getClass();
        dialogC5717a.dismiss();
        C7411b.m39083r().mo21702a("31.0.1.1605", "4");
    }

    /* JADX INFO: renamed from: e */
    private final void m27902e() {
        String jCall = BNSettingManager.getJCall();
        if (!TextUtils.isEmpty(jCall)) {
            this.f27562f.getInputView().setText(jCall);
        }
        this.f27562f.getInputView().setImeOptions(6);
        this.f27562f.getInputView().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.baidu.navisdk.pronavi.jmode.ui.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return DialogC5717a.m27898a(this.f27599a, textView, i10, keyEvent);
            }
        });
        this.f27562f.getInputView().setFocusable(1);
        this.f27562f.getInputView().setFocusableInTouchMode(true);
        this.f27562f.getInputView().requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27907a(View view) {
        view.getClass();
        this.f27566j.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: d */
    public final void m27910d() {
        String name = this.f27562f.getName();
        this.f27565i.setVisibility(0);
        C5393a.f26375a.m25942a(name, new c(name));
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        m27907a(this.f27562f);
        super.dismiss();
    }

    public final void setTitleText(String str) {
        str.getClass();
        this.f27561e.setText(str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27897a(DialogC5717a dialogC5717a, View view) {
        dialogC5717a.getClass();
        dialogC5717a.m27907a(dialogC5717a.f27560d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m27898a(DialogC5717a dialogC5717a, TextView textView, int i10, KeyEvent keyEvent) {
        dialogC5717a.getClass();
        if (i10 != 6) {
            return false;
        }
        dialogC5717a.m27910d();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final Context m27906a() {
        return this.f27559c;
    }

    /* JADX INFO: renamed from: c */
    public final BNSetNameListView m27909c() {
        return this.f27562f;
    }

    /* JADX INFO: renamed from: b */
    public final ProgressBar m27908b() {
        return this.f27565i;
    }
}
