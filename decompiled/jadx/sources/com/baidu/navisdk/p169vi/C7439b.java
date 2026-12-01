package com.baidu.navisdk.p169vi;

import android.os.Bundle;
import android.os.Handler;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.vi.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7439b {

    /* JADX INFO: renamed from: a */
    private static final String f35627a = "b";

    /* JADX INFO: renamed from: b */
    private static Map<Integer, Set<Handler>> f35628b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static Map<Integer, Set<Handler>> f35629c = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m39154a(int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35627a, "dispatchMessage --> what = " + i10 + ", arg1 = " + i11 + ", arg2 = " + i12);
        }
        if (i10 <= 4096) {
            return;
        }
        Bundle bundleM39153b = C7438a.m39153b(i10);
        synchronized (f35629c) {
            Set<Handler> set = f35629c.get(Integer.valueOf(i10));
            if (set != null) {
                for (Handler handler : set) {
                    if (handler != null) {
                        try {
                            handler.sendMessage(handler.obtainMessage(i10, i11, i12, bundleM39153b));
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            }
        }
        synchronized (f35628b) {
            Set<Handler> set2 = f35628b.get(Integer.valueOf(i10));
            if (set2 != null) {
                for (Handler handler2 : set2) {
                    if (handler2 != null) {
                        try {
                            handler2.sendMessage(handler2.obtainMessage(i10, i11, i12, bundleM39153b));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m39158b(Handler handler, Collection<Integer> collection) {
        if (handler == null || collection == null) {
            return;
        }
        for (Integer num : collection) {
            if (num != null) {
                synchronized (f35629c) {
                    try {
                        Set<Handler> set = f35629c.get(num);
                        if (set != null) {
                            set.add(handler);
                        } else {
                            HashSet hashSet = new HashSet();
                            hashSet.add(handler);
                            f35629c.put(num, hashSet);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m39160c(Handler handler, Collection<Integer> collection) {
        if (handler == null || collection == null) {
            return;
        }
        for (Integer num : collection) {
            if (num != null) {
                synchronized (f35628b) {
                    try {
                        Set<Handler> set = f35628b.get(num);
                        if (set != null) {
                            set.remove(handler);
                            if (set.isEmpty()) {
                                f35628b.remove(num);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                synchronized (f35629c) {
                    try {
                        Set<Handler> set2 = f35629c.get(num);
                        if (set2 != null) {
                            set2.remove(handler);
                            if (set2.isEmpty()) {
                                f35629c.remove(num);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m39159b(AbstractHandlerC4544d abstractHandlerC4544d) {
        if (abstractHandlerC4544d != null) {
            m39160c(abstractHandlerC4544d, abstractHandlerC4544d.getInterests());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39155a(Handler handler, Collection<Integer> collection) {
        if (handler == null || collection == null) {
            return;
        }
        for (Integer num : collection) {
            if (num != null) {
                synchronized (f35628b) {
                    try {
                        Set<Handler> set = f35628b.get(num);
                        if (set != null) {
                            set.add(handler);
                        } else {
                            HashSet hashSet = new HashSet();
                            hashSet.add(handler);
                            f35628b.put(num, hashSet);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39156a(AbstractHandlerC4544d abstractHandlerC4544d) {
        if (abstractHandlerC4544d != null) {
            m39155a(abstractHandlerC4544d, abstractHandlerC4544d.getInterests());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39157a(AbstractHandlerC4544d abstractHandlerC4544d, int i10) {
        if (abstractHandlerC4544d != null) {
            if (i10 == 0) {
                m39158b(abstractHandlerC4544d, abstractHandlerC4544d.getInterests());
            } else {
                m39155a(abstractHandlerC4544d, abstractHandlerC4544d.getInterests());
            }
        }
    }
}
