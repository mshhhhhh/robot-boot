package work.qimi.youlai.system.enums;


import lombok.Getter;

/**
 * 状态枚举
 *
 * @author 木生火
 * @since 2025年1月6日
 */
@Getter
public enum StatusEnum{

    ENABLE(1, "启用"),
    DISABLE (0, "禁用");

    private final Integer value;


    private final String label;

    StatusEnum(Integer value, String label) {
        this.value = value;
        this.label = label;
    }
}
