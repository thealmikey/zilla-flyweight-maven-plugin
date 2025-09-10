// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class StructWithEnumDefaultFW extends Flyweight {
  public static final int FIELD_OFFSET_ROLL = 0;

  public static final int FIELD_OFFSET_FIELD2 = 0;

  private static final int FIELD_SIZE_FIELD2 = 1;

  private RollFW rollRO = new RollFW();

  public RollFW roll() {
    return rollRO;
  }

  public byte field2() {
    return buffer().getByte(rollRO.limit() + FIELD_OFFSET_FIELD2);
  }

  @Override
  public StructWithEnumDefaultFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    rollRO.wrap(buffer, offset + FIELD_OFFSET_ROLL, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public StructWithEnumDefaultFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == rollRO.tryWrap(buffer, offset + FIELD_OFFSET_ROLL, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return rollRO.limit() + FIELD_OFFSET_FIELD2 + FIELD_SIZE_FIELD2;
  }

  @Override
  public String toString() {
    return String.format("STRUCT_WITH_ENUM_DEFAULT [roll=%s, field2=%d]", roll(), field2());
  }

  public static final class Builder extends Flyweight.Builder<StructWithEnumDefaultFW> {
    private static final int INDEX_ROLL = 0;

    public static final Roll DEFAULT_ROLL = Roll.SPRING;

    private static final int INDEX_FIELD2 = 1;

    private static final int FIELD_COUNT = 2;

    private final RollFW.Builder rollRW = new RollFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new StructWithEnumDefaultFW());
    }

    public Builder roll(Consumer<RollFW.Builder> mutator) {
      assert lastFieldSet == INDEX_ROLL - 1;
      RollFW.Builder rollRW = this.rollRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(rollRW);
      limit(rollRW.build().limit());
      lastFieldSet = INDEX_ROLL;
      return this;
    }

    public Builder roll(RollFW field) {
      assert lastFieldSet == INDEX_ROLL - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_ROLL;
      return this;
    }

    public Builder field2(byte value) {
      if (lastFieldSet < INDEX_ROLL) {
        roll(b -> b.set(DEFAULT_ROLL));
      }
      assert lastFieldSet == INDEX_FIELD2 - 1;
      int newLimit = limit() + FIELD_SIZE_FIELD2;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_FIELD2;
      limit(newLimit);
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
    public Builder set(StructWithEnumDefaultFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public StructWithEnumDefaultFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
