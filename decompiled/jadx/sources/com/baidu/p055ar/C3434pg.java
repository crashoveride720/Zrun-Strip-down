package com.baidu.p055ar;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.baidu.ar.pg */
/* JADX INFO: loaded from: classes.dex */
public class C3434pg implements InterfaceC3430pc {

    /* JADX INFO: renamed from: Jx */
    private TreeMap<String, String> f15946Jx = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private byte[] content;

    @Override // com.baidu.p055ar.InterfaceC3433pf
    /* JADX INFO: renamed from: cJ */
    public String mo14995cJ(String str) {
        String str2 = this.f15946Jx.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // com.baidu.p055ar.InterfaceC3433pf
    /* JADX INFO: renamed from: cK */
    public boolean mo14996cK(String str) {
        return this.f15946Jx.containsKey(str);
    }

    @Override // com.baidu.p055ar.InterfaceC3433pf
    /* JADX INFO: renamed from: jM */
    public Iterator<String> mo14997jM() {
        return Collections.unmodifiableSet(this.f15946Jx.keySet()).iterator();
    }

    @Override // com.baidu.p055ar.InterfaceC3433pf
    /* JADX INFO: renamed from: jN */
    public byte[] mo14998jN() {
        return this.content;
    }

    @Override // com.baidu.p055ar.InterfaceC3430pc
    public void put(String str, String str2) {
        this.f15946Jx.put(str, str2);
    }
}
