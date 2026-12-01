package com.baidu.navisdk.config;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.baidu.carlifelink.presentation.dialog.SimpleDialogContainer;
import com.baidu.carlifelink.presentation.dialog.Toast;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.config.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4627a {

    /* JADX INFO: renamed from: a */
    private boolean f22112a;

    /* JADX INFO: renamed from: b */
    private boolean f22113b;

    /* JADX INFO: renamed from: c */
    private boolean f22114c;

    /* JADX INFO: renamed from: d */
    private boolean f22115d;

    /* JADX INFO: renamed from: e */
    private ViewGroup f22116e;

    /* JADX INFO: renamed from: f */
    private SimpleDialogContainer f22117f;

    /* JADX INFO: renamed from: g */
    private List<Object> f22118g;

    /* JADX INFO: renamed from: h */
    private List<b> f22119h;

    /* JADX INFO: renamed from: com.baidu.navisdk.config.a$b */
    public interface b {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.config.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        static final C4627a f22120a = new C4627a();
    }

    private C4627a() {
        this.f22112a = false;
        this.f22113b = true;
        this.f22114c = false;
        this.f22115d = false;
        this.f22116e = null;
        this.f22117f = null;
        this.f22118g = null;
        this.f22119h = new ArrayList();
        this.f22118g = new ArrayList();
    }

    /* JADX INFO: renamed from: i */
    public static C4627a m20760i() {
        return c.f22120a;
    }

    /* JADX INFO: renamed from: a */
    public Toast m20762a(Context context, CharSequence charSequence, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLifeConfig", "getCarLifeToast context = " + context + ", text = " + ((Object) charSequence) + ", duration = " + i10 + ", dialogContainer = " + this.f22117f);
        }
        if (this.f22117f == null || context == null || TextUtils.isEmpty(charSequence)) {
            return null;
        }
        return Toast.Companion.makeText(context, this.f22117f, charSequence, i10);
    }

    /* JADX INFO: renamed from: b */
    public void m20765b(Context context, CharSequence charSequence, int i10) {
        Toast toastM20762a = m20762a(context, charSequence, i10);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLifeConfig", "showCarLifeToast carLifeToast = " + toastM20762a);
        }
        if (toastM20762a != null) {
            toastM20762a.show();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m20768c() {
        return this.f22113b && this.f22112a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m20769d() {
        return m20767b() && this.f22115d;
    }

    /* JADX INFO: renamed from: e */
    public void m20770e() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLifeConfig", "quitNavi");
        }
        m20772g();
        m20771f();
        m20773h();
        this.f22115d = false;
        this.f22114c = false;
        this.f22112a = false;
    }

    /* JADX INFO: renamed from: f */
    public void m20771f() {
        List<b> list = this.f22119h;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m20772g() {
        List<Object> list = this.f22118g;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m20773h() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLifeConfig", "removeRenderView");
        }
        this.f22116e = null;
        this.f22117f = null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m20767b() {
        return m20768c() && this.f22114c;
    }

    /* JADX INFO: renamed from: b */
    public void m20766b(b bVar) {
        List<b> list = this.f22119h;
        if (list == null || bVar == null || !list.contains(bVar)) {
            return;
        }
        this.f22119h.remove(bVar);
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup m20761a() {
        return this.f22116e;
    }

    /* JADX INFO: renamed from: a */
    public void m20764a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarLifeConfig", "setCloudCarLifeMode cloudCarLifeMode = " + z10);
        }
        this.f22113b = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m20763a(b bVar) {
        List<b> list = this.f22119h;
        if (list == null || bVar == null || list.contains(bVar)) {
            return;
        }
        this.f22119h.add(bVar);
    }
}
