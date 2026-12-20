package E4;
public abstract class a {

    public static io.reactivex.Observable addLinkOffcloud(String p3)
    {
        flix.com.vision.api.offcloud.OffcloudApi v0 = E4.q.getInstanceOffcloudAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(I4.b.b);
        return v0.addLink(v1_1.toString(), p3);
    }

    public static io.reactivex.Observable addMagnetAllDebrid(java.util.List p3)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("apikey", flix.com.vision.api.alldebrid.AllDebridCommon.d);
        v0_1.put("agent", "flixvision");
        return E4.q.getInstanceAllDebridAPI().addMagnetsAllDebrid(v0_1, p3);
    }

    public static io.reactivex.Observable addMagnetTorbox(String p3)
    {
        flix.com.vision.api.torbox.TorboxApi v0 = E4.q.getInstanceTorboxAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(L4.b.b);
        return v0.addMagnet(v1_1.toString(), p3);
    }

    public static io.reactivex.Observable addWebLinkTorbox(String p3)
    {
        flix.com.vision.api.torbox.TorboxApi v0 = E4.q.getInstanceTorboxAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(L4.b.b);
        return v0.addWebLink(v1_1.toString(), p3);
    }

    public static io.reactivex.Observable deleteMagnetAllDebrid(String p3)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("apikey", flix.com.vision.api.alldebrid.AllDebridCommon.d);
        v0_1.put("agent", "flixvision");
        v0_1.put("id", p3);
        return E4.q.getInstanceAllDebridAPI().deleteMagnetsAllDebrid(v0_1);
    }

    public static io.reactivex.Observable deleteMagnetRealDebrid(String p2, String p3, String p4)
    {
        flix.com.vision.api.iAPIMovieInterface v0 = E4.q.getInstanceDebrid();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append(" ");
        v1_1.append(p4);
        return v0.deleteMagnetsRealDebrid(p2, v1_1.toString());
    }

    public static io.reactivex.Observable deleteOffcloudDownloads(java.util.Set p3)
    {
        com.google.gson.JsonObject v0_1 = new com.google.gson.JsonObject();
        String v1_4 = new com.google.gson.JsonArray();
        io.reactivex.Observable v3_3 = p3.iterator();
        while (v3_3.hasNext()) {
            v1_4.add(((String) v3_3.next()));
        }
        v0_1.add("requests", v1_4);
        io.reactivex.Observable v3_1 = E4.q.getInstanceOffcloudAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(I4.b.b);
        return v3_1.removeDownloads(v1_1.toString(), v0_1);
    }

    public static io.reactivex.Observable deleteTorboxTorrent(String p3)
    {
        com.google.gson.JsonObject v0_1 = new com.google.gson.JsonObject();
        v0_1.addProperty("torrent_id", p3);
        v0_1.addProperty("operation", "delete");
        io.reactivex.Observable v3_3 = E4.q.getInstanceTorboxAPI();
        String v1_0 = new StringBuilder("Bearer ");
        v1_0.append(L4.b.b);
        return v3_3.controlTorrent(v1_0.toString(), v0_1);
    }

    public static io.reactivex.Observable exploreOffcloudTorrent(String p3)
    {
        flix.com.vision.api.offcloud.OffcloudApi v0 = E4.q.getInstanceOffcloudAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(I4.b.b);
        return v0.exploreTorrent(v1_1.toString(), p3, "detailed");
    }

    public static io.reactivex.Observable getAllDebridUserAccount(String p2)
    {
        io.reactivex.Observable v2_2 = androidx.media3.exoplayer.analytics.B.r("apikey", p2);
        v2_2.put("agent", "flixvision");
        return E4.q.getInstanceAllDebridAPI().loginAllDebrid(v2_2);
    }

    public static io.reactivex.Observable getAllMagnetAllDebrid()
    {
        io.reactivex.Observable v0_1 = new java.util.HashMap();
        v0_1.put("apikey", flix.com.vision.api.alldebrid.AllDebridCommon.d);
        v0_1.put("agent", "flixvision");
        return E4.q.getInstanceAllDebridAPI().getMagnetStatusAllDebrid(v0_1);
    }

    public static io.reactivex.Observable getCast(android.content.Context p3, String p4, long p5)
    {
        return E4.q.getRequestTmdb().getCasts(p4, String.valueOf(p5), androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US"));
    }

    public static io.reactivex.Observable getCollection(long p4)
    {
        java.util.HashMap v0_1 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v0_1.put("append_to_response", "external_ids");
        return E4.q.getRequestTmdb().getCollection(String.valueOf(p4), v0_1);
    }

    public static io.reactivex.Observable getDetailCast(android.content.Context p3, String p4, long p5, boolean p7)
    {
        io.reactivex.Observable v3_2 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v3_2.put("include_adult", Boolean.toString(p7));
        return E4.q.getRequestTmdb().getDetailCast(String.valueOf(p5), p4, v3_2);
    }

    public static io.reactivex.Observable getDetails(android.content.Context p3, String p4, long p5)
    {
        io.reactivex.Observable v3_2 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v3_2.put("append_to_response", "external_ids");
        return E4.q.getRequestTmdb().getDetails(p4, String.valueOf(p5), v3_2);
    }

    public static io.reactivex.Observable getEpisode(android.content.Context p3, String p4, String p5, String p6)
    {
        return E4.q.getRequestTmdb().getEpisode(p4, p5, p6, androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US"));
    }

    public static io.reactivex.Observable getIntroSegment(String p1, Integer p2, Integer p3, Boolean p4)
    {
        return E4.q.getInstanceIntroDBAPI().getSegments(p1, p2, p3, p4);
    }

    public static io.reactivex.Observable getItemsByGenres(android.content.Context p4, String p5, int p6, int p7, String p8, String p9, int p10, String p11)
    {
        io.reactivex.Observable v4_0;
        if (p7 != null) {
            v4_0 = "tv";
        } else {
            v4_0 = "movie";
        }
        java.util.HashMap v11_1 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v11_1.put("include_adult", Boolean.toString(0));
        v11_1.put("include_video", Boolean.toString(0));
        if (p10 != -1) {
            if (p10 != 999) {
                if (p10 != 9999) {
                    if ((p10 != 3343) || (p7 != null)) {
                        if (p7 != null) {
                            v11_1.put("with_networks", String.valueOf(p10));
                        } else {
                            String v10_2 = flix.com.vision.models.tmdb.Network.getProviderId(p10);
                            if ((!v10_2.equals("-1")) && (!v10_2.equals("0"))) {
                                v11_1.put("with_watch_providers", v10_2);
                                v11_1.put("watch_region", "US");
                            }
                        }
                    } else {
                        v11_1.put("with_companies", "210689|38196|11964|89210|105446");
                    }
                } else {
                    v11_1.put("with_companies", "420|19551|38679|2301|13252");
                }
            } else {
                v11_1.put("with_origin_country", "IN");
            }
        }
        if (p8 != null) {
            if (p7 != 1) {
                v11_1.put("primary_release_year", p8);
            } else {
                v11_1.put("first_air_date_year", p8);
            }
        }
        v11_1.put("sort_by", p9);
        if ((p9 != null) && (p9.contains("date"))) {
            String v8_6 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(new java.util.Date());
            if (p7 != 1) {
                v11_1.put("primary_release_date.lte", v8_6);
            } else {
                v11_1.put("first_air_date.lte", v8_6);
            }
        }
        if ((!p5.equals("-1")) && (!p5.equals("0"))) {
            v11_1.put("with_genres", p5);
        }
        v11_1.put("page", String.valueOf(p6));
        return E4.q.getRequestTmdb().getDiscover(v4_0, v11_1);
    }

    public static io.reactivex.Observable getItemsByGenresLeanBack(android.content.Context p3, String p4, int p5, int p6, String p7, boolean p8)
    {
        io.reactivex.Observable v3_0;
        if (p6 != null) {
            v3_0 = "tv";
        } else {
            v3_0 = "movie";
        }
        java.util.HashMap v8_1 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v8_1.put("sort_by", p7);
        if ((p7 != null) && (p7.contains("date"))) {
            String v7_4 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(new java.util.Date());
            if (p6 != 1) {
                v8_1.put("primary_release_date.lte", v7_4);
            } else {
                v8_1.put("first_air_date.lte", v7_4);
            }
        }
        v8_1.put("include_adult", Boolean.toString(0));
        v8_1.put("include_video", Boolean.toString(0));
        if (!p4.equals("-1")) {
            v8_1.put("with_genres", p4);
        }
        v8_1.put("page", String.valueOf(p5));
        return E4.q.getRequestTmdb().getDiscover(v3_0, v8_1);
    }

    public static io.reactivex.Observable getLinkRealDebrid(String p2, String p3, String p4)
    {
        io.reactivex.Observable v2_2 = androidx.media3.exoplayer.analytics.B.r("link", p2);
        flix.com.vision.api.iAPIMovieInterface v0_1 = E4.q.getInstanceDebrid();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append(" ");
        v1_1.append(p4);
        return v0_1.getLinkRealDebrid(v2_2, v1_1.toString());
    }

    public static io.reactivex.Observable getListEpisode(android.content.Context p3, String p4, String p5)
    {
        return E4.q.getRequestTmdb().getListEpisode(p4, p5, androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US"));
    }

    public static io.reactivex.Observable getMagnetStatusAllDebrid(String p3)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("apikey", flix.com.vision.api.alldebrid.AllDebridCommon.d);
        v0_1.put("agent", "flixvision");
        String v1_4 = new StringBuilder();
        v1_4.append(p3);
        v1_4.append("");
        v0_1.put("id", v1_4.toString());
        return E4.q.getInstanceAllDebridAPI().getMagnetStatusAllDebrid(v0_1);
    }

    public static io.reactivex.Observable getMagnetsRealDebridAll(String p2, String p3, int p4)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append(p4);
        v1_3.append("");
        v0_1.put("limit", v1_3.toString());
        flix.com.vision.api.iAPIMovieInterface v4_1 = E4.q.getInstanceDebrid();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p2);
        v1_1.append(" ");
        v1_1.append(p3);
        return v4_1.getMagnetsRealDebrid(v0_1, v1_1.toString());
    }

    public static io.reactivex.Observable getMagnetsRealDebridLatest(String p2, String p3, int p4)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append(p4);
        v1_3.append("");
        v0_1.put("limit", v1_3.toString());
        flix.com.vision.api.iAPIMovieInterface v4_1 = E4.q.getInstanceDebrid();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p2);
        v1_1.append(" ");
        v1_1.append(p3);
        return v4_1.getMagnetsRealDebrid(v0_1, v1_1.toString());
    }

    public static io.reactivex.Observable getMediaImages(String p2, long p3)
    {
        return E4.q.getRequestTmdb().getMediaImages(p2, p3, "2f3cb5763db1117fcba3948632f8aad9");
    }

    public static io.reactivex.Observable getOffcloudUserAccount(String p3)
    {
        flix.com.vision.api.offcloud.OffcloudApi v0 = E4.q.getInstanceOffcloudAPI();
        StringBuilder v1_1 = new StringBuilder("Bearer ");
        v1_1.append(p3);
        return v0.getUserAccount(v1_1.toString());
    }

    public static io.reactivex.Observable getOffcloudUserTorrents()
    {
        io.reactivex.Observable v0_0 = E4.q.getInstanceOffcloudAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(I4.b.b);
        return v0_0.getUserTorrents(v1_1.toString());
    }

    public static io.reactivex.Observable getPremUserAccount(String p1)
    {
        return E4.q.getInstancePremiumizeAPI().loginPremiumize(androidx.media3.exoplayer.analytics.B.r("apikey", p1));
    }

    public static io.reactivex.Observable getRating(android.content.Context p3, String p4, long p5)
    {
        return E4.q.getRequestTmdb().getRating(p4, String.valueOf(p5), androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US"));
    }

    public static io.reactivex.Observable getRatingSeries(android.content.Context p3, String p4, long p5)
    {
        return E4.q.getRequestTmdb().getRatingSeries(p4, String.valueOf(p5), androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US"));
    }

    public static io.reactivex.Observable getRealDebridUserAccount(String p2, String p3)
    {
        flix.com.vision.api.iAPIMovieInterface v0 = E4.q.getInstanceDebrid();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p2);
        v1_1.append(" ");
        v1_1.append(p3);
        return v0.getUserRealDebrid(v1_1.toString());
    }

    public static io.reactivex.Observable getReviews(android.content.Context p3, String p4, long p5)
    {
        return E4.q.getRequestTmdb().getReviews(p4, String.valueOf(p5), androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US"));
    }

    public static io.reactivex.Observable getSeeAlso(android.content.Context p3, int p4, long p5)
    {
        String v4_1;
        io.reactivex.Observable v3_2 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v3_2.put("include_adult", Boolean.toString(0));
        v3_2.put("include_video", Boolean.toString(0));
        v3_2.put("page", "1");
        if (p4 != null) {
            v4_1 = "tv";
        } else {
            v4_1 = "movie";
        }
        return E4.q.getRequestTmdb().getSeeAlso(v4_1, String.valueOf(p5), v3_2);
    }

    public static io.reactivex.Observable getStreamingServices(android.content.Context p1, String p2, long p3)
    {
        return E4.q.getRequestTmdb().getStreamingServices(p2, String.valueOf(p3), androidx.media3.exoplayer.analytics.B.r("api_key", "2f3cb5763db1117fcba3948632f8aad9"));
    }

    public static io.reactivex.Observable getSuggest(android.content.Context p3, String p4)
    {
        io.reactivex.Observable v3_2 = androidx.media3.exoplayer.analytics.B.s("client", "youtube", "ds", "yt");
        v3_2.put("q", p4);
        return E4.q.getInstanceFlix("http://suggestqueries.google.com").getSuggestSearchGoogle(v3_2);
    }

    public static io.reactivex.Single getTmdbPoster(int p3, boolean p4)
    {
        B4.q v4_1;
        if (p4 == null) {
            v4_1 = "movie";
        } else {
            v4_1 = "tv";
        }
        return E4.a.getDetails(0, v4_1, ((long) p3)).subscribeOn(io.reactivex.schedulers.Schedulers.io()).map(new B4.q(1)).firstOrError();
    }

    public static io.reactivex.Observable getTorboxDownloadLink(String p6, String p7)
    {
        flix.com.vision.api.torbox.TorboxApi v0 = E4.q.getInstanceTorboxAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(L4.b.b);
        return v0.getDownloadLink(v1_1.toString(), L4.b.b, p6, p7, 0);
    }

    public static io.reactivex.Observable getTorboxUserAccount(String p3)
    {
        flix.com.vision.api.torbox.TorboxApi v0 = E4.q.getInstanceTorboxAPI();
        StringBuilder v1_1 = new StringBuilder("Bearer ");
        v1_1.append(p3);
        return v0.getUserAccount(v1_1.toString());
    }

    public static io.reactivex.Observable getTorboxUserTorrents(String p3)
    {
        flix.com.vision.api.torbox.TorboxApi v0 = E4.q.getInstanceTorboxAPI();
        StringBuilder v1_1 = new StringBuilder("Bearer ");
        v1_1.append(p3);
        return v0.getUserTorrents(v1_1.toString());
    }

    public static io.reactivex.Observable getTorboxWebDownloadLink(String p6, String p7)
    {
        flix.com.vision.api.torbox.TorboxApi v0 = E4.q.getInstanceTorboxAPI();
        String v1_1 = new StringBuilder("Bearer ");
        v1_1.append(L4.b.b);
        return v0.getWebDownloadLink(v1_1.toString(), L4.b.b, p6, p7, 0);
    }

    public static io.reactivex.Observable getTorrent(String p2, String p3, String p4)
    {
        io.reactivex.Observable v2_2 = androidx.media3.exoplayer.analytics.B.r("magnet", p2);
        flix.com.vision.api.iAPIMovieInterface v0_1 = E4.q.getInstanceDebrid();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append(" ");
        v1_1.append(p4);
        return v0_1.getLinkRealDebridTorrent(v2_2, v1_1.toString());
    }

    public static io.reactivex.Observable getTrailer(android.content.Context p1, String p2, long p3)
    {
        return E4.q.getRequestTmdb().getTrailer(p2, String.valueOf(p3), androidx.media3.exoplayer.analytics.B.r("api_key", "2f3cb5763db1117fcba3948632f8aad9"));
    }

    public static io.reactivex.Observable getTrendingAll(int p4)
    {
        java.util.HashMap v0_1 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v0_1.put("page", String.valueOf(p4));
        return E4.q.getRequestTmdb().getTrending("all", v0_1);
    }

    public static io.reactivex.Observable getUserTorrentPrem(String p1)
    {
        return E4.q.getInstancePremiumizeAPI().getUserTorrentsPrem(androidx.media3.exoplayer.analytics.B.r("apikey", p1));
    }

    public static io.reactivex.Observable gettabbedList(android.content.Context p4, int p5, String p6, int p7)
    {
        io.reactivex.Observable v4_4 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v4_4.put("include_video", Boolean.toString(0));
        v4_4.put("include_adult", Boolean.toString(0));
        v4_4.put("page", String.valueOf(p5));
        if ((p6 == null) || (!p6.equalsIgnoreCase("movie"))) {
            if ((p6 != null) && (p6.equalsIgnoreCase("tv"))) {
                if (p7 == 0) {
                    return E4.q.getRequestTmdb().getTrending(p6, v4_4);
                } else {
                    if (p7 == 1) {
                        return E4.q.getRequestTmdb().getNowPlayingShows(v4_4);
                    } else {
                        if (p7 == 2) {
                            return E4.q.getRequestTmdb().getPopular(p6, v4_4);
                        } else {
                            if (p7 == 3) {
                                return E4.q.getRequestTmdb().getTopRated(p6, v4_4);
                            } else {
                                if (p7 == 4) {
                                    return E4.q.getRequestTmdb().getAiringToday(p6, v4_4);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (p7 == 0) {
                return E4.q.getRequestTmdb().getTrending(p6, v4_4);
            } else {
                if (p7 == 1) {
                    v4_4.put("region", "US");
                    return E4.q.getRequestTmdb().getNowPlayingMovies(v4_4);
                } else {
                    if (p7 == 2) {
                        return E4.q.getRequestTmdb().getPopular(p6, v4_4);
                    } else {
                        if (p7 == 3) {
                            return E4.q.getRequestTmdb().getTopRated(p6, v4_4);
                        } else {
                            if (p7 == 4) {
                                return E4.q.getRequestTmdb().getUpcoming(p6, v4_4);
                            }
                        }
                    }
                }
            }
        }
        return E4.q.getRequestTmdb().getTrending(p6, v4_4);
    }

    public static io.reactivex.Observable searchData(android.content.Context p2, String p3, int p4, String p5, boolean p6)
    {
        if (p3 == null) {
            p3 = "";
        }
        io.reactivex.Observable v2_2 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v2_2.put("include_adult", Boolean.toString(0));
        v2_2.put("include_video", Boolean.toString(0));
        v2_2.put("page", String.valueOf(p4));
        v2_2.put("query", p3);
        return E4.q.getRequestTmdb().searchData(p5, v2_2);
    }

    public static io.reactivex.Observable searchDataMulti(android.content.Context p2, String p3, int p4, boolean p5)
    {
        if (p3 == null) {
            p3 = "";
        }
        io.reactivex.Observable v2_2 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v2_2.put("page", String.valueOf(p4));
        v2_2.put("query", p3);
        v2_2.put("include_adult", Boolean.toString(0));
        v2_2.put("include_video", Boolean.toString(0));
        return E4.q.getRequestTmdb().getSearchMulti(v2_2);
    }

    public static io.reactivex.Observable searchPeople(android.content.Context p3, String p4, int p5)
    {
        if (p4 == null) {
            p4 = "";
        }
        io.reactivex.Observable v3_2 = androidx.media3.exoplayer.analytics.B.s("api_key", "2f3cb5763db1117fcba3948632f8aad9", "language", "en-US");
        v3_2.put("page", String.valueOf(p5));
        v3_2.put("query", p4);
        v3_2.put("include_adult", Boolean.toString(0));
        return E4.q.getRequestTmdb().searchPeople(v3_2);
    }

    public static io.reactivex.Observable unlockLinkAllDebrid(String p3)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("apikey", flix.com.vision.api.alldebrid.AllDebridCommon.d);
        v0_1.put("agent", "flixvision");
        v0_1.put("link", p3);
        return E4.q.getInstanceAllDebridAPI().unlockLinkAllDebrid(v0_1);
    }
}
