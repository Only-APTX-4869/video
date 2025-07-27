package video.exception;

/**
 * &#064;Description:TODO
 * &#064;Author:Administrator
 * &#064;Create  2025/7/27
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}