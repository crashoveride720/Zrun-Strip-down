package com.baidu.navisdk.module.performance.memory;

import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.comapi.trajectory.EnumC4607k;
import com.baidu.navisdk.comapi.trajectory.EnumC4608l;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.performance.memory.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5206a {

    /* JADX INFO: renamed from: g */
    private static C5206a f25381g;

    /* JADX INFO: renamed from: c */
    private boolean f25384c;

    /* JADX INFO: renamed from: f */
    private final Handler f25387f;

    /* JADX INFO: renamed from: a */
    private boolean f25382a = false;

    /* JADX INFO: renamed from: b */
    private int f25383b = -1;

    /* JADX INFO: renamed from: d */
    public boolean f25385d = C5044f.m23195c().f24119c.f24267O;

    /* JADX INFO: renamed from: e */
    public boolean f25386e = C5044f.m23195c().f24119c.f24268P;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.performance.memory.a$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            switch (message.what) {
                case 701:
                    if (C5206a.this.f25382a) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("BNMemoryManager", "handle MSG_RELEASE_GRAPHIC_MEMORY-> mRecyclerMapMemory:" + C5206a.this.f25386e);
                        }
                        C5206a.this.m24657c();
                        C5206a.this.m24661e();
                    }
                    break;
                case 702:
                    if (C5206a.this.f25382a) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("BNMemoryManager", "handle MSG_RELEASE_ROUTE_RESULT_PAGE_MEMORY-> mRecyclerMapMemory:" + C5206a.this.f25386e);
                        }
                        C5206a.this.m24652a(1);
                    }
                    break;
                case 703:
                    if (C5206a.this.f25382a && C5206a.this.f25385d) {
                        boolean zM25910a = C5388a.m25907f().m25910a(EnumC4608l.TRAJECTORY_FROM_NAVI, EnumC4607k.END_RECORD_REASON_OTHER);
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("BNMemoryManager", "handle MSG_CALC_ENTER_NAVI_RESULT_PAGE-> ret=" + zM25910a);
                        }
                        C5206a c5206a = C5206a.this;
                        if (!zM25910a) {
                            c5206a.m24659d();
                        } else {
                            c5206a.m24652a(2);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public C5206a() {
        boolean z10 = C5044f.m23195c().f24119c.f24269Q;
        this.f25387f = new a("BNMemoryManager");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24652a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMemoryManager", "releaseRouteResultPageMemory-> releaseLevel=" + i10 + ", mVehicleType=" + this.f25383b + ", isHicar=" + this.f25384c);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C5206a m24655b() {
        if (f25381g == null) {
            synchronized (C5206a.class) {
                try {
                    if (f25381g == null) {
                        f25381g = new C5206a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25381g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m24657c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMemoryManager", "releaseGraphicMemory-> mRecyclerMapMemory:" + this.f25386e);
        }
        if (this.f25386e) {
            C4666b.m21064g0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m24659d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMemoryManager", "sendCalcEnterNaviResultPageMsg-> mReleaseCarRoutePageSwitch:" + this.f25385d);
        }
        if (this.f25385d) {
            this.f25387f.sendEmptyMessageDelayed(703, 60000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m24661e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMemoryManager", "sendReleaseGraphicMemoryMsg-> mRecyclerMapMemory:" + this.f25386e);
        }
        if (this.f25386e) {
            this.f25387f.sendEmptyMessageDelayed(701, 300000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24663a(int i10, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMemoryManager", "onNaviBegin->vehicle=" + i10);
        }
        this.f25383b = i10;
        this.f25382a = true;
        this.f25384c = z10;
        m24661e();
        m24659d();
    }

    /* JADX INFO: renamed from: a */
    public void m24662a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMemoryManager", "onNaviEnd->");
        }
        this.f25382a = false;
        this.f25383b = -1;
        this.f25384c = false;
        this.f25387f.removeMessages(701);
        this.f25387f.removeMessages(703);
    }
}
