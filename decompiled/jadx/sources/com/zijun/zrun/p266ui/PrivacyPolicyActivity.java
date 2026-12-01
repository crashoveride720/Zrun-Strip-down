package com.zijun.zrun.p266ui;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.Window;
import bm.AbstractC1781k2;
import cl.C2238b;
import com.blankj.utilcode.util.C8191c;
import com.zijun.zrun.C12348a;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.PrivacyPolicyActivity;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import org.bouncycastle.i18n.MessageBundle;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17719b;
import p639ta.C18749a;
import p683vj.C19531e;
import p687vo.InterfaceC19621k;
import p710wl.C19732c;
import p739xn.C20221e0;
import p789zl.C21283e;
import p789zl.C21328y0;
import sa.C18444a;
import tl.C18902a;
import ua.C18982a;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivacyPolicyActivity extends AbstractActivityC12349a<AbstractC1781k2> {
    /* JADX INFO: renamed from: K */
    public static C20221e0 m67132K(String str, PrivacyPolicyActivity privacyPolicyActivity, View view) {
        String str2;
        view.getClass();
        if (C15526s.m79938b(str, "zh")) {
            str2 = "https://www.zgntec.com/Android/PrivacyPolicy.html";
        } else {
            str2 = C15526s.m79938b(str, "ja") ? "https://www.zgntec.com/Android/PrivacyPolicy_ja.html" : "https://www.zgntec.com/Android/PrivacyPolicy_en.html";
        }
        String string = privacyPolicyActivity.getString(R.string.mine_privacy_policy);
        string.getClass();
        privacyPolicyActivity.m67139S(str2, string);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static Object m67133M(final PrivacyPolicyActivity privacyPolicyActivity, final String str, InterfaceC19621k interfaceC19621k) {
        interfaceC19621k.getClass();
        return new C18982a(Integer.valueOf(privacyPolicyActivity.getColor(R.color.theme_color)), null, new InterfaceC16567l() { // from class: em.e
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return PrivacyPolicyActivity.m67136P(str, privacyPolicyActivity, (View) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: renamed from: N */
    public static void m67134N(PrivacyPolicyActivity privacyPolicyActivity, View view) {
        C18902a.f96106a.m91865b();
        C2238b.f9989a.m9346n(true);
        C21283e c21283e = C21283e.f103103a;
        C21328y0.a aVar = C21328y0.f103277a;
        c21283e.m99198c(aVar.m99414j(), true);
        c21283e.m99197b(aVar.m99414j());
        c21283e.m99196a(aVar.m99414j());
        C19732c.m94240b(C19732c.f98433a, privacyPolicyActivity, "PrivacyPolicyActivity.agreeBtn", null, 4, null);
        C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity"), null, null, 3, null);
        C12348a.f69610b.m66908a().m66906c(privacyPolicyActivity);
        privacyPolicyActivity.m67138R();
        privacyPolicyActivity.finish();
    }

    /* JADX INFO: renamed from: O */
    public static void m67135O(PrivacyPolicyActivity privacyPolicyActivity, View view) {
        privacyPolicyActivity.finish();
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67136P(String str, PrivacyPolicyActivity privacyPolicyActivity, View view) {
        String str2;
        view.getClass();
        if (C15526s.m79938b(str, "zh")) {
            str2 = "file:///android_asset/ServicePolicy.html";
        } else {
            str2 = C15526s.m79938b(str, "ja") ? "file:///android_asset/ServicePolicy_ja.html" : "file:///android_asset/ServicePolicy_en.html";
        }
        String string = privacyPolicyActivity.getString(R.string.mine_service_agreement);
        string.getClass();
        privacyPolicyActivity.m67139S(str2, string);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static Object m67137Q(final PrivacyPolicyActivity privacyPolicyActivity, final String str, InterfaceC19621k interfaceC19621k) {
        interfaceC19621k.getClass();
        return new C18982a(Integer.valueOf(privacyPolicyActivity.getColor(R.color.theme_color)), null, new InterfaceC16567l() { // from class: em.f
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return PrivacyPolicyActivity.m67132K(str, privacyPolicyActivity, (View) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: renamed from: R */
    public final void m67138R() {
        try {
            C17719b.f90458u.m86435a().m86397A();
            C15836a.f84054a.m80962q("MyApp").mo80956h("AIManager 初始化成功", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("MyApp").mo80955c(e10, "AIManager 初始化失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m67139S(String str, String str2) {
        C19531e.m93722s(C17709h.m86336c("/app/WebActivity").m93738z("url", str).m93738z(MessageBundle.TITLE_ENTRY, str2), null, null, 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_privacy_policy;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    @SuppressLint({"StringFormatMatches"})
    public void init() {
        Window window = getWindow();
        window.getClass();
        transparentSystemBar2(window);
        String string = getString(R.string.privacy_statement_description);
        string.getClass();
        String str = getString(R.string.app_name) + " " + getString(R.string.privacy_statement_description_1);
        String str2 = getString(R.string.app_name) + " " + getString(R.string.privacy_statement_description_2);
        C15518n0 c15518n0 = C15518n0.f83341a;
        String str3 = String.format(Locale.getDefault(), string, Arrays.copyOf(new Object[]{str2, str}, 2));
        final String language = C8191c.m43374c().getLanguage();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("当前系统语言是：" + language, new Object[0]);
        getMBind().f8248B.setText(getString(R.string.app_name));
        getMBind().f8251E.setMovementMethod(C18749a.getInstance());
        getMBind().f8251E.setText(C18444a.m89475e(C18444a.m89475e(str3, str, false, 0, new InterfaceC16567l() { // from class: em.a
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return PrivacyPolicyActivity.m67137Q(this.f75321a, language, (InterfaceC19621k) obj);
            }
        }, 6, null), str2, false, 0, new InterfaceC16567l() { // from class: em.b
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return PrivacyPolicyActivity.m67133M(this.f75323a, language, (InterfaceC19621k) obj);
            }
        }, 6, null));
        getMBind().f8250D.setTextColor(getColor(R.color.theme_color));
        getMBind().f8250D.setOnClickListener(new View.OnClickListener() { // from class: em.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacyPolicyActivity.m67135O(this.f75325a, view);
            }
        });
        getMBind().f8247A.setOnClickListener(new View.OnClickListener() { // from class: em.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacyPolicyActivity.m67134N(this.f75326a, view);
            }
        });
    }
}
