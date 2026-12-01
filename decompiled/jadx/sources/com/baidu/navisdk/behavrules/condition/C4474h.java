package com.baidu.navisdk.behavrules.condition;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4474h extends AbstractC4467a {

    /* JADX INFO: renamed from: c */
    private String f21585c;

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.h$a */
    public static class a implements InterfaceC4477k {
        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4477k
        /* JADX INFO: renamed from: a */
        public InterfaceC4476j mo19783a(String str, InterfaceC4501c interfaceC4501c) {
            return new C4474h(interfaceC4501c, str);
        }
    }

    public C4474h(InterfaceC4501c interfaceC4501c, String str) {
        super(interfaceC4501c);
        this.f21585c = str;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: l */
    public EnumC4482d mo19777l() {
        C4462a c4462a = this.f21559b;
        if (c4462a == null) {
            return EnumC4482d.ERROR_STOP;
        }
        List<InterfaceC4478l> listM19762g = c4462a.m19762g();
        if (listM19762g != null) {
            for (InterfaceC4478l interfaceC4478l : listM19762g) {
                if (TextUtils.equals(this.f21585c, interfaceC4478l.mo19793e())) {
                    return interfaceC4478l.mo19777l();
                }
            }
        }
        return EnumC4482d.ERROR_STOP;
    }
}
