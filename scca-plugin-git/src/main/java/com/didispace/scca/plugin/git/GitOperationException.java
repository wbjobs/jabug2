package com.didispace.scca.plugin.git;

/**
 * Thrown when a git operation (clone / checkout / commit / push, or reading and
 * writing the properties file) performed by {@link GitPropertyController} fails.
 * <p>
 * Previously these failures were swallowed with {@code printStackTrace()} while the
 * endpoints still returned {@code "SUCCESS"}, leaving callers to believe the
 * configuration had been read or written when it had not. Throwing this exception
 * lets the failure surface to the caller (e.g. as a non-2xx HTTP response).
 */
public class GitOperationException extends RuntimeException {

    public GitOperationException(String message, Throwable cause) {
        super(message, cause);
    }

}
