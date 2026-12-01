package com.baidu.navisdk.module.brule.business.util;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.module.brule.condition.C4996b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.util.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4993c {

    /* JADX INFO: renamed from: d */
    private static C4993c f23863d;

    /* JADX INFO: renamed from: a */
    private List<C4996b> f23864a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private List<C4996b> f23865b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private TTSPlayerControl.InterfaceC4617f f23866c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.util.c$a */
    public class a extends TTSPlayerControl.C4618g {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            EnumC7268i.ASR.m38122e("behavRulesBNAsrProrityStratgy", "onPlayStart()");
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            int tTSState = TTSPlayerControl.getTTSState();
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNAsrProrityStratgy", "onPlayEnd() TTSState = " + tTSState);
            }
            if (tTSState != 1) {
                return;
            }
            int iM22848b = C4993c.m22848b();
            ArrayList<C4996b> arrayList = new ArrayList(C4993c.this.f23864a);
            C4993c.this.f23864a.clear();
            for (C4996b c4996b : arrayList) {
                if (c4996b != null) {
                    c4996b.m22860s();
                }
            }
            if (iM22848b >= 10) {
                ArrayList arrayList2 = new ArrayList(C4993c.this.f23865b);
                C4993c.this.f23865b.clear();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C4996b) it.next()).m22860s();
                }
                return;
            }
            Iterator it2 = C4993c.this.f23865b.iterator();
            while (it2.hasNext()) {
                C4996b c4996b2 = (C4996b) it2.next();
                if (c4996b2 != null && c4996b2.m22858q()) {
                    c4996b2.m22859r();
                    it2.remove();
                }
            }
        }
    }

    public C4993c() {
        a aVar = new a();
        this.f23866c = aVar;
        TTSPlayerControl.addTTSPlayStateListener(aVar);
    }

    /* JADX INFO: renamed from: b */
    public static int m22848b() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(25, bundle);
        int i10 = bundle.getInt("unTime");
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("behavRulesBNAsrProrityStratgy", "getNextActionTime(), time = " + i10);
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22850a(C4996b c4996b) {
        if (c4996b == null || this.f23865b.contains(c4996b)) {
            return false;
        }
        return this.f23865b.add(c4996b);
    }

    /* JADX INFO: renamed from: c */
    public void m22852c(C4996b c4996b) {
        this.f23864a.remove(c4996b);
    }

    /* JADX INFO: renamed from: d */
    public void m22853d(C4996b c4996b) {
        this.f23865b.remove(c4996b);
    }

    /* JADX INFO: renamed from: a */
    public static C4993c m22846a() {
        if (f23863d == null) {
            f23863d = new C4993c();
        }
        return f23863d;
    }

    /* JADX INFO: renamed from: b */
    public void m22851b(C4996b c4996b) {
        if (c4996b == null || this.f23864a.contains(c4996b)) {
            return;
        }
        this.f23864a.add(c4996b);
    }
}
