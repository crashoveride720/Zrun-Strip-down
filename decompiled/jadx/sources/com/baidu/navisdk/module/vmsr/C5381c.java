package com.baidu.navisdk.module.vmsr;

import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4763k;
import com.baidu.navisdk.framework.vmsr.C4783c;
import com.baidu.navisdk.framework.vmsr.C4794n;
import com.baidu.navisdk.framework.vmsr.C4799s;
import com.baidu.navisdk.framework.vmsr.InterfaceC4793m;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.LightNaviStatItem;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.vmsr.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5381c implements InterfaceC4793m, InterfaceC5379a {

    /* JADX INFO: renamed from: h */
    public static boolean f26314h = true;

    /* JADX INFO: renamed from: i */
    public static boolean f26315i = false;

    /* JADX INFO: renamed from: j */
    public static boolean f26316j = false;

    /* JADX INFO: renamed from: k */
    private static InterfaceC5379a f26317k;

    /* JADX INFO: renamed from: c */
    private C4799s f26320c;

    /* JADX INFO: renamed from: a */
    private int f26318a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f26319b = false;

    /* JADX INFO: renamed from: d */
    private int f26321d = 0;

    /* JADX INFO: renamed from: e */
    private int f26322e = 0;

    /* JADX INFO: renamed from: f */
    private int f26323f = 0;

    /* JADX INFO: renamed from: g */
    private AbstractHandlerC7427b f26324g = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vmsr.c$a */
    public class a extends AbstractHandlerC7427b {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4427);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) throws Throwable {
            String str;
            InterfaceC4733n interfaceC4733nMo21250c0;
            int i10 = message.what;
            if (i10 == 1) {
                C5381c.this.m25825h();
                return;
            }
            if (i10 != 4427) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "MSG_NAVI_Type_HARControl :" + message.arg1 + ",arg2:" + message.arg2);
                C4751a c4751aM21395a = C4751a.m21395a();
                StringBuilder sb2 = new StringBuilder("引擎消息=");
                sb2.append(message.arg1);
                c4751aM21395a.m21403a(new C4763k("Vmsr", sb2.toString()));
            }
            int i11 = message.arg1;
            if (i11 == 1) {
                C5381c.this.m25828d();
                return;
            }
            if (i11 == 0) {
                C5381c.this.mo25817c();
                return;
            }
            if (i11 == 2) {
                int i12 = message.arg2;
                if (i12 == 1) {
                    C5381c.m25818a(C5381c.this);
                } else if (i12 == 2) {
                    C5381c.m25819b(C5381c.this);
                } else if (i12 == 3) {
                    C5381c.m25820c(C5381c.this);
                }
                if (LogUtil.LOGGABLE) {
                    int i13 = message.arg2;
                    if (i13 == 1) {
                        str = "码表非0";
                    } else if (i13 == 2) {
                        str = "车标提前";
                    } else {
                        str = i13 == 3 ? "误偏航" : "";
                    }
                    LogUtil.m37974e("Vmsr", "MSG_NAVI_Type_HARControl :".concat(str));
                    C4751a.m21395a().m21403a(new C4763k("Vmsr", str));
                    AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
                    if (abstractC4714bM21157g == null || (interfaceC4733nMo21250c0 = abstractC4714bM21157g.mo21250c0()) == null) {
                        return;
                    }
                    interfaceC4733nMo21250c0.mo21342a(0, 5, str);
                }
            }
        }
    }

    private C5381c() {
    }

    /* JADX INFO: renamed from: e */
    private int m25822e() {
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            return c4799s.m21650a().f22584r;
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC5379a m25823f() {
        if (f26317k == null) {
            synchronized (C5381c.class) {
                try {
                    if (f26317k == null) {
                        f26317k = new C5381c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f26317k;
    }

    /* JADX INFO: renamed from: g */
    private int m25824g() {
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            return c4799s.m21654b().f22584r;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m25825h() throws Throwable {
        m25827j();
        if (!this.f26320c.m21654b().f22560b) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "cloud is close");
                return;
            }
            return;
        }
        this.f26321d = 0;
        this.f26322e = 0;
        this.f26323f = 0;
        this.f26320c.m21654b().f22565d0 = f26315i;
        this.f26320c.m21650a().f22565d0 = f26315i;
        this.f26320c.m21653a(this);
        this.f26320c.m21658f();
        C7439b.m39156a(this.f26324g);
    }

    /* JADX INFO: renamed from: i */
    private void m25826i() {
        C7439b.m39159b(this.f26324g);
        C4799s c4799s = this.f26320c;
        if (c4799s == null) {
            return;
        }
        C4794n c4794nM21654b = c4799s.m21654b();
        C4783c c4783cM21650a = this.f26320c.m21650a();
        if (c4794nM21654b == null) {
            return;
        }
        C7411b.m39083r().m39087a("3.z.1.9", this.f26321d + "", this.f26322e + "", this.f26323f + "");
        C7411b.m39083r().m39086a("3.z.1.10", m25824g() + "", m25822e() + "");
        InterfaceC4705a interfaceC4705aM21158h = C4678c.m21147p().m21158h();
        if (interfaceC4705aM21158h == null || !interfaceC4705aM21158h.mo21228u0()) {
            ProNaviStatItem.m38884L().f35372k0 = c4794nM21654b.f22581o;
            ProNaviStatItem.m38884L().f35374l0 = c4794nM21654b.f22582p;
            ProNaviStatItem.m38884L().f35376m0 = c4794nM21654b.f22580n;
            ProNaviStatItem.m38884L().f35378n0 = c4794nM21654b.f22583q;
            ProNaviStatItem.m38884L().f35380o0 = c4794nM21654b.f22584r;
            ProNaviStatItem.m38884L().f35382p0 = c4794nM21654b.f22585s;
            ProNaviStatItem.m38884L().f35384q0 = c4794nM21654b.f22586t;
            ProNaviStatItem.m38884L().f35386r0 = c4794nM21654b.f22587u;
            ProNaviStatItem.m38884L().f35388s0 = c4794nM21654b.f22588v;
            ProNaviStatItem.m38884L().f35390t0 = c4794nM21654b.f22589w;
            ProNaviStatItem.m38884L().f35392u0 = c4794nM21654b.f22590x;
            if (c4783cM21650a != null) {
                ProNaviStatItem.m38884L().f35394v0 = c4783cM21650a.f22584r;
                ProNaviStatItem.m38884L().f35396w0 = c4783cM21650a.f22585s;
                ProNaviStatItem.m38884L().f35398x0 = c4783cM21650a.f22583q;
                if (c4783cM21650a.f22584r > 50 && c4783cM21650a.f22535D > 0) {
                    ProNaviStatItem.m38884L().f35323E0 = (c4783cM21650a.f22536E * 100) / c4783cM21650a.f22535D;
                }
                if (c4783cM21650a.f22584r > 50) {
                    ProNaviStatItem.m38884L().f35319C0 = ((c4783cM21650a.f22584r - c4783cM21650a.f22585s) * 100) / c4783cM21650a.f22584r;
                }
            }
            ProNaviStatItem.m38884L().f35400y0 = c4794nM21654b.f22536E + (c4783cM21650a == null ? 0 : c4783cM21650a.f22536E);
            ProNaviStatItem.m38884L().f35402z0 = c4794nM21654b.f22535D + (c4783cM21650a == null ? 0 : c4783cM21650a.f22535D);
            ProNaviStatItem.m38884L().f35315A0 = c4794nM21654b.f22539H;
            if (c4794nM21654b.f22584r > 50 && c4794nM21654b.f22535D > 0) {
                ProNaviStatItem.m38884L().f35321D0 = (c4794nM21654b.f22536E * 100) / c4794nM21654b.f22535D;
            }
            if (c4794nM21654b.f22584r > 50) {
                ProNaviStatItem.m38884L().f35317B0 = ((c4794nM21654b.f22584r - c4794nM21654b.f22585s) * 100) / c4794nM21654b.f22584r;
            }
            ProNaviStatItem.m38884L().f35325F0 = this.f26321d;
            ProNaviStatItem.m38884L().f35327G0 = this.f26322e;
            ProNaviStatItem.m38884L().f35329H0 = this.f26323f;
        } else {
            LightNaviStatItem.m38873s().f35268Q = c4794nM21654b.f22581o;
            LightNaviStatItem.m38873s().f35269R = c4794nM21654b.f22582p;
            LightNaviStatItem.m38873s().f35270S = c4794nM21654b.f22580n;
            LightNaviStatItem.m38873s().f35271T = c4794nM21654b.f22583q;
            LightNaviStatItem.m38873s().f35272U = c4794nM21654b.f22584r;
            LightNaviStatItem.m38873s().f35273V = c4794nM21654b.f22585s;
            LightNaviStatItem.m38873s().f35274W = c4794nM21654b.f22586t;
            LightNaviStatItem.m38873s().f35275X = c4794nM21654b.f22587u;
            LightNaviStatItem.m38873s().f35276Y = c4794nM21654b.f22588v;
            LightNaviStatItem.m38873s().f35277Z = c4794nM21654b.f22589w;
            LightNaviStatItem.m38873s().f35278a0 = c4794nM21654b.f22590x;
            if (c4783cM21650a != null) {
                LightNaviStatItem.m38873s().f35279b0 = c4783cM21650a.f22584r;
                LightNaviStatItem.m38873s().f35280c0 = c4783cM21650a.f22585s;
                LightNaviStatItem.m38873s().f35281d0 = c4783cM21650a.f22583q;
                if (c4783cM21650a.f22584r > 50) {
                    LightNaviStatItem.m38873s().f35286i0 = ((c4783cM21650a.f22584r - c4783cM21650a.f22585s) * 100) / c4783cM21650a.f22584r;
                }
                if (c4783cM21650a.f22584r > 50 && c4783cM21650a.f22535D > 0) {
                    LightNaviStatItem.m38873s().f35290k0 = (c4783cM21650a.f22536E * 100) / c4783cM21650a.f22535D;
                }
            }
            LightNaviStatItem.m38873s().f35282e0 = c4794nM21654b.f22536E + (c4783cM21650a == null ? 0 : c4783cM21650a.f22536E);
            LightNaviStatItem.m38873s().f35283f0 = c4794nM21654b.f22535D + (c4783cM21650a == null ? 0 : c4783cM21650a.f22535D);
            LightNaviStatItem.m38873s().f35284g0 = c4794nM21654b.f22539H;
            if (c4794nM21654b.f22584r > 50 && c4794nM21654b.f22535D > 0) {
                LightNaviStatItem.m38873s().f35288j0 = (c4794nM21654b.f22536E * 100) / c4794nM21654b.f22535D;
            }
            if (c4794nM21654b.f22584r > 50) {
                LightNaviStatItem.m38873s().f35285h0 = ((c4794nM21654b.f22584r - c4794nM21654b.f22585s) * 100) / c4794nM21654b.f22584r;
            }
            LightNaviStatItem.m38873s().f35292l0 = this.f26321d;
            LightNaviStatItem.m38873s().f35294m0 = this.f26322e;
            LightNaviStatItem.m38873s().f35296n0 = this.f26323f;
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("Main mStopSampleFailTimes:");
            sb2.append(c4794nM21654b.f22581o);
            sb2.append("\nMain mMoveSampleFailTimes:");
            sb2.append(c4794nM21654b.f22582p);
            sb2.append("\nMain mModelTrainTimes:");
            sb2.append(c4794nM21654b.f22580n);
            sb2.append("\nMain mTrainFailTimes:");
            sb2.append(c4794nM21654b.f22583q);
            sb2.append("\nMain mInferTimes:");
            sb2.append(c4794nM21654b.f22584r);
            sb2.append("\nMain mInferFailTimes:");
            sb2.append(c4794nM21654b.f22585s);
            sb2.append("\nMain mOpenGpsCount:");
            sb2.append(c4794nM21654b.f22538G);
            sb2.append("\nMain mRecallTimes:");
            sb2.append(c4794nM21654b.f22586t);
            sb2.append("\nMain mGpsStopTimesInInfer:");
            sb2.append(c4794nM21654b.f22537F);
            sb2.append("\nMain mStopInferTimes:");
            sb2.append(c4794nM21654b.f22535D);
            sb2.append("\nMain mStopRightTimes:");
            sb2.append(c4794nM21654b.f22536E);
            sb2.append("\nAux mInferTimes:");
            sb2.append(c4783cM21650a == null ? 0 : c4783cM21650a.f22584r);
            sb2.append("\nAux mInferFailTimes:");
            sb2.append(c4783cM21650a == null ? 0 : c4783cM21650a.f22585s);
            sb2.append("\nAux mGpsStopTimesInInfer:");
            sb2.append(c4783cM21650a == null ? 0 : c4783cM21650a.f22537F);
            sb2.append("\nAux mStopInferTimes:");
            sb2.append(c4783cM21650a == null ? 0 : c4783cM21650a.f22535D);
            sb2.append("\nAux mStopRightTimes:");
            sb2.append(c4783cM21650a != null ? c4783cM21650a.f22536E : 0);
            LogUtil.m37974e("Vmsr", "nav end vmsr result:".concat(sb2.toString()));
        }
        this.f26320c.m21660h();
        this.f26320c.m21662j();
    }

    /* JADX INFO: renamed from: j */
    private void m25827j() {
        C4799s c4799s;
        if (C5044f.m23195c().f24123e == null || (c4799s = this.f26320c) == null) {
            return;
        }
        C4794n c4794nM21654b = c4799s.m21654b();
        if (c4794nM21654b != null) {
            c4794nM21654b.f22560b = C5044f.m23195c().f24123e.f24397a;
            c4794nM21654b.f22566e = C5044f.m23195c().f24123e.f24402f;
            c4794nM21654b.f22568f = C5044f.m23195c().f24123e.f24401e;
            c4794nM21654b.f22562c = C5044f.m23195c().f24123e.f24398b;
            c4794nM21654b.f22570g = C5044f.m23195c().f24123e.f24400d;
            c4794nM21654b.f22564d = C5044f.m23195c().f24123e.f24399c;
            c4794nM21654b.f22577k = C5044f.m23195c().f24123e.f24403g;
        }
        C4783c c4783cM21650a = this.f26320c.m21650a();
        if (c4783cM21650a != null) {
            c4783cM21650a.f22560b = C5044f.m23195c().f24123e.f24397a;
            c4783cM21650a.f22566e = C5044f.m23195c().f24123e.f24402f;
            c4783cM21650a.f22568f = C5044f.m23195c().f24123e.f24401e;
            c4783cM21650a.f22562c = C5044f.m23195c().f24123e.f24398b;
            c4783cM21650a.f22570g = C5044f.m23195c().f24123e.f24400d;
            c4783cM21650a.f22564d = C5044f.m23195c().f24123e.f24399c;
            c4783cM21650a.f22577k = C5044f.m23195c().f24123e.f24404h;
            c4783cM21650a.f22578l = C5044f.m23195c().f24123e.f24405i;
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21585a(int i10) {
        String str;
        if (this.f26320c == null) {
            return;
        }
        JNIGuidanceControl.getInstance().triggerVmsrResult(i10);
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g != null && abstractC4714bM21157g.mo21251y0()) {
            C5367a.m25760e(i10);
        }
        if (LogUtil.LOGGABLE) {
            float fM21655c = this.f26320c.m21655c();
            boolean zMo21544a = this.f26320c.m21654b().mo21544a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(zMo21544a ? "Main " : "Aux ");
            sb2.append(" onPredictResult jni:");
            sb2.append(i10);
            LogUtil.m37974e("Vmsr", sb2.toString());
            if (i10 == 1) {
                str = "未准备好";
            } else if (i10 == 2) {
                str = "不确定";
            } else if (i10 == 4) {
                str = "INVALID";
            } else if (i10 == 8) {
                str = "运动";
            } else if (i10 == 16) {
                str = "缓行";
            } else if (i10 == 32) {
                str = "静止";
            } else if (i10 == 64) {
                str = "AUX_未准备好";
            } else if (i10 == 128) {
                str = "AUX_不确定";
            } else if (i10 == 256) {
                str = "AUX_INVALID";
            } else if (i10 == 512) {
                str = "AUX_运动";
            } else if (i10 == 1024) {
                str = "AUX_缓行";
            } else if (i10 != 2048) {
                str = i10 + "";
            } else {
                str = "AUX_静止";
            }
            if (i10 == 32 || i10 == 2048 || i10 == 8 || i10 == 512 || i10 == 16 || i10 == 1024) {
                return;
            }
            C4751a.m21395a().m21403a(new C4763k("Vmsr", "[" + fM21655c + "]预测状态：" + str));
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: b */
    public void mo21591b(int i10) {
        String str;
        if (LogUtil.LOGGABLE) {
            switch (i10) {
                case 0:
                    str = "采集数据开始";
                    break;
                case 1:
                    str = "采集数据结束";
                    break;
                case 2:
                    str = "自动训练开启";
                    break;
                case 3:
                    str = "自动训练结束";
                    break;
                case 4:
                case 14:
                case 15:
                case 20:
                default:
                    str = "" + i10;
                    break;
                case 5:
                    str = "静态数据OK";
                    break;
                case 6:
                    str = "动态数据OK";
                    break;
                case 7:
                    str = "使用上次保存模型";
                    break;
                case 8:
                    str = "姿态变化超过阈值";
                    break;
                case 9:
                    str = "第一次校验开始";
                    break;
                case 10:
                    str = "第一次校验结束";
                    break;
                case 11:
                    str = "第一次校验失败";
                    break;
                case 12:
                    str = "第一次校验成功";
                    break;
                case 13:
                    str = "第一次校验静态成功";
                    break;
                case 16:
                    str = "周期性校验失败";
                    break;
                case 17:
                    str = "周期性校验成功";
                    break;
                case 18:
                    str = "周期性校验静态成功";
                    break;
                case 19:
                    str = "周期性校验动态成功";
                    break;
                case 21:
                    str = "复杂模型开始工作";
                    break;
                case 22:
                    str = "简单模型开始工作";
                    break;
            }
            LogUtil.m37974e("Vmsr", "onMsg :" + i10);
            C4799s c4799s = this.f26320c;
            if (c4799s != null) {
                str = "[" + c4799s.m21655c() + "]" + str;
            }
            C4751a.m21395a().m21403a(new C4763k("Vmsr", str));
        }
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    /* JADX INFO: renamed from: c */
    public void mo25817c() {
        C7411b.m39083r().m39086a("3.z.1.8", m25824g() + "", m25822e() + "");
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            c4799s.m21661i();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m25828d() {
        C7411b.m39083r().m39086a("3.z.1.7", m25824g() + "", m25822e() + "");
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            c4799s.m21659g();
        }
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    public void onBackground() {
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            c4799s.m21656d();
        }
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    public void onKeyDown(int i10, KeyEvent keyEvent) {
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            c4799s.m21652a(i10, keyEvent);
        }
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    public void onLocationChange(C4906l c4906l) {
        C4799s c4799s = this.f26320c;
        if (c4799s == null || c4906l == null || c4906l.f23368k != 1) {
            return;
        }
        boolean z10 = this.f26319b;
        float f10 = c4906l.f23360c;
        if (z10) {
            c4799s.m21651a(f10, 10.0f, 10);
        } else {
            c4799s.m21651a(f10, c4906l.f23363f, c4906l.f23364g);
        }
        if (f26316j) {
            if (!this.f26320c.m21654b().m21571i() || Math.round(c4906l.f23360c) < 0 || c4906l.f23360c > 1.0f) {
                this.f26318a = 0;
            } else {
                this.f26318a++;
            }
            if (this.f26318a > 5) {
                mo25817c();
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38123e()) {
                    enumC7268i.m38127g("mGPSStopTimes > 5 stop predict");
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m25820c(C5381c c5381c) {
        int i10 = c5381c.f26323f;
        c5381c.f26323f = i10 + 1;
        return i10;
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    /* JADX INFO: renamed from: b */
    public void mo25816b() {
        C4799s c4799s = this.f26320c;
        if (c4799s != null) {
            c4799s.m21657e();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m25819b(C5381c c5381c) {
        int i10 = c5381c.f26322e;
        c5381c.f26322e = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m25818a(C5381c c5381c) {
        int i10 = c5381c.f26321d;
        c5381c.f26321d = i10 + 1;
        return i10;
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    /* JADX INFO: renamed from: a */
    public synchronized void mo25814a(Context context) {
        try {
            if (f26314h) {
                if (this.f26320c == null) {
                    this.f26320c = new C4799s(context);
                }
                this.f26324g.removeMessages(1);
                this.f26324g.sendEmptyMessageDelayed(1, 10000L);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    /* JADX INFO: renamed from: a */
    public void mo25813a() {
        this.f26324g.removeMessages(1);
        m25826i();
    }

    @Override // com.baidu.navisdk.module.vmsr.InterfaceC5379a
    /* JADX INFO: renamed from: a */
    public void mo25815a(boolean z10) {
        this.f26319b = z10;
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21590a(boolean z10, float f10) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z10 ? "训练成功" : "训练失败");
            sb2.append(" 误差：");
            sb2.append(f10);
            C4751a.m21395a().m21403a(new C4763k("Vmsr", sb2.toString()));
        }
        ProNaviStatItem.m38884L().m38908d(this.f26320c.m21654b().f22579m);
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21589a(int i10, boolean z10) {
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21586a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            C4751a.m21395a().m21403a(new C4763k("Vmsr", "错误：" + i11));
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "错误：" + i11);
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21587a(int i10, String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onMsg :" + str);
            C4799s c4799s = this.f26320c;
            if (c4799s != null) {
                str = "[" + c4799s.m21655c() + "]" + str;
            }
            C4751a.m21395a().m21403a(new C4763k("Vmsr", str));
        }
    }

    @Override // com.baidu.navisdk.framework.vmsr.InterfaceC4793m
    /* JADX INFO: renamed from: a */
    public void mo21588a(int i10, String str, String str2, String str3) {
        if (i10 == 1) {
            C7411b.m39083r().m39087a("3.z.1.1", str, str2, str3);
            return;
        }
        if (i10 == 2) {
            C7411b.m39083r().m39087a("3.z.1.2", str, str2, str3);
            return;
        }
        if (i10 == 3) {
            C7411b.m39083r().m39087a("3.z.1.3", str, str2, str3);
        } else if (i10 == 5) {
            C7411b.m39083r().m39087a("3.z.1.5", str, str2, str3);
        } else {
            if (i10 != 6) {
                return;
            }
            C7411b.m39083r().m39087a("3.z.1.6", str, str2, str3);
        }
    }
}
