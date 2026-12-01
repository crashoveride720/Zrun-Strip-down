package com.baidu.p055ar;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.ar.ch */
/* JADX INFO: loaded from: classes.dex */
public class C3029ch {

    /* JADX INFO: renamed from: mo */
    final Method f14495mo;

    /* JADX INFO: renamed from: mp */
    final Class<?> f14496mp;

    /* JADX INFO: renamed from: mq */
    String f14497mq;

    /* JADX INFO: renamed from: cr */
    private synchronized void m13330cr() {
        if (this.f14497mq == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f14495mo.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f14495mo.getName());
            sb2.append('(');
            sb2.append(this.f14496mp.getName());
            this.f14497mq = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3029ch)) {
            return false;
        }
        m13330cr();
        C3029ch c3029ch = (C3029ch) obj;
        c3029ch.m13330cr();
        return this.f14497mq.equals(c3029ch.f14497mq);
    }

    public int hashCode() {
        return this.f14495mo.hashCode();
    }
}
