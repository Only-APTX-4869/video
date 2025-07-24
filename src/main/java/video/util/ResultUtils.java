package video.util;

import java.util.List;

/**
 * 带分页的统一返回结果
 */
public class ResultUtils {
    public static <T> Result<PageResult<T>> success(PageResult<T> pageResult) {
        return Result.success(pageResult);
    }

    public static <T> Result<PageResult<T>> success(List<T> list, long total, int pageNum, int pageSize) {
        return success(PageResult.of(list, total, pageNum, pageSize));
    }
}
