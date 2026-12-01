package com.baidu.navisdk.pronavi.data.guide;

import android.os.Bundle;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5448c {

    /* JADX INFO: renamed from: e */
    private int f26551e;

    /* JADX INFO: renamed from: g */
    private final PriorityQueue<EnumC5446a> f26553g;

    /* JADX INFO: renamed from: a */
    private final C5449d f26547a = new C5449d();

    /* JADX INFO: renamed from: b */
    private final C6942m f26548b = new C6942m();

    /* JADX INFO: renamed from: c */
    private final C5447b f26549c = new C5447b();

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26550d = C20228j.m95604b(EnumC20229k.NONE, b.f26554a);

    /* JADX INFO: renamed from: f */
    private Comparator<EnumC5446a> f26552f = new Comparator() { // from class: com.baidu.navisdk.pronavi.data.guide.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C5448c.m26301a((EnumC5446a) obj, (EnumC5446a) obj2);
        }
    };

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C6940k> {

        /* JADX INFO: renamed from: a */
        public static final b f26554a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6940k invoke() {
            return new C6940k();
        }
    }

    static {
        new a(null);
    }

    public C5448c() {
        PriorityQueue<EnumC5446a> priorityQueue = new PriorityQueue<>(8, this.f26552f);
        this.f26553g = priorityQueue;
        priorityQueue.add(EnumC5446a.NORMAL);
    }

    /* JADX INFO: renamed from: a */
    public final void m26306a(EnumC5446a enumC5446a) {
        enumC5446a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelData", "enterGuideModel: " + enumC5446a);
        }
        if (this.f26553g.contains(enumC5446a)) {
            return;
        }
        this.f26553g.add(enumC5446a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26308b(EnumC5446a enumC5446a) {
        enumC5446a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelData", "exitGuideModel: " + enumC5446a);
        }
        return this.f26553g.remove(enumC5446a);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26310c(EnumC5446a enumC5446a) {
        enumC5446a.getClass();
        return this.f26553g.contains(enumC5446a);
    }

    /* JADX INFO: renamed from: d */
    public final C5447b m26311d() {
        return this.f26549c;
    }

    /* JADX INFO: renamed from: e */
    public final C6942m m26312e() {
        return this.f26548b;
    }

    /* JADX INFO: renamed from: f */
    public final C5449d m26313f() {
        return this.f26547a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26314g() {
        return this.f26551e == 1;
    }

    public String toString() {
        return "RGGuidePanelData(normalGuideData=" + this.f26547a + ", highwayGuideData=" + this.f26548b + ", fuzzyGuideData=" + this.f26549c + ", firstGuideMatchMode=" + this.f26551e + ", priorityComparator=" + this.f26552f + ", guideModeQueue=" + this.f26553g.peek() + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final C6940k m26309c() {
        return (C6940k) this.f26550d.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final EnumC5446a m26307b() {
        EnumC5446a enumC5446aPeek = this.f26553g.peek();
        return enumC5446aPeek == null ? EnumC5446a.NORMAL : enumC5446aPeek;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final int m26301a(EnumC5446a enumC5446a, EnumC5446a enumC5446a2) {
        return (enumC5446a != null ? enumC5446a.m26294a() : Integer.MAX_VALUE) - (enumC5446a2 != null ? enumC5446a2.m26294a() : Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public final void m26304a(int i10) {
        this.f26551e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m26305a(Bundle bundle, HashMap<String, Integer> map) {
        m26309c().m36587a(bundle, map);
    }

    /* JADX INFO: renamed from: a */
    public final void m26303a() {
        m26309c().m36592e();
        this.f26547a.m26316a();
        this.f26548b.m36642u();
        this.f26551e = 0;
        this.f26549c.m26295a();
        this.f26553g.clear();
        this.f26553g.add(EnumC5446a.NORMAL);
    }
}
