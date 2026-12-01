package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class vv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Map f58774f;

    /* JADX INFO: renamed from: g */
    public final ju3 f58775g;

    /* JADX INFO: renamed from: h */
    public final DisplayMetrics f58776h;

    public vv3(C9497to c9497to, ju3 ju3Var, Map map, DisplayMetrics displayMetrics, a34 a34Var) {
        super("c0TU4lHC6C/bYaxtEE8QAGFBQIOX7tyE0z3SjGdPT1bW1Qfj9M5EcfzuP8CVO/cl", "GjUHf8W4qgMpLi/PmWNPmz4KkSyD9W0awPw3Lg5XxT0=", c9497to, ju3Var, a34Var.m46005a(123));
        this.f58775g = ju3Var;
        this.f58774f = map;
        this.f58776h = displayMetrics;
    }

    /* JADX INFO: renamed from: b */
    public static long m57173b(double d10, DisplayMetrics displayMetrics) {
        return Math.round(d10 / ((double) displayMetrics.density));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57174c(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == LlmConfig.TEMPERATURE_MIN) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr;
        Map map = this.f58774f;
        MotionEvent motionEvent = (MotionEvent) map.get("nv");
        try {
            DisplayMetrics displayMetrics = this.f58776h;
            Object[] objArr2 = (Object[]) method.invoke("", motionEvent, displayMetrics);
            if (objArr2 == null) {
                throw null;
            }
            C9423rp c9423rpM55769f0 = C9460sp.m55769f0();
            Object obj = objArr2[0];
            if (obj != null && objArr2[1] != null) {
                c9423rpM55769f0.m55186A(((Long) obj).longValue());
                c9423rpM55769f0.m55187B(((Long) objArr2[1]).longValue());
            }
            Object obj2 = objArr2[2];
            if (obj2 != null) {
                c9423rpM55769f0.m55194I(((Long) obj2).longValue());
            }
            Object obj3 = objArr2[3];
            if (obj3 != null) {
                c9423rpM55769f0.m55191F(((Long) obj3).longValue());
            }
            Object obj4 = objArr2[4];
            if (obj4 != null) {
                c9423rpM55769f0.m55188C(((Long) obj4).longValue());
            }
            Object obj5 = objArr2[5];
            if (obj5 != null) {
                c9423rpM55769f0.m55193H(((Long) obj5).longValue() != 0 ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
            }
            Object obj6 = objArr2[6];
            if (obj6 != null) {
                c9423rpM55769f0.m55196K(((Long) obj6).longValue());
            }
            Object obj7 = objArr2[7];
            if (obj7 != null) {
                c9423rpM55769f0.m55195J(((Long) obj7).longValue());
            }
            Object obj8 = objArr2[8];
            if (obj8 != null) {
                c9423rpM55769f0.m55197L(((Long) obj8).longValue() != 0 ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
            }
            synchronized (c9497to) {
                try {
                    Method methodMo51485a = this.f58775g.mo51485a("pDhnvyaBDukinBXEI62QosMjGrhZA5oC5BLbshq7BPBaZdUQ+Zk6vmntKPHVJRvU", "qKXwzXGF9Ij9Y7Vc/UEAIoTV3WJcIgBae3Cihs9xPIc=");
                    if (methodMo51485a == null || (objArr = (Object[]) methodMo51485a.invoke("", (MotionEvent) map.get("nv"), displayMetrics)) == null) {
                        throw null;
                    }
                    Object obj9 = objArr[r8];
                    if (obj9 != null) {
                        c9497to.m56274u0(((Long) obj9).longValue());
                    }
                    Object obj10 = objArr[1];
                    if (obj10 != null) {
                        c9497to.m56275v0(((Long) obj10).longValue());
                    }
                    Object obj11 = objArr[2];
                    if (obj11 != null) {
                        c9497to.m56276w0(((Long) obj11).longValue());
                    }
                    Object obj12 = objArr[3];
                    if (obj12 != null) {
                        c9497to.m56233I0(((Long) obj12).longValue());
                    }
                    Object obj13 = objArr[4];
                    if (obj13 != null) {
                        c9497to.m56236K0(((Long) obj13).longValue());
                    }
                    at3 at3Var = (at3) map.get("oe");
                    if (at3Var != null) {
                        long j10 = at3Var.f43006a;
                        if (j10 > 0) {
                            c9497to.m56242N0(j10);
                        }
                        long j11 = at3Var.f43007b;
                        if (j11 > 0) {
                            c9497to.m56240M0(j11);
                        }
                        long j12 = at3Var.f43008c;
                        if (j12 > 0) {
                            c9497to.m56238L0(j12);
                        }
                        long j13 = at3Var.f43009d;
                        if (j13 > 0) {
                            c9497to.m56216A(j13);
                        }
                    }
                    at3 at3Var2 = (at3) map.get("oe");
                    if (at3Var2 != null && at3Var2.f43006a != 0 && m57174c(displayMetrics)) {
                        double d10 = at3Var2.f43012g;
                        if (displayMetrics == null) {
                            throw null;
                        }
                        c9423rpM55769f0.m55199N(m57173b(d10, displayMetrics));
                        c9423rpM55769f0.m55200O(m57173b(at3Var2.f43015j - at3Var2.f43013h, displayMetrics));
                        c9423rpM55769f0.m55201P(m57173b(at3Var2.f43016k - at3Var2.f43014i, displayMetrics));
                        c9423rpM55769f0.m55204S(m57173b(at3Var2.f43013h, displayMetrics));
                        c9423rpM55769f0.m55205T(m57173b(at3Var2.f43014i, displayMetrics));
                        MotionEvent motionEvent2 = (MotionEvent) map.get("nv");
                        if (motionEvent2 != null) {
                            long jM57173b = m57173b(((at3Var2.f43013h - at3Var2.f43015j) + motionEvent2.getRawX()) - motionEvent2.getX(), displayMetrics);
                            if (jM57173b != 0) {
                                c9423rpM55769f0.m55202Q(jM57173b);
                            }
                            long jM57173b2 = m57173b(((at3Var2.f43014i - at3Var2.f43016k) + motionEvent2.getRawY()) - motionEvent2.getY(), displayMetrics);
                            if (jM57173b2 != 0) {
                                c9423rpM55769f0.m55203R(jM57173b2);
                            }
                        }
                    }
                    c9497to.m56239M(c9423rpM55769f0);
                    bt3[] bt3VarArr = (bt3[]) map.get("ro");
                    if (bt3VarArr != null && m57174c(displayMetrics)) {
                        for (int i10 = 0; i10 <= bt3VarArr.length - 2; i10++) {
                            bt3 bt3Var = bt3VarArr[i10];
                            C9423rp c9423rpM55769f1 = C9460sp.m55769f0();
                            double d11 = bt3Var.f44720a;
                            if (displayMetrics == null) {
                                throw null;
                            }
                            c9423rpM55769f1.m55186A(m57173b(d11, displayMetrics));
                            c9423rpM55769f1.m55187B(m57173b(bt3Var.f44721b, displayMetrics));
                            c9497to.m56241N((C9460sp) c9423rpM55769f1.m48133v());
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } catch (Throwable th3) {
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            throw th3;
        }
    }
}
