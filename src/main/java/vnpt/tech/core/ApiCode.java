package vnpt.tech.core;

import java.util.HashMap;
import java.util.Map;

public class ApiCode {
    public static final Integer SUCCESS = 1;
    public static final Integer FAIL = 0;
    public static final Integer ACTION_TYPE_INVALID = 3;
    public static final Integer DATA_INVALID = 4;
    public static final Integer AREA_INVALID = 5;
    public static final Integer SERIAL_INVALID = 6;
    public static final String ACTION_TYPE_INVALID_MSG = "Action type invalid";
    public static final String DATA_INVALID_MSG = "Data invalid";
    public static final String AREA_INVALID_MSG = "Export Location invalid";
    public static final String SERIAL_INVALID_MSG = "Serials invalid";
    public static final String SUCCESS_MSG ="Success";
    public static final String FAIL_MSG ="Failed";
    public static final String MSG_500 ="Internal Server Error";
    public static final Map<Integer, String> MAP = new HashMap<Integer, String>(){{
        put(SUCCESS, SUCCESS_MSG);
        put(FAIL, FAIL_MSG);
        put(ACTION_TYPE_INVALID, ACTION_TYPE_INVALID_MSG);
        put(DATA_INVALID, DATA_INVALID_MSG);
        put(AREA_INVALID, AREA_INVALID_MSG);
        put(SERIAL_INVALID, SERIAL_INVALID_MSG);
    }};

}
