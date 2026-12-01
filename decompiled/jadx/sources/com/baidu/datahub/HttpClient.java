package com.baidu.datahub;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HttpClient {
    public static final String HTTP_CLIENT_ERROR = "请求异常";
    public static final String HTTP_METHOD_GET = "GET";
    public static final String HTTP_METHOD_POST = "POST";
    public static final String HTTP_NETWORK_ERROR = "网络异常";
    public static final String HTTP_SERVER_ERROE = "服务异常";
    public static final String HTTP_UNKONW_ERROR = "未知异常";
    private static final String TAG = "HttpClient";
    public static boolean isHttpsEnable = true;
    private ProtoResultCallBack callback;
    private HttpURLConnection connection;
    private int mReadTimeOut;
    private int maxTimeOut;
    private String method;
    private String mUrlStr = null;
    private String mResult = null;
    private HttpStateError error = HttpStateError.NO_ERROR;
    private ContentType contentType = ContentType.FORM_DATA;

    /* JADX INFO: renamed from: com.baidu.datahub.HttpClient$2 */
    public static /* synthetic */ class C35982 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$datahub$HttpClient$ContentType;

        static {
            int[] iArr = new int[ContentType.values().length];
            $SwitchMap$com$baidu$datahub$HttpClient$ContentType = iArr;
            try {
                iArr[ContentType.FORM_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$datahub$HttpClient$ContentType[ContentType.JSON_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum ContentType {
        FORM_DATA,
        JSON_DATA
    }

    public class ErrorType {
        static final int APP_DISABLED_BY_ADMIN = 202;
        static final int APP_SERVER_DISABLED_BY_ADMIN = 240;
        static final int DAY_QUOTA_OVER_LIMIT = 302;
        static final int NO_ERROR = 0;
        static final int ORDER_ATTR_DISMATCH = 1102;
        static final int ORDER_EXIST = 1100;
        static final int ORDER_INVALID = 1101;
        static final int PARAMETER_ERROR = 1000;
        static final int PARENT_ORDER_FINISH = 1106;
        static final int PARENT_ORDER_NOT_EXIST = 1105;
        static final int PART_ORDERS_REG_FAILED = 1104;
        static final int SERVER_INNER = 1;
        static final int SESSION_ROUTE_INVALID = 1200;
        static final int USER_DELETED_BY_ADMIN = 252;

        public ErrorType() {
        }
    }

    public enum HttpStateError {
        NO_ERROR(0),
        NETWORK_ERROR(-2),
        INNER_ERROR(-3),
        URL_ERROR(-4),
        REQUEST_ERROR(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE),
        SERVER_ERROR(500),
        SERVER_INNER(1),
        APP_DISABLED_BY_ADMIN(202),
        APP_SERVER_DISABLED_BY_ADMIN(240),
        USER_DELETED_BY_ADMIN(252),
        DAY_QUOTA_OVER_LIMIT(302),
        PARAM_ERROR(1000),
        ORDER_EXIST(FeatureCodes.BASIC_FILTER),
        ORDER_NOT_EXIST(1101),
        ORDER_ATTR_DISMATCH(1102),
        PART_ORDERS_REG_FAILED(1104),
        PARENT_ORDER_NOT_EXIST(1105),
        PARENT_ORDER_FINISH(1106),
        NO_ROUTE_IN_THE_STATE(1201);

        private int value;

        HttpStateError(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int i10) {
            this.value = i10;
        }
    }

    public static abstract class ProtoResultCallBack {
        public abstract void onFailed(HttpStateError httpStateError, String str);

        public abstract void onSuccess(String str);
    }

    public HttpClient(String str, ProtoResultCallBack protoResultCallBack) {
        this.method = str;
        this.callback = protoResultCallBack;
    }

    private boolean handleResponseMessage(String str) throws Throwable {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                return false;
            }
            int i10 = jSONObject.getInt("status");
            if (i10 == 0) {
                this.error = HttpStateError.NO_ERROR;
            } else {
                if (i10 == 1) {
                    this.error = HttpStateError.SERVER_INNER;
                    BDLog.m15580e(TAG, "Server inner error");
                    return false;
                }
                if (i10 == 202) {
                    BDLog.m15580e(TAG, "app is disabled by admin");
                    this.error = HttpStateError.APP_DISABLED_BY_ADMIN;
                    return false;
                }
                if (i10 == 240) {
                    BDLog.m15580e(TAG, "app server is disabled by admin");
                    this.error = HttpStateError.APP_SERVER_DISABLED_BY_ADMIN;
                    return false;
                }
                if (i10 == 252) {
                    BDLog.m15580e(TAG, "user is deleted by admin");
                    this.error = HttpStateError.USER_DELETED_BY_ADMIN;
                    return false;
                }
                if (i10 == 302) {
                    BDLog.m15580e(TAG, "day quota is over limit");
                    this.error = HttpStateError.DAY_QUOTA_OVER_LIMIT;
                    return false;
                }
                if (i10 == 1000) {
                    BDLog.m15580e(TAG, "parameter error");
                    this.error = HttpStateError.PARAM_ERROR;
                    return false;
                }
                if (i10 == 1200) {
                    BDLog.m15580e(TAG, "invalid session_id or route_id");
                    this.error = HttpStateError.PARAM_ERROR;
                    return false;
                }
                switch (i10) {
                    case FeatureCodes.BASIC_FILTER /* 1100 */:
                        BDLog.m15580e(TAG, "order already exist");
                        this.error = HttpStateError.ORDER_EXIST;
                        break;
                    case 1101:
                        BDLog.m15580e(TAG, "order doesn't exist");
                        this.error = HttpStateError.ORDER_NOT_EXIST;
                        return false;
                    case 1102:
                        BDLog.m15580e(TAG, "orderInfo attributes dismatch");
                        this.error = HttpStateError.ORDER_ATTR_DISMATCH;
                        return false;
                    default:
                        switch (i10) {
                            case 1104:
                                BDLog.m15580e(TAG, "part of orders register failed");
                                this.error = HttpStateError.PART_ORDERS_REG_FAILED;
                                return false;
                            case 1105:
                                BDLog.m15580e(TAG, "parent order not exist");
                                this.error = HttpStateError.PARENT_ORDER_NOT_EXIST;
                                return false;
                            case 1106:
                                BDLog.m15580e(TAG, "parent order finish");
                                this.error = HttpStateError.PARENT_ORDER_FINISH;
                                return false;
                            default:
                                return false;
                        }
                }
            }
            return true;
        } catch (JSONException e10) {
            BDLog.m15580e(TAG, "Parse json happened exception");
            e10.printStackTrace();
            return false;
        }
    }

    private HttpURLConnection initHttpsUrlConnection(ContentType contentType) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(this.mUrlStr);
            if (isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.baidu.datahub.HttpClient.1
                    @Override // javax.net.ssl.HostnameVerifier
                    public boolean verify(String str, SSLSession sSLSession) {
                        return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
                    }
                });
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setRequestMethod(this.method);
            if (this.method.equals("POST")) {
                httpURLConnection.setDoOutput(true);
                setContentType(httpURLConnection, contentType);
            } else if (this.method.equals("GET")) {
                httpURLConnection.setDoOutput(false);
            }
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(this.maxTimeOut);
            httpURLConnection.setReadTimeout(this.mReadTimeOut);
            return httpURLConnection;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void setContentType(URLConnection uRLConnection, ContentType contentType) {
        if (uRLConnection == null || contentType == null || C35982.$SwitchMap$com$baidu$datahub$HttpClient$ContentType[contentType.ordinal()] != 2) {
            return;
        }
        uRLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
    }

    public boolean checkNetwork() {
        ConnectivityManager connectivityManager;
        try {
            if (ContextHelper.getContext() == null || (connectivityManager = (ConnectivityManager) ContextHelper.getContext().getSystemService("connectivity")) == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[Catch: Exception -> 0x00bd, SYNTHETIC, TRY_LEAVE, TryCatch #1 {Exception -> 0x00bd, blocks: (B:14:0x0044, B:43:0x00b9, B:47:0x00c2, B:48:0x00c8, B:50:0x00cc, B:53:0x00d2, B:55:0x00d7, B:56:0x00dd, B:58:0x00e1, B:90:0x014d, B:93:0x0154, B:94:0x015a, B:96:0x015e, B:97:0x0161, B:80:0x0133, B:83:0x013a, B:84:0x0140, B:86:0x0144, B:71:0x0116, B:72:0x0119, B:74:0x011d), top: B:102:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0133 A[Catch: Exception -> 0x00bd, TRY_ENTER, TryCatch #1 {Exception -> 0x00bd, blocks: (B:14:0x0044, B:43:0x00b9, B:47:0x00c2, B:48:0x00c8, B:50:0x00cc, B:53:0x00d2, B:55:0x00d7, B:56:0x00dd, B:58:0x00e1, B:90:0x014d, B:93:0x0154, B:94:0x015a, B:96:0x015e, B:97:0x0161, B:80:0x0133, B:83:0x013a, B:84:0x0140, B:86:0x0144, B:71:0x0116, B:72:0x0119, B:74:0x011d), top: B:102:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0144 A[Catch: Exception -> 0x00bd, TryCatch #1 {Exception -> 0x00bd, blocks: (B:14:0x0044, B:43:0x00b9, B:47:0x00c2, B:48:0x00c8, B:50:0x00cc, B:53:0x00d2, B:55:0x00d7, B:56:0x00dd, B:58:0x00e1, B:90:0x014d, B:93:0x0154, B:94:0x015a, B:96:0x015e, B:97:0x0161, B:80:0x0133, B:83:0x013a, B:84:0x0140, B:86:0x0144, B:71:0x0116, B:72:0x0119, B:74:0x011d), top: B:102:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x014d A[Catch: Exception -> 0x00bd, TryCatch #1 {Exception -> 0x00bd, blocks: (B:14:0x0044, B:43:0x00b9, B:47:0x00c2, B:48:0x00c8, B:50:0x00cc, B:53:0x00d2, B:55:0x00d7, B:56:0x00dd, B:58:0x00e1, B:90:0x014d, B:93:0x0154, B:94:0x015a, B:96:0x015e, B:97:0x0161, B:80:0x0133, B:83:0x013a, B:84:0x0140, B:86:0x0144, B:71:0x0116, B:72:0x0119, B:74:0x011d), top: B:102:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x015e A[Catch: Exception -> 0x00bd, TryCatch #1 {Exception -> 0x00bd, blocks: (B:14:0x0044, B:43:0x00b9, B:47:0x00c2, B:48:0x00c8, B:50:0x00cc, B:53:0x00d2, B:55:0x00d7, B:56:0x00dd, B:58:0x00e1, B:90:0x014d, B:93:0x0154, B:94:0x015a, B:96:0x015e, B:97:0x0161, B:80:0x0133, B:83:0x013a, B:84:0x0140, B:86:0x0144, B:71:0x0116, B:72:0x0119, B:74:0x011d), top: B:102:0x0044 }] */
    public void request(String str, String str2, ContentType contentType) throws Throwable {
        OutputStream outputStream;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        BufferedReader bufferedReader;
        IOException e10;
        InputStream inputStream4;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        HttpStateError httpStateError;
        this.mUrlStr = str;
        if (!checkNetwork()) {
            BDLog.m15580e(TAG, "check network failed");
            this.callback.onFailed(HttpStateError.NETWORK_ERROR, null);
            return;
        }
        if (TextUtils.isEmpty(this.mUrlStr)) {
            BDLog.m15580e(TAG, "url can not be empty");
            this.callback.onFailed(HttpStateError.URL_ERROR, null);
            return;
        }
        HttpURLConnection httpURLConnectionInitHttpsUrlConnection = initHttpsUrlConnection(contentType);
        this.connection = httpURLConnectionInitHttpsUrlConnection;
        if (httpURLConnectionInitHttpsUrlConnection == null) {
            BDLog.m15580e(TAG, "url connection failed");
            this.callback.onFailed(HttpStateError.INNER_ERROR, null);
            return;
        }
        try {
            httpURLConnectionInitHttpsUrlConnection.connect();
            if (str2 != null) {
                try {
                    outputStream = this.connection.getOutputStream();
                    try {
                        outputStream.write(str2.getBytes());
                    } catch (IOException e11) {
                        e = e11;
                        inputStream2 = null;
                        e10 = e;
                        inputStream4 = inputStream2;
                        bufferedReader = null;
                        e10.printStackTrace();
                        this.callback.onFailed(HttpStateError.INNER_ERROR, null);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream4 != null) {
                            bufferedReader.close();
                            inputStream4.close();
                        }
                        httpURLConnection2 = this.connection;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        inputStream3 = inputStream;
                        bufferedReader = null;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream3 != null) {
                            bufferedReader.close();
                            inputStream3.close();
                        }
                        httpURLConnection = this.connection;
                        if (httpURLConnection != null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (IOException e12) {
                    e = e12;
                    outputStream = null;
                    inputStream2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = null;
                    inputStream = null;
                }
            } else {
                outputStream = null;
            }
            int responseCode = this.connection.getResponseCode();
            if (200 != responseCode) {
                BDLog.m15580e(TAG, "responseCode is: " + responseCode);
                if (responseCode != -1) {
                    httpStateError = HttpStateError.NETWORK_ERROR;
                    httpStateError.setValue(responseCode);
                } else {
                    httpStateError = HttpStateError.INNER_ERROR;
                }
                this.callback.onFailed(httpStateError, null);
                if (outputStream != null) {
                    outputStream.close();
                }
                HttpURLConnection httpURLConnection3 = this.connection;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                    return;
                }
                return;
            }
            inputStream4 = this.connection.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream4, "UTF-8"));
                try {
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            int i10 = bufferedReader.read();
                            if (i10 == -1) {
                                break;
                            } else {
                                stringBuffer.append((char) i10);
                            }
                            inputStream3 = inputStream4;
                            th = th;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream3 != null && bufferedReader != null) {
                                bufferedReader.close();
                                inputStream3.close();
                            }
                            httpURLConnection = this.connection;
                            if (httpURLConnection != null) {
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                        String string = stringBuffer.toString();
                        this.mResult = string;
                        BDLog.m15580e(TAG, string);
                        if (handleResponseMessage(this.mResult)) {
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream4 != null) {
                                bufferedReader.close();
                                inputStream4.close();
                            }
                            HttpURLConnection httpURLConnection4 = this.connection;
                            if (httpURLConnection4 != null) {
                                httpURLConnection4.disconnect();
                            }
                            this.callback.onSuccess(this.mResult);
                            return;
                        }
                        this.callback.onFailed(this.error, this.mResult);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream4 != null) {
                            bufferedReader.close();
                            inputStream4.close();
                        }
                        HttpURLConnection httpURLConnection5 = this.connection;
                        if (httpURLConnection5 != null) {
                            httpURLConnection5.disconnect();
                            return;
                        }
                        return;
                    } catch (IOException e13) {
                        e10 = e13;
                        e10.printStackTrace();
                        this.callback.onFailed(HttpStateError.INNER_ERROR, null);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream4 != null && bufferedReader != null) {
                            bufferedReader.close();
                            inputStream4.close();
                        }
                        httpURLConnection2 = this.connection;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th4) {
                    inputStream3 = inputStream4;
                    th = th4;
                }
            } catch (IOException e14) {
                inputStream2 = inputStream4;
                e = e14;
                e10 = e;
                inputStream4 = inputStream2;
                bufferedReader = null;
                e10.printStackTrace();
                this.callback.onFailed(HttpStateError.INNER_ERROR, null);
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream4 != null) {
                    bufferedReader.close();
                    inputStream4.close();
                }
                httpURLConnection2 = this.connection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                    return;
                }
                return;
            } catch (Throwable th5) {
                inputStream = inputStream4;
                th = th5;
                inputStream3 = inputStream;
                bufferedReader = null;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream3 != null) {
                    bufferedReader.close();
                    inputStream3.close();
                }
                httpURLConnection = this.connection;
                if (httpURLConnection != null) {
                    throw th;
                }
                httpURLConnection.disconnect();
                throw th;
            }
            inputStream3 = inputStream4;
            th = th4;
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream3 != null) {
                bufferedReader.close();
                inputStream3.close();
            }
            httpURLConnection = this.connection;
            if (httpURLConnection != null) {
                throw th;
            }
            httpURLConnection.disconnect();
            throw th;
        } catch (Exception e15) {
            e15.printStackTrace();
            this.callback.onFailed(HttpStateError.INNER_ERROR, null);
        }
    }

    public void setMaxTimeOut(int i10) {
        this.maxTimeOut = i10;
    }

    public void setReadTimeOut(int i10) {
        this.mReadTimeOut = i10;
    }
}
