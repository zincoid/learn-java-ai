package com.zincoid.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Result {

    private Integer code;
    private String msg;

    private Result(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static Result ok() {
        return new Result(1, "OK");
    }

    public static Result ok(String msg) {
        return new Result(1, msg);
    }

    public static Result fail() {
        return new Result(0, "ERROR");
    }

    public static Result fail(String msg) {
        return new Result(0, msg);
    }
}
