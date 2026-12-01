package com.baidu.navisdk.module.brule.matchpage;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import com.baidu.navisdk.behavrules.condition.InterfaceC4481o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5000d implements InterfaceC4481o {

    /* JADX INFO: renamed from: a */
    private Map<String, InterfaceC4480n> f23871a = new HashMap();

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4481o
    /* JADX INFO: renamed from: a */
    public EnumC4482d mo19802a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "all")) {
            return EnumC4482d.SUCCESS;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("&");
        for (String str2 : strArrSplit) {
            arrayList.addAll(Arrays.asList(str2.split("\\|")));
        }
        for (String str3 : strArrSplit) {
            boolean z10 = false;
            for (String str4 : str3.split("\\|")) {
                InterfaceC4480n interfaceC4480n = this.f23871a.get(str4);
                if (interfaceC4480n != null && interfaceC4480n.mo19800a(arrayList) == EnumC4482d.SUCCESS) {
                    z10 = true;
                }
            }
            if (!z10) {
                return EnumC4482d.ERROR_RESETVALUE;
            }
        }
        return EnumC4482d.SUCCESS;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4481o
    /* JADX INFO: renamed from: a */
    public void mo19803a(InterfaceC4480n interfaceC4480n) {
        this.f23871a.put(interfaceC4480n.mo19801e(), interfaceC4480n);
    }
}
