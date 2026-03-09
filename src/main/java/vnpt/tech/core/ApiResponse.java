package vnpt.tech.core;

public class ApiResponse {
    private Integer code = ApiCode.SUCCESS;
    private String message = ApiCode.SUCCESS_MSG;
    private Object data;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
        this.message = ApiCode.MAP.get(this.code);
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
