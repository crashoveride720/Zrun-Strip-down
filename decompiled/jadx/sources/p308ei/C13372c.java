package p308ei;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import com.baidu.platform.comapi.UIMsg;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: ei.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C13372c {

    /* JADX INFO: renamed from: a */
    public static final Pattern f75210a = Pattern.compile(";");

    @TargetApi(15)
    /* JADX INFO: renamed from: a */
    public static List<Camera.Area> m71814a(int i10) {
        int i11 = -i10;
        return Collections.singletonList(new Camera.Area(new Rect(i11, i11, i10, i10), 1));
    }

    /* JADX INFO: renamed from: b */
    public static String m71815b(String str, Collection<String> collection, String... strArr) {
        Log.i("CameraConfiguration", "Requesting " + str + " value from among: " + Arrays.toString(strArr));
        Log.i("CameraConfiguration", "Supported " + str + " values: " + collection);
        if (collection != null) {
            for (String str2 : strArr) {
                if (collection.contains(str2)) {
                    Log.i("CameraConfiguration", "Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        Log.i("CameraConfiguration", "No supported values match");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m71816c(Camera.Parameters parameters) {
        if ("barcode".equals(parameters.getSceneMode())) {
            Log.i("CameraConfiguration", "Barcode scene mode already set");
            return;
        }
        String strM71815b = m71815b("scene mode", parameters.getSupportedSceneModes(), "barcode");
        if (strM71815b != null) {
            parameters.setSceneMode(strM71815b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m71817d(Camera.Parameters parameters, boolean z10) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            float f10 = LlmConfig.TEMPERATURE_MIN;
            if (exposureCompensationStep > LlmConfig.TEMPERATURE_MIN) {
                if (!z10) {
                    f10 = 1.5f;
                }
                int iRound = Math.round(f10 / exposureCompensationStep);
                float f11 = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == iMax) {
                    Log.i("CameraConfiguration", "Exposure compensation already set to " + iMax + " / " + f11);
                    return;
                }
                Log.i("CameraConfiguration", "Setting exposure compensation to " + iMax + " / " + f11);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        Log.i("CameraConfiguration", "Camera does not support exposure compensation");
    }

    /* JADX INFO: renamed from: e */
    public static void m71818e(Camera.Parameters parameters) {
        m71819f(parameters, 10, 20);
    }

    /* JADX INFO: renamed from: f */
    public static void m71819f(Camera.Parameters parameters, int i10, int i11) {
        int[] next;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        Log.i("CameraConfiguration", "Supported FPS ranges: " + m71827n(supportedPreviewFpsRange));
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Iterator<int[]> it = supportedPreviewFpsRange.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i12 = next[0];
            int i13 = next[1];
            if (i12 >= i10 * 1000 && i13 <= i11 * 1000) {
                break;
            }
        }
        if (next == null) {
            Log.i("CameraConfiguration", "No suitable FPS range?");
            return;
        }
        int[] iArr = new int[2];
        parameters.getPreviewFpsRange(iArr);
        if (Arrays.equals(iArr, next)) {
            Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(next));
        } else {
            Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(next));
            parameters.setPreviewFpsRange(next[0], next[1]);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m71820g(Camera.Parameters parameters, C13378i.a aVar, boolean z10) {
        String strM71815b;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z10 || aVar == C13378i.a.AUTO) {
            strM71815b = m71815b("focus mode", supportedFocusModes, "auto");
        } else if (aVar == C13378i.a.CONTINUOUS) {
            strM71815b = m71815b("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else if (aVar == C13378i.a.INFINITY) {
            strM71815b = m71815b("focus mode", supportedFocusModes, "infinity");
        } else {
            strM71815b = aVar == C13378i.a.MACRO ? m71815b("focus mode", supportedFocusModes, "macro") : null;
        }
        if (!z10 && strM71815b == null) {
            strM71815b = m71815b("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strM71815b != null) {
            if (strM71815b.equals(parameters.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to ".concat(strM71815b));
            } else {
                parameters.setFocusMode(strM71815b);
            }
        }
    }

    @TargetApi(15)
    /* JADX INFO: renamed from: h */
    public static void m71821h(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() <= 0) {
            Log.i("CameraConfiguration", "Device does not support focus areas");
            return;
        }
        Log.i("CameraConfiguration", "Old focus areas: " + m71826m(parameters.getFocusAreas()));
        List<Camera.Area> listM71814a = m71814a(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
        Log.i("CameraConfiguration", "Setting focus area to : " + m71826m(listM71814a));
        parameters.setFocusAreas(listM71814a);
    }

    /* JADX INFO: renamed from: i */
    public static void m71822i(Camera.Parameters parameters) {
        if ("negative".equals(parameters.getColorEffect())) {
            Log.i("CameraConfiguration", "Negative effect already set");
            return;
        }
        String strM71815b = m71815b("color effect", parameters.getSupportedColorEffects(), "negative");
        if (strM71815b != null) {
            parameters.setColorEffect(strM71815b);
        }
    }

    @TargetApi(15)
    /* JADX INFO: renamed from: j */
    public static void m71823j(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() <= 0) {
            Log.i("CameraConfiguration", "Device does not support metering areas");
            return;
        }
        Log.i("CameraConfiguration", "Old metering areas: " + parameters.getMeteringAreas());
        List<Camera.Area> listM71814a = m71814a(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
        Log.i("CameraConfiguration", "Setting metering area to : " + m71826m(listM71814a));
        parameters.setMeteringAreas(listM71814a);
    }

    /* JADX INFO: renamed from: k */
    public static void m71824k(Camera.Parameters parameters, boolean z10) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strM71815b = z10 ? m71815b("flash mode", supportedFlashModes, "torch", "on") : m71815b("flash mode", supportedFlashModes, "off");
        if (strM71815b != null) {
            if (strM71815b.equals(parameters.getFlashMode())) {
                Log.i("CameraConfiguration", "Flash mode already set to ".concat(strM71815b));
            } else {
                Log.i("CameraConfiguration", "Setting flash mode to ".concat(strM71815b));
                parameters.setFlashMode(strM71815b);
            }
        }
    }

    @TargetApi(15)
    /* JADX INFO: renamed from: l */
    public static void m71825l(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported()) {
            Log.i("CameraConfiguration", "This device does not support video stabilization");
        } else if (parameters.getVideoStabilization()) {
            Log.i("CameraConfiguration", "Video stabilization already enabled");
        } else {
            Log.i("CameraConfiguration", "Enabling video stabilization...");
            parameters.setVideoStabilization(true);
        }
    }

    @TargetApi(15)
    /* JADX INFO: renamed from: m */
    public static String m71826m(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb2.append(area.rect);
            sb2.append(':');
            sb2.append(area.weight);
            sb2.append(' ');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m71827n(Collection<int[]> collection) {
        if (collection == null || collection.isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            sb2.append(Arrays.toString(it.next()));
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(']');
        return sb2.toString();
    }
}
