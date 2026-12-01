package com.umeng.analytics.vshelper;

/* JADX INFO: loaded from: classes3.dex */
public class PageNameMonitor implements InterfaceC11900a {
    private static String currentActivity;
    private static String currentCustomPage;
    private static Object lock = new Object();

    /* JADX INFO: renamed from: com.umeng.analytics.vshelper.PageNameMonitor$a */
    public static class C11899a {

        /* JADX INFO: renamed from: a */
        private static final PageNameMonitor f67808a = new PageNameMonitor();

        private C11899a() {
        }
    }

    public static PageNameMonitor getInstance() {
        return C11899a.f67808a;
    }

    @Override // com.umeng.analytics.vshelper.InterfaceC11900a
    public void activityPause(String str) {
        synchronized (lock) {
            currentActivity = null;
        }
    }

    @Override // com.umeng.analytics.vshelper.InterfaceC11900a
    public void activityResume(String str) {
        synchronized (lock) {
            currentActivity = str;
        }
    }

    @Override // com.umeng.analytics.vshelper.InterfaceC11900a
    public void customPageBegin(String str) {
        synchronized (lock) {
            currentCustomPage = str;
        }
    }

    @Override // com.umeng.analytics.vshelper.InterfaceC11900a
    public void customPageEnd(String str) {
        synchronized (lock) {
            currentCustomPage = null;
        }
    }

    public String getCurrenPageName() {
        synchronized (lock) {
            try {
                String str = currentCustomPage;
                if (str != null) {
                    return str;
                }
                String str2 = currentActivity;
                if (str2 != null) {
                    return str2;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String getCurrentActivityName() {
        String str;
        synchronized (lock) {
            str = currentActivity;
        }
        return str;
    }

    private PageNameMonitor() {
    }
}
