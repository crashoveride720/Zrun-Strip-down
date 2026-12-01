package com.zijun.baidu.p263ui.navigation;

import android.content.Context;
import com.baidu.navisdk.adapter.BaiduNaviManagerFactory;
import com.baidu.navisdk.adapter.IBaiduNaviManager;
import com.baidu.navisdk.adapter.struct.BNaviInitConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p467lq.C15836a;
import p508o6.C16666h;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public final class DriveNaviEngineCoordinator {
    public static final DriveNaviEngineCoordinator INSTANCE;
    private static final String TAG = "DriveNaviEngine";
    private static final InterfaceC2058w<EngineState> _state;
    private static InterfaceC16571p<? super Context, ? super InitCallback, C20221e0> initializer;
    private static final InterfaceC2041k0<EngineState> state;

    public interface InitCallback {
        void onEvent(InitEvent initEvent);
    }

    public interface InitEvent {

        public static final class AuthFailed implements InitEvent {
            private final String message;
            private final int status;

            public AuthFailed(int i10, String str) {
                this.status = i10;
                this.message = str;
            }

            public static /* synthetic */ AuthFailed copy$default(AuthFailed authFailed, int i10, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = authFailed.status;
                }
                if ((i11 & 2) != 0) {
                    str = authFailed.message;
                }
                return authFailed.copy(i10, str);
            }

            public final int component1() {
                return this.status;
            }

            public final String component2() {
                return this.message;
            }

            public final AuthFailed copy(int i10, String str) {
                return new AuthFailed(i10, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthFailed)) {
                    return false;
                }
                AuthFailed authFailed = (AuthFailed) obj;
                return this.status == authFailed.status && C15526s.m79938b(this.message, authFailed.message);
            }

            public final String getMessage() {
                return this.message;
            }

            public final int getStatus() {
                return this.status;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.status) * 31;
                String str = this.message;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "AuthFailed(status=" + this.status + ", message=" + this.message + ")";
            }
        }

        public static final class InitFailed implements InitEvent {
            private final int errorCode;

            public InitFailed(int i10) {
                this.errorCode = i10;
            }

            public static /* synthetic */ InitFailed copy$default(InitFailed initFailed, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = initFailed.errorCode;
                }
                return initFailed.copy(i10);
            }

            public final int component1() {
                return this.errorCode;
            }

            public final InitFailed copy(int i10) {
                return new InitFailed(i10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof InitFailed) && this.errorCode == ((InitFailed) obj).errorCode;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }

            public int hashCode() {
                return Integer.hashCode(this.errorCode);
            }

            public String toString() {
                return "InitFailed(errorCode=" + this.errorCode + ")";
            }
        }

        public static final class InitSuccess implements InitEvent {
            public static final InitSuccess INSTANCE = new InitSuccess();

            private InitSuccess() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof InitSuccess);
            }

            public int hashCode() {
                return 1667943193;
            }

            public String toString() {
                return "InitSuccess";
            }
        }
    }

    static {
        DriveNaviEngineCoordinator driveNaviEngineCoordinator = new DriveNaviEngineCoordinator();
        INSTANCE = driveNaviEngineCoordinator;
        InterfaceC2058w<EngineState> interfaceC2058wM8759a = C2045m0.m8759a(EngineState.Uninitialized.INSTANCE);
        _state = interfaceC2058wM8759a;
        state = interfaceC2058wM8759a;
        initializer = driveNaviEngineCoordinator.defaultInitializer();
    }

    private DriveNaviEngineCoordinator() {
    }

    /* JADX INFO: renamed from: a */
    public static void m66781a(InitEvent initEvent) {
        initEvent.getClass();
        if (initEvent instanceof InitEvent.InitSuccess) {
            _state.setValue(EngineState.Ready.INSTANCE);
            C15836a.f84054a.m80962q(TAG).mo80953a("驾车引擎初始化成功", new Object[0]);
            return;
        }
        if (initEvent instanceof InitEvent.InitFailed) {
            InitEvent.InitFailed initFailed = (InitEvent.InitFailed) initEvent;
            _state.setValue(new EngineState.Failed(Integer.valueOf(initFailed.getErrorCode()), null));
            C15836a.f84054a.m80962q(TAG).mo80954b("驾车引擎初始化失败: " + initFailed.getErrorCode(), new Object[0]);
            return;
        }
        if (!(initEvent instanceof InitEvent.AuthFailed)) {
            C16666h.m83504a();
            return;
        }
        InitEvent.AuthFailed authFailed = (InitEvent.AuthFailed) initEvent;
        _state.setValue(new EngineState.Failed(Integer.valueOf(authFailed.getStatus()), authFailed.getMessage()));
        C15836a.f84054a.m80962q(TAG).mo80954b("驾车引擎授权失败: status=" + authFailed.getStatus() + ", msg=" + authFailed.getMessage(), new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m66782b(Context context, final InitCallback initCallback) {
        initCallback.getClass();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext == null) {
            initCallback.onEvent(new InitEvent.InitFailed(-1));
        } else {
            final IBaiduNaviManager baiduNaviManager = BaiduNaviManagerFactory.getBaiduNaviManager();
            if (baiduNaviManager.isInited()) {
                initCallback.onEvent(InitEvent.InitSuccess.INSTANCE);
            } else {
                baiduNaviManager.init(applicationContext, new BNaviInitConfig.Builder().naviInitListener(new IBaiduNaviManager.INaviInitListener() { // from class: com.zijun.baidu.ui.navigation.DriveNaviEngineCoordinator$defaultInitializer$1$config$1
                    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager.INaviInitListener
                    public void initFailed(int i10) {
                        initCallback.onEvent(new DriveNaviEngineCoordinator.InitEvent.InitFailed(i10));
                    }

                    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager.INaviInitListener
                    public void initStart() {
                        baiduNaviManager.enableOutLog(true);
                        C15836a.f84054a.m80962q("DriveNaviEngine").mo80953a("驾车引擎初始化开始", new Object[0]);
                    }

                    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager.INaviInitListener
                    public void initSuccess() {
                        initCallback.onEvent(DriveNaviEngineCoordinator.InitEvent.InitSuccess.INSTANCE);
                    }

                    @Override // com.baidu.navisdk.adapter.IBaiduNaviManager.INaviInitListener
                    public void onAuthResult(int i10, String str) {
                        if (i10 != 0) {
                            initCallback.onEvent(new DriveNaviEngineCoordinator.InitEvent.AuthFailed(i10, str));
                        }
                    }
                }).build());
            }
        }
        return C20221e0.f100007a;
    }

    private final InterfaceC16571p<Context, InitCallback, C20221e0> defaultInitializer() {
        return new InterfaceC16571p() { // from class: com.zijun.baidu.ui.navigation.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return DriveNaviEngineCoordinator.m66782b((Context) obj, (DriveNaviEngineCoordinator.InitCallback) obj2);
            }
        };
    }

    public static /* synthetic */ void preWarm$default(DriveNaviEngineCoordinator driveNaviEngineCoordinator, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        driveNaviEngineCoordinator.preWarm(context);
    }

    public final DriveNaviEngineCoordinator forTest(InterfaceC16571p<? super Context, ? super InitCallback, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        _state.setValue(EngineState.Uninitialized.INSTANCE);
        initializer = interfaceC16571p;
        return this;
    }

    public final InterfaceC2041k0<EngineState> getState() {
        return state;
    }

    public final void preWarm(Context context) {
        InterfaceC2058w<EngineState> interfaceC2058w = _state;
        if ((interfaceC2058w.getValue() instanceof EngineState.Initializing) || (interfaceC2058w.getValue() instanceof EngineState.Ready)) {
            return;
        }
        interfaceC2058w.setValue(EngineState.Initializing.INSTANCE);
        initializer.invoke(context, new InitCallback() { // from class: com.zijun.baidu.ui.navigation.d
            @Override // com.zijun.baidu.ui.navigation.DriveNaviEngineCoordinator.InitCallback
            public final void onEvent(DriveNaviEngineCoordinator.InitEvent initEvent) {
                DriveNaviEngineCoordinator.m66781a(initEvent);
            }
        });
    }

    public final void resetForTest() {
        _state.setValue(EngineState.Uninitialized.INSTANCE);
        initializer = defaultInitializer();
    }

    public interface EngineState {

        public static final class Initializing implements EngineState {
            public static final Initializing INSTANCE = new Initializing();

            private Initializing() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Initializing);
            }

            public int hashCode() {
                return 845375842;
            }

            public String toString() {
                return "Initializing";
            }
        }

        public static final class Ready implements EngineState {
            public static final Ready INSTANCE = new Ready();

            private Ready() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Ready);
            }

            public int hashCode() {
                return -498200018;
            }

            public String toString() {
                return "Ready";
            }
        }

        public static final class Uninitialized implements EngineState {
            public static final Uninitialized INSTANCE = new Uninitialized();

            private Uninitialized() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Uninitialized);
            }

            public int hashCode() {
                return -1760744410;
            }

            public String toString() {
                return "Uninitialized";
            }
        }

        public static final class Failed implements EngineState {
            private final Integer errorCode;
            private final String message;

            public /* synthetic */ Failed(Integer num, String str, int i10, C15509j c15509j) {
                this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str);
            }

            public static /* synthetic */ Failed copy$default(Failed failed, Integer num, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    num = failed.errorCode;
                }
                if ((i10 & 2) != 0) {
                    str = failed.message;
                }
                return failed.copy(num, str);
            }

            public final Integer component1() {
                return this.errorCode;
            }

            public final String component2() {
                return this.message;
            }

            public final Failed copy(Integer num, String str) {
                return new Failed(num, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Failed)) {
                    return false;
                }
                Failed failed = (Failed) obj;
                return C15526s.m79938b(this.errorCode, failed.errorCode) && C15526s.m79938b(this.message, failed.message);
            }

            public final Integer getErrorCode() {
                return this.errorCode;
            }

            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                Integer num = this.errorCode;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.message;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "Failed(errorCode=" + this.errorCode + ", message=" + this.message + ")";
            }

            public Failed(Integer num, String str) {
                this.errorCode = num;
                this.message = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Failed() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
        }
    }
}
