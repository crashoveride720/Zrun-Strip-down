package com.baidu.platform.comjni.base.longlink;

import android.util.Log;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.longlink.ELongLinkStatus;
import com.baidu.platform.comapi.longlink.LongLinkDataCallback;
import com.baidu.platform.comapi.longlink.LongLinkFileData;
import com.baidu.platform.comjni.JNIBaseApi;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class NALongLink extends JNIBaseApi {

    /* JADX INFO: renamed from: a */
    private static Map<Integer, LinkedList<Object>> f38338a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private static ELongLinkStatus[] f38339b = {ELongLinkStatus.f36730OK, ELongLinkStatus.SendFormatError, ELongLinkStatus.SendUnRegistered, ELongLinkStatus.SendLimited, ELongLinkStatus.SendDataLenLimited, ELongLinkStatus.SendInvalidReqID, ELongLinkStatus.ResultConnectError, ELongLinkStatus.ResultSendError, ELongLinkStatus.ResultTimeout, ELongLinkStatus.ResultServerError, ELongLinkStatus.CloudStop, ELongLinkStatus.CloudRestart};

    public static long create() {
        return nativeCreate();
    }

    public static boolean init(long j10, String str, String str2) {
        return nativeInit(j10, str, str2);
    }

    private static native long nativeCreate();

    private static native boolean nativeInit(long j10, String str, String str2);

    private static native boolean nativeRegister(long j10, int i10);

    private static native int nativeRelease(long j10);

    private static native int nativeSendData(long j10, int i10, int i11, byte[] bArr);

    private static native int nativeSendFileData(long j10, int i10, int i11, String str, ArrayList<LongLinkFileData> arrayList);

    private static native boolean nativeStart(long j10);

    private static native boolean nativeStop(long j10);

    private static native boolean nativeUnRegister(long j10, int i10);

    public static boolean onJNILongLinkDataCallback(int i10, int i11, int i12, byte[] bArr, boolean z10) throws Exception {
        LinkedList linkedList;
        Log.e("JNILongLink", "onJNILongLinkDataCallback:" + i10 + " status:" + i11 + " reqId:" + i12 + " isPush:" + z10);
        if (i11 < 0 || i11 >= f38339b.length) {
            Log.e("JNILongLink", "invalid status = " + i11);
            if (JNIInitializer.isDebug()) {
                throw new IndexOutOfBoundsException();
            }
            return false;
        }
        if (bArr == null || bArr.length <= 0) {
            bArr = new byte[0];
        }
        synchronized (NALongLink.class) {
            try {
                LinkedList<Object> linkedList2 = f38338a.get(Integer.valueOf(i10));
                linkedList = linkedList2 != null ? new LinkedList(linkedList2) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (linkedList == null || linkedList.size() <= 0) {
            return true;
        }
        for (Object obj : linkedList) {
            if (obj != null) {
                try {
                    if (obj instanceof LongLinkDataCallback) {
                        ELongLinkStatus eLongLinkStatus = f38339b[i11];
                        eLongLinkStatus.setRequestId(i12);
                        String name = obj.getClass().getName();
                        Log.d("JNILongLink", "className = " + name);
                        ((LongLinkDataCallback) obj).onReceiveData(eLongLinkStatus, i12, bArr, z10);
                        Log.d("JNILongLink", "className = " + name + "done");
                    }
                } catch (Exception e10) {
                    Log.e("JNILongLink", "className = " + obj.getClass().getName() + ",exception = " + e10.toString());
                    if (JNIInitializer.isDebug()) {
                        throw e10;
                    }
                }
            }
        }
        return true;
    }

    public static boolean register(long j10, int i10, Object obj) {
        boolean z10;
        if (obj != null) {
            Log.e("JNILongLink", "register moduleId = " + i10 + ", callback = " + obj.getClass().getName());
        } else {
            Log.e("JNILongLink", "register moduleId = " + i10 + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            try {
                LinkedList<Object> linkedList = f38338a.get(Integer.valueOf(i10));
                if (linkedList == null) {
                    LinkedList<Object> linkedList2 = new LinkedList<>();
                    linkedList2.add(obj);
                    f38338a.put(Integer.valueOf(i10), linkedList2);
                    z10 = true;
                } else {
                    z10 = false;
                    if (!linkedList.contains(obj)) {
                        linkedList.add(obj);
                        f38338a.put(Integer.valueOf(i10), linkedList);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return nativeRegister(j10, i10);
        }
        return true;
    }

    public static int release(long j10) {
        return nativeRelease(j10);
    }

    public static int sendData(long j10, int i10, int i11, byte[] bArr) {
        return nativeSendData(j10, i10, i11, bArr);
    }

    public static int sendFileData(long j10, int i10, int i11, String str, ArrayList<LongLinkFileData> arrayList) {
        return nativeSendFileData(j10, i10, i11, str, arrayList);
    }

    public static boolean start(long j10) {
        return nativeStart(j10);
    }

    public static boolean stop(long j10) {
        return nativeStop(j10);
    }

    public static boolean unRegister(long j10, int i10, Object obj) {
        LinkedList<Object> linkedList;
        if (obj != null) {
            Log.e("JNILongLink", "unegister moduleId = " + i10 + ", callback = " + obj.getClass().getName());
        } else {
            Log.e("JNILongLink", "unregister moduleId = " + i10 + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            try {
                linkedList = f38338a.get(Integer.valueOf(i10));
                if (linkedList != null) {
                    if (obj != null) {
                        linkedList.remove(obj);
                    }
                    if (linkedList.isEmpty()) {
                        f38338a.remove(Integer.valueOf(i10));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (linkedList == null) {
            return false;
        }
        if (linkedList.isEmpty()) {
            return nativeUnRegister(j10, i10);
        }
        return true;
    }
}
