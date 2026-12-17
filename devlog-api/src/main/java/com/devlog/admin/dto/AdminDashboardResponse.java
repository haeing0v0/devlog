package com.devlog.admin.dto;

import java.util.List;

public class AdminDashboardResponse {

    private long userCount;
    private long postCount;
    private long commentCount;

    private List<AdminUserResponse> recentUsers;
    private List<AdminPostResponse> recentPosts;

    public AdminDashboardResponse(
            long userCount,
            long postCount,
            long commentCount,
            List<AdminUserResponse> recentUsers,
            List<AdminPostResponse> recentPosts) {

        this.userCount = userCount;
        this.postCount = postCount;
        this.commentCount = commentCount;
        this.recentUsers = recentUsers;
        this.recentPosts = recentPosts;
    }

    public long getUserCount() {
        return userCount;
    }

    public long getPostCount() {
        return postCount;
    }

    public long getCommentCount() {
        return commentCount;
    }

    public List<AdminUserResponse> getRecentUsers() {
        return recentUsers;
    }

    public List<AdminPostResponse> getRecentPosts() {
        return recentPosts;
    }
}