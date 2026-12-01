package com.baidu.p055ar;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.regex.Pattern;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.baidu.ar.pk */
/* JADX INFO: loaded from: classes.dex */
public class C3438pk implements InterfaceC3437pj {

    /* JADX INFO: renamed from: Jy */
    private static final Pattern f15947Jy = Pattern.compile(" ");

    /* JADX INFO: renamed from: Jz */
    private static final Pattern f15948Jz = Pattern.compile(SystemInfoUtil.COMMA);

    /* JADX INFO: renamed from: JA */
    private final String f15949JA;

    public C3438pk(String str) {
        if (str != null) {
            this.f15949JA = str;
        } else {
            C18246q0.m88765a();
            throw null;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3437pj
    /* JADX INFO: renamed from: cL */
    public boolean mo14999cL(String str) {
        for (String str2 : f15948Jz.split(f15947Jy.matcher(str).replaceAll(""))) {
            if (this.f15949JA.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15949JA.equals(((C3438pk) obj).f15949JA);
    }

    public int hashCode() {
        return this.f15949JA.hashCode();
    }

    @Override // com.baidu.p055ar.InterfaceC3437pj
    /* JADX INFO: renamed from: jO */
    public String mo15000jO() {
        return this.f15949JA;
    }

    @Override // com.baidu.p055ar.InterfaceC3437pj
    /* JADX INFO: renamed from: jP */
    public InterfaceC3437pj mo15001jP() {
        return new C3438pk(mo15000jO());
    }

    @Override // com.baidu.p055ar.InterfaceC3437pj
    public String toString() {
        return mo15000jO();
    }
}
