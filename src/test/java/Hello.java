import cn.hutool.core.util.StrUtil;
import org.junit.jupiter.api.Test;

public class Hello {
    @Test
    public void test() {

        System.out.println(StrUtil.toCamelCase("user-profile-detailail")); // 输出：UserProfileDetail
    }
}
