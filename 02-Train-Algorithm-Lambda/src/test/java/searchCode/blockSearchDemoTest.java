package searchCode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("blockSearchDemo 测试")
class blockSearchDemoTest {

    @BeforeEach
    void setUp() {
        // 测试前准备
    }

    @Test
    @DisplayName("main 方法执行测试")
    void testMain() {
        // TODO: 添加测试逻辑
        assertDoesNotThrow(() -> blockSearchDemo.main(new String[]{}));
    }
}
