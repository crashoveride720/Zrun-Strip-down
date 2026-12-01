package com.baidu.p055ar;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.fr */
/* JADX INFO: loaded from: classes.dex */
public class C3139fr implements InterfaceC3141ft, InterfaceC3175h {

    /* JADX INFO: renamed from: tG */
    private boolean f14922tG = false;

    /* JADX INFO: renamed from: tH */
    private boolean f14923tH = false;

    @Override // com.baidu.p055ar.InterfaceC3175h
    /* JADX INFO: renamed from: Y */
    public boolean mo13740Y() {
        return this.f14922tG;
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: a */
    public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
        if (i10 == 103) {
            this.f14923tH = true;
        } else {
            if (i10 != 104) {
                return;
            }
            this.f14922tG = true;
        }
    }

    /* JADX INFO: renamed from: af */
    public void m13741af() {
        this.f14922tG = false;
        this.f14923tH = false;
    }

    /* JADX INFO: renamed from: b */
    public void m13742b(C3140fs c3140fs) {
        c3140fs.m13746c(this);
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: q */
    public List<Integer> mo13284q() {
        return Arrays.asList(103, 104);
    }

    public void release() {
        m13741af();
    }
}
