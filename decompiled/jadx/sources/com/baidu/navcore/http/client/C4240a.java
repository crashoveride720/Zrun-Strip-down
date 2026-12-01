package com.baidu.navcore.http.client;

import com.baidu.mapapi.http.HttpClient;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navcore.http.client.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4240a {
    /* JADX INFO: renamed from: a */
    public static String m18708a(String str, Map<String, String> map, Map<String, String> map2) throws IOException {
        HashMap map3 = new HashMap();
        if (!map2.isEmpty()) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(value);
                map3.put(key, linkedHashSet);
            }
        }
        return m18709b(str, map, map3);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f3  */
    /* JADX INFO: renamed from: b */
    public static String m18709b(String str, Map<String, String> map, Map<String, LinkedHashSet<String>> map2) throws Throwable {
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String str2 = "---------------------------" + System.currentTimeMillis();
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(300000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=".concat(str2));
                DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    if (!map.isEmpty()) {
                        StringBuffer stringBuffer = new StringBuffer();
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            stringBuffer.append("\r\n");
                            stringBuffer.append(HttpClient.ENDFLAG);
                            stringBuffer.append(str2);
                            stringBuffer.append("\r\n");
                            stringBuffer.append("Content-Disposition: form-data; name=\"" + key + "\"\r\n\r\n");
                            stringBuffer.append(value);
                        }
                        dataOutputStream2.write(stringBuffer.toString().getBytes());
                    }
                    if (!map2.isEmpty()) {
                        for (Map.Entry<String, LinkedHashSet<String>> entry2 : map2.entrySet()) {
                            String key2 = entry2.getKey();
                            for (String str3 : entry2.getValue()) {
                                File file = new File(str3);
                                String name = file.getName();
                                String strProbeContentType = Files.probeContentType(Paths.get(str3, new String[0]));
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append("\r\n");
                                stringBuffer2.append(HttpClient.ENDFLAG);
                                stringBuffer2.append(str2);
                                stringBuffer2.append("\r\n");
                                stringBuffer2.append("Content-Disposition: form-data; name=\"" + key2 + "\"; filename=\"" + name + "\"\r\n");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Content-Type:");
                                sb2.append(strProbeContentType);
                                sb2.append("\r\n\r\n");
                                stringBuffer2.append(sb2.toString());
                                dataOutputStream2.write(stringBuffer2.toString().getBytes());
                                DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i10 = dataInputStream.read(bArr);
                                    if (i10 != -1) {
                                        dataOutputStream2.write(bArr, 0, i10);
                                    }
                                }
                                dataInputStream.close();
                            }
                        }
                    }
                    dataOutputStream2.write(("\r\n--" + str2 + "--\r\n").getBytes());
                    dataOutputStream2.flush();
                    StringBuffer stringBuffer3 = new StringBuffer();
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader3.readLine();
                            if (line == null) {
                                String string = stringBuffer3.toString();
                                bufferedReader3.close();
                                dataOutputStream2.close();
                                httpURLConnection.disconnect();
                                return string;
                            }
                            stringBuffer3.append(line);
                            stringBuffer3.append("\n");
                        } catch (IOException e10) {
                            e = e10;
                            bufferedReader2 = bufferedReader3;
                            dataOutputStream = dataOutputStream2;
                            try {
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader3 = bufferedReader2;
                                bufferedReader = bufferedReader3;
                                if (dataOutputStream != null) {
                                    dataOutputStream.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            dataOutputStream = dataOutputStream2;
                            bufferedReader = bufferedReader3;
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    dataOutputStream = dataOutputStream2;
                    bufferedReader2 = null;
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    dataOutputStream = dataOutputStream2;
                    bufferedReader = null;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (IOException e12) {
                e = e12;
                dataOutputStream = null;
                bufferedReader2 = null;
                throw e;
            } catch (Throwable th5) {
                th = th5;
                dataOutputStream = null;
                bufferedReader = null;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException e13) {
            e = e13;
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
        }
    }
}
