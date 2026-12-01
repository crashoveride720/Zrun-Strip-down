package com.baidu.navisdk.p159ui.routeguide.brule.matchpage;

import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6797d implements InterfaceC4480n {

    /* JADX INFO: renamed from: a */
    private final C6798e f32171a;

    public C6797d() {
        C6798e.f fVar = new C6798e.f();
        fVar.m34296b(true);
        this.f32171a = fVar.m34295a();
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: a */
    public EnumC4482d mo19800a(List<String> list) {
        return this.f32171a.m34292a();
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: e */
    public String mo19801e() {
        return "10";
    }
}
