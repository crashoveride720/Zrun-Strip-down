package com.baidu.navisdk.p159ui.chargelist.data.beans;

import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.chargestation.C4877a;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.data.beans.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6659a extends AbstractC4903i {

    /* JADX INFO: renamed from: h */
    private final int f31481h;

    /* JADX INFO: renamed from: i */
    private final int f31482i;

    /* JADX INFO: renamed from: j */
    private final int f31483j;

    /* JADX INFO: renamed from: k */
    private final int f31484k;

    /* JADX INFO: renamed from: l */
    private final C4877a f31485l;

    /* JADX INFO: renamed from: m */
    private final ArrayList<String> f31486m;

    /* JADX INFO: renamed from: n */
    private final String f31487n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6659a(int i10, int i11, int i12, int i13, C4877a c4877a) {
        super(c4877a.m22067g(), i10, i11, 0, i12, i13);
        c4877a.getClass();
        this.f31481h = i10;
        this.f31482i = i11;
        this.f31483j = i12;
        this.f31484k = i13;
        this.f31485l = c4877a;
        this.f31486m = c4877a.m22055a();
        int iMo22364d = mo22364d();
        this.f31487n = iMo22364d != 2 ? iMo22364d != 3 ? "" : "绕路规划" : "不可达";
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: a */
    public int mo22360a() {
        return this.f31483j;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: b */
    public int mo22362b() {
        return this.f31484k;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: c */
    public int mo22363c() {
        return this.f31481h;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: d */
    public int mo22364d() {
        return this.f31482i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6659a)) {
            return false;
        }
        C6659a c6659a = (C6659a) obj;
        return mo22363c() == c6659a.mo22363c() && mo22364d() == c6659a.mo22364d() && C15526s.m79938b(this.f31485l, c6659a.f31485l) && C15526s.m79938b(this.f31486m, c6659a.f31486m) && m22367g() == c6659a.m22367g();
    }

    /* JADX INFO: renamed from: h */
    public final ArrayList<String> m33545h() {
        return this.f31486m;
    }

    public int hashCode() {
        return (((((((mo22363c() * 31) + mo22364d()) * 31) + this.f31485l.hashCode()) * 31) + this.f31486m.hashCode()) * 31) + Boolean.hashCode(m22367g());
    }

    /* JADX INFO: renamed from: i */
    public final String m33546i() {
        return this.f31487n;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    public String toString() {
        return "BubbleWrapper(" + super.toString() + ", groupIndex=" + mo22363c() + ", itemType=" + mo22364d() + ", backgroundType=" + mo22360a() + ", distance=" + mo22362b() + ", csBubble=" + this.f31485l + ", content=" + this.f31486m + ", groupName='" + this.f31487n + "')";
    }
}
