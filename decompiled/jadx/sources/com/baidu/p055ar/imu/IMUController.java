package com.baidu.p055ar.imu;

import android.content.Context;
import android.hardware.SensorManager;
import com.baidu.p055ar.C3131fj;
import com.baidu.p055ar.C3132fk;
import com.baidu.p055ar.InterfaceC3125fe;
import com.baidu.p055ar.InterfaceC3129fi;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class IMUController implements InterfaceC3125fe {
    private static final String TAG = "IMUController";

    /* JADX INFO: renamed from: sv */
    private SensorManager f15256sv;

    /* JADX INFO: renamed from: sw */
    private HashMap<InterfaceC3129fi, C3131fj> f15257sw;

    @Override // com.baidu.p055ar.InterfaceC3125fe
    public void destroy() {
        HashMap<InterfaceC3129fi, C3131fj> map = this.f15257sw;
        if (map != null) {
            Iterator<C3131fj> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().stop();
            }
            this.f15257sw.clear();
            this.f15257sw = null;
        }
        this.f15256sv = null;
    }

    @Override // com.baidu.p055ar.InterfaceC3125fe
    public void setContext(Context context) {
        if (context != null) {
            this.f15256sv = (SensorManager) context.getSystemService(C11807bt.f67045ac);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3125fe
    public boolean start(C3132fk c3132fk, InterfaceC3129fi interfaceC3129fi) {
        if (this.f15256sv == null || c3132fk == null || interfaceC3129fi == null) {
            return false;
        }
        if (this.f15257sw == null) {
            this.f15257sw = new HashMap<>();
        }
        C3131fj c3131fj = this.f15257sw.get(interfaceC3129fi);
        if (c3131fj == null) {
            c3131fj = new C3131fj();
            this.f15257sw.put(interfaceC3129fi, c3131fj);
        }
        return c3131fj.m13711a(this.f15256sv, c3132fk, interfaceC3129fi);
    }

    @Override // com.baidu.p055ar.InterfaceC3125fe
    public void stop(InterfaceC3129fi interfaceC3129fi) {
        HashMap<InterfaceC3129fi, C3131fj> map;
        C3131fj c3131fjRemove;
        if (interfaceC3129fi == null || (map = this.f15257sw) == null || (c3131fjRemove = map.remove(interfaceC3129fi)) == null) {
            return;
        }
        c3131fjRemove.stop();
    }
}
