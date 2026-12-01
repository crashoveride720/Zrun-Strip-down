package com.bumptech.glide;

import com.baidu.p057b.p065d.C3573d;
import com.bumptech.glide.AbstractC8210l;
import p327f9.C13631e;
import p327f9.InterfaceC13633g;
import p365h9.C14196k;
import p365h9.C14197l;

/* JADX INFO: renamed from: com.bumptech.glide.l */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8210l<CHILD extends AbstractC8210l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public InterfaceC13633g<? super TranscodeType> f39841a = C13631e.m72706c();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC13633g<? super TranscodeType> m43658b() {
        return this.f39841a;
    }

    /* JADX INFO: renamed from: c */
    public final CHILD m43659c() {
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final CHILD m43660d(InterfaceC13633g<? super TranscodeType> interfaceC13633g) {
        this.f39841a = (InterfaceC13633g) C14196k.m74656d(interfaceC13633g);
        return (CHILD) m43659c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8210l) {
            return C14197l.m74662e(this.f39841a, ((AbstractC8210l) obj).f39841a);
        }
        return false;
    }

    public int hashCode() {
        InterfaceC13633g<? super TranscodeType> interfaceC13633g = this.f39841a;
        if (interfaceC13633g != null) {
            return interfaceC13633g.hashCode();
        }
        return 0;
    }
}
