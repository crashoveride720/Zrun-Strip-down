package com.zijun.zrun.p266ui.mine.about;

import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1666c;
import com.blankj.utilcode.util.C8191c;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.mine.about.AboutActivity;
import kotlin.jvm.internal.C15526s;
import org.bouncycastle.i18n.MessageBundle;
import p467lq.C15836a;
import p583qj.C17709h;
import p683vj.C19531e;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class AboutActivity extends AbstractActivityC12349a<AbstractC1666c> {

    /* JADX INFO: renamed from: h */
    public int f72051h;

    /* JADX INFO: renamed from: i */
    public final Handler f72052i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j */
    public Runnable f72053j;

    /* JADX INFO: renamed from: K */
    public static void m69002K(String str, AboutActivity aboutActivity, View view) {
        String str2;
        if (C15526s.m79938b(str, "zh")) {
            str2 = "https://www.zgntec.com/Android/PrivacyPolicy.html";
        } else {
            str2 = C15526s.m79938b(str, "ja") ? "https://www.zgntec.com/Android/PrivacyPolicy_ja.html" : "https://www.zgntec.com/Android/PrivacyPolicy_en.html";
        }
        String string = aboutActivity.getString(R.string.mine_privacy_policy);
        string.getClass();
        aboutActivity.m69006Q(str2, string);
    }

    /* JADX INFO: renamed from: M */
    public static void m69003M(AboutActivity aboutActivity) {
        aboutActivity.f72051h = 0;
    }

    /* JADX INFO: renamed from: N */
    public static void m69004N(AboutActivity aboutActivity, View view) {
        aboutActivity.m69007P();
    }

    /* JADX INFO: renamed from: O */
    public static void m69005O(String str, AboutActivity aboutActivity, View view) {
        String str2;
        if (C15526s.m79938b(str, "zh")) {
            str2 = "file:///android_asset/ServicePolicy.html";
        } else {
            str2 = C15526s.m79938b(str, "ja") ? "file:///android_asset/ServicePolicy_ja.html" : "file:///android_asset/ServicePolicy_en.html";
        }
        String string = aboutActivity.getString(R.string.mine_service_agreement);
        string.getClass();
        aboutActivity.m69006Q(str2, string);
    }

    /* JADX INFO: renamed from: Q */
    private final void m69006Q(String str, String str2) {
        C19531e.m93722s(C17709h.m86336c("/app/WebActivity").m93738z("url", str).m93738z(MessageBundle.TITLE_ENTRY, str2), null, null, 3, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m69007P() {
        this.f72051h++;
        Runnable runnable = this.f72053j;
        if (runnable != null) {
            this.f72052i.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: dn.d
            @Override // java.lang.Runnable
            public final void run() {
                AboutActivity.m69003M(this.f74274a);
            }
        };
        this.f72053j = runnable2;
        this.f72052i.postDelayed(runnable2, 3000L);
        int i10 = this.f72051h;
        if (i10 == 3) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("Logo clicked 3 times", new Object[0]);
            return;
        }
        if (i10 == 4) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("Logo clicked 4 times", new Object[0]);
            return;
        }
        if (i10 != 5) {
            return;
        }
        this.f72051h = 0;
        Runnable runnable3 = this.f72053j;
        if (runnable3 != null) {
            this.f72052i.removeCallbacks(runnable3);
        }
        C19531e.m93722s(C17709h.m86336c("/app/LogSettingActivity"), null, null, 3, null);
        C15836a.f84054a.m80962q(getTAG()).mo80956h("User accessed log settings via logo clicks", new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_about;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() throws PackageManager.NameNotFoundException {
        String string = getString(R.string.mine_about);
        string.getClass();
        Toolbar toolbar = getMBind().f7539F.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        final String language = C8191c.m43374c().getLanguage();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("当前系统语言是：" + language, new Object[0]);
        TextView textView = getMBind().f7535B;
        C21328y0.a aVar = C21328y0.f103277a;
        textView.setText("V" + aVar.m99420p(this));
        getMBind().f7534A.setText(String.valueOf(aVar.m99419o(this)));
        getMBind().f7536C.setOnClickListener(new View.OnClickListener() { // from class: dn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutActivity.m69004N(this.f74269a, view);
            }
        });
        getMBind().f7537D.setOnClickListener(new View.OnClickListener() { // from class: dn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutActivity.m69002K(language, this, view);
            }
        });
        getMBind().f7538E.setOnClickListener(new View.OnClickListener() { // from class: dn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutActivity.m69005O(language, this, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Runnable runnable = this.f72053j;
        if (runnable != null) {
            this.f72052i.removeCallbacks(runnable);
        }
    }
}
