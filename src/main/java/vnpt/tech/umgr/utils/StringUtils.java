package vnpt.tech.umgr.utils;


public class StringUtils {
    public static boolean checkExpireTime(long created, long expireTime) {
        if((System.currentTimeMillis() - expireTime*1000) < created) return true;
        return false;
    }
}
