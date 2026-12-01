package com.baidu.tts;

import android.content.Context;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.tts.aop.tts.ITts;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.auth.AuthInfo;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.DataTool;
import com.p259uc.crashsdk.export.ExitType;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.baidu.tts.b5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7992b5 implements ITts {

    /* JADX INFO: renamed from: a */
    public C8006d5 f38551a;

    public AbstractC7992b5(C8006d5 c8006d5) {
        this.f38551a = c8006d5;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public AuthInfo auth(EnumC8123w2 enumC8123w2) {
        C8006d5 c8006d5 = this.f38551a;
        c8006d5.getClass();
        C8042j c8042jM42957a = C8042j.m42957a();
        C8145z4 c8145z4 = c8006d5.f38691a;
        c8042jM42957a.getClass();
        C8095r4 c8095r4 = c8145z4.f39499a;
        AuthInfo authInfo = new AuthInfo();
        authInfo.setTtsEnum(enumC8123w2);
        int iOrdinal = enumC8123w2.ordinal();
        if (iOrdinal == 0) {
            authInfo.setOnlineResult(c8042jM42957a.m42959a(c8095r4.f39214a));
            return authInfo;
        }
        if (iOrdinal == 1) {
            authInfo.setOfflineResult(c8042jM42957a.m42958a(c8095r4.f39215b));
            return authInfo;
        }
        if (iOrdinal != 2) {
            return authInfo;
        }
        LoggerProxy.m42870d("AuthClient", "enter authMix");
        CountDownLatch countDownLatch = new CountDownLatch(2);
        FutureTask futureTask = new FutureTask(new CallableC8028h(c8042jM42957a, c8095r4, countDownLatch));
        FutureTask futureTask2 = new FutureTask(new CallableC8035i(c8042jM42957a, c8095r4, countDownLatch));
        Thread thread = new Thread(futureTask);
        thread.setName("bdtts-onlineThread");
        thread.start();
        Thread thread2 = new Thread(futureTask2);
        thread2.setName("bdtts-offlineThread");
        thread2.start();
        try {
            LoggerProxy.m42870d("AuthClient", "+ await");
            countDownLatch.await();
            LoggerProxy.m42870d("AuthClient", "- await");
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            futureTask.cancel(true);
            futureTask2.cancel(true);
        }
        C8073o.a aVar = new C8073o.a();
        LoggerProxy.m42870d("AuthClient", "+ mix online get onlineResult=" + aVar);
        try {
            aVar = (C8073o.a) futureTask.get();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            futureTask.cancel(true);
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39377g);
            ttsErrorM42860a.setThrowable(e10);
            aVar.m43004a(ttsErrorM42860a);
        } catch (CancellationException e11) {
            TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39401s);
            ttsErrorM42860a2.setThrowable(e11);
            aVar.m43004a(ttsErrorM42860a2);
        } catch (ExecutionException e12) {
            C7997c3 c7997c3M42859a = C7997c3.m42859a();
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39379h;
            Throwable cause = e12.getCause();
            TtsError ttsErrorM42860a3 = c7997c3M42859a.m42860a(enumC8131x2);
            ttsErrorM42860a3.setThrowable(cause);
            aVar.m43004a(ttsErrorM42860a3);
        }
        LoggerProxy.m42870d("AuthClient", "- online get");
        C8061m.a aVar2 = new C8061m.a();
        LoggerProxy.m42870d("AuthClient", "+ mix offline get offlineResult=" + aVar2);
        try {
            aVar2 = (C8061m.a) futureTask2.get();
        } catch (InterruptedException e13) {
            Thread.currentThread().interrupt();
            futureTask2.cancel(true);
            TtsError ttsErrorM42860a4 = C7997c3.m42859a().m42860a(EnumC8131x2.f39358S);
            ttsErrorM42860a4.setThrowable(e13);
            aVar2.m42992a(ttsErrorM42860a4);
        } catch (CancellationException e14) {
            TtsError ttsErrorM42860a5 = C7997c3.m42859a().m42860a(EnumC8131x2.f39376f0);
            ttsErrorM42860a5.setThrowable(e14);
            aVar2.m42992a(ttsErrorM42860a5);
        } catch (ExecutionException e15) {
            C7997c3 c7997c3M42859a2 = C7997c3.m42859a();
            EnumC8131x2 enumC8131x3 = EnumC8131x2.f39360T;
            Throwable cause2 = e15.getCause();
            TtsError ttsErrorM42860a6 = c7997c3M42859a2.m42860a(enumC8131x3);
            ttsErrorM42860a6.setThrowable(cause2);
            aVar2.m42992a(ttsErrorM42860a6);
        }
        LoggerProxy.m42870d("AuthClient", "- offline get");
        AuthInfo authInfo2 = new AuthInfo();
        authInfo2.setTtsEnum(EnumC8123w2.MIX);
        authInfo2.setOnlineResult(aVar);
        authInfo2.setOfflineResult(aVar2);
        LoggerProxy.m42870d("AuthClient", "end authMix");
        return authInfo2;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public EnumC8123w2 getMode() {
        return this.f38551a.f38693c;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public TtsListener getTtsListener() {
        return this.f38551a.f38692b;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public C8145z4 getTtsParams() {
        return this.f38551a.f38691a;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void setContext(Context context) {
        this.f38551a.getClass();
        C8011e3 c8011e3M42903e = C8011e3.m42903e();
        c8011e3M42903e.getClass();
        c8011e3M42903e.f38759b = new WeakReference<>(context);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void setMode(EnumC8123w2 enumC8123w2) {
        this.f38551a.f38693c = enumC8123w2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.baidu.tts.aop.tts.ITts
    public int setParam(EnumC8088q2 enumC8088q2, String str) {
        EnumC8105t2 enumC8105t2ValueOf;
        EnumC8064m2 enumC8064m2;
        EnumC8117v2 enumC8117v2ValueOf;
        C8145z4 c8145z4 = this.f38551a.f38691a;
        if (c8145z4 != null) {
            C8095r4 c8095r4 = c8145z4.f39499a;
            C8001d0.b bVar = c8095r4.f39215b;
            C8008e0 c8008e0 = c8095r4.f39214a;
            C8103t0.a aVar = c8145z4.f39500b.f39203a;
            int iOrdinal = enumC8088q2.ordinal();
            if (iOrdinal == 4) {
                c8008e0.f38741s = str;
            } else if (iOrdinal == 21) {
                bVar.f38657n = str;
            } else if (iOrdinal == 94) {
                c8008e0.f38746x = str;
            } else if (iOrdinal == 26) {
                try {
                    enumC8105t2ValueOf = EnumC8105t2.valueOf(str);
                } catch (Exception unused) {
                    enumC8105t2ValueOf = EnumC8105t2.DEFAULT;
                }
                c8145z4.f39499a.f39216c = enumC8105t2ValueOf;
            } else if (iOrdinal == 27) {
                aVar.getClass();
                aVar.f39235b = Integer.parseInt(str);
            } else if (iOrdinal == 29) {
                bVar.f38659p = str;
            } else if (iOrdinal == 30) {
                bVar.f38660q = str;
            } else if (iOrdinal == 67 || iOrdinal == 68) {
                c8008e0.getClass();
            } else if (iOrdinal == 70) {
                c8008e0.f38733k = str;
            } else if (iOrdinal != 71) {
                switch (iOrdinal) {
                    case 33:
                        C8095r4 c8095r5 = c8145z4.f39499a;
                        c8095r5.f39214a.f39262a = str;
                        c8095r5.f39215b.f39262a = str;
                        break;
                    case 34:
                        c8145z4.f39499a.f39214a.f39262a = str;
                        break;
                    case 35:
                        c8145z4.f39499a.f39215b.f39262a = str;
                        break;
                    case 36:
                        bVar.getClass();
                        bVar.f38664u = Boolean.valueOf(str).booleanValue();
                        break;
                    case 37:
                        C8095r4 c8095r6 = c8145z4.f39499a;
                        c8095r6.f39214a.f39264c = str;
                        c8095r6.f39215b.f39264c = str;
                        break;
                    case 38:
                        C8095r4 c8095r7 = c8145z4.f39499a;
                        c8095r7.f39214a.f39263b = str;
                        c8095r7.f39215b.f39263b = str;
                        break;
                    case 39:
                        c8008e0.f39265d = str;
                        bVar.f39265d = str;
                        break;
                    case 40:
                        EnumC8070n2[] enumC8070n2ArrValues = EnumC8070n2.values();
                        for (int i10 = 0; i10 < 5 && !enumC8070n2ArrValues[i10].f39037b.equals(str); i10++) {
                        }
                        c8008e0.getClass();
                        break;
                    case 41:
                        c8145z4.f39500b.f39203a.f39234a = Integer.parseInt(str);
                        break;
                    case 42:
                        EnumC8058l2 enumC8058l2M42986a = EnumC8058l2.m42986a(str);
                        c8008e0.getClass();
                        if (enumC8058l2M42986a != null) {
                            c8008e0.f38730h = enumC8058l2M42986a;
                            return 0;
                        }
                        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
                        return -406;
                    case 43:
                        EnumC8064m2[] enumC8064m2ArrValues = EnumC8064m2.values();
                        for (int i11 = 0; i11 < 5; i11++) {
                            enumC8064m2 = enumC8064m2ArrValues[i11];
                            if (enumC8064m2.f39020a.equals(str)) {
                                c8008e0.f38731i = enumC8064m2;
                            }
                            break;
                        }
                        enumC8064m2 = null;
                        c8008e0.f38731i = enumC8064m2;
                        break;
                    case 44:
                        c8008e0.f38732j = str;
                        break;
                    case 45:
                        c8008e0.getClass();
                        break;
                    case 46:
                        c8008e0.getClass();
                        break;
                    case 47:
                        c8008e0.f38729g = str;
                        bVar.f39267f = str;
                        break;
                    case 48:
                        bVar.f38651h = str;
                        break;
                    case 49:
                        bVar.f38652i = str;
                        break;
                    case 50:
                        bVar.f38653j = str;
                        break;
                    case 51:
                        bVar.f38655l = str;
                        break;
                    case 52:
                        bVar.f38654k = str;
                        break;
                    case 53:
                        bVar.f38656m = str;
                        break;
                    case 54:
                        bVar.f38658o = str;
                        break;
                    case 55:
                        bVar.getClass();
                        if (!DataTool.isLong(str)) {
                            EnumC8131x2 enumC8131x3 = EnumC8131x2.f39371d;
                            return -406;
                        }
                        break;
                    case 56:
                        C8095r4 c8095r8 = c8145z4.f39499a;
                        c8095r8.getClass();
                        if (!DataTool.isLong(str)) {
                            EnumC8131x2 enumC8131x4 = EnumC8131x2.f39371d;
                            return -406;
                        }
                        c8095r8.f39214a.f39266e = str;
                        c8095r8.f39215b.f39266e = str;
                        return 0;
                    case 57:
                        return bVar.m42877a(str);
                    case 58:
                        bVar.getClass();
                        break;
                    default:
                        switch (iOrdinal) {
                            case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                                bVar.f38661r = str;
                                break;
                            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                                c8008e0.f38735m = str;
                                break;
                            case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                                c8008e0.f38737o = str;
                                break;
                            case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                                c8008e0.f38738p = Integer.parseInt(str);
                                break;
                            case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                                c8008e0.f38739q = str;
                                break;
                            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                                c8008e0.f38740r = str;
                                break;
                            default:
                                switch (iOrdinal) {
                                    case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                                        bVar.getClass();
                                        if (DataTool.isLong(str)) {
                                            bVar.f38662s = str;
                                        } else {
                                            EnumC8131x2 enumC8131x5 = EnumC8131x2.f39371d;
                                        }
                                        break;
                                    case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                                        try {
                                            enumC8117v2ValueOf = EnumC8117v2.valueOf(str);
                                        } catch (Exception unused2) {
                                            enumC8117v2ValueOf = EnumC8117v2.FOUR_SECOND;
                                        }
                                        c8145z4.f39499a.f39214a.f38736n = (int) enumC8117v2ValueOf.f39300a;
                                        break;
                                    case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                                        int i12 = (int) 4000;
                                        try {
                                            int i13 = Integer.parseInt(str);
                                            if (i13 < 200 || i13 > 6000) {
                                                LoggerProxy.m42871e(C8145z4.f39498c, "ONLINE_REQUEST_TIMEOUT not effect " + str);
                                            } else {
                                                i12 = i13;
                                            }
                                        } catch (NumberFormatException unused3) {
                                            LoggerProxy.m42871e(C8145z4.f39498c, "ONLINE_REQUEST_TIMEOUT not effect " + str);
                                        }
                                        c8145z4.f39499a.f39214a.f38736n = i12;
                                        break;
                                    default:
                                        switch (iOrdinal) {
                                            case 89:
                                                c8008e0.f38743u = str;
                                                break;
                                            case 90:
                                                c8008e0.f38742t = str;
                                                break;
                                            case 91:
                                                c8008e0.f38744v = str;
                                                break;
                                            case 92:
                                                c8008e0.f38745w = str;
                                                break;
                                            default:
                                                switch (iOrdinal) {
                                                    case 96:
                                                        c8008e0.f38747y = str;
                                                        break;
                                                    case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                                                        bVar.getClass();
                                                        break;
                                                    case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                                                        bVar.getClass();
                                                        break;
                                                    case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                                                        bVar.getClass();
                                                        try {
                                                            Boolean.valueOf(str).getClass();
                                                        } catch (Exception e10) {
                                                            LoggerProxy.m42870d("OfflineSynthesizer", "parseBoolean exception = " + e10.getMessage());
                                                        }
                                                        break;
                                                    case 100:
                                                        bVar.getClass();
                                                        if (DataTool.isLong(str)) {
                                                            bVar.f38663t = str;
                                                        } else {
                                                            EnumC8131x2 enumC8131x6 = EnumC8131x2.f39371d;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                c8008e0.f38734l = str;
            }
        }
        return 0;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void setTtsListener(TtsListener ttsListener) {
        C8006d5 c8006d5 = this.f38551a;
        c8006d5.getClass();
        if (ttsListener == null || ttsListener == c8006d5.f38692b) {
            return;
        }
        c8006d5.f38692b = ttsListener;
        C8021g c8021g = c8006d5.f38694d;
        if (c8021g != null) {
            c8021g.m42924a(ttsListener);
        }
    }
}
