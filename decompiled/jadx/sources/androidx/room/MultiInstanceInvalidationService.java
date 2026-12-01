package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a */
    public int f5483a;

    /* JADX INFO: renamed from: b */
    public final Map<Integer, String> f5484b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final RemoteCallbackList<InterfaceC1202j> f5485c = new RemoteCallbackListC1183b();

    /* JADX INFO: renamed from: d */
    public final InterfaceC1204k.a f5486d = new BinderC1182a();

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationService$a */
    public static final class BinderC1182a extends InterfaceC1204k.a {
        public BinderC1182a() {
        }

        @Override // androidx.room.InterfaceC1204k
        /* JADX INFO: renamed from: S5 */
        public void mo6403S5(InterfaceC1202j interfaceC1202j, int i10) {
            interfaceC1202j.getClass();
            RemoteCallbackList<InterfaceC1202j> remoteCallbackListM6399a = MultiInstanceInvalidationService.this.m6399a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM6399a) {
                multiInstanceInvalidationService.m6399a().unregister(interfaceC1202j);
                multiInstanceInvalidationService.m6400b().remove(Integer.valueOf(i10));
            }
        }

        @Override // androidx.room.InterfaceC1204k
        /* JADX INFO: renamed from: n4 */
        public int mo6404n4(InterfaceC1202j interfaceC1202j, String str) {
            interfaceC1202j.getClass();
            int i10 = 0;
            if (str == null) {
                return 0;
            }
            RemoteCallbackList<InterfaceC1202j> remoteCallbackListM6399a = MultiInstanceInvalidationService.this.m6399a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM6399a) {
                try {
                    multiInstanceInvalidationService.m6402d(multiInstanceInvalidationService.m6401c() + 1);
                    int iM6401c = multiInstanceInvalidationService.m6401c();
                    if (multiInstanceInvalidationService.m6399a().register(interfaceC1202j, Integer.valueOf(iM6401c))) {
                        multiInstanceInvalidationService.m6400b().put(Integer.valueOf(iM6401c), str);
                        i10 = iM6401c;
                    } else {
                        multiInstanceInvalidationService.m6402d(multiInstanceInvalidationService.m6401c() - 1);
                        multiInstanceInvalidationService.m6401c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i10;
        }

        @Override // androidx.room.InterfaceC1204k
        /* JADX INFO: renamed from: t3 */
        public void mo6405t3(int i10, String[] strArr) {
            strArr.getClass();
            RemoteCallbackList<InterfaceC1202j> remoteCallbackListM6399a = MultiInstanceInvalidationService.this.m6399a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM6399a) {
                String str = multiInstanceInvalidationService.m6400b().get(Integer.valueOf(i10));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.m6399a().beginBroadcast();
                for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.m6399a().getBroadcastCookie(i11);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = multiInstanceInvalidationService.m6400b().get(num);
                        if (i10 != iIntValue && C15526s.m79938b(str, str2)) {
                            try {
                                ((InterfaceC1202j) multiInstanceInvalidationService.m6399a().getBroadcastItem(i11)).mo6518o1(strArr);
                                C20221e0 c20221e0 = C20221e0.f100007a;
                            } catch (RemoteException e10) {
                                Log.w("ROOM", "Error invoking a remote callback", e10);
                            }
                        }
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService.m6399a().finishBroadcast();
                        throw th2;
                    }
                }
                multiInstanceInvalidationService.m6399a().finishBroadcast();
                C20221e0 c20221e1 = C20221e0.f100007a;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationService$b */
    public static final class RemoteCallbackListC1183b extends RemoteCallbackList<InterfaceC1202j> {
        public RemoteCallbackListC1183b() {
        }

        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(InterfaceC1202j interfaceC1202j, Object obj) {
            interfaceC1202j.getClass();
            obj.getClass();
            MultiInstanceInvalidationService.this.m6400b().remove((Integer) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public final RemoteCallbackList<InterfaceC1202j> m6399a() {
        return this.f5485c;
    }

    /* JADX INFO: renamed from: b */
    public final Map<Integer, String> m6400b() {
        return this.f5484b;
    }

    /* JADX INFO: renamed from: c */
    public final int m6401c() {
        return this.f5483a;
    }

    /* JADX INFO: renamed from: d */
    public final void m6402d(int i10) {
        this.f5483a = i10;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        return this.f5486d;
    }
}
