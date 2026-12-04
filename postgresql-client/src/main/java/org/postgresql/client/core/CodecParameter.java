package org.postgresql.client.core;

import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.postgresql.client.core.codec.Codec;

/** A single SQL parameter with an explicitly selected codec. */
@Experimental
public record CodecParameter<T>(Codec<T> codec, @Nullable T value) {

    public CodecParameter {
        Objects.requireNonNull(codec, "codec");
    }

    /** Pairs a codec with a value. A null value binds as SQL NULL. */
    public static <T> CodecParameter<T> of(Codec<T> codec, @Nullable T value) {
        return new CodecParameter<>(codec, value);
    }

    static void requireOid(Codec<?> codec, int oid, String kind, int index) {
        for (int supported : codec.oids()) {
            if (supported == oid) {
                return;
            }
        }
        throw new PgException("explicit codec does not support type OID " + oid + " for " + kind + " " + index);
    }
}
