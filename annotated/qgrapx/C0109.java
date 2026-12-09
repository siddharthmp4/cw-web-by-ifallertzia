package qgrapx;

import android.app.Activity;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۙۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: FetchBatch.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0109 {

    /* JADX INFO: renamed from: ۦۢۧ, reason: contains not printable characters */
    private static volatile boolean f654 = false;

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2269(HashMap<String, Object> map, final HashMap<String, Object> map2, final String str, final String str2, final String str3, final TextView textView, final NestedScrollView nestedScrollView, final Activity activity, final InterfaceC0099 interfaceC0099) {
        f654 = false;
        final ArrayList arrayList = new ArrayList();
        final String string = map.get("id").toString();
        String string2 = map.get("batchName").toString();
        String str4 = "https://" + str + "/api/" + str2 + "/batch-topic/" + string + "?type=class";
        m2264("Welcome to CW Batch Extractor..! 🎉", textView, nestedScrollView);
        m2264("Samajhdari se istemal karein..! 🚀😊", textView, nestedScrollView);
        m2264("Fetching batch topics from: " + string2, textView, nestedScrollView);
        m2268(str4, map2, activity, new InterfaceC0100() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda11
            @Override // qgrapx.InterfaceC0100
            public final void onSuccess(JSONObject jSONObject) {
                C0109.m2259(textView, nestedScrollView, arrayList, string, str, str2, map2, activity, str3, interfaceC0099, jSONObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2259(final TextView textView, final NestedScrollView nestedScrollView, final ArrayList arrayList, final String str, final String str2, final String str3, final HashMap map, final Activity activity, String str4, final InterfaceC0099 interfaceC0099, JSONObject jSONObject) {
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView);
            return;
        }
        try {
            m2270(jSONObject.getJSONObject("data").getJSONArray("batch_topic"), 0, arrayList, str, str2, str3, map, textView, nestedScrollView, activity, str4, new Runnable() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C0109.m2274(str, str2, str3, map, textView, nestedScrollView, activity, arrayList, interfaceC0099);
                }
            });
        } catch (Exception e) {
            m2264("Error: " + e.getMessage(), textView, nestedScrollView);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2274(String str, String str2, String str3, HashMap map, TextView textView, NestedScrollView nestedScrollView, Activity activity, ArrayList arrayList, InterfaceC0099 interfaceC0099) {
        if (f654) {
            return;
        }
        m2267(str, str2, str3, (HashMap<String, Object>) map, textView, nestedScrollView, activity, (ArrayList<String>) arrayList, interfaceC0099);
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static void m2273() {
        f654 = true;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private static void m2270(final JSONArray jSONArray, final int i, final ArrayList<String> arrayList, final String str, final String str2, final String str3, final HashMap<String, Object> map, final TextView textView, final NestedScrollView nestedScrollView, final Activity activity, final String str4, final Runnable runnable) {
        if (i >= jSONArray.length()) {
            m2264("Finished processing all topics... 🎉", textView, nestedScrollView);
            runnable.run();
            return;
        }
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView);
            return;
        }
        try {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("id");
            final String string2 = jSONObject.getString("topicName");
            String str5 = "https://" + str2 + "/api/" + str3 + "/batch-detail/" + str + "?redirectBy=mybatch&topicId=" + string + "&pToken=&chapterId=0";
            m2264("Fetching batch details for: " + string2, textView, nestedScrollView);
            m2268(str5, map, activity, new InterfaceC0100() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda10
                @Override // qgrapx.InterfaceC0100
                public final void onSuccess(JSONObject jSONObject2) {
                    C0109.m2258(textView, nestedScrollView, arrayList, string2, str2, str3, map, activity, str4, jSONArray, i, str, runnable, jSONObject2);
                }
            });
        } catch (Exception e) {
            m2264("Error: " + e.getMessage(), textView, nestedScrollView);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2258(final TextView textView, NestedScrollView nestedScrollView, final ArrayList arrayList, String str, final String str2, final String str3, final HashMap map, final Activity activity, final String str4, final JSONArray jSONArray, final int i, final String str5, final Runnable runnable, JSONObject jSONObject) {
        final NestedScrollView nestedScrollView2 = nestedScrollView;
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView2);
            return;
        }
        try {
            JSONArray jSONArray2 = jSONObject.getJSONObject("data").getJSONObject("class_list").getJSONArray("classes");
            int length = jSONArray2.length() - 1;
            try {
                Runnable runnable2 = new Runnable() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0109.m2272(jSONArray, i, arrayList, str5, str2, str3, map, textView, nestedScrollView2, activity, str4, runnable);
                    }
                };
                nestedScrollView2 = nestedScrollView;
                m2276(jSONArray2, length, arrayList, str, str2, str3, map, textView, nestedScrollView2, activity, str4, runnable2);
            } catch (Exception e) {
                e = e;
                nestedScrollView2 = nestedScrollView2;
                m2264("Error: " + e.getMessage(), textView, nestedScrollView2);
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public static /* synthetic */ void m2272(JSONArray jSONArray, int i, ArrayList arrayList, String str, String str2, String str3, HashMap map, TextView textView, NestedScrollView nestedScrollView, Activity activity, String str4, Runnable runnable) {
        m2270(jSONArray, i + 1, arrayList, str, str2, str3, map, textView, nestedScrollView, activity, str4, runnable);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private static void m2267(final String str, final String str2, final String str3, final HashMap<String, Object> map, final TextView textView, final NestedScrollView nestedScrollView, final Activity activity, final ArrayList<String> arrayList, final InterfaceC0099 interfaceC0099) {
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView);
            return;
        }
        m2268("https://" + str2 + "/api/" + str3 + "/batch-topic/" + str + "?type=notes", map, activity, new InterfaceC0100() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda9
            @Override // qgrapx.InterfaceC0100
            public final void onSuccess(JSONObject jSONObject) {
                C0109.m2260(textView, nestedScrollView, interfaceC0099, arrayList, str2, str3, str, map, activity, jSONObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2260(final TextView textView, final NestedScrollView nestedScrollView, final InterfaceC0099 interfaceC0099, final ArrayList arrayList, String str, String str2, String str3, HashMap map, Activity activity, JSONObject jSONObject) {
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView);
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("batch_topic");
            final int length = jSONArray.length();
            final int[] iArr = new int[1];
            if (length == 0) {
                interfaceC0099.mo2159(arrayList);
                return;
            }
            for (int i = 0; i < length; i++) {
                if (f654) {
                    m2264("Process stopped by user.", textView, nestedScrollView);
                    return;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String string = jSONObject2.getString("id");
                final String string2 = jSONObject2.getString("topicName");
                m2268("https://" + str + "/api/" + str2 + "/batch-notes/" + str3 + "?topicId=" + string, (HashMap<String, Object>) map, activity, new InterfaceC0100() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda3
                    @Override // qgrapx.InterfaceC0100
                    public final void onSuccess(JSONObject jSONObject3) {
                        C0109.m2261(textView, nestedScrollView, iArr, length, interfaceC0099, arrayList, string2, jSONObject3);
                    }
                });
            }
        } catch (Exception e) {
            m2264("Error: " + e.getMessage(), textView, nestedScrollView);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2261(TextView textView, NestedScrollView nestedScrollView, int[] iArr, int i, InterfaceC0099 interfaceC0099, ArrayList arrayList, String str, JSONObject jSONObject) {
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView);
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("notesDetails");
            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(length);
                String string = jSONObject2.getString("docTitle");
                arrayList.add("(" + str + ") " + string + ":" + jSONObject2.getString("docUrl"));
                StringBuilder sb = new StringBuilder("Added notes: (");
                sb.append(str);
                sb.append(") ");
                sb.append(string);
                m2264(sb.toString(), textView, nestedScrollView);
            }
        } catch (Exception e) {
            m2264("Error: " + e.getMessage(), textView, nestedScrollView);
            e.printStackTrace();
        } finally {
            int i2 = iArr[0] + 1;
            iArr[0] = i2;
            if (i2 == i) {
                m2264("Finished fetching batch notes... 🎉", textView, nestedScrollView);
                interfaceC0099.mo2159(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    private static void m2276(final JSONArray jSONArray, final int i, final ArrayList<String> arrayList, final String str, final String str2, final String str3, final HashMap<String, Object> map, final TextView textView, final NestedScrollView nestedScrollView, final Activity activity, final String str4, final Runnable runnable) {
        if (i < 0) {
            runnable.run();
            return;
        }
        if (f654) {
            m2264("Process stopped by user.", textView, nestedScrollView);
            return;
        }
        try {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            final String string = jSONObject.getString("lessonName");
            final String string2 = jSONObject.getString("id");
            m2268("https://" + str2 + "/api/" + str3 + "/class-detail/" + string2, map, activity, new InterfaceC0100() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda0
                @Override // qgrapx.InterfaceC0100
                public final void onSuccess(JSONObject jSONObject2) {
                    C0109.m2265(str2, str3, string2, textView, nestedScrollView, map, activity, str4, str, string, arrayList, jSONArray, i, runnable, jSONObject2);
                }
            });
        } catch (Exception e) {
            m2264("Error: " + e.getMessage(), textView, nestedScrollView);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2265(final String str, final String str2, String str3, TextView textView, NestedScrollView nestedScrollView, final HashMap map, final Activity activity, final String str4, final String str5, final String str6, final ArrayList arrayList, final JSONArray jSONArray, final int i, final Runnable runnable, JSONObject jSONObject) {
        final TextView textView2 = textView;
        final NestedScrollView nestedScrollView2 = nestedScrollView;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("data").getJSONObject("class_detail");
            final String string = jSONObject2.getString("lessonUrl");
            if (jSONObject2.getString("lessonExt").equals("brightcove")) {
                String str7 = "https://" + str + "/api/" + str2 + "/livestreamToken?type=" + jSONObject2.getString("lessonExt") + "&vid=" + str3 + "&module=batch";
                if (f654) {
                    m2264("Process stopped by user.", textView2, nestedScrollView2);
                    return;
                } else {
                    m2268(str7, (HashMap<String, Object>) map, activity, new InterfaceC0100() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda8
                        @Override // qgrapx.InterfaceC0100
                        public final void onSuccess(JSONObject jSONObject3) {
                            C0109.m2266(str4, string, str5, str6, textView2, nestedScrollView2, arrayList, jSONArray, i, str, str2, map, activity, runnable, jSONObject3);
                        }
                    });
                    return;
                }
            }
            String str8 = "https://youtu.be/" + string;
            m2264("Added video: (" + str5 + ") " + str6, textView2, nestedScrollView2);
            arrayList.add("(" + str5 + ") " + str6 + ":" + str8);
            try {
                m2276(jSONArray, i - 1, arrayList, str5, str, str2, map, textView2, nestedScrollView2, activity, str4, runnable);
            } catch (Exception e) {
                e = e;
                textView2 = textView2;
                nestedScrollView2 = nestedScrollView2;
                m2264("Error: " + e.getMessage(), textView2, nestedScrollView2);
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2266(String str, String str2, String str3, String str4, TextView textView, NestedScrollView nestedScrollView, ArrayList arrayList, JSONArray jSONArray, int i, String str5, String str6, HashMap map, Activity activity, Runnable runnable, JSONObject jSONObject) {
        try {
            String str7 = String.valueOf(str) + "/cwplay?link=" + "https://edge.api.brightcove.com/playback/v1/accounts/6206459123001/videos/" + str2 + "/master.m3u8?bcov_auth=" + jSONObject.getJSONObject("data").getString("token");
            m2264("Added video: (" + str3 + ") " + str4, textView, nestedScrollView);
            arrayList.add("(" + str3 + ") " + str4 + ":" + str7);
            m2276(jSONArray, i + (-1), arrayList, str3, str5, str6, map, textView, nestedScrollView, activity, str, runnable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private static void m2268(final String str, final HashMap<String, Object> map, final Activity activity, final InterfaceC0100 interfaceC0100) {
        new Thread(new Runnable() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C0109.m2275(str, map, activity, interfaceC0100);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2275(String str, HashMap map, Activity activity, final InterfaceC0100 interfaceC0100) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), entry.getValue().toString());
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    bufferedReader.close();
                    final JSONObject jSONObject = new JSONObject(sb.toString());
                    activity.runOnUiThread(new Runnable() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC0100.onSuccess(jSONObject);
                        }
                    });
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2264(final String str, final TextView textView, final NestedScrollView nestedScrollView) {
        final String str2 = new SimpleDateFormat("[hh:mm:ss a]").format(Calendar.getInstance().getTime());
        textView.post(new Runnable() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                C0109.m2262(textView, str2, str, nestedScrollView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static /* synthetic */ void m2262(TextView textView, String str, String str2, final NestedScrollView nestedScrollView) {
        textView.setText(textView.getText().toString().concat(String.valueOf(str) + " --> " + str2 + "\n"));
        nestedScrollView.post(new Runnable() { // from class: qgrapx.ۦۙۨ$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                nestedScrollView.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            }
        });
    }
}
