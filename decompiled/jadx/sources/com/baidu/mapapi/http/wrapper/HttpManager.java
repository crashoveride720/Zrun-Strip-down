package com.baidu.mapapi.http.wrapper;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.http.wrapper.annotation.DELETE;
import com.baidu.mapapi.http.wrapper.annotation.FileParam;
import com.baidu.mapapi.http.wrapper.annotation.GET;
import com.baidu.mapapi.http.wrapper.annotation.HttpHeader;
import com.baidu.mapapi.http.wrapper.annotation.POST;
import com.baidu.mapapi.http.wrapper.annotation.PUT;
import com.baidu.mapapi.http.wrapper.annotation.QueryString;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class HttpManager {
    public static final String HTTP_DELETE = "DELETE";
    public static final String HTTP_GET = "GET";
    public static final String HTTP_POST = "POST";
    public static final String HTTP_PUT = "PUT";
    private static final String UN_SUPPORT_REQUEST_METHOD = "UN_SUPPORT_REQUEST_METHOD";
    private String host;
    private String prefix;
    private final ExecutorService threadPool;

    public HttpManager(String str, String str2) {
        this.host = "";
        this.prefix = "";
        this.threadPool = ThreadPoolUtils.getThreadPool();
        if (!TextUtils.isEmpty(str)) {
            this.host = str;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.prefix = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Class<?> getGenericReturnType(Method method) {
        return (Class) ((ParameterizedType) method.getGenericReturnType()).getActualTypeArguments()[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeCommonHeader(HttpClient.HttpHeader httpHeader, Class<?> cls, String str) {
        if (httpHeader != null) {
            if (cls == POST.class || cls == PUT.class) {
                httpHeader.setAccept("application/body").setCharset("UTF-8").setConnection("Keep-Alive");
                if (BodyData.TYPE_URL_ENCODED.equals(str)) {
                    httpHeader.setContentType("application/x-www-form-urlencoded");
                }
                if (BodyData.TYPE_FORM_DATA.equals(str)) {
                    httpHeader.setContentType("multipart/form-data;boundary=bd_map_sdk_cc");
                }
                if (BodyData.TYPE_JSON.equals(str)) {
                    httpHeader.setContentType("application/json");
                }
            }
        }
    }

    public <T> T getApiInstance(Class<T> cls) {
        return (T) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.baidu.mapapi.http.wrapper.HttpManager.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                HttpClient httpClient;
                Class cls2;
                ArrayList arrayList;
                ArrayList arrayList2;
                Class<?> returnType = method.getReturnType();
                if (returnType != AsyncResponse.class && returnType != Response.class) {
                    return returnType.newInstance();
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                final HashMap map = new HashMap();
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                String strValue = "";
                String str = "";
                for (int i10 = 0; i10 < objArr.length && i10 < parameterAnnotations.length; i10++) {
                    Annotation[] annotationArr = parameterAnnotations[i10];
                    int length = annotationArr.length;
                    int i11 = 0;
                    while (i11 < length) {
                        Annotation annotation = annotationArr[i11];
                        if (annotation instanceof QueryString) {
                            arrayList3.add(objArr[i10]);
                        }
                        if (annotation instanceof BodyData) {
                            String strValue2 = ((BodyData) annotation).value();
                            arrayList4.add(objArr[i10]);
                            str = strValue2;
                        }
                        if (annotation instanceof HttpHeader) {
                            arrayList5.add(objArr[i10]);
                        }
                        if (annotation instanceof FileParam) {
                            FileParam fileParam = (FileParam) annotation;
                            arrayList = arrayList3;
                            if (fileParam.type() == 2) {
                                Iterator it = ((Map) objArr[i10]).entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Iterator it2 = it;
                                    if (!map.containsKey(entry.getKey())) {
                                        map.put(entry.getKey(), new ArrayList());
                                    }
                                    ((List) map.get(entry.getKey())).add(new FileWrapper((File) entry.getValue()));
                                    it = it2;
                                    arrayList4 = arrayList4;
                                }
                            }
                            arrayList2 = arrayList4;
                            if (fileParam.type() == 3) {
                                for (Iterator it3 = ((Map) objArr[i10]).entrySet().iterator(); it3.hasNext(); it3 = it3) {
                                    Map.Entry entry2 = (Map.Entry) it3.next();
                                    if (!map.containsKey(entry2.getKey())) {
                                        map.put(entry2.getKey(), new ArrayList());
                                    }
                                    if (entry2.getValue() != null) {
                                        File[] fileArr = (File[]) entry2.getValue();
                                        int i12 = 0;
                                        for (int length2 = fileArr.length; i12 < length2; length2 = length2) {
                                            int i13 = i12;
                                            Map.Entry entry3 = entry2;
                                            ((List) map.get(entry3.getKey())).add(new FileWrapper(fileArr[i13]));
                                            i12 = i13 + 1;
                                            entry2 = entry3;
                                        }
                                    }
                                }
                            }
                            if (fileParam.type() == 6) {
                                for (Iterator it4 = ((Map) objArr[i10]).entrySet().iterator(); it4.hasNext(); it4 = it4) {
                                    Map.Entry entry4 = (Map.Entry) it4.next();
                                    if (!map.containsKey(entry4.getKey())) {
                                        map.put(entry4.getKey(), new ArrayList());
                                    }
                                    ((List) map.get(entry4.getKey())).add(entry4.getValue());
                                }
                            }
                            if (fileParam.type() == 7) {
                                for (Iterator it5 = ((Map) objArr[i10]).entrySet().iterator(); it5.hasNext(); it5 = it5) {
                                    Map.Entry entry5 = (Map.Entry) it5.next();
                                    if (!map.containsKey(entry5.getKey())) {
                                        map.put(entry5.getKey(), new ArrayList());
                                    }
                                    if (entry5.getValue() != null) {
                                        FileWrapper[] fileWrapperArr = (FileWrapper[]) entry5.getValue();
                                        int length3 = fileWrapperArr.length;
                                        int i14 = 0;
                                        while (i14 < length3) {
                                            int i15 = i14;
                                            Map.Entry entry6 = entry5;
                                            ((List) map.get(entry6.getKey())).add(fileWrapperArr[i15]);
                                            i14 = i15 + 1;
                                            entry5 = entry6;
                                        }
                                    }
                                }
                            }
                            String strValue3 = fileParam.value();
                            if (!TextUtils.isEmpty(strValue3)) {
                                if (!map.containsKey(strValue3)) {
                                    map.put(strValue3, new ArrayList());
                                }
                                if (fileParam.type() == 0) {
                                    ((List) map.get(strValue3)).add(new FileWrapper((File) objArr[i10]));
                                }
                                if (fileParam.type() == 1) {
                                    File[] fileArr2 = (File[]) objArr[i10];
                                    int i16 = 0;
                                    for (int length4 = fileArr2.length; i16 < length4; length4 = length4) {
                                        File[] fileArr3 = fileArr2;
                                        ((List) map.get(strValue3)).add(new FileWrapper(fileArr3[i16]));
                                        i16++;
                                        fileArr2 = fileArr3;
                                    }
                                }
                                if (fileParam.type() == 4) {
                                    ((List) map.get(strValue3)).add((FileWrapper) objArr[i10]);
                                }
                                if (fileParam.type() == 5) {
                                    ((List) map.get(strValue3)).addAll(Arrays.asList((FileWrapper[]) objArr[i10]));
                                }
                            }
                            i11++;
                            arrayList3 = arrayList;
                            arrayList5 = arrayList5;
                            arrayList4 = arrayList2;
                        } else {
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                        }
                        arrayList5 = arrayList5;
                        i11++;
                        arrayList3 = arrayList;
                        arrayList5 = arrayList5;
                        arrayList4 = arrayList2;
                    }
                }
                ArrayList arrayList6 = arrayList3;
                ArrayList arrayList7 = arrayList4;
                ArrayList arrayList8 = arrayList5;
                Annotation[] annotations = method.getAnnotations();
                int length5 = annotations.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length5) {
                        httpClient = null;
                        cls2 = null;
                        break;
                    }
                    Annotation annotation2 = annotations[i17];
                    if (annotation2 instanceof GET) {
                        httpClient = new HttpClient("GET");
                        strValue = ((GET) annotation2).value();
                        cls2 = GET.class;
                        break;
                    }
                    if (annotation2 instanceof POST) {
                        httpClient = new HttpClient("POST");
                        strValue = ((POST) annotation2).value();
                        cls2 = POST.class;
                        break;
                    }
                    if (annotation2 instanceof PUT) {
                        httpClient = new HttpClient(HttpManager.HTTP_PUT);
                        strValue = ((PUT) annotation2).value();
                        cls2 = PUT.class;
                        break;
                    }
                    if (annotation2 instanceof DELETE) {
                        httpClient = new HttpClient(HttpManager.HTTP_DELETE);
                        strValue = ((DELETE) annotation2).value();
                        cls2 = DELETE.class;
                        break;
                    }
                    i17++;
                }
                if (cls2 == null) {
                    if (returnType == AsyncResponse.class) {
                        AsyncResponse asyncResponse = new AsyncResponse();
                        asyncResponse.onFailed(new Throwable(HttpManager.UN_SUPPORT_REQUEST_METHOD));
                        return asyncResponse;
                    }
                    Response response = new Response();
                    response.setE(new Throwable(HttpManager.UN_SUPPORT_REQUEST_METHOD));
                    return response;
                }
                try {
                    final String strMakeQueryString = ParamsUtils.makeQueryString(arrayList6.toArray());
                    String strMakeQueryString2 = BodyData.TYPE_URL_ENCODED.equals(str) ? ParamsUtils.makeQueryString(arrayList7.toArray()) : BodyData.TYPE_FORM_DATA.equals(str) ? ParamsUtils.makeFormString(arrayList7.toArray()) : ParamsUtils.makeJsonString(arrayList7.toArray());
                    final String str2 = HttpManager.this.host + HttpManager.this.prefix + strValue;
                    final Class genericReturnType = HttpManager.this.getGenericReturnType(method);
                    HttpClient.HttpHeader httpHeader = new HttpClient.HttpHeader();
                    HttpManager.this.makeCommonHeader(httpHeader, cls2, str);
                    httpClient.setHeader(httpHeader.setCustom(ParamsUtils.getParamsMap(arrayList8.toArray())));
                    if (returnType == AsyncResponse.class) {
                        final String str3 = strMakeQueryString2;
                        final AsyncResponse asyncResponse2 = new AsyncResponse();
                        final HttpClient httpClient2 = httpClient;
                        HttpManager.this.threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.HttpManager.1.1
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                HttpClient.HttpResponse httpResponseRequest = httpClient2.request(str2, strMakeQueryString, str3, map);
                                HttpClient.HttpStateError error = httpResponseRequest.getError();
                                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NO_ERROR;
                                AsyncResponse asyncResponse3 = asyncResponse2;
                                if (error != httpStateError) {
                                    asyncResponse3.onFailed(new Throwable(httpResponseRequest.getError().toString()));
                                    return;
                                }
                                try {
                                    asyncResponse3.onSuccess(ParamsUtils.toObject(httpResponseRequest.getData(), genericReturnType));
                                } catch (Exception e10) {
                                    asyncResponse2.onFailed(e10);
                                }
                            }
                        });
                        return asyncResponse2;
                    }
                    Response response2 = new Response();
                    HttpClient.HttpResponse httpResponseRequest = httpClient.request(str2, strMakeQueryString, strMakeQueryString2, map);
                    if (httpResponseRequest.getError() != HttpClient.HttpStateError.NO_ERROR) {
                        response2.setE(new Throwable(httpResponseRequest.getError().toString()));
                        return response2;
                    }
                    try {
                        response2.setData(ParamsUtils.toObject(httpResponseRequest.getData(), genericReturnType));
                        return response2;
                    } catch (Exception e10) {
                        response2.setE(e10);
                        return response2;
                    }
                } catch (Exception e11) {
                    if (returnType == AsyncResponse.class) {
                        AsyncResponse asyncResponse3 = new AsyncResponse();
                        asyncResponse3.onFailed(e11);
                        return asyncResponse3;
                    }
                    Response response3 = new Response();
                    response3.setE(e11);
                    return response3;
                }
            }
        });
    }

    public HttpManager(String str) {
        this(str, "");
    }
}
