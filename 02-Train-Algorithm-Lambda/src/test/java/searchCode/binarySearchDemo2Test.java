package searchCode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("binarySearchDemo2 测试")
class binarySearchDemo2Test {

    @BeforeEach
    void setUp() {
        // 测试前准备
    }

    @Test
    @DisplayName("main 方法执行测试")
    void testMain() {
        // TODO: 添加测试逻辑
        assertDoesNotThrow(() -> binarySearchDemo2.main(new String[]{}));
    }
}
