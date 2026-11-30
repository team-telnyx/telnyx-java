// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ReadinessProbeTest {

    @Test
    fun ofTcpPort() {
        val tcpPort = ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()

        val readinessProbe = ReadinessProbe.ofTcpPort(tcpPort)

        assertThat(readinessProbe.tcpPort()).contains(tcpPort)
        assertThat(readinessProbe.exec()).isEmpty
    }

    @Test
    fun ofTcpPortRoundtrip() {
        val jsonMapper = jsonMapper()
        val readinessProbe =
            ReadinessProbe.ofTcpPort(
                ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
            )

        val roundtrippedReadinessProbe =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(readinessProbe),
                jacksonTypeRef<ReadinessProbe>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedReadinessProbe))
            .isEqualTo(jsonMapper.writeValueAsString(readinessProbe))
    }

    @Test
    fun ofExec() {
        val exec = ReadinessProbe.ExecProbe.builder().addExec("string").tcpPort(null).build()

        val readinessProbe = ReadinessProbe.ofExec(exec)

        assertThat(readinessProbe.tcpPort()).isEmpty
        assertThat(readinessProbe.exec()).contains(exec)
    }

    @Test
    fun ofExecRoundtrip() {
        val jsonMapper = jsonMapper()
        val readinessProbe =
            ReadinessProbe.ofExec(
                ReadinessProbe.ExecProbe.builder().addExec("string").tcpPort(null).build()
            )

        val roundtrippedReadinessProbe =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(readinessProbe),
                jacksonTypeRef<ReadinessProbe>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedReadinessProbe))
            .isEqualTo(jsonMapper.writeValueAsString(readinessProbe))
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val readinessProbe =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ReadinessProbe>())

        val e = assertThrows<TelnyxInvalidDataException> { readinessProbe.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
