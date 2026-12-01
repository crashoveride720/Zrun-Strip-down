package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance;

import android.content.Context;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5303a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C5303a f25899a = new C5303a();
    }

    /* JADX INFO: renamed from: c */
    public static C5303a m25264c() {
        return b.f25899a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m25267a(Context context, ArrayList<C4907m> arrayList, C7505c c7505c, C5294d c5294d, InterfaceC3592i interfaceC3592i, boolean z10) {
        float fM25148c;
        float fM25151d;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMeteorLayerController", "showMeteorLayer --> point = " + c7505c);
            LogUtil.printList("BNMeteorLayerController", "showMeteorLayer", "meteorList", arrayList);
        }
        int i10 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            C3588e.m15545k().m15554a(new ArrayList<>(), interfaceC3592i, false);
            return;
        }
        if (c7505c != null) {
            c5294d.f25835n = c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c();
        }
        ArrayList<C3590g> arrayList2 = new ArrayList<>();
        boolean zM20135a = C4547a.getInstance().m20135a();
        C3590g c3590g = null;
        int i11 = 0;
        C4907m c4907m = null;
        while (true) {
            boolean z11 = 1;
            z11 = 1;
            if (i11 >= arrayList.size()) {
                break;
            }
            C4907m c4907m2 = arrayList.get(i11);
            if (C5307e.m25298b(c4907m2)) {
                if (c4907m2.f23378c.f23389d.m39797a(c7505c)) {
                    C3590g c3590gM25135a = C5289c.m25135a(1, c7505c);
                    if (c3590gM25135a != null) {
                        arrayList2.add(i10, c3590gM25135a);
                    }
                } else {
                    z11 = i10;
                }
                MeteorBubbleView meteorBubbleView = new MeteorBubbleView(context, z10);
                meteorBubbleView.m25263a(c4907m2, z11, i11, zM20135a);
                if (i11 % 2 == 0) {
                    fM25148c = C5289c.m25133a(4, z11);
                    fM25151d = C5289c.m25143b(4, z11);
                } else {
                    fM25148c = C5289c.m25148c(4, z11);
                    fM25151d = C5289c.m25151d(4, z11);
                }
                C3590g c3590gM25136a = C5289c.m25136a(meteorBubbleView, c4907m2.f23378c.f23389d, z11, fM25148c, fM25151d);
                if (c3590gM25136a != null) {
                    if (z11 == 0) {
                        c3590gM25136a.m15571a(false);
                        c3590gM25136a.m15570a(c4907m2);
                        arrayList2.add(c3590gM25136a);
                    } else {
                        c3590g = c3590gM25136a;
                        c4907m = c4907m2;
                    }
                }
            }
            i11++;
            i10 = 0;
        }
        if (c3590g != null) {
            c3590g.m15571a(true);
            c3590g.m15570a(c4907m);
            arrayList2.add(c3590g);
        }
        C3588e.m15545k().m15554a(arrayList2, interfaceC3592i, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25268b() {
        if (C4820j.m21710e()) {
            return C3588e.m15545k().m15567i();
        }
        return false;
    }

    private C5303a() {
    }

    /* JADX INFO: renamed from: a */
    public void m25266a() {
        C3588e.m15545k().m15564f();
    }

    /* JADX INFO: renamed from: a */
    public C3587d m25265a(int i10) {
        return C3588e.m15545k().m15547a(i10);
    }
}
