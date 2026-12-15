package ru.edu.pr11;

import java.math.BigDecimal;

@FunctionalInterface
public interface BonusPolicy {
    BonusPolicy STANDARD = amount -> amount;
    BonusPolicy VARIANT_8 = amount -> amount.multiply(new BigDecimal("1.45"));

    // Принимает базовую премию и возвращает сумму до округления.
    BigDecimal apply(BigDecimal amount);
}
