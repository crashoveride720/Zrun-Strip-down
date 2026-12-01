package com.baidu.p055ar;

import android.text.TextUtils;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ea */
/* JADX INFO: loaded from: classes.dex */
public class C3092ea {

    /* JADX INFO: renamed from: qf */
    public static C3092ea f14746qf;

    /* JADX INFO: renamed from: qg */
    private HashMap<String, String> f14747qg;

    /* JADX INFO: renamed from: qh */
    private String[] f14748qh;

    private C3092ea() {
        this.f14747qg = null;
        this.f14748qh = null;
        HashMap<String, String> mapM13618dt = m13618dt();
        this.f14747qg = mapM13618dt;
        if (mapM13618dt != null) {
            this.f14748qh = m13619i(mapM13618dt);
        }
    }

    public static byte[] decode(String str) {
        try {
            return Base64.decode(str, 0);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ds */
    public static C3092ea m13617ds() {
        if (f14746qf == null) {
            f14746qf = new C3092ea();
        }
        return f14746qf;
    }

    /* JADX INFO: renamed from: dt */
    private HashMap<String, String> m13618dt() {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject("{\n  \"柱状图\": \"<client><widget><type>chart</type><position><xCenterOffset>0</xCenterOffset><widthRatio>0.5</widthRatio></position><ttl>3</ttl><version>2.0</version><chart><type>bar</type><title>使用状况</title><data><x>A</x><y>0.17</y></data><data><x>B</x><y>0.35</y></data><data><x>C</x><y>0.45</y></data><keyMap><x>x</x><y>y</y></keyMap><labelMap><x>名称</x><y>使用占比</y></labelMap></chart></widget></client>\",\n  \"图文\": \"<client><widget><type>graphic</type><position><aspectRatio>3</aspectRatio><xCenterOffset>0</xCenterOffset><widthRatio>0.5</widthRatio></position><ttl>3</ttl><version>2.0</version><graphic><imageUrl>https://bj.bcebos.com/v1/digital-human-background-image/gonghang.png</imageUrl><text>点击此处进入工商银行首页</text><linkUrl>http://www.icbc.com.cn/icbc/</linkUrl></graphic></widget></client>\",\n  \"折线图\": \"<client><widget><type>chart</type><position><xCenterOffset>0</xCenterOffset><widthRatio>0.5</widthRatio></position><ttl>3</ttl><version>2.0</version><chart><type>line</type><title>折线图</title><data><x>1542772693147</x><y1>47</y1><y2>36</y2></data><data><x>1542774493147</x><y1>24</y1><y2>75</y2></data><data><x>1542776293147</x><y1>63</y1><y2>16</y2></data><data><x>1542778093147</x><y1>58</y1><y2>14</y2></data><keyMap><x>x</x><y1>y1</y1><y2>y2</y2></keyMap> <titleMap><y1>客流量</y1><y2>支付笔数</y2></titleMap><labelMap><x>时间</x><y>客流量</y></labelMap><formatX>date</formatX></chart></widget></client>\",\n  \"饼图\": \"<client><widget><type>echart</type><position><xCenterOffset>0</xCenterOffset><widthRatio>1</widthRatio></position><ttl>3</ttl><echart><option><title><text>饼状图示例</text><textStyle><fontSize>14</fontSize><fontWeight>bold</fontWeight></textStyle></title><tooltip><trigger>item</trigger></tooltip><legend><orient>vertical</orient><left>10</left><data>07-19</data><data>07-20</data><data>07-21</data><data>07-22</data></legend><series><type>pie</type><data><name>07-19</name><value>9</value></data><data><name>07-20</name><value>5</value></data><data><name>07-21</name><value>2</value></data><data><name>07-22</name><value>8</value></data></series></option></echart></widget></client>\",\n  \"图片\": \"<client><widget><type>image</type><position><aspectRatio>3.5</aspectRatio><xCenterOffset>0</xCenterOffset><widthRatio>0.5</widthRatio></position><ttl>3</ttl><version>2.0</version><image><id>imageId</id><url>https://bj.bcebos.com/v1/digital-human-background-image/gonghang.png</url></image></widget></client>\"\n}");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (Exception e10) {
            e10.printStackTrace();
            return map;
        }
    }

    /* JADX INFO: renamed from: i */
    private String[] m13619i(HashMap<String, String> map) {
        Set<String> setKeySet = map.keySet();
        String[] strArr = (String[]) setKeySet.toArray(new String[setKeySet.size()]);
        return strArr == null ? new String[0] : strArr;
    }

    /* JADX INFO: renamed from: ap */
    public String m13620ap(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strReplace = str;
        int i10 = 0;
        while (true) {
            String[] strArr = this.f14748qh;
            if (i10 >= strArr.length) {
                return str;
            }
            String str2 = strArr[i10];
            int length = 0;
            while (true) {
                int iIndexOf = strReplace.indexOf(str2, length);
                if (iIndexOf != -1) {
                    str = str.replace(str2, str2 + this.f14747qg.get(this.f14748qh[i10]));
                    strReplace = strReplace.replace(str2, String.format("%" + str2.length() + "s", " "));
                    length = iIndexOf + str2.length();
                }
            }
            i10++;
        }
    }
}
