package com.baidu.platform.comapi.walknavi.fsm;

import android.util.Log;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p183d.C7703a;

/* JADX INFO: loaded from: classes3.dex */
public class WGuideFSM extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private String f37395a;

    /* JADX INFO: renamed from: b */
    private String f37396b;

    /* JADX INFO: renamed from: c */
    private String f37397c;

    public WGuideFSM() {
        setInitialState("Entry");
        this.f37397c = this.f37395a;
        FSMTable.initTransition();
    }

    /* JADX INFO: renamed from: a */
    private void m41180a(String str, String str2) {
        try {
            Class<?> cls = Class.forName(RGState.PACKAGE_NAME + "." + RGState.CLASS_PREFIX + str);
            cls.getMethod(str2, null).invoke(cls.newInstance(), null);
        } catch (Exception e10) {
            Log.e(WGuideFSM.class.getName(), e10.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private String m41181b(String str) {
        if (RGFSMTable.FsmState.BrowseMap.equals(str)) {
            return this.f37397c;
        }
        return null;
    }

    public static void restoreZoomLevel() {
        int i10 = C7703a.f37370b;
        if (i10 < 15) {
            i10 = 15;
        } else if (i10 > 20) {
            i10 = 19;
        }
        C7703a.f37370b = i10;
    }

    public static void saveZoomLevel() {
        int iM42443g = (int) C7699b.m41013m().m41117s().m42443g();
        if (iM42443g < 15) {
            iM42443g = 15;
        } else if (iM42443g > 20) {
            iM42443g = 19;
        }
        C7703a.f37370b = iM42443g;
    }

    public String getCurrentEvent() {
        return this.f37396b;
    }

    public String getCurrentState() {
        return this.f37395a;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        FSMTable.release();
    }

    public synchronized void run(String str) {
        try {
            String str2 = this.f37395a;
            String strQueryDestState = FSMTable.queryDestState(str2, str);
            if (strQueryDestState != null) {
                this.f37396b = str;
                if (RGFSMTable.FsmState.BACK.equals(strQueryDestState)) {
                    strQueryDestState = m41181b(str2);
                }
                m41180a(str2, "exit");
                m41180a(strQueryDestState, "enter");
                m41180a(strQueryDestState, "excute");
                this.f37395a = strQueryDestState;
                m41179a(strQueryDestState);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void runCurrentState() {
        if (!this.f37395a.equalsIgnoreCase("Entry")) {
            m41180a(this.f37395a, "excute");
        }
    }

    public synchronized void runEntryState() {
        try {
            if (C7699b.m41013m().m41118t() == 4) {
                this.f37395a = "SegEntry";
            } else {
                this.f37395a = "Entry";
            }
            m41180a(this.f37395a, "excute");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setInitialState(String str) {
        this.f37395a = str;
    }

    /* JADX INFO: renamed from: a */
    private void m41179a(String str) {
        if (RGFSMTable.FsmState.North2D.equals(str)) {
            this.f37397c = RGFSMTable.FsmState.North2D;
        } else if (RGFSMTable.FsmState.Car3D.equals(str) || "Entry".equals(str)) {
            this.f37397c = RGFSMTable.FsmState.Car3D;
        }
    }
}
