package com.baidu.platform.comapi.walknavi.p186g.p187i.p194j;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.j.d */
/* JADX INFO: loaded from: classes3.dex */
public class AsyncTaskC7737d extends AsyncTask<String, Void, String> implements InterfaceC7736c {

    /* JADX INFO: renamed from: a */
    private String f37514a;

    /* JADX INFO: renamed from: b */
    InterfaceC7739f<JSONObject> f37515b;

    public AsyncTaskC7737d(String str, InterfaceC7739f<JSONObject> interfaceC7739f) {
        this.f37515b = interfaceC7739f;
        this.f37514a = str;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(String... strArr) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f37514a).openConnection();
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            C7740a.m41416a("post params = " + strArr[0]);
            dataOutputStream.write(strArr[0].getBytes());
            dataOutputStream.flush();
            dataOutputStream.close();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            httpURLConnection.disconnect();
            return line;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        InterfaceC7739f<JSONObject> interfaceC7739f = this.f37515b;
        if (zIsEmpty) {
            if (interfaceC7739f != null) {
                interfaceC7739f.mo41302a("http error! result is null");
            }
        } else if (interfaceC7739f != null) {
            try {
                this.f37515b.onResponse(new JSONObject(str));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7736c
    /* JADX INFO: renamed from: a */
    public void mo41408a() {
        cancel(true);
        this.f37515b = null;
    }
}
