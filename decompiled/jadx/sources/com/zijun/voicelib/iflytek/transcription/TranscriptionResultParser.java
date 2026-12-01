package com.zijun.voicelib.iflytek.transcription;

import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.iflytek.sparkchain.core.raasr.RAASR;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONObject;
import p467lq.C15836a;
import p687vo.C19604b0;
import p765yn.C20796n;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: loaded from: classes5.dex */
public final class TranscriptionResultParser {
    private final String TAG = "TranscriptionResultParser";

    public static final class ParsedSentence {
        private final List<TranscriptionSegment> segments;
        private final String text;

        public ParsedSentence(String str, List<TranscriptionSegment> list) {
            str.getClass();
            list.getClass();
            this.text = str;
            this.segments = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedSentence copy$default(ParsedSentence parsedSentence, String str, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = parsedSentence.text;
            }
            if ((i10 & 2) != 0) {
                list = parsedSentence.segments;
            }
            return parsedSentence.copy(str, list);
        }

        public final String component1() {
            return this.text;
        }

        public final List<TranscriptionSegment> component2() {
            return this.segments;
        }

        public final ParsedSentence copy(String str, List<TranscriptionSegment> list) {
            str.getClass();
            list.getClass();
            return new ParsedSentence(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedSentence)) {
                return false;
            }
            ParsedSentence parsedSentence = (ParsedSentence) obj;
            return C15526s.m79938b(this.text, parsedSentence.text) && C15526s.m79938b(this.segments, parsedSentence.segments);
        }

        public final List<TranscriptionSegment> getSegments() {
            return this.segments;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.segments.hashCode();
        }

        public String toString() {
            return "ParsedSentence(text=" + this.text + ", segments=" + this.segments + ")";
        }
    }

    private final ParsedSentence parseJson1Best(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("st");
            if (jSONObjectOptJSONObject == null) {
                return new ParsedSentence("", C20803r.m97725l());
            }
            String strOptString = jSONObjectOptJSONObject.optString("bg");
            strOptString.getClass();
            Long lM93804x = C19604b0.m93804x(strOptString);
            long jLongValue = lM93804x != null ? lM93804x.longValue() : 0L;
            String strOptString2 = jSONObjectOptJSONObject.optString("ed");
            strOptString2.getClass();
            Long lM93804x2 = C19604b0.m93804x(strOptString2);
            long jLongValue2 = lM93804x2 != null ? lM93804x2.longValue() : 0L;
            String strOptString3 = jSONObjectOptJSONObject.optString("rl");
            strOptString3.getClass();
            if (strOptString3.length() <= 0) {
                strOptString3 = null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("rt");
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                int i10 = 0;
                while (i10 < length) {
                    JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i10).optJSONArray("ws");
                    if (jSONArrayOptJSONArray2 != null) {
                        int length2 = jSONArrayOptJSONArray2.length();
                        int i11 = 0;
                        while (i11 < length2) {
                            JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i11);
                            int i12 = i11;
                            String str2 = strOptString3;
                            long jOptLong = jSONObject.optLong("wb", 0L);
                            long jOptLong2 = jSONObject.optLong("we", 0L);
                            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cw");
                            if (jSONArrayOptJSONArray3 != null) {
                                int length3 = jSONArrayOptJSONArray3.length();
                                int i13 = 0;
                                while (i13 < length3) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i13);
                                    String strOptString4 = jSONObject2.optString("w", "");
                                    String strOptString5 = jSONObject2.optString("wp", "n");
                                    strOptString4.getClass();
                                    strOptString5.getClass();
                                    arrayList.add(new WordInfo(strOptString4, jOptLong, jOptLong2, strOptString5));
                                    sb2.append(strOptString4);
                                    i13++;
                                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                }
                            }
                            i11 = i12 + 1;
                            strOptString3 = str2;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        }
                    }
                    i10++;
                    strOptString3 = strOptString3;
                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                }
            }
            return new ParsedSentence(sb2.toString(), C20802q.m97718e(new TranscriptionSegment(sb2.toString(), jLongValue, jLongValue2, strOptString3, arrayList)));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.TAG).mo80955c(e10, "解析json_1best失败", new Object[0]);
            return new ParsedSentence("", C20803r.m97725l());
        }
    }

    private final List<RoleSegment> parseRoleInfo(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rl_track");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                String strOptString = jSONObject2.optString("rl");
                strOptString.getClass();
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                String strOptString2 = jSONObject2.optString(ARPScriptEnvironment.KEY_DATA_PIP_TRACK);
                strOptString2.getClass();
                if (strOptString2.length() <= 0) {
                    strOptString2 = null;
                }
                if (strOptString != null) {
                    linkedHashMap.put(strOptString, strOptString2);
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new RoleSegment((String) entry.getKey(), (String) entry.getValue(), null, 4, null));
            }
            return arrayList;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.TAG).mo80955c(e10, "解析角色信息失败", new Object[0]);
            return null;
        }
    }

    public final ParsedTranscription parseOrderResult(String str, String str2, RAASR.RaAsrTransResult[] raAsrTransResultArr, long j10) {
        str.getClass();
        str2.getClass();
        C15836a.f84054a.m80962q(this.TAG).mo80953a("解析转写结果: orderId=" + str + ", duration=" + j10, new Object[0]);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("lattice");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("lattice2");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AnnotatedPrivateKey.LABEL);
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String strOptString = jSONArrayOptJSONArray.getJSONObject(i10).optString("json_1best");
                    strOptString.getClass();
                    if (strOptString.length() > 0) {
                        ParsedSentence json1Best = parseJson1Best(strOptString);
                        arrayList.addAll(json1Best.getSegments());
                        sb2.append(json1Best.getText());
                    }
                }
            }
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    String strOptString2 = jSONArrayOptJSONArray2.getJSONObject(i11).optString("json_1best");
                    strOptString2.getClass();
                    if (strOptString2.length() > 0) {
                        sb3.append(parseJson1Best(strOptString2).getText());
                    }
                }
            }
            return new ParsedTranscription(str, sb2.toString(), sb3.toString(), arrayList, j10, jSONObjectOptJSONObject != null ? parseRoleInfo(jSONObjectOptJSONObject) : null, raAsrTransResultArr != null ? parseTranslationResult(C20796n.m97695k0(raAsrTransResultArr)) : null);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.TAG).mo80955c(e10, "解析转写结果失败", new Object[0]);
            return new ParsedTranscription(str, "", "", C20803r.m97725l(), j10, null, null, 96, null);
        }
    }

    public final List<TranslationSegment> parseTranslationResult(List<? extends RAASR.RaAsrTransResult> list) {
        List listM97725l;
        List listM97725l2;
        list.getClass();
        List<? extends RAASR.RaAsrTransResult> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (RAASR.RaAsrTransResult raAsrTransResult : list2) {
            String segId = raAsrTransResult.getSegId();
            if (segId == null) {
                segId = "";
            }
            String dst = raAsrTransResult.getDst();
            if (dst == null) {
                dst = "";
            }
            int bg2 = raAsrTransResult.getBg();
            int ed2 = raAsrTransResult.getEd();
            String[] roles = raAsrTransResult.getRoles();
            if (roles == null || (listM97725l = C20796n.m97695k0(roles)) == null) {
                listM97725l = C20803r.m97725l();
            }
            List list3 = listM97725l;
            String[] tags = raAsrTransResult.getTags();
            if (tags == null || (listM97725l2 = C20796n.m97695k0(tags)) == null) {
                listM97725l2 = C20803r.m97725l();
            }
            arrayList.add(new TranslationSegment(segId, "", dst, bg2, ed2, list3, listM97725l2));
        }
        return arrayList;
    }
}
