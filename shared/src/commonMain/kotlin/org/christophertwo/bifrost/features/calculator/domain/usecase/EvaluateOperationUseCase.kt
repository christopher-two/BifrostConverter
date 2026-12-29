package org.christophertwo.bifrost.features.calculator.domain.usecase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.christophertwo.bifrost.features.calculator.domain.model.Operation

class EvaluateOperationUseCase {
    operator fun invoke(
        operand1: BigInteger,
        operand2: BigInteger,
        operation: Operation
    ): BigInteger = when (operation) {
        Operation.ADD -> operand1.add(operand2)
        Operation.SUBTRACT -> operand1.subtract(operand2)
        Operation.MULTIPLY -> operand1.multiply(operand2)
        Operation.DIVIDE -> if (operand2 != BigInteger.ZERO) operand1.divide(operand2) else BigInteger.ZERO
        Operation.MODULO -> if (operand2 != BigInteger.ZERO) operand1.remainder(operand2) else BigInteger.ZERO
    }
}
