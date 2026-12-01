package p613rn;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import p789zl.C21324w0;

/* JADX INFO: renamed from: rn.a */
/* JADX INFO: loaded from: classes5.dex */
public class DialogC18191a extends Dialog implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public Context f93300a;

    /* JADX INFO: renamed from: b */
    public String f93301b;

    /* JADX INFO: renamed from: c */
    public String f93302c;

    /* JADX INFO: renamed from: d */
    public String f93303d;

    /* JADX INFO: renamed from: e */
    public String f93304e;

    /* JADX INFO: renamed from: f */
    public a f93305f;

    /* JADX INFO: renamed from: g */
    public boolean f93306g;

    /* JADX INFO: renamed from: rn.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo75192a(boolean z10);
    }

    public DialogC18191a(Context context) {
        super(context, R.style.MyDialog);
        this.f93301b = "";
        this.f93302c = "";
        this.f93306g = true;
        this.f93300a = context;
        MyApp.C12341a c12341a = MyApp.f69527f;
        this.f93303d = c12341a.m66896a().getString(R.string.common_confirm);
        this.f93304e = c12341a.m66896a().getString(R.string.common_cancel);
    }

    /* JADX INFO: renamed from: a */
    public void m88491a(String str, String str2, a aVar) {
        this.f93303d = str;
        this.f93304e = str2;
        this.f93305f = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m88492b(boolean z10) {
        this.f93306g = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m88493c(String str) {
        this.f93302c = str;
    }

    /* JADX INFO: renamed from: d */
    public void m88494d(String str) {
        this.f93301b = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_dialog_positive) {
            this.f93305f.mo75192a(true);
        } else if (view.getId() == R.id.tv_dialog_negative) {
            this.f93305f.mo75192a(false);
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_custom_text);
        setCanceledOnTouchOutside(this.f93306g);
        setCancelable(this.f93306g);
        TextView textView = (TextView) findViewById(R.id.tv_dialog_title);
        TextView textView2 = (TextView) findViewById(R.id.tv_dialog_message);
        TextView textView3 = (TextView) findViewById(R.id.tv_dialog_positive);
        TextView textView4 = (TextView) findViewById(R.id.tv_dialog_negative);
        View viewFindViewById = findViewById(R.id.view_dialog_bt_divider);
        View viewFindViewById2 = findViewById(R.id.view_dialog_title_divider);
        if (C21324w0.m99385b(this.f93301b)) {
            textView.setVisibility(8);
            viewFindViewById2.setVisibility(8);
        } else {
            textView.setText(this.f93301b);
        }
        if (C21324w0.m99385b(this.f93303d)) {
            textView3.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            textView3.setText(this.f93303d);
            textView3.setOnClickListener(this);
        }
        if (C21324w0.m99385b(this.f93304e)) {
            textView4.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            textView4.setText(this.f93304e);
            textView4.setOnClickListener(this);
        }
        textView2.setText(this.f93302c);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.gravity = 17;
        getWindow().setAttributes(attributes);
    }
}
