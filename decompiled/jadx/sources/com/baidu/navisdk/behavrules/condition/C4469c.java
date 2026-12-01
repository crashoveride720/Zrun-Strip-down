package com.baidu.navisdk.behavrules.condition;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.judge.C4494d;
import com.baidu.navisdk.behavrules.judge.InterfaceC4496f;
import com.baidu.navisdk.behavrules.judge.InterfaceC4497g;
import com.baidu.navisdk.behavrules.util.C4506b;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4469c {

    /* JADX INFO: renamed from: a */
    public String f21567a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4496f f21568b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4497g f21569c = new C4494d();

    /* JADX INFO: renamed from: d */
    private C4462a f21570d;

    public C4469c(C4462a c4462a) {
        this.f21570d = c4462a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19785a() {
        List<InterfaceC4485c> listM19743a = this.f21570d.m19743a();
        String strMo19807a = null;
        for (int i10 = 0; i10 < listM19743a.size(); i10++) {
            strMo19807a = listM19743a.get(i10).mo19807a(this.f21567a);
            if (!TextUtils.isEmpty(strMo19807a)) {
                break;
            }
        }
        if (TextUtils.isEmpty(strMo19807a)) {
            C4506b.m19883b("behavRulesBRuleDataJudge", "isTrue(), value = " + strMo19807a);
        }
        boolean zMo19817a = this.f21568b.mo19817a(strMo19807a);
        if (!zMo19817a) {
            C4506b.m19882a("behavRulesBRuleDataJudge", "isTrue() fail, value = " + strMo19807a + " mKey = " + this.f21567a);
        }
        return zMo19817a;
    }

    /* JADX INFO: renamed from: a */
    public static C4469c m19784a(String str, String str2, C4462a c4462a) {
        C4469c c4469c = new C4469c(c4462a);
        c4469c.f21567a = str;
        InterfaceC4496f interfaceC4496fMo19820a = c4469c.f21569c.mo19820a(str2);
        if (interfaceC4496fMo19820a == null) {
            return null;
        }
        c4469c.f21568b = interfaceC4496fMo19820a;
        return c4469c;
    }
}
