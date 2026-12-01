package com.baidu.mapframework.nirvana.schedule;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapframework.nirvana.monitor.NirvanaMonitor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class LifecycleManager {
    public static final String TAG = NirvanaMonitor.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private String f20189b;

    /* JADX INFO: renamed from: a */
    private volatile long f20188a = 0;

    /* JADX INFO: renamed from: c */
    private volatile HashMap<String, UIState> f20190c = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.mapframework.nirvana.schedule.LifecycleManager$1 */
    public static /* synthetic */ class C40601 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20191a;

        static {
            int[] iArr = new int[UITaskType.UIType.values().length];
            f20191a = iArr;
            try {
                iArr[UITaskType.UIType.PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20191a[UITaskType.UIType.SCENE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface Lifecycle {
        boolean isActive();
    }

    public enum UIState {
        ACTIVE,
        DESTROYED
    }

    /* JADX INFO: renamed from: a */
    public synchronized Lifecycle m17435a(UITaskType.UIType uIType, String str) {
        int i10 = C40601.f20191a[uIType.ordinal()];
        C40601 c40601 = null;
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return new SceneLifecycle(this, str, c40601);
        }
        if (TextUtils.equals(str, this.f20189b)) {
            return new PageLifecycle(this, this.f20188a, c40601);
        }
        return new PageLifecycle(this, -1L, c40601);
    }

    public synchronized void onUIStateChange(UITaskType.UIType uIType, String str, UIState uIState) {
        Log.d(TAG, "onUIStateChange: " + uIType + " " + str + " " + uIState);
        int i10 = C40601.f20191a[uIType.ordinal()];
        if (i10 == 1) {
            this.f20189b = str;
            this.f20188a++;
        } else if (i10 != 2) {
        }
        this.f20190c.put(str, uIState);
    }

    public class PageLifecycle implements Lifecycle {

        /* JADX INFO: renamed from: a */
        private final long f20192a;

        private PageLifecycle(long j10) {
            this.f20192a = j10;
        }

        @Override // com.baidu.mapframework.nirvana.schedule.LifecycleManager.Lifecycle
        public boolean isActive() {
            return LifecycleManager.this.f20188a == this.f20192a;
        }

        public /* synthetic */ PageLifecycle(LifecycleManager lifecycleManager, long j10, C40601 c40601) {
            this(j10);
        }
    }

    public class SceneLifecycle implements Lifecycle {

        /* JADX INFO: renamed from: a */
        private final String f20194a;

        private SceneLifecycle(String str) {
            this.f20194a = str;
        }

        @Override // com.baidu.mapframework.nirvana.schedule.LifecycleManager.Lifecycle
        public boolean isActive() {
            UIState uIState = (UIState) LifecycleManager.this.f20190c.get(this.f20194a);
            return uIState != null && uIState == UIState.ACTIVE;
        }

        public /* synthetic */ SceneLifecycle(LifecycleManager lifecycleManager, String str, C40601 c40601) {
            this(str);
        }
    }
}
