package com.qk.utils;

public class CurrentUserHoler {

    private static final ThreadLocal<Integer> USER_HOLDER = new ThreadLocal<>();

    /**
     * 存储用户id到ThreadLocal
     * @param userId
     */
    public static void setCurrentUser(Integer userId){

        USER_HOLDER.set(userId);
    }

    /**
     * 获取用户id
     * @return
     */
    public static Integer getCurrentUser(){
        return USER_HOLDER.get();

    }

    /**
     * 从ThreadLocal中移除id
     */
    public static void removeCurrentUser() {
        USER_HOLDER.remove();
    }
}
