package p789zl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.platform.comapi.UIMsg;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.http.StatusLine;
import org.bouncycastle.math.Primes;
import p467lq.C15836a;
import p490n6.C16412h0;
import p739xn.C20221e0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: zl.y0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21328y0 {

    /* JADX INFO: renamed from: a */
    public static final a f103277a = new a(null);

    /* JADX INFO: renamed from: zl.y0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m99405a(int i10) {
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 1) {
                return 3;
            }
            if (i10 == 2) {
                return 2;
            }
            if (i10 == 3 || i10 == 4 || i10 == 5) {
                return 9;
            }
            if (i10 == 26) {
                return 12;
            }
            if (i10 == 27 || i10 == 34) {
                return 13;
            }
            if (i10 == 301) {
                return 7;
            }
            switch (i10) {
                case 7:
                    return 7;
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    return 8;
                default:
                    switch (i10) {
                        case 14:
                            return 11;
                        case 15:
                            return 12;
                        case 16:
                        case 17:
                            return 13;
                        default:
                            switch (i10) {
                                case 21:
                                    return 7;
                                case 22:
                                case 23:
                                case 24:
                                    return 8;
                                default:
                                    switch (i10) {
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                            return 23;
                                        default:
                                            switch (i10) {
                                                case 53:
                                                case 54:
                                                case 55:
                                                case 56:
                                                case 57:
                                                case 58:
                                                    return 23;
                                                default:
                                                    return 2;
                                            }
                                    }
                            }
                    }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX INFO: renamed from: b */
        public final int m99406b(int i10) {
            if (i10 == 499) {
                return 15;
            }
            if (i10 != 999 && i10 != 900 && i10 != 901) {
                switch (i10) {
                    case 100:
                        break;
                    case 101:
                        return 3;
                    case 102:
                        return 6;
                    case 103:
                        return 1;
                    case 104:
                        return 2;
                    default:
                        switch (i10) {
                            case 200:
                            case 201:
                            case 202:
                            case 203:
                            case 204:
                                break;
                            case FAUEnum.PR_TRACK_FAILED /* 205 */:
                            case FAUEnum.PR_TRACK_ERROR /* 206 */:
                            case FAUEnum.PR_TRACK_NO_RESULT /* 207 */:
                            case 208:
                            case 209:
                            case 210:
                            case Primes.SMALL_FACTOR_LIMIT /* 211 */:
                            case 212:
                            case Command.CMD_GET_LOW_LATENCY_SETTINGS /* 213 */:
                                return 2;
                            default:
                                switch (i10) {
                                    case 300:
                                    case 301:
                                        return 9;
                                    case 302:
                                    case 303:
                                    case 304:
                                        return 24;
                                    case 305:
                                    case 309:
                                        return 7;
                                    case ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA /* 306 */:
                                    case StatusLine.HTTP_PERM_REDIRECT /* 308 */:
                                    case 313:
                                    case 314:
                                        return 16;
                                    case StatusLine.HTTP_TEMP_REDIRECT /* 307 */:
                                    case 315:
                                    case 316:
                                        return 8;
                                    case 310:
                                    case 311:
                                    case 312:
                                    case 317:
                                    case 318:
                                        return 55;
                                    default:
                                        switch (i10) {
                                            case 399:
                                                return 16;
                                            case UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE /* 400 */:
                                            case 408:
                                                return 11;
                                            case ARPMessageType.MSG_SWITCH_APP_TYPE /* 401 */:
                                            case 409:
                                                return 12;
                                            case 402:
                                            case 403:
                                            case 410:
                                                return 13;
                                            case 404:
                                            case 405:
                                            case 406:
                                                return 14;
                                            case 407:
                                                return 15;
                                            default:
                                                switch (i10) {
                                                    case 501:
                                                    case 502:
                                                        return 23;
                                                    case 503:
                                                    case 504:
                                                        return 2;
                                                    default:
                                                        switch (i10) {
                                                            case 507:
                                                            case 508:
                                                                return 2;
                                                            case 509:
                                                            case 510:
                                                            case 511:
                                                            case 512:
                                                            case 513:
                                                                return 23;
                                                            default:
                                                                return 0;
                                                        }
                                                }
                                        }
                                }
                        }
                        break;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: c */
        public final int m99407c(int i10) {
            switch (i10) {
                case 200:
                case 201:
                case 202:
                case 210:
                case Primes.SMALL_FACTOR_LIMIT /* 211 */:
                case 212:
                case 221:
                case 230:
                case 231:
                case 232:
                    return 24;
                case 300:
                case 301:
                case 500:
                    return 7;
                case 302:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 511:
                    return 16;
                case 321:
                case 520:
                case 521:
                case 522:
                case BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM /* 531 */:
                    return 9;
                case 501:
                case 502:
                case 503:
                case 504:
                    return 8;
                case UIMsg.MSG_MAP_PANO_DATA /* 600 */:
                case 612:
                case 615:
                    return 11;
                case 601:
                case 611:
                case 613:
                case 616:
                case 620:
                case 621:
                case 622:
                    return 15;
                case 602:
                    return 13;
                case 701:
                case 711:
                case 721:
                case 731:
                case 741:
                case 751:
                case 761:
                case 771:
                case 781:
                    return 23;
                case 800:
                    return 0;
                case 801:
                case 802:
                    return 1;
                case 803:
                    return 3;
                case 804:
                    return 2;
                default:
                    return 0;
            }
        }

        @SuppressLint({"MissingPermission"})
        /* JADX INFO: renamed from: d */
        public final void m99408d(Context context) {
            context.getClass();
            if (Build.VERSION.SDK_INT >= 28) {
                if (XXPermissions.isGrantedPermissions(context, Permission.ANSWER_PHONE_CALLS)) {
                    Object systemService = context.getSystemService("telecom");
                    systemService.getClass();
                    ((TelecomManager) systemService).endCall();
                    return;
                }
                return;
            }
            try {
                Object systemService2 = context.getSystemService("phone");
                systemService2.getClass();
                TelephonyManager telephonyManager = (TelephonyManager) systemService2;
                Method declaredMethod = Class.forName(telephonyManager.getClass().getName()).getDeclaredMethod("getITelephony", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(telephonyManager, null);
                Class.forName(objInvoke.getClass().getName()).getDeclaredMethod("endCall", null).invoke(objInvoke, null);
            } catch (Exception e10) {
                C15836a.f84054a.mo80954b("EndCall EndCall Error：" + e10, new Object[0]);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: e */
        public final String m99409e(float f10) {
            float f11 = 10;
            String str = new DecimalFormat("0.0").format(Float.valueOf(((float) Math.floor(f10 * f11)) / f11));
            str.getClass();
            return str;
        }

        /* JADX INFO: renamed from: f */
        public final String m99410f(byte b10) {
            if (b10 == 0) {
                return "zh-CN";
            }
            if (b10 == 1) {
                return "en-US";
            }
            if (b10 == 2) {
                return "zh-TW";
            }
            if (b10 == 3) {
                return "ja-JP";
            }
            if (b10 == 4) {
                return "ko-KR";
            }
            if (b10 == 5) {
                return "th-TH";
            }
            if (b10 == 6) {
                return "fr-FR";
            }
            if (b10 == 7) {
                return "de-DE";
            }
            if (b10 == 8) {
                return "ru-RU";
            }
            if (b10 == 9) {
                return "ar";
            }
            if (b10 == 10) {
                return "it";
            }
            if (b10 == 11) {
                return "pl-PL";
            }
            if (b10 == 12) {
                return "el-GR";
            }
            if (b10 == 13) {
                return "pt-PT";
            }
            if (b10 == 14) {
                return "tr-TR";
            }
            if (b10 == 15) {
                return "nl-NL";
            }
            if (b10 == 16) {
                return "fa-IR";
            }
            if (b10 == 17) {
                return "he-IL";
            }
            if (b10 == 18) {
                return "es-ES";
            }
            if (b10 == 19) {
                return "hi-IN";
            }
            if (b10 == 20) {
                return "vi-VN";
            }
            if (b10 == 21) {
                return "ms-MY";
            }
            if (b10 == 22) {
                return "cs-CZ";
            }
            if (b10 == 23) {
                return "sk-SK";
            }
            if (b10 == 24) {
                return "id-ID";
            }
            return (b10 != 25 && b10 == 26) ? "bg-BG" : "en-US";
        }

        /* JADX INFO: renamed from: g */
        public final int m99411g(int i10, int i11) {
            if (i11 >= 0 && i11 < 44) {
                return (i10 & (1 << i11)) != 0 ? 1 : 0;
            }
            C16412h0.m82600a("bitPosition必须在0到43之间");
            return 0;
        }

        /* JADX INFO: renamed from: h */
        public final int m99412h(byte[] bArr, int i10) {
            bArr.getClass();
            if (i10 < 0 || i10 >= bArr.length * 8) {
                return 0;
            }
            return ((bArr[i10 / 8] & 255) >> (i10 % 8)) & 1;
        }

        /* JADX INFO: renamed from: i */
        public final String m99413i(Context context, String str) {
            Exception exc;
            context.getClass();
            if (str == null || C15526s.m79938b(str, "")) {
                return null;
            }
            try {
                Cursor cursorQuery = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{C11807bt.f67111s}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    try {
                        C15836a.f84054a.mo80953a("contactName " + string + " " + cursorQuery + " ", new Object[0]);
                        str = string;
                    } catch (Exception e10) {
                        exc = e10;
                        str = string;
                        C15836a.f84054a.mo80954b("getContactName 出錯 ", exc);
                        return str;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return str;
            } catch (Exception e11) {
                exc = e11;
            }
        }

        /* JADX INFO: renamed from: j */
        public final Context m99414j() {
            Context applicationContext = MyApp.f69527f.m66896a().getApplicationContext();
            applicationContext.getClass();
            return applicationContext;
        }

        /* JADX INFO: renamed from: k */
        public final int m99415k(int i10) {
            int i11 = 0;
            if (i10 == 0) {
                return 0;
            }
            int i12 = i10 & (-i10);
            while (i12 > 1) {
                i12 >>= 1;
                i11++;
            }
            return i11;
        }

        /* JADX INFO: renamed from: l */
        public final int m99416l(long j10) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochSecond(j10), ZoneId.systemDefault());
            ZonedDateTime zonedDateTimeAtStartOfDay = zonedDateTimeOfInstant.toLocalDate().atStartOfDay(zonedDateTimeOfInstant.getZone());
            ZonedDateTime zonedDateTimeMinusSeconds = zonedDateTimeAtStartOfDay.plusDays(1L).minusSeconds(1L);
            if (j10 < zonedDateTimeAtStartOfDay.toEpochSecond()) {
                return 0;
            }
            if (j10 > zonedDateTimeMinusSeconds.toEpochSecond()) {
                return 1440;
            }
            return (int) (ChronoUnit.SECONDS.between(zonedDateTimeAtStartOfDay, zonedDateTimeOfInstant) / ((long) 60));
        }

        /* JADX INFO: renamed from: m */
        public final String m99417m(Context context, int i10) {
            context.getClass();
            if (i10 == 0) {
                String string = context.getString(R.string.common_never);
                string.getClass();
                return string;
            }
            if (i10 == 127) {
                String string2 = context.getString(R.string.common_everyday);
                string2.getClass();
                return string2;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr = {context.getString(R.string.mon), context.getString(R.string.tue), context.getString(R.string.wed), context.getString(R.string.thu), context.getString(R.string.fri), context.getString(R.string.sat), context.getString(R.string.sun)};
            for (int i11 = 0; i11 < 7; i11++) {
                if (C21328y0.f103277a.m99411g(i10, i11) == 1) {
                    arrayList.add(strArr[i11]);
                }
            }
            return C20771a0.m97542h0(arrayList, " 、", null, null, 0, null, null, 62, null);
        }

        /* JADX INFO: renamed from: n */
        public final String m99418n(byte b10) {
            if (b10 == 0) {
                return "zh";
            }
            if (b10 == 1) {
                return "en";
            }
            if (b10 == 2) {
                return "cht";
            }
            if (b10 == 3) {
                return "jp";
            }
            if (b10 == 4) {
                return "kor";
            }
            if (b10 == 5) {
                return "th";
            }
            if (b10 == 6) {
                return "fra";
            }
            if (b10 == 7) {
                return "de";
            }
            if (b10 == 8) {
                return "ru";
            }
            if (b10 == 9) {
                return "ara";
            }
            if (b10 == 10) {
                return "it";
            }
            if (b10 == 11) {
                return C11807bt.f67022aF;
            }
            if (b10 == 12) {
                return "el";
            }
            if (b10 == 13) {
                return "pt";
            }
            if (b10 == 15) {
                return "nl";
            }
            if (b10 == 18) {
                return "spa";
            }
            if (b10 == 20) {
                return "vie";
            }
            if (b10 == 22) {
                return "cs";
            }
            return b10 == 26 ? "bul" : "es_US";
        }

        /* JADX INFO: renamed from: o */
        public final long m99419o(Context context) throws PackageManager.NameNotFoundException {
            context.getClass();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            packageInfo.getClass();
            return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        }

        /* JADX INFO: renamed from: p */
        public final String m99420p(Context context) throws PackageManager.NameNotFoundException {
            context.getClass();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            packageInfo.getClass();
            String str = packageInfo.versionName;
            return str == null ? "" : str;
        }

        /* JADX INFO: renamed from: q */
        public final List<UUID> m99421q(byte[] bArr) {
            ArrayList arrayList = new ArrayList();
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byte b10 = byteBufferOrder.get();
            while (byteBufferOrder.remaining() > b10 && b10 != 0) {
                byte b11 = byteBufferOrder.get();
                if (b11 == 2 || b11 == 3) {
                    while (b10 >= 2) {
                        C15518n0 c15518n0 = C15518n0.f83341a;
                        UUID uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Arrays.copyOf(new Object[]{Short.valueOf(byteBufferOrder.getShort())}, 1)));
                        uuidFromString.getClass();
                        arrayList.add(uuidFromString);
                        b10 = (byte) (b10 - 2);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } else if (b11 == 6 || b11 == 7) {
                    while (b10 >= 16) {
                        arrayList.add(new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong()));
                        b10 = (byte) (b10 - 16);
                    }
                    C20221e0 c20221e1 = C20221e0.f100007a;
                } else if (b11 != -1) {
                    byteBufferOrder.position((byteBufferOrder.position() + b10) - 1);
                } else if (b10 == 9) {
                    C15518n0 c15518n1 = C15518n0.f83341a;
                    UUID uuidFromString2 = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Arrays.copyOf(new Object[]{Short.valueOf(byteBufferOrder.getShort())}, 1)));
                    uuidFromString2.getClass();
                    arrayList.add(uuidFromString2);
                    byteBufferOrder.position(byteBufferOrder.position() + 6);
                } else {
                    byteBufferOrder.position((byteBufferOrder.position() + b10) - 1);
                }
                b10 = byteBufferOrder.get();
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: r */
        public final int m99422r(int i10, int i11, int i12) {
            if (i11 < 0 || i11 >= 32) {
                C16412h0.m82600a("bitPosition must be between 0 and 31");
                return 0;
            }
            if (i12 == 0 || i12 == 1) {
                int i13 = 1 << i11;
                return i12 == 1 ? i10 | i13 : i10 & (~i13);
            }
            C16412h0.m82600a("bitValue must be 0 or 1");
            return 0;
        }

        public a() {
        }
    }
}
