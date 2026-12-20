package com.ax.altpop.fg;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic a(int p1, Object p2, Object p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic a(Object p1, android.content.Context p2, int p3)
    {
        this.a = p3;
        this.c = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.ax.altpop.fg.b.a(((android.content.Context) this.b), ((android.content.Intent) this.c));
                return;
            case 1:
                com.google.firebase.appcheck.internal.DefaultFirebaseAppCheck.a(((com.google.firebase.appcheck.internal.DefaultFirebaseAppCheck) this.b), ((com.google.firebase.appcheck.AppCheckToken) this.c));
                return;
            case 2:
                com.google.firebase.appcheck.internal.DefaultFirebaseAppCheck.g(((com.google.firebase.appcheck.internal.DefaultFirebaseAppCheck) this.b), ((com.google.android.gms.tasks.TaskCompletionSource) this.c));
                return;
            case 3:
                com.google.firebase.database.android.AndroidAppCheckTokenProvider.f(((com.google.firebase.database.core.TokenProvider$TokenChangeListener) this.b), ((com.google.firebase.appcheck.AppCheckTokenResult) this.c));
                return;
            case 4:
                com.google.firebase.database.android.AndroidAuthTokenProvider.c(((com.google.firebase.database.core.TokenProvider$TokenChangeListener) this.b), ((com.google.firebase.internal.InternalTokenResult) this.c));
                return;
            case 5:
                io.reactivex.Observable v0_139 = ((Runnable) this.c);
                flix.com.vision.activities.leanback.fragment.b v1_107 = ((e.h0) this.b);
                v1_107.getClass();
                try {
                    v0_139.run();
                    v1_107.scheduleNext();
                    return;
                } catch (io.reactivex.Observable v0_140) {
                    v1_107.scheduleNext();
                    throw v0_140;
                }
            case 6:
                StringBuilder v2_30 = ((String) this.b);
                Runnable v9_3 = new StringBuilder("https://firebasestorage.googleapis.com/v0/b/total-c8612.firebasestorage.app/o/users%2F");
                v9_3.append(v2_30);
                v9_3.append("%2Fuser_database.json?alt=media");
                StringBuilder v2_36 = ((java.net.HttpURLConnection) new java.net.URL(v9_3.toString()).openConnection());
                v2_36.setRequestMethod("GET");
                int v6_13 = v2_36.getResponseCode();
                Runnable v9_5 = ((Runnable) this.c);
                if ((v6_13 < 200) || (v6_13 >= 300)) {
                    if (v6_13 != 404) {
                        io.reactivex.Observable v0_81 = new StringBuilder("Sync failed: Could not pull data. Response code: ");
                        v0_81.append(v6_13);
                        android.util.Log.d("SyncManager", v0_81.toString());
                        org.greenrobot.eventbus.EventBus.getDefault().post(new flix.com.vision.helpers.f());
                        return;
                    } else {
                        flix.com.vision.App.getInstance().s.edit().remove("force_sync_overwrite").apply();
                        flix.com.vision.App.getInstance().s.edit().putBoolean("is_initial_sync_done", 1).apply();
                        android.util.Log.d("SyncManager", "Sync complete: No remote data found. Initial sync marked as done.");
                        org.greenrobot.eventbus.EventBus.getDefault().post(new flix.com.vision.helpers.f());
                        if (v9_5 == null) {
                            return;
                        } else {
                            new android.os.Handler(android.os.Looper.getMainLooper()).post(v9_5);
                            return;
                        }
                    }
                } else {
                    flix.com.vision.App.getInstance().s.edit().putBoolean("is_initial_sync_done", 1).apply();
                    StringBuilder v2_39 = v2_36.getInputStream();
                    String v5_18 = new java.io.ByteArrayOutputStream();
                    String v10_14 = new byte[1024];
                    while(true) {
                        java.util.Locale v11_2 = v2_39.read(v10_14, 0, 1024);
                        if (v11_2 == -1) {
                            break;
                        }
                        v5_18.write(v10_14, 0, v11_2);
                    }
                    v5_18.flush();
                    String v5_20 = new String(v5_18.toByteArray(), java.nio.charset.StandardCharsets.UTF_8);
                    StringBuilder v2_44 = ((flix.com.vision.models.PreferencesModel) new com.google.gson.Gson().fromJson(v5_20, flix.com.vision.models.PreferencesModel));
                    String v10_15 = flix.com.vision.App.getInstance().s.getLong("last_local_update_timestamp", 0);
                    int v6_21 = flix.com.vision.App.getInstance().s.getBoolean("force_sync_overwrite", 0);
                    if ((v2_44 == null) || ((v6_21 == 0) && ((v10_15 != 0) && (v2_44.lastModifiedTimestamp <= v10_15)))) {
                        flix.com.vision.App.getInstance().s.edit().remove("force_sync_overwrite").apply();
                        flix.com.vision.App.getInstance().s.edit().putLong("last_successful_sync", System.currentTimeMillis()).apply();
                        android.util.Log.d("SyncManager", "Sync complete: Local data is already up to date.");
                        org.greenrobot.eventbus.EventBus.getDefault().post(new flix.com.vision.helpers.f());
                        if (v9_5 == null) {
                            return;
                        } else {
                            new android.os.Handler(android.os.Looper.getMainLooper()).post(v9_5);
                            return;
                        }
                    } else {
                        flix.com.vision.App.getInstance().s.edit().remove("force_sync_overwrite").apply();
                        R4.b.restoreFromJson(flix.com.vision.App.getInstance(), v5_20, 1);
                        flix.com.vision.App.getInstance().s.edit().putBoolean("pref_hide_continue", 0).apply();
                        flix.com.vision.App.getInstance().s.edit().putLong("last_local_update_timestamp", v2_44.lastModifiedTimestamp).apply();
                        flix.com.vision.App.getInstance().s.edit().putLong("last_successful_sync", System.currentTimeMillis()).apply();
                        io.reactivex.Observable v0_129 = new StringBuilder();
                        v0_129.append("Sync complete: Pulled and restored newer remote data (force: ");
                        v0_129.append(v6_21);
                        v0_129.append(").");
                        android.util.Log.d("SyncManager", v0_129.toString());
                        org.greenrobot.eventbus.EventBus.getDefault().post(new flix.com.vision.helpers.f());
                        if (v9_5 == null) {
                            return;
                        } else {
                            new android.os.Handler(android.os.Looper.getMainLooper()).post(v9_5);
                            return;
                        }
                    }
                }
            case 7:
                io.reactivex.Observable v0_78 = ((flix.com.vision.activities.LinksActivity) this.b);
                v0_78.getClass();
                flix.com.vision.activities.leanback.fragment.b v1_85 = ((flix.com.vision.models.VideoSource) this.c);
                v0_78.e(v1_85, v1_85.streamUrl);
                return;
            case 8:
                ((flix.com.vision.activities.MainActivity) this.b).askToUpdateIfAny(1, 0);
                io.reactivex.Observable v0_76 = ((flix.com.vision.dialog.c) this.c);
                if (v0_76 != null) {
                    v0_76.dismiss();
                }
                return;
            case 9:
                io.reactivex.Observable v0_66 = ((flix.com.vision.activities.ModernMainActivity) this.b);
                try {
                    if ((!flix.com.vision.App.getInstance().s.getBoolean("update_available", 0)) || (flix.com.vision.App.getInstance().s.getString("update_url", "").length() <= 5)) {
                        android.widget.Toast.makeText(v0_66.getBaseContext(), v0_66.getString(flix.com.vision.R$string.you_re_running_the_latest_version), 1).show();
                        io.reactivex.Observable v0_73 = ((android.app.ProgressDialog) this.c);
                        if (v0_73.isShowing()) {
                            v0_73.dismiss();
                        }
                    } else {
                        StringBuilder v2_27 = v0_66.getFragmentManager();
                        String v3_7 = flix.com.vision.dialog.c.newInstance(v0_66, 1);
                        flix.com.vision.activities.u1 v4_20 = new StringBuilder("Update ");
                        v4_20.append(flix.com.vision.App.getInstance().s.getString("update_version_name", "N/A"));
                        v4_20.append(" available");
                        v3_7.setTitle(v4_20.toString());
                        flix.com.vision.activities.leanback.fragment.b v1_75 = new StringBuilder();
                        v1_75.append(v0_66.getString(flix.com.vision.R$string.new_update_message));
                        v1_75.append(flix.com.vision.App.getInstance().s.getString("update_message", ""));
                        v1_75.append(v0_66.getString(flix.com.vision.R$string.make_sure_you_get_it_mess));
                        v3_7.setMessage(v1_75.toString());
                        v3_7.setButton1("LATER", new A4.s(11));
                        v3_7.setButton2("DOWNLOAD UPDATE", new flix.com.vision.activities.T0(v0_66, 4));
                        v3_7.show(v2_27, "");
                    }
                } catch (Exception) {
                }
                return;
            case 10:
                io.reactivex.Observable v0_63 = ((flix.com.vision.activities.n1) this.b);
                v0_63.getClass();
                v0_63.a.e(((CharSequence) this.c).toString());
                return;
            case 11:
                io.reactivex.Observable v0_60 = ((flix.com.vision.activities.K2) this.b);
                v0_60.getClass();
                flix.com.vision.activities.leanback.fragment.b v1_58 = ((flix.com.vision.models.StremioAddon) this.c);
                flix.com.vision.helpers.StremioAddonManager.updateAddon(v1_58);
                io.reactivex.Observable v0_61 = v0_60.b;
                android.widget.Toast.makeText(v0_61, A.y.m(new StringBuilder(), v1_58.name, " Added Successfully!"), 0).show();
                v0_61.e(v0_61.c.getSelectedTabPosition());
                return;
            case 12:
                int v6_3 = ((flix.com.vision.activities.leanback.fragment.e) this.b);
                android.widget.TextView v8_0 = v6_3.o0;
                Runnable v9_1 = ((flix.com.vision.models.Movie) this.c);
                if (v8_0 != null) {
                    flix.com.vision.activities.u1 v4_10;
                    v8_0.setVisibility(8);
                    v6_3.o0.setAlpha(1065353216);
                    if (!v9_1.isSeries()) {
                        v4_10 = v9_1.rawReleaseDate;
                    } else {
                        v4_10 = v9_1.last_air_date;
                    }
                    if ((v4_10 == null) || (v4_10.isEmpty())) {
                        v4_10 = v9_1.rawReleaseDate;
                    }
                    if ((v4_10 == null) || (v4_10.isEmpty())) {
                        v4_10 = v9_1.raw_release_date;
                    }
                    if ((v4_10 != null) && (!v4_10.isEmpty())) {
                        String v10_5 = java.util.concurrent.TimeUnit.DAYS.convert((new java.util.Date().getTime() - new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).parse(v4_10).getTime()), java.util.concurrent.TimeUnit.MILLISECONDS);
                        if (!v9_1.isSeries()) {
                            android.widget.TextView v8_10 = v10_5 cmp 0;
                            if (v8_10 >= null) {
                                if ((v8_10 < null) || (v10_5 > 14)) {
                                    if ((v4_10 != null) && (!v4_10.isEmpty())) {
                                        if (!v9_1.isSeries()) {
                                            v6_3.p0.setText(v9_1.getTitle());
                                            v6_3.m0.setText(v9_1.getOverview());
                                            if (!v9_1.isSeries()) {
                                                v6_3.n0.setText("Film");
                                            } else {
                                                v6_3.n0.setText("Series");
                                            }
                                            io.reactivex.Observable v0_48 = v9_1.getYear();
                                            flix.com.vision.activities.leanback.fragment.b v1_53 = v9_1.getGenres();
                                            if ((v1_53 != null) && (v1_53.length() > 2)) {
                                                v0_48 = A.y.C(v0_48, " \u00b7 ", v1_53);
                                            }
                                            v6_3.l0.setText(v0_48);
                                            io.reactivex.Observable v0_50;
                                            if (!flix.com.vision.App.H) {
                                                v0_50 = "w780/";
                                                flix.com.vision.activities.leanback.fragment.b v1_55 = o4.D.get();
                                                StringBuilder v2_12 = new StringBuilder("https://www.themoviedb.org/t/p/");
                                                v2_12.append(v0_50);
                                                v2_12.append(v9_1.backdrop);
                                                v1_55.load(v2_12.toString()).fit().centerCrop().into(v6_3.q0);
                                            } else {
                                                v0_50 = "w1280/";
                                            }
                                            v6_3.j();
                                            return;
                                        } else {
                                            flix.com.vision.activities.u1 v4_14 = v9_1.last_air_date;
                                            if ((v4_14 != null) && (!v4_14.isEmpty())) {
                                            }
                                        }
                                    }
                                    if (v9_1.getMovieId() > 0) {
                                        io.reactivex.Observable v0_38;
                                        if (!v9_1.isSeries()) {
                                            v0_38 = "movie";
                                        } else {
                                            v0_38 = "tv";
                                        }
                                        E4.a.getDetails(v6_3.getContext(), v0_38, v9_1.getMovieId()).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.activities.leanback.fragment.b(v6_3, v9_1, 0), new flix.com.vision.activities.u1(20));
                                    }
                                } else {
                                    v6_3.o0.setText("New Release");
                                }
                            } else {
                                v6_3.o0.setText("Coming Soon");
                            }
                        } else {
                            if ((v10_5 < -14) || (v10_5 > 30)) {
                            } else {
                                String v10_9;
                                if (!v9_1.isNewSeriesBadge()) {
                                    v10_9 = "New Season Available";
                                } else {
                                    v10_9 = "New Series";
                                }
                                v6_3.o0.setText(v10_9);
                            }
                        }
                        v6_3.o0.setVisibility(0);
                    }
                }
            case 13:
                io.reactivex.Observable v0_32 = ((flix.com.vision.activities.leanback.fragment.e) this.b);
                flix.com.vision.activities.leanback.fragment.b v1_22 = v0_32.o0;
                if (v1_22 != null) {
                    v1_22.setVisibility(8);
                }
                flix.com.vision.activities.u1 v4_7 = ((flix.com.vision.models.tmdb.Network) this.c);
                v0_32.p0.setText(v4_7.movie.getTitle());
                v0_32.m0.setText(v4_7.movie.getOverview());
                if (!v4_7.movie.isSeries()) {
                    v0_32.n0.setText(" \u00b7 Film");
                } else {
                    v0_32.n0.setText(" \u00b7 Series");
                }
                if (v4_7.id == 99999) {
                    v0_32.n0.setText(" \u00b7 Film & Series");
                }
                flix.com.vision.activities.leanback.fragment.b v1_32 = v4_7.movie.getYear();
                String v5_9 = v4_7.movie.getGenres();
                if ((v5_9 != null) && (v5_9.length() > 2)) {
                    v1_32 = A.y.C(v1_32, " \u00b7 ", v5_9);
                }
                v0_32.l0.setText(v1_32);
                try {
                    o4.D.get().load(v4_7.movie.backdrop_image_res_id).fit().centerCrop().into(v0_32.q0);
                } catch (flix.com.vision.activities.leanback.fragment.b v1_38) {
                    v1_38.printStackTrace();
                }
                v0_32.j();
                return;
            case 14:
                io.reactivex.Observable v0_24 = ((flix.com.vision.helpers.a) this.c);
                flix.com.vision.activities.leanback.fragment.b v1_11 = ((android.content.Context) this.b);
                v0_24.getClass();
                android.util.Log.d("AdBlocker", "Loading ad hosts file...");
                try {
                    StringBuilder v2_4 = new java.io.BufferedReader(new java.io.InputStreamReader(v1_11.getResources().openRawResource(flix.com.vision.R$raw.adblockserverlist)));
                } catch (io.reactivex.Observable v0_30) {
                    android.util.Log.e("AdBlocker", "Error loading ad hosts file", v0_30);
                    return;
                }
                do {
                    flix.com.vision.activities.leanback.fragment.b v1_14 = v2_4.readLine();
                    if (v1_14 == null) {
                        v0_24.b = 1;
                        flix.com.vision.activities.leanback.fragment.b v1_16 = new StringBuilder();
                        v1_16.append("Ad hosts loaded successfully. ");
                        v1_16.append(v0_24.a.size());
                        v1_16.append(" entries.");
                        android.util.Log.d("AdBlocker", v1_16.toString());
                        v2_4.close();
                        return;
                    } else {
                        flix.com.vision.activities.leanback.fragment.b v1_18 = v1_14.replace("0.0.0.0", "").trim();
                    }
                } while(v1_18.isEmpty());
                v0_24.a.add(v1_18);
            case 15:
                io.reactivex.Observable v0_21 = ((flix.com.vision.processors.english.F) this.b).callBack;
                if (v0_21 != null) {
                    v0_21.OnSuccess(((flix.com.vision.models.VideoSource) this.c));
                }
                return;
            case 16:
                io.reactivex.Observable v0_17 = ((flix.com.vision.processors.english.K) this.b).callBack;
                if (v0_17 != null) {
                    v0_17.OnSuccess(((flix.com.vision.models.VideoSource) this.c));
                }
                return;
            case 17:
                io.reactivex.Observable v0_14 = ((flix.com.vision.processors.english.O) this.b).callBack;
                if (v0_14 != null) {
                    v0_14.OnSuccess(((flix.com.vision.models.VideoSource) this.c));
                }
                return;
            case 18:
                ((flix.com.vision.processors.english.P) this.b).b.callBack.OnSuccess(((flix.com.vision.models.VideoSource) this.c));
                return;
            case 19:
                io.reactivex.Observable v0_71 = ((androidx.media3.exoplayer.offline.Download) this.c);
                flix.com.vision.activities.leanback.fragment.b v1_81 = ((android.content.Context) this.b);
                try {
                    String v3_0 = "Download";
                    StringBuilder v2_38 = flix.com.vision.App.getInstance().n.getDownloads().iterator();
                } catch (Exception) {
                    android.widget.Toast.makeText(v1_81, "Download Completed", 1).show();
                    return;
                }
                while (v2_38.hasNext()) {
                    flix.com.vision.activities.u1 v4_35 = ((flix.com.vision.models.DownloadInfo) v2_38.next());
                    if (v4_35.streamUrl.equals(v0_71.request.id)) {
                        v3_0 = ((flix.com.vision.models.Movie) new com.google.gson.Gson().fromJson(v4_35.movieJson, flix.com.vision.models.Movie)).getTitle();
                        if ((v4_35.seasonNumber <= 0) || (v4_35.episodeNumber <= 0)) {
                            break;
                        }
                        io.reactivex.Observable v0_158 = new StringBuilder();
                        v0_158.append(v3_0);
                        v0_158.append(" S");
                        v0_158.append(v4_35.seasonNumber);
                        v0_158.append("E");
                        v0_158.append(v4_35.episodeNumber);
                        v3_0 = v0_158.toString();
                        break;
                    }
                }
                io.reactivex.Observable v0_5 = new StringBuilder();
                v0_5.append(v3_0);
                v0_5.append(" Completed");
                android.widget.Toast.makeText(v1_81, v0_5.toString(), 1).show();
                return;
            case 20:
                flix.com.vision.activities.leanback.fragment.b v1_51 = ((androidx.fragment.app.strictmode.Violation) this.c);
                kotlin.jvm.internal.j.checkNotNullParameter(v1_51, "$violation");
                io.reactivex.Observable v0_59 = new StringBuilder("Policy violation with PENALTY_DEATH in ");
                v0_59.append(((String) this.b));
                android.util.Log.e("FragmentStrictMode", v0_59.toString(), v1_51);
                throw v1_51;
                break;
            case 21:
                io.reactivex.Observable v0_34 = ((o1.z) this.b);
                kotlin.jvm.internal.j.checkNotNullParameter(v0_34, "this$0");
                StringBuilder v2_10 = ((String[]) this.c);
                kotlin.jvm.internal.j.checkNotNullParameter(v2_10, "$tables");
                v0_34.getInvalidationTracker().notifyObserversByTableNames(((String[]) java.util.Arrays.copyOf(v2_10, v2_10.length)));
                return;
            case 22:
                flix.com.vision.activities.leanback.fragment.b v1_1 = ((Runnable) this.b);
                kotlin.jvm.internal.j.checkNotNullParameter(v1_1, "$command");
                io.reactivex.Observable v0_22 = ((o1.Q) this.c);
                kotlin.jvm.internal.j.checkNotNullParameter(v0_22, "this$0");
                try {
                    v1_1.run();
                    v0_22.scheduleNext();
                    return;
                } catch (flix.com.vision.activities.leanback.fragment.b v1_20) {
                    v0_22.scheduleNext();
                    throw v1_20;
                }
            default:
                org.greenrobot.eventbus.util.AsyncExecutor.a(((org.greenrobot.eventbus.util.AsyncExecutor) this.b), ((org.greenrobot.eventbus.util.AsyncExecutor$RunnableEx) this.c));
                return;
        }
    }
}
