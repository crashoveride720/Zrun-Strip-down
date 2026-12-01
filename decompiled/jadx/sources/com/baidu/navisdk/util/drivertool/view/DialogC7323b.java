package com.baidu.navisdk.util.drivertool.view;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.drivertool.C7314a;
import com.baidu.navisdk.util.drivertool.C7315b;
import com.baidu.navisdk.util.drivertool.C7316c;
import com.baidu.navisdk.util.drivertool.C7318e;
import com.baidu.navisdk.util.drivertool.model.C7320a;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC7323b extends Dialog {

    /* JADX INFO: renamed from: a */
    private Spinner f34993a;

    /* JADX INFO: renamed from: b */
    private EditText f34994b;

    /* JADX INFO: renamed from: c */
    private Spinner f34995c;

    /* JADX INFO: renamed from: d */
    private Spinner f34996d;

    /* JADX INFO: renamed from: e */
    private Spinner f34997e;

    /* JADX INFO: renamed from: f */
    private Button f34998f;

    /* JADX INFO: renamed from: g */
    private Button f34999g;

    /* JADX INFO: renamed from: h */
    private Button f35000h;

    /* JADX INFO: renamed from: i */
    private TextView f35001i;

    /* JADX INFO: renamed from: j */
    private Button f35002j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f35003k;

    /* JADX INFO: renamed from: l */
    private int f35004l;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            if (C7086h.m37840a(1500L)) {
                return;
            }
            C7315b.m38433n().f34915t = "1";
            C7315b.m38433n().m38440a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$b */
    public class b implements AdapterView.OnItemSelectedListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            C7320a c7320aM38454h = C7315b.m38433n().m38454h();
            List<String> list = C7315b.m38433n().f34905j;
            if (list != null) {
                c7320aM38454h.f34978d = list.get(i10).trim();
                boolean zM38444a = C7315b.m38433n().m38444a(c7320aM38454h.f34978d);
                DialogC7323b dialogC7323b = DialogC7323b.this;
                if (zM38444a) {
                    dialogC7323b.m38520b(true);
                } else {
                    dialogC7323b.m38520b(false);
                }
                if ("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -".equals(c7320aM38454h.f34978d)) {
                    C7315b.m38433n().f34891E = false;
                } else if (!C7315b.m38433n().f34893G || C7314a.m38401c().f34884a.size() > 0) {
                    C7315b.m38433n().f34891E = true;
                } else {
                    C7315b.m38433n().f34891E = false;
                }
                boolean z10 = C7315b.m38433n().f34891E;
                DialogC7323b dialogC7323b2 = DialogC7323b.this;
                if (z10) {
                    dialogC7323b2.m38518a(true);
                } else {
                    dialogC7323b2.m38518a(false);
                }
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$c */
    public class c implements AdapterView.OnItemSelectedListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            C7320a c7320aM38454h = C7315b.m38433n().m38454h();
            if (C7316c.f34944g[i10].equals("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -")) {
                c7320aM38454h.f34981g = null;
                return;
            }
            int i11 = i10 - 1;
            c7320aM38454h.f34981g = String.valueOf(i11);
            C7315b.m38433n().m38449c(i11);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$d */
    public class d implements AdapterView.OnItemSelectedListener {
        public d() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            C7320a c7320aM38454h = C7315b.m38433n().m38454h();
            List<String> list = C7315b.m38433n().f34906k;
            if (list == null || list.size() <= 0) {
                return;
            }
            String str = list.get(i10);
            if (str == null || !str.equals("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -")) {
                c7320aM38454h.f34982h = C7315b.m38433n().f34909n.get(str);
            } else {
                c7320aM38454h.f34982h = null;
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$e */
    public class e implements AdapterView.OnItemSelectedListener {
        public e() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            C7320a c7320aM38454h = C7315b.m38433n().m38454h();
            if (C7316c.f34945h[i10].equals("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -")) {
                c7320aM38454h.f34983i = null;
            } else {
                c7320aM38454h.f34983i = String.valueOf(i10 - 1);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7314a.m38401c().m38404b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$g */
    public class g implements View.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$g$a */
        public class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$g$a$a, reason: collision with other inner class name */
            public class C21539a extends AbstractC7421f<String, String> {
                public C21539a(String str, String str2) {
                    super(str, str2);
                }

                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public String execute() {
                    DialogC7323b.this.dismiss();
                    C7315b.m38433n().m38443a(true);
                    DialogC7323b.this.m38518a(false);
                    return null;
                }
            }

            public a(String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() throws Throwable {
                if (DialogC7323b.this.f35004l == 3) {
                    C7318e.f34954p = true;
                    C7318e.m38488l().m38502d();
                }
                C7315b.m38433n().m38454h().f34980f = DialogC7323b.this.f34994b.getText().toString().trim();
                if (!DialogC7323b.this.f34996d.isEnabled()) {
                    C7320a c7320aM38454h = C7315b.m38433n().m38454h();
                    c7320aM38454h.f34981g = null;
                    c7320aM38454h.f34982h = null;
                    c7320aM38454h.f34983i = null;
                }
                if (DialogC7323b.this.f35004l == 4) {
                    C7314a.m38401c().m38403a(DialogC7323b.this.f35004l);
                } else {
                    C7315b.m38433n().m38446b(DialogC7323b.this.f35004l);
                }
                C7315b.m38433n().m38452f();
                C7314a.m38401c().f34884a.clear();
                if (C7318e.m38488l().f34964i != null) {
                    try {
                        C7294v.m38312a(C7318e.m38488l().f34964i);
                    } catch (IOException unused) {
                    }
                }
                if (DialogC7323b.this.f35004l == 3) {
                    C7318e.f34954p = false;
                    return null;
                }
                C7418c.m39119a().mo18732a((AbstractC7421f) new C21539a("InitListener-".concat(a.class.getSimpleName()), null), new C7420e(99, 0));
                return null;
            }
        }

        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7418c.m39119a().mo39126c(new a(g.class.getSimpleName(), null), new C7420e(99, 0));
            if (DialogC7323b.this.f35004l == 3) {
                DialogC7323b.this.dismiss();
                C7315b.m38433n().m38443a(true);
                DialogC7323b.this.m38518a(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.b$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC7323b.this.dismiss();
        }
    }

    public DialogC7323b(Activity activity, int i10) throws Throwable {
        super(activity, C4662R.style.BNDialog);
        this.f35004l = i10;
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_driving_tool_issue_store, null);
        setContentView(viewInflate);
        this.f34993a = (Spinner) viewInflate.findViewById(C4662R.id.issue_id_sp);
        this.f34994b = (EditText) viewInflate.findViewById(C4662R.id.issue_desp_et);
        this.f34995c = (Spinner) viewInflate.findViewById(C4662R.id.issue_type_sp);
        this.f34996d = (Spinner) viewInflate.findViewById(C4662R.id.responsible_pm_sp);
        this.f34997e = (Spinner) viewInflate.findViewById(C4662R.id.current_state_sp);
        this.f34998f = (Button) viewInflate.findViewById(C4662R.id.create_issue_btn);
        this.f34999g = (Button) viewInflate.findViewById(C4662R.id.store_btn);
        this.f35000h = (Button) viewInflate.findViewById(C4662R.id.add_attch_btn);
        this.f35001i = (TextView) viewInflate.findViewById(C4662R.id.select_picture_tx);
        this.f35002j = (Button) viewInflate.findViewById(C4662R.id.cancel_btn);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C4662R.id.add_attach_ll);
        this.f35003k = linearLayout;
        if (this.f35004l != 4) {
            linearLayout.setVisibility(8);
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (ScreenUtil.getInstance().getWidthPixels() / 34) * 31;
        if (i10 == 4) {
            attributes.height = (ScreenUtil.getInstance().getHeightPixels() / 45) * 27;
        } else {
            attributes.height = (ScreenUtil.getInstance().getHeightPixels() / 40) * 21;
        }
        attributes.gravity = 17;
        window.setAttributes(attributes);
        window.setGravity(17);
        m38518a(false);
        m38516e();
        m38515d();
    }

    /* JADX INFO: renamed from: d */
    private void m38515d() throws Throwable {
        if ("0".equals(C7315b.m38433n().f34914s)) {
            C7315b.m38433n().f34915t = "0";
        } else {
            C7315b.m38433n().f34915t = "0";
            C7315b.m38433n().f34914s = "0";
        }
        if (this.f35004l == 4) {
            C7315b.m38433n().f34915t = "1";
        }
        C7315b.m38433n().m38440a();
        C7315b.m38433n().m38445b();
        String str = C7315b.m38433n().m38454h().f34986l;
        if (str == null || str.length() == 0) {
            String.valueOf(System.currentTimeMillis());
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            return;
        }
        if (this.f34995c != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(contextM20959a, R.layout.simple_spinner_item, C7316c.f34944g);
            arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            this.f34995c.setAdapter((SpinnerAdapter) arrayAdapter);
        }
        if (this.f34997e != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(contextM20959a, R.layout.simple_spinner_item, C7316c.f34945h);
            arrayAdapter2.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            this.f34997e.setAdapter((SpinnerAdapter) arrayAdapter2);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m38516e() {
        Button button = this.f34998f;
        if (button != null) {
            button.setOnClickListener(new a());
        }
        Spinner spinner = this.f34993a;
        if (spinner != null) {
            spinner.setOnItemSelectedListener(new b());
        }
        if (this.f34994b != null) {
            C7315b.m38433n().m38454h().f34980f = this.f34994b.getText().toString().trim();
        }
        Spinner spinner2 = this.f34995c;
        if (spinner2 != null) {
            spinner2.setOnItemSelectedListener(new c());
        }
        Spinner spinner3 = this.f34996d;
        if (spinner3 != null) {
            spinner3.setOnItemSelectedListener(new d());
        }
        Spinner spinner4 = this.f34997e;
        if (spinner4 != null) {
            spinner4.setOnItemSelectedListener(new e());
        }
        Button button2 = this.f35000h;
        if (button2 != null) {
            button2.setOnClickListener(new f());
        }
        Button button3 = this.f34999g;
        if (button3 != null) {
            button3.setOnClickListener(new g());
        }
        Button button4 = this.f35002j;
        if (button4 != null) {
            button4.setOnClickListener(new h());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38517a() {
        List<String> list;
        if (this.f34993a == null || (list = C7315b.m38433n().f34905j) == null) {
            return;
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(C4665a.m20958c().m20959a(), R.layout.simple_spinner_item, list);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f34993a.setAdapter((SpinnerAdapter) arrayAdapter);
        if (C7315b.m38433n().f34905j == null || C7315b.m38433n().f34905j.size() <= 0 || !C7315b.m38433n().f34915t.equals("1")) {
            return;
        }
        int size = C7315b.m38433n().f34905j.size() - 1;
        this.f34993a.setSelection(size, true);
        LogUtil.m37974e("drivingTool", "set new create issue selcetion " + C7315b.m38433n().f34905j.get(size));
    }

    /* JADX INFO: renamed from: b */
    public void m38520b(boolean z10) {
        Spinner spinner = this.f34995c;
        if (spinner != null) {
            spinner.setEnabled(z10);
        }
        Spinner spinner2 = this.f34997e;
        if (spinner2 != null) {
            spinner2.setEnabled(z10);
        }
        Spinner spinner3 = this.f34996d;
        if (spinner3 != null) {
            spinner3.setEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m38521c() {
        List<String> list;
        Context contextM20959a;
        if (this.f34996d == null || (list = C7315b.m38433n().f34906k) == null || (contextM20959a = C4665a.m20958c().m20959a()) == null) {
            return;
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(contextM20959a, R.layout.simple_spinner_item, list);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f34996d.setAdapter((SpinnerAdapter) arrayAdapter);
    }

    /* JADX INFO: renamed from: b */
    public void m38519b() {
        Spinner spinner = this.f34997e;
        if (spinner != null) {
            spinner.setSelection(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38518a(boolean z10) {
        Button button = this.f34999g;
        if (button == null) {
            return;
        }
        if (z10) {
            button.setBackgroundColor(-16711936);
        } else {
            button.setBackgroundColor(-7829368);
        }
        this.f34999g.setClickable(z10);
    }
}
