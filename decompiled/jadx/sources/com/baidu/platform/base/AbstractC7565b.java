package com.baidu.platform.base;

import com.baidu.mapapi.search.core.SearchResult;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.base.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7565b {

    /* JADX INFO: renamed from: a */
    protected SearchType f36393a;

    /* JADX INFO: renamed from: a */
    public abstract SearchResult mo40202a(String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo40204a(SearchResult searchResult, Object obj);

    /* JADX WARN: Code duplicated, block: B:39:0x0067 A[Catch: JSONException -> 0x0019, TryCatch #0 {JSONException -> 0x0019, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0012, B:32:0x0046, B:33:0x0049, B:34:0x004e, B:35:0x0053, B:36:0x0058, B:37:0x005d, B:38:0x0062, B:39:0x0067, B:12:0x001b, B:43:0x006e), top: B:47:0x0003 }] */
    /* JADX INFO: renamed from: a */
    public boolean m40206a(String str, SearchResult searchResult, boolean z10) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = z10 ? jSONObject.optInt("status") : jSONObject.optInt("status_sp");
                    if (iOptInt == 0) {
                        return false;
                    }
                    if (iOptInt == 2) {
                        searchResult.error = SearchResult.ERRORNO.NO_ADVANCED_PERMISSION;
                    } else if (iOptInt == 200 || iOptInt == 230) {
                        searchResult.error = SearchResult.ERRORNO.KEY_ERROR;
                    } else if (iOptInt == 10 || iOptInt == 11) {
                        searchResult.error = SearchResult.ERRORNO.PARAMER_ERROR;
                    } else if (iOptInt == 40) {
                        searchResult.error = SearchResult.ERRORNO.INVALID_DISTRICT_ID;
                    } else if (iOptInt == 41 || iOptInt == 44) {
                        searchResult.error = SearchResult.ERRORNO.NO_DATA_FOR_LATLNG;
                    } else if (iOptInt != 45) {
                        switch (iOptInt) {
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                                searchResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                                break;
                            default:
                                searchResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                                break;
                        }
                    } else {
                        searchResult.error = SearchResult.ERRORNO.NO_ADVANCED_PERMISSION;
                    }
                    return true;
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                searchResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return true;
            }
        }
        searchResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m40205a(SearchType searchType) {
        this.f36393a = searchType;
    }

    /* JADX INFO: renamed from: a */
    public SearchType m40203a() {
        return this.f36393a;
    }
}
