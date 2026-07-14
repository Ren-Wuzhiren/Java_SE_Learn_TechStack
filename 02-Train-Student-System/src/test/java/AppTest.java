import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("App 测试")
class AppTest {

    @BeforeEach
    void setUp() {
        // 测试前准备
    }

    @Test
    @Disabled("App.java 主方法已被注释，暂时禁用测试")
    @DisplayName("main 方法执行测试")
    void testMain() {
        // TODO: 添加测试逻辑
        PhoneTest App = new PhoneTest();
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
