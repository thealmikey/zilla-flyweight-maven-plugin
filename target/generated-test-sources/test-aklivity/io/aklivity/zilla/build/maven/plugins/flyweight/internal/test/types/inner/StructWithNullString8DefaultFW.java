// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class StructWithNullString8DefaultFW extends Flyweight {
  public static final int FIELD_OFFSET_FIELD = 0;

  private String8FW fieldRO = new String8FW();

  public String8FW field() {
    return fieldRO;
  }

  @Override
  public StructWithNullString8DefaultFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    fieldRO.wrap(buffer, offset + FIELD_OFFSET_FIELD, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public StructWithNullString8DefaultFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == fieldRO.tryWrap(buffer, offset + FIELD_OFFSET_FIELD, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return fieldRO.limit();
  }

  @Override
  public String toString() {
    return String.format("STRUCT_WITH_NULL_STRING8_DEFAULT [field=%s]", fieldRO.asString());
  }

  public static final class Builder extends Flyweight.Builder<StructWithNullString8DefaultFW> {
    private static final int INDEX_FIELD = 0;

    public static final String DEFAULT_FIELD = null;

    private static final int FIELD_COUNT = 1;

    private final String8FW.Builder fieldRW = new String8FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new StructWithNullString8DefaultFW());
    }

    private String8FW.Builder field() {
      assert lastFieldSet == INDEX_FIELD - 1;
      return fieldRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder field(String value) {
      String8FW.Builder fieldRW = field();
      fieldRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_FIELD;
      limit(fieldRW.build().limit());
      return this;
    }

    public Builder field(String8FW value) {
      String8FW.Builder fieldRW = field();
      fieldRW.set(value);
      lastFieldSet = INDEX_FIELD;
      limit(fieldRW.build().limit());
      return this;
    }

    public Builder field(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder fieldRW = field();
      fieldRW.set(buffer, offset, length);
      lastFieldSet = INDEX_FIELD;
      limit(fieldRW.build().limit());
      return this;
    }

    public Builder field(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder fieldRW = field();
      mutator.accept(fieldRW);
      limit(fieldRW.build().limit());
      lastFieldSet = INDEX_FIELD;
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(StructWithNullString8DefaultFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public StructWithNullString8DefaultFW build() {
      if (lastFieldSet < INDEX_FIELD) {
        field((String) null);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
