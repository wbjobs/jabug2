package com.didispace.scca.plugin.git;

/**
 * Git操作相关异常
 */
public class GitOperationException extends RuntimeException {

    public GitOperationException(String message) {
        super(message);
    }

    public GitOperationException(String message, Throwable cause) {
        super(message, cause);
    }

}
