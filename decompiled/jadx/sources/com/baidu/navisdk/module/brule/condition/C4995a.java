package com.baidu.navisdk.module.brule.condition;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.condition.C4474h;
import com.baidu.navisdk.behavrules.condition.InterfaceC4476j;
import com.baidu.navisdk.behavrules.condition.InterfaceC4477k;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.condition.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4995a implements InterfaceC4477k {
    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4477k
    /* JADX INFO: renamed from: a */
    public InterfaceC4476j mo19783a(String str, InterfaceC4501c interfaceC4501c) {
        if (TextUtils.equals(str, "0")) {
            str = "common_type";
        }
        if (TextUtils.equals(str, "1")) {
            str = "click_type";
        }
        return new C4474h(interfaceC4501c, str);
    }
}
