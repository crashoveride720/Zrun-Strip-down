package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.InterfaceC11981d;

/* JADX INFO: loaded from: classes3.dex */
public class Defcon implements InterfaceC11981d {
    private static final int LEVEL_0 = 0;
    private static final int LEVEL_1 = 1;
    private static final int LEVEL_2 = 2;
    private static final int LEVEL_3 = 3;
    private static final long MILLIS_24_HOURS = 86400000;
    private static final long MILLIS_4_HOURS = 14400000;
    private static final long MILLIS_8_HOURS = 28800000;
    private static Defcon instanse;
    private int mLevel = 0;

    private Defcon() {
    }

    public static synchronized Defcon getService(Context context) {
        try {
            if (instanse == null) {
                instanse = new Defcon();
                instanse.setLevel(Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", "0")).intValue());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instanse;
    }

    public int getLevel() {
        return this.mLevel;
    }

    public long getReqInterval() {
        int i10 = this.mLevel;
        if (i10 == 1) {
            return MILLIS_4_HOURS;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0L : 86400000L;
        }
        return MILLIS_8_HOURS;
    }

    public long getRetryInterval() {
        return this.mLevel == 0 ? 0L : 300000L;
    }

    public boolean isOpen() {
        return this.mLevel != 0;
    }

    @Override // com.umeng.commonsdk.statistics.internal.InterfaceC11981d
    public void onImprintChanged(ImprintHandler.C11964a c11964a) {
        setLevel(Integer.valueOf(c11964a.m65665a("defcon", String.valueOf(0))).intValue());
    }

    public void setLevel(int i10) {
        if (i10 < 0 || i10 > 3) {
            return;
        }
        this.mLevel = i10;
    }
}
