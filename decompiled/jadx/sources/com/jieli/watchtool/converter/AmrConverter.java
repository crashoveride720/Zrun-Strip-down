package com.jieli.watchtool.converter;

import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import p009a8.C0154h;
import p009a8.C0162p;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.C18172i;
import p611rl.InterfaceC18164a;
import p687vo.C19618i0;
import p765yn.C20796n;
import to.C18912h;

/* JADX INFO: loaded from: classes4.dex */
public final class AmrConverter {
    private final String TAG = "AmrConverter";
    private C18172i currentTaskHandle;

    public static /* synthetic */ void convertOpusToAmr$default(AmrConverter amrConverter, String str, String str2, int i10, int i11, String str3, AmrConvertCallback amrConvertCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 8000;
        }
        int i13 = i10;
        if ((i12 & 8) != 0) {
            i11 = 1;
        }
        int i14 = i11;
        if ((i12 & 16) != 0) {
            str3 = "12.2k";
        }
        amrConverter.convertOpusToAmr(str, str2, i13, i14, str3, amrConvertCallback);
    }

    public static /* synthetic */ void convertPcmToAmr$default(AmrConverter amrConverter, String str, String str2, int i10, int i11, String str3, AmrConvertCallback amrConvertCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 16000;
        }
        int i13 = i10;
        if ((i12 & 8) != 0) {
            i11 = 1;
        }
        int i14 = i11;
        if ((i12 & 16) != 0) {
            str3 = "12.2k";
        }
        amrConverter.convertPcmToAmr(str, str2, i13, i14, str3, amrConvertCallback);
    }

    public final void convertOpusToAmr(String str, final String str2, int i10, int i11, String str3, final AmrConvertCallback amrConvertCallback) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        amrConvertCallback.getClass();
        JL_Log.m62983d(this.TAG, "开始转换 Opus -> AMR (直接法): " + str + " -> " + str2);
        String[] strArrM88482c = new C18166c().m88481b("-i", str).m88481b("-ar", String.valueOf(i10)).m88481b("-ac", String.valueOf(i11)).m88481b("-c:a", "libopencore_amrnb").m88481b("-b:a", str3).m88481b(str2).m88482c();
        JL_Log.m62983d(this.TAG, "FFmpeg命令: " + C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null));
        this.currentTaskHandle = C18170g.f93269a.m88488e(strArrM88482c, new InterfaceC18164a() { // from class: com.jieli.watchtool.converter.AmrConverter.convertOpusToAmr.1
            @Override // p611rl.InterfaceC18164a
            public void onCancel(long j10, int i12, String str4) {
                JL_Log.m62993w(AmrConverter.this.TAG, "Opus->AMR转换被取消 returnCode=" + i12 + " output=" + (str4 != null ? C19618i0.m93942u1(str4, 200) : null));
                amrConvertCallback.onError("转换被取消");
            }

            @Override // p611rl.InterfaceC18164a
            public void onError(long j10, Integer num, String str4, Throwable th2) {
                if (str4 == null) {
                    str4 = th2 != null ? th2.getMessage() : null;
                    if (str4 == null) {
                        str4 = NetworkUtil.NETWORK_CLASS_UNKNOWN;
                    }
                }
                String str5 = "Opus->AMR转换失败: returnCode=" + num + ", output=" + C19618i0.m93942u1(str4, 200);
                JL_Log.m62986e(AmrConverter.this.TAG, str5);
                amrConvertCallback.onError(str5);
            }

            @Override // p611rl.InterfaceC18164a
            public void onFinish(long j10, int i12, String str4) {
                JL_Log.m62983d(AmrConverter.this.TAG, "Opus->AMR转换完成: " + str2);
                amrConvertCallback.onSuccess(str2);
            }

            @Override // p611rl.InterfaceC18164a
            public void onLog(C0154h c0154h) {
                super.onLog(c0154h);
            }

            @Override // p611rl.InterfaceC18164a
            public void onStatistics(C0162p c0162p) {
                c0162p.getClass();
                int iM91900l = C18912h.m91900l((int) c0162p.m785a(), 0, 100);
                JL_Log.m62983d(AmrConverter.this.TAG, "Opus->AMR转换进度: " + iM91900l + "%, 时间: " + c0162p.m785a() + "ms");
                amrConvertCallback.onProgress(iM91900l);
            }
        });
    }

    public final void convertPcmToAmr(String str, final String str2, int i10, int i11, String str3, final AmrConvertCallback amrConvertCallback) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        amrConvertCallback.getClass();
        JL_Log.m62983d(this.TAG, "开始转换 PCM -> AMR: " + str + " -> " + str2);
        JL_Log.m62983d(this.TAG, "转换参数: inputSampleRate=" + i10 + "Hz, channels=" + i11 + ", bitrate=" + str3);
        String[] strArrM88482c = new C18166c().m88481b("-f", "s16le").m88481b("-ar", String.valueOf(i10)).m88481b("-ac", String.valueOf(i11)).m88481b("-i", str).m88481b("-c:a", "libopencore_amrnb").m88481b("-ar", "8000").m88481b("-b:a", str3).m88481b(str2).m88482c();
        String str4 = this.TAG;
        String strM97686b0 = C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null);
        StringBuilder sb2 = new StringBuilder("FFmpeg命令: ");
        sb2.append(strM97686b0);
        JL_Log.m62983d(str4, sb2.toString());
        this.currentTaskHandle = C18170g.f93269a.m88488e(strArrM88482c, new InterfaceC18164a() { // from class: com.jieli.watchtool.converter.AmrConverter.convertPcmToAmr.1
            @Override // p611rl.InterfaceC18164a
            public void onCancel(long j10, int i12, String str5) {
                JL_Log.m62993w(AmrConverter.this.TAG, "PCM->AMR转换被取消 returnCode=" + i12 + " output=" + (str5 != null ? C19618i0.m93942u1(str5, 200) : null));
                amrConvertCallback.onError("转换被取消");
            }

            @Override // p611rl.InterfaceC18164a
            public void onError(long j10, Integer num, String str5, Throwable th2) {
                if (str5 == null) {
                    str5 = th2 != null ? th2.getMessage() : null;
                    if (str5 == null) {
                        str5 = NetworkUtil.NETWORK_CLASS_UNKNOWN;
                    }
                }
                String str6 = "PCM->AMR转换失败: returnCode=" + num + ", output=" + C19618i0.m93942u1(str5, 200);
                JL_Log.m62986e(AmrConverter.this.TAG, str6);
                amrConvertCallback.onError(str6);
            }

            @Override // p611rl.InterfaceC18164a
            public void onFinish(long j10, int i12, String str5) {
                JL_Log.m62983d(AmrConverter.this.TAG, "PCM->AMR转换完成: " + str2);
                amrConvertCallback.onSuccess(str2);
            }

            @Override // p611rl.InterfaceC18164a
            public void onLog(C0154h c0154h) {
                super.onLog(c0154h);
            }

            @Override // p611rl.InterfaceC18164a
            public void onStatistics(C0162p c0162p) {
                c0162p.getClass();
                int iM91900l = C18912h.m91900l((int) c0162p.m785a(), 0, 100);
                JL_Log.m62983d(AmrConverter.this.TAG, "PCM->AMR转换进度: " + iM91900l + "%, 时间: " + c0162p.m785a() + "ms");
                amrConvertCallback.onProgress(iM91900l);
            }
        });
    }

    public final void stopConversion() {
        JL_Log.m62983d(this.TAG, "停止AMR转换任务");
        C18172i c18172i = this.currentTaskHandle;
        if (c18172i != null) {
            c18172i.m88490b();
        }
    }
}
